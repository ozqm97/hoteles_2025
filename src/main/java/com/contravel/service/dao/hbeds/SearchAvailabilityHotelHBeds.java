package com.contravel.service.dao.hbeds;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.xml.datatype.XMLGregorianCalendar;


import org.apache.log4j.Logger;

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
import com.contravel.data.app.InputRoom;
import com.contravel.data.hb.HotelBeanHotelBeds;
import com.contravel.data.hb.RoomBeanHotelBeds;
import com.contravel.data.hb.RoomTypeBeanHotelBeds;
import com.contravel.db.daos.HbedsHotelesDao;
import com.contravel.db.daos.HbedsHotelesVo;
import com.contravel.database.logic.HTSCategoriasVo;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels.Hotel;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels.Hotel.Rooms;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels.Hotel.Rooms.Room;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels.Hotel.Rooms.Room.Rates;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels.Hotel.Rooms.Room.Rates.Rate;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels.Hotel.Rooms.Room.Rates.Rate.CancellationPolicies.CancellationPolicy;
import com.contravel.interfaces.SearchAvailability;
import com.contravel.globalizer.hotelbeds.availability.output.AvailabilityRS.Hotels.Hotel.Rooms.Room.Rates.Rate.Promotions;
import com.contravel.lang.ConnectionData;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.utils.BasicFunctions;

public class SearchAvailabilityHotelHBeds extends ConnectionHttps implements SearchAvailability{
	
	private FileHelperXML fileXml = null;
	
	private ConnectionData connection;
	
	public static final Logger logger = Logger.getLogger( SearchAvailabilityHotelHBeds.class );
	
	private DatosGeneralesManaged datosGenerales;
	
	public SearchAvailabilityHotelHBeds() {
		super();
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
	}
	
	@PostConstruct
	public void init() {
		logger.debug("Asignando ruta xml");
		
	}
	
