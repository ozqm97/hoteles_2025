package com.contravel.service.dao.restel;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

import javax.annotation.PostConstruct;

import com.contravel.globalizer.restel.availability.output.Error;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import org.springframework.stereotype.Component;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.CataCuarto;
import com.contravel.data.CuartoVo;
import com.contravel.data.HotelBean;
import com.contravel.data.PlanComidaEnum;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomStateEnum;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.rs.HotelBeanRestel;
import com.contravel.data.rs.RoomBeanRestel;
import com.contravel.data.rs.RoomTypeBeanRestel;
import com.contravel.database.logic.HTSCategoriasVo;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.availability.Parametros;
import com.contravel.globalizer.restel.availability.PeticionDisponibilidad;
import com.contravel.globalizer.restel.availability.output.Hab;
import com.contravel.globalizer.restel.availability.output.Hot;
import com.contravel.globalizer.restel.availability.output.Hotls;
import com.contravel.globalizer.restel.availability.output.Lin;
import com.contravel.globalizer.restel.availability.output.Param;
import com.contravel.globalizer.restel.availability.output.Pax;
import com.contravel.globalizer.restel.availability.output.Reg;
import com.contravel.globalizer.restel.availability.output.Res;
import com.contravel.globalizer.restel.availability.output.RespuestaDisponibilidad;
import com.contravel.interfaces.SearchAvailability;
import com.contravel.lang.Chronometer;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.utils.BasicFunctions;

@Component
public class SearchAvailabilityRestelDao implements SearchAvailability{
	
	public static String[] keyWords;
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";
	
	public static final Logger logger = Logger.getLogger( SearchAvailabilityRestelDao.class );
//	private static final String sCodigousu = "usutest";
//	private static final String sClausu = "passtest";
//	private static final String sAfiliacio = "HA";
//	private static final String sSecacc = "54763";
	private static final String sComprimido = "0";
	private static Map<String, String> parametrosConexion = null;
	private HotelesDirectorioRestelDao search = null;
	private FileHelperXML fileXML = null;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	private boolean test = false;
	
	//private DatosGeneralesManaged datosGenerales;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		try {
			
			SearchAvailabilityRestelDao search = new SearchAvailabilityRestelDao();
			search.test = true;
			SearchVo s = new SearchVo();
			List<CuartoVo> cuartos = new ArrayList<CuartoVo>();
			CuartoVo cuarto = new CuartoVo();
			cuarto.setAdultos(1);
			cuarto.setChild(0);
			cuarto.setNumCuartos(1);
			cuarto.setListaEdades(new Integer[]{0,0,0});
			cuartos.add(cuarto);
			s.setCuartos(cuartos);
		
		
			s.setCheckIn(BasicFunctions.stringToDate("20-03-2017", "dd-MM-yyyy"));
			s.setCheckOut(BasicFunctions.stringToDate("21-03-2017", "dd-MM-yyyy"));
			s.setIdHotel("969490");
			s.setDestinoName("Prueba");
		
		
		List<HotelBean> hoteles = search.searchAvailability(s);
		
		System.out.println(hoteles);
		
		} catch (ParseException e) {
			e.printStackTrace();
		}
			   
	}
	
	public SearchAvailabilityRestelDao() {
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametrosConexion = values.getMapParams();
		search = new HotelesDirectorioRestelDao();
		
		fileXML = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
	}
	
	@PostConstruct
	public void init() {
		//fileXML = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
	}
	
	public List<HotelBean> search(SearchVo search) {
		
		List<HotelBean> hotelList = new ArrayList<HotelBean>();
//		List<HtsDestinosVo> ciudades = getCiudadesBusqueda(search);
//		
//		System.out.println("Busqueda Rs:"+(ciudades.size() > 0));
//		logger.debug("Busqueda Rs:"+(ciudades.size() > 0));
//		
//		if(ciudades.size() > 0){
			List<HotelBean> hoteles = null;
			
			
			//for(HtsDestinosVo ciudad:ciudades){
				hoteles = searchAvailability(search);
				if(hoteles!=null){
					hotelList.addAll(hoteles);
				}
			//}
			
		//}
		return hotelList;
	}
	
	
