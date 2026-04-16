package com.contravel.reservation;

import java.text.ParseException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.CataCanPol;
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
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.database.logic.TipoHuespedEnum;
import com.contravel.email.EmailUtils;
import com.contravel.globalizer.hotelbeds.book.rq.BookingRQ;
import com.contravel.globalizer.hotelbeds.book.rq.BookingRQ.Holder;
import com.contravel.globalizer.hotelbeds.book.rq.BookingRQ.Rooms;
import com.contravel.globalizer.hotelbeds.book.rq.BookingRQ.Rooms.Room;
import com.contravel.globalizer.hotelbeds.book.rq.BookingRQ.Rooms.Room.Paxes;
import com.contravel.globalizer.hotelbeds.book.rq.BookingRQ.Rooms.Room.Paxes.Pax;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room.Rates;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room.Rates.Rate;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room.Rates.Rate.CancellationPolicies.CancellationPolicy;
import com.contravel.interfaces.BookingReserva;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.service.dao.hbeds.BookingInfoDao;
import com.contravel.service.dao.hbeds.ConnectionHttps;
import com.contravel.utils.BasicFunctions;

public class BookingReservaHotelbeds extends ConnectionHttps implements BookingReserva {
	
	private FileHelperXML fileXml = null;
	
	private DatosGeneralesManaged datosGenerales = null;
	
	public static final Logger logger = Logger.getLogger(BookingReservaHotelbeds.class);
	
	public BookingReservaHotelbeds() {
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}

