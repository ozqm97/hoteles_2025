package com.contravel.managed;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.httpclient.NameValuePair;
import org.apache.log4j.Logger;
import org.primefaces.model.DefaultStreamedContent;
import org.primefaces.model.StreamedContent;
import org.tempuri.Bookings;
import org.tempuri.xml.hd.book.reservation.booking.Booking;
import org.tempuri.xml.hd.cancellation.Book;
import org.tempuri.xml.hd.cancellation.ResponseBook;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.ReservaDataModel;
import com.contravel.data.ReservacionBean;
import com.contravel.data.app.AmexPayResponse.Response;
import com.contravel.data.app.CataConfirma;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.app.PoliticaCanBean;
import com.contravel.database.logic.HConHuespedDao;
import com.contravel.database.logic.HConHuespedVo;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.HConPosterioresVo;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.HTSPagosDao;
import com.contravel.database.logic.HTSPagosVo;
import com.contravel.database.logic.HtsHabitacionDao;
import com.contravel.database.logic.HtsHabitacionVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.email.EmailService;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailRS;
import com.contravel.globalizer.hotelbeds.cancel.BookingCancellationRS;
import com.contravel.globalizer.hoteldo.cancel.output.CancelItineraryHotelResult;
import com.contravel.globalizer.hoteldo.info.ItineraryResponse;
import com.contravel.globalizer.restel.cancelacion.output.ParametrosResCancela;
import com.contravel.globalizer.restel.cancelacion.output.RespuestaResCancela;
import com.contravel.globalizer.restel.inforeserva.output.RESERVA;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.iris.VerificaCredito;
import com.contravel.service.BonoHoteles;
import com.contravel.service.PagosContravel;
import com.contravel.service.RateService;
import com.contravel.service.dao.hbeds.BookingInfoDao;
import com.contravel.service.dao.hbeds.CancellBookingDao;
import com.contravel.service.dao.hoteldo.CancelarReservaHotelDo;
import com.contravel.service.dao.hoteldo.InfoReservaHotelDo;
import com.contravel.service.dao.restel.CancelarRestelDao;
import com.contravel.service.dao.restel.GastosCancelacionRestelDao;
import com.contravel.service.dao.restel.InfoReservaRestelDao;
import com.contravel.service.mpago.ConnectionServicePago;
import com.contravel.utils.BasicFunctions;
import com.mysql.cj.x.protobuf.MysqlxConnection.Close;

import es.juniper.www.webservice._2007.JP_BookingRS;
import es.juniper.www.webservice._2007.JP_Holder;
import es.juniper.www.webservice._2007.JP_Pax;

import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.TipoMontoPagadoEnum;
import com.contravel.lang.VariablesApp;

public class ConsultaReservas2 implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private UsuarioSesion usuario;

	public static final Logger logger = Logger.getLogger(ConsultaReservas2.class);

	public static final int BUSQUEDA_CLAVE = 1;

	public static final int BUSQUEDA_NOMBRE = 2;

	public static final int BUSQUEDA_FECHA = 3;

	public static final int BUSQUEDA_ORDEN_PAGO = 4;

	public static final int BUSQUEDA_FECHA_RESERVA = 5;

	public static String SUCCESS = "send-restel-success";

	public static String REGRESAR = "send-back";

	public static String SEND_PAYMENT_CC = "send-payment-cc";

	private ReservaDataModel reservaDataModel;

	private String claveReserva;

	private Date fchEntrada;

	private Date fchSalida;

	private ReservacionBean reservaSelect;

	private DatosGeneralesManaged datosForm;

	private boolean creditFunction;

	private static CancelarRestelDao cancelRs = new CancelarRestelDao();

	private static CancelarReservaHotelDo cancelHd = new CancelarReservaHotelDo();

	private static CancellBookingDao cancelHbeds = new CancellBookingDao();

	private int optSelect = 1;

	private String correoMercadop;

	private boolean detallesAgencia;

	private boolean formasPago;

	private EmailService emailService;

	private String cancelCost;

	private CreditoDaoJdbc creditoDao = new CreditoDaoJdbc();

	private boolean muestraPagoCreidto;

	private String paymentType;

	private Double creditoDisponible;

	private long lastSearchCredit;

	public Boolean tipoPlat = false;

	public ConsultaReservas2() {
		HttpSession session = FacesContextUtils.getSession();

		if (session == null) {
			try {
				FacesContext.getCurrentInstance().getExternalContext().redirect("./inicio.jsf");
				logger.debug("Se termino la session");
				return;
			} catch (IOException e) {
				e.printStackTrace();
			}
		}

		sesionValida();

		try {
			if (creditoDao.verificarCredito(datosForm.getFormBeanUser().getUsuario(),
					datosForm.getFormBeanUser().getPassword(), new BigDecimal(100))) {
				muestraPagoCreidto = true;
			}

			// muestraPagoCreidto = true;
		} catch (Exception e) {
			logger.debug("", e);
		}

	}

