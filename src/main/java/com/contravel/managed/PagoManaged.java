package com.contravel.managed;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.httpclient.HttpStatus;
import org.apache.log4j.Logger;
import org.primefaces.PrimeFaces;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.ReservacionBean;
import com.contravel.data.app.AgenciaConvert;
import com.contravel.data.app.CataConfirma;
import com.contravel.data.app.ConvertEstado;
import com.contravel.data.app.ConvertFirma;
import com.contravel.data.app.FirmasData;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PaymentPlataformEnum;
import com.contravel.data.app.Tpv3dAmexResponse;
import com.contravel.data.app.Tpv3dBankResponse;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.safekey.Response3DSecure;
import com.contravel.database.firmas.FirmasEstadoVo;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.db.admin.jpa.AgenciaModelo;
import com.contravel.db.admin.jpa.AgenciasRepository;
import com.contravel.db.hoteles.HtsPagos3d;
import com.contravel.db.hoteles.HtsPagos3dRepository;
import com.contravel.service.ValidadorPagoService;
import com.contravel.service.operations.FirmasOperations;
import com.contravel.service.pago.OperationsCard;
import com.contravel.service.pago.PagoTarjeta;
import com.contravel.service.pago.PagoTarjetaService;
import com.contravel.service.pago.SafeKeyService;
import com.contravel.utils.SpringApplicationContext;
import com.google.gson.Gson;
import com.contravel.lang.TipoMontoPagadoEnum;
import com.contravel.lang.VariablesApp;