	public List<HotelBean> search(SearchVo search){
		
		List<HotelBean> hoteles = new ArrayList<HotelBean>();
		try{
			if(connection == null){
				connection = VariablesApp.getConnectHb();
			}
			if(datosGenerales == null){
				datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
			}
			
			UsuarioSesion usuario = datosGenerales.getFormBeanUser();
			String user = usuario.getUsuario();
			//List<HtsDestinosVo> destinosHd = getDestinosBusqueda(destinos);
				
//			System.out.println("Busqueda HotelBeds:"+(destinosHd.size() > 0));
//			logger.debug("Busqueda HotelBeds:"+(destinosHd.size() > 0));
			
//			if(destinosHd.size() > 0){
				
//				for(HtsDestinosVo destino:destinosHd){
			
			Map<String, InputRoom> mapaCuartos = getMapaCuartos(search);
			
					String xmlRequest = obtenerXML(search, mapaCuartos);
					
					String destino = search.getDestino()!=null?search.getDestino().replaceAll("/", ""):"";
					
					String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ddMMMyyyyHHmmss").toUpperCase();
					
					fileXml.archivoXML1(xmlRequest, "Hotel_"+user+"_"+destino+"_"+fecha+"_RQ.xml", true);
					
					String urlHttps = connection.getIp()+connection.getSID()+"/hotels";
					
					GenericResponse response = invoke(urlHttps,"",xmlRequest, METHOD_POST, null);
					
					fileXml.archivoXML1(response.getResponseMessage(), "Hotel_"+user+"_"+destino+"_"+fecha+"_RS.xml", true);
					
					if(response.getCodeError() == 200){
						AvailabilityRS avail = (AvailabilityRS)TranslateXML.xmlToClass(response.getResponseMessage(), AvailabilityRS.class);
						
						List<HotelBean> hotelList = getHotels(avail, search, mapaCuartos);
						
						if(hotelList!=null){
						
							hoteles.addAll(hotelList);
						}
					}
//				}
//			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}

		return hoteles;
	}
	
//	private List<HtsDestinosVo> getDestinosBusqueda(SearchVo search) {
//		List<HtsDestinosVo> lista = new ArrayList<HtsDestinosVo>();
//		if(search != null){
////			
////			for(DestinoInfo ciudad:search.getCiudadesElegidas()){
////				if(ciudad.getCatPlataformaId() == GlobalizerTypeEnum.TYPE_HB){
////					lista.add(ciudad);
////				}
////			}
//			try{
//				
//				List<HtsDestinosVo> destinos = null;
//				
//				if(search.getDestinoTipo() == DestinoTypeEnum.TYPE_DESTINO){
//					destinos = BusquedaDestinosDao.searchDestinosById(search.getDestino());
//				}else if(search.getDestinoTipo() == DestinoTypeEnum.TYPE_CIUDAD){
//					destinos = BusquedaDestinosDao.searchCiudadesById(search.getDestino());
//				}
//				
//				for(HtsDestinosVo destino:destinos){
//					if(destino.getCatPlataformaId() == GlobalizerTypeEnum.TYPE_HB){
//						lista.add(destino);
//					}
//				}
//				
//			}catch(Exception e){
//				e.printStackTrace();
//			}
//			
//		}
//		return lista;
//	}
//	
	private List<HotelBean> getHotels(AvailabilityRS avail, SearchVo search, Map<String, InputRoom> mapaCuartos){
		
		List<HotelBean> hotelList = new ArrayList<HotelBean>();
		
		try{
			
			Hotels hoteles = avail.getHotels();
			List<String> codes = new ArrayList<String>();
			
			if(hoteles.getTotal() == 0){
				logger.debug("Busqueda de hotel no obtuvo resultados:"+search.getIdHotel()+" - "+search.getDestino());
				return null;
			}
			
			for(Hotel h : hoteles.getHotel()){
				 codes.add(h.getCode());
			}
			
			Map<String, HbedsHotelesVo> infoHotel = HbedsHotelesDao.searchHoteles(codes.toArray(new String[0]));
			
			for(Hotel h : hoteles.getHotel()){
				HotelBean hotel = new HotelBeanHotelBeds();
				
				hotel.setIdHotel(h.getCode());
				hotel.setIdHotelTripAdv(h.getCode());
				
				String name = BasicFunctions.removeTildes(h.getName());
				String ciudad=h.getDestinationName();
//				if(h.getZoneName()!=null){
//					ciudad = h.getDestinationName()+" "+h.getZoneName();
//				}
				
				hotel.setName(name.toUpperCase());
				hotel.setCityId(h.getDestinationCode());
				hotel.setCityName(ciudad);
				
				if(infoHotel != null && infoHotel.containsKey(h.getCode())){
					HbedsHotelesVo info = infoHotel.get(h.getCode());
					if(info.getImagePath() !=null && !info.getImagePath().isEmpty() ){
						hotel.setImageURL("http://photos.hotelbeds.com/giata/"+info.getImagePath());
					}else{
						hotel.setImageURL("/image/noHotel.gif");
					}
					hotel.setDescripcion(info.getDescription());
				}else{
					hotel.setImageURL("/image/noHotel.gif");
				}
				//hotel.setPlataformaImg(search.getContext()+"/image/logo-hotelbeds_min.png");
				//hotel.setPlataformaId(GlobalizerTypeEnum.TYPE_HB.toInt());
				//hotel.setIp(params.getIpCliente());
				
//				if(h.getReviews() != null){
//					for(Review rev : h.getReviews()){
//						if("TripAdvisor".equalsIgnoreCase(rev.getSource())){
//							hotel.setRatingTripAdvisor(Float.valueOf(rev.getRating()));
//						}
//					}
//				}
				
				Map<String, HTSCategoriasVo> categorias =  VariablesApp.getCategorias();
				
				if(categorias != null && categorias.get(h.getCategoryCode()+"_"+HotelPlataformEnum.TYPE_HB.toInt()) != null){
					HTSCategoriasVo categoria =  categorias.get(h.getCategoryCode()+"_"+HotelPlataformEnum.TYPE_HB.toInt());
					hotel.setCategoriNum(Double.parseDouble(categoria.getNumCategoria()+""));
					hotel.setCategoriaDesc(categoria.getNombre());
					//hotel.setCategoriaId(categoria.getClave());
				}else{
					hotel.setCategoriaDesc(h.getCategoryName());
					//hotel.setCategoriaId(h.getCategoryCode());
					hotel.setCategoriNum(0.0);
				}
				
//				if(h.getImage()!=null && h.getImage().startsWith("//")){
//					hotel.setImageURL("http:"+h.getImage());
//				}else{
//					hotel.setImageURL(h.getImage());
//				}
				//hotel.setDireccion(BasicFunctions.removeTildes(h.getStreet()));
				
				//Se obtiene la informacion directamente de la respuesta
				
//				GeoLocation ubicacion = new GeoLocation();
//				ubicacion.setLatitude(h.getLatitude());
//				ubicacion.setLongitude(h.getLongitude());
//
//				hotel.setUbicacionGeo(ubicacion);
				
				
				//hotel.setDescripcionHotel(h.getDescription());
				
				//Map<String, RoomTypeBean> rooms = hotel.getRoomsType();
				
				Map<String, RoomTypeBean> rooms = hotel.getRoomsType();
				
				hotel.setMoneda(h.getCurrency());
				
				getRoomType(h, rooms, search, mapaCuartos);
				logger.debug("HB - "+hotel.getIdHotel()+" "+hotel.getName()+" "+hotel.getPrecioNeto()+" "+hotel.getPrecioTotalPublico());
				
				hotel.actualizaPrecioTotal();
				//Map<String, RoomTypeBean> roomList = extractRooms(h.getRooms(),search);
				//logger.debug(hotel.getHotelId()+" "+hotel.getNombre()+" "+hotel.getPrecioTotalDia()+" "+hotel.getPrecioTotalPublico());
				//hotel.setCuarto(roomList);
								
				hotelList.add(hotel);
			}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return hotelList;
	}
	
	
	
	
	
	public Map<String, RoomTypeBean> getRoomType(Hotel h,  Map<String,RoomTypeBean> roomMapType, SearchVo search, Map<String, InputRoom> mapaCuartos){
		
		Rooms roomsHb = h.getRooms();
		
		List<Room> roomList =  roomsHb.getRoom();
		
		//String comStr = parametros.get("COMISION_HB");
		//int comision = comStr !=null&& !comStr.isEmpty()? Integer.parseInt(comStr):20;
		
		//Double comision =  datosGenerales.getComisionHotelbeds()+datosGenerales.getComisionContravel();
		
		String comStr = VariablesApp.getParameter("COMISION_HB");
		int comisionHb = comStr !=null&& !comStr.isEmpty()? Integer.parseInt(comStr):12;
		
		Double comisionAgencia =  datosGenerales.getComisionHotelbeds();
		Double comisionContravel = datosGenerales.getComisionContravel();
		Double comisionDefault = comisionHb+datosGenerales.getComisionContravel();
		
		Date fechaActual = new Date(System.currentTimeMillis());
		
		for(Room roomWs:roomList){
			
			RoomTypeBeanHotelBeds roomType = null;
			
			Rates rates =  roomWs.getRates();
			
			List<Rate> mealPlans = rates.getRate();
			
			// se obtiene la lista de planes de comida
			if(mealPlans !=null){
			
				for(Rate ratePlan : mealPlans){
					
						//if(RoomStateEnum.AVAILABLE == RoomStateEnum.toEnumHd(plan.getAvailable().getStatus().getValue())){
					if(("BOOKABLE".equals(ratePlan.getRateType()) || "RECHECK".equals(ratePlan.getRateType())) && !"AT_HOTEL".equals(ratePlan.getPaymentType())){
						
						String edadesStr = "";
						
						if(ratePlan.getChildrenAges()!= null && !ratePlan.getChildrenAges().isEmpty()){
							String[] edadesArr = ratePlan.getChildrenAges().split(",");
							Integer[] edadesInt = new Integer[edadesArr.length];
							for(int i = 0 ; i < edadesArr.length; i++){
								edadesInt[i] = Integer.parseInt(edadesArr[i]);
							}
							Arrays.sort(edadesInt);
							edadesStr = BasicFunctions.concat(edadesInt,",");
						}
						
						String keyPaxType = "A"+ratePlan.getAdults()+"C"+ratePlan.getChildren()+"-"+(edadesStr);
						InputRoom cuarto = mapaCuartos.get(keyPaxType);
						
						
						if(!roomMapType.containsKey(keyPaxType)){
							
							roomType = new RoomTypeBeanHotelBeds();
							roomType.setMaxAdultos(ratePlan.getAdults());
							roomType.setMaxChild(ratePlan.getChildren());
							roomType.setNumAdultos(ratePlan.getAdults());
							roomType.setNumChild(ratePlan.getChildren());
							roomType.setCantidadMax(cuarto.getNumRooms());
							
							if(roomType.getNumChild() > 0){
								String edades = "";
								for(int i = 0 ; i < roomType.getNumChild(); i++){
									if(cuarto.getAges().get(i).getValue() == 1){
										edades+=(i>0?",":"")+cuarto.getAges().get(i)+" año";
									}else{
										edades+=(i>0?",":"")+cuarto.getAges().get(i)+" años";
									}
								}
								roomType.setEdades(edades);
							}
							
							roomMapType.put(keyPaxType, roomType);
							
						}else{
							roomType = (RoomTypeBeanHotelBeds)roomMapType.get(keyPaxType);
						}
						
						String roomCodeId = "NRF".equals(ratePlan.getRateClass()) ? roomWs.getCode()+"-"+ratePlan.getRateClass():roomWs.getCode();
						
						RoomBeanHotelBeds roomBean = roomType.getRoomById(roomCodeId);
						
						String keyRegimen = BasicFunctions.removeTildes(ratePlan.getBoardName())+"-"+ratePlan.getBoardCode();
						
						if(roomBean == null){
						//se crea el cuarto 
							RoomBeanHotelBeds room = new RoomBeanHotelBeds();
							room.setId(roomCodeId);
							
							room.setTipoCuarto(roomWs.getName());
							//room.setNombre(roomWs.getName());
							room.setDescripcion("<b>"+roomWs.getName()+"</b>");
							//room.setTipo("A"+ratePlan.getAdults()+"C"+ratePlan.getChildren()+"-"+(ratePlan.getChildrenAges()!= null?ratePlan.getChildrenAges():""));
							room.setCantMax(cuarto.getNumRooms());
							room.setPrecioPublico(0.0);
							//room.setAvailStatus(RoomStateEnum.toEnumHb(ratePlan.getRateType()));
							
							
							roomType.getRooms().add(room);
							
							roomBean = room;
						}
						
							RegimenBean regimen = new RegimenBean();
							
							Double precioDefault = ratePlan.getNet()*100/(100-comisionDefault);
							
							//Double precioAgencia = ratePlan.getNet()+((precioDefault*comisionContravel)/100);
							Double precioAgencia = RateService.addCommission(ratePlan.getNet(), comisionContravel);
							
							regimen.setPrecioNeto(ratePlan.getNet());
							regimen.setPrecioNetoAgencia(precioAgencia);
							regimen.setPrecioPublico(RateService.addBankCharge(RateService.publicRateAgency(precioAgencia, comisionAgencia), datosGenerales.getCargoServicioElegido()));
							regimen.setPrecioSinPromo(RateService.publicRateAgency(precioAgencia, comisionAgencia));
							
							regimen.setMoneda(h.getCurrency());
							regimen.setDescPlanComida(ratePlan.getBoardName());
							regimen.setCodeReg(ratePlan.getBoardCode());
							regimen.setStatusRegimen(RoomStateEnum.toEnumHb(ratePlan.getRateType()));
							
							
							if(regimen.getStatusRegimen() == RoomStateEnum.RECHECK){
								
							}
							
							
							regimen.getCodigoRegimenLin().add(ratePlan.getRateKey());
							
						
							
//							if(ratePlan.getCancellationPolicies() != null){
//								if("NRF".equals(ratePlan.getRateClass())){
//									regimen.setReembolsable(false);
//								}
//								//regimen.setCancelationDesc(ratePlan.getCancellationPolicies().getDescription());
//								int dias = 2+BasicFunctions.daysBetweenDates(search.getCheckIn(), ratePlan.getCancellationPolicies().getCancellationPolicy().getFrom().toGregorianCalendar().getTime());
//								regimen.setCancelationDays(dias);
//							}
							
							try{
								if("NRF".equals(ratePlan.getRateClass())){
									regimen.setReembolsable(false);
								}
								if(ratePlan.getOffers() != null){
									double oferta = Math.abs(ratePlan.getOffers().getOffer().getAmount());
									regimen.setPrecioSinPromo((ratePlan.getNet()+oferta)*100/(100-comisionDefault));
								}else{
									regimen.setPrecioSinPromo(regimen.getPrecioPublico());
								}
								
								if(ratePlan.getOffers() != null && ratePlan.getOffers().getOffer()!= null){
									regimen.setDescPromo(ratePlan.getOffers().getOffer().getName());
									
								}else if(ratePlan.getPromotions()!= null){
									Promotions promotions = ratePlan.getPromotions();
									if(promotions.getPromotion() != null){
										String descripcion = "";
										if(promotions.getPromotion().getName() != null){
											descripcion = promotions.getPromotion().getName();
										}
										if(promotions.getPromotion().getRemark() != null){
											descripcion = descripcion+ promotions.getPromotion().getRemark();
										}
										regimen.setDescPromo(descripcion);
									}
								}
								
								
								StringBuffer buf = new StringBuffer();
									
								if(ratePlan.getCancellationPolicies() != null){
									
									int daysToCancel = 0;
									
									CancellationPolicy policie = ratePlan.getCancellationPolicies().getCancellationPolicy();
											
										//double tipoCambio = getTipoCambio(h.getCurrency());
										double montoCancel = BasicFunctions.getDecimal(2, (policie.getAmount()));
										XMLGregorianCalendar fechaCancel = policie.getFrom();
										Date fechaCancelActualizada = BasicFunctions.addDaysToDate(BasicFunctions.dateRemoveTime(fechaCancel.toGregorianCalendar().getTime()), -1*VariablesApp.DIAS_ENTRA_GASTOS_HB);
										
										int days = BasicFunctions.daysBetweenDatesRound(search.getCheckIn(), fechaCancelActualizada);
										
										long porcentaje = Math.round(montoCancel*100/regimen.getPrecioNeto());
										
										if("NRF".equals(ratePlan.getRateClass())){
											buf.append("En caso de cancelación el importe no es reembolsable ");
										}else if(fechaActual.after(fechaCancelActualizada)){
											buf.append("En caso de cancelar esta reservación se hara un cargo del "+porcentaje+"%.");
										}else{
											buf.append("Cancelaciones despues del  "+BasicFunctions.dateToString(fechaCancelActualizada, "dd-MMM-yyyy")+" se hará un cargo del "+porcentaje+"%.");
										}
										
										if(daysToCancel < days){
											regimen.setCancelationDays(days);
											daysToCancel = days;
										}
									
									regimen.setCancelationDesc(buf.toString());
									
								}
								
							}catch (Exception e) {
								logger.debug("Error al recuperar politica de cancelacion", e);
								e.printStackTrace();
							}
							
						//String keyRoom = roomWs.getCode()+"A"+ratePlan.getAdults()+"C"+ratePlan.getChildren()+"-"+(ratePlan.getChildrenAges()!= null?ratePlan.getChildrenAges():"");
						
						regimen.setIncluded("N");
						RegimenBean regSelect = roomBean.getRegimenSeleccionado();
						if(regSelect == null){
							regimen.setIncluded("Y");
							roomBean.setRegimenSeleccionado(regimen);
						}else if(regSelect.getPrecioPublico() > regimen.getPrecioPublico()){
							regSelect.setIncluded("N");
							regimen.setIncluded("Y");
							roomBean.setRegimenSeleccionado(regimen);
						}
						
						int regimenDif = 0;
						
						while(roomBean.getRegimenes().get(keyRegimen)!=null){
							keyRegimen = BasicFunctions.removeTildes(ratePlan.getBoardName())+"-"+regimen.getCodeReg()+"-"+(++regimenDif);
						}
						
						regimen.setCodeReg(keyRegimen);
						regimen.setRateCommentsId(ratePlan.getRateCommentsId());
						roomBean.getRegimenes().put(keyRegimen, regimen);
							
//						if(!mapaCuartos.containsKey(keyRoom)){
//							
//							room.setPlanAlimentos(regimen);
//							
//							mapaCuartos.put(keyRoom, room);
//							
//						}else{
//							mapaCuartos.get(keyRoom);
//							
//							RegimenDisp regSelect = mapaCuartos.get(keyRoom).getPlanAlimentos();
//							if(regSelect == null){
//								mapaCuartos.get(keyRoom).setPlanAlimentos(regimen);
//							}else if(regSelect.getPrecioPublico() > regimen.getPrecioPublico()){
//								mapaCuartos.get(keyRoom).setPlanAlimentos(regimen);
//							
//							}
//						}
							
					}
					
				}
			}else{
				continue;
			}
			
			
//			roomtype.getRooms().add(room);
//			
//			roomMap.put(room.getId(), roomtype);
		}
		

		RoomBean roomBeanLast = null;
		
		for(RoomTypeBean type:roomMapType.values()){
			
			for(RoomBean roomBean : type.getRooms()){
				 				
				if(roomBeanLast == null){
					roomBean.setCantidad(roomBean.getCantMax());
					roomBeanLast = roomBean;
				}else if(roomBean.getPrecioPublico() < roomBeanLast.getPrecioPublico()){
					roomBean.setCantidad(roomBean.getCantMax());
					roomBeanLast.setCantidad(0);
					roomBeanLast = roomBean;
				}else{
					roomBean.setCantidad(0);
				}
			}
			roomBeanLast = null;
		}
		
//		for(RoomTypeBean type:roomMap.values()){
//			RoomBean roomBean = type.getRooms().get(0);
//			
//			if(roomBeanLast == null){
//				roomBean.setCantidad(1);
//				roomBeanLast = roomBean;
//			}else if(roomBean.getRegimenSeleccionado().getPrecioPublico() < roomBeanLast.getRegimenSeleccionado().getPrecioPublico()){
//				roomBean.setCantidad(1);
//				roomBeanLast.setCantidad(0);
//				roomBeanLast = roomBean;
//			}else{
//				roomBean.setCantidad(0);
//			}
//		}
		
		return roomMapType;
	}
	
//	<availabilityRQ xmlns="http://www.hotelbeds.com/schemas/messages" xmlns:xsi="http://www.w3.org/2001/XMLSchema-instance" >
//	<stay checkIn="2015-12-19" checkOut="2015-12-21"/>
//	<occupancies>
//		<occupancy rooms="1" adults="1" children="1">
//			<paxes>
//				<pax type="AD" age="31"/>
//				<pax type="CH" age="3"/> 
// 			</paxes>
//		</occupancy> 
//	</occupancies>
//	<destination code="PMI"/>
//</availabilityRQ>
//

	private String obtenerXML(SearchVo search, Map<String, InputRoom> mapaCuartos) {
		String xml = "";
		
		try{
			String checkin = BasicFunctions.dateToString(search.getCheckIn(),"yyyy-MM-dd");
			String checkout = BasicFunctions.dateToString(search.getCheckOut(),"yyyy-MM-dd");
			 
			 //crea cuartos
			 StringBuffer rooms = new StringBuffer();
			 for(InputRoom cuarto : mapaCuartos.values()){
				 for(int x = 0; x < cuarto.getNumRooms(); x++ ){
					 rooms.append("<occupancy rooms=\"1\" adults=\""+cuarto.getAdults()+"\" children=\""+cuarto.getChildren()+"\">");
					 rooms.append("<paxes>");
							for(int i = 0; i < cuarto.getAdults();i++){
								rooms.append("<pax type=\"AD\" />");
							}
							for(int i = 0; i < cuarto.getChildren();i++){
								rooms.append("<pax type=\"CH\" age=\""+cuarto.getAges().get(i)+"\"/> ");
							}
					rooms.append("</paxes>");
					rooms.append("</occupancy>");
				 }
			}
			 //
			
			xml ="<availabilityRQ xmlns=\"http://www.hotelbeds.com/schemas/messages\" xmlns:xsi=\"http://www.w3.org/2001/XMLSchema-instance\" >"
					+"<language>CAS</language>"
					+"<stay checkIn=\""+checkin+"\" checkOut=\""+checkout+"\"/>"
						+"<occupancies>"
							+rooms.toString()
						+"</occupancies>"
						+"<filter paymentType=\"AT_WEB\"/>"
						+"<hotels>"
						+"<hotel>"+search.getIdHotel()+"</hotel>"
						+"</hotels>"
					+"</availabilityRQ>";	
		
		}catch(Exception e){
			e.printStackTrace();
		}
		return xml;
	}
	
	private Map<String, InputRoom> getMapaCuartos(SearchVo search){
		
		Map<String, InputRoom> mapCuartos = new HashMap<String, InputRoom>();
		for(InputRoom cuarto :  search.getCuartosList()){
			
			Object[] agesStr = null;
			
			if(cuarto.getAges()!=null){
				agesStr = cuarto.getAges().toArray();
				Arrays.sort(agesStr);
			}
			String clave = "A"+cuarto.getAdults()+"C"+cuarto.getChildren()+"-"+BasicFunctions.concat(agesStr,",");
			if(mapCuartos.containsKey(clave)){
				//Para agrupar cuartos iguales
				InputRoom c = mapCuartos.get(clave);
				c.setNumRooms(c.getNumRooms()+1);
			}else{
				InputRoom c = new InputRoom();
				c.setAdults(cuarto.getAdults());
				c.setChildren(cuarto.getChildren());
				c.setAges(cuarto.getAges());
				c.setNumRooms(cuarto.getNumRooms());
				mapCuartos.put(clave, c);
			}
		}
		return mapCuartos;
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
	
//	private String invoke(SearchVo search, String xml){
//		try{
//			
//			if(connection == null){
//				connection = VariablesApp.getConnectHb();
//			}
//			
//			URL servletURL = new URL(connection.getIp()+connection.getSID());
//			
//			String sharedSecret = connection.getPassword();
//			
//			String data = connection.getUser() + sharedSecret + (System.currentTimeMillis() / 1000);
//			//String signature0 = BasicFunctions.sha256Hex(data);
//			String signature = DigestUtils.sha256Hex(data);
//			
//			HttpsURLConnection httpsConn = (HttpsURLConnection) servletURL.openConnection();
//			
//			httpsConn.setRequestProperty("Accept", "application/xml");
//			httpsConn.setRequestProperty("Api-Key",connection.getUser());
//			httpsConn.setRequestProperty("X-Signature",signature);
//			httpsConn.setRequestProperty("X-Originating-Ip",search.getIpCliente());
//			httpsConn.setRequestProperty("Content-Type","application/xml");
//
//			System.out.println(xml);
//			httpsConn.setHostnameVerifier(new HostnameVerifier() {
//        	    public boolean verify(String hostname, SSLSession session)  {  
//        		return true;
//        	    }
//        	});
//			
//			httpsConn.setRequestMethod("POST");
//			httpsConn.setDoOutput(true);
//			httpsConn.setDoInput(true);
//			
//			OutputStream sout = httpsConn.getOutputStream();
//			Writer wout = new OutputStreamWriter(sout);
//			
//			//wout.write(URLEncoder.encode(xml, "UTF-8"));
//			wout.write(xml);
//			wout.flush();
//			wout.close();
//			
//			InputStream ie = httpsConn.getInputStream();
//			
//			String[] XMLResponse = GetResponse(ie);
//			
//			httpsConn.disconnect();
//			
//			return XMLResponse[0];
//			
//		}catch(Exception e){
//			e.printStackTrace();
//		}
//		return null;
//	}
}
