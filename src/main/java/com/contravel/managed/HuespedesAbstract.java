package com.contravel.managed;

import java.util.ArrayList;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.httpclient.HttpStatus;
import org.apache.log4j.Logger;
import org.primefaces.PrimeFaces;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.DataView;
import com.contravel.data.HotelBean;
import com.contravel.data.app.AgenciaConvert;
import com.contravel.data.app.ConvertEstado;
import com.contravel.data.app.ConvertFirma;
import com.contravel.data.app.FirmasData;
import com.contravel.data.app.HuespedInfo;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PaymentPlataformEnum;
import com.contravel.data.app.Tpv3dAmexResponse;
import com.contravel.data.app.Tpv3dBankResponse;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.safekey.Response3DSecure;
import com.contravel.data.safekey.Retrieve3DResult;
import com.contravel.database.firmas.FirmasEstadoVo;
import com.contravel.db.admin.jpa.AgenciaModelo;
import com.contravel.db.admin.jpa.AgenciasRepository;
import com.contravel.db.hoteles.HtsPagos3d;
import com.contravel.db.hoteles.HtsPagos3dRepository;
import com.contravel.lang.VariablesApp;
import com.contravel.service.ConfirmacionService;
import com.contravel.service.RateService;
import com.contravel.service.operations.FirmasOperations;
import com.contravel.service.pago.OperationsCard;
import com.contravel.service.pago.PagoTarjeta;
import com.contravel.service.pago.SafeKeyService;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.SpringApplicationContext;
import com.google.gson.Gson;

public abstract class HuespedesAbstract {

	public static final Logger logger = Logger.getLogger(HuespedesAbstract.class);

	public static String SUCCESS = "success-confirm";

	private Boolean isBbva = false;

	protected DatosGeneralesManaged datosGenerales;

	protected UsuarioSesion usuario;

	protected OperationsCard operationCard = new OperationsCard();

	protected SafeKeyService safekey = new SafeKeyService();

	protected PaymentData payment;

	protected HotelBean hotelSelect;

	protected DataView dataView;

	private AgenciaConvert agenciaConvert = new AgenciaConvert();

	private AgenciaModelo agenciaSelect;

	private List<AgenciaModelo> agenciasInicial = null;
	private List<AgenciaModelo> ultimaBusqueda = new ArrayList<AgenciaModelo>();
	private String strUltimaBusqueda = "";

	private Map<String, String> months = new HashMap<String, String>();

	private Map<String, String> years = new HashMap<String, String>();

	protected ConfirmacionService service = new ConfirmacionService();

	private Map<String, List<FirmasEstadoVo>> mapPaisEstado;

	protected List<String> paises;

	protected List<FirmasEstadoVo> estados;

	private List<FirmasData> tarjetasFirma;

	private List<FirmasData> tarjetasFirmaAgencia;

	protected String refAgencia;

	protected String refCode;

	private AgenciasRepository repoAgencias;

	public HuespedesAbstract() {
		dataView = new DataView();

		HttpSession session = FacesContextUtils.getSession();
		datosGenerales = (DatosGeneralesManaged) session.getAttribute("datosGenerales");
		datosGenerales.sesionValida();
		Object usu = session.getAttribute("usuarioSesionForm");
		repoAgencias = (AgenciasRepository) SpringApplicationContext.getBean("agenciasRepository");
		if (usu != null) {
			usuario = (UsuarioSesion) usu;
		}

		if (hotelSelect == null) {
			hotelSelect = (HotelBean) session.getAttribute("hotelSelect");
		}
	}

	protected abstract String confirmaReserva(HuespedInfo huesped);

	protected void iniciaDatos() {
		String numAgencia = datosGenerales.getAgenciaTarjetas() != null
				&& !datosGenerales.getAgenciaTarjetas().isEmpty() ? datosGenerales.getAgenciaTarjetas()
						: datosGenerales.getFormBeanUser().getAgencia().getReferencia();

		FirmasOperations operations = (FirmasOperations) SpringApplicationContext.getBean("firmasOperations");

		this.tarjetasFirma = operations.findFirmas(numAgencia);

		months = new TreeMap<String, String>();
		years = new TreeMap<String, String>();

		operationCard.cargaParametrosIniciales(months, years);
		refCode = operationCard.getCodigoReferencia();

		// llena pais - estado
		mapPaisEstado = VariablesApp.getFirmasPaisEstado();
		paises = new ArrayList<String>(mapPaisEstado.keySet());
		estados = new ArrayList<FirmasEstadoVo>(mapPaisEstado.get("MX"));

	}

