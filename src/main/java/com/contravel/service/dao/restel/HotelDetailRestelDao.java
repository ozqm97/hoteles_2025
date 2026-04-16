package com.contravel.service.dao.restel;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;



import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.Marker;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.HotelFoto;
import com.contravel.data.HotelPuntosInteres;
import com.contravel.data.HotelRestaurant;
import com.contravel.data.HotelServicios;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.hoteldetail.hotel.Parametros;
import com.contravel.globalizer.restel.hoteldetail.hotel.Peticion;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Distancia;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Error;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Foto;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Fotos;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Hotel;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Respuesta;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Salon;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Salones;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Servicio;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.ServicioHabitacion;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.Servicios;
import com.contravel.globalizer.restel.hoteldetail.hotel.output.ServiciosHabitacion;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class HotelDetailRestelDao{
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(HotelDetailRestelDao.class);
	
	private FileHelperXML fileXML = null;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		HotelDetailRestelDao search = new HotelDetailRestelDao();
		
		search.getDetails("723991", "mexico");
	}
	
	public HotelDetailRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXML = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
	}

	public HotelDetailBean getDetails(String codigoCobol, String destino){

		HotelDetailBean resp = new HotelDetailBean();

		
			try{
				
				String date = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmm").toUpperCase();
				
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXML(codigoCobol);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				HttpClient client = new HttpClient();
				
				HttpClientParams params = new HttpClientParams();
				
				params.setConnectionManagerTimeout(5*1000);
				params.setSoTimeout(30*1000);
				
				client.setParams(params);
				
				//client.executeMethod(post);
				
				int statuscode = client.executeMethod(post);
				
				if (statuscode != HttpStatus.SC_OK) {
					System.out.println("Method failed: [" + post.getStatusLine() + "]");
				}
				else{
					String XMLRespuesta = "";
					XMLRespuesta = post.getResponseBodyAsString();
					
					fileXML.archivoXML1(XMLRespuesta, "HotelDetail_"+destino+"_"+codigoCobol+"_"+date+"_Response.xml", true);
					resp =  obtenerObjeto(XMLRespuesta);
				}
				
				return resp;
				
			}catch (Exception e) {
				e.printStackTrace();
			}
				
		return null;
	}


	private HotelDetailBean obtenerObjeto(String strXML) {
		HotelDetailBean hotel = new HotelDetailBean();
		
		Respuesta detalleHotel = (Respuesta)TranslateXML.xmlToClass(strXML, Respuesta.class);
		
		List<?> r  = detalleHotel.getParametros().getHotelOrError();
		
		if(r.get(0) instanceof Error){
			Error e = (Error)r.get(0);
			logger.debug(e.getDescripcion());
			System.out.println(" "+e.getDescripcion());
		}else{
			
			@SuppressWarnings("unchecked")
			List<Hotel> hoteles = (List<Hotel>) r;
			
			for(Hotel det: hoteles){
				
				hotel.setName(det.getNombreH());
				hotel.setAddress(det.getDireccion());
				hotel.setCity(det.getPoblacion());
				hotel.setIdHotel(""+det.getCodigoHotel());
				
				hotel.setLatitude(det.getLatitud()!=null?Double.parseDouble(det.getLatitud()):0.0);
				hotel.setLongitude(det.getLongitud() != null ? Double.parseDouble(det.getLongitud()):0.0);
				hotel.setDescripcion(det.getDescHotel());
				hotel.setCategoria(det.getCategoria());
				hotel.setCityId(det.getCodpoblacion());
				hotel.setDestino(det.getProvincia());
				hotel.setLocationDesc(det.getComoLlegar());
				hotel.setLocationName("");
				hotel.setCheckinTime(det.getCheckin());
				hotel.setCheckoutTime(det.getCheckout());
				
				//descripciones solo para la marca D_
				det.getDescripciones();
				
				List<HotelServicios> hotelServicios = new ArrayList<HotelServicios>();
				
				if(hotelServicios != null){
					ServiciosHabitacion servH =  det.getServiciosHabitacion();
					for(ServicioHabitacion servItem : servH.getServicioHabitacion()){
						HotelServicios servicio = new HotelServicios();
						servicio.setNombre(servItem.getDescripciones());
						hotelServicios.add(servicio);
					}
				}
				
				
				Servicios serv =  det.getServicios();
				if(serv != null){
					for(Servicio servItem : serv.getServicio()){
						HotelServicios servicio = new HotelServicios();
						servicio.setNombre(servItem.getDescServ());
						hotelServicios.add(servicio);
					}
				}
				
				hotel.setServicios(hotelServicios);
				
				
				
				Salones salones = det.getSalones();
				List<HotelRestaurant> rest = new ArrayList<HotelRestaurant>();
				
				if(salones != null){
					for(Salon salon:salones.getSalon()){
						HotelRestaurant servicio = new HotelRestaurant();
						servicio.setNombre(salon.getNombre());
						//servicio.setDescripcion(salon.get);
						rest.add(servicio);
					}
					hotel.setRestaurat(rest);
				}
				
				
				
				Fotos galeria = det.getFotos();
				List<HotelFoto> hotelFotos = new ArrayList<HotelFoto>();
				int num = 1;
				if(galeria != null){
					for(Foto foto:galeria.getFoto()){
						HotelFoto hfoto = new HotelFoto("", foto.getvalue());
						hfoto.setNum(num);
						hfoto.setNumTotal(num+++"/"+galeria.getFoto().size());
						hotelFotos.add(hfoto);
					}
					hotel.setImagesHotel(hotelFotos);
				}
				
				//Mapa
				LatLng coord = new LatLng(hotel.getLatitude(), hotel.getLongitude());
				hotel.getAdvancedModel().addOverlay(new Marker(coord, det.getNombreH(), null));
				
				if(det.getNumHabitaciones()!=null && !det.getNumHabitaciones().trim().isEmpty()){
					hotel.setNumCuartos(Integer.parseInt(det.getNumHabitaciones()));
				}
				
				List<HotelPuntosInteres> points = new ArrayList<HotelPuntosInteres>();
				
				if(det.getDistancias()!=null && det.getDistancias().getDistancia() != null){
					
					for(Distancia distancia: det.getDistancias().getDistancia()){
						HotelPuntosInteres interes = new HotelPuntosInteres();
						interes.setNombre(distancia.getLugar());
						if(distancia.getKms()!=null && !distancia.getKms().trim().isEmpty()){
							interes.setDistancia(Double.parseDouble(distancia.getKms()));
						}
						points.add(interes);
					}
					
				}
				
			}
		}
		
		return hotel;
	}

	private String obtenerXML(String codigo){
		String xml = new String();
		
		try {			
			Peticion peticion = new Peticion();
			
			peticion.setAgencia("contravel");
			peticion.setNombre("Peticion de hotel");
			peticion.setTipo("15");
			
			Parametros param = new Parametros();
			param.setCodigo(codigo);
			param.setIdioma("1");
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, Peticion.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
