package com.contravel.service.dao.hbeds;

import java.util.ArrayList;
import java.util.Date;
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
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.hotel.avail.HotelAvail;
import com.contravel.db.daos.HbedsHotelesDao;
import com.contravel.db.daos.HbedsHotelesVo;
import com.contravel.db.daos.HbedsServiciosDao;
import com.contravel.db.daos.HbedsServiciosVo;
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
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class HotelDetailHotelBedsDao extends ConnectionHttps{
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(HotelDetailHotelBedsDao.class);
	
	private FileHelperXML fileXml = null;
	
	private Map<String, FacilitiesVo> facilities;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		//HotelDetailHotelBedsDao search = new HotelDetailHotelBedsDao();
		
		//search.getDetails("723991");
		
	}
	
	public HotelDetailHotelBedsDao(){

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
		facilities = VariablesApp.getFacilities();
	}

	public HotelDetailBean getDetails(HotelAvail hotel, SearchVo search){

		HotelDetailBean resp = null;
		
		try{
			
			HbedsHotelesVo hotelVo = HbedsHotelesDao.searchHotel(hotel.getHotelId());
			
			//TODO modificar para que el proceso automatico llene la direccion, por el momento el parche llena la direccion
			if(hotelVo!=null && hotelVo.getDireccion() != null){
				resp = obtenHotelSql(hotelVo,hotel,search);
			}
			
			if(resp == null){
			
				DatosGeneralesManaged dataGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
				
				UsuarioSesion usuario = dataGenerales.getFormBeanUser();
				String user = usuario.getUsuario();
				
				String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "yyyyMMM_HHmm").toUpperCase();
				
				String xmlRequest = obtenerXML(hotel.getHotelId());
				
				String urlHttps = connection.getIp()+connection.getUrlHttp();
				
				GenericResponse xmlResponse = invoke(urlHttps, xmlRequest, "", METHOD_GET, null);
				
				fileXml.archivoXML1(xmlResponse.getResponseMessage(), "Detail_"+user+"_"+search.getDestino()+"_"+fecha+"_RS.xml", true);
				
					
				HotelDetailsRS detail = (HotelDetailsRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), HotelDetailsRS.class);
				
				resp = obtenHotel(detail, search);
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
	
	
	public HotelDetailBean obtenHotelSql(HbedsHotelesVo hotelVo, HotelAvail hotelAv, SearchVo search) {
		List<HbedsServiciosVo> servicios = HbedsServiciosDao.searchAll(hotelVo.getHotelCode(), HotelPlataformEnum.TYPE_HB.toInt());
		List<HbedsHotelesVo> images = HbedsHotelesDao.searchHotelImg(hotelVo.getHotelCode());
		
		HotelDetailBean hotel = new HotelDetailBean();
		
		try {
			
			//for(Detailhotel det: detail){
			
			hotel.setName(hotelAv.getNombre());
			hotel.setAddress(hotelVo.getDireccion());
			hotel.setCity(hotelAv.getCiudadNombre());
			hotel.setCityId(hotelAv.getCiudadId());
			hotel.setIdHotel(hotelAv.getHotelId());
			//hotel.setPostalCode(hotelVo.getPostalCode());
			//hotel.setState(hotelAv.getZone() != null ? det.getZone().getDescription():"");
			
			hotel.setLatitude(hotelAv.getUbicacionGeo().getLatitude());
			hotel.setLongitude(hotelAv.getUbicacionGeo().getLongitude());
			hotel.setDescripcion(hotelVo.getDescription());
			
			//Map<String, HTSCategoriasVo> categorias =  VariablesApp.getCategorias();
			LatLng coord = new LatLng(hotel.getLatitude(), hotel.getLongitude());
			hotel.getAdvancedModel().addOverlay(new Marker(coord, hotelAv.getNombre(), null));
			
			
			hotel.setCategoria(hotelAv.getCategoriaDesc());
			hotel.setCategoriaId(hotelAv.getCategoriaId());
			hotel.setDestino(hotelAv.getCiudadNombre());
			hotel.setLocationDesc(hotelAv.getDireccion());
			//hotel.setLocationName(det.getZone().getName());
			//}
			
			hotel.setTelephone(hotelVo.getTelefono());
			hotel.setNumCuartos(hotelVo.getNumCuartos());
			
			List<HotelServicios> hotelServicios = new ArrayList<HotelServicios>();
			List<HotelInstalaciones> hotelIntalacion = new ArrayList<HotelInstalaciones>();
			List<HotelPuntosInteres> points = new ArrayList<HotelPuntosInteres>();
			
			if(servicios!=null){
				for(HbedsServiciosVo servicio:servicios){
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
			
			
			
			List<HotelFoto> hotelFotos = new ArrayList<HotelFoto>();
			int num = 1;
			if(images != null){
				for(HbedsHotelesVo foto:images){
					String img = null;
					if(foto.getImagePath()!=null){
						if(foto.getImagePath().indexOf("\\")>0){
							//BasicFunctions.replaceWords(input, word, replace)
							foto.setImagePath(foto.getImagePath().replaceAll("\\\\", "/"));
						}
						img ="http://photos.hotelbeds.com/giata/bigger/"+foto.getImagePath();
						if(num==1){
							hotel.setImage("http://photos.hotelbeds.com/giata/"+foto.getImagePath());
						}
					}
					HotelFoto hfoto = new HotelFoto(foto.getDescription(), img);
					hotelFotos.add(hfoto);
					num++;
				}
				hotel.setImagesHotel(hotelFotos);
			}
			
		}catch (Exception e) {
			e.printStackTrace();
			logger.debug(e);
		}
		return hotel;
	}
	
	public HotelDetailBean obtenHotel(HotelDetailsRS detail, SearchVo search) {
		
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
			hotel.setCityId(search.getDestino());
			hotel.setPostalCode(det.getPostalCode());
			//hotel.setState(det.getZone() != null ? det.getZone().getDescription():"");
			
			hotel.setZoneCode(det.getZone() != null ? det.getZone().getZoneCode():"");
			hotel.setZoneDesc(det.getZone() != null ? det.getZone().getDescription():"");
			
			hotel.setLatitude(det.getCoordinates().getLatitude());
			hotel.setLongitude(det.getCoordinates().getLongitude());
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
			
			Phones phones = det.getPhones();
			if(phones!=null){
				for(Phone phone:phones.getPhone()){
					if("PHONEHOTEL".equalsIgnoreCase(phone.getPhoneType())){
						hotel.setTelephone(phone.getPhoneNumber());
					}
				}
			}
			
			Facilities facilities = det.getFacilities();
			List<HotelServicios> hotelServicios = new ArrayList<HotelServicios>();
			List<HotelInstalaciones> hotelIntalacion = new ArrayList<HotelInstalaciones>();
			
			if(facilities!=null){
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
						
						
						HbedsServiciosDao.insertRecord(hotel.getIdHotel(), HotelPlataformEnum.TYPE_HB.toInt(), facility.getFacilityCode()+"", facility.getFacilityGroupCode()+"",  facVo.getDescription(),
								facVo.getDescription(), "true".equalsIgnoreCase(facility.getIndFee()), (facility.getNumber() != null)?Double.parseDouble(facility.getNumber()+""):null, tipoServicio);
					}
					
					
				}
				hotel.setServicios(hotelServicios);
				hotel.setInstalaciones(hotelIntalacion);
			}
			
			List<HotelPuntosInteres> points = new ArrayList<HotelPuntosInteres>();
			InterestPoints interestPoints = det.getInterestPoints();
			
			if(interestPoints != null && interestPoints.getInterestPoint() != null){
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
						HbedsServiciosDao.insertRecord(hotel.getIdHotel(), HotelPlataformEnum.TYPE_HB.toInt(), point.getFacilityCode()+"", point.getFacilityGroupCode()+"",  point.getPoiName(),
								point.getPoiName(), false, interes.getDistancia(), "INTERES");
					}
				}
				hotel.setPuntosInteres(points);
			}
			
			Rooms roomDet = det.getRooms();
			List<HotelCuratosTipos> roomList = new ArrayList<HotelCuratosTipos>();
			
			if(roomDet != null && roomDet.getRoom() != null){
				for(Room room:roomDet.getRoom()){
					HotelCuratosTipos servicio = new HotelCuratosTipos();
					servicio.setTipoCuarto(room.getDescription());
					if(room.getCharacteristic() != null){
						servicio.setDescripcion(room.getCharacteristic() != null ?room.getCharacteristic().getDescription():"");
					}
					roomList.add(servicio);
				}
				hotel.setTipoCuartos(roomList);
			}
			
			
			Images galeria = det.getImages();
			List<HotelFoto> hotelFotos = new ArrayList<HotelFoto>();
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
					HotelFoto hfoto = new HotelFoto(foto.getType().getDescription(), img);
					hfoto.setNum(foto.getOrder());
					hfoto.setNumTotal(foto.getOrder()+"/"+galeria.getImage().size());
					hotelFotos.add(hfoto);
					num++;
				}
				hotel.setImagesHotel(hotelFotos);
			}
			
			guardaInfoHotel(hotel, galeria);
			
		}catch (Exception e) {
			e.printStackTrace();
			logger.debug(e);
		}
		return hotel;
	}

	private void guardaInfoHotel(HotelDetailBean hotel, Images galeria) {
		try{
			
			if(hotel != null){
				
				HbedsHotelesVo hotelVo = HbedsHotelesDao.searchHotel(hotel.getIdHotel());
				if(hotelVo != null){
					HbedsHotelesDao.updateAddressTel(hotel.getIdHotel(), hotel.getAddress(), hotel.getTelephone(),hotel.getNumCuartos());
				}else{
					HbedsHotelesDao.insertHotel(hotel.getIdHotel(), hotel.getName(), hotel.getCategoriaId(), hotel.getDestinoId(), hotel.getZoneCode(), hotel.getZoneDesc(), null, null, 
							hotel.getLatitude(), hotel.getLongitude(), hotel.getAddress(), hotel.getTelephone(),hotel.getNumCuartos());			
					HbedsHotelesDao.insertDescripcion(hotel.getIdHotel(), "CAS", hotel.getDescripcion());
				}
				
//				List<HotelServicios> servicios = hotel.getServicios();
//				
//				if(servicios != null){
//					for(HotelServicios servicio:servicios){
//						
//						HbedsServiciosDao.insertRecord(hotel.getIdHotel(), GlobalizerTypeEnum.TYPE_HB.toInt(), servicio.getId(), servicio.getIdGrupo(), servicio.getNombre(),
//								servicio.getDescription(), servicio.isTieneCosto(), null, null, null, "SERVICIO");
//					}
//				}
//				
//				List<HotelInstalaciones> instala = hotel.getInstalaciones();
//				
//				if(instala != null){
//					for(HotelInstalaciones servicio:instala){
//						HbedsServiciosDao.insertRecord(hotel.getIdHotel(), GlobalizerTypeEnum.TYPE_HB.toInt(), servicio.getId(), servicio.getIdGrupo(),  servicio.getNombre(),
//								servicio.getDescription(), servicio.isTieneCosto(), null, null, null, "INSTALACION");
//					}
//				}
//				
//				List<HotelPuntosInteres> interes = hotel.getPuntosInteres();
//				
//				if(interes != null){
//					for(HotelPuntosInteres servicio:interes){
//						HbedsServiciosDao.insertRecord(hotel.getIdHotel(), GlobalizerTypeEnum.TYPE_HB.toInt(), servicio.getId(), servicio.getIdGrupo(), servicio.getNombre(),
//								servicio.getDireccion(), false, servicio.getLatitude(), servicio.getLongitude(), null, "INTERES");
//					}
//				}
				
				if(galeria != null){
					for(Image foto:galeria.getImage()){
						//String img = null;
						if(foto.getPath()!=null){
							if(foto.getPath().indexOf("\\")>0){
								//BasicFunctions.replaceWords(input, word, replace)
								foto.setPath(foto.getPath().replaceAll("\\\\", "/"));
							}
							//img ="http://photos.hotelbeds.com/giata/bigger/"+foto.getPath();
						}
						HbedsServiciosDao.insertImage(hotel.getIdHotel(), foto.getType().getCode(), foto.getOrder(), foto.getOrder(), foto.getPath());
					}
					
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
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
