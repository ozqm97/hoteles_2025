package com.contravel.reservation;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.methods.StringRequestEntity;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.tempuri.xml.hd.book.Booking;
import org.tempuri.xml.hd.book.request.AgencyCreditPayment;
import org.tempuri.xml.hd.book.request.Phone;
import org.tempuri.xml.hd.book.request.RequestBook;
import org.tempuri.xml.hd.book.reservation.Bookings;
import org.tempuri.xml.hd.hotelinformation.HotelInformation;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.BookingRequestDo;
import com.contravel.data.CuartoVo;
import com.contravel.data.HotelBean;
import com.contravel.data.HotelInformationRequest;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.CuartoTipo;
import com.contravel.data.app.HuespedData;
import com.contravel.data.app.HuespedInfo;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PoliticaCanBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.HConHuespedDao;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.database.logic.TipoHuespedEnum;
import com.contravel.db.hoteles.HtsConexiones;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.globalizer.hoteldo.book.output.BookingResponse.Rooms.Room;
import com.contravel.globalizer.hoteldo.book.output.BookingResponse.Rooms.Room.CancellationPolicy;
import com.contravel.globalizer.hoteldo.info.ItineraryResponse;
import com.contravel.globalizer.hoteldo.info.ItineraryResponse.Itinerary.Services.HotelServices.Hotel;
import com.contravel.interfaces.BookingReserva;
import com.contravel.lang.ConnectionData;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.service.dao.hoteldo.InfoReservaHotelDo;
import com.contravel.utils.BasicFunctions;

public class BookingReservaHoteldo implements BookingReserva {

	private FileHelperXML fileXml = null;

	public static final Logger logger = Logger.getLogger(BookingReservaHoteldo.class);

	private DatosGeneralesManaged datosGenerales = null;

	public BookingReservaHoteldo() {
		fileXml = new FileHelperXML(VariablesApp.getRutaXML() + "xmlHoteldo/");
		datosGenerales = (DatosGeneralesManaged) FacesContextUtils.getSession().getAttribute("datosGenerales");
	}