	protected void send3Dsecure() {
		try {

			String html3d = operationCard.html3Dsecure(payment);
			FacesContextUtils.getSession().setAttribute("paymentFlow", "Reserva");
			FacesContextUtils.getSession().setAttribute("datosTarjeta", payment);
			logger.debug("Ejecutando html3DSecure.....");

			PrimeFaces.current().executeScript(html3d);

			Thread.sleep(1000);

			PrimeFaces.current().executeScript("document.forms['form1'].submit()");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	protected void sendSafeKey() {
		try {

			GenericResponse respInitiation = safekey.checkEnrollment(payment);
			PagoTarjeta pago = new PagoTarjeta();
			pago.registraRespuestaSolicitud(payment, null, hotelSelect.getGlobalizerType().toInt(),
					PaymentPlataformEnum.SAFE_KEY.name() + "_CHECK", respInitiation);

			if (respInitiation.getCodeError() == HttpStatus.SC_OK) {
				Response3DSecure respPayer = safekey.secureAthenticationPayer(payment);
				pago.registraRespuestaSolicitudAuthentication(payment, null, hotelSelect.getGlobalizerType().toInt(),
						PaymentPlataformEnum.SAFE_KEY.name() + "_AUTHPAYER", respPayer);
				if (respPayer.getCode() == HttpStatus.SC_OK) {

					if (respPayer.getUrlAction() == null) {
						FacesContextUtils.getSession().setAttribute("paymentFlow", "Reserva");
						FacesContextUtils.getSession().setAttribute("datosTarjeta", payment);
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
						logger.debug("Guardando Respuesta  SafeKey3D en BD.....");
						HtsPagos3d recordSave = repoPagos.save(record);
						id = String.valueOf(recordSave.getId());

						HtsPagos3d recordConsulta = repoPagos.findByIdAndEstatus(recordSave.getId(), "AC");
						HttpSession session = FacesContextUtils.getSession();
						String paymentFlow = (String) session.getAttribute("paymentFlow"); 
						// flujo de creacion de reserva
						if ("Reserva".contentEquals(paymentFlow)) {
							HotelBean hotel = (HotelBean) session.getAttribute("hotelSelect");
							FacesContextUtils.getSession().setAttribute("record3dId", id);
							String path = FacesContext.getCurrentInstance().getExternalContext()
									.getApplicationContextPath();
							FacesContext.getCurrentInstance().getExternalContext()
									.redirect(path + "/" + hotel.getGlobalizerType().redirectPayment());
						}
					} else {

						FacesContextUtils.getSession().setAttribute("paymentFlow", "Reserva");
						FacesContextUtils.getSession().setAttribute("datosTarjeta", payment);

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
	}

	protected void procesa3Dsecure(HuespedInfo huesped) {

		HttpServletRequest request = FacesContextUtils.getRequest();
		Map<String, String[]> paramMap = request.getParameterMap();
		String paRes = request.getParameter("response.gatewayRecommendation");
		boolean isSafeKey = false;
		boolean is3dSecure = false;

		Object idRecord = FacesContextUtils.getSession().getAttribute("record3dId");
		logger.debug("ESTE ES EL ID DEL LOCALIZADOR " + idRecord);
		HtsPagos3dRepository repoPagos = (HtsPagos3dRepository) SpringApplicationContext
				.getBean("htsPagos3dRepository");
		HtsPagos3d record = idRecord != null ? repoPagos.findByIdAndEstatus(Integer.parseInt((String) idRecord), "AC")
				: null;
		if (record != null) {
			if ("AMEX".equals(record.getTipo())) {
				isSafeKey = true;
			}
			if ("BANK".equals(record.getTipo())) {
				is3dSecure = true;
			}
		}
		logger.debug("SAFEKEY: " + isSafeKey);
		logger.debug("BANK: " + is3dSecure);
		if (is3dSecure) {

			Tpv3dBankResponse resp3d = new Gson().fromJson(record.getDatos(), Tpv3dBankResponse.class);
			logger.debug("Comenzando proceso de confirmacion Cybersource Pago.....");
			GenericResponse resp = new GenericResponse();
			resp.setMessage(resp3d.getStatus());
			PagoTarjeta pago = new PagoTarjeta();

			if ("200".equals(resp3d.getStatus())) {
				// envia a crear reservacion

				payment.setXid(resp3d.getXid());
				payment.setCavv(resp3d.getCavv());
				payment.setBankType("MC");
				payment.setStatus3D(resp3d.getStatus());
				payment.setEci(resp3d.getEci());

				// guarda informacion de 3d secure en la base de datos
				resp.setResponseMessage2(resp3d.toString());

				pago.registraRespuestaSolicitud(payment, null, hotelSelect.getGlobalizerType().toInt(),
						PaymentPlataformEnum.SECURE_3D.name(), resp);

				if (SUCCESS.equals(confirmaReserva(huesped))) {
					FacesContextUtils.getSession().removeAttribute("record3dId");
					redirectSuccess();
				}
			} else {
				operationCard.procesaError3D(resp, resp3d.getStatus());
				pago.registraRespuestaSolicitud(payment, null, hotelSelect.getGlobalizerType().toInt(),
						PaymentPlataformEnum.SECURE_3D.name(), resp);
				// RequestContext.getCurrentInstance().scrollTo("formHoteles:messages");
				PrimeFaces.current().scrollTo("formHoteles:estadoId");
			}
		} else if (isSafeKey) {

			Tpv3dAmexResponse resp3d = new Gson().fromJson(record.getDatos(), Tpv3dAmexResponse.class);
			logger.debug("Comenzando proceso de confirmacion SafeKey Pago.....");
			GenericResponse resp = new GenericResponse();
			PagoTarjeta pago = new PagoTarjeta();
			payment.setTransactionId(resp3d.getTransaction());
			payment.setSafeKeyId(resp3d.getTransaction());
			resp = safekey.processResult(payment, paRes);
			if (resp.getCodeError() == HttpStatus.SC_OK) { // guarda informacion de Safekey en la base de datos
				if (resp.getResponseMessage2() == null) {
					resp.setResponseMessage2(paRes);
				}
				pago.registraRespuestaSolicitudPayer(payment, null, hotelSelect.getGlobalizerType().toInt(),
						PaymentPlataformEnum.SAFE_KEY.name(), resp);

				if (resp.getCodeError() == HttpStatus.SC_OK) { // envia a crear reservacion
					if (SUCCESS.equals(confirmaReserva(huesped))) {
						// revisar si aqui al momento de pagar la reserva se puede resetear las
						// propiedades de los variables para reserva
						FacesContextUtils.getSession().removeAttribute("record3dId");
						redirectSuccess();
					}
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getMessage(), "");
					FacesContext.getCurrentInstance().addMessage(null, message);
					pago.registraRespuestaSolicitudPayer(payment, null, hotelSelect.getGlobalizerType().toInt(),
							PaymentPlataformEnum.SAFE_KEY.name(), resp);
					PrimeFaces.current().scrollTo("formHoteles:estadoId");
				}
			} else {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
						"Rechazado por SafeKey " + resp.getMessage(), "");
				FacesContext.getCurrentInstance().addMessage(null, message);
				pago.registraRespuestaSolicitud(payment, null, hotelSelect.getGlobalizerType().toInt(),
						PaymentPlataformEnum.SAFE_KEY.name(), resp);
				PrimeFaces.current().scrollTo("formHoteles:estadoId");

			}

		}

	}

	public void reviewCard() {
		isBbva = false;
		if (payment.getCreditCard().startsWith("3")) {
			selectCardType("AX");
		} else if (payment.getCreditCard().startsWith("4")) {
			selectCardType("VISA");
			if (payment.getCreditCardNoSpace().startsWith("415231")) {
				isBbva = true;
			}
		} else if (payment.getCreditCard().startsWith("5")) {
			selectCardType("MC");
		}
	}

	public void selectCardType(String cardType) {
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

		operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(),
				datosGenerales.getCargoServicioElegido());
	}

	public void redirectSuccess() {

		try {
			String path = FacesContext.getCurrentInstance().getExternalContext().getApplicationContextPath();
			FacesContext.getCurrentInstance().getExternalContext().redirect(path + "/resultReserva.jsf");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public void updatePayer() {
		operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(),
				datosGenerales.getCargoServicioElegido());
	}

	public void updateCardTypeFirma() {

		if ("CON_FIRMA_AG".equals(payment.getCardTypeFirma())) {
			operationCard.onCardTypeFirmaSelect(payment, estados, tarjetasFirmaAgencia);
		} else {
			operationCard.onCardTypeFirmaSelect(payment, estados, tarjetasFirma);
		}
		operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(),
				datosGenerales.getCargoServicioElegido());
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

		operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(),
				datosGenerales.getCargoServicioElegido());
	}

	public void updateInstallments() {
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(),
				datosGenerales.getCargoServicioElegido());
	}

	public void updatePayType() {

		if ("PT".equals(payment.getType())) {
			operationCard.updatePayType(payment);
			operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(),
					datosGenerales.getCargoServicioElegido());
		}
//		else if("DT".equals(payment.getType())){
//			//deposito Transferencia
//			
//			operationCard.updatePayType(payment);
//			operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(), datosGenerales.getCargoServicioElegido());
//		}else{
//			operationCard.updatePayType(payment);
//			operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx(), datosGenerales.getCargoServicioElegido());
//			
//			Double precioPublicoNew = RateService.addBankCharge(hotelSelect.getPrecioAgenciaMx(), datosManaged.getCargoServicioElegido());
//		}
	}