//	@PostConstruct
//	public void postConstruccion(){
//		
//		CataConfirma conf = null;
//		Object obj = FacesContextUtils.getSession().getAttribute("CataConfirmaInit");
//		
//		if(obj!=null){
//			conf = (CataConfirma)obj;
//			claveReserva = conf.getIdentificador();
//			busqueda();
//			FacesContextUtils.getSession().removeAttribute("CataConfirmaInit");
//		}
//		//formBeanUser.getUsua();
//	}

	public void setReserva(String cveReserva) {

	}

	public String confirmar() {

		try {

			double montoTotal = 0.0;

			try {
				montoTotal = reservaSelect.getReserva().getPrecioTotalMx();
//				if(TipoMontoPagadoEnum.TYPE_PUBLICO_SIN_CB.toString().equals(reservaSelect.getTipoMontoSelect())){
//					montoTotal = reservaSelect.getPrecioCobro();
//				}

			} catch (Exception e) {
				e.printStackTrace();
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingrese un valor valido ",
						"" + montoTotal);
				FacesContext.getCurrentInstance().addMessage(null, message);
				return "";
			}

			boolean update = HConReservationsDao.updateStatus(reservaSelect.getReserva().getCveReservacion(),
					reservaSelect.getReserva().getCvePlataforma(), StatusReservaEnum.STATUS_PAID);
			if (!update) {
				update = HConReservationsDao.updateStatus(reservaSelect.getReserva().getCveReservacion(),
						reservaSelect.getReserva().getCvePlataforma(), StatusReservaEnum.STATUS_PAID);
			}

			if (update) {
				// actualiza el precio antes de realizar la busqueda nuevamente

				if (StatusReservaEnum.STATUS_CONFIM == reservaSelect.getReserva().getStatusReserva()) {
//					boolean update = HConReservationsDao.updateConcatData(reservaSelect.getReserva().getCveReservacion(), reservaSelect.getReserva().getCvePlataforma(), HConReservationsDao.FIELD_PARAMS, "|PAGO_CREDITO="+reservaSelect.getReserva().getPrecioTotalMx()+"|CONFIRMPAGO_CONTRAVEL="+usuario.getUsua());
//					if(!update){
//						update = HConReservationsDao.updateConcatData(reservaSelect.getReserva().getCveReservacion(), reservaSelect.getReserva().getCvePlataforma(), HConReservationsDao.FIELD_PARAMS, "|PAGO_CREDITO="+reservaSelect.getReserva().getPrecioTotalMx()+"|CONFIRMPAGO_CONTRAVEL=true");
//					}

					// recalcula la comision en caso de que se haya modificado el precio
					if (reservaSelect.isModificaPrecio()) {
						double tipoCambio = getTipoCambio(reservaSelect.getReserva().getCurrency());
						double precioNetoMx = Double.parseDouble(reservaSelect.getReserva().getPrecioResponse())
								* tipoCambio;
						// double comision = 100-(precioNetoMx*100/montoTotal);

						double comision = RateService.calculatePercentMarkup(precioNetoMx, montoTotal);

						double dif = Math.abs(reservaSelect.getReserva().getComision() - comision);
						logger.debug("Valida cambio en comision:" + reservaSelect.getReserva().getComision() + " "
								+ comision + " - Diferencia:" + dif);
						if (dif > 0.1) {
							HConReservationsDao.updateField(reservaSelect.getReserva().getCveReservacion(),
									reservaSelect.getReserva().getCvePlataforma(), HConReservationsDao.FIELD_COMISION,
									String.format("%.2f", comision));
						}

					}

					// registra el pago con credito
					HTSPagosVo pago = new HTSPagosVo();
					pago.setCveReservacion(reservaSelect.getReserva().getCveReservacion());
					pago.setCvePlataforma(reservaSelect.getReserva().getCvePlataforma());
					pago.setTipoPago("CONFIRMACION");
					pago.setStatusPago(StatusReservaEnum.STATUS_PAID.toString());
					pago.setPrecioFinal("" + montoTotal);
					pago.setPrecioAgencia(reservaSelect.getReserva().getPagoAgenciaMx());

					if (TipoMontoPagadoEnum.TYPE_AGENCIA.toString().equals(reservaSelect.getTipoMontoSelect())) {
						pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_AGENCIA.getName());
						// pago.setPrecioCobro(reservaSelect.getPrecioCobro()+"");
					} else {
						pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_PUBLICO.getName());
						// pago.setPrecioCobro(reservaSelect.getPrecioCobro()+"");
					}
					pago.setPrecioCobro(reservaSelect.getPrecioCobro() + "");
					pago.setCurrency("MXN");
					pago.setConfirmo(usuario.getUsuario());
					pago.setFchOperacion(new Date(System.currentTimeMillis()));

					if (!HTSPagosDao.insertRecord(pago)) {
						update = HTSPagosDao.insertRecord(pago);
					}
				}

				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Confirmación de pago correcta",
						"");
				FacesContext.getCurrentInstance().addMessage(null, message);
				logger.debug("ConfirmacionPAGO:" + reservaSelect.getReserva().getCveReservacion() + " Plat:"
						+ reservaSelect.getReserva().getCvePlataforma() + " User:" + usuario.getUsuario());
				busqueda();
			} else {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
						"Error confirmar pago de la reserva", "");
				FacesContext.getCurrentInstance().addMessage(null, message);
			}

		} catch (Exception e) {

			e.printStackTrace();
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error confirmar pago de la reserva",
					"");
			FacesContext.getCurrentInstance().addMessage(null, message);
		}

		return "";
	}

	public void updateRate(ReservacionBean reservaSelect) {

		if (TipoMontoPagadoEnum.TYPE_AGENCIA.toString().equals(reservaSelect.getTipoMontoSelect())) {
			reservaSelect.setPrecioCobro(Double.parseDouble(reservaSelect.getReserva().getPagoAgenciaMx()));
		}
//		else if(TipoMontoPagadoEnum.TYPE_PUBLICO_SIN_CB.toString().equals(reservaSelect.getTipoMontoSelect())){
//			reservaSelect.setPrecioCobro(reservaSelect.getPrecioSinCargoBancario());
//		}
		else {
			reservaSelect.setPrecioCobro(reservaSelect.getReserva().getPrecioTotalMx());
		}
	}

	public void costoCancelacion() {

		HConReservationsVo reserva = reservaSelect.getReserva();
		cancelCost = "";

		HConPosterioresVo posterior = reservaSelect.getPosterior();
		boolean verificaCosto = false;

		if (posterior != null) {
			Date fechaLimite = posterior.getFechaLimite();
			Date fechaActual = new Date(System.currentTimeMillis());
			if (fechaLimite != null && fechaActual.after(fechaLimite)) {
				verificaCosto = true;
			}
		}
	}

	public String cancelar() {

		logger.debug("Cancelacion de reserva");
		HConReservationsVo reserva = reservaSelect.getReserva();

		try {
			if (reserva != null && reserva.getCvePlataforma() == HotelPlataformEnum.TYPE_RS.toInt()) {
				logger.info("Cancelacion Restel:" + reserva);
				RespuestaResCancela response = cancelRs.executeAction(reserva.getCveReservacion(),
						reserva.getParams().get("localizador_corto"));
				ParametrosResCancela params = response.getParametros();

				if (params == null) {
					response = cancelRs.executeAction(reserva.getCveReservacion(),
							reserva.getParams().get("localizador_corto"));
					params = response.getParametros();
				}

				String estado = params.getEstado();

				if (estado != null && "09".equals(estado)) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO,
							"" + params.getLocalizadorBaja(), "");
					FacesContext.getCurrentInstance().addMessage(null, message);
				}
				if (estado != null && "00".equals(estado)) {

					HConReservationsDao.updateStatus(reserva.getCveReservacion(), HotelPlataformEnum.TYPE_RS.toInt(),
							StatusReservaEnum.STATUS_CANCEL);
					HConReservationsDao.updateConcatData(reserva.getCveReservacion(),
							HotelPlataformEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS,
							"|" + params.getLocalizadorBaja());

					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Reservacion cancelada", "");
					FacesContext.getCurrentInstance().addMessage(null, message);

				} else {
					response = cancelRs.executeAction(reserva.getCveReservacion(),
							reserva.getParams().get("localizador_corto"));
					params = response.getParametros();
					estado = params.getEstado();
					if (estado != null && "00".equals(estado)) {

						HConReservationsDao.updateStatus(reserva.getCveReservacion(),
								HotelPlataformEnum.TYPE_RS.toInt(), StatusReservaEnum.STATUS_CANCEL);
						HConReservationsDao.updateConcatData(reserva.getCveReservacion(),
								HotelPlataformEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS,
								"|" + params.getLocalizadorBaja());

						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Reservacion cancelada",
								"");
						FacesContext.getCurrentInstance().addMessage(null, message);

					} else {
						logger.debug("No se pudo cancelar reserva:" + reserva.getCveReservacion() + ":"
								+ params.getLocalizadorBaja());
					}
				}
			} else if (reserva != null && reserva.getCvePlataforma() == HotelPlataformEnum.TYPE_BD.toInt()) {

				logger.info("Cancelacion HotelDo:" + reserva);

				InfoReservaHotelDo infoReserva = datosForm.getInfoReservaHdDao();

				org.tempuri.xml.hd.book.reservation.Bookings infoRes = infoReserva.getReservaInfo(reserva);

				if (infoRes != null) {

					if (infoRes.getError() != null && infoRes.getError().getDescription() != null) {

						logger.debug("Error al recuperar:" + infoRes.getError().getDescription());

						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
								infoRes.getError().getDescription(), "");
						FacesContext.getCurrentInstance().addMessage(null, message);

					} else if (infoRes.getBooking() != null && infoRes.getBooking().size() > 0) {

//						StatusReservaEnum statusRes = null;
//						
//						statusRes = StatusReservaEnum.toStatusTypeHd(infoRes.getBooking()[0].getBookingState(),infoRes.getBooking()[0].getPaymentState());

						StringBuffer buf = new StringBuffer();

						if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL) {
							ResponseBook response = cancelHd.executeAction(infoRes, usuario);

							boolean cancelComplete = true;

							if (response != null) {
									if ("CA".equals(response.getBook().getStatus())) {

										HConReservationsDao.updateConcatData(reserva.getCveReservacion(),
												HotelPlataformEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS,
												"|" + response.getBook().getStatus() + ":"
														+ response.getBook().getNumber() + "-"
														+ response.getBook().getConsecutive());

										buf.append(response.getBook().getNumber() + "-"
												+ response.getBook().getConsecutive() + " Cancelada. \n");

									} else if (response != null && response.getError() != null) {

										if ("106".equals(response.getError().getId())) {
											buf.append("Cancelada anteriormente. \n");
											logger.debug("Cancelada anteriormente: " + response.getError().getId()
													+ " " + response.getError().getDescription());
										} else {
											buf.append(response.getError().getDescription() + " \n");
											logger.debug(response.getError().getId() + " "
													+ response.getError().getDescription());
											cancelComplete = false;
										}
									} else {
										buf.append(
												"No se pudo cancelar reserva: " + reserva.getCveReservacion() + ". \n");
										logger.debug("No se pudo cancelar reserva:" + reserva.getCveReservacion());
										cancelComplete = false;
									}
							} else {
								buf.append("Error al cancelar reserva, favor de llamar a OPERADORA. ");
								logger.debug(
										"No se pudo cancelar reserva Respuesta Null:" + reserva.getCveReservacion());
								cancelComplete = false;
							}
							if (cancelComplete) {
								HConReservationsDao.updateStatus(reserva.getCveReservacion(),
										HotelPlataformEnum.TYPE_BD.toInt(), StatusReservaEnum.STATUS_CANCEL);
							}

						}

						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "", buf.toString());
						FacesContext.getCurrentInstance().addMessage(null, message);
					}
				}

			} else if (reserva != null && reserva.getCvePlataforma() == HotelPlataformEnum.TYPE_HB.toInt()) {
				logger.info("Cancelacion Hotelbeds:" + reserva);
				GenericResponse response = cancelHbeds.executeAction(reserva, usuario.getUsuario());

				if (response.getCodeError() == 200) {
					BookingCancellationRS cancel = (BookingCancellationRS) response.getObjectResponse();
					StatusReservaEnum status = StatusReservaEnum.toStatusTypeHbeds(cancel.getBooking().getStatus());
					if (status != null) {
						HConReservationsDao.updateStatus(reserva.getCveReservacion(),
								HotelPlataformEnum.TYPE_HB.toInt(), status);
					}
					HConReservationsDao.updateConcatData(reserva.getCveReservacion(),
							HotelPlataformEnum.TYPE_HB.toInt(), HConReservationsDao.FIELD_PARAMS,
							"|" + cancel.getBooking().getCancellationReference());
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO,
							"Reservacion cancelada, referencia: " + cancel.getBooking().getCancellationReference(), "");
					FacesContext.getCurrentInstance().addMessage(null, message);
				} else {
					Object obj = response.getObjectResponse();
					if (obj != null && obj instanceof BookingCancellationRS) {
						BookingCancellationRS cancel = (BookingCancellationRS) obj;
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
								"Error al cancelar: " + cancel.getError().getMessage(), "");
						FacesContext.getCurrentInstance().addMessage(null, message);
					} else {
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, response.getMessage(), "");
						FacesContext.getCurrentInstance().addMessage(null, message);
					}
				}
			}

		} catch (Exception e) {
			logger.error("Error al cancelar:" + reserva.getCveReservacion() + ":", e);
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Error al cancelar: " + reserva.getCveReservacion(), "");
			FacesContext.getCurrentInstance().addMessage(null, message);
		}
		busqueda();

		return "";
	}

	public String quitarConfirmacion() {

		try {
			HConReservationsDao.updateStatus(reservaSelect.getReserva().getCveReservacion(),
					reservaSelect.getReserva().getCvePlataforma(), StatusReservaEnum.STATUS_CONFIM);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return "";
	}

	public void pagaReservaMercado() {
		HttpSession session = FacesContextUtils.getSession();
		HttpServletRequest request = FacesContextUtils.getRequest();
		String path = request.getContextPath();

		if (session == null) {
			try {
				logger.error("Se termino la session, redirect:");
				FacesContext facesContext = FacesContext.getCurrentInstance();
				ExternalContext externalContext = facesContext.getExternalContext();
				externalContext.redirect(path + "/busqueda.jsf");
				facesContext.getPartialViewContext().setRenderAll(true);
				facesContext.renderResponse();
				// response.sendRedirect("/inicio.xhtml");
				return;

			} catch (Exception ex) {
				logger.error("Error al redirigir session terminada:", ex);
			}
		} else {
			try {

				if (correoMercadop != null && !correoMercadop.isEmpty()) {

					logger.error("Redirigiendo MercadoPago:");
					FacesContext facesContext = FacesContext.getCurrentInstance();
					ExternalContext externalContext = facesContext.getExternalContext();

					String context = request.getRequestURL().toString();

					GenericResponse response = urlMercadoPago(context);

					if (response.getCodeError() == 200) {

						CataConfirma conf = new CataConfirma();
						conf.setIdentificador(reservaSelect.getReserva().getCveReservacion());
						conf.setGlobalizer(reservaSelect.getPlataforma());
						FacesContextUtils.getSession().setAttribute("CataConfirmaInit", conf);

						externalContext.redirect(response.getMessage());
						facesContext.getPartialViewContext().setRenderAll(true);
						facesContext.renderResponse();
					} else {
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "No se pudo redireccionar",
								"Intente nuevamente");
						FacesContext.getCurrentInstance().addMessage(null, message);
					}
					return;
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Ingrese un correo valido", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
				}

			} catch (Exception ex) {
				logger.error("Error Redirigiendo MercadoPago:", ex);
			}
		}

	}