	@Override
	public BookingResponse makeReservation(UsuarioSesion usuario, HotelBean hotel, HuespedInfo info) {

		String pxml = "";

		String usua = usuario.getUsuario();
		RequestBook requestBooking = new RequestBook();
		String postFile = BasicFunctions.timeToString(System.currentTimeMillis(), "ddHHmmss");
		String archivoInput = "MakeReservationHd_" + usua + postFile + "_request.xml";
		String archivoOutput = "MakeReservationHd_" + usua + postFile + "_response.xml";

		BookingResponse response = new BookingResponse(99, "Error Desconocido", true);

		try {

			Booking res = null;
			BookingRequestDo request = new BookingRequestDo();
			List<org.tempuri.xml.hd.book.request.Hotel> hotels = getRooms(hotel, info);
			ConnectionData connection = VariablesApp.getConnectHd();
			Map<String, String> parametros = VariablesApp.getParameters();
			String telCont = parametros.get("TEL_CONTRAVEL");
			String emailCon = VariablesApp.getEmailContravel();
			String city = hotel.getCityName() != null ? hotel.getCityName().replaceAll("&", "") : "";
			// variable para credito o pago posterior
			boolean creditoFunction = Boolean.parseBoolean(VariablesApp.getParameterInmediate("ACTIVA_CREDITO_HD"));

			String formaPago = "";
			String tipoPago = creditoFunction ? "CREPMX" : "WIRNS";

			if (creditoFunction) {
				requestBooking.setAffiliateId(connection.getUser());
				requestBooking.setLanguage("ESP");
				requestBooking.setCurrency("PE");
				requestBooking.setFirstName(info.getNombre());
				requestBooking.setLastName(info.getApellido());
				requestBooking.setEmailAddress(emailCon);
				requestBooking.setClientCountry("MX");
				requestBooking.setCountry("MX");
				requestBooking.setCity(city);
				requestBooking.setState(hotel.getHotelDetail().getState());
				requestBooking.setZip(hotel.getHotelDetail().getPostalCode());
				requestBooking.setTotal(String.format("%.2f", hotel.getPrecioNeto()));

				List<Phone> phones = new ArrayList<>();
				phones.add(new Phone());
				phones.get(0).setNumber(telCont);
				phones.get(0).setType(2);
				requestBooking.setPhone(phones);

				requestBooking.setHotel(hotels);

				List<AgencyCreditPayment> creditPayment = new ArrayList<AgencyCreditPayment>();
				creditPayment.add(new AgencyCreditPayment());
				creditPayment.get(0).setType(tipoPago);
				creditPayment.get(0).setCurrency("PE");
				creditPayment.get(0).setAmount(String.format("%.2f", hotel.getPrecioNeto()));

				requestBooking.setPayments(creditPayment);

				request.setBook(requestBooking);
				request.setArchivoInput(archivoInput);
				request.setArchivoOutput(archivoOutput);
			} else {
				logger.error("Error al obtener Tipo Pago...");
			}


			res = invoke(request);
			info.getSearch().getSearchFiles().add(archivoOutput);
			info.getSearch().getSearchFiles().add(archivoInput);

			ItineraryResponse itinerario = null;

			if (res == null) {
				response = new BookingResponse(11, "respuesta nula", true);

				/////////////////
				HConReservationsVo reserva = new HConReservationsVo();
				reserva.setFchReservacion(new Date());
				InfoReservaHotelDo infoReseva = new InfoReservaHotelDo();
				Bookings bookings = infoReseva.getReservaInfo(reserva);
				for (int i = 0; i < bookings.getBooking().size(); i++) {
					if (!bookings.getBooking().get(i).getBookingState().equals("CA")) {
						if (bookings.getBooking().get(i).getProductId().equalsIgnoreCase(hotel.getIdHotel())) {
							double v1 = hotel.getPrecioNeto();
							double v2 = Double.parseDouble(bookings.getBooking().get(i).getBookingAmmountUs());
							int precioHot = (int) v1;
							int precioBook = (int) v2;
							if (precioHot == precioBook) {
								res = new Booking();
								String[] reserv = bookings.getBooking().get(i).getBookingId().split("-");
								itinerario = infoReseva.getReservaItineray(reserv[0]);
								res.setStatusbooking(bookings.getBooking().get(i).getBookingState());
								res.setStatuspayment(bookings.getBooking().get(i).getPaymentState());
								res.setStatusinternet(bookings.getBooking().get(i).getBookingState());
								res.setConfirmationid(reserv[0]);
								res.setCurrency(bookings.getBooking().get(i).getCurrency());
								res.setTotal(bookings.getBooking().get(i).getBookingAmmountUs());
								res.setRooms(null);
								break;
							}
						}
					}
				}

			} else if (res.getError() != null && res.getError().getId() != null) {

				logger.debug(hotel.getIdHotel() + "" + hotel.getName() + " " + res.getError().getId() + " "
						+ res.getError().getDescription());

				response = new BookingResponse(13, res.getError().getDescription(), true);
				if ("10".equals(res.getError().getId())) {
					response = new BookingResponse(10, "Reserva Duplicada", false);
					response.setObjectResponse(res);
					String[] desc = res.getError().getDescription().split(" ");
					if (desc.length > 10) {
						response.setMessage(response.getMessage() + " ID:" + res.getConfirmationid());
					}
				} else if ("100".equals(res.getError().getId())) {
					response = new BookingResponse(100, res.getError().getDescription(), true);
					response.setObjectResponse(res);
					response.setMessage(res.getError().getDescription());
				} else if ("1".equals(res.getError().getId())) {
					response = new BookingResponse(1, "No se pudo leer respuesta", true);
					response.setObjectResponse(res);
				} else if ("2".equals(res.getError().getId())) {
					response = new BookingResponse(2, res.getError().getDescription(), true);
					response.setObjectResponse(res);
				} else if ("3".equals(res.getError().getId())) {
					response = new BookingResponse(3, res.getError().getDescription(), true);
					response.setObjectResponse(res);
				} else if ("4".equals(res.getError().getId())) {
					response = new BookingResponse(4, res.getError().getDescription(), true);
					response.setObjectResponse(res);
				} else if ("5".equals(res.getError().getId())) {
					response = new BookingResponse(5, res.getError().getDescription(), true);
					response.setObjectResponse(res);
				} else if ("6".equals(res.getError().getId())) {
					response = new BookingResponse(6, res.getError().getDescription(), true);
					response.setObjectResponse(res);
				} else if ("7".equals(res.getError().getId())) {
					response = new BookingResponse(7, res.getError().getDescription(), true);
					response.setObjectResponse(res);
				} else {
					response = new BookingResponse(99, res.getError().getDescription(), true);
					response.setObjectResponse(res);
				}

			}
			if (res != null) {
				String refAg = null;
				if (info.getRefAgencia() != null && !info.getRefAgencia().isEmpty()) {
					refAg = info.getRefAgencia().replaceAll("-", "");
				}

				// TODO CODIGO PARA CREDITO
				StatusReservaEnum estatus = creditoFunction ? StatusReservaEnum.STATUS_CONFIM
						: StatusReservaEnum.STATUS_ACTIVE;

				Double precioTotal = calculaMontoTotal(hotel, info);

				HConReservationsVo reserva = new HConReservationsVo();
				reserva.setCveReservacion(res.getConfirmationid());
				reserva.setCveUsuario(usuario.getUsuario());
				reserva.setCveAgencia(usuario.getAgencia().getReferencia());
				reserva.setRefAgencia(refAg);
				reserva.setNomAgencia(usuario.getAgencia().getNombre());

				reserva.setStatusReserva(estatus);

				reserva.setFchCheckin(info.getSearch().getCheckIn());
				reserva.setFchCheckout(info.getSearch().getCheckOut());
				reserva.setCveHotel(hotel.getIdHotel());
				reserva.setNomHotel(hotel.getName());
				reserva.setNochesTotales(info.getSearch().getNumNomches());
				reserva.setPrecioTotal("" + precioTotal);
				reserva.setAvailStatus(res.getStatusbooking());
				reserva.setCurrency(res.getCurrency());
				reserva.setCvePlataforma(hotel.getGlobalizerType().toInt());
				reserva.setPrecioNeto("" + hotel.getPrecioNeto());
				reserva.setPagoAgencia("" + hotel.getPrecioAgencia());
				reserva.setPrecioResponse(res.getTotal());
				reserva.setComision(hotel.getComision());
				reserva.setComisionCliente(hotel.getComisionCliente());
				reserva.setFormaPago(datosGenerales.getTipoPago());
				reserva.setDestino(hotel.getCityName());
				reserva.setPais(hotel.getCountry());

//						boolean insertReserva = HConReservationsDao.insertRecord(res.getConfirmationid()+"",HotelPlataformEnum.TYPE_BD.toInt(), usuario.getUsuario(),usuario.getAgencia().getReferencia(),refAg, usuario.getAgencia().getNombre(),
//								estatus,
//								info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
//								hotel.getName(), info.getSearch().getNumNomches(), precioTotal,
//								res.getStatusbooking(), res.getCurrency(), hotel.getPrecioNeto(), hotel.getPrecioAgencia(), res.getTotal(), hotel.getComision() ,hotel.getComisionCliente(),
//								datosGenerales.getTipoPago(),
//								hotel.getCityName(), hotel.getCountry());
//						
//						if(!insertReserva){
//							HConReservationsDao.insertRecord(res.getConfirmationid()+"",HotelPlataformEnum.TYPE_BD.toInt(), usuario.getUsuario(),usuario.getAgencia().getReferencia(), refAg, usuario.getAgencia().getNombre(),
//									estatus,
//									info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
//									hotel.getName(), info.getSearch().getNumNomches(), precioTotal,
//									res.getStatusbooking(), res.getCurrency(), hotel.getPrecioNeto(), hotel.getPrecioAgencia(), res.getTotal(), hotel.getComision() ,hotel.getComisionCliente(),
//									datosGenerales.getTipoPago(),
//									hotel.getCityName(), hotel.getCountry());
//						}

				if (!HConReservationsDao.insertRecord(reserva)) {
					HConReservationsDao.insertRecord(reserva);
				}

				boolean paramsInsert = HConReservationsDao.updateConcatData(res.getConfirmationid() + "",
						HotelPlataformEnum.TYPE_BD.toInt(), HConReservationsDao.FIELD_PARAMS, "TIPO_PAGO=" + tipoPago);

				if (!paramsInsert) {
					HConReservationsDao.updateConcatData(res.getConfirmationid() + "",
							HotelPlataformEnum.TYPE_BD.toInt(), HConReservationsDao.FIELD_PARAMS,
							"TIPO_PAGO=" + tipoPago);
				}

				boolean insertHuesped = HConHuespedDao.insertRecord(res.getConfirmationid() + "",
						HotelPlataformEnum.TYPE_BD.toInt(), usuario.getAgencia().getReferencia(),
						TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(), info.getNombre(), info.getApellido(),
						info.getEdad() + "", info.getEmail(), info.getTelefono(), "");

				if (!insertHuesped) {
					HConHuespedDao.insertRecord(res.getConfirmationid() + "", HotelPlataformEnum.TYPE_BD.toInt(),
							usuario.getAgencia().getReferencia(), TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(),
							info.getNombre(), info.getApellido(), info.getEdad() + "", info.getEmail(),
							info.getTelefono(), "");
				}

				PoliticaCanBean politica;
				if (res.getRooms() == null) {
					politica = cancelacion(itinerario);
				} else {
					politica = limiteCancelacion(info, res, hotel);
				}

				HConPosterioresDao.insertRecord(res.getConfirmationid() + "", HotelPlataformEnum.TYPE_BD.toInt(), "",
						politica.getFechaLimiteDate(), politica.getMensajeCanc(),
						politica.getObservacionesHotel().toString(), null, null, info.getEmailAgencia());

				response.setCveReserva(res.getConfirmationid());
				response.setPlataforma(hotel.getGlobalizerType());
				response.setObjectResponse(res);
				response.setPoliticaCancel(politica);

				if ("CO".equals(res.getStatusinternet()) && "PA".equals(res.getStatuspayment())) {
					// response = new GenericResponse(0,"success",false);
					// response = new BookingResponse(200,"success",false);
					response.setCodeError(200);
					response.setMessage("success");
				} else if ("CO".equals(res.getStatusinternet()) && "OP".equals(res.getStatuspayment())) {
					// response = new GenericResponse(0,"success",false);
					// response = new BookingResponse(200,"success",false);
					response.setCodeError(200);
					response.setMessage("success");
				} else {
					// regresa una respuesta de error en caso de que NO se cumpla con los estatus
					// <StatusInternet>CO</StatusInternet> + <StatusPayment>PA</StatusPayment>
					// CONFIRMADA
					// <StatusInternet>CO</StatusInternet> + <StatusPayment>OP</StatusPayment>
					// CONFIRMADA

					response = new BookingResponse(900,
							"No se pudo confirmar el hotel, por favor realice una nueva búsqueda", false);
					response.setObjectResponse(res);
					response.setCveReserva(res.getConfirmationid());
					HConReservationsDao.updateStatus(res.getConfirmationid() + "", HotelPlataformEnum.TYPE_BD.toInt(),
							StatusReservaEnum.STATUS_INCOMPLETE);

					response.setResponseMessage("Reserva no confirmada, estatus no valido, Statusinternet:"
							+ res.getStatusinternet() + " Statuspayment:" + res.getStatuspayment());
				}
			}
//				
		} catch (NumberFormatException e) {
			logger.debug("Fallo al realizar reservación: " + e.getMessage());
			e.printStackTrace();

		} catch (DBDataAccessException e) {
			logger.debug("Fallo al realizar reservación: " + e.getMessage());
			e.printStackTrace();
		} catch (ParseException e) {
			logger.debug("Fallo al realizar reservación: " + e.getMessage());
			e.printStackTrace();
		}
		return response;
	}

