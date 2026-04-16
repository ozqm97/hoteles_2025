package com.contravel.service.dao.hbeds;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.Marker;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelCuratosTipos;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.HotelFoto;
import com.contravel.data.HotelInstalaciones;
import com.contravel.data.HotelPuntosInteres;
import com.contravel.data.HotelServicios;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.db.daos.HbedsHotelesDao;
import com.contravel.db.daos.HbedsHotelesVo;
import com.contravel.db.daos.HconServiciosDao;
import com.contravel.db.daos.HconServiciosVo;
import com.contravel.db.daos.TblHotelesPlatDao;
import com.contravel.db.daos.TblHotelesPlatVo;
import com.contravel.database.logic.FacilitiesVo;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Facilities;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Facilities.Facility;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Images;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Images.Image;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.InterestPoints;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.InterestPoints.InterestPoint;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Phones;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Phones.Phone;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Rooms;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Rooms.Room;
import com.contravel.globalizer.hotelbeds.detail.HotelDetailsRS.Hotel.Rooms.Room.RoomFacilities.RoomFacility;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class HotelDetailHbedsDao extends ConnectionHttps{
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(HotelDetailHbedsDao.class);
	
	private FileHelperXML fileXml = null;
	
	private Map<String, FacilitiesVo> facilities;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		//HotelDetailHotelBedsDao search = new HotelDetailHotelBedsDao();
		
		//search.getDetails("723991");
		
	}
	
	public HotelDetailHbedsDao(){

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
		facilities = VariablesApp.getFacilities();
	}

	public HotelDetailBean getDetails(String cveHotel, int cvePlat){

		HotelDetailBean resp = null;
		
		try{
			
			TblHotelesPlatVo hotelVo = TblHotelesPlatDao.searchByCveHotelPlat(cveHotel,cvePlat);
			
			if(hotelVo!=null){
				resp = obtenHotelSql(hotelVo);
			}
			
			if(resp == null){
			
				DatosGeneralesManaged dataGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
				
				UsuarioSesion usuario = dataGenerales.getFormBeanUser();
				String user = usuario.getUsuario();
				
				String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "MMMHHmm").toUpperCase();
				
				String xmlRequest = obtenerXML(cveHotel);
				
				String urlHttps = connection.getIp()+connection.getUrlHttp();
				
				GenericResponse xmlResponse = invoke(urlHttps, xmlRequest, "", METHOD_GET, null);
				
				fileXml.archivoXML1(xmlResponse.getResponseMessage(), "Detail_"+user+"_"+cveHotel+"_"+fecha+"_RS.xml", true);
				
					
				HotelDetailsRS detail = (HotelDetailsRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), HotelDetailsRS.class);
				
				resp = obtenHotel(detail);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
			return null;
		}
				
		return resp;
	}
	
	public HotelDetailBean obtenDetailSql(String hotelid){
		
		
		try {
			HbedsHotelesVo hotel = HbedsHotelesDao.searchHotel(hotelid);
			
			HotelDetailBean bean = new HotelDetailBean();
			if(hotel != null){
				bean.setAddress(hotel.getDireccion());
				bean.setLatitude(hotel.getLatitud());
				bean.setLongitude(hotel.getLongitud());
				bean.setTelephone(hotel.getTelefono());
			}
			return bean;
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return null;
	}
	
	
	public HotelDetailBean obtenHotelSql(TblHotelesPlatVo hotelVo) {
//		List<HbedsServiciosVo> servicios = HbedsServiciosDao.searchAll(hotelVo.getHotelCode(), GlobalizerTypeEnum.TYPE_HB.toInt());
//		List<HbedsHotelesVo> images = HbedsHotelesDao.searchHotelImg(hotelVo.getHotelCode());
		
		List<HconServiciosVo> servicios = HconServiciosDao.searchAll(hotelVo.getCveHotel(), HotelPlataformEnum.TYPE_HB.toInt());
		List<HotelFoto> images = HconServiciosDao.searchHotelImg(hotelVo.getCveHotel(), HotelPlataformEnum.TYPE_HB.toInt());
		
		HotelDetailBean hotel = new HotelDetailBean();
		
		try {
			
			//for(Detailhotel det: detail){
			
			hotel.setName(hotelVo.getNombre());
			hotel.setAddress(hotelVo.getDireccion());
			//hotel.setCity(hotelVo.getCiudadNombre());
			hotel.setCityId(hotelVo.getCveDestino());
			hotel.setIdHotel(hotelVo.getCveHotel());
			//hotel.setPostalCode(hotelVo.getPostalCode());
			//hotel.setState(hotelAv.getZone() != null ? det.getZone().getDescription():"");
			
			hotel.setLatitude(hotelVo.getLatitud()!=null?Double.parseDouble(hotelVo.getLatitud()):null);
			hotel.setLongitude(hotelVo.getLongitud()!=null?Double.parseDouble(hotelVo.getLongitud()):null);
			hotel.setDescripcion(hotelVo.getDescripcion());
			
			//Map<String, HTSCategoriasVo> categorias =  VariablesApp.getCategorias();
			LatLng coord = new LatLng(hotel.getLatitude(), hotel.getLongitude());
			hotel.getAdvancedModel().addOverlay(new Marker(coord, hotelVo.getNombre(), null,null));
			
			hotel.setCheckinTime(hotelVo.getCheckInTime());
			hotel.setCheckoutTime(hotelVo.getCheckOutTime());
			
			
			hotel.setCategoria(hotelVo.getNomCategoria());
			hotel.setCategoriaId(hotelVo.getCveCategoria());
			hotel.setLocationDesc(hotelVo.getDireccion());
			
			hotel.setTelephone(hotelVo.getTelefono());
			hotel.setNumCuartos(hotelVo.getNumHabitaciones());
			
			List<HotelServicios> hotelServicios = new ArrayList<HotelServicios>();
			List<HotelInstalaciones> hotelIntalacion = new ArrayList<HotelInstalaciones>();
			List<HotelPuntosInteres> points = new ArrayList<HotelPuntosInteres>();
			
			if(servicios!=null){
				for(HconServiciosVo servicio:servicios){
					if("INSTALACION".equals(servicio.getTipoServicio())){
						HotelInstalaciones instalacion = new HotelInstalaciones();
						instalacion.setNombre(servicio.getNombre());
						instalacion.setId(servicio.getCodigoServicio());
						instalacion.setDescription(servicio.getDescripcion());
						instalacion.setTieneCosto(servicio.isTieneCosto());
						instalacion.setMsgCosto("(Costo extra)");
						hotelIntalacion.add(instalacion);
						
					}else if("SERVICIO".equals(servicio.getTipoServicio())){
						HotelServicios serv = new HotelServicios();
						serv.setNombre(servicio.getNombre());
						serv.setId(servicio.getCodigoServicio());
						serv.setDescription(servicio.getDescripcion());
						serv.setTieneCosto(servicio.isTieneCosto());
						serv.setMsgCosto("(Costo extra)");
						
						hotelServicios.add(serv);
						
					}else if("INTERES".equals(servicio.getTipoServicio())){
						HotelPuntosInteres interes = new HotelPuntosInteres();
						interes.setNombre(servicio.getNombre());
						//interes.setTipo(point.getType().getName());
						//interes.setLatitude(point.getAddress().getGeoLocation().getLatitude());
						//interes.setLongitude(point.getAddress().getGeoLocation().getLongitude());
						interes.setDistancia(servicio.getDistancia() > 0 ? servicio.getDistancia(): 0.0);
						//interes.setCiudad(point.getAddress().getCity().getName());
						
//						LatLng coordPoint = new LatLng(interes.getLatitude(), interes.getLongitude());
//						hotel.getAdvancedModel().addOverlay(new Marker(coordPoint, interes.getNombre(), null, "http://maps.google.com/mapfiles/ms/micons/orange-dot.png"));
						
						points.add(interes);
					}
				}
				hotel.setServicios(hotelServicios);
				hotel.setInstalaciones(hotelIntalacion);
				hotel.setPuntosInteres(points);
			}
			
			if(images != null){
				for(HotelFoto foto:images){
					String img = null;
					if(foto.getImagePath()!=null){
						if(foto.getImagePath().indexOf("\\")>0){
							//BasicFunctions.replaceWords(input, word, replace)
							foto.setImagePath(foto.getImagePath().replaceAll("\\\\", "/"));
						}
						img ="http://photos.hotelbeds.com/giata/bigger/"+foto.getImagePath();
						foto.setImagePath(img);
					}
				}
			}
			
			hotel.setImagesHotel(images);
			
		}catch (Exception e) {
			e.printStackTrace();
			logger.debug(e);
		}
		return hotel;
	}
	
	public HotelDetailBean obtenHotel(HotelDetailsRS detail) {
		
		HotelDetailBean hotel = new HotelDetailBean();
		
		try {
			
			if(detail != null && detail.getHotel() == null){
				logger.debug("Errores: "+detail);
			}
			
			Hotel det = detail.getHotel();
			//for(Detailhotel det: detail){
			hotel.setIdHotel(det.getCode()+"");
			hotel.setName(det.getName());
			hotel.setAddress(det.getAddress());
			hotel.setCity(det.getCity());
			hotel.setCityId(det.getDestination().getCode());
			hotel.setPostalCode(det.getPostalCode());
			//hotel.setState(det.getZone() != null ? det.getZone().getDescription():"");
			
			hotel.setCountry(det.getCountry().getCode());
			
			hotel.setZoneCode(det.getZone() != null ? det.getZone().getZoneCode():"");
			hotel.setZoneDesc(det.getZone() != null ? det.getZone().getDescription():"");
			
			if(det.getCoordinates()!=null){
				hotel.setLatitude(det.getCoordinates().getLatitude());
				hotel.setLongitude(det.getCoordinates().getLongitude());
			}
			
			hotel.setDescripcion(det.getDescription());
			
			//Map<String, HTSCategoriasVo> categorias =  VariablesApp.getCategorias();
			LatLng coord = new LatLng(hotel.getLatitude(), hotel.getLongitude());
			hotel.getAdvancedModel().addOverlay(new Marker(coord, det.getName(), null));
			
			hotel.setCategoria(det.getCategory().getDescription());
			hotel.setCategoriaId(det.getCategory().getCode());
			hotel.setDestino(det.getDestination().getName());
			hotel.setDestinoId(det.getDestination().getCode());
			hotel.setLocationDesc(det.getZone().getDescription());
			hotel.setLocationName(det.getZone().getName());
			//}
			hotel.setPlataforma(HotelPlataformEnum.TYPE_HB);
			
			Phones phones = det.getPhones();
			if(phones!=null){
				for(Phone phone:phones.getPhone()){
					if(phone.getPhoneNumber() != null && phone.getPhoneNumber().length() >32){
						continue;
					}
					if("PHONEHOTEL".equals(phone.getPhoneType())){
						hotel.setTelephone(phone.getPhoneNumber());
						break;
					}
					if(!"FAXNUMBER".equals(phone.getPhoneType())){
						hotel.setTelephone(phone.getPhoneNumber());
					}
				}
			}
			
			Facilities facilities = det.getFacilities();
			List<HotelServicios> hotelServicios = new ArrayList<HotelServicios>();
			List<HotelInstalaciones> hotelIntalacion = new ArrayList<HotelInstalaciones>();
			
			
			
			if(facilities!=null){
				
				Map<String, HconServiciosVo> servMap = new HashMap<String, HconServiciosVo>();
				String tipoServicio = "";
				
				for(Facility facility:facilities.getFacility()){
					
					FacilitiesVo facVo = this.facilities.get(facility.getFacilityCode()+"_"+facility.getFacilityGroupCode());
					
					if(facVo != null){
					
						if(70 == facility.getFacilityGroupCode() || 80 == facility.getFacilityGroupCode() || 90 == facility.getFacilityGroupCode()){
							HotelInstalaciones instalacion = new HotelInstalaciones();
							instalacion.setNombre(facVo.getDescription());
							instalacion.setId(facility.getFacilityCode()+"");
							instalacion.setDescription(facVo.getDescription());
							if("true".equalsIgnoreCase(facility.getIndFee())){
								instalacion.setTieneCosto(true);
								instalacion.setMsgCosto("(Costo extra)");
							}
							if("true".equalsIgnoreCase(facility.getIndLogic()) || "true".equalsIgnoreCase(facility.getIndYesOrNo())){
								hotelIntalacion.add(instalacion);
							}
							tipoServicio = "INSTALACION";
							
							if(70 == facility.getFacilityGroupCode() && facility.getFacilityCode()== 260){
								hotel.setCheckinTime(facility.getTimeFrom());
								continue;
							}else if(70 == facility.getFacilityGroupCode() && facility.getFacilityCode()== 390){
								hotel.setCheckoutTime(facility.getTimeTo());
								continue;
							}
							
							
						}else if(70 == facility.getFacilityCode() && 10 == facility.getFacilityGroupCode()){
							hotel.setNumCuartos(facility.getNumber());
							tipoServicio = "NUM_HABITACIONES";
						}else{
							HotelServicios servicio = new HotelServicios();
							servicio.setNombre(facVo.getDescription());
							servicio.setId(facility.getFacilityCode()+"");
							servicio.setId(facility.getFacilityCode()+"");
							servicio.setDescription(facVo.getDescription());
							if("true".equalsIgnoreCase(facility.getIndFee())){
								servicio.setTieneCosto(true);
								servicio.setMsgCosto("(Costo extra)");
							}
							if("true".equalsIgnoreCase(facility.getIndLogic()) || "true".equalsIgnoreCase(facility.getIndYesOrNo())){
								hotelServicios.add(servicio);
							}
							tipoServicio = "SERVICIO";
						}
						
						Double valor = null; 
						if(facility.getNumber() != null){
							valor = Double.parseDouble(facility.getNumber()+"");
						}else if(facility.getDistance() != null){
							valor = Double.parseDouble(facility.getDistance()+"");
						}else if(facility.getAmount() != null){
							valor = Double.parseDouble(facility.getAmount()+"");
							facility.setDescription(facility.getCurrency());
						}
						
						
//						HbedsServiciosDao.insertRecord(hotel.getIdHotel(), GlobalizerTypeEnum.TYPE_HB.toInt(), facility.getFacilityCode()+"", facility.getFacilityGroupCode()+"",  facVo.getDescription(),
//								facVo.getDescription(), "true".equalsIgnoreCase(facility.getIndFee()), (facility.getNumber() != null)?Double.parseDouble(facility.getNumber()+""):null, tipoServicio);
						
						HconServiciosVo serv = getServiciosVo(hotel.getIdHotel(), HotelPlataformEnum.TYPE_HB.toInt(), facility.getFacilityCode()+"", facility.getFacilityGroupCode()!=null?facility.getFacilityGroupCode()+"":null,  facVo.getDescription(),
								facVo.getDescription(), "true".equalsIgnoreCase(facility.getIndFee()), null, null, valor, 
								tipoServicio,facVo.getDescriptionGroup());
						
						if(!servMap.containsKey(serv.getCveHotel()+"_"+serv.getPlataforma().toInt()+"_"+serv.getCodigoServicio())){
							servMap.put(serv.getCveHotel()+"_"+serv.getPlataforma().toInt()+"_"+serv.getCodigoServicio(), serv);
						}
						
					}
					
					
				}
				if(!servMap.isEmpty()){
					List<HconServiciosVo> servicios = new ArrayList<HconServiciosVo>(servMap.values());
					HconServiciosDao.insertRecordMultiple(servicios);
				}
				
				hotel.setServicios(hotelServicios);
				hotel.setInstalaciones(hotelIntalacion);
			}
			
			List<HotelPuntosInteres> points = new ArrayList<HotelPuntosInteres>();
			InterestPoints interestPoints = det.getInterestPoints();
			
			if(interestPoints != null && interestPoints.getInterestPoint() != null){
				
				List<HconServiciosVo> servicios = new ArrayList<HconServiciosVo>();
				
				for(InterestPoint point:interestPoints.getInterestPoint()){
					
					FacilitiesVo facVo = this.facilities.get(point.getFacilityCode()+"_"+point.getFacilityGroupCode());
					
					if(facVo != null){
					
						HotelPuntosInteres interes = new HotelPuntosInteres();
						interes.setNombre(point.getPoiName());
						
						//interes.setTipo(point.getType().getName());
						//interes.setLatitude(point.getAddress().getGeoLocation().getLatitude());
						//interes.setLongitude(point.getAddress().getGeoLocation().getLongitude());
						interes.setDistancia(point.getDistance() > 0 ? point.getDistance() / 1000: 0.0);
						//interes.setCiudad(point.getAddress().getCity().getName());
						
	//					LatLng coordPoint = new LatLng(interes.getLatitude(), interes.getLongitude());
	//					hotel.getAdvancedModel().addOverlay(new Marker(coordPoint, interes.getNombre(), null, "http://maps.google.com/mapfiles/ms/micons/orange-dot.png"));
						
						points.add(interes);
//						HbedsServiciosDao.insertRecord(hotel.getIdHotel(), GlobalizerTypeEnum.TYPE_HB.toInt(), point.getFacilityCode()+"", point.getFacilityGroupCode()+"",  point.getPoiName(),
//								point.getPoiName(), false, interes.getDistancia(), "INTERES");
						
						HconServiciosVo serv = getServiciosVo(hotel.getIdHotel(), HotelPlataformEnum.TYPE_HB.toInt(), point.getFacilityCode()+"", point.getFacilityGroupCode()!=null?point.getFacilityGroupCode()+"":null,  point.getPoiName(),
								point.getPoiName(), false, null, null, interes.getDistancia(), "INTERES", facVo.getDescriptionGroup());
						
						servicios.add(serv);
						
					}
				}
				if(!servicios.isEmpty()){
					HconServiciosDao.insertRecordMultiple(servicios);
				}
				
				hotel.setPuntosInteres(points);
			}
			
			Rooms roomDet = det.getRooms();
			List<HotelCuratosTipos> roomList = new ArrayList<HotelCuratosTipos>();
			
			if(roomDet != null && roomDet.getRoom() != null){
				//guarda las habitaciones
				List<HconServiciosVo> servicios = new ArrayList<HconServiciosVo>();
				for(Room room:roomDet.getRoom()){
					HotelCuratosTipos servicio = new HotelCuratosTipos();
					servicio.setTipoCuarto(room.getDescription());
					if(room.getCharacteristic() != null){
						servicio.setDescripcion(room.getCharacteristic() != null ?room.getCharacteristic().getDescription():"");
					}
					roomList.add(servicio);
					
					HconServiciosVo serv = getServiciosVo(hotel.getIdHotel(), HotelPlataformEnum.TYPE_HB.toInt(), room.getRoomCode(), room.getType().getCode(), room.getDescription(), 
							room.getRoomCode(), false, null, null,null,	"ROOM_TYPE", "Habitaciones");
					servicios.add(serv);
				}
				if(!servicios.isEmpty()){
					HconServiciosDao.insertRecordMultiple(servicios);
				}
				hotel.setTipoCuartos(roomList);
				
				
				//guarda los servicios de las habitaciones
				Map<String, HconServiciosVo> servMap = new HashMap<String, HconServiciosVo>();
				
				for(Room room :roomDet.getRoom()){
					
					if(room.getRoomFacilities()!=null && room.getRoomFacilities().getRoomFacility()!=null){
						
						for(RoomFacility facility :room.getRoomFacilities().getRoomFacility()){
							FacilitiesVo facVo = this.facilities.get(facility.getFacilityCode()+"_"+facility.getFacilityGroupCode());
							if(facVo != null){
//								HbedsServiciosDao.insertRecord(hotel.getCode(), GlobalizerTypeEnum.TYPE_HB.toInt(), facility.getFacilityCode()+"", facility.getFacilityGroupCode()+"",  facVo.getDescription(),
//										room.getRoomCode(), "true".equalsIgnoreCase(facility.getIndFee()), null, null,  (facility.getNumber() != null)?Double.parseDouble(facility.getNumber()+""):null, 
//										"FACILITY_ROOM", room.getRoomType());
								HconServiciosVo serv = getServiciosVo(hotel.getIdHotel(), HotelPlataformEnum.TYPE_HB.toInt(), facility.getFacilityCode()+"."+room.getRoomCode(), facility.getFacilityGroupCode()+"",  facVo.getDescription(),
										room.getRoomCode(), "true".equalsIgnoreCase(facility.getIndFee()), null, null,  (facility.getNumber() != null)?Double.parseDouble(facility.getNumber()+""):null, 
										"FACILITY_ROOM", room.getType().getDescription());
								
								if(!servMap.containsKey(serv.getCveHotel()+"_"+serv.getPlataforma().toInt()+"_"+serv.getCodigoServicio())){
									servMap.put(serv.getCveHotel()+"_"+serv.getPlataforma().toInt()+"_"+serv.getCodigoServicio(), serv);
								}
							}
						}
					}
				}
				if(!servMap.isEmpty()){
					servicios = new ArrayList<HconServiciosVo>(servMap.values());
					HconServiciosDao.insertRecordMultiple(servicios);
				}
			}
			
			
			Images galeria = det.getImages();
			Map<String, HotelFoto> imagesMap = new HashMap<String, HotelFoto>();
			int num = 1;
			if(galeria != null){
				for(Image foto:galeria.getImage()){
					String img = null;
					if(foto.getPath()!=null){
						if(foto.getPath().indexOf("\\")>0){
							//BasicFunctions.replaceWords(input, word, replace)
							foto.setPath(foto.getPath().replaceAll("\\\\", "/"));
						}
						img ="http://photos.hotelbeds.com/giata/bigger/"+foto.getPath();
						if(num==1){
							hotel.setImage("http://photos.hotelbeds.com/giata/"+foto.getPath());
						}
						if(foto.getType() != null && "GEN".equals(foto.getType().getCode())){
							hotel.setImage("http://photos.hotelbeds.com/giata/"+foto.getPath());
						}
					}
					
					HotelFoto hotelfoto = getImageVo(hotel.getIdHotel(),HotelPlataformEnum.TYPE_HB.toInt(), foto.getType().getCode(), foto.getOrder(), "HOTEL", foto.getOrder(), foto.getPath(), foto.getType().getDescription(), foto.getRoomCode());
					
					HotelFoto hfoto = new HotelFoto(foto.getType().getDescription(), img);
					hfoto.setNum(foto.getOrder());
					hfoto.setNumTotal(foto.getOrder()+"/"+galeria.getImage().size());
					num++;
					
					if(!imagesMap.containsKey(hotelfoto.getCveHotel()+"_"+hotelfoto.getImageCode()+"_"+hotelfoto.getOrder()+"_"+hotelfoto.getTipo())){
						imagesMap.put(hotelfoto.getCveHotel()+"_"+hotelfoto.getImageCode()+"_"+hotelfoto.getOrder()+"_"+hotelfoto.getTipo(), hotelfoto);
					}
					
				}
				if(!imagesMap.isEmpty()){
					List<HotelFoto> images = new ArrayList<HotelFoto>(imagesMap.values());
					HconServiciosDao.insertMultipleImage(images);
					
					hotel.setImagesHotel(images);
				}
				
			}
			
			guardaInfoHotel(hotel);
			
		}catch (Exception e) {
			e.printStackTrace();
			logger.debug(e);
		}
		return hotel;
	}
	
	private HotelFoto getImageVo( String cveHotel,int cvePlat, String imageCode, Integer order,  String tipo,  Integer orderVisual,  String imagePath, String titulo, String roomCode){
		HotelFoto serv = new HotelFoto();
		
		serv.setCveHotel(cveHotel);
		serv.setCvePlat(cvePlat);
		serv.setImageCode(imageCode);
		serv.setImagePath(imagePath);
		serv.setTitulo(titulo);
		serv.setOrder(order);
		serv.setOrderVisual(orderVisual);
		serv.setTipo(tipo!=null?tipo:"HOTEL");
		serv.setRoomCode(roomCode);
		
		return serv;
	}

	private void guardaInfoHotel(HotelDetailBean hotel) {
		try{
			
			if(hotel != null){
				
				TblHotelesPlatVo hotelVo = TblHotelesPlatDao.searchByCveHotelPlat(hotel.getIdHotel(), hotel.getPlataforma().toInt());
				if(hotelVo != null){
					//TblHotelesPlatDao.updateAddressTel(hotel.getIdHotel(), hotel.getAddress(), hotel.getTelephone(),hotel.getNumCuartos());
				}else{
					TblHotelesPlatDao.insertRecord(hotel);
				}
				
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
	private HconServiciosVo getServiciosVo(String cveHotel, int cvePlat, String codigoServicio, String codigoGrupo, String nombre, String descripcion,
			boolean tieneCosto, Double latitude, Double longitude, Double valor, String tipoServicio, String grupoDesc){
		HconServiciosVo serv = new HconServiciosVo();
		
		serv.setCveHotel(cveHotel);
		serv.setPlataforma(HotelPlataformEnum.toEnum(cvePlat));
		serv.setCodigoServicio(codigoServicio);
		serv.setCodigoGrupo(codigoGrupo);
		serv.setNombre(nombre !=null ?nombre.replaceAll("'", ""):nombre);
		serv.setDescripcion(descripcion!=null?descripcion.replaceAll("'", ""):descripcion);
		serv.setTieneCosto(tieneCosto);
		serv.setLatitud(latitude);
		serv.setLongitud(longitude);
		serv.setDistancia(valor);
		serv.setTipoServicio(tipoServicio);
		serv.setDescripcionGrupo(grupoDesc);
		
		return serv;
	}

	private String obtenerXML(String codigoHotel){
		String xml = "";
		
		//https://api.test.hotelbeds.com/hotel-content-api/1.0/hotels/7747?language=CAS&useSecondaryLanguage=false
		try {
			
			xml = "/hotels/"+codigoHotel+"?language=CAS&useSecondaryLanguage=false&fields=all";
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