	@Override
	public BookingResponse makeReservation(UsuarioSesion usuario, HotelBean hotel, HuespedInfo info) {
		
		
		BookingResponse response = new BookingResponse(99,"Error Desconocido",true);
		
		try{
			String user = usuario.getUsuario();
			SearchVo search = info.getSearch();
			String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmmss").toUpperCase();
			//String segundo = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ss").toUpperCase();
			//String reference = "S"+segundo+"-AG:"+usuario.getAgencia().getReferencia();
			String reference = "AG:"+usuario.getAgencia().getReferencia();
			String fileRequestBooking = "Booking_"+user+"_"+search.getDestino()+"_"+fecha+"_RQ.xml";
			String fileResponseBooking = "Booking_"+user+"_"+search.getDestino()+"_"+fecha+"_RS.xml";
			
			String xmlRequest = obtenerXML2(hotel, info, reference);
			fileXml.archivoXML1(xmlRequest, fileRequestBooking, true);
			search.getSearchFiles().add(fileRequestBooking);
			
			String urlHttps = connection.getIp()+connection.getSID()+"/bookings";
			
			GenericResponse xmlResponse = invoke(urlHttps, "", xmlRequest, METHOD_POST, null);
			
			if(xmlResponse.getCodeError()==200){
				logger.debug(user+":Header:"+xmlResponse.getResponseMessage2());
			}
			fileXml.archivoXML1(xmlResponse.getResponseMessage(),fileResponseBooking , true);
			search.getSearchFiles().add(fileResponseBooking);
			
			if(xmlResponse.getResponseMessage() != null){
				Booking book = null;
				try{
					BookingRS bookRs = (BookingRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), BookingRS.class);
					if(bookRs != null){
						book = bookRs.getBooking();
					}
				}catch(Exception e){
					logger.debug(user+":Error al convertir XML en objeto");
					e.printStackTrace();
				}
				
				
				
				if(book ==null){
					logger.debug(user+":Realizando BUSQUEDA Automatica de reservacion HOTELBEDS");
					
					BookingInfoDao infoDao = new BookingInfoDao();
					Date currentDay = new Date(System.currentTimeMillis());
					
					Thread.sleep(5*1000);
					
					List<Booking> bookList = infoDao.getReservaList(currentDay, BasicFunctions.addDaysToDate(currentDay,1));
					
					if(bookList!=null){
						for(Booking b: bookList){
							String cveReserva = b.getReference();
							String ref = b.getClientReference();
							String nombreCliente = b.getHolder().getName()+" "+b.getHolder().getSurname();
							String hotelCode = ""+b.getHotel().getCode();
							Date checkIn = b.getHotel().getCheckIn().toGregorianCalendar().getTime();
							Date checkOut = b.getHotel().getCheckOut().toGregorianCalendar().getTime();
							
							HConReservationsVo reserva = HConReservationsDao.searchByReservation(cveReserva, hotel.getGlobalizerType().toInt());
							
							if(reserva == null){
								if(ref.equals(reference)){
									logger.debug("Referencia:"+ref+"-OK");
									if(hotelCode.equals(hotel.getIdHotel())){
										logger.debug(" HotelID:"+hotelCode+"-OK");
										if(nombreCliente.equalsIgnoreCase(info.getNombre()+" "+info.getApellido())){
											logger.debug("  Huesped:"+nombreCliente+"-OK");
											if(checkIn.equals(info.getSearch().getCheckIn()) && checkOut.equals(info.getSearch().getCheckOut())){
												logger.debug("  CheckIn:"+checkIn+" - "+checkOut+"-OK");
												book = infoDao.getBookInfoAux(cveReserva);
												
												enviarMailError("Se encontró la reservación con la búsqueda automática, verificar que no haya duplicados\r\n Reserva :"+ref, xmlRequest, xmlResponse, usuario, search.getSearchFiles());
												
												break;
											}
										}
									}
								}
							}
						}
					}
					
				}
				
				if(book ==null){
					
					try{
						BookingRS bookRs = (BookingRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), BookingRS.class);
						if(bookRs!=null && bookRs.getError()!=null){
							response = new BookingResponse(xmlResponse.getCodeError(),bookRs.getError().getMessage(),false);
						}else{
							response = new BookingResponse(xmlResponse.getCodeError(),xmlResponse.getMessage(),true);
						}
					}catch(Exception e){
						e.printStackTrace();						
						response = new BookingResponse(11,"Ocurrió un error en el sistema, favor de comunicarse al CAA para validar la clave de reservación.", false);
						xmlResponse.setMessage("Ocurrió un error en el sistema, favor de comunicarse al CAA para validar la clave de reservación.");
					}

					
				}else if( !( "CONFIRMED".equalsIgnoreCase(book.getStatus()) || "PRECONFIRMED".equalsIgnoreCase(book.getStatus()) ) ){
					response = new BookingResponse(1,"Reservacion no confirmada",true);
					response.setObjectResponse(book);
				}else{
					
					if("PRECONFIRMED".equalsIgnoreCase(book.getStatus()) ){
						enviarMailError("Error al crear reservación PRECONFIRMED", xmlRequest, xmlResponse, usuario, search.getSearchFiles());
					}
					
					
					String refAg = null;
					if(info.getRefAgencia()!=null && !info.getRefAgencia().isEmpty()){
						refAg = info.getRefAgencia().replaceAll("-", "");
					}
					
					// ESTE CAMPO SE QUITA ANTES DE SUBIR A PRODUCCION 
					book.getHotel().setTotalNet(book.getHotel().getTotalNet() + 2);

					// ESTE CAMPO SE QUITA ANTES DE SUBIR A PRODUCCION 
					
					Double precioTotal = calculaMontoTotal(hotel,info);
					calculaMontosComision(hotel,book);

					
					HConReservationsVo reserva = new HConReservationsVo();
					reserva.setCveReservacion(book.getReference());
					reserva.setCveUsuario(usuario.getUsuario());
					reserva.setCveAgencia(usuario.getAgencia().getReferencia());
					reserva.setRefAgencia(refAg);
					reserva.setNomAgencia(usuario.getAgencia().getNombre());
					reserva.setStatusReserva(StatusReservaEnum.STATUS_CONFIM);
					reserva.setFchCheckin(info.getSearch().getCheckIn());
					reserva.setFchCheckout(info.getSearch().getCheckOut());
					reserva.setCveHotel(hotel.getIdHotel());
					reserva.setNomHotel(hotel.getName());
					reserva.setNochesTotales(info.getSearch().getNumNomches());
					reserva.setPrecioTotal(""+precioTotal);
					reserva.setAvailStatus(book.getStatus());
					reserva.setCurrency(book.getHotel().getCurrency());
					reserva.setCvePlataforma(hotel.getGlobalizerType().toInt());
					reserva.setPrecioNeto(hotel.getPrecioNetoAux()+"");
					reserva.setPagoAgencia(hotel.getPrecioAgencia()+"");
					reserva.setPrecioResponse(book.getHotel().getTotalNet()+"");
					reserva.setComision(hotel.getComision());
					reserva.setComisionCliente(hotel.getComisionCliente());
					reserva.setFormaPago(datosGenerales.getTipoPago());
					reserva.setDestino(hotel.getCityName());
					reserva.setPais(hotel.getCountry());
					//reserva.setPrecioPublicoSinCb(precioPublicoSinCb);
					
					if(!HConReservationsDao.insertRecord(reserva)){
						HConReservationsDao.insertRecord(reserva);
					}
					
//					boolean insertReserva = HConReservationsDao.insertRecord(book.getReference(),hotel.getGlobalizerType().toInt() , usuario.getUsuario(),usuario.getAgencia().getReferencia(),refAg, usuario.getAgencia().getNombre(),
//							StatusReservaEnum.STATUS_CONFIM,
//							info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
//							hotel.getName(), info.getSearch().getNumNomches(), hotel.getPrecioTotal(),
//							book.getStatus(), book.getHotel().getCurrency() , hotel.getPrecioNetoAux(), hotel.getPrecioAgencia(), book.getHotel().getTotalNet()+"", hotel.getComision() ,hotel.getComisionCliente(),
//							datosGenerales.getTipoPago(),
//							hotel.getCityName(), hotel.getCountry());
//					
//					if(!insertReserva){
//						HConReservationsDao.insertRecord(book.getReference(),hotel.getGlobalizerType().toInt(), usuario.getUsuario(),usuario.getAgencia().getReferencia(),refAg, usuario.getAgencia().getNombre(),
//							StatusReservaEnum.STATUS_CONFIM,
//							info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
//							hotel.getName(), info.getSearch().getNumNomches(), hotel.getPrecioTotal(),
//							book.getStatus(), book.getHotel().getCurrency() ,hotel.getPrecioNetoAux(), hotel.getPrecioAgencia(), book.getHotel().getTotalNet()+"", hotel.getComision() ,hotel.getComisionCliente(),
//							datosGenerales.getTipoPago(),
//							hotel.getCityName(), hotel.getCountry());
//					}
					
//					for(CuartoTipo tipo : info.getCuartoHuesped()){
//						for(HuespedData huesped : tipo.getHuespedes()){
//							HConHuespedDao.insertRecord(book.getReference(),GlobalizerTypeEnum.TYPE_HB.toInt(), usuario.getAgencia().getReferencia(), huesped.getTipo(), "", huesped.getNombres(), huesped.getApellidos(), huesped.getEdad()+"", "", huesped.getRoomId()+"_"+tipo.getNombre());
//						}
//					}
					
					boolean insertHuesped = HConHuespedDao.insertRecord(book.getReference(),hotel.getGlobalizerType().toInt(), usuario.getAgencia().getReferencia(), TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(), info.getNombre(), info.getApellido(), info.getEdad()+"", info.getEmail(), info.getTelefono(), "");
					
					if(!insertHuesped){
						HConHuespedDao.insertRecord(book.getReference(),hotel.getGlobalizerType().toInt(), usuario.getAgencia().getReferencia(), TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(), info.getNombre(), info.getApellido(), info.getEdad()+"", info.getEmail(), info.getTelefono(), "");
					}
					
					//TODO lista de respuestas en genericResponse
					response = new BookingResponse(200,"success",false);
					
					PoliticaCanBean politica = limiteCancelacion(info,book,hotel);
					
					HConPosterioresDao.insertRecord(book.getReference()+"",hotel.getGlobalizerType().toInt(), "", politica.getFechaLimiteDate(), politica.getMensajeCanc(), politica.getObservacionesHotel().toString(), null, null, info.getEmailAgencia());
					
					response.setCveReserva(book.getReference());
					response.setPlataforma(hotel.getGlobalizerType());
					response.setObjectResponse(book);
					response.setPoliticaCancel(politica);
					
				}
				
			}
			
			
			else{
				response = new BookingResponse(xmlResponse.getCodeError(),xmlResponse.getMessage(),true);
			}
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return response;
	}
	
	//TODO parche forma de pago Deposito/transferencia
	private Double calculaMontoTotal(HotelBean hotel, HuespedInfo info) {
		PaymentData payment = info.getPayment();
		if("DT".equals(payment.getType()) && datosGenerales.getCargoServicioElegido() > 0d){
			
			hotel.setPrecioTotal(RateService.publicRateAgency(hotel.getPrecioAgencia(), datosGenerales.getComisionRestel()));
			datosGenerales.setTipoPago(payment.getType());
		}
		return hotel.getPrecioTotal();
	}

	private String obtenerXML2(HotelBean hotel, HuespedInfo info, String reference){
		
		//https://api.test.hotelbeds.com/hotel-content-api/1.0/hotels/7747?language=CAS&useSecondaryLanguage=false
		try {
			
			BookingRQ book = new BookingRQ();
			
			book.setLanguage("CAS");
			//book.setXmlns("http://www.hotelbeds.com/schemas/messages");
			book.setClientReference(reference);
			Holder h = new Holder();
			h.setName(info.getNombre());
			h.setSurname(info.getApellido());
			
			book.setHolder(h);
			
			Rooms rooms = new Rooms();
			int i = 1;
			
			Map<String, RoomTypeBean> roomsType = hotel.getRoomsType();
			
			for(RoomTypeBean roomType : roomsType.values()){
				for(RoomBean roomBean:roomType.getRooms()){
					
					if(roomBean.getCantidad()>0){
						
						for(CuartoTipo tipo: roomBean.getHuespedes()){
							Room room = new Room();
							Paxes paxes = new Paxes();
							for(HuespedData huesped : tipo.getHuespedes()){
								Pax pax = new Pax();
								pax.setRoomId(i);
								pax.setName(huesped.getNombres());
								pax.setSurname(huesped.getApellidos());
								if(huesped.getTipo() == TipoHuespedEnum.TIPO_HUESPED_NINO){
									pax.setAge(huesped.getEdad());
									pax.setType("CH");
								}else{
									pax.setType("AD");
									//pax.setAge(30);
								}
								paxes.getPax().add(pax);
							}
							room.setPaxes(paxes);
							room.setRateKey(tipo.getRateKey());
							rooms.getRoom().add(room);
						}
					}
				}
			}
			
			book.setRooms(rooms);
			
			return TranslateXML.classToXML(book, BookingRQ.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return "";
	}
	
	private void calculaMontosComision(HotelBean hotel, Booking book) {
		try{
		
		//hotel.getPrecioNeto(), hotel.getPrecioAgencia(), book.getHotel().getTotalNet()+"", hotel.getComision() ,hotel.getComisionCliente();
		
		//double precioNetoMx = hotel.getPrecioNeto() * tipoCambio;
			
			hotel.setPrecioNetoAux(hotel.getPrecioNeto());

			if(hotel.getPrecioNeto() < book.getHotel().getTotalNet()){
				
				double diferencia = book.getHotel().getTotalNet() - hotel.getPrecioNeto();
				if(diferencia > 1){
					// envia mail de notificacion con el error
					StringBuffer buf = new StringBuffer();
					buf.append(" \r\n");
					buf.append("Validar reserva de Hotelbeds, hubó un cambio en la tarifa de la reserva:"+book.getReference()+"\r\n");
					buf.append("\r\n");
					buf.append("Precio Neto cotizado:"+hotel.getPrecioNeto()+" "+book.getHotel().getCurrency()+"\r\n");
					buf.append("\r\n");
					buf.append("Precio Neto despues de reservar:"+book.getHotel().getTotalNet()+" "+book.getHotel().getCurrency()+"\r\n");
					buf.append("\r\n");
					buf.append("\r\n");
					buf.append("Tipo de cambio:"+getTipoCambio(book.getHotel().getCurrency())+"\r\n");
					buf.append("\r\n");
					buf.append("\r\n");
					EmailUtils.errorMsg("Verificar monto de reserva "+book.getReference(), buf.toString());
				}
				
				//recalcula la informacion
				
				//setPrecioTotal(precio);
				//setPrecioTotalPublico(precio);
				
//				String comStr = VariablesApp.getParameter("COMISION_HB");
//				Double comisionHb = comStr !=null&& !comStr.isEmpty()? Double.parseDouble(comStr):12;
				//Double comisionAgencia =  datosGenerales.getComisionHotelbeds();
				Double comisionContravel = datosGenerales.getComisionContravel();
//				Double comisionDefault = comisionHb+datosGenerales.getComisionContravel();
				
//				Double precioDefault = book.getHotel().getTotalNet()*100/(100-comisionDefault);
//				Double precioAgencia = book.getHotel().getTotalNet()+((precioDefault*comisionContravel)/100);
				Double precioAgencia = RateService.addCommission(book.getHotel().getTotalNet(), comisionContravel);
				//Double precioAgencia = RateService.publicRateAgency(precioDefault, comisionHb);

				hotel.setPrecioAgencia(precioAgencia);
				
//				double comisionCliente = 100-(precioAgencia*100/hotel.getPrecioTotal());
//				
//				double comisionTotal = 100-(book.getHotel().getTotalNet()*100/hotel.getPrecioTotal());
				
				//asigna 
				
				logger.debug("Recalculando comisiones");
				
			}
		
		}catch(Exception e){
			logger.debug("Error al calcular montos",e);
		}
		
	}
	
	private PoliticaCanBean limiteCancelacion(HuespedInfo info, Booking book,	HotelBean hotel) {
		PoliticaCanBean politica = new PoliticaCanBean();
		try {
			
			int diasCancel = 0;
			int diasCancelBook = 0;
			
			//Fecha tomada de la respuesta del booking
			
			try{
				for(com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room r : book.getHotel().getRooms().getRoom()){
					Rates rates = r.getRates();
					Rate rate = rates.getRate();
					
					List<CancellationPolicy> policies = rate.getCancellationPolicies().getCancellationPolicy();
					
					for(CancellationPolicy policy : policies){
					
						Date fechaCancelActualizada = BasicFunctions.addDaysToDate(BasicFunctions.dateRemoveTime(policy.getFrom().toGregorianCalendar().getTime()), -1*VariablesApp.DIAS_ENTRA_GASTOS_HB);
						//Date fechaCancel = policy.getFrom().toGregorianCalendar().getTime();
						int days = BasicFunctions.daysBetweenDatesRound(book.getHotel().getCheckIn().toGregorianCalendar().getTime(),fechaCancelActualizada);
						
						//obtiene el maximo dias para cancelar
						diasCancelBook = diasCancelBook < days ? days:diasCancelBook;
						
						//montoPolicy += policy.getAmount();
					}
				}
			}catch(Exception e){
				//en caso de que no exista el nodo de politica de cancelación
				logger.debug(e,e);
			}
			
			//fecha tomada de la cotizacion
			for(RoomTypeBean r : hotel.getRoomsType().values()){
				for(RoomBean b : r.getRoomsSelected()){
					RegimenBean rb = b.getRegimenSeleccionado();
					//obtiene el maximo dias para cancelar
					diasCancel = diasCancel < rb.getCancelationDays()? rb.getCancelationDays():diasCancel;
				}
			}
			
			if(Math.abs(diasCancelBook - diasCancel) > 2){
				StringBuffer buf = new StringBuffer();
				buf.append("\r\n");
				buf.append("Verificar la fecha de cancelacion de la reserva "+book.getReference()+"\r\n");
				buf.append("\r\n");
				buf.append("Dias para cancelar sin gastos en consulta:"+diasCancel+" \r\n");
				buf.append("Dias para cancelar sin gastos en booking:"+diasCancelBook+" \r\n");
				EmailUtils.errorMsg("Error al crear Reserva Hotelbeds - Fecha de cancelacion ", buf.toString());
			}
			
			Date fechaCancelacion = BasicFunctions.addDaysToDate(info.getSearch().getCheckIn(), (-1)*(diasCancel));

			Date fechaActual = new Date(System.currentTimeMillis());
			
			String msgCancel = "";
			
			
			if(fechaCancelacion.before(fechaActual)){
				// si la fecha de cancelacion es antes de la fecha actual, se usa la actual
			
				fechaCancelacion = fechaActual;
				
				msgCancel = "En caso de cancelar esta reserva se hará un cobro por gastos de cancelación";
				
			}else{
				msgCancel = "Tiene hasta el dia "+BasicFunctions.dateToString(fechaCancelacion, "dd 'de' MMMM 'del' yyyy")+" para cancelar sin cargos";
			}
			
			//Date fechaLimitePago = BasicFunctions.addDaysToDate(fechaCancelacion, (-1)*VariablesApp.DIAS_LIMITE_PAGO_HB);
			
			Date fechaLimitePago = BasicFunctions.addDaysToDate(info.getSearch().getCheckIn(), (-1)*(diasCancel+VariablesApp.DIAS_LIMITE_PAGO_HB));
			
			if(fechaLimitePago.before(fechaActual)){
				fechaLimitePago = fechaActual;
			}
			
			politica.setDiasAntelacion(diasCancel);
			politica.setFechaLimiteDate(fechaLimitePago);
			politica.setMensajeCanc(msgCancel);
			
		} catch (ParseException e) {
			logger.debug("Error al crear CataConfirma");
			e.printStackTrace();
		}
		return politica;
	}
	
	public void enviarMailError(String msg, String xmlRequest, GenericResponse xmlResponse, UsuarioSesion usuario, List<String> filesXml){
		try{
			StringBuffer buf = new StringBuffer();
			buf.append(msg+" \r\n");
			buf.append("\r\n");
			buf.append("\r\n");
			buf.append(xmlResponse.getResponseMessage2()+"\r\n");
			buf.append("\r\n");
			buf.append("\r\n");
			buf.append("Agencia: "+usuario.getAgencia().getReferencia()+" Usuario:"+usuario.getUsuario()+"\r\n");
			buf.append("\r\n");
			buf.append(xmlRequest+"\r\n");
			buf.append("\r\n");
			buf.append("\r\n");
			buf.append(xmlResponse.getResponseMessage()+"\r\n");
			
			//EmailUtils.errorMsg("Error al crear Reserva Hotelbeds", buf.toString());
			
			
			String currentPath = fileXml.getCurrentPathFilesXml();
			fileXml.copyToFolder(currentPath, filesXml);
			
			String[] filePaths = filesXml.toArray(new String[0]);
			for(int i = 0;i < filePaths.length; i++){
				filePaths[i] = currentPath + filePaths[i];
			}
			
			EmailUtils.errorXML("Error al crear reserva Hotelbeds", buf.toString(), filePaths);
			
		}catch(Exception e){
			logger.debug("Error",e);
			EmailUtils.emailMsg("Error al enviar email errror", "Error hotelbeds", "guillermo.martinez@contravel.com.mx");
		}
	}
	
	private double getTipoCambio(String moneda) {
		
		if(moneda!=null && !moneda.isEmpty()){
			if("MXN".equals(moneda)){
				return 1;
			}else if("USD".equals(moneda)){
				return datosGenerales.getTipoCambio();
			}
		}
		return 0;
	}

}