public class PagoManaged implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private UsuarioSesion usuario;

	public static final Logger logger = Logger.getLogger(PagoManaged.class);

	public static String SUCCESS = "send-success";

	public static String REGRESAR = "send-back";

	private String refAgencia;

	private ReservacionBean reservaSelect;

	private DatosGeneralesManaged datosGenerales;

	private SafeKeyService safekey = new SafeKeyService();

	private Map<String, List<FirmasEstadoVo>> mapPaisEstado;

	private List<String> paises;

	private List<FirmasEstadoVo> estados;

	private Map<String, String> months = new HashMap<String, String>();

	private Map<String, String> years = new HashMap<String, String>();

	private List<FirmasData> tarjetasFirma;

	private List<FirmasData> tarjetasFirmaAgencia;

	private PaymentData payment;

	private OperationsCard operationCard = new OperationsCard();

	private String refCode;

	private boolean tieneCartaResponsiva;

	private AgenciasRepository repoAgencias;

	public PagoManaged() {
		HttpSession session = FacesContextUtils.getSession();

		if (session == null) {
			try {
				FacesContext.getCurrentInstance().getExternalContext().redirect("./inicio.jsf");
				logger.debug("Se termino la session");
				return;
			} catch (IOException e) {
				e.printStackTrace();
			}
		} else {
			datosGenerales = (DatosGeneralesManaged) FacesContextUtils.getSession().getAttribute("datosGenerales");
			reservaSelect = (ReservacionBean) FacesContextUtils.getSession().getAttribute("reservaPago");
			usuario = (UsuarioSesion) session.getAttribute("usuarioSesionForm");

			repoAgencias = (AgenciasRepository) SpringApplicationContext.getBean("agenciasRepository");

			if (reservaSelect != null) {
				payment = reservaSelect.getPayment();
			}
		}
	}

	@PostConstruct
	public void init() {

		try {

			months = new TreeMap<String, String>();
			years = new TreeMap<String, String>();

			operationCard.cargaParametrosIniciales(months, years);
			refCode = operationCard.getCodigoReferencia();

			// llena pais - estado
			mapPaisEstado = VariablesApp.getFirmasPaisEstado();
			paises = new ArrayList<String>(mapPaisEstado.keySet());
			estados = new ArrayList<FirmasEstadoVo>(mapPaisEstado.get("MX"));

			// List<DconFirmasVo> tarjetasFirma =
			// DconFirmasDao.searchListByField2(DconFirmasDao.FIELD_NUM_CLIENTE,
			// datosForm.getFormBeanUser().getAgencia().getReferencia());
			String numAgencia = datosGenerales.getAgenciaTarjetas() != null
					&& !datosGenerales.getAgenciaTarjetas().isEmpty() ? datosGenerales.getAgenciaTarjetas()
							: datosGenerales.getFormBeanUser().getAgencia().getReferencia();

			// obtiene firmas en expediente
			FirmasOperations operations = (FirmasOperations) SpringApplicationContext.getBean("firmasOperations");
			this.tarjetasFirma = operations.findFirmas(numAgencia);

			// obtiene los datos de pago previamente llenados
			Object datos = FacesContextUtils.getSession().getAttribute("datosTarjetaPosterior");
			if (datos != null) {
				payment = (PaymentData) datos;
				FacesContextUtils.getSession().removeAttribute("datosTarjetaPosterior");
			} else {
				int nextYear = Calendar.getInstance().get(Calendar.YEAR) + 1;
				for (FirmasEstadoVo estado : estados) {
					if ("CX".equals(estado.getCveEstado())) {
						payment.setState(estado);
						break;
					}
				}

				payment.setPayer(TipoMontoPagadoEnum.TYPE_PUBLICO.getName());
				payment.setYear((nextYear + "").substring(2));
				updatePayer();
			}

			// datos de 3d secure

			HttpServletRequest request = FacesContextUtils.getRequest();

			boolean isSafeKey = false;
			boolean is3dSecure = false;

			Object idRecord = FacesContextUtils.getSession().getAttribute("record3dId");

			HtsPagos3dRepository repoPagos = (HtsPagos3dRepository) SpringApplicationContext
					.getBean("htsPagos3dRepository");
			HtsPagos3d record = idRecord != null
					? repoPagos.findByIdAndEstatus(Integer.parseInt((String) idRecord), "AC")
					: null;

			if (record != null) {
				if ("AMEX".equals(record.getTipo())) {
					isSafeKey = true;
				}
				if ("BANK".equals(record.getTipo())) {
					is3dSecure = true;
				}
			}

			if (is3dSecure) {

				Tpv3dBankResponse resp3d = new Gson().fromJson(record.getDatos(), Tpv3dBankResponse.class);

				GenericResponse resp = new GenericResponse();
				resp.setMessage(resp3d.getStatus());
				PagoTarjeta pago = new PagoTarjeta();

				if ("200".equals(resp3d.getStatus())) {
					// envia a crear reservacion

					payment.setXid(resp3d.getXid());
					payment.setCavv(resp3d.getCavv());
					payment.setBankType(resp3d.getCardType());
					payment.setStatus3D(resp3d.getStatus());
					payment.setEci(resp3d.getEci());

					// guarda informacion de 3d secure en la base de datos
					resp.setResponseMessage2(resp3d.toString());
					pago.registraRespuestaSolicitud(payment, null, reservaSelect.getPlataforma().toInt(),
							PaymentPlataformEnum.SECURE_3D.name(), resp);

					if (SUCCESS.equals(confirmaPago(null))) {
						redirectSuccess();
					}

				} else {
					operationCard.procesaError3D(resp, resp3d.getStatus());
					pago.registraRespuestaSolicitud(payment, null, reservaSelect.getPlataforma().toInt(),
							PaymentPlataformEnum.SECURE_3D.name(), resp);
					// RequestContext.getCurrentInstance().scrollTo("formHoteles:messages");
					PrimeFaces.current().scrollTo("formHoteles:messages");
				}
			} else if (isSafeKey) {

				Tpv3dAmexResponse resp3d = new Gson().fromJson(record.getDatos(), Tpv3dAmexResponse.class);
				GenericResponse resp = new GenericResponse();
				PagoTarjeta pago = new PagoTarjeta();
				payment.setTransactionId(resp3d.getTransaction());
				payment.setSafeKeyId(resp3d.getTransaction());

				resp = safekey.processResult(payment, resp3d.getPaRes());
				if (resp.getCodeError() == HttpStatus.SC_OK) {
					if (resp.getResponseMessage2() == null) {
						resp.setResponseMessage2(resp3d.getPaRes());
					}
					pago.registraRespuestaSolicitud(payment, null, reservaSelect.getPlataforma().toInt(),
							PaymentPlataformEnum.SAFE_KEY.name(), resp);

					if (resp.getCodeError() == HttpStatus.SC_OK) { // envia a crear reservacion
						if (SUCCESS.equals(confirmaPago(resp))) {
							redirectSuccess();
						}
					} else {
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getMessage(), "");
						FacesContext.getCurrentInstance().addMessage(null, message);
						pago.registraRespuestaSolicitud(payment, null, reservaSelect.getPlataforma().toInt(),
								PaymentPlataformEnum.SAFE_KEY.name(), resp);
						PrimeFaces.current().scrollTo("formHoteles:messages");
					}
				} else {
					payment.setOrderId(refCode);
					payment.setReferenceCode(refCode);
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getMessage(), "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					PrimeFaces.current().scrollTo("formHoteles:messages");
				}

			}

		} catch (Exception e) {
			logger.debug("Error en 3d secure", e);
		}
	}

	private void redirectSuccess() {

		try {
			String path = FacesContext.getCurrentInstance().getExternalContext().getApplicationContextPath();
			FacesContext.getCurrentInstance().getExternalContext().redirect(path + "/consultaReservas2.jsf");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void clickAux() {

	}

	public ReservacionBean getReservaSelect() {
		return reservaSelect;
	}

	public UsuarioSesion getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioSesion usuario) {
		this.usuario = usuario;
	}

	private void send3Dsecure() {
		try {

			String html3d = operationCard.html3Dsecure(payment);
			FacesContextUtils.getSession().setAttribute("paymentFlow", "PostReserva");
			FacesContextUtils.getSession().setAttribute("datosTarjetaPosterior", payment);
		  
			PrimeFaces.current().executeScript(html3d);
			  
			  Thread.sleep(1000);
			  
			  PrimeFaces.current().executeScript("document.forms['form1'].submit()");
			 

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private String sendSafeKey() {
		try {

			GenericResponse respInitiation = safekey.checkEnrollment(payment);
			if (respInitiation.getCodeError() == HttpStatus.SC_OK) {
				Response3DSecure respPayer = safekey.secureAthenticationPayer(payment);
				if (respPayer.getCode() == HttpStatus.SC_OK) {
					if (respPayer.getUrlAction() == null) {
						FacesContextUtils.getSession().setAttribute("paymentFlow", "PostReserva");
						FacesContextUtils.getSession().setAttribute("datosTarjetaPosterior", payment);
						String id = null;
						HtsPagos3dRepository repoPagos = (HtsPagos3dRepository) SpringApplicationContext
								.getBean("htsPagos3dRepository");
						Tpv3dAmexResponse resp = new Tpv3dAmexResponse();
						resp.setPaRes(respPayer.getPaReq());
						resp.setOrder(respPayer.getOrderId());
						resp.setTransaction(respPayer.getSafeKeyId());
						HtsPagos3d record = new HtsPagos3d();
						record.setEstatus("AC");
						record.setTipo("AMEX");
						record.setDatos(new Gson().toJson(resp));
						logger.debug("Guardando Respuest  SafeKey en BD.....");
						HtsPagos3d recordSave = repoPagos.save(record);

						id = "" + recordSave.getId();
						String path = FacesContext.getCurrentInstance().getExternalContext()
								.getApplicationContextPath();
						FacesContext.getCurrentInstance().getExternalContext().redirect(path + "/pagos.jsf?idpy=" + id);
					} else {

						FacesContextUtils.getSession().setAttribute("paymentFlow", "PostReserva");
						FacesContextUtils.getSession().setAttribute("datosTarjetaPosterior", payment);

						String html3d = operationCard.htmlSafeKey(respPayer);

						PrimeFaces.current().executeScript(html3d);
						Thread.sleep(1000);
						PrimeFaces.current().executeScript("document.forms['form1'].submit()");

					}

				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, respPayer.getDesc(), "");
					FacesContext.getCurrentInstance().addMessage(null, message);
				}
			} else {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, respInitiation.getMessage(), "");
				FacesContext.getCurrentInstance().addMessage(null, message);
			}

		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	// datos de pago con tarjeta

	public String pagarEvent() {
		try {

			if ("PT".equals(payment.getType())) {
				if (payment.getBankType() == null || payment.getBankType().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Elige un tipo de tarjeta, VISA o Master Card", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				}

				if (!payment.isPagoConFirma()) {
					if (payment.getCreditCard() == null || payment.getCreditCard().isEmpty()) {
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
								"Ingresa número de tarjeta", "");
						FacesContext.getCurrentInstance().addMessage(null, message);
						return "";
					}
				}

				if (payment.getTypeCard().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Elige un tipo de Tarjeta, Credito o Debito", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				}

				if (payment.getFirstName() == null || payment.getFirstName().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Ingrese el nombre del Titular de la Tarjeta", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getLastName() == null || payment.getLastName().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Ingrese el apellido del Titular de la Tarjeta", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getStreet() == null || payment.getStreet().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta calle", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getStreetNumber() == null || payment.getStreetNumber().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta número de calle", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getStreetCol() == null || payment.getStreetCol().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta nombre de colonia", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getStreetDel() == null || payment.getStreetDel().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingrese Delegación/Municipio",
							"");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getCountry() == null || payment.getCountry().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta pais", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getCity() == null || payment.getCity().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta ciudad", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getPostalCode() == null || payment.getPostalCode().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta código postal", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getEmail() == null || payment.getEmail().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Ingrese email registrado para su tarjeta", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				} else if (payment.getPhoneNumber() == null || payment.getPhoneNumber().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"Ingrese telefono registrado para su tarjeta", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				}

				else if (payment.getCvv() == null || payment.getCvv().isEmpty()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingresa el código CVV", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				}

			}
			if (reservaSelect.getPayment() != null) {
				HTSConexionesVo conexion = VariablesApp.getConexiones().get("CONEXION_TPV");
				payment.setMerchantId(conexion.getValueParam("AFL"));
				payment.setMerchantName(conexion.getValueParam("NOMBRE_COMERCIAL"));

				String modeStr = conexion.getValueParam("MODE");
				payment.setTestMode("AUT".equals(modeStr));

				payment.setRefCliente("HOTEL:" + usuario.getAgencia().getReferencia() + ":"
						+ reservaSelect.getPlataforma().toString());

				payment.setReferenceCode(refCode);
				payment.setOrderId(refCode);

				// payment.setUrlResp("https://www.contravel.com.mx:8181/PagosContravel/servlet/ListenerPagos");
				String path = FacesContextUtils.getRequest().getRequestURL().toString().substring(0, FacesContextUtils
						.getRequest().getRequestURL().indexOf(FacesContextUtils.getRequest().getServletPath()));

				path += "/servlet/listener";
				payment.setUrlResp(path);
				// proceso de validadores de tarjetas
				if (payment.isCybersource()) {
					ValidadorPagoService validador = new ValidadorPagoService();
					GenericResponse respCyber = validador.validaCibersource(payment,
							reservaSelect.getPlataforma().toInt(), null);// new GenericResponse(200, "succes", false);//
					// respCyber.setCodeError(500); //review
					if (respCyber.getCodeError() == 500) {
						send3Dsecure();
						return "";
					} else if (respCyber.getCodeError() != 200) {
						FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
								respCyber.getMessage(), respCyber.getResponseMessage()));
						return "";
					}
				}
				if (payment.is3dSecure() && !tieneCartaResponsiva) {
					send3Dsecure();
					return "";
				}

				if (payment.isSafekey() && !tieneCartaResponsiva) {
					sendSafeKey();
					return "";
				}
				//return confirmaPago(null);
				return "";

			}
		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Error al pagar", "favor de validar el pago al Centro de atención a agencias."));
		}
		return "";
	}

	public String confirmaPago(GenericResponse respPay) {
		PagoTarjetaService service = new PagoTarjetaService();
		GenericResponse response = new GenericResponse(99, "Error interno", true);
		if ("AX".equals(payment.getBankType())) {
			response = service.pagaTarjetaAmex(reservaSelect, payment, respPay);
		} else {
			response = service.pagaTarjetaBancaria(reservaSelect, payment);
		}

		if (response != null && response.getCodeError() == 200) {
			CataConfirma conf = new CataConfirma();
			conf.setIdentificador(reservaSelect.getReserva().getCveReservacion());
			FacesContextUtils.getSession().setAttribute("CataConfirmaInit", conf);
			return SUCCESS;
		} else {
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "", response.getMessage());
			FacesContext.getCurrentInstance().addMessage(null, message);
			return ""; // reserva.redirectOnError(response);
		}
	}

	public String regresar() {
		return REGRESAR;
	}

	public void updatePayer() {
		operationCard.updateMontos(payment, reservaSelect.getReserva().getPrecioTotalMx(),
				Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()),
				operationCard.getCargoElegido(reservaSelect.getReserva().getFormaPago()));
	}

	public void updateCardTypeFirma() {

		if ("CON_FIRMA".equals(payment.getCardTypeFirma())) {
			operationCard.onCardTypeFirmaSelect(payment, estados, tarjetasFirma);
		} else if ("CON_FIRMA_AG".equals(payment.getCardTypeFirma())) {
			operationCard.onCardTypeFirmaSelect(payment, estados, tarjetasFirmaAgencia);
		}
		operationCard.updateMontos(payment, reservaSelect.getReserva().getPrecioTotalMx(),
				Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()),
				operationCard.getCargoElegido(reservaSelect.getReserva().getFormaPago()));
	}

	public void updateFirmaSelect() {

		String bankType = payment.getBankType();

		operationCard.onFirmaSelect(payment, estados);

		try {
			if (!"AX".equals(bankType) && "AX".equals(payment.getBankType())) {
				Thread.sleep(600);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		operationCard.updateMontos(payment, reservaSelect.getReserva().getPrecioTotalMx(),
				Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()),
				operationCard.getCargoElegido(reservaSelect.getReserva().getFormaPago()));
	}

	public void updateInstallments() {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		operationCard.updateMontos(payment, reservaSelect.getReserva().getPrecioTotalMx(),
				Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()),
				operationCard.getCargoElegido(reservaSelect.getReserva().getFormaPago()));
	}

	public void updatePayType() {

		if ("PT".equals(payment.getType())) {
			operationCard.updatePayType(payment);
			operationCard.updateMontos(payment, reservaSelect.getReserva().getPrecioTotalMx(),
					Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()),
					operationCard.getCargoElegido(reservaSelect.getReserva().getFormaPago()));
		}

	}

	public void reviewCard() {

		if (payment.getCreditCard().startsWith("3")) {
			selectCardType("AX");
		} else if (payment.getCreditCard().startsWith("4")) {
			selectCardType("VISA");
		} else if (payment.getCreditCard().startsWith("5")) {
			selectCardType("MC");
		}

//		if(payment.getCreditCard().startsWith("3")){
//			payment.setBankType("AX");
//		}else if(payment.getCreditCard().startsWith("4")){
//			payment.setBankType("VISA");
//		}else if(payment.getCreditCard().startsWith("5")){
//			payment.setBankType("MC");
//		}
//		operationCard.updateMontos(payment, reservaSelect.getReserva().getPrecioTotalMx(), Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()), operationCard.getCargoElegido(reservaSelect.getReserva().getFormaPago()));
	}

	public void selectCardType(String cardType) {

		try {

			if ("AX".equals(cardType) && !"AX".equals(payment.getBankType())) {
				Thread.sleep(600);
			} else if (!"AX".equals(cardType) && "AX".equals(payment.getBankType())) {
				Thread.sleep(400);
			}
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

		payment.setBankType(cardType);

		if ("AX".contentEquals(payment.getBankType())) {
			payment.set3dSecure(false);
			payment.setCybersource(false);
			payment.setSafekey(!payment.isPagoConFirma());
		} else if (payment.isPagoConFirma()) {
			payment.set3dSecure(false);
			payment.setCybersource(true);
		} else {
			payment.set3dSecure(true);
			payment.setCybersource(true);
		}

		operationCard.updateMontos(payment, reservaSelect.getReserva().getPrecioTotalMx(),
				Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()),
				operationCard.getCargoElegido(reservaSelect.getReserva().getFormaPago()));
	}

	public void updateMenuEstado() {

		estados = mapPaisEstado.get(payment.getCountry());
	}

	public ConvertEstado getConverterEstado() {
		ConvertEstado estadoConvert = new ConvertEstado();
		estadoConvert.setDatosSelect(estados);
		return estadoConvert;
	}

	public ConvertFirma getConverterFirmas() {
		ConvertFirma estadoConvert = new ConvertFirma();
		if ("CON_FIRMA".equals(payment.getCardTypeFirma())) {
			estadoConvert.setDatosSelect(tarjetasFirma);
		} else if ("CON_FIRMA_AG".equals(payment.getCardTypeFirma())) {
			estadoConvert.setDatosSelect(tarjetasFirmaAgencia);
		}
		return estadoConvert;
	}

	private AgenciaConvert agenciaConvert = new AgenciaConvert();

	private AgenciaModelo agenciaSelect;

	public AgenciaConvert getAgenciaConvert() {

		agenciaConvert.setDatosSelect(agenciasInicial);

		return agenciaConvert;
	}

	private List<AgenciaModelo> agenciasInicial = null;
	private List<AgenciaModelo> ultimaBusqueda = new ArrayList<AgenciaModelo>();
	private String strUltimaBusqueda = "";

	public Collection<AgenciaModelo> completeFirmasPojo(String filter) {
		try {

			boolean cambioFiltro = false;

			if (agenciasInicial == null) {
				agenciasInicial = new ArrayList<AgenciaModelo>();
			} else {
				agenciasInicial.clear();
			}

			String filtro = filter.replaceAll("[- .]", "");

			if (strUltimaBusqueda.isEmpty() || !filtro.contains(strUltimaBusqueda) || ultimaBusqueda.isEmpty()) {

				ultimaBusqueda.clear();

				ultimaBusqueda = repoAgencias.findByNumClienteStartingWith(filtro);

				// ultimaBusqueda = DconAgenciaDao.searchLikeClientFirmas(filtro);

				cambioFiltro = true;
			}

			for (AgenciaModelo agencia : ultimaBusqueda) {
				if (agencia.getNumCliente().contains(filtro)) {
					agenciasInicial.add(agencia);
				}
			}

			if (cambioFiltro) {
				strUltimaBusqueda = filtro;
			}

		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return agenciasInicial;
	}

	public void setAgenciaSelect(AgenciaModelo agenciaSelect) {
		this.agenciaSelect = agenciaSelect;
	}

	public AgenciaModelo getAgenciaSelect() {
		return this.agenciaSelect;
	}

	public String selectAgenciaAction() {
		if (agenciaSelect != null) {
			refAgencia = agenciaSelect.getNumCliente();

			FirmasOperations operations = (FirmasOperations) SpringApplicationContext.getBean("firmasOperations");

			this.tarjetasFirmaAgencia = operations.findFirmas(refAgencia);

		}
		return "";
	}

	public Map<String, List<FirmasEstadoVo>> getMapPaisEstado() {
		return mapPaisEstado;
	}

	public void setMapPaisEstado(Map<String, List<FirmasEstadoVo>> mapPaisEstado) {
		this.mapPaisEstado = mapPaisEstado;
	}

	public List<String> getPaises() {
		return paises;
	}

	public void setPaises(List<String> paises) {
		this.paises = paises;
	}

	public List<FirmasData> getTarjetasFirma() {
		return tarjetasFirma;
	}

	public void setTarjetasFirma(List<FirmasData> tarjetasFirma) {
		this.tarjetasFirma = tarjetasFirma;
	}

	public PaymentData getPayment() {
		return payment;
	}

	public void setPayment(PaymentData payment) {
		this.payment = payment;
	}

	public Map<String, String> getMonths() {
		return months;
	}

	public void setMonths(Map<String, String> months) {
		this.months = months;
	}

	public Map<String, String> getYears() {
		return years;
	}

	public void setYears(Map<String, String> years) {
		this.years = years;
	}

	public void setReservaSelect(ReservacionBean reservaSelect) {
		this.reservaSelect = reservaSelect;
	}

	public List<FirmasEstadoVo> getEstados() {
		return estados;
	}

	public void setEstados(List<FirmasEstadoVo> estados) {
		this.estados = estados;
	}

	public String getRefCode() {
		return refCode;
	}

	public void setRefCode(String refCode) {
		this.refCode = refCode;
	}

	public String getRefAgencia() {
		return refAgencia;
	}

	public void setRefAgencia(String refAgencia) {
		this.refAgencia = refAgencia;
	}

	public List<FirmasData> getTarjetasFirmaAgencia() {
		return tarjetasFirmaAgencia;
	}

	public void setTarjetasFirmaAgencia(List<FirmasData> tarjetasFirmaAgencia) {
		this.tarjetasFirmaAgencia = tarjetasFirmaAgencia;
	}

	public List<FirmasData> getTarjetasFirmaList() {

		if ("CON_FIRMA".equals(payment.getCardTypeFirma())) {
			return tarjetasFirma;
		} else if ("CON_FIRMA_AG".equals(payment.getCardTypeFirma())) {
			return tarjetasFirmaAgencia;
		}
		return null;
	}

	public boolean isTieneCartaResponsiva() {
		return tieneCartaResponsiva;
	}

	public void setTieneCartaResponsiva(boolean tieneCartaResponsiva) {
		this.tieneCartaResponsiva = tieneCartaResponsiva;
	}
}
