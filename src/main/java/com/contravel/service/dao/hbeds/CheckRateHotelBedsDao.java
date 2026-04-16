package com.contravel.service.dao.hbeds;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.datatype.XMLGregorianCalendar;

import org.apache.log4j.Logger;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomStateEnum;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.globalizer.hotelbeds.ratecomments.RateCommentDetailsRS;
import com.contravel.globalizer.hotelbeds.ratecomments.RateCommentDetailsRS.RateComments.RateComment;
import com.contravel.globalizer.hotelbeds.rates.CheckRateRS;
import com.contravel.globalizer.hotelbeds.rates.CheckRateRS.Hotel;
import com.contravel.globalizer.hotelbeds.rates.CheckRateRS.Hotel.Rooms.Room;
import com.contravel.globalizer.hotelbeds.rates.CheckRateRS.Hotel.Rooms.Room.Rates;
import com.contravel.globalizer.hotelbeds.rates.CheckRateRS.Hotel.Rooms.Room.Rates.Rate;
import com.contravel.globalizer.hotelbeds.rates.CheckRateRS.Hotel.Rooms.Room.Rates.Rate.CancellationPolicies.CancellationPolicy;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class CheckRateHotelBedsDao extends ConnectionHttps{
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(CheckRateHotelBedsDao.class);
	
	private FileHelperXML fileXml = null;
	
	private UsuarioSesion usuario = null;
	
	private DatosGeneralesManaged datosGenerales = null;
	
	private CommentsDetailHotelBedsDao comments = null;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		//HotelDetailHotelBedsDao search = new HotelDetailHotelBedsDao();
		
		//search.getDetails("723991");
	}
	
	public CheckRateHotelBedsDao(){

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		
		usuario = datosGenerales.getFormBeanUser();
		comments = new CommentsDetailHotelBedsDao();
	}

	public GenericResponse searchChangeRate(SearchVo search, HotelBean hotel, boolean validaHabitaciones){
		GenericResponse response = new GenericResponse(99, "error interno", false);
		
		try{
			
			boolean buscaRate = true;
			
			for(RoomTypeBean type :hotel.getListTypeRoom()){
				for(RoomBean room :type.getRoomsSelected()){
					if(room.getRegimenSeleccionado().getStatusRegimen() == RoomStateEnum.RECHECK ){
						buscaRate = true;
					}else{
						if(room.getRegimenSeleccionado().getRateCommentsId() != null && !room.getRegimenSeleccionado().getRateCommentsId().isEmpty()){
							RateCommentDetailsRS comm = comments.getCommentsDetails(hotel.getCityId(),room.getRegimenSeleccionado().getRateCommentsId(), search);
							if(comm != null && comm.getRateComments()!= null && comm.getRateComments().getRateComment() != null){
								for(int i = 0; i < comm.getRateComments().getRateComment().size(); i++){
									RateComment det = comm.getRateComments().getRateComment().get(i);
									String brkLine = i == 0 ? "":" \n"; 
									room.getRegimenSeleccionado().setRateCommentsStr(room.getRegimenSeleccionado().getRateCommentsStr()+brkLine+det.getDescription());
								}
							}
						}
					}
				}
			}
			
			if(buscaRate){
				
				String user = usuario.getUsuario();
				boolean termina = false;
				
				do{
					String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmmss").toUpperCase();
					
					String xmlRequest = obtenerXML(hotel);
					
					String destino = search.getDestino()!=null? search.getDestino().replaceAll("/", ""):"";
					String fileRequest = "CheckRate_"+user+"_"+destino+"_"+fecha+"_RQ.xml";
					String fileResponse = "CheckRate_"+user+"_"+destino+"_"+fecha+"_RS.xml";
					
					fileXml.archivoXML1(xmlRequest, fileRequest, true);
					
					String urlHttps = connection.getIp()+connection.getSID()+"/checkrates";
					
					GenericResponse xmlResponse = invoke(urlHttps, "", xmlRequest, METHOD_POST, null);
					
					fileXml.archivoXML1(xmlResponse.getResponseMessage(), fileResponse, true);
					
					search.getSearchFiles().add(fileRequest);
					search.getSearchFiles().add(fileResponse);
					
					if(xmlResponse.getCodeError() == 200){
						
						CheckRateRS rateCheck = (CheckRateRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), CheckRateRS.class);
						
						//List<HotelBean> hotelList = getHotels(avail, search);
						
						//resp.addAll(detail);
						response =  actualizaHotel(rateCheck, hotel,search);
						termina = true;
						
					}else if(validaHabitaciones && xmlResponse.getCodeError()==500){
						if(xmlResponse.getResponseMessage()!=null && xmlResponse.getResponseMessage().toLowerCase().indexOf("hotel not available")>=0){
							
							
//							int numTypeFinalizados = 0;
//							for(RoomTypeBean type :hotel.getListTypeRoom()){
//								RoomBean anterior = null;
//								for(int i=0 ; i < type.getRooms().size() ; i++){
//									RoomBean room = type.getRooms().get(i);
//									if(anterior!=null){
//										room.setCantidad(anterior.getCantidad());
//										anterior.getRegimenSeleccionado().setStatusRegimen(RoomStateEnum.NO_AVAILABLE);
//										anterior.setCantidad(0);
//										break;
//									}else if(room.getCantidad()>0){
//										anterior = room;
//										anterior.setDisponible(false);
//											
//										if(i+1 == type.getRooms().size()){
//											//termina = true;
//											numTypeFinalizados++;
//											break;
//										}
//									}
//								}
//							}
//							if(numTypeFinalizados == hotel.getListTypeRoom().size()){
//								termina = true;
//							}
							
							int resp = avanzaCuartos(hotel.getListTypeRoom().get(0).getRooms(), hotel.getListTypeRoom(), 0);
							
							if(resp == 2){
								for(RoomTypeBean type :hotel.getListTypeRoom()){
									for(RoomBean room :type.getRooms()){
										room.setDisponible(false);
										room.getRegimenSeleccionado().setStatusRegimen(RoomStateEnum.NO_AVAILABLE);
									}
								}
								termina = true;
							}
							response.setCodeError(10);
							response.setMessage("El hotel ya no esta disponible");
							
						}else{
							response.setCodeError(10);
							response.setMessage("El hotel ya no esta disponible");
							termina = true;
						}
					}else{
						response.setCodeError(10);
						response.setMessage("El hotel ya no esta disponible");
						termina = true;
					}
					
				}while(!termina);
				
				return response;
			}else{
				logger.debug("No se encontraron tarifas RECHECK - "+hotel.getName());
				response.setCodeError(10);
				response.setMessage("El hotel ya no esta disponible");
			}
			
		}catch (Exception e) {
			e.printStackTrace();
			response.setCodeError(10);
			response.setMessage("El hotel ya no esta disponible");
		}
		return response;
	}
	
	public int avanzaCuartos(List<RoomBean> pila, List<RoomTypeBean> listaPilas, int indicePlia){
		
		int indiceCuartoSelect = 0;
		RoomBean cuartoSelect = null;
		
		//obtiene el cuarto seleccionado
		for(int i=0 ; i < pila.size() ; i++){
			RoomBean room = pila.get(i);
			if(room.getCantidad()>0){
				indiceCuartoSelect = i;
				cuartoSelect = room;
			}
		}
		
		//avanza al siguiente cuarto
		// verifica si es el ultimo elemento
		if(indiceCuartoSelect+1 == pila.size()){
			
			//hay mas pilas?
			if(listaPilas.size() > indicePlia+1){ // SI
				
				pila.get(0).setCantidad(cuartoSelect.getCantidad());
				if(pila.size() > 1){
					cuartoSelect.setCantidad(0);
				}
				
				return avanzaCuartos(listaPilas.get(indicePlia+1).getRooms(), listaPilas, indicePlia+1);
			}else{  // NO
				return 2;
			}
		}else{
			pila.get(indiceCuartoSelect+1).setCantidad(cuartoSelect.getCantidad());
			cuartoSelect.setCantidad(0);
			return 1;
		}
	}
	
	
	public GenericResponse actualizaHotel(CheckRateRS detail, HotelBean hotel, SearchVo search) {
		
		GenericResponse response = new GenericResponse(99, "error interno", false);
		
		try{
			
			Map<String,Rate > ratesMap = new HashMap<String, Rate>();
			
			Hotel hotelRate = detail.getHotel();
			Date fechaActual = new Date(System.currentTimeMillis());
			
//			Map<String, String> parametros = VariablesApp.getParameters();
//			String comStr = parametros.get("COMISION_HB");
//			int comision = comStr !=null&& !comStr.isEmpty()? Integer.parseInt(comStr):20;
			
			String comStr = VariablesApp.getParameter("COMISION_HB");
			int comisionHb = comStr !=null&& !comStr.isEmpty()? Integer.parseInt(comStr):12;
			
			Double comisionAgencia =  datosGenerales.getComisionHotelbeds();
			Double comisionContravel = datosGenerales.getComisionContravel();
			Double comisionDefault = comisionHb+datosGenerales.getComisionContravel();
			
			boolean bookable = true;
			
			if(detail.getError()!=null){
				CheckRateRS.Error error = detail.getError();
				String message = error.getMessage();
				
				if(message != null){
					
					if(message.toLowerCase().contains("the initial error was hotel not available")){
						response.setCodeError(10);
						response.setMessage("El hotel ya no esta disponible, por favor no reintente");
					}else if(message.toLowerCase().contains("hotel not available")){
						response.setCodeError(10);
						response.setMessage("El hotel ya no esta disponible");
					}else{
						response.setCodeError(10);
						response.setMessage("No se pudo verificar la tarifa");
					}
				}else{
					response.setCodeError(10);
					response.setMessage("No se pudo verificar la tarifa");
				}
			}
			
			if(hotelRate.getRooms() != null){
				for( Room roomRate : hotelRate.getRooms().getRoom()){
					Rates rates = roomRate.getRates();
					for(Rate rate :rates.getRate()){
						ratesMap.put(rate.getRateKey(), rate);
					}
				}
				
				for(RoomTypeBean type :hotel.getListTypeRoom()){
					for(RoomBean room :type.getRoomsSelected()){
						//se ponen disponibles en caso de que ratechek devuelva datos
						room.setDisponible(true);
						String rateKey = room.getRegimenSeleccionado().getCodigoRegimenLin().get(0);
						Rate rate = ratesMap.get(rateKey);
						if(rate!=null){
							RegimenBean regimen = room.getRegimenSeleccionado();
							double precioOldNeto = BasicFunctions.getDecimal(2, regimen.getPrecioNeto());
							double precioNewNeto = BasicFunctions.getDecimal(2, rate.getNet());
							if(rate.getRateComments() != null && !rate.getRateComments().isEmpty()){
								regimen.setRateCommentsStr(rate.getRateComments());
							}else if(regimen.getRateCommentsId() != null && !regimen.getRateCommentsId().isEmpty()){
								RateCommentDetailsRS  comm = comments.getCommentsDetails(hotel.getCityId(),regimen.getRateCommentsId(), search);
								if(comm != null && comm.getRateComments()!= null && comm.getRateComments().getRateComment() != null){
									for(int i = 0; i < comm.getRateComments().getRateComment().size(); i++){
										RateComment det = comm.getRateComments().getRateComment().get(i);
										String brkLine = i == 0 ? "":" \n";
										regimen.setRateCommentsStr(regimen.getRateCommentsStr()+brkLine+det.getDescription());
									}
								}
							}
							if(precioOldNeto != precioNewNeto){
								
								double precioOldPublic = BasicFunctions.getDecimal(2, regimen.getPrecioPublico());
								
								Double precioDefault = precioNewNeto*100/(100-comisionDefault);
								Double precioAgencia = precioNewNeto+((precioDefault*comisionContravel)/100);
								
								double precioNewPublic = BasicFunctions.getDecimal(2, (precioAgencia*100/(100-comisionAgencia)));
								
								logger.debug("Actualizando precio neto CheckRates, Antes:"+precioOldNeto+" Nuevo:"+precioNewNeto);
								logger.debug("Actualizando precio publico CheckRates, Antes:"+precioOldPublic+" Nuevo:"+precioNewPublic);
								
								regimen.setChangeRate(true);
								regimen.setOldPrecioNeto(precioOldNeto);
								regimen.setPrecioNeto(precioNewNeto);
								
								regimen.setOldPrecioPublic(regimen.getPrecioPublico());
								regimen.setPrecioPublico(precioNewPublic);
								
								regimen.setPrecioNetoAgencia(precioAgencia);
								
								//actualiza los precios del hotel
								if(Math.abs(precioOldNeto-precioNewNeto ) > 0.07){
									hotel.setMsgAlerta("La tarifa ha sido actualizada por el proveedor");
								}
								
								
								
							}
							
							regimen.setStatusRegimen(RoomStateEnum.toEnumHb(rate.getRateType()));
							//room.setAvailStatus(RoomStateEnum.toEnumHb(rate.getRateType()));
							if(!"BOOKABLE".equals(rate.getRateType())){
								bookable = false; 
							}
							
							try{
								if("NRF".equals(rate.getRateClass())){
									regimen.setReembolsable(false);
								}
								if(rate.getCancellationPolicies() != null){
									
									StringBuffer buf = new StringBuffer();
									
									if(rate.getCancellationPolicies() != null && rate.getCancellationPolicies() != null && !rate.getCancellationPolicies().getCancellationPolicy().isEmpty()){
										
										int daysToCancel = 0;
										
										List<CancellationPolicy> policies = rate.getCancellationPolicies().getCancellationPolicy();
										
										for(CancellationPolicy policie : policies){
											double tipoCambio = getTipoCambio(hotelRate.getCurrency());
											double montoCancel = BasicFunctions.getDecimal(2, (policie.getAmount()));
											XMLGregorianCalendar fechaCancel = policie.getFrom();
											Date fechaCancelActualizada = BasicFunctions.addDaysToDate(BasicFunctions.dateRemoveTime(fechaCancel.toGregorianCalendar().getTime()), -1*VariablesApp.DIAS_ENTRA_GASTOS_HB);
											int days = BasicFunctions.daysBetweenDatesRound(hotelRate.getCheckIn().toGregorianCalendar().getTime(), fechaCancelActualizada);
											
//											if("NRF".equals(rate.getRateClass())){
//												buf.append("En caso de cancelación el importe no es reembolsable ");
//											}else{
//												buf.append("En caso de cancelar "+days+" días antes de la fecha de entrada se hará un cargo de $"+montoCancel+" MXN.");
//											}
											
											long porcentaje = Math.round(montoCancel*100/regimen.getPrecioNeto());
											
											logger.debug("Porcentaje Cancel:"+porcentaje+" - "+(montoCancel*100/regimen.getPrecioPublico()));
											
											if(daysToCancel > 0 ){
												buf.append("<br/>");
											}
											if("NRF".equals(rate.getRateClass())){
												buf.append("En caso de cancelación el importe no es reembolsable. ");
											}else if(fechaActual.after(fechaCancelActualizada)){
												buf.append("En caso de cancelar esta reservación se hara un cargo del "+porcentaje+"%. ");
											}else{
												buf.append("Cancelaciones despues del "+BasicFunctions.dateToString(fechaCancelActualizada, "dd-MMM-yyyy")+" se hará un cargo del "+porcentaje+"%. ");
											}
											
											if(daysToCancel < days){
												regimen.setCancelationDays(days);
												daysToCancel = days;
											}
										}
										
										regimen.setCancelationDesc(buf.toString());
										
									}
									
								}
							}catch (Exception e) {
								logger.debug("Error al recuperar politica de cancelacion", e);
								e.printStackTrace();
							}
							
							
						}else{
							logger.debug("No hay tarifa nueva:"+rateKey);
						}
					}
				}
				
				hotel.actualizaPrecioTotal();
				hotel.setBookable(bookable);
				response.setCodeError(200);
				return response;
			}
		}catch (Exception e) {
			e.printStackTrace();
			logger.debug(e);
		}
		
		return response;
	}

	private String obtenerXML(HotelBean hotel){
		StringBuffer buf = new StringBuffer();
		
		//https://api.test.hotelbeds.com/hotel-content-api/1.0/hotels/7747?language=CAS&useSecondaryLanguage=false
		try {			
			
			buf.append("<checkRateRQ xmlns=\"http://www.hotelbeds.com/schemas/messages\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" upselling=\"false\" language=\"CAS\">");
				buf.append("<rooms>");
				
			for(RoomTypeBean type :hotel.getListTypeRoom()){
				for(RoomBean room :type.getRoomsSelected()){
					//if(room.getRegimenSeleccionado().getStatusRegimen() == RoomStateEnum.RECHECK ){
						buf.append("<room rateKey=\""+room.getRegimenSeleccionado().getCodigoRegimenLin().get(0)+"\"/>");
					//}
				}
			}
				buf.append("</rooms>");
			buf.append("</checkRateRQ>");
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return buf.toString();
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
