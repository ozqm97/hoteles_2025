package com.contravel.managed;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedProperty;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.commons.httpclient.NameValuePair;
import org.apache.log4j.Logger;
import org.tempuri.Bookings;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.HConHuespedDao;
import com.contravel.database.logic.HConHuespedVo;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.HConPosterioresVo;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.HTSPagosDao;
import com.contravel.database.logic.HTSPagosVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.database.params.ParametersDao;
import com.contravel.email.EmailService;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.globalizer.restel.inforeserva.output.RESERVA;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.TipoMontoPagadoEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.service.dao.hoteldo.InfoReservaHotelDo;
import com.contravel.service.dao.restel.InfoReservaRestelDao;
import com.contravel.service.mpago.ConnectionServicePago;
import com.contravel.utils.BasicFunctions;

public class ResultReserva implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3626821545616612055L;

	public static final Logger logger = Logger.getLogger(ResultReserva.class);

	public String idHotel;

	private BookingResponse bookResp;

	private HConPosterioresVo posteriores;

	private HConReservationsVo reservation;

	private HConHuespedVo huesped = null;

	private UsuarioSesion formBeanUser;

	private HotelBean hotel;

	private SearchVo search;

	private String pagoTipo;

	private EmailService emailService;

	// private String precioMercadop;

	private PaymentData payment;

	@ManagedProperty("#{datosManaged}")
	private DatosGeneralesManaged datosForm;

	public DatosGeneralesManaged getDatosManaged() {
		return datosForm;
	}

	public void setDatosManaged(DatosGeneralesManaged datosForm) {
		this.datosForm = datosForm;
	}

	public ResultReserva() {

		HttpSession session = FacesContextUtils.getSession();
		if (session.getAttribute("resultBooking") != null) {
			bookResp = (BookingResponse) session.getAttribute("resultBooking");
			formBeanUser = (UsuarioSesion) session.getAttribute("usuarioSesionForm");
			payment = (PaymentData) bookResp.getObjectResponse();
		}
		search = (SearchVo) session.getAttribute("SearchVo");
		// datosForm =
		// (DatosGeneralesReservaForm)FacesContextUtils.getSession().getAttribute("datosGenerales");

		if (hotel == null) {
			hotel = (HotelBean) session.getAttribute("hotelSelect");
		}

		emailService = new EmailService();

		int totalCuartos = 0;
		if (hotel != null) {
			for (RoomTypeBean r : hotel.getRoomsType().values()) {
				totalCuartos += r.getCantidadMax();
			}
			search.setNumCuartos(totalCuartos);

			if (hotel.getGlobalizerType() == HotelPlataformEnum.TYPE_LCI) {
				RoomTypeBean roomType = hotel.getRoomTypeSelected();
				List<String> listRoomType = new ArrayList<>(hotel.getRoomsType().keySet());
				for (String key : listRoomType) {
					RoomTypeBean r = hotel.getRoomsType().get(key);
					if (!r.equals(roomType)) {
						hotel.getRoomsType().remove(key);
					}
				}

				totalCuartos = roomType.getRooms().size();
				search.setNumCuartos(totalCuartos);
			}

			pagoTipo = TipoMontoPagadoEnum.TYPE_PUBLICO.getName();
		}
	}

	public void pagoCreditoPosterior() {

		try {

			CreditoDaoJdbc creditoDao = new CreditoDaoJdbc();

			BigDecimal pagoCredito = new BigDecimal(reservation.getPrecioTotalMx());

			if (ParametersDao.searchParamBoolean("DESCUENTO_COMISIONES")) {
				pagoCredito = new BigDecimal(hotel.getPrecioAgenciaMx());
			}

			// BigDecimal pagoCredito = new BigDecimal(hotel.getPagoAgenciaMx());

			if (!creditoDao.verificarCredito(formBeanUser.getUsuario(), formBeanUser.getPassword(), pagoCredito)) {
				// no tienes credito
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Credito insuficiente",
						"Por favor seleccionar otra forma de pago");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage(null, message);
				return;
			}

			if (creditoDao.reduceCredito(formBeanUser.getUsuario(), formBeanUser.getPassword(), pagoCredito,
					bookResp.getCveReserva())) {

				// para ambiente de pruebas
				if (VariablesApp.isMockCredito()) {
					creditoDao.regresaCredito(formBeanUser.getUsuario(), formBeanUser.getPassword(), pagoCredito,
							bookResp.getCveReserva());
				}

				boolean update = HConReservationsDao.updateStatus(reservation.getCveReservacion(),
						reservation.getCvePlataforma(), StatusReservaEnum.STATUS_PAID);
				if (!update) {
					update = HConReservationsDao.updateStatus(reservation.getCveReservacion(),
							reservation.getCvePlataforma(), StatusReservaEnum.STATUS_PAID);
				}

				if (update) {

					HTSPagosVo pago = new HTSPagosVo();
					pago.setCveReservacion(reservation.getCveReservacion());
					pago.setCvePlataforma(reservation.getCvePlataforma());
					pago.setTipoPago("CREDITO");
					pago.setStatusPago(StatusReservaEnum.STATUS_PAID.toString());
					pago.setPrecioFinal("" + hotel.getPrecioTotalMx());
					pago.setPrecioAgencia("" + hotel.getPrecioAgenciaMx());

					pago.setCurrency("MXN");
					pago.setConfirmo(formBeanUser.getUsuario());
					pago.setFchOperacion(new Date(System.currentTimeMillis()));

					pago.setPrecioCobro("" + pagoCredito);
					if (ParametersDao.searchParamBoolean("DESCUENTO_COMISIONES")) {
						pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_AGENCIA.getName());
					} else {
						pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_PUBLICO.getName());
					}

					HTSPagosDao.insertRecord(pago);

					if (!emailService.sendEmailsPagada(reservation,
							HotelPlataformEnum.toEnum(reservation.getCvePlataforma()), formBeanUser, null)) {
						emailService.sendEmailsPagada(reservation,
								HotelPlataformEnum.toEnum(reservation.getCvePlataforma()), formBeanUser, null);
					}

					FacesMessage msg = new FacesMessage(FacesMessage.SEVERITY_INFO, "Reservación PAGADA",
							"Favor de contactar al Centro de Atención a Agencias (CAA) de Contravel "
									+ "para reconfirmar la reservación y pago de la misma.");
					FacesContext.getCurrentInstance().addMessage(null, msg);

					reservation.setStatusReserva(StatusReservaEnum.STATUS_PAID);
				}

				// Se actualizan las fechas limite para cancelar