	// TODO parche forma de pago Deposito/transferencia
	private Double calculaMontoTotal(HotelBean hotel, HuespedInfo info) {
		PaymentData payment = info.getPayment();
		if ("DT".equals(payment.getType()) && datosGenerales.getCargoServicioElegido() > 0d) {

			hotel.setPrecioTotal(
					RateService.removeBankCharge(hotel.getPrecioTotal(), datosGenerales.getCargoServicioElegido()));
			datosGenerales.setTipoPago(payment.getType());
		}
		return hotel.getPrecioTotal();
	}

	private List<org.tempuri.xml.hd.book.request.Hotel> getRooms(HotelBean hotel, HuespedInfo info)
			throws ParseException {

		// Hotel class
		List<org.tempuri.xml.hd.book.request.Hotel> hotelList = new ArrayList<org.tempuri.xml.hd.book.request.Hotel>();

		// List<Room> roomList = rooms.getRoom();
		Map<String, RoomTypeBean> roomsType = hotel.getRoomsType();

		StringBuffer xmlBuf = new StringBuffer();

		Map<String, CuartoVo> mapaCuartos = getMapaCuartos(info.getSearch());

		for (RoomTypeBean roomType : roomsType.values()) {

			for (RoomBean roomBean : roomType.getRooms()) {
				if (roomBean.getCantidad() > 0) {
					org.tempuri.xml.hd.book.request.Hotel hotelItem = new org.tempuri.xml.hd.book.request.Hotel();
					RegimenBean reg = roomBean.getRegimenSeleccionado();
					String fchI = BasicFunctions.dateToString(info.getSearch().getCheckIn(), "yyyyMMdd");
					String fchO = BasicFunctions.dateToString(info.getSearch().getCheckOut(), "yyyyMMdd");

					hotelItem.setHotelid(hotel.getIdHotel());
					hotelItem.setRoomtype(roomBean.getId());
					hotelItem.setMealplan(reg.getCodeReg());
					hotelItem.setDatearrival(fchI);
					hotelItem.setDatedeparture(fchO);
					hotelItem.setMarketid(reg.getMarketId());
					hotelItem.setContractid(reg.getContract());

					logger.debug("Recupera cuarto para reserva:" + roomBean.getCodePax());

					CuartoVo pax = mapaCuartos.get(roomBean.getCodePax());

					List<org.tempuri.xml.hd.book.request.Room> rooms = new ArrayList<org.tempuri.xml.hd.book.request.Room>();

					for (CuartoTipo tipo : roomBean.getHuespedes()) {
						for (HuespedData huesped : tipo.getHuespedes()) {
							org.tempuri.xml.hd.book.request.Room itemRoom = new org.tempuri.xml.hd.book.request.Room();
							itemRoom.setName(huesped.getNombres());
							itemRoom.setLastname(huesped.getApellidos());
							itemRoom.setAdults(pax.getAdultos());
							itemRoom.setKids(pax.getChild());
							for (int j = 0; j < pax.getListaEdades().length; j++) {
								switch (j) {
								case 0:
									itemRoom.setK1a(pax.getListaEdades()[j]);
									break;
								case 1:
									itemRoom.setK2a(pax.getListaEdades()[j]);
									break;
								case 2:
									itemRoom.setK3a(pax.getListaEdades()[j]);
									break;
								}
							}
							itemRoom.setAmount(String.format("%.2f", reg.getPrecioNeto()));
							itemRoom.setStatus(roomBean.getAvailStatus().getStringHd());
							itemRoom.setRatekey(reg.getCodeAdults());
							rooms.add(itemRoom);
						}
					}
					hotelItem.setRooms(rooms);
					hotelList.add(hotelItem);
				}
			}

		}
		return hotelList;
	}