//	private GenericResponse urlMercadoPago(String path){
//		ConnectionServicePago servicePago = new ConnectionServicePago();
//		
//		//HConReservationsVo reserva = reservation.getReserva();
//		
//		NameValuePair producto = new NameValuePair("producto",reservation.getCveReservacion()+":"+reservation.getNomHotel());
//		NameValuePair moneda = new NameValuePair("moneda","MXN");
//		NameValuePair urlRegreso = new NameValuePair("urlregreso",path);
//		NameValuePair email = new NameValuePair("email",posteriores.getCorreoAgencia());
//		
//		TipoPagoEnum tipoPago = TipoPagoEnum.toEnum(pagoTipo);
//		
//		NameValuePair monto = null;
//		if(TipoPagoEnum.TYPE_PUBLICO_CON_EXTRA == tipoPago){
//			monto = new NameValuePair("monto", reservation.getPrecioMercadop());
//		}else if(TipoPagoEnum.TYPE_AGENCIA_CON_EXTRA == tipoPago){
//			monto = new NameValuePair("monto", reservation.getPrecioMercadopAgencia());
//		}else if(TipoPagoEnum.TYPE_AGENCIA == tipoPago){
//			monto = new NameValuePair("monto", reservation.getPagoAgencia());
//		}else if(TipoPagoEnum.TYPE_PUBLICO == tipoPago){
//			monto = new NameValuePair("monto", reservation.getPrecioTotalMx());
//		}
//		
//		NameValuePair plat = new NameValuePair("info",reservation.getCvePlataforma()+":"+reservation.getPrecioTotalMx()+":"+formBeanUser.getUsua()+":"+tipoPago.getName()+":"+reservation.getPagoAgencia());
//		
//		NameValuePair[] params = new NameValuePair[] {monto,producto,moneda,urlRegreso,plat,email};
//		
//		return servicePago.invoke(VariablesApp.getUrlPagos()+ConnectionServicePago.URL_SERVICE_SERVLET,params , "POST");
//	}

	private GenericResponse urlMercadoPago(String path) {
		ConnectionServicePago servicePago = new ConnectionServicePago();

		HConReservationsVo reserva = reservaSelect.getReserva();
		NameValuePair monto = new NameValuePair("monto", reservaSelect.getReserva().getPrecioMercadop());
		NameValuePair producto = new NameValuePair("producto",
				reserva.getCveReservacion() + ":" + reserva.getNomHotel());
		NameValuePair moneda = new NameValuePair("moneda", "MXN");
		NameValuePair urlRegreso = new NameValuePair("urlregreso", path);
		NameValuePair email = new NameValuePair("email", correoMercadop);
		NameValuePair plat = new NameValuePair("info",
				reserva.getCvePlataforma() + ":" + reservaSelect.getReserva().getPrecioTotalMx() + ":"
						+ usuario.getUsuario() + ":" + TipoMontoPagadoEnum.TYPE_PUBLICO.getName() + ":"
						+ reservaSelect.getReserva().getPagoAgenciaMx());

		NameValuePair[] params = new NameValuePair[] { monto, producto, moneda, urlRegreso, plat, email };

		return servicePago.invoke(VariablesApp.getUrlPagos() + ConnectionServicePago.URL_SERVICE_SERVLET, params,
				"POST");
	}

	public ReservacionBean fillData(HConReservationsVo reserva, HConHuespedVo huesped, HConPosterioresVo posterior) {

		ReservacionBean bean = new ReservacionBean();

		bean.setPlataforma(HotelPlataformEnum.toEnum(reserva.getCvePlataforma()));
		HotelPlataformEnum globalizer = HotelPlataformEnum.toEnum(reserva.getCvePlataforma());

//		bean.setUrlImage(globalizer == GlobalizerTypeEnum.TYPE_BD ? "/image/logo_hoteldo_min1.png": 
//			(globalizer == GlobalizerTypeEnum.TYPE_RS? "/image/logo_restel_min2.png":
//				(globalizer == GlobalizerTypeEnum.TYPE_HB ? "/image/logo-hotelbeds_min1.png":"")));

		bean.setUrlImage(globalizer.getPlataformaImgIco());

		bean.setIdReserva(reserva.getCveReservacion() + "_" + reserva.getCvePlataforma());
		bean.setReserva(reserva);
		bean.setTitular(huesped);
		bean.setPosterior(posterior != null ? posterior : new HConPosterioresVo());

		return bean;

	}

	private boolean sesionValida() {
		HttpSession session = FacesContextUtils.getSession();

		if (session != null) {
			Object usu = session.getAttribute("usuarioSesionForm");
			datosForm = (DatosGeneralesManaged) FacesContextUtils.getSession().getAttribute("datosGenerales");
			if (usu != null) {
				usuario = (UsuarioSesion) usu;
				// detallesAgencia = usuario.getAgencia().isAccesos();
				if (usuario.getAgencia().isAccesos()) {
					// usuario.getAgencia().setAccesos(false);
				}
			}

			creditFunction = Boolean.parseBoolean(VariablesApp.getParameterInmediate("ACTIVA_CREDITO_HD"));

			emailService = new EmailService();

			formasPago = true;
			return true;
		}
		return false;
	}

	public String busqueda() {
		// System.out.println("clic "+(System.currentTimeMillis()/1000));
		try {
			if (!sesionValida()) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Se termino la session", "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos", message);
				return "";
			}
			// usuario.getAgencia().setAccesos(false);
			List<ReservacionBean> listaReservas = new ArrayList<ReservacionBean>();

			if (optSelect == BUSQUEDA_ORDEN_PAGO) {
				List<HTSPagosVo> pagos = HTSPagosDao.searchByReference(claveReserva);
				if (pagos != null) {
					optSelect = BUSQUEDA_CLAVE;
					claveReserva = pagos.get(0).getCveReservacion();
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN,
							"No hay resultados de la busqueda", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
				}
			}

			if (optSelect == BUSQUEDA_CLAVE) {

				List<HConReservationsVo> listReservas = HConReservationsDao.searchByReservation(claveReserva.trim(),
						usuario.getAgencia().getReferencia(), usuario.getAgencia().isAccesos());

				// si es diferente a soberon viajes
				if (!usuario.getAgencia().isAccesos()) {
					List<HConReservationsVo> listReservas2 = HConReservationsDao.searchByRefAgencia(claveReserva.trim(),
							usuario.getAgencia().getReferencia(), usuario.getAgencia().isAccesos());

					if (listReservas == null) {
						listReservas = listReservas2;
					} else {
						listReservas.addAll(listReservas2);
					}

				}
				if (listReservas != null && !listReservas.isEmpty()) {

					for (HConReservationsVo reserva : listReservas) {

						HConHuespedVo huesped = HConHuespedDao.searchTitularByReserva(reserva.getCveReservacion(),
								reserva.getCvePlataforma());
						HConPosterioresVo posterior = HConPosterioresDao
								.searchMaxByReservation(reserva.getCveReservacion(), reserva.getCvePlataforma());

						ReservacionBean bean = fillData(reserva, huesped, posterior);

						listaReservas.add(bean);

						// if(huesped!=null){
						updateDatosReserva(bean, reserva, huesped, posterior);

						// }

					}
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
							"No hay resultados de la busqueda", "");
					// regresar a otra forma de pago
					FacesContext.getCurrentInstance().addMessage(null, message);
				}

			} else if (optSelect == BUSQUEDA_NOMBRE) {

				if (claveReserva != null && !claveReserva.isEmpty() && claveReserva.length() >= 2) {

					List<HConHuespedVo> listHuesped = HConHuespedDao.searchHuespedByNameApp(claveReserva,
							usuario.getAgencia().getReferencia(), usuario.getAgencia().isAccesos());

					if (listHuesped != null && !listHuesped.isEmpty()) {

						for (HConHuespedVo huesped : listHuesped) {

							// ReservacionBean bean = new ReservacionBean();
							HConReservationsVo reserva = HConReservationsDao
									.searchByReservation(huesped.getCveReservacion(), huesped.getCvePlataforma());

							if (reserva == null) {
								continue;
							}

							HConPosterioresVo posterior = HConPosterioresDao
									.searchMaxByReservation(huesped.getCveReservacion(), huesped.getCvePlataforma());

							ReservacionBean bean = fillData(reserva, huesped, posterior);

							listaReservas.add(bean);

							if (huesped != null) {
								updateDatosReserva(bean, reserva, huesped, posterior);
							}

						}
					} else {
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
								"No hay resultados de la busqueda", "");
						// regresar a otra forma de pago
						FacesContext.getCurrentInstance().addMessage(null, message);
					}
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "El nombre es muy corto", "");
					// regresar a otra forma de pago
					FacesContext.getCurrentInstance().addMessage(null, message);
				}

			} else if (optSelect == BUSQUEDA_FECHA) {

				if (fchEntrada != null && fchSalida != null) {

//					Date inicio = BasicFunctions.stringToDate(fchEntrada, "dd-MMM-yyyy");
//					Date fin = BasicFunctions.stringToDate(fchSalida, "dd-MMM-yyyy");

					int days = BasicFunctions.daysBetweenDatesRound(fchEntrada, fchSalida);
					if (days > 10) {
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
								"Busqueda de fechas debe ser menor a 10 dias");
						FacesContext.getCurrentInstance().addMessage(null, message);

						return "";
					}

					List<HConReservationsVo> listReservas = HConReservationsDao.searchByDates(fchEntrada, fchSalida,
							usuario.getAgencia().getReferencia(), usuario.getAgencia().isAccesos());

					if (listReservas != null && !listReservas.isEmpty()) {

						for (HConReservationsVo reserva : listReservas) {

							if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_INCOMPLETE
									&& reserva.getStatusReserva() != StatusReservaEnum.STATUS_INPROGRESS) {

								// ReservacionBean bean = new ReservacionBean();
								HConHuespedVo huesped = HConHuespedDao.searchTitularByReserva(
										reserva.getCveReservacion(), reserva.getCvePlataforma());
								HConPosterioresVo posterior = HConPosterioresDao.searchMaxByReservation(
										reserva.getCveReservacion(), reserva.getCvePlataforma());

								ReservacionBean bean = fillData(reserva, huesped, posterior);

								// bean.setPlataforma(GlobalizerTypeEnum.toEnum(reserva.getCvePlataforma()));
								// GlobalizerTypeEnum globalizer =
								// GlobalizerTypeEnum.toEnum(reserva.getCvePlataforma());
								// bean.setUrlImage(globalizer == GlobalizerTypeEnum.TYPE_BD ?
								// "/image/logo_hoteldo_min1.png":
								// (globalizer == GlobalizerTypeEnum.TYPE_RS? "/image/logo_restel_min2.png":
								// (globalizer == GlobalizerTypeEnum.TYPE_HB ?
								// "/image/logo-hotelbeds_min1.png":"")));
								// bean.setIdReserva(reserva.getCveReservacion()+"_"+reserva.getCvePlataforma());
								// bean.setReserva(reserva);
								// bean.setTitular(huesped);
								// bean.setPosterior(posterior);
								listaReservas.add(bean);

								if (huesped != null) {

									updateDatosReserva(bean, reserva, huesped, posterior);
								}
							}

						}
					}
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Fecha No valida", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
				}

			} else if (optSelect == BUSQUEDA_FECHA_RESERVA) {

				if (fchEntrada != null && fchSalida != null) {

//						Date inicio = BasicFunctions.stringToDate(fchEntrada, "dd-MMM-yyyy");
//						Date fin = BasicFunctions.stringToDate(fchSalida, "dd-MMM-yyyy");

					int days = BasicFunctions.daysBetweenDatesRound(fchEntrada, fchSalida);
					if (days > 10) {
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "",
								"Busqueda de fechas debe ser menor a 10 dias");
						FacesContext.getCurrentInstance().addMessage(null, message);

						return "";
					}

					List<HConReservationsVo> listReservas = HConReservationsDao.searchByDatesReserva(fchEntrada,
							fchSalida, usuario.getAgencia().getReferencia(), usuario.getAgencia().isAccesos());

					if (listReservas != null && !listReservas.isEmpty()) {

						for (HConReservationsVo reserva : listReservas) {

							if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_INCOMPLETE
									&& reserva.getStatusReserva() != StatusReservaEnum.STATUS_INPROGRESS) {

								// ReservacionBean bean = new ReservacionBean();
								HConHuespedVo huesped = HConHuespedDao.searchTitularByReserva(
										reserva.getCveReservacion(), reserva.getCvePlataforma());
								HConPosterioresVo posterior = HConPosterioresDao.searchMaxByReservation(
										reserva.getCveReservacion(), reserva.getCvePlataforma());

								ReservacionBean bean = fillData(reserva, huesped, posterior);

								// bean.setPlataforma(GlobalizerTypeEnum.toEnum(reserva.getCvePlataforma()));
								// GlobalizerTypeEnum globalizer =
								// GlobalizerTypeEnum.toEnum(reserva.getCvePlataforma());
								// bean.setUrlImage(globalizer == GlobalizerTypeEnum.TYPE_BD ?
								// "/image/logo_hoteldo_min1.png":
								// (globalizer == GlobalizerTypeEnum.TYPE_RS? "/image/logo_restel_min2.png":
								// (globalizer == GlobalizerTypeEnum.TYPE_HB ?
								// "/image/logo-hotelbeds_min1.png":"")));
								// bean.setIdReserva(reserva.getCveReservacion()+"_"+reserva.getCvePlataforma());
								// bean.setReserva(reserva);
								// bean.setTitular(huesped);
								// bean.setPosterior(posterior);
								listaReservas.add(bean);

								if (huesped != null) {

									updateDatosReserva(bean, reserva, huesped, posterior);
								}
							}

						}
					}
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Fecha No valida", "");
					FacesContext.getCurrentInstance().addMessage(null, message);
				}

			}

			reservaDataModel = new ReservaDataModel(listaReservas);
		} catch (Exception e) {
			logger.debug(e.getMessage(), e);
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al recuperar reserva", "");
			FacesContext.getCurrentInstance().addMessage(null, message);
		}

		return "";
	}

	private void updateDatosReserva(ReservacionBean bean, HConReservationsVo reserva, HConHuespedVo huesped,
			HConPosterioresVo posterior) throws DBDataAccessException {
		boolean btnCancel = true;
		if(reserva.getCvePlataforma() == HotelPlataformEnum.TYPE_RS.toInt()){
			
			InfoReservaRestelDao infoReserva = datosForm.getInfoReservaDao();
			
			if(reserva.getStatusReserva() == StatusReservaEnum.STATUS_ACTIVE){
				reserva.setStatusReserva(StatusReservaEnum.STATUS_INPROGRESS);
			}
			
			RESERVA infoRes = infoReserva.getReservaInfo(reserva.getCveReservacion());
			if("00".equals(infoRes.getStatus())){
				String status = infoRes.getEstado();
				if(reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL && "B".equals(status)){
					HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(), StatusReservaEnum.STATUS_CANCEL);
					HConReservationsDao.updateConcatData(reserva.getCveReservacion(), reserva.getCvePlataforma(), HConReservationsDao.FIELD_PARAMS, "|Cancelada en restel");
					reserva.setStatusReserva(StatusReservaEnum.STATUS_CANCEL);
				}
				String nomContravel =  huesped.getNombre()+" "+huesped.getApellidos();
				if(nomContravel != null && !nomContravel.isEmpty()){
					nomContravel = nomContravel.trim();
				}
				
				String nomRestel =  infoRes.getCliente();
				if(nomRestel != null && !nomRestel.isEmpty()){
					nomRestel = nomRestel.trim();
				}
				
				// si el nombre fue modificado, actualiza el bono
				if(!nomContravel.equalsIgnoreCase(nomRestel)){
					HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_NOMBRE, nomRestel);
					HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_APELLIDOS, "");
					
					BonoHoteles bono = new BonoHoteles();
					
	        		String rutaBono = VariablesApp.getRutaXML()+"bonos/";
	        			
	        		boolean cambio = cambiarNombreFile(rutaBono+"bonoRs_"+reserva.getCveReservacion()+".html",rutaBono+"bonoRs_"+reserva.getCveReservacion()+"_"+System.currentTimeMillis()+".html");
	        			
	        		if(cambio){
	        			bono.actualizaNombre("bonoRs_"+reserva.getCveReservacion()+".html", nomContravel, nomRestel);
	        			//HConPosterioresDao.updateField(reserva.getCveReservacion(), reserva.getCvePlataforma(), HConPosterioresDao.FIELD_RUTA_BONO,rutaBono+"bonoRs_"+reserva.getCveReservacion()+".html");
	        		}
	        		
	        		huesped.setNombre(nomRestel);
	        		huesped.setApellidos("");
				}
				
				//consulta habitaciones
				List<HtsHabitacionVo> habitaciones = HtsHabitacionDao.searchByReserva(reserva.getCveReservacion(), reserva.getCvePlataforma());
				
				if(habitaciones!=null){
					bean.setHabitaciones(habitaciones);
				}
				
			}else{
				logger.debug("Error al obtener respuesta:"+infoRes.getEstado()+" - "+infoRes.getError());
			}
			

		}else if (reserva.getCvePlataforma() == HotelPlataformEnum.TYPE_BD.toInt()) {

			InfoReservaHotelDo infoReserva = datosForm.getInfoReservaHdDao();
			org.tempuri.xml.hd.book.reservation.Bookings infoRes = infoReserva.getReservaInfo(reserva);

			ItineraryResponse itineraryRes = null;

			if (infoRes != null && infoRes.getBooking() != null && infoRes.getBooking().size() > 0) {
				updateInfoReservaHd(reserva, huesped, infoRes.getBooking().get(0).getBookingState(),
						infoRes.getBooking().get(0).getPaymentState(), infoRes.getBooking().get(0).getCustomerFirstName(),
						infoRes.getBooking().get(0).getCustomerLastName());
			}

			List<HtsHabitacionVo> habitaciones = HtsHabitacionDao.searchByReserva(reserva.getCveReservacion(),
					reserva.getCvePlataforma());
			

			try {
				if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL && habitaciones == null) {

					// valida que no se haya hecho el llamdo previamente
					if (itineraryRes == null) {

						itineraryRes = infoReserva.getReservaItineray(reserva.getCveReservacion());
					}

					if (itineraryRes != null) {
						habitaciones = new ArrayList<HtsHabitacionVo>();
						for (ItineraryResponse.Itinerary.Services.HotelServices.Hotel room : itineraryRes.getItinerary()
								.getServices().getHotelServices().getHotel()) {
							System.out.println(room.getHotel());
							ItineraryResponse.Itinerary.Services.HotelServices.Hotel.Hotel2 it = room.getHotel();

							HtsHabitacionVo dato = new HtsHabitacionVo();
							dato.setCveReservacion(reserva.getCveReservacion());
							dato.setCvePlataforma(reserva.getCvePlataforma());
							dato.setNomHabitacion(it.getRoom().getDescription());
							dato.setRegimen(it.getMealPlan().getName());
							dato.setCantidad(1);
							dato.setAdultos(room.getPaxes().getAdults());
							dato.setChidren(room.getPaxes().getChildren() + room.getPaxes().getInfant());
							habitaciones.add(dato);
							HtsHabitacionDao.insertRecord(dato);
						}
					}
				}

				if (habitaciones != null) {
					bean.setHabitaciones(habitaciones);
				}
			} catch (Exception e) {
				logger.debug("Error al obtener habitaciones Hoteldo", e);
			}

		} else if (reserva.getCvePlataforma() == HotelPlataformEnum.TYPE_HB.toInt()) {

			BookingInfoDao infoReserva = datosForm.getInfoReservaHbedsDao();

			BookingDetailRS infoRes = infoReserva.getReservaInfo(reserva.getCveReservacion());

			// boolean btnCancel = true;

			if (infoRes != null && infoRes.getBooking() != null && infoRes.getBooking().getHotel() != null) {
				// Hotel hotel = infoRes.getBooking().getHotel();
				updateInfoReservaHbeds(reserva, huesped, infoRes.getBooking().getStatus(),
						infoRes.getBooking().getHolder().getName(), infoRes.getBooking().getHolder().getSurname());

				List<HtsHabitacionVo> habitaciones = HtsHabitacionDao.searchByReserva(reserva.getCveReservacion(),
						reserva.getCvePlataforma());

				if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL && habitaciones == null
						&& infoRes.getBooking().getHotel().getRooms() != null) {
					habitaciones = new ArrayList<HtsHabitacionVo>();
					for (BookingDetailRS.Booking.Hotel.Rooms.Room room : infoRes.getBooking().getHotel().getRooms()
							.getRoom()) {

						BookingDetailRS.Booking.Hotel.Rooms.Room.Rates.Rate rate = room.getRates().getRate();

						HtsHabitacionVo dato = new HtsHabitacionVo();
						dato.setCveReservacion(reserva.getCveReservacion());
						dato.setCvePlataforma(reserva.getCvePlataforma());
						dato.setNomHabitacion(room.getName());
						dato.setRegimen(rate.getBoardName());
						dato.setCantidad(rate.getRooms());
						dato.setAdultos(rate.getAdults());
						dato.setChidren(rate.getChildren());
						dato.setObservaciones(rate.getRateComments() != null && rate.getRateComments().length() > 1024
								? rate.getRateComments().substring(0, 1023)
								: rate.getRateComments());
						habitaciones.add(dato);
						HtsHabitacionDao.insertRecord(dato);
					}
				}

				if (habitaciones != null) {
					bean.setHabitaciones(habitaciones);
				}

			} else if (infoRes != null && infoRes.getError() != null) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Error al recuperar estatus",
						infoRes.getError().getMessage());
				FacesContext.getCurrentInstance().addMessage(null, message);
				return;
			}


		}

		if (reserva.getStatusReserva() == StatusReservaEnum.STATUS_ACTIVE
				|| reserva.getStatusReserva() == StatusReservaEnum.STATUS_CONFIM
				|| reserva.getStatusReserva() == StatusReservaEnum.STATUS_PENDING) {

			if (posterior.getFechaLimite() != null) {
				try {
					Date limitePost = BasicFunctions.addDaysToDate(posterior.getFechaLimite(), 1);
					if (limitePost.getTime() > System.currentTimeMillis() && btnCancel) {
						bean.setBtnCancel(true);
					}
				} catch (ParseException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

		double tipoCambio = getTipoCambio(reserva.getCurrency());
		// double precioMx = Double.parseDouble(reserva.getPrecioTotal());
		double precioMx = 0;
		if (reserva.getCurrency().equals("USD")) {
			precioMx = Double.parseDouble(reserva.getPrecioTotal()) * tipoCambio;
		} else if (reserva.getCurrency().equals("MX") || reserva.getCurrency().equals("MXN")) {
			precioMx = Double.parseDouble(reserva.getPrecioTotal());
		}
		String comPaypalStr = VariablesApp.getParameter("COMISION_PAYPAL");
		String comMercadopStr = VariablesApp.getParameter("COMISION_MERCADOP");

		List<HTSPagosVo> pagos = HTSPagosDao.searchByReservation(reserva.getCveReservacion(),
				reserva.getCvePlataforma());

		if (pagos != null && StatusReservaEnum.STATUS_PAID.toString().equalsIgnoreCase(pagos.get(0).getStatusPago())) {
			HTSPagosVo pago = pagos.get(0);

			reserva.setPrecioTotalMx(Double.parseDouble(pago.getPrecioFinal()));
			reserva.setPagoAgenciaMx(pago.getPrecioAgencia());
			bean.setTipoPago(pago.getTipoPago());
			bean.setReferencia(pago.getReferencia());
			bean.setTipoMonto(pago.getTipoMonto());
			bean.setConfirmo(pago.getConfirmo());
			bean.setMontoCobrado(Double.parseDouble(pago.getPrecioCobro()));
			if (pago.getParams() != null) {
				Map<String, String> params = BasicFunctions.stringToMapPams(pago.getParams(), "\\|", "=");
				bean.setTarjeta(params.get("TARJETA"));
			}

			// TODO eliminar en un futuro la forma PAGO_CREDITO para obtener el monto final,
			// ya que ahora se usa la tabla de pagos
			// TODO revisar pago con credito en pantalla final
//		}else if(reserva.getParams().get("PAGO_CREDITO")!=null){
//			precioMx = Double.parseDouble(reserva.getParams().get("PAGO_CREDITO"));
//			reserva.setPrecioTotalMx(String.format("%.2f", precioMx));
//			reserva.setPagoAgenciaMx(pago.getPrecioAgencia());
		} else {
			reserva.setPrecioTotalMx(BasicFunctions.getDecimal(2, precioMx));

			// Double pagoAgencia = (precioMx/100)*(100-reserva.getComisionCliente());
			Double pagoAgencia = precioMx;

			if (reserva.getPagoAgencia() != null && !reserva.getPagoAgencia().isEmpty()) {
				if (reserva.getCurrency().equals("USD")) {
					pagoAgencia = Double.parseDouble(reserva.getPagoAgencia()) * tipoCambio;
				} else if (reserva.getCurrency().equals("MX") || reserva.getCurrency().equals("MXN")) {
					pagoAgencia = Double.parseDouble(reserva.getPagoAgencia());
				}

				// pagoAgencia = Double.parseDouble(reserva.getPagoAgencia());
			}
			reserva.setPagoAgenciaMx(String.format("%.2f", pagoAgencia));
			logger.info(reserva.getCveReservacion() + " : Precio Mx:" + precioMx);
		}

		if (reserva.getCvePlataforma() == HotelPlataformEnum.TYPE_BD.toInt()) {
			// String tipoPago = reserva.getParams().get("TIPO_PAGO");
			// boolean activaFromasPago = (tipoPago != null && tipoPago.equals("CREPMX"));
			// reserva.setPrecioTotalMx(reserva.getPrecioTotal());

			// bean.setVerFormasPago(activaFromasPago);
		}

		// Muestra botones de paypal y mercadopago
		if (posterior != null) {
			int diasAntesFechaLimite = BasicFunctions.daysBetweenDatesFloor(posterior.getFechaLimite(),
					new Date(System.currentTimeMillis()));

			if (comPaypalStr != null) {
				double comPaypal = Double.parseDouble(comPaypalStr);
				reserva.setPrecioPaypal(String.format("%.2f", precioMx * (1 + comPaypal / 100)));
				if (diasAntesFechaLimite > 2) {
					bean.setVerPaypal(true);
				}
			}
			if (comMercadopStr != null) {
				double comMercadop = Double.parseDouble(comMercadopStr);
				reserva.setPrecioMercadop(String.format("%.2f", precioMx * (1 + comMercadop / 100)));
				if (diasAntesFechaLimite > 2) {
					bean.setVerMercadoP(true);
				}
			}
			// if(diasAntesFechaLimite > 2){
			bean.setVerPagoTarjeta(true);
			// }

			bean.setVerPagoCredito(muestraPagoCreidto);

		}

		// Muestra boton de confirmacion de pago

		// if(usuario.getAgencia().isAccesos() && reserva.getStatusReserva() ==
		// StatusReservaEnum.STATUS_CONFIM){
		if (datosForm.acceso("BTN_CONFIRMA_PAGO") && reserva.getStatusReserva() == StatusReservaEnum.STATUS_CONFIM) {
			bean.setVerConfirmaPago(true);
			bean.setPrecioCobro(bean.getReserva().getPrecioTotalMx());
		}

		String tipoPago = reserva.getParams().get("TIPO_PAGO");
		boolean pagoCredito = (tipoPago != null && "CREPMX".equals(tipoPago));

		if (bean.getPlataforma() == HotelPlataformEnum.TYPE_BD && !pagoCredito) {
			bean.setVerConfirmaPago(false);
			bean.setVerMercadoP(false);
			bean.setVerPaypal(true);
		}
		// boolean activaBusquedaEstatusHd =
		// Boolean.parseBoolean(VariablesApp.getParameterInmediate("ACTIVA_ESTATUS_HD"));

		// Muestra campo para modificar el precio

		if (tipoCambio > 1) {
			bean.setModificaPrecio(true);
		}

		if (datosForm.acceso("BTN_CANCELA")) {
			bean.setBtnCancel(true);
		}

	}

	private void updateInfoReservaHd(HConReservationsVo reserva, HConHuespedVo huesped, String statusBooking,
			String statusPayment, String nombre, String apellidos) throws DBDataAccessException {
		StatusReservaEnum statusRes = null;

		statusRes = StatusReservaEnum.toStatusTypeHd(statusBooking, statusPayment);

		if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL) {
			if (statusRes == StatusReservaEnum.STATUS_CANCEL) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CANCEL);
				HConReservationsDao.updateConcatData(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						HConReservationsDao.FIELD_PARAMS, "|Cancelada en HotelDo");
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CANCEL);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& reserva.getStatusReserva() != StatusReservaEnum.STATUS_CONFIM
					&& statusRes == StatusReservaEnum.STATUS_CONFIM) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CONFIM);
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& statusRes == StatusReservaEnum.STATUS_PAID) {

				boolean activaBusquedaEstatusHd = Boolean
						.parseBoolean(VariablesApp.getParameterInmediate("ACTIVA_ESTATUS_HD"));

				String tipoPago = reserva.getParams().get("TIPO_PAGO");
				boolean pagoCredito = (tipoPago != null && "CREPMX".equals(tipoPago));

				if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PENDING) {
					if (activaBusquedaEstatusHd) {
						if (!pagoCredito) {
							HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
									StatusReservaEnum.STATUS_PAID);
							reserva.setStatusReserva(StatusReservaEnum.STATUS_PAID);
						} else {
							reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
						}
					} else {
						reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
					}
				}
			}
		} else {
			String nomContravel = huesped.getNombre() + " " + huesped.getApellidos();
			if (nomContravel != null && !nomContravel.isEmpty()) {
				nomContravel = nomContravel.trim();
			}

			String nomHotelDo = nombre + " " + apellidos;

			if (nomHotelDo != null && !nomHotelDo.isEmpty()) {
				nomHotelDo = nomHotelDo.trim();
			}

			// si el nombre fue modificado, actualiza el bono
			if (!nomContravel.equalsIgnoreCase(nomHotelDo)) {
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_NOMBRE, nombre);
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_APELLIDOS, apellidos);
			}
		}
	}

	private void updateInfoReservaHbeds(HConReservationsVo reserva, HConHuespedVo huesped, String statusBooking,
			String nombre, String apellidos) throws DBDataAccessException {
		StatusReservaEnum statusRes = null;

		statusRes = StatusReservaEnum.toStatusTypeHbeds(statusBooking);

		if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL) {
			if (statusRes == StatusReservaEnum.STATUS_CANCEL) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CANCEL);
				HConReservationsDao.updateConcatData(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						HConReservationsDao.FIELD_PARAMS, "|Cancelada en Hotelbeds");
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CANCEL);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& reserva.getStatusReserva() != StatusReservaEnum.STATUS_CONFIM
					&& statusRes == StatusReservaEnum.STATUS_CONFIM) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CONFIM);
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& statusRes == StatusReservaEnum.STATUS_PAID) {

				// TODO cambiar el valor a PAID
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_PAID);
				reserva.setStatusReserva(StatusReservaEnum.STATUS_PAID);
				// reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			}
		} else {
			String nomContravel = huesped.getNombre() + " " + huesped.getApellidos();
			if (nomContravel != null && !nomContravel.isEmpty()) {
				nomContravel = nomContravel.trim();
			}

			String nomHotelDo = nombre + " " + apellidos;

			if (nomHotelDo != null && !nomHotelDo.isEmpty()) {
				nomHotelDo = nomHotelDo.trim();
			}

			// si el nombre fue modificado, actualiza el bono
			if (!nomContravel.equalsIgnoreCase(nomHotelDo)) {
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_NOMBRE, nombre);
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_APELLIDOS, apellidos);
			}
		}
	}

	private void updateInfoReservaTor(HConReservationsVo reserva, HConHuespedVo huesped, String statusBooking,
			String nombre, String apellidos) throws DBDataAccessException {
		StatusReservaEnum statusRes = StatusReservaEnum.toStatusTypeTor(statusBooking);

		if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL) {
			if (statusRes == StatusReservaEnum.STATUS_CANCEL) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CANCEL);
				HConReservationsDao.updateConcatData(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						HConReservationsDao.FIELD_PARAMS, "|Cancelada en Tor");
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CANCEL);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& reserva.getStatusReserva() != StatusReservaEnum.STATUS_CONFIM
					&& statusRes == StatusReservaEnum.STATUS_CONFIM) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CONFIM);
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& statusRes == StatusReservaEnum.STATUS_PAID) {

				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_PAID);
				reserva.setStatusReserva(StatusReservaEnum.STATUS_PAID);
				// reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			}
		} else if (huesped != null) {

			String nomContravel = huesped.getNombre() + " " + huesped.getApellidos();
			if (nomContravel != null && !nomContravel.isEmpty()) {
				nomContravel = nomContravel.trim();
			}

			String nomHotelDo = nombre + " " + apellidos;

			if (nomHotelDo != null && !nomHotelDo.isEmpty()) {
				nomHotelDo = nomHotelDo.trim();
			}

			// si el nombre fue modificado, actualiza el bono
			if (!nomContravel.equalsIgnoreCase(nomHotelDo)) {
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_NOMBRE, nombre);
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_APELLIDOS, apellidos);
			}
		}
	}

	private void updateInfoReservaLci(ReservacionBean bean, HConReservationsVo reserva, HConHuespedVo huesped,
			String statusBooking, String nombre, String apellidos) throws DBDataAccessException {
		StatusReservaEnum statusRes = StatusReservaEnum.toStatusTypeLci(statusBooking);

		if (statusRes == StatusReservaEnum.STATUS_PENDING) {
			bean.setMsgReserva("Esta reserva esta PENDIENTE de confirmación del hotel");
		}

		if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL) {

			if (statusRes == StatusReservaEnum.STATUS_CANCEL) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CANCEL);
				HConReservationsDao.updateConcatData(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						HConReservationsDao.FIELD_PARAMS, "|Cancelada en Lci");
				if (reserva.getStatusReserva() == StatusReservaEnum.STATUS_PENDING) {
					HConReservationsDao.updateConcatData(reserva.getCveReservacion(), reserva.getCvePlataforma(),
							HConReservationsDao.FIELD_PARAMS, "|Cancelado de Estatus Pendiente");
				}
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CANCEL);
			} else if (reserva.getStatusReserva() == StatusReservaEnum.STATUS_PENDING
					&& statusRes == StatusReservaEnum.STATUS_CONFIM) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CONFIM);
				HConReservationsDao.updateConcatData(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						HConReservationsDao.FIELD_PARAMS, "|Estatus Actualizado");
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& reserva.getStatusReserva() != StatusReservaEnum.STATUS_CONFIM
					&& statusRes == StatusReservaEnum.STATUS_CONFIM) {
				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_CONFIM);
				reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			} else if (reserva.getStatusReserva() != StatusReservaEnum.STATUS_PAID
					&& statusRes == StatusReservaEnum.STATUS_PAID) {

				HConReservationsDao.updateStatus(reserva.getCveReservacion(), reserva.getCvePlataforma(),
						StatusReservaEnum.STATUS_PAID);
				reserva.setStatusReserva(StatusReservaEnum.STATUS_PAID);
				// reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
			}
		} else if (huesped != null) {

			String nomContravel = huesped.getNombre() + " " + huesped.getApellidos();
			if (nomContravel != null && !nomContravel.isEmpty()) {
				nomContravel = nomContravel.trim();
			}

			String nomHotelDo = nombre + " " + apellidos;

			if (nomHotelDo != null && !nomHotelDo.isEmpty()) {
				nomHotelDo = nomHotelDo.trim();
			}

			// si el nombre fue modificado, actualiza el bono
			if (!nomContravel.equalsIgnoreCase(nomHotelDo)) {
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_NOMBRE, nombre);
				HConHuespedDao.updateField(huesped.getCveHuesped(), HConHuespedDao.FIELD_APELLIDOS, apellidos);
			}
		}
	}

	private boolean cambiarNombreFile(String archivoOrigen, String archivoRename) {

		File fichero = new File(archivoOrigen);

		if (!fichero.exists()) {
			System.out.println("Error. No existe un fichero ");
		}

		File fichero2 = new File(archivoRename);

		if (fichero2.exists()) {
			System.out.println("Error. Ya existe un fichero");
		}

		boolean success = fichero.renameTo(fichero2);

		return success;
	}

	public PoliticaCanBean politicaBeanPrim;

	public String enviarMail() {
		try {
//			if(reservaSelect.getReserva().getCvePlataforma() == GlobalizerTypeEnum.TYPE_RS.toInt() || reservaSelect.getReserva().getCvePlataforma() == GlobalizerTypeEnum.TYPE_HB.toInt()){
			String correo = reservaSelect.getPosterior().getCorreoAgencia();

			if (!BasicFunctions.validateMail(correo)) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR,
						"Formato de correo invalido:" + correo, "");
				FacesContext.getCurrentInstance().addMessage(null, message);
				return "";
			}
			// verifica que el archivo exista si no crearlo
			String rutaArchivo = reservaSelect.getPosterior().getRutaBono();
			File input = new File(rutaArchivo);
			int index = rutaArchivo.lastIndexOf(".");
			String rutaExt = rutaArchivo.substring(0, index) + ".html";
			String extension = rutaArchivo.substring(rutaArchivo.indexOf(".") + 1, rutaArchivo.length());
			String fileName = "bono_" + reservaSelect.getReserva().getCveReservacion() + "." + extension;
			if (input.exists() && !input.isDirectory()) {

				FileInputStream fis = new FileInputStream(input);
				long size = fis.getChannel().size();
				if (size <= 0) {
					try {
						OutputStream outputStream = new FileOutputStream(rutaArchivo);
						ITextRenderer renderer = new ITextRenderer();
						renderer.setDocument(rutaExt);
						renderer.layout();
						renderer.createPDF(outputStream);
						outputStream.close();
					} catch (Exception e) {
						logger.debug("Error al generar Bono-" + fileName + ": " + e.getMessage());
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Error al crear bono.",
								"Favor de contactar con Operadora");
						FacesContext.getCurrentInstance().addMessage(null, message);
						return "";
					}
				}
			} else {
				try {
					OutputStream outputStream = new FileOutputStream(rutaArchivo);
					ITextRenderer renderer = new ITextRenderer();
					renderer.setDocument(rutaExt);
					renderer.layout();
					renderer.createPDF(outputStream);
					outputStream.close();
				} catch (Exception e) {
					logger.debug("Error al generar Bono-" + fileName + ": " + e.getMessage());
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Error al generar bono.",
							"Favor de contactar con Operadora");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				}
			}

			// boolean envio = sendEmailsPagada();
			boolean envio = emailService.sendEmailsPagada(reservaSelect.getReserva(), reservaSelect.getPlataforma(),
					usuario, correo);

			if (envio) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Envío a " + correo, "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage(null, message);
			} else {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN,
						"No se pudo enviar el correo:" + correo, "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage(null, message);
			}