	// parche para la forma de pago Deposito/transferencia
	public Double getMontoTotalTransferencia() {

		if ("DT".equals(payment.getType()) && datosGenerales.getCargoServicioElegido() > 0d) {
			Double tipoCambio = getTipoCambio(hotelSelect.getMoneda());
			return BasicFunctions.getDecimal(2,
					RateService.publicRateAgency(hotelSelect.getPrecioAgenciaMx(), datosGenerales.getComisionRestel())
							* tipoCambio);

		}
		return hotelSelect.getPrecioTotalMx();
	}

	private double getTipoCambio(String moneda) {
		if (moneda != null && !moneda.isEmpty()) {
			if ("MXN".equals(moneda)) {
				return 1;
			} else if ("USD".equals(moneda)) {
				return datosGenerales.getTipoCambio();
			}
		}
		return 0;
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

	public AgenciaConvert getAgenciaConvert() {

		agenciaConvert.setDatosSelect(agenciasInicial);

		return agenciaConvert;
	}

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

				// ultimaBusqueda = DconAgenciaDao.searchLikeClient(filtro);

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

//			FirmasExpRepository repoFirmasExp =(FirmasExpRepository)SpringApplicationContext.getBean("firmasExpRepository");
//			List<FirmasExpModelo> listFirmas = repoFirmasExp.findByNumClienteAndEstatusRegistroOrderByIdDesc(refAgencia, FirmasExpModelo.REGISTRO_AC);
//			
//			
//			FirmasOperations operations = new FirmasOperations();
//			this.tarjetasFirmaAgencia = new ArrayList<FirmasData>();
//			
//			for(FirmasExpModelo firmaDb : listFirmas) {
//				
//				FirmasData firma = operations.transform(firmaDb);
//				if("VI".equals(firma.getTipo()) || "CA".equals(firma.getTipo()) || "AX".equals(firma.getTipo())){
//					if(firma.getEstatus().equals("ACTIVA")) {
//						this.tarjetasFirmaAgencia.add(firma);
//					}
//				}
//			}

			FirmasOperations operations = (FirmasOperations) SpringApplicationContext.getBean("firmasOperations");

			this.tarjetasFirmaAgencia = operations.findFirmas(refAgencia);
		}
		return "";
	}

	public String getTxtBtnNext() {
		if ("PT".equals(payment.getType())) {
			return "Pagar reservación";
		} else if ("PC".equals(payment.getType())) {
			return "Pagar reservación";
		} else if ("CPC".equals(payment.getType())) {
			return "Pagar reservación";
		}
		return "Crear reservación";
	}

	public Boolean getIsBbva() {
		return isBbva;
	}

	public void setIsBbva(Boolean isBbva) {
		this.isBbva = isBbva;
	}

	public HotelBean getHotelSelect() {
		return hotelSelect;
	}

	public PaymentData getPayment() {
		return payment;
	}

	public void setPayment(PaymentData payment) {
		this.payment = payment;
	}

	public DataView getDataView() {
		return dataView;
	}

	public void setDataView(DataView dataView) {
		this.dataView = dataView;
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

	public List<FirmasData> getTarjetasFirma() {
		return tarjetasFirma;
	}

	public void setTarjetasFirma(List<FirmasData> tarjetasFirma) {
		this.tarjetasFirma = tarjetasFirma;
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

	public String getRefAgencia() {
		return refAgencia;
	}

	public void setRefAgencia(String refAgencia) {
		this.refAgencia = refAgencia;
	}

	public String getRefCode() {
		return refCode;
	}

	public void setRefCode(String refCode) {
		this.refCode = refCode;
	}

	public List<String> getPaises() {
		return paises;
	}

	public void setPaises(List<String> paises) {
		this.paises = paises;
	}

	public List<FirmasEstadoVo> getEstados() {
		return estados;
	}

	public void setEstados(List<FirmasEstadoVo> estados) {
		this.estados = estados;
	}

	public UsuarioSesion getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioSesion usuario) {
		this.usuario = usuario;
	}
}