	private PoliticaCanBean cancelacion(ItineraryResponse itinerary) {
		PoliticaCanBean politica = new PoliticaCanBean();
		try {
			List<Hotel> hotelItineary = itinerary.getItinerary().getServices().getHotelServices().getHotel();
			String description = "";
			Date limitePago = new Date();
			String diasResta = VariablesApp.getParameters().get("HDO_ADD_DIAS_FCH_LIMITE_PAGO");
			for (Hotel hotel : hotelItineary) {
				description = hotel.getCancellation().getDescription();
				limitePago = hotel.getCancellation().getPenaltyStartDate().toGregorianCalendar().getTime();
				// limitePago = new
				// Date(hotel.getCancellation().getPenaltyStartDate().getMillisecond());

			}

			int diasAddInt = diasResta != null && !diasResta.isEmpty() ? Integer.parseInt(diasResta) : 1;
			limitePago = BasicFunctions.addDaysToDate(limitePago, (-1 * diasAddInt));

			Date SaleDate = itinerary.getItinerary().getSaleDate().toGregorianCalendar().getTime();
			int antelacion = BasicFunctions.daysBetweenDatesFloor(limitePago, SaleDate);
			politica.setDiasAntelacion(antelacion);
			politica.setFechaLimiteDate(limitePago);
			politica.setMensajeCanc(description);
		} catch (Exception e) {
			logger.debug("error al crear Politica ");
			e.printStackTrace();
		}

		return politica;
	}