//	private List<HtsDestinosVo> getCiudadesBusqueda(SearchVo search) {
//		List<HtsDestinosVo> lista = new ArrayList<HtsDestinosVo>();
//		if(search != null){
////			
////			for(DestinoInfo ciudad:search.getCiudadesElegidas()){
////				if(ciudad.getCatPlataformaId() == GlobalizerTypeEnum.TYPE_RS){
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
//					if(destino.getCatPlataformaId() == GlobalizerTypeEnum.TYPE_RS){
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

	private List<HotelBean> searchAvailability(SearchVo search){

		List<HotelBean> hotelList = null;
		
		Chronometer chrono = new Chronometer(true);

		String XMLRespuesta = "";
		PostMethod post = null;
		
		String user = "";
		DatosGeneralesManaged datosGenerales = null;
		if(!test){
			
			//if(datosGenerales == null){
				datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
			//}
			
			UsuarioSesion usuario = datosGenerales.getFormBeanUser();
			user = usuario.getUsuario();
		}
		
		String date = "";
		
			try{
				
				date = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "MMMdd_HHmmss").toUpperCase();
				
				post = new PostMethod(URL);
					
				Map<String, CataCuarto> mapaCuartos = getMapaCuartos(search);
				String xml = obtenerXML(search, mapaCuartos);
				
//				NameValuePair codigousu = new NameValuePair("codigousu", "FPDB");
//				NameValuePair nvpClausu = new NameValuePair("clausu","xml460613");
//				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio","RS");
//				NameValuePair nvpSecacc = new NameValuePair("secacc","81657");
//				logger.debug(xml);
				//System.out.println(xml);
				
				fileXML.archivoXML1(xml, "Hotel_"+user+"_"+search.getDestinoName()+"_"+search.getIdHotel()+"_"+date+"_Search.xml", true);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametrosConexion.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametrosConexion.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametrosConexion.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametrosConexion.get("secacc"));
				
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				//post.addRequestHeader("Accept-Encoding", "deflate");
				
				
				HttpClient client = new HttpClient();
				
				HttpClientParams params = new HttpClientParams();
				
				params.setConnectionManagerTimeout(10*1000);
				params.setSoTimeout(60*1000);
				
				client.setParams(params);
				
				//client.executeMethod(post);
				
				int statuscode = client.executeMethod(post);
				
				if (statuscode != HttpStatus.SC_OK) {
					System.out.println("Method failed: [" + post.getStatusLine() + "]");
				}
				else{
					
					if(sComprimido.equals("0")){
						XMLRespuesta = post.getResponseBodyAsString();
						
						fileXML.archivoXML1(XMLRespuesta, "Hotel_"+user+"_"+search.getDestinoName()+"_"+search.getIdHotel()+"_"+date+"_Response.xml", true);
						//logger.debug(XMLRespuesta);
						//System.out.println("Resposta: [" + XMLRespuesta + "]");
						
						if(XMLRespuesta!=null){
							XMLRespuesta = BasicFunctions.stripNonValidXMLCharacters(XMLRespuesta);
						}
						
						Object responseObj = TranslateXML.xmlToClass(XMLRespuesta, RespuestaDisponibilidad.class);
						System.out.println("Rs : Finaliza conversion a clases");
						chrono.start();
						if(responseObj != null){
							RespuestaDisponibilidad response = (RespuestaDisponibilidad)responseObj;
							
							if(response.getParam() != null && response.getParam().getHotlsOrError() != null){
								List<?> r = response.getParam().getHotlsOrError();
								if(r.get(0) instanceof Error){
									Error e = (Error)r.get(0);
									logger.debug(e.getNumError()+" : "+e.getDescripcion());
								}else{
									hotelList = getHotels(response,search, mapaCuartos, datosGenerales);
								}
							
							}
						}
						
						logger.debug("Tiempo de Conversion Rs:"+(chrono.getTimeInMillis()/1000.0)+" seg");
					}
					else{
						//Se obtiene la respuesta y se descomprime directamente usando las
						// clases que hay dentro de java.util.zip
						GZIPInputStream gzipin = new GZIPInputStream(post.getResponseBodyAsStream());
						ObjectInputStream ois = new ObjectInputStream(gzipin);
						Object o = ois.readObject();
						XMLRespuesta = (String)o;
//						System.out.println("Resposta: [" + XMLRespuesta + "]");
//						logger.debug(XMLRespuesta);
						fileXML.archivoXML1(XMLRespuesta, "Hotel_"+user+"_"+search.getDestinoName()+"_"+search.getIdHotel()+"_"+date+"_Response.xml", true);
						
						Object responseObj = TranslateXML.xmlToClass(XMLRespuesta, RespuestaDisponibilidad.class);
						
						System.out.println("Rs : Finaliza conversion a clases");
						logger.debug("Tiempo de respuesta Rs:"+(chrono.getTimeInMillis()/1000.0)+" seg");
						chrono.start();
						if(responseObj != null){
							RespuestaDisponibilidad response = (RespuestaDisponibilidad)responseObj;
							
							if(response.getParam() != null && response.getParam().getHotlsOrError() != null){
								List<?> r = response.getParam().getHotlsOrError();
								if(r.get(0) instanceof Error){
									Error e = (Error)r.get(0);
									logger.debug(e.getNumError()+" : "+e.getDescripcion());
								}else{
									hotelList = getHotels(response,search, mapaCuartos, datosGenerales);
								}
							
							}
						}
						
						logger.debug("Tiempo de Conversion Rs:"+(chrono.getTimeInMillis()/1000.0)+" seg");
						
					}
				}
				
			}catch(IOException e){
				e.printStackTrace();
				if("Not in GZIP format".equalsIgnoreCase(e.getMessage())){
					try {
						XMLRespuesta = post.getResponseBodyAsString();
						fileXML.archivoXML1(XMLRespuesta, "Hotel_"+user+"_"+search.getDestinoName()+"_"+search.getIdHotel()+"_"+date+"_Response.xml", true);
						logger.debug(XMLRespuesta);
						//System.out.println("Resposta: [" + XMLRespuesta + "] Not GZIP");
						
						if(XMLRespuesta!=null && !XMLRespuesta.startsWith("<?")){
							XMLRespuesta = "<?"+XMLRespuesta;
						}
						
						Object responseObj = TranslateXML.xmlToClass(XMLRespuesta, RespuestaDisponibilidad.class);
						System.out.println("Rs : Finaliza conversion a clases");
						
						if(responseObj != null){
							RespuestaDisponibilidad response = (RespuestaDisponibilidad)responseObj;
							Map<String, CataCuarto> mapaCuartos = getMapaCuartos(search);
							
							if(response.getParam() != null && response.getParam().getHotlsOrError() != null){
								List<?> r = response.getParam().getHotlsOrError();
								if(r.get(0) instanceof Error){
									Error err = (Error)r.get(0);
									logger.debug(err.getNumError()+" : "+err.getDescripcion());
								}else{
									hotelList = getHotels(response,search, mapaCuartos, datosGenerales);
								}
							
							}
						}
					} catch (Exception e1) {
						logger.error("Error al procesar respuesta No GZIP:", e1);
						e1.printStackTrace();
					}					
				}
			}catch (Exception e) {
				logger.error("Error al procesar busqueda:", e);
				e.printStackTrace();
			}
			
		logger.debug("Tiempo de respuesta:"+(chrono.getTimeInMillis()/1000.0)+" seg");
				
		return hotelList;
	}
	
	
	
	@SuppressWarnings("unchecked")
	private List<HotelBean> getHotels(RespuestaDisponibilidad response, SearchVo search, Map<String, CataCuarto> mapaCuartos, DatosGeneralesManaged datosGenerales){
		
		Param params =  response.getParam();
		List<?> listObj = params.getHotlsOrError();
		
		List<HotelBean> hotelList = new ArrayList<HotelBean>();
		
		if(listObj.get(0) instanceof  Hotls){
			List<Hotls> list = (List<Hotls>)listObj;
			//List<HTSHotelesPlatVo> hotelesList = null;
//			Map<String, HTSHotelesPlatVo> mapHotel = new HashMap<String, HTSHotelesPlatVo>();
			
			for(Hotls h :list){
				List<Hot> hotList = h.getHot();
				
//				if(hotList!=null && hotList.size() > 50){
//					Chronometer time = new Chronometer();
//					
//					hotelesList = HTSHotelesPlatDao.searchAllByDest(hotList.get(0).getPro(),GlobalizerTypeEnum.TYPE_RS.toInt());
//					logger.debug("Tiempo Busqueda Total por Prov:"+hotList.get(0).getPro()+": "+time.getTimeInMillis()/1000.0);
//					
//					for(HTSHotelesPlatVo htl:hotelesList){
//						mapHotel.put(htl.getCveHotel(), htl);
//					}
//				}
				
				for(Hot hot: hotList){
					HotelBeanRestel hotel = new HotelBeanRestel();
					
					
					hotel.setIdHotel(hot.getCod());
					hot.getNom();
					hot.getDesc();
					
					hotel.setName(hot.getNom()!=null?hot.getNom().toUpperCase():"");
					String nameCompare = BasicFunctions.removeWords(hot.getNom(), keyWords);
					hotel.setNameCompare(nameCompare);
					String urlImage = (hot.getFoto()!= null ? hot.getFoto(): "/image/noHotel.gif");
					hotel.setImageURL(urlImage);
					hotel.setDescripcion(hot.getDesc());
					hotel.setAddress(hot.getDir());
					
					Map<String, HTSCategoriasVo> categorias =  VariablesApp.getCategorias();
					
					if(categorias != null && categorias.get(hot.getCat()+"_"+HotelPlataformEnum.TYPE_RS.toInt()) != null){
						HTSCategoriasVo categoria =  categorias.get(hot.getCat()+"_"+HotelPlataformEnum.TYPE_RS.toInt());
						hotel.setCategoriNum(Double.parseDouble(categoria.getNumCategoria()+""));
						//hotel.setCategoriNumInt(categoria.getNumCategoria());
						hotel.setCategoriaDesc(categoria.getNombre());
						hotel.setIdCategoria(categoria.getClave());
					}else{
						hotel.setCategoriNum(Double.parseDouble(hot.getCat()));
						//hotel.setCategoriNumInt(Integer.parseInt(hot.getCat()));
						hotel.setCategoriaDesc(hot.getCat());
						hotel.setIdCategoria(hot.getCat());
					}
					
					
					hotel.setCityName(hot.getPrn());
					hotel.setCountry("");
					hotel.setCityId(hot.getPro());
					hotel.setPagoDirecto("S".equals(hot.getPdr())? true:false);
					Map<String, RoomTypeBean> type = getRoomType(hot,mapaCuartos, datosGenerales) ;
					//cuando las habitaciones no corresponden al tipo de cuarto Adult-Child
					if(!type.isEmpty()){
						hotel.setRoomsType(type);
						hotel.actualizaPrecioTotal();
						try{
						String moneda = hot.getRes().getPax().get(0).getHab().get(0).getReg().get(0).getDiv();
						System.out.println(moneda);
						System.out.println(hotel.getPrecioTotal());
						System.out.println(hotel.getPrecioTotalMx());
						System.out.println(hotel.getPrecioNeto());
						hotel.setMoneda(moneda);
						}catch(Exception e){
							e.printStackTrace();
						}
						
						hotelList.add(hotel);
					}
				}
			}
		}
		
		return hotelList;
	}
	
	