//				HConPosterioresDao.updateField(reservation.getCveReservacion(), reservation.getCvePlataforma(), HConPosterioresDao.FIELD_FECHA_IMPRIMIR,BasicFunctions.dateToString(politicaBeanPrim.getFechaLimiteDate(), "dd 'de' MMMM 'del' yyyy"));
//				HConPosterioresDao.updateFieldFecha(reservation.getCveReservacion(), reservation.getCvePlataforma(), HConPosterioresDao.FIELD_FECHA_LIMITE,politicaBeanPrim.getFechaLimiteDate());
//				HConPosterioresDao.updateField(reservation.getCveReservacion(), reservation.getCvePlataforma(), HConPosterioresDao.FIELD_MENSAJE_CANCELAR,politicaBeanPrim.getMensajeCanc());
//				
			} else {
				// no tienes credito
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Error al pagar",
						"Por favor seleccionar otra forma de pago");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage(null, message);

				logger.debug(formBeanUser.getUsuario() + " Error al pagar con credito");
			}

		} catch (Exception e) {

			logger.error("Error al pagar con credito", e);
			e.printStackTrace();
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Error al pagar", "Intente nuevamente");
			// regresar a otra forma de pago
			FacesContext.getCurrentInstance().addMessage(null, message);
		}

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
				logger.error("Redirigiendo MercadoPago:");
				FacesContext facesContext = FacesContext.getCurrentInstance();
				ExternalContext externalContext = facesContext.getExternalContext();

				String context = request.getRequestURL().toString();

				GenericResponse response = urlMercadoPago(context);

				if (response.getCodeError() == 200) {

//					CataConfirma conf = new CataConfirma();
//					conf.setIdentificador(reservation.getCveReservacion());
//					conf.setGlobalizer(GlobalizerTypeEnum.toEnum(reservation.getCvePlataforma()));
//					FacesContextUtils.getSession().setAttribute("CataConfirmaInit",conf);

					externalContext.redirect(response.getMessage());
					facesContext.getPartialViewContext().setRenderAll(true);
					facesContext.renderResponse();
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "No se pudo redireccionar",
							"Intente nuevamente");
					FacesContext.getCurrentInstance().addMessage(null, message);
				}
				// response.sendRedirect("/inicio.xhtml");
				return;

			} catch (Exception ex) {
				logger.error("Error Redirigiendo MercadoPago:", ex);
			}
		}
	}

	private GenericResponse urlMercadoPago(String path) {
		ConnectionServicePago servicePago = new ConnectionServicePago();

		// HConReservationsVo reserva = reservation.getReserva();
		// NameValuePair monto = new NameValuePair("monto",
		// reservation.getPrecioMercadop());
		NameValuePair producto = new NameValuePair("producto",
				reservation.getCveReservacion() + ":" + reservation.getNomHotel());
		NameValuePair moneda = new NameValuePair("moneda", "MXN");
		NameValuePair urlRegreso = new NameValuePair("urlregreso", path);
		NameValuePair email = new NameValuePair("email", posteriores.getCorreoAgencia());
		// NameValuePair plat = new
		// NameValuePair("plat",reservation.getCvePlataforma()+":"+reservation.getPrecioTotalMx()+":"+formBeanUser.getUsua());

		TipoMontoPagadoEnum tipoPago = TipoMontoPagadoEnum.toEnum(pagoTipo);

		NameValuePair monto = null;
//		if(TipoMontoPagadoEnum.TYPE_PUBLICO == tipoPago){
//			monto = new NameValuePair("monto", reservation.getPrecioMercadop());
//		}else 
//		if(TipoMontoPagadoEnum.TYPE_AGENCIA == tipoPago){
//			monto = new NameValuePair("monto", reservation.getPrecioMercadopAgencia());
//		}else 
		if (TipoMontoPagadoEnum.TYPE_AGENCIA == tipoPago) {
			monto = new NameValuePair("monto", reservation.getPagoAgencia());
		} else if (TipoMontoPagadoEnum.TYPE_PUBLICO == tipoPago) {
			monto = new NameValuePair("monto", reservation.getPrecioTotalMx() + "");
		}

		NameValuePair plat = new NameValuePair("info",
				reservation.getCvePlataforma() + ":" + reservation.getPrecioTotalMx() + ":" + formBeanUser.getUsuario()
						+ ":" + tipoPago.getName() + ":" + reservation.getPagoAgencia());

		NameValuePair[] params = new NameValuePair[] { monto, producto, moneda, urlRegreso, plat, email };

		return servicePago.invoke(VariablesApp.getUrlPagos() + ConnectionServicePago.URL_SERVICE_SERVLET, params,
				"POST");
	}

	public boolean getPagoInmediato() {

		if (posteriores != null) {

			Date fechaLimite = posteriores.getFechaLimite();
			if (fechaLimite.getTime() < System.currentTimeMillis()) {
				return true;
			}
		} else {
			if (reservation != null) {
				getPosteriores();
			} else {
				getReservation();
				getPosteriores();
			}
		}

		return false;

	}

	public HConPosterioresVo getPosteriores() {
		if (posteriores == null) {
			try {
				List<HConPosterioresVo> posteriores = HConPosterioresDao.searchByReservation(bookResp.getCveReserva(),
						bookResp.getPlataforma().toInt());
				if (posteriores.size() > 0) {
					this.posteriores = posteriores.get(0);
				}
			} catch (DBDataAccessException e) {
				logger.debug("Error al recuperar de posteriores, Confirma:" + bookResp.getCveReserva());
				e.printStackTrace();
			}
		}
		return posteriores;
	}

	public HConReservationsVo getReservation() {
		if (reservation == null) {
			try {
				this.reservation = HConReservationsDao.searchByReservation(bookResp.getCveReserva(),
						bookResp.getPlataforma().toInt());
				if (reservation != null) {

					validaEstatusReserva(reservation);

					double tipoCambio = getTipoCambio(reservation.getCurrency());

					double precioMx;
					double pagoAgenciaMx;
					if (reservation.getCurrency().equals("USD")) {
						precioMx = Double.parseDouble(reservation.getPrecioTotal()) * tipoCambio;
						pagoAgenciaMx = Double.parseDouble(reservation.getPagoAgencia()) * tipoCambio;
					} else if (reservation.getCurrency().equals("MX") || reservation.getCurrency().equals("MXN")) {
						precioMx = Double.parseDouble(reservation.getPrecioTotal());
						pagoAgenciaMx = Double.parseDouble(reservation.getPagoAgencia());
					} else {
						precioMx = Double.parseDouble(reservation.getPrecioTotal());
						pagoAgenciaMx = Double.parseDouble(reservation.getPagoAgencia());
					}

//					double pagoAgencia = BasicFunctions.getDecimal(2, (precioMx/100)*(100-reservation.getComisionCliente()));

					reservation.setPagoAgenciaMx(String.format("%.2f", pagoAgenciaMx));

					List<HTSPagosVo> pagos = HTSPagosDao.searchByReservation(reservation.getCveReservacion(),
							reservation.getCvePlataforma());

					if (pagos != null && StatusReservaEnum.STATUS_PAID.toString()
							.equalsIgnoreCase(pagos.get(0).getStatusPago())) {
						HTSPagosVo pago = pagos.get(0);

						reservation.setPrecioTotalMx(Double.parseDouble(pago.getPrecioFinal()));

						//eliminar en un futuro la forma PAGO_CREDITO para obtener el monto final

					} else if (reservation.getParams().get("PAGO_CREDITO") != null) {
						precioMx = Double.parseDouble(reservation.getParams().get("PAGO_CREDITO"));
						reservation.setPrecioTotalMx(BasicFunctions.getDecimal(2, precioMx));
					} else {
						reservation.setPrecioTotalMx(BasicFunctions.getDecimal(2, precioMx));
						logger.info(reservation.getCveReservacion() + " : Precio Mx:" + precioMx);
					}

					String comPaypalStr = VariablesApp.getParameter("COMISION_PAYPAL");
					String comMercadopStr = VariablesApp.getParameter("COMISION_MERCADOP");

					if (comPaypalStr != null) {
						double comPaypal = Double.parseDouble(comPaypalStr);
						reservation
								.setPrecioPaypalAgencia(String.format("%.2f", pagoAgenciaMx * (1 + comPaypal / 100)));
						reservation.setPrecioPaypal(String.format("%.2f", precioMx * (1 + comPaypal / 100)));
					}
					if (comMercadopStr != null) {
						double comMercadop = Double.parseDouble(comMercadopStr);
						reservation.setPrecioMercadopAgencia(
								String.format("%.2f", pagoAgenciaMx * (1 + comMercadop / 100)));
						reservation.setPrecioMercadop(String.format("%.2f", precioMx * (1 + comMercadop / 100)));
					}

				}
			} catch (Exception e) {
				logger.debug("Error al recuperar la reservacion de la base, Confirma:" + bookResp.getCveReserva());
				e.printStackTrace();
			}
		}
		return reservation;
	}

	private void validaEstatusReserva(HConReservationsVo reservation) {
		try {
			if(reservation.getCvePlataforma() == HotelPlataformEnum.TYPE_RS.toInt()){
				if(reservation.getStatusReserva() == StatusReservaEnum.STATUS_CONFIM){
					InfoReservaRestelDao infoReserva = datosForm.getInfoReservaDao();
					RESERVA infoRes = infoReserva.getReservaInfo(reservation.getCveReservacion());
					
					if("00".equals(infoRes.getStatus())){
						String status = infoRes.getEstado();
						if("B".equals(status)){
							HConReservationsDao.updateStatus(reservation.getCveReservacion(), reservation.getCvePlataforma(), StatusReservaEnum.STATUS_CANCEL);
							reservation.setStatusReserva(StatusReservaEnum.STATUS_CANCEL);
							HConReservationsDao.updateConcatData(reservation.getCveReservacion(), reservation.getCvePlataforma(), HConReservationsDao.FIELD_PARAMS, "|Reserva Cancelada al recuperar");
						}
					}
					
				}
    		}else if (reservation.getCvePlataforma() == HotelPlataformEnum.TYPE_BD.toInt()) {

				boolean activaBusquedaEstatusHd = Boolean
						.parseBoolean(VariablesApp.getParameterInmediate("ACTIVA_ESTATUS_HD"));
				boolean creditFunction = Boolean.parseBoolean(VariablesApp.getParameterInmediate("ACTIVA_CREDITO_HD"));

				huesped = HConHuespedDao.searchTitularByReserva(reservation.getCveReservacion(),
						reservation.getCvePlataforma());

				InfoReservaHotelDo infoReserva = datosForm.getInfoReservaHdDao();

				org.tempuri.xml.hd.book.reservation.Bookings infoRes = infoReserva.getReservaInfo(reservation);

				if (infoRes != null) {

					if (infoRes.getError() != null && infoRes.getError().getDescription() != null) {

						logger.debug("Error al recuperar:" + infoRes.getError().getDescription());

					} else if (infoRes.getBooking() != null && infoRes.getBooking().size() > 0) {

						StatusReservaEnum statusRes = null;

						statusRes = StatusReservaEnum.toStatusTypeHd(infoRes.getBooking().get(0).getBookingState(),
								infoRes.getBooking().get(0).getPaymentState());

						if (reservation.getStatusReserva() != StatusReservaEnum.STATUS_CANCEL) {
							if (statusRes == StatusReservaEnum.STATUS_CANCEL) {
								HConReservationsDao.updateStatus(reservation.getCveReservacion(),
										reservation.getCvePlataforma(), StatusReservaEnum.STATUS_CANCEL);
								HConReservationsDao.updateConcatData(reservation.getCveReservacion(),
										reservation.getCvePlataforma(), HConReservationsDao.FIELD_PARAMS,
										"|Cancelada en " + bookResp.getPlataforma().getName());
								reservation.setStatusReserva(StatusReservaEnum.STATUS_CANCEL);
							} else if (reservation.getStatusReserva() != StatusReservaEnum.STATUS_CONFIM
									&& statusRes == StatusReservaEnum.STATUS_CONFIM) {
								HConReservationsDao.updateStatus(reservation.getCveReservacion(),
										reservation.getCvePlataforma(), StatusReservaEnum.STATUS_CONFIM);
								// HConReservationsDao.updateConcatData(reserva.getCveReservacion(),
								// reserva.getCvePlataforma(), HConReservationsDao.FIELD_PARAMS, "");
								reservation.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
							} else if (reservation.getStatusReserva() != StatusReservaEnum.STATUS_PAID
									&& statusRes == StatusReservaEnum.STATUS_PAID) {

								//cambiar el valor a PAID
								if (activaBusquedaEstatusHd && !creditFunction) {
									HConReservationsDao.updateStatus(reservation.getCveReservacion(),
											reservation.getCvePlataforma(), StatusReservaEnum.STATUS_PAID);
									reservation.setStatusReserva(StatusReservaEnum.STATUS_PAID);
								}
								// reservation.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
							}
						}
					}
				}

			}

		} catch (Exception e) {
			logger.error("Error al recuperar reserva:", e);
		}

	}

	public HConHuespedVo getHuesped() {
		//
		// huesped = null;
		try {
			if (huesped == null) {
				if (reservation == null) {
					getReservation();
				}
				huesped = HConHuespedDao.searchTitularByReserva(reservation.getCveReservacion(),
						reservation.getCvePlataforma());
			}

		} catch (DBDataAccessException e) {
			logger.debug("Error al obtener Huesped " + reservation);
			e.printStackTrace();
		}
		return huesped;
	}

	private double getTipoCambio(String moneda) {

		if (moneda != null && !moneda.isEmpty()) {
			if ("MXN".equals(moneda)) {
				return 1;
			} else if ("USD".equals(moneda)) {
				return datosForm.getTipoCambio();
			} else if ("PE".equals(moneda)) {
				return 1;
			} else if ("DO".equals(moneda)) {
				return datosForm.getTipoCambio();
			}
		}
		return 0;
	}

	public UsuarioSesion getUsuarioSesion() {
		return formBeanUser;
	}

	public SearchVo getSearch() {
		return search;
	}

	public void setSearch(SearchVo search) {
		this.search = search;
	}

	public HotelBean getHotel() {
		return hotel;
	}

	public void setHotel(HotelBean hotel) {
		this.hotel = hotel;
	}

	public String getPagoTipo() {
		return pagoTipo;
	}

	public void setPagoTipo(String pagoTipo) {
		this.pagoTipo = pagoTipo;
	}

	public String getPrecioMercadop() {
		TipoMontoPagadoEnum tipoPago = TipoMontoPagadoEnum.toEnum(pagoTipo);

		if (reservation != null) {

		}
		return "";
	}

	public PaymentData getPayment() {
		return payment;
	}

	public void setPayment(PaymentData payment) {
		this.payment = payment;
	}

	public boolean getShowPaymentMessage() {

		if ("PT".equals(payment.getType()) || "PC".equals(payment.getType())) {
			return !bookResp.isPagado();
		}
		return false;
	}

	public boolean getPendientePago() {
		return bookResp.isPendienteConfirmacion();
	}

	public String getMessagePendientePago() {
		return bookResp.getDescripcionErrorPendiente();
	}
}