//			}else{
//				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "No esta soportado el envio para "+GlobalizerTypeEnum.toEnum(reservaSelect.getReserva().getCvePlataforma()).toString(),  "");
//				// regresar a otra forma de pago
//				FacesContext.getCurrentInstance().addMessage(null,message);
//			}
		} catch (Exception e) {
			logger.debug(e.getMessage(), e);
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al recuperar reserva", "");
			FacesContext.getCurrentInstance().addMessage(null, message);
		}
		return "";
	}

//    private boolean sendEmailsPagada() {
//    	
//    	try{
//	    	
//    		//La reserva ya tiene el precio "PAGO_CREDITO" , se recupero en la busqueda
////    		String precioPago = reservaSelect.getReserva().getParams().get("PAGO_CREDITO");
//    		
//    		double impuesto = Double.parseDouble(VariablesApp.getParameters().get("IMPUESTO"));
//    		
//    		String total = reservaSelect.getReserva().getPrecioTotalMx();
//    		
//			double precioMx = Double.parseDouble(total);
//			
//			double subtotal = precioMx/(1+impuesto/100);
//			double iva = precioMx - subtotal;
//			
//			String subject2 = "RESERVACION PAGADA "+reservaSelect.getReserva().getCveReservacion() +" "+reservaSelect.getReserva().getNomHotel();
//			
//			//path voucher
//			
//			String voucher = "";
//			if(reservaSelect.getReserva().getCvePlataforma() == GlobalizerTypeEnum.TYPE_RS.toInt()){
//				voucher = VariablesApp.getRutaXML()+"bonos/bonoRs_"+reservaSelect.getReserva().getCveReservacion()+".html";
//			}else if(reservaSelect.getReserva().getCvePlataforma() == GlobalizerTypeEnum.TYPE_HB.toInt()){
//				voucher = VariablesApp.getRutaXML()+"bonos/bonoHb_"+reservaSelect.getReserva().getCveReservacion()+".html";
//			}
//			
//			String parametrosEnvioContravel = "CLIENTE=="+reservaSelect.getTitular().getNombre()+" "+reservaSelect.getTitular().getApellidos()
//					+"||CONTACTO_CLIENTE=="+reservaSelect.getTitular().getEmail()
//					+"||MENSAJE_CANCELA=="+reservaSelect.getPosterior().getMensajeCancel()
//					+"||PATH_BOUCHER=="+voucher
//					+"||FILE_NAME==bonoReserva_"+reservaSelect.getReserva().getCveReservacion()+".html"
//					+"||SUBTOTAL=="+String.format("%.2f", subtotal)
//					+"||IVA=="+String.format("%.2f", iva)
//					+"||TOTAL=="+String.format("%.2f", precioMx)
//					+"||SUBJECT=="+subject2;
//			if(!EnviosCorreoDao.insertRecord(4, reservaSelect.getPosterior().getCorreoAgencia(), reservaSelect.getReserva().getCveReservacion(), parametrosEnvioContravel)){
//				EnviosCorreoDao.insertRecord(4, reservaSelect.getPosterior().getCorreoAgencia(), reservaSelect.getReserva().getCveReservacion(), parametrosEnvioContravel);
//			}
//			logger.debug("Envio de mensaje: "+parametrosEnvioContravel);
//			return true;
//    	}catch (Exception e){
//    		logger.error("Error al  crear Mensaje de correo pagadas",e);
//    	}
//		
//		return false;
//	}
//	
	public String getPoliticas() {

		return "";
	}

	public void clickAux() {

	}

	public ReservaDataModel getReservaDataModel() {
		return reservaDataModel;
	}

	public void setReservaDataModel(ReservaDataModel reservaDataModel) {
		this.reservaDataModel = reservaDataModel;
	}

	public boolean isExpandRow() {
		if (reservaDataModel != null) {
			return reservaDataModel.getNumRows() == 1 ? true : false;
		}
		return false;
	}

	public String getClaveReserva() {

		if (FacesContextUtils.getSession().getAttribute("CataConfirmaInit") != null) {
			CataConfirma conf = null;
			Object obj = FacesContextUtils.getSession().getAttribute("CataConfirmaInit");

			conf = (CataConfirma) obj;
			claveReserva = conf.getIdentificador();
			optSelect = BUSQUEDA_CLAVE;
			busqueda();
			FacesContextUtils.getSession().removeAttribute("CataConfirmaInit");

			if (conf.isRedirect()) {
				try {
					reservaDataModel.setRowIndex(0);
					reservaSelect = reservaDataModel.getRowData();
					onPaymentCCSelect();

					String path1 = FacesContextUtils.getRequest().getContextPath();
					String path2 = FacesContextUtils.getRequest().getRequestURL().toString();
					String pathRedirect = path2.substring(0, path2.indexOf(path1)) + path1 + "/pagotarjeta.jsf";
					logger.debug(pathRedirect);
					HttpServletResponse response = FacesContextUtils.getResponse();
					response.sendRedirect(pathRedirect);
					// FacesContext.getCurrentInstance().getExternalContext().redirect(pathRedirect);
				} catch (IOException e) {
					e.printStackTrace();
				}
			}
		}
		return claveReserva;
	}

	public void setClaveReserva(String claveReserva) {
		this.claveReserva = claveReserva;
	}

	public ReservacionBean getReservaSelect() {
		return reservaSelect;
	}

	public void setReservaSelect(ReservacionBean reservaSelect) {
		if (reservaSelect != null && reservaSelect.getPosterior() != null) {
			correoMercadop = reservaSelect.getPosterior().getCorreoAgencia();
		}
		this.reservaSelect = reservaSelect;
	}

	public UsuarioSesion getUsuario() {
		return usuario;
	}

	public void setUsuario(UsuarioSesion usuario) {
		this.usuario = usuario;
	}

	public int getOptSelect() {
		return optSelect;
	}

	public void setOptSelect(int optSelect) {
		this.optSelect = optSelect;
	}

	public Date getFchEntrada() {
		return fchEntrada;
	}

	public void setFchEntrada(Date fchEntrada) {
		this.fchEntrada = fchEntrada;
	}

	public Date getFchSalida() {
		return fchSalida;
	}

	public void setFchSalida(Date fchSalida) {
		this.fchSalida = fchSalida;
	}

	public String pagoCreditoPosterior() {
		PagosContravel pagos = new PagosContravel();

		try {
			int result = pagos.pagoCreditoPosterior(reservaSelect, usuario);

			if (result == PagosContravel.SUCCESS) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Reseva pagada", "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage(null, message);
			} else if (result == PagosContravel.CREDITO_INSUFICIENTE) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Credito Insuficiente", "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage(null, message);
			} else if (result == PagosContravel.ERROR_DESCONOCIDO) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Error al realizar pago",
						"Intente de nuevo");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage(null, message);
			}

		} catch (Exception e) {
			e.printStackTrace();
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Error al realizar pago",
					"Intente de nuevo");
			// regresar a otra forma de pago
			FacesContext.getCurrentInstance().addMessage(null, message);
		}

		return "";

	}

	private StreamedContent file;

	public StreamedContent getFile() throws IOException {

//		String archivoPdf = null;
//		if(reservaSelect.getPlataforma()== GlobalizerTypeEnum.TYPE_RS){
//			
//			archivoPdf = "bonoRs_"+reservaSelect.getReserva().getCveReservacion()+".pdf";
//		}else if(reservaSelect.getPlataforma()== GlobalizerTypeEnum.TYPE_HB){
//			archivoPdf = "bonoHb_"+reservaSelect.getReserva().getCveReservacion()+".pdf";
//		}else if(reservaSelect.getPlataforma()== GlobalizerTypeEnum.TYPE_HB){
//			archivoPdf = "bonoHb_"+reservaSelect.getReserva().getCveReservacion()+".pdf";
//		}

		String rutaArchivo = reservaSelect.getPosterior().getRutaBono();
		FileInputStream fis = null;
		try {

			File input = new File(rutaArchivo);
			int index = rutaArchivo.lastIndexOf(".");
			String rutaExt = rutaArchivo.substring(0, index) + ".html";
			String extension = rutaArchivo.substring(rutaArchivo.indexOf(".") + 1, rutaArchivo.length());
			String fileName = "bono_" + reservaSelect.getReserva().getCveReservacion() + "." + extension;
			if (input.exists() && !input.isDirectory()) {

				fis = new FileInputStream(input);
				long size = fis.getChannel().size();
				if (size <= 0) {
					try {
						OutputStream outputStream = new FileOutputStream(rutaArchivo);
						ITextRenderer renderer = new ITextRenderer();
						renderer.setDocument(rutaExt);
						renderer.layout();
						renderer.createPDF(outputStream);
						outputStream.close();
					} catch (Exception e) {
						logger.debug("Error al generar Bono-" + fileName + ": " + e.getMessage());
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Error al crear bono.",
								"Favor de contactar con Operadora");
						FacesContext.getCurrentInstance().addMessage(null, message);
						return null;
					}
				}
				InputStream stream = new FileInputStream(input);
				file = new DefaultStreamedContent(stream, extension, fileName);
			} else {
				try {
					OutputStream outputStream = new FileOutputStream(rutaArchivo);
					ITextRenderer renderer = new ITextRenderer();
					renderer.setDocument(rutaExt);
					renderer.layout();
					renderer.createPDF(outputStream);
					outputStream.close();

					InputStream stream = new FileInputStream(input);
					file = new DefaultStreamedContent(stream, extension, fileName);
				} catch (Exception e) {
					logger.debug("Error al generar Bono-" + fileName + ": " + e.getMessage());
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Error al generar bono.",
							"Favor de contactar con Operadora");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return null;
				}
			}

			return file;
		} catch (Exception e) {
			logger.debug("Error al generar Bono " + e.getMessage());
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "No se pudo obtener el bono.",
					"Favor de contactar con Operadora");
			FacesContext.getCurrentInstance().addMessage(null, message);
			e.printStackTrace();
		} finally {
			fis.close();
		}
		return null;
	}

	private double getTipoCambio(String moneda) {

		if (moneda != null && !moneda.isEmpty()) {
			if ("MXN".equals(moneda)) {
				return 1;
			} else if ("USD".equals(moneda)) {
				return datosForm.getTipoCambio();
			}
		}
		return 0;
	}

	public String onPaymentCCSelect() {
		try {

			PaymentData payment = new PaymentData();
			payment.setType("PT");
			payment.set3dSecure(true);
			payment.setCybersource(true);

			reservaSelect.setPayment(payment);

			FacesContextUtils.getSession().setAttribute("reservaPago", reservaSelect);
			return SEND_PAYMENT_CC;

		} catch (Exception e) {
			FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR,
					"Error al pagar", "favor de validar el pago al Centro de atención a agencias."));

		}
		return "";
	}

	public void updatePayType() {

		if ("PC".equals(paymentType)) {
			if (Math.abs(lastSearchCredit - System.currentTimeMillis()) > (1000 * 60 * 2)) {
				lastSearchCredit = System.currentTimeMillis();
				VerificaCredito credito = creditoDao.verificarCredito(datosForm.getFormBeanUser().getUsuario(),
						datosForm.getFormBeanUser().getPassword(), 10.0);
				if (credito != null) {
					creditoDisponible = credito.getCantidad();
				}
			}
		}

	}

	public void showDetallesAgencia() {
		detallesAgencia = !detallesAgencia;
	}

	public String getCorreoMercadop() {
		return correoMercadop;
	}

	public void setCorreoMercadop(String correoMercadop) {
		this.correoMercadop = correoMercadop;
	}

	public boolean isDetallesAgencia() {
		return detallesAgencia;
	}

	public void setDetallesAgencia(boolean detallesAgencia) {
		this.detallesAgencia = detallesAgencia;
	}

	public boolean isFormasPago() {
		return formasPago;
	}

	public void setFormasPago(boolean formasPago) {
		this.formasPago = formasPago;
	}

	public String getCancelCost() {
		return cancelCost;
	}

	public void setCancelCost(String cancelCost) {
		this.cancelCost = cancelCost;
	}

	public String getPaymentType() {
		return paymentType;
	}

	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}

	public Double getCreditoDisponible() {
		return creditoDisponible;
	}

	public void setCreditoDisponible(Double creditoDisponible) {
		this.creditoDisponible = creditoDisponible;
	}

	public Boolean getTipoPlatBusiness(HConReservationsVo reserva) {
		// logger.debug(reserva.getCveAgencia() + " " +reserva.getCvePlataforma());

		HConReservationsVo reserv = HConReservationsDao.searchByReservation(reserva.getCveReservacion(),
				reserva.getCvePlataforma());
		if (reserv.getParams().get("TIPO_PLAT") != null) {
			if (reserv.getParams().get("TIPO_PLAT").equals("BUSINESS")) {
				return true;
			} else
				return false;
		} else
			return false;

	}

	public void setTipoPlat(Boolean tipoPlat) {
		this.tipoPlat = tipoPlat;
	}

}