	private PoliticaCanBean limiteCancelacion(HuespedInfo info, Booking res, HotelBean hotel) {
		PoliticaCanBean politica = new PoliticaCanBean();
		try {

			int diasCancel = 0;
			Date limitePago = null;
			Date fechaActual = new Date(System.currentTimeMillis());
			String msgCancel = "";

			for (org.tempuri.xml.hd.book.Room room : res.getRooms()) {
				if (room.getCancellationPolicy() != null) {
					org.tempuri.xml.hd.book.CancellationPolicy policy = room.getCancellationPolicy();
					Date limitePagonext = policy.getPaymentLimitDay();

					if (limitePago == null) {
						limitePago = limitePagonext;
						msgCancel = policy.getDescription();
					} else {
						// limitePagonext antes de limitePago - limitePagoNext es una fecha mas proxima
						if (limitePagonext.before(limitePago)) {
							limitePago = limitePagonext;
							msgCancel = policy.getDescription();
						}
					}
				}
			}

			for (RoomTypeBean r : hotel.getRoomsType().values()) {
				for (RoomBean b : r.getRoomsSelected()) {
					RegimenBean rb = b.getRegimenSeleccionado();
					// obtiene el maximo dias para cancelar
					diasCancel = diasCancel < rb.getCancelationDays() ? rb.getCancelationDays() : diasCancel;
				}
			}

			String diasAdd = VariablesApp.getParameters().get("HDO_ADD_DIAS_FCH_LIMITE_PAGO");
			int diasAddInt = diasAdd != null && !diasAdd.isEmpty() ? Integer.parseInt(diasAdd) : 1;

			// fechaCalculada con los dias de antelacion, menos dos dias de contravel
			Date fchImprimir2 = BasicFunctions.addDaysToDate(info.getSearch().getCheckIn(),
					(-1) * (diasCancel + diasAddInt));

			// se le restan X dias de contravel
			limitePago = BasicFunctions.addDaysToDate(limitePago, -diasAddInt);

			// si la fechaImprimir2 es antes de fechalimite, se usa fechaImprimir2
			if (fchImprimir2.before(limitePago)) {
				limitePago = fchImprimir2;
			}

			if (limitePago.before(fechaActual)) {
				// si la fechalimite antes de la fecha actual, se usa la actual
				limitePago = fechaActual;
			}

			politica.setDiasAntelacion(diasCancel);
			politica.setFechaLimiteDate(limitePago);
			politica.setMensajeCanc(msgCancel);

		} catch (ParseException e) {
			logger.debug("error al crear CataConfirma");
			e.printStackTrace();
		}
		return politica;
	}