//	private RespuestaDetalles resp = null;
//	
//	private HTSHotelesPlatVo getHotelInfo(Hot hot) {
//		Chronometer time = new Chronometer();
//		HTSHotelesPlatVo hotelVo =  HTSHotelesPlatDao.getByCveHotelPlat(hot.getCod(),GlobalizerTypeEnum.TYPE_RS.toInt() );
//		logger.debug("Tiempo busqueda Hotel:"+time.getTimeInMillis()/1000.0);
//		if(hotelVo == null){
//			
//			if(resp == null || !hot.getPro().equals(resp.getCodPro())){
//				resp = search.getDetails(hot.getPro());
//			}
//			
//			if(resp != null){
//				resp.setCodPro(hot.getPro());
//				ParametrosOutput param = resp.getParametros();
//				
//				Hoteles hoteles = null;
//				
//				if(param != null){
//					hoteles = param.getHoteles();
//				}
//				
//				if(hoteles!=null){
//					try{
//						List<HTSHotelesPlatVo> hotelesList = HTSHotelesPlatDao.searchAllByDest(hot.getPro(),GlobalizerTypeEnum.TYPE_RS.toInt());
//						Map<String, String> mapHotel = new HashMap<String, String>();
//						for(HTSHotelesPlatVo h:hotelesList){
//							mapHotel.put(h.getCveHotel(), h.getCveHotel());
//						}
//						
//						for(Hotel hotel : hoteles.getHotel()){
//							try{
//								if(mapHotel.get(hotel.getCodigoCobol())== null){
//									HTSHotelesPlatDao.insertRecord(hotel.getCodigoCobol(), GlobalizerTypeEnum.TYPE_RS.toInt(), hotel.getNombreH(), hotel.getDescripcion(), hotel.getDireccion(), hotel.getCategoria(), hotel.getCategoria(), hotel.getProvincia(), hotel.getFoto(),hotel.getLatitud(),hotel.getLongitud());
//								}
//								if(hot.getCod().equals(hotel.getCodigoCobol())){
//									hotelVo = new HTSHotelesPlatVo();
//									hotelVo.setCveHotel(hotel.getCodigoCobol());
//									hotelVo.setPlataforma(GlobalizerTypeEnum.TYPE_RS);
//									hotelVo.setNombre(hotel.getNombreH());
//									hotelVo.setDescripcion(hotel.getDescripcion());
//									hotelVo.setDireccion(hotel.getDireccion());
//									hotelVo.setCveCategoria(hotel.getCategoria());
//									hotelVo.setNomCategoria(hotel.getCategoria());
//									hotelVo.setFchRegistro(new Date(System.currentTimeMillis()));
//									hotelVo.setUrlImagen(hotel.getFoto());
//								}
//							}catch(Exception e){
//								logger.debug("Error al guardar hotel"+hotel.getNombreH());
//								System.out.println("Error al guardar hotel"+hotel.getNombreH());
//								//e.printStackTrace();
//							}
//						}
//					}catch(Exception e){
//						e.printStackTrace();
//					}
//				}
//			}
//			logger.debug("Tiempo insert Hoteles:"+time.getTimeInMillis()/1000.0);
//		}
//		
//		return hotelVo;
//	}

	private Map<String, RoomTypeBean> getRoomType(Hot hot, Map<String, CataCuarto> mapaCuartos, DatosGeneralesManaged datosGenerales) {
		Map<String, RoomTypeBean> roomMapType = new HashMap<String, RoomTypeBean>();
		
		Res res = hot.getRes();
		List<Pax> paxList = res.getPax();
		
		for(Pax pax:paxList){
			RoomTypeBeanRestel roomType = new RoomTypeBeanRestel();
			CataCuarto cuarto = mapaCuartos.get(pax.getCod());
			if(cuarto == null){
				continue;
			}
			String[] paxes = pax.getCod().split("-");
			roomType.setNumAdultos(Integer.parseInt(paxes[0]));
			roomType.setNumChild(Integer.parseInt(paxes[1]));
			roomType.setCantidadMax(cuarto.getNumCuartos());
			if(roomType.getNumChild() > 0){
				String edades = "";
				for(int i = 0 ; i < roomType.getNumChild(); i++){
					if(cuarto.getListaEdades()[i] == 1){
						edades+=(i>0?",":"")+cuarto.getListaEdades()[i]+"año";
					}else{
						edades+=(i>0?",":"")+cuarto.getListaEdades()[i]+"años";
					}
				}
				roomType.setEdades(edades);
			}
			List<RoomBean> rooms = extractRooms(pax.getHab(),cuarto.getNumCuartos(), datosGenerales);
			roomType.setRooms(rooms);
			
			roomMapType.put(pax.getCod(), roomType);
		}
		return roomMapType;
	}

	private List<RoomBean> extractRooms(List<Hab> hab, int numCuartos, DatosGeneralesManaged datosGenerales) {
		List<RoomBean> roomList = new ArrayList<RoomBean>();
		int numHab = 1;
		int habRestantes = numCuartos;
		RoomBeanRestel roomAnterior = null;
		
		//String comStr = VariablesApp.getParameter("COMISION_RS");
		//int comisionPlat = comStr !=null&& !comStr.isEmpty()? Integer.parseInt(comStr):12;
		
		Double comisionAgencia =  datosGenerales.getComisionRestel();
		Double comisionContravel = datosGenerales.getComisionContravel();
		//Double comisionDefault = comisionPlat+datosGenerales.getComisionContravel();
		
		for(Hab h:hab){
			RoomBeanRestel room = new RoomBeanRestel();
			room.setDescripcion(h.getDesc()+" ("+h.getCod()+")");
			
//			//calculo cantidad  -- se comenta por que solo ya viene el costo de las n habitaciones
//			int resta = habRestantes -1;
//			if(resta > 0 && hab.size() > numHab){
//				room.setCantidad(1);
//			}else{
//				if(habRestantes < 0){
//					room.setCantidad(0);
//				}else{
//					room.setCantidad(habRestantes);
//				}
//			}			
//			habRestantes = habRestantes -1;
//			//fin calculo cantidad
			
			room.setCantidad(habRestantes>0?habRestantes:0);
			
			habRestantes = habRestantes - numCuartos;
			
			room.setTipoCuarto(h.getCod()+"-"+numHab++);
			List<Reg> regList = h.getReg();
			
			//Se crea la lista de regimen
			List<RegimenBean> regimenList = new ArrayList<RegimenBean>();
			
			for(int i = 0; i < regList.size() ; i++ ){
				Reg reg = regList.get(i);
				RegimenBean regimen = new RegimenBean();
				regimen.setDiasAdultos(PlanComidaEnum.TODOS_DIAS);
				regimen.setDiasChildren(PlanComidaEnum.TODOS_DIAS);
				
				
				double neto = Double.parseDouble(reg.getPrr());
				regimen.setPrecioNeto(neto);
				
//				String comStr = parametros.get("COMISION_RS");
//				int comision = comStr !=null&& !comStr.isEmpty()? Integer.parseInt(comStr):20;
				
				//Double precioDefault = neto*100/(100-comisionDefault);
				//Double precioAgencia = neto+((precioDefault*comisionContravel)/100);
				
				Double precioAgencia = RateService.addCommission(neto, comisionContravel);
				
				
				//Double comision =  datosGenerales.getComisionRestel()+datosGenerales.getComisionContravel();
				
				//regimen.setPrecioPublico(neto*((comision*1.0/100)+1));
				regimen.setPrecioNetoAgencia(precioAgencia);
				//regimen.setPrecioPublico(RateService.publicRateAgency(precioAgencia, comisionAgencia));
				regimen.setPrecioPublico(RateService.addBankCharge(RateService.publicRateAgency(precioAgencia, comisionAgencia), datosGenerales.getCargoServicioElegido()));
				
				regimen.setDescPlanComida(descripcionRegimen(reg.getCod()));
				
				regimen.setCodeReg(reg.getCod());
				regimen.setMoneda(reg.getDiv());
				regimen.setReembolsable("0".equals(reg.getNr()) ? true : false);
				for(Lin lin: reg.getLin()){
					regimen.getCodigoRegimenLin().add(lin.getvalue());
				}
				
				if(i == 0){
					room.setRegimenSeleccionado(regimen);
				}else if(room.getRegimenSeleccionado().getPrecioPublico() > regimen.getPrecioPublico()){
					room.setRegimenSeleccionado(regimen);
				}
				regimenList.add(regimen);
				//se agrega el estado de la habitacion, modificar para soportar estado por regimen
				room.setAvailStatus(RoomStateEnum.toEnumRs(reg.getEsr()));
			}
			
			Map<String, RegimenBean> regMap = new HashMap<String, RegimenBean>();
			
			for(RegimenBean reg:regimenList){
				if(regMap.get(reg.getCodeReg())== null){
					regMap.put(reg.getDescPlanComida()+"-"+reg.getCodeReg(), reg);
				}
			}
			
			room.setDiscount(0.0);
			room.setPrecioNeto(0.0);
			room.setPrecioFinal(0.0);
			room.updatePrecio();
			
			//busca la habitacion mas barata y le asigna la cantidad de cuartos solicitados
			if(roomAnterior != null && roomAnterior.getPrecioPublico() > room.getPrecioPublico()){
				room.setCantidad(roomAnterior.getCantidad());
				roomAnterior.setCantidad(0);
			}
			roomAnterior = room;
			//fin habitacion mas barata
			
			room.setRegimenes(regMap);
			roomList.add(room);
			
		}
		return roomList;
	}

	private String descripcionRegimen(String cod) {
		if("OB".equals(cod)||"RO".equals(cod)||"SA".equals(cod)){
			return "Solo habitacion";
		} else if("BB".equals(cod)||"AD".equals(cod)){
			return "Desayuno incluido";
		} else if("HB".equals(cod)||"MP".equals(cod)){
			return "Media pension";
		} else if("FB".equals(cod)||"PC".equals(cod)){
			return "Pension completa";
		} else if("TI".equals(cod)||"AI".equals(cod)){
			return "Todo incluido";
		}
		return "";
	}
	
	
	private String estadoRegimen(String cod) {
		if("OK".equals(cod)){
			return "Disponible";
		} else if("PT".equals(cod)){
			return "A peticion";
		} else if("RT".equals(cod)){
			return "Con restricción";
		} 
		
		
		return "";
	}
	
	private Map<String, CataCuarto> getMapaCuartos(SearchVo search){
		
		Map<String, CataCuarto> mapCuartos = new HashMap<String, CataCuarto>();
		for(CuartoVo cuarto :  search.getCuartos()){
			String clave = cuarto.getAdultos()+"-"+cuarto.getChild();
			if(mapCuartos.containsKey(clave)){
				//Para agrupar cuartos iguales
				CataCuarto c = mapCuartos.get(clave);
				c.setNumCuartos(c.getNumCuartos()+1);
			}else{
				CataCuarto c = new CataCuarto();
				c.setAdultos(cuarto.getAdultos());
				c.setListaEdades(cuarto.getListaEdades());
				c.setNinos(cuarto.getChild());
				c.setNumCuartos(1);
				mapCuartos.put(clave, c);
			}
			
		}
		return mapCuartos;
	}

	private String obtenerXML(SearchVo search, Map<String, CataCuarto> mapCuartos){
		
		
		PeticionDisponibilidad disponibilidad = new PeticionDisponibilidad();
		String xml = "";
		
		try{
		
			disponibilidad.setAgencia("Contravel");
			disponibilidad.setNombre("Disponiblidad 110");
			disponibilidad.setTipo("110");
			
			Parametros params = new Parametros();
			params.setPaisCliente(search.getNationality());
			
			params.setPais("ME");
			
//			if(ciudad.getTipoDestino() == DestinoTypeEnum.TYPE_CIUDAD){
//				params.setProvincia(ciudad.getCatProvinciaCve());
//				params.setPoblacion(ciudad.getCatProvinciaDesc());
//			}else{
//				params.setProvincia(ciudad.getCvePlataforma());
//			}
			if(search.getIdHotel()!=null && !search.getIdHotel().isEmpty()){
				params.setHotel(search.getIdHotel()+"#");
			}
			params.setCategoria("0");
			
			Collection<CataCuarto> cuartosColl = mapCuartos.values();
			//List<CataCuarto> cuartosList = search.getCuartos();
			
			int i = 1;
			
			for(CataCuarto cuarto : cuartosColl){
				
				switch (i++) {
				case 1:
					params.setNumhab1(""+cuarto.getNumCuartos());
					params.setPaxes1(""+cuarto.getAdultos()+"-"+cuarto.getNinos());
					if(cuarto.getNinos() > 0){
						params.setEdades1(BasicFunctions.concat(cuarto.getListaEdades(),","));
					}
					break;
				case 2:
					params.setNumhab2(""+cuarto.getNumCuartos());
					params.setPaxes2(""+cuarto.getAdultos()+"-"+cuarto.getNinos());
					if(cuarto.getNinos() > 0){
						params.setEdades2(BasicFunctions.concat(cuarto.getListaEdades(),","));
					}
				break;
				case 3:
					params.setNumhab3(""+cuarto.getNumCuartos());
					params.setPaxes3(""+cuarto.getAdultos()+"-"+cuarto.getNinos());
					if(cuarto.getNinos() > 0){
						params.setEdades3(BasicFunctions.concat(cuarto.getListaEdades(),","));
					}
				break;
	
				default:
					break;
				}
			}
			
			params.setUsuario(parametrosConexion.get("codusu"));
			params.setAfiliacion("RS");
			params.setFechaentrada(BasicFunctions.dateToString(search.getCheckIn(), "MM/dd/yyyy"));
			params.setFechasalida(BasicFunctions.dateToString(search.getCheckOut(), "MM/dd/yyyy"));
			params.setIdioma("1");
			params.setRadio("9");
			params.setDuplicidad("1");
			params.setRestricciones("1");
			params.setComprimido(sComprimido);
			params.setInformacionHotel("1");
			
			disponibilidad.setParametros(params);
			
			xml = TranslateXML.classToXML(disponibilidad, PeticionDisponibilidad.class);
		
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