	public Booking invoke(BookingRequestDo request) {

		Booking book = null;
		String xmlRespuesta = null;

		try {

			RestTemplate template = new RestTemplate();
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.setContentType(MediaType.APPLICATION_JSON);
			requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			HttpEntity<BookingRequestDo> requestEntity = new HttpEntity<>(request, requestHeaders);
			ResponseEntity<Booking> response = template.exchange(
					VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL") + "/rest/booking",
					HttpMethod.POST, requestEntity, new ParameterizedTypeReference<Booking>() {
					});

			book = response.getBody();
			
			return book;
			/*
			 * ConnectionData data = VariablesApp.getConnectHd();
			 * 
			 * String url = data.getIp() + ":" + data.getPort() + data.getReservMethod();
			 * 
			 * PostMethod post = new PostMethod(url); // GetMethod get = new //
			 * GetMethod("http://"+data.getIp()+":"+data.getPort()+data.getReservMethod());
			 * 
			 * post.setRequestEntity(new StringRequestEntity(pXML, "application/xml",
			 * "UTF-8"));
			 * 
			 * HttpClient client = new HttpClient();
			 * 
			 * HttpClientParams params = new HttpClientParams();
			 * 
			 * params.setConnectionManagerTimeout(3 * 1000); params.setSoTimeout(300 *
			 * 1000);
			 * 
			 * client.setParams(params);
			 * 
			 * int statuscode = client.executeMethod(post);
			 * 
			 * if (statuscode != HttpStatus.SC_OK) { logger.debug("Method failed: [" +
			 * post.getStatusLine() + "]"); } else { xmlRespuesta =
			 * post.getResponseBodyAsString(); fileXml.archivoXML1(xmlRespuesta,
			 * fileResponse, true); response =
			 * (com.contravel.globalizer.hoteldo.book.output.BookingResponse) TranslateXML
			 * .xmlToClass(xmlRespuesta,
			 * com.contravel.globalizer.hoteldo.book.output.BookingResponse.class); }
			 */
		} catch (Exception e) {
			// throw new RuntimeException(e);
			e.printStackTrace();
		}
		return book;
	}

	private Map<String, CuartoVo> getMapaCuartos(SearchVo search) {

		Map<String, CuartoVo> mapCuartos = new HashMap<String, CuartoVo>();
		for (CuartoVo cuarto : search.getCuartos()) {
			String clave = "A" + cuarto.getAdultos() + "C" + cuarto.getChild() + "-";
			if (cuarto.getListaEdades() != null && cuarto.getListaEdades().length > 0) {
				for (int i = 0; i < cuarto.getChild(); i++) {
					clave = clave + (i > 0 ? "," : "") + cuarto.getListaEdades()[i];
				}
				// clave = clave+BasicFunctions.concat(cuarto.getListaEdades(), ",");
			}

			if (mapCuartos.containsKey(clave)) {
				// Para agrupar cuartos iguales
				CuartoVo c = mapCuartos.get(clave);
				c.setNumCuartos(c.getNumCuartos() + 1);
			} else {
				CuartoVo c = new CuartoVo();
				c.setAdultos(cuarto.getAdultos());
				c.setListaEdades(cuarto.getListaEdades());
				c.setChild(cuarto.getChild());
				c.setNumCuartos(1);
				mapCuartos.put(clave, c);
			}
		}
		return mapCuartos;
	}

}
