package com.contravel.managed;

import java.io.Serializable;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.primefaces.PrimeFaces;
import org.primefaces.event.SlideEndEvent;
import org.primefaces.event.TabChangeEvent;
import org.primefaces.event.map.GeocodeEvent;
import org.primefaces.event.map.MarkerDragEvent;
import org.primefaces.event.map.OverlaySelectEvent;
import org.primefaces.model.map.Circle;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.GeocodeResult;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

import com.contravel.service.BusquedaService;
import com.contravel.service.GeoCodeService;
import com.contravel.service.dao.hbeds.CheckRateHotelBedsDao;
import com.contravel.service.dao.hbeds.HotelDetailHbedsDao;
import com.contravel.service.dao.hbeds.HotelDetailHotelBedsDao;
import com.contravel.service.dao.hbeds.SearchAvailabilityHotelHBeds;
import com.contravel.service.wshoteles.ExecuterLatchService;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.CuartoVo;
import com.contravel.data.DestinoType;
import com.contravel.data.DisponibilidadResult;
import com.contravel.data.HotelBean;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.SearchRequest;
import com.contravel.data.SearchVo;
import com.contravel.data.ValueBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.hotel.avail.HotelMatch;
import com.contravel.data.app.ChronoVo;
import com.contravel.data.app.DestinoInfoWs;
import com.contravel.data.app.InputRoom;
import com.contravel.database.logic.HotelDetailView;
import com.contravel.database.logic.HtsHotelRecommendedDao;
import com.contravel.database.logic.HtsHotelRecommendedVo;
import com.contravel.database.logic.HtsPromoHotelDao;
import com.contravel.database.logic.HtsPromoHotelVo;
import com.contravel.database.logic.SecuenciasDao;
import com.contravel.db.daos.BusquedaCiudadPaisDao;
import com.contravel.db.daos.DestinoInfo;
import com.contravel.db.daos.NationalityDao;
import com.contravel.db.daos.NationalityVo;
import com.contravel.db.daos.PaisInfo;
import com.contravel.exceptions.MessageXMLException;
import com.contravel.lang.Chronometer;
import com.contravel.lang.DestinoTypeEnum;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.SpringApplicationContext;
import com.geo.data.DestinoGeo;

public class BusquedaHotel implements Serializable{
	
	private static final long serialVersionUID = -2337421520755279543L;
	
	public static final Logger logger = Logger.getLogger( BusquedaHotel.class );
	
	private List<NationalityVo> nationalities;
	
	private String nombrePais = "";	
	private String nombreCiudad = "";
	
//	private Integer ciudadId;
//	private Integer paisId;
	
	private String fechaIni;
	private String fechaFin;
	private List<HotelMatch> hoteles;
	private Integer numHabitaciones;
	private DisponibilidadResult hotelsResult;
	
	private NationalityVo nationality;
	private List<SelectData> listAdultos;
	private List<Integer> listChild;
	private List<SelectData> listEdad;
	
	private Map<String,SelectData> datosSelect;
	private Map<String,Integer> datosSelectChild;
	private Map<String,Integer> datosSelectEdades;
	
	
	private Integer[][] edades = new Integer[5][4]; 
	
	public BusquedaService busqueda;
	
	private UsuarioSesion beanUser;
	
	private RespuestaHoteles respHoteles;
	
	private int selectIdRow;
	
	private boolean limiteGeo = false;
	
	private static int conteoBusquedas;
	
	private GeoCodeService geoService = new GeoCodeService();
	
	private List<HtsPromoHotelVo> promosFila1;
	
	private List<HtsPromoHotelVo> promosFila2;
	
	private List<HtsPromoHotelVo> promosFila3;
	
	private HtsPromoHotelVo promoSelect;
	
	private List<HtsHotelRecommendedVo> hotelesTop;
	
	private HtsHotelRecommendedVo hotelTopSelect;
	
	private int selectIdTopRow;
	
	private DatosGeneralesManaged datosGenerales;
	
	private boolean showTopRecommended;
	
	private boolean showPromos;
	
	private ChronoVo progress;
	
	private CountDownLatch countDown = new CountDownLatch(2);
	
	private HttpSession session;
	
	private boolean mapIni;
//	@PostConstruct
//	public void init() {
//		HttpSession session = FacesContextUtils.getSession();
//
//		CataUsuarioSesion formBeanUser = (CataUsuarioSesion)session.getAttribute("usuarioSesionForm");
//		
//		if(formBeanUser != null){
//			
//		}else{
//		
//			HttpServletResponse dispatcher =  FacesContextUtils.getResponse();
//			try {
//			dispatcher.sendRedirect("/inicio.xhtml");
//
//			} catch (IOException e) {
//				logger.error("IOException", e);
//			}
//		}
//	}
	
	private MapModel geoModel;
    //private String centerGeoMap = "-78.45982190791324,176.5283203125";
	
	private String centerGeoMap = "0.761858, -6.566383";
    
    private Marker markerSelect;
    
    private String nombreDestinoMapa;
    
    public BusquedaHotel(){
		
	}
    
    @PostConstruct
	public void postConstruccion(){
    	
    	busqueda = (BusquedaService) SpringApplicationContext.getBean("busquedaService");
		mapIni = true;
		iniciaDatos();
		
		if(datosGenerales!=null && datosGenerales.sesionValida()){
			session = FacesContextUtils.getSession();

			if(beanUser.getNumNotificaciones() > 0){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Tiene reservas por cancelar",  "Ver en area de notificaciones");
				FacesContext.getCurrentInstance().addMessage("avisoCancel",message);
			}
			DatosGeneralesManaged datosGen = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
			//if((datosGen.getComisionRestel().intValue() < 5 && beanUser.getAgencia().isAccesos()) || datosGen.getComisionRestel().intValue() < 2){
			//	FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "La utilidad esta configurada en:", "   "+datosGen.getComisionRestel().intValue()+" % " );
			//	FacesContext.getCurrentInstance().addMessage("avisosMsg",message);
			//}
			//FacesContext.getCurrentInstance().addMessage("avisosMsg",new FacesMessage(FacesMessage.SEVERITY_WARN, "La utilidad configurada es:", "   "+datosGen.getComisionRestel().intValue()+" % " ));
		}else{
			
			//HttpServletResponse response =  FacesContextUtils.getResponse();
			
			try {
				ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
				String path = context.getApplicationContextPath();
				context.redirect(path+"/inicio.jsf");
				//response.sendRedirect("/inicio.xhtml");
				
			} catch (Exception e) {
				logger.error("IOException", e);
			}
		}
		//formBeanUser.getUsua();
	}
	
	
	public void iniciaDatos(){
		
		listAdultos = new ArrayList<SelectData>();
		datosSelect = new LinkedHashMap<String,SelectData>();
		
		//lista select Adultos
		
		datosSelect.put("1",new SelectData("1", "0"));
		datosSelect.put("2",new SelectData("2", "0"));
		datosSelect.put("3",new SelectData("3", "0"));
		datosSelect.put("4",new SelectData("4", "0"));
		datosSelect.put("5",new SelectData("5", "0"));
		
		//lista Guardar Adultos

		listAdultos.add(new SelectData("2", "0"));
		listAdultos.add(new SelectData("1", "0"));
		listAdultos.add(new SelectData("1", "0"));
		listAdultos.add(new SelectData("1", "0"));
		listAdultos.add(new SelectData("1", "0"));
		
		
		//lista select child
		
		datosSelectChild = new LinkedHashMap<String,Integer>();
		
		datosSelectChild.put("0",0);
		datosSelectChild.put("1",1);
		datosSelectChild.put("2",2);
		datosSelectChild.put("3",3);
		
		//lista Guardar Child
		
		listChild = new ArrayList<Integer>();
		
		listChild.add(0);
		listChild.add(0);
		listChild.add(0);
		listChild.add(0);
		listChild.add(0);
		
		datosSelectEdades = new LinkedHashMap<String,Integer>();
		
		datosSelectEdades.put("0",0);
		datosSelectEdades.put("1",1);
		datosSelectEdades.put("2",2);
		datosSelectEdades.put("3",3);
		datosSelectEdades.put("4",4);
		datosSelectEdades.put("5",5);
		datosSelectEdades.put("6",6);
		datosSelectEdades.put("7",7);
		datosSelectEdades.put("8",8);
		datosSelectEdades.put("9",9);
		datosSelectEdades.put("10",10);
		datosSelectEdades.put("11",11);
		datosSelectEdades.put("12",12);
		datosSelectEdades.put("13",13);
		datosSelectEdades.put("14",14);
		datosSelectEdades.put("15",15);
		datosSelectEdades.put("16",16);
		
		
		for(int i = 0 ; i < edades.length ; i++) {
			edades[i] = new Integer[]{0,0,0,0};
		}
		
		
		
		
		String distStr = VariablesApp.getParameterInmediate("DISTANCIA_BUSQUEDA_DEFAULT");
		Integer distancia = distStr != null ? Integer.parseInt(distStr) : 9;
		
		radioDistance = distancia;
		
		geoModel = new DefaultMapModel();
		
		promosFila1 = new ArrayList<HtsPromoHotelVo>();
		promosFila2 = new ArrayList<HtsPromoHotelVo>();
		promosFila3 = new ArrayList<HtsPromoHotelVo>();
		
		try {
		
//			HtsPromoHotelVo promo1 = new HtsPromoHotelVo();
//			promo1.setImgHotel("http://photos.hotelbeds.com/giata/12/125857/125857a_hb_a_001.jpg");
//			promo1.setNombreHotel("CITY HOUSE FLORIDA NORTE BY FARANDA");
//			promo1.setPorcentaje("-30%");
//			promo1.setTextoPromo("Dto reserva anticipada");
//			
//			promo1.setBookIni(BasicFunctions.stringToDate("10-Feb-2017","dd-MMM-yyyy"));
//			
//			promo1.setBookFin(BasicFunctions.stringToDate("24-Feb-2017","dd-MMM-yyyy"));
//			promo1.setCategoria(4);
//			
//			HtsPromoHotelVo promo2 = new HtsPromoHotelVo();
//			promo2.setImgHotel("http://photos.hotelbeds.com/giata/39/392065/392065a_hb_a_001.jpg");
//			promo2.setNombreHotel("PRINCESS MUNDO IMPERIAL RIVIERA DIAMANTE ACAPULCO");
//			promo2.setPorcentaje("-20%");
//			promo2.setTextoPromo("Oferta especial");
//			promo2.setBookIni(BasicFunctions.stringToDate("10-Feb-2017","dd-MMM-yyyy"));
//			promo2.setBookFin(BasicFunctions.stringToDate("24-Feb-2017","dd-MMM-yyyy"));
//			promo2.setCategoria(5);
//			
//			HtsPromoHotelVo promo3 = new HtsPromoHotelVo();
//			promo3.setImgHotel("http://images.e-tsw.com/_lib/vimages/Cancun/Hotels/Hotel-Cancun-International-Suites/Fachada_t.jpg");
//			promo3.setCategoria(4);
//			promo3.setNombreHotel("Grand Fiesta Americana Coral Beach Cancun Resort");
//			
//			promos.add(promo1);
//			promos.add(promo2);
//			promos.add(promo3);
//			
			datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
			beanUser = (UsuarioSesion)FacesContextUtils.getSession().getAttribute("usuarioSesionForm");
			
			List<HtsPromoHotelVo> promoList = HtsPromoHotelDao.searchAllActive();
			
			for(HtsPromoHotelVo promo:promoList){
				if((promo.getVigencia().getTime()+(24*60*60*1000)) < System.currentTimeMillis()){
					HtsPromoHotelDao.updateStatus(promo.getCvePromo(), "EX");
				}else {
					promosFila1.add(promo);
				}
			}
			
			hotelesTop = HtsHotelRecommendedDao.searchAllActive("TOP_RECOMMENDED");
			if(promoList !=null && !promoList.isEmpty()){
				showPromos = true;
			}else{
				showTopRecommended = true;
			}
		
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}

    
    
    public void onGeocode(GeocodeEvent event) {
        List<GeocodeResult> results = event.getResults();
        
        //System.out.println("onGeocode1:"+results);
        
        if (results != null && !results.isEmpty()) {
        	geoModel.getMarkers().clear();
        	markerSelect = null;
        	//System.out.println("--onGeocode:"+results.size());
            LatLng center = results.get(0).getLatLng();
            centerGeoMap = center.getLat() + "," + center.getLng();
             
            for (int i = 0; i < results.size(); i++) {
                GeocodeResult result = results.get(i);
                Marker marker = new Marker(result.getLatLng(), result.getAddress());
                //System.out.println("--onGeocode:"+marker.getTitle());
                geoModel.addOverlay(marker);
                if(results.size() == 1){
                	markerSelect = marker;
                	nombreDestinoMapa = markerSelect.getTitle();
                	//RequestContext.getCurrentInstance().update("formBusqueda:destinoMap");
                }
                
            }
            //System.out.println("onGeocode3 MarkerSelect:"+markerSelect);
            //RequestContext.getCurrentInstance().update("formBusqueda:numDestinos");
        }else{
//        	FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "No se econtraron destinos",  "");
//			FacesContext.getCurrentInstance().addMessage(null,message);
        }
    }
    
    public Collection<Marker> completeDestinosPojoMap(String query) {
		
		try {

			//Thread.sleep(1000);
			//contador de busquedas
			
			conteoBusquedas++;
			if((conteoBusquedas%10) == 0){
				logger.debug("Conteo de busquedas Geo:"+conteoBusquedas);
			}
			
			if(limiteGeo){
				if(geoModel != null){
					List<Marker> list = new ArrayList<Marker>();
					for(int i = 0; i < geoModel.getMarkers().size(); i++){
						list.add(geoModel.getMarkers().get(i));
						//System.out.println(geoModel.getMarkers().get(i).getTitle());
						
						if(i >= 2) break;
					}
					return list;
				}
			}else{
				GenericResponse response = geoService.getDestino(query);
				
				if(response.getCodeError() == 200){
					@SuppressWarnings("unchecked")
					List<Marker> markers = (List<Marker>)response.getObjectResponse();
					List<Marker> list = new ArrayList<Marker>();
					
					if (markers != null && !markers.isEmpty()) {
			        	geoModel.getMarkers().clear();
			        	markerSelect = null;
			            LatLng center = markers.get(0).getLatlng();
			            centerGeoMap = center.getLat() + "," + center.getLng();
			             
			            for (int i = 0; i < markers.size(); i++) {
			            	Marker marker = markers.get(i);
			                geoModel.addOverlay(marker);
			                list.add(marker);
			                if(i >= 4) break;
			            }
			        }
					
					return list;
				}else if(response.getCodeError() == 801){
					limiteGeo = true;
					PrimeFaces.current().ajax().update("formBusqueda:panelDestinoBusqueda");
					//RequestContext.getCurrentInstance().update("formBusqueda:panelDestinoBusqueda");
				}
			}
		}catch(Exception e){
			e.getCause();
			e.printStackTrace();
		}
		
		return null;
	}
    
    public Collection<Marker> completeDestinosWsGeo(String query) {
		
		try {
			//Thread.sleep(1000);
			//contador de busquedas
			conteoBusquedas++;
			if((conteoBusquedas%10) == 0){
				logger.debug("Conteo de busquedas Geo:"+conteoBusquedas);
				SecuenciasDao.addValueSequence("COUNT_SEARCH_GEO", 10);
			}
			
			if(limiteGeo){
				if(geoModel != null){
					List<Marker> list = new ArrayList<Marker>();
					for(int i = 0; i < geoModel.getMarkers().size(); i++){
						list.add(geoModel.getMarkers().get(i));
						//System.out.println(geoModel.getMarkers().get(i).getTitle());
						
						if(i >= 2) break;
					}
					return list;
				}
			}else{
				List<DestinoGeo> destinos = busqueda.searchDestinos(query);
				//GenericResponse response = geoService.getDestino(query);
				List<Marker> markers = new ArrayList<Marker>();
				if(destinos != null && !destinos.isEmpty()){

					
					for(DestinoGeo res : destinos){
						LatLng latLon = new LatLng(res.getLatitud(), res.getLongitud());
						
						Marker marker = new Marker(latLon,res.getNombreLugar());
						marker.setData(res.getCvePais());

						markers.add(marker);
					}
					
					List<Marker> list = new ArrayList<Marker>();
					
					if (markers != null && !markers.isEmpty()) {
			        	geoModel.getMarkers().clear();
			        	markerSelect = null;
			            LatLng center = markers.get(0).getLatlng();
			            centerGeoMap = center.getLat() + "," + center.getLng();
			             
			            for (int i = 0; i < markers.size(); i++) {
			            	Marker marker = markers.get(i);
			                geoModel.addOverlay(marker);
			                list.add(marker);
			                if(i >= 9) break;
			            }
			        }
					
					return list;
				}
				
				
			}
		}catch(Exception e){
			e.getCause();
			e.printStackTrace();
		}
		
		return null;
	}
    
    public Collection<NationalityVo> completeNationality(String query) {
    	
		if(nationalities==null) {
			nationalities = VariablesApp.getNationalities();
		}
    	
    	List<NationalityVo> list = new ArrayList<NationalityVo>();
    	
    	if(query==null ||query.isEmpty()) {
    		Collections.sort(nationalities);
    		list.addAll(nationalities);
    	}else {
	    	for(NationalityVo nat: nationalities) {
	    		String desc = BasicFunctions.convertBasicsChars(nat.getDESCRIPCION().toLowerCase());
	    		String query2 = BasicFunctions.convertBasicsChars(query.toLowerCase());
		    	if(desc.contains(query2)) {
		    		list.add(nat);
		    	}
	    	}
    	}
    	
    	return list;
    }
    
    public void onMarkerSelect(OverlaySelectEvent event) {
    	if(event.getOverlay() instanceof Marker){
    		logger.debug(beanUser.getUsuario()+"::"+"MarkerSelect:"+(markerSelect!=null?markerSelect.getTitle():""));
	    	markerSelect = (Marker) event.getOverlay();
	    	nombreDestinoMapa = markerSelect.getTitle();
	    	centerGeoMap = markerSelect.getLatlng().getLat() + "," + markerSelect.getLatlng().getLng();
	    	addCircleMap(radioDistance);
    	}
    }
    
    public void onMarkerDrag(MarkerDragEvent event) {
    	markerSelect = event.getMarker();
    	centerGeoMap = markerSelect.getLatlng().getLat() + "," + markerSelect.getLatlng().getLng();
    	
    	List<DestinoGeo> destinos = busqueda.searchDestinosLatLong(markerSelect.getLatlng().getLat()+"",  markerSelect.getLatlng().getLng()+"");
		
		if(destinos != null && !destinos.isEmpty()){

			DestinoGeo destino = destinos.get(0);
		
			markerSelect.setTitle(destino.getNombre());
		}
    	
    	addCircleMap(radioDistance);
    	//FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Marker Dragged", "Lat:" + marker.getLatlng().getLat() + ", Lng:" + marker.getLatlng().getLng()));
    }
    
    public void setDestinoSelectMap(Marker ciudad){
    	//System.out.println("setDestinoSelectMap:"+ciudad);
    	markerSelect = ciudad;
    	if(markerSelect != null) {
    		mapIni = false;
    	}
	}
	
	public Marker getDestinoSelectMap(){
		return markerSelect;
	}
    
    public int getNumGeoDestinos(){
    	
    	if(geoModel != null && geoModel.getMarkers()!=null){
    		return geoModel.getMarkers().size();
    	}
    	return 0;
    }
    
    private int radioDistance = 9;
    
    public void setRadioDistance(int radioDistance){
    	this.radioDistance = radioDistance;
    }
    
    public int getRadioDistance(){
    	return radioDistance;
    }
    
    public void onSlideDistanceEnd(SlideEndEvent event) {
        //System.out.println("Circle select:"+event.getValue());
        
        radioDistance = Double.valueOf(event.getValue()).intValue();
        
        addCircleMap(radioDistance);
    }
    
    private void addCircleMap(int kilometros){
    	if(markerSelect != null){
        	if(geoModel.getCircles() != null){
        		geoModel.getCircles().clear();
        	}
        	Circle circle1 = new Circle(markerSelect.getLatlng(), kilometros*1000);
	        circle1.setStrokeColor("#d93c3c");
	        circle1.setFillColor("#d93c3c");
	        circle1.setFillOpacity(0.15);
	        //circle1.set
	        markerSelect.setDraggable(true);
	        geoModel.addOverlay(circle1);
        }
    }
      
    public Marker getMarker() {
        return markerSelect;
    }
    
    public MapModel getGeoModel() {
        return geoModel;
    }
 
    public String getCenterGeoMap() {
        return centerGeoMap;
    }
    
    
   public void setRespuestaHoteles(RespuestaHoteles respuesta){
		respHoteles = respuesta;
	}
	
	public RespuestaHoteles getRespuestaHoteles(){
		return respHoteles;
	}
	
		
	public void onTabChange(TabChangeEvent event) {
		
		hideAllTabs();
//		
//		int child = event.getTab().getChildCount();
//		
//		String title = event.getTab().getTitle();
		
		String idtab = event.getTab().getId();
		
		//System.out.println(child);
		
		if("TabTopRec".equals(idtab)){
			showTopRecommended = true;
		}else if("TabPromo".equals(idtab)){
			showPromos = true;
		}
	}
	
	public int getTabAcitveIndex(){
		if(showTopRecommended){
			return 1;
		}else if(showPromos){
			return 0;
		}
		return 0;
	}
	
	public void setTabAcitveIndex(int index){
		
	}
	
	private void hideAllTabs(){
		showPromos = false;
		showTopRecommended = false;
	}
	
	public String getFechaIni() {
		return fechaIni;
	}
	public void setFechaIni(String fechaIni) {
		this.fechaIni = fechaIni;
	}
	public String getFechaFin() {
		return fechaFin;
	}
	public void setFechaFin(String fechaFin) {
		this.fechaFin = fechaFin;
	}
	
	private Chronometer chrono;
	
	public String actionSearchGeo(){
		
		//List<HotelBean> hoteles = null;
		//System.out.println("actionSearchGeo:"+markerSelect);
		
		try{
			if(datosGenerales == null){
				//FacesContextUtils.getSession().invalidate();
				iniciaDatos();
				return "nueva-busqueda";
			}
			
			if(!datosGenerales.sesionValida()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Se termino la session",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}
			
			if(markerSelect==null && geoModel.getMarkers() != null && geoModel.getMarkers().size() > 1){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Multiples destinos",  "Elija uno del mapa");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(markerSelect==null){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta destino",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(fechaIni==null || fechaIni.isEmpty()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta fecha entrada",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(fechaFin==null || fechaFin.isEmpty()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta fecha salida",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(nationality==null){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Elija nacionalidad del huesped",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}
			
//			HttpSession session = FacesContextUtils.getSession();
//			DatosGeneralesManaged datosGen = (DatosGeneralesManaged)session.getAttribute("datosGenerales");
			
			//PrimeFaces.current().executeScript("PF('blockUIPayment').show();");
			ExecuterLatchService service = new ExecuterLatchService(countDown, beanUser.getUsuario());
			service.setManaged(this);
			service.execute();
			
			return "";
			
		}catch (Exception e) {
			e.printStackTrace();
			return "inicio";
		}
	}
	
	
	public String actionSearchGeo2(){
		
		//List<HotelBean> hoteles = null;
		//System.out.println("actionSearchGeo:"+markerSelect);
		
		try{
			if(datosGenerales == null){
				//FacesContextUtils.getSession().invalidate();
				iniciaDatos();
				return "nueva-busqueda";
			}
			
			if(!datosGenerales.sesionValida()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Se termino la session",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}
			
			if(markerSelect==null && geoModel.getMarkers() != null && geoModel.getMarkers().size() > 1){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Multiples destinos",  "Elija uno del mapa");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(markerSelect==null){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta destino",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(fechaIni==null || fechaIni.isEmpty()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta fecha entrada",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(fechaFin==null || fechaFin.isEmpty()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falta fecha salida",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}else if(nationality==null){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Elija la nacionalidad del huesped",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}
			
			Date fecha_actual = new Date();
			HttpSession session = FacesContextUtils.getSession();
			DatosGeneralesManaged datosGen = (DatosGeneralesManaged)session.getAttribute("datosGenerales");
			//PrimeFaces.current().executeScript("PF('blockUIPayment').show();");
			session.setAttribute("busquedaHotelBean", this);
			
			busqueda();
			SearchVo search = (SearchVo)session.getAttribute("SearchVo");
			hoteles = busqueda.convertHotels(hotelsResult, search);
			if(hoteles != null && !hoteles.isEmpty()){
				session.setAttribute("hotelesList", hoteles);
				
				session.removeAttribute("FiltroPrecioMin");
				session.removeAttribute("FiltroPrecioMax");
				session.removeAttribute("currentPage");
			}
			FacesContext.getCurrentInstance().getExternalContext().redirect("./hoteles.jsf");
			
			return "";
			
		}catch (Exception e) {
			e.printStackTrace();
			return "inicio";
		}
	}
	
	public void selectTipoPago(String tipoPago){
		
		
		datosGenerales.setTipoPago(tipoPago);
		countDown.countDown();
		sendResults();
	}
	
	public void sendResults(){
		
		try{
			//System.out.println("En espera");
			
			//System.out.println("Contiunua");
			Thread.sleep(800);
			HttpSession session = FacesContextUtils.getSession();
			
			logger.debug(beanUser.getUsuario()+"::"+"TotalHoteles:"+(hoteles!=null?hoteles.size():0));
			
			SearchVo search = (SearchVo)session.getAttribute("SearchVo");
			
			hoteles = busqueda.convertHotels(hotelsResult, search);
			if(hoteles != null && !hoteles.isEmpty()){
				session.setAttribute("hotelesList", hoteles);
				
				session.removeAttribute("FiltroPrecioMin");
				session.removeAttribute("FiltroPrecioMax");
				session.removeAttribute("currentPage");
			}
			
			progress = null;
			chrono = null;
			
			FacesContext.getCurrentInstance().getExternalContext().redirect("./resultBusqueda.jsf");
		
		
		}catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public void busqueda(){
		
			chrono = new Chronometer();
			session = FacesContextUtils.getSession();
			
			SearchRequest data = new SearchRequest();
			try{
				
				logger.debug(beanUser.getUsuario()+"::"+"Iniciando busqueda:"+markerSelect.getTitle()+" "+fechaIni+" "+fechaFin);
				logger.debug("Habitaciones:"+numHabitaciones+" "+ listAdultos+" "+listChild);
				progress = new ChronoVo();
				Date fIni = BasicFunctions.stringToDate(fechaIni, "dd-MMM-yyyy");
				Date fFin = BasicFunctions.stringToDate(fechaFin, "dd-MMM-yyyy");
				List<CuartoVo> cuartosList = new ArrayList<CuartoVo>();
				
				for(int i = 0 ; i < numHabitaciones;i++){
					String ad = listAdultos.get(i).getValor();
					Integer ch = listChild.get(i);
					CuartoVo cuarto = new CuartoVo();
					cuarto.setAdultos(Integer.parseInt(ad));
					cuarto.setChild(ch);
					cuarto.setNumCuartos(1);
					
					List<Integer> edades = new ArrayList<Integer>();
					for(int c = 0 ; c < ch ; c ++){
						edades.add(this.edades[i][c]);
					}
					
					cuarto.setListaEdades(edades.toArray(new Integer[0]));
					
					cuartosList.add(cuarto);
				}
				
				data.setCuartos(cuartosList);
				
				data.setNumCuartos(numHabitaciones);
				
				
				//Nuevo objeto InputRoom para llenar los cuartos
				
				List<InputRoom> rooms = new ArrayList<InputRoom>();
				
				for(int i = 0 ; i < numHabitaciones;i++){
					String ad = listAdultos.get(i).getValor();
					Integer ch = listChild.get(i);
					InputRoom room = new InputRoom();
					room.setAdults(Integer.parseInt(ad));
					room.setChildren(ch);
					room.setNumRooms(1);
					
					for(int c = 0 ; c < ch ; c ++){
						room.getAges().add(new ValueBean(this.edades[i][c]));
					}
				
					rooms.add(room);
					
				}
				//fin llenado InputRoom
				
				
				
//				data.setDestino(destinoSelect.getDestinoId()+"");
//				data.setTipoDestino(destinoSelect.getTipoDestino());
				String nombreDestino = markerSelect.getTitle().split(",")[0];
				nombreDestino = BasicFunctions.removeSpecialCharacter(nombreDestino);
				data.setDestino(nombreDestino);
				data.setRadio(radioDistance);
				data.setLatitude(markerSelect.getLatlng().getLat());
				data.setLongitude(markerSelect.getLatlng().getLng());
				
				
				data.setNationality(nationality.getCVE());
				if(nationality!=null) {
					nationality.setCount(nationality.getCount()+1);
					NationalityDao.updateCount(nationality.getCVE(), nationality.getCount());
				}
				
				if(markerSelect.getData() != null){
					String cvePais = (String)markerSelect.getData();

					data.setCvePais(cvePais);
				}
				
				data.setIpCliente(beanUser.getIpRemote());
				data.setCheckIn(fIni);
				data.setCheckOut(fFin);
				
				data.setUsuario(beanUser.getUsuario());
				
				//envia la comision de restel, para hoteldo cuando es 12% se realizaran mas operaciones
				data.setComisionAgencia(datosGenerales.getComisionRestel().intValue());
				hotelsResult = busqueda.searchHotels(data,progress);
				SearchVo search = new SearchVo(data);
				search.setIpLocal(beanUser.getIpLocal());
				search.setDestinoName(nombreDestino);
				search.setLatitude(markerSelect.getLatlng().getLat());
				search.setLongitude(markerSelect.getLatlng().getLng());
				search.setCuartosList(rooms);
				search.setPaisSelect("");
				
				session.setAttribute("SearchVo", search);
				double tiempo = chrono.getTimeInMillis()/1000d;
				
				logger.debug(beanUser.getUsuario()+"::"+"Tiempo total de busqueda:"+(tiempo)+" seg");
				
				//espera un 1.5 seg
				//System.out.println("Sleep");
//				if(tiempo > 30){
//					Thread.sleep(500);
//				}else if(tiempo > 20){
//					Thread.sleep(1400);
//				}else{
//					Thread.sleep(1600);
//				}
				
//				if(hoteles != null && !hoteles.isEmpty()){
//					session.setAttribute("hotelesList", hoteles);
//					
//					session.removeAttribute("FiltroPrecioMin");
//					session.removeAttribute("FiltroPrecioMax");
//					session.removeAttribute("currentPage");
//					//return "success-result";
//				}
				//return "success-result";
				
				//FacesContext.getCurrentInstance().getExternalContext().redirect("./resultBusqueda.jsf");
			
			
			}catch (MessageXMLException e){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "",  e.getXMLMessage());
				FacesContext.getCurrentInstance().addMessage(null,message);
				//return "";
			}catch (ParseException e){
				FacesContext context = FacesContext.getCurrentInstance();
		        context.addMessage("avisos", new FacesMessage(FacesMessage.SEVERITY_WARN, "", "Fecha invalida"));
		        
//		        FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Fecha invalida",  "");
//				FacesContext.getCurrentInstance().addMessage("avisos",message);
				
				logger.debug("Formato de fecha invalido fechaIni:"+fechaIni+" fechaFin:"+fechaFin);
				//return "inicio";
				//return "";
			}catch (Exception e) {
				e.printStackTrace();
				//return "inicio";
			}
	}
	
	public String actionValidateData(){
		return "";
	}
	
	public List<HotelMatch> getHoteles() {
		return hoteles;
	}
	
	public String seleccionarAction(){
		if(busqueda!=null){
			logger.debug("Busqueda :" +nombrePais+" - "+(ciudadTypeSelect!=null?ciudadTypeSelect.getNombre():""));
		}
		return "";
	}
	public String seleccionarActionMap(){
		if(beanUser!=null){
			logger.debug(beanUser.getUsuario()+"::"+"DestinoSelect:"+(markerSelect!=null?markerSelect.getTitle():""));
		}
		if(markerSelect!=null){
			centerGeoMap = markerSelect.getLatlng().getLat() + "," + markerSelect.getLatlng().getLng();
			addCircleMap(radioDistance);
		}
		return "";
	}
	
	public String ultimoPais = "";
	public Map<String, List<PaisInfo>> ultimaListaPaises = new HashMap<String, List<PaisInfo>>();
	
	public Collection<String> completePaises(String query) {
//        List<String> results = new ArrayList<String>();
		 if (query!= null)
			   query = query.toUpperCase();
        try {
        	List<PaisInfo> lista = null;
        	nombreCiudad = "";
        	ciudadTypeSelect = null;
        	if (ultimoPais.isEmpty() || !query.contains(ultimoPais) || ultimaListaPaises.isEmpty()){
        		ultimaListaPaises.clear();
        		lista = BusquedaCiudadPaisDao.searchPaises(query);
		    	Iterator<PaisInfo> paisIt = lista.iterator();
		    	while(paisIt.hasNext()){
		    		PaisInfo pais = paisIt.next();
		    		if (ultimaListaPaises.containsKey(pais.getDescrip())){
		    			ultimaListaPaises.get(pais.getDescrip()).add(pais);
		    		}else{
		    			List<PaisInfo> paisesInfo = new ArrayList<PaisInfo>();
		    			paisesInfo.add(pais);
		    			ultimaListaPaises.put(pais.getDescrip(), paisesInfo);
		    		}
		    	}
		    	ultimoPais = query;
		    	ultimaListaProvincias.clear();
		    	ultimaListaCiudades.clear();
        	}else{
        		Map<String, List<PaisInfo>> listaPaises = ultimaListaPaises;
        		ultimaListaPaises = new HashMap<String, List<PaisInfo>>();
        		Iterator<String> paisIt = listaPaises.keySet().iterator();
        		while(paisIt.hasNext()){
        			String nombrePais = paisIt.next();
        			if(nombrePais.contains(query))
        				ultimaListaPaises.put(nombrePais,listaPaises.get(nombrePais));
            	}
        	}
		} catch (Exception e) {
			e.printStackTrace();
		}
        return new ArrayList<String>(ultimaListaPaises.keySet());  
    }
	
	
	public String sendPromoAction(){
		try{
			if(!datosGenerales.sesionValida()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Se termino la session",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}
			if(promoSelect != null){
				
				HtsPromoHotelDao.updateClick(promoSelect.getCvePromo());
				
				Date checkin = promoSelect.getCheckIn();
				Date actual = new Date(System.currentTimeMillis());
				
				Date checkout = null;
				
				if(promoSelect.getIdTipoPromo() == 1){
					checkin = BasicFunctions.addDaysToDate(actual, promoSelect.getDiasCheckinPromo());
				}else if(checkin == null){
					checkin = BasicFunctions.addDaysToDate(actual, promoSelect.getDiasCheckinPromo());
				}
				
				if(checkin.before(actual)){
					
					Date checkin2 = BasicFunctions.addDaysToDate(actual, promoSelect.getDiasCheckinPromo());
					//if(checkin2.before(promoSelect.getCheckOut())){
						checkin = checkin2;
						int diasEstancia = 2;
						if(promoSelect.getIdTipoPromo() == 3){
							diasEstancia = promoSelect.getDiasEstancia();
						}
						checkout = BasicFunctions.addDaysToDate(checkin, diasEstancia);
						if(checkout.after(promoSelect.getCheckOut())){
							checkout = BasicFunctions.addDaysToDate(checkin, 1);
						}
						
//					}else{
//						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Promocion ya no esta disponible","");
//						FacesContext.getCurrentInstance().addMessage("avisosMsg",message);
//						return "";
//					}
					
				}else{
					checkout = BasicFunctions.addDaysToDate(checkin, 2);
				}
				
				if(HotelPlataformEnum.TYPE_HB.toInt() == promoSelect.getCvePlataforma()){
					
					SearchAvailabilityHotelHBeds searchHb = new SearchAvailabilityHotelHBeds();
					HotelDetailHotelBedsDao detail = new HotelDetailHotelBedsDao();
					
					boolean completo = false;
					
					for(int i=0; i < 3 ; i++){
						SearchVo search = new SearchVo();
						
						search.setCheckIn(checkin);
						search.setCheckOut(checkout);
						
						search.setBookIni(promoSelect.getCheckIn());
						search.setBookFin(promoSelect.getCheckOut());
						search.setIdHotel(promoSelect.getCveHotel());
						search.setDestino(promoSelect.getDestino());
						search.setPaisSelect(promoSelect.getCvePais());
						search.setIpCliente(beanUser.getIpRemote());
						
						List<InputRoom> rooms = new ArrayList<InputRoom>();
						InputRoom room = new InputRoom();
						room.setAdults(2);
						room.setChildren(0);
						room.setNumRooms(1);
						rooms.add(room);
						
						
						search.setCuartosList(rooms);
						
						List<HotelBean> hoteles = searchHb.search(search);
						if(hoteles!=null && !hoteles.isEmpty()){
							HotelBean hotel = hoteles.get(0);
							
		//					if(hotelDetail == null ){
		//						hotelDetail = detail.getDetails(hotelSelect,search);
		//						hotelSelect.setHotelDetail(hotelDetail);
		//						if(hotelDetail == null ){
		//							hotel.setDescripcion(hotelSelect.getDescripcionHotel());
		//							hotel.setImageURL(hotelSelect.getImageURL());
		//						}
		//					}
		//					if(hotelSelect.getDescripcionHotel() == null || hotelSelect.getDescripcionHotel().trim().isEmpty()){
		//						
		//						if(hotelDetail != null){
		//							hotelSelect.setDescripcionHotel(hotelDetail.getDescripcion());
		//							hotelSelect.setImageURL(hotelDetail.getImage());
		//						}
		//					}
							
							if(hotel.getHotelDetail() == null){
								HotelDetailBean hotelDetail = detail.obtenDetailSql(hotel.getIdHotel());
								hotel.setHotelDetail(hotelDetail);
							}
							
							CheckRateHotelBedsDao rateDao = new CheckRateHotelBedsDao();
							
							rateDao.searchChangeRate(search, hotel,true);
							
//							if(!rateDao.searchChangeRate(search, hotel,true)){
//								
//							}
							
		//					hotel.setHotelDetail(hotelDetail);
							HttpSession session = FacesContextUtils.getSession();
							session.setAttribute("hotelSelect", hotel);
							session.setAttribute("busquedaHotelBean", this);
							session.setAttribute("SearchVo", search);
							
							
							
							completo = true;
							break;
							
						}else{
							
							promoSelect.setDiasCheckinPromo(promoSelect.getDiasCheckinPromo()+10);
							Date checkin2 = BasicFunctions.addDaysToDate(actual, promoSelect.getDiasCheckinPromo());
							checkin = checkin2;
							checkout = BasicFunctions.addDaysToDate(checkin, 2);
//							if(checkout.after(promoSelect.getCheckOut())){
//								checkout = BasicFunctions.addDaysToDate(checkin, 1);
//							}
							logger.debug("Agregando dias en la busqueda de promocion +10 :"+checkin);
						}
					}
					
					if(completo){
						return "promoAction";
					}else{
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falló al obtener el hotel",  "Intente nuevamente");
						FacesContext.getCurrentInstance().addMessage("avisosMsg",message);
						return "";
					}
					
				}
				
				
				
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return "";
	}
	
	public String sendHotelTopAction(){
		try{
			if(!datosGenerales.sesionValida()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_FATAL, "Se termino la session",  "");
				// regresar a otra forma de pago
				FacesContext.getCurrentInstance().addMessage("avisos",message);
				return "";
			}
			if(hotelTopSelect != null){
				
				HtsHotelRecommendedDao.updateClick(hotelTopSelect.getId());
				
				Date actual = new Date(System.currentTimeMillis());
				
				
				
				Date checkin = BasicFunctions.getDatePlusDays(hotelTopSelect.getDiasCheckinPromo());
				
				Date checkout = BasicFunctions.addDaysToDate(checkin, hotelTopSelect.getDiasEstancia());
				
				if(HotelPlataformEnum.TYPE_HB.toInt() == hotelTopSelect.getCvePlataforma()){
					
					SearchAvailabilityHotelHBeds searchHb = new SearchAvailabilityHotelHBeds();
					HotelDetailHotelBedsDao detail = new HotelDetailHotelBedsDao();
					
					boolean completo = false;
					
					for(int i=0; i < 3 ; i++){
						SearchVo search = new SearchVo();
						
						search.setCheckIn(checkin);
						search.setCheckOut(checkout);
						
						search.setBookIni(actual);
						search.setBookFin(BasicFunctions.getDatePlusDays(365));
						search.setIdHotel(hotelTopSelect.getCveHotel());
						search.setDestino(hotelTopSelect.getDestino());
						search.setPaisSelect(hotelTopSelect.getCvePais());
						search.setIpCliente(beanUser.getIpRemote());
						
						List<InputRoom> rooms = new ArrayList<InputRoom>();
						InputRoom room = new InputRoom();
						room.setAdults(2);
						room.setChildren(0);
						room.setNumRooms(1);
						rooms.add(room);
						
						
						search.setCuartosList(rooms);
						
						List<HotelBean> hoteles = searchHb.search(search);
						if(hoteles!=null && !hoteles.isEmpty()){
							HotelBean hotel = hoteles.get(0);
							
		//					if(hotelDetail == null ){
		//						hotelDetail = detail.getDetails(hotelSelect,search);
		//						hotelSelect.setHotelDetail(hotelDetail);
		//						if(hotelDetail == null ){
		//							hotel.setDescripcion(hotelSelect.getDescripcionHotel());
		//							hotel.setImageURL(hotelSelect.getImageURL());
		//						}
		//					}
		//					if(hotelSelect.getDescripcionHotel() == null || hotelSelect.getDescripcionHotel().trim().isEmpty()){
		//						
		//						if(hotelDetail != null){
		//							hotelSelect.setDescripcionHotel(hotelDetail.getDescripcion());
		//							hotelSelect.setImageURL(hotelDetail.getImage());
		//						}
		//					}
							
							if(hotel.getHotelDetail() == null){
								HotelDetailBean hotelDetail = detail.obtenDetailSql(hotel.getIdHotel());
								hotel.setHotelDetail(hotelDetail);
							}
							
							CheckRateHotelBedsDao rateDao = new CheckRateHotelBedsDao();
							
							rateDao.searchChangeRate(search, hotel,true);
//							if(!rateDao.searchChangeRate(search, hotel,true)){
//								
//							}
							
		//					hotel.setHotelDetail(hotelDetail);
							HttpSession session = FacesContextUtils.getSession();
							session.setAttribute("hotelSelect", hotel);
							session.setAttribute("busquedaHotelBean", this);
							session.setAttribute("SearchVo", search);
							
							
							
							completo = true;
							break;
							
						}else{
							
							hotelTopSelect.setDiasCheckinPromo(hotelTopSelect.getDiasCheckinPromo()+10);
							Date checkin2 = BasicFunctions.addDaysToDate(actual, hotelTopSelect.getDiasCheckinPromo());
							checkin = checkin2;
							checkout = BasicFunctions.addDaysToDate(checkin, hotelTopSelect.getDiasEstancia());
//							if(checkout.after(promoSelect.getCheckOut())){
//								checkout = BasicFunctions.addDaysToDate(checkin, 1);
//							}
							logger.debug("Agregando dias en la busqueda de promocion +10 :"+checkin);
							
						}
					}
					
					if(completo){
						return "promoAction";
					}else{
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falló al obtener el hotel",  "Intente nuevamente");
						FacesContext.getCurrentInstance().addMessage("avisosMsg",message);
						return "";
					}
					
				}
				
				
				
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return "";
	}
	
	public String getThemeGroup(DestinoInfoWs theme) {
        return DestinoTypeEnum.toEnum(theme.getTipoDestino()).getName();
    }
	
	public String getThemeGroupMap(Marker theme) {
        return "Destino";
    }
	
//	public List<DestinoInfoWs> getResultsDestinos() {
//		return resultsDestinos;
//	}
//
//	public void setResultsDestinos(List<DestinoInfoWs> resultsDestinos) {
//		this.resultsDestinos = resultsDestinos;
//	}
//	
//	private ConvertDestinoType destinoConvert = new ConvertDestinoType();
//	
//	public ConvertDestinoType getDestinoConvert(){
//		
//		destinoConvert.setDatosSelect(resultsDestinos);
//		
//		return destinoConvert;
//	}
	
	private ConvertDestinoMap destinoConvertMap = new ConvertDestinoMap();
	
	public ConvertDestinoMap getDestinoConvertMap(){
		
		//System.out.println("getDestinoConvertMap:"+geoModel);
		if(geoModel != null){
			destinoConvertMap.setDatosSelect(geoModel.getMarkers());
		}
		
		return destinoConvertMap;
	}
	
	//Fin nuevo metodo de busqueda destinos


	private DestinoType ciudadTypeSelect;
	
	public void setCiudadType(DestinoType ciudad){
		ciudadTypeSelect = ciudad;
	}
	
	public DestinoType getCiudadType(){
		return ciudadTypeSelect;
	}
	
	private List<DestinoType> resultsDestinoType;
	
	
	public String ultimaCiudad = "";
//	public List<String> ultimaListaCiudades = new ArrayList<String>();
	public Map<String, List<DestinoInfo>> ultimaListaCiudades = new HashMap<String, List<DestinoInfo>>();
	
	public Map<String, List<DestinoInfo>> ultimaListaProvincias = new HashMap<String, List<DestinoInfo>>();
	
	public Collection<DestinoType> completeCiudadesPojo(String query) {
		if(resultsDestinoType == null){
			resultsDestinoType = new ArrayList<DestinoType>();
		}else{
			resultsDestinoType.clear();
		}
        
		 if (query!= null)
			   query = query.toUpperCase();
        try {
        	
        	boolean cambioQueryProb = false;
        	boolean cambioQueryCity = false;
        	
        	//bloque para recuperar provincias
        	if (ultimaCiudad.isEmpty() || !query.contains(ultimaCiudad) || ultimaListaProvincias.isEmpty()){
        		ultimaListaProvincias.clear();
        		List<DestinoInfo> lista = null;
        		
        		
        		List<PaisInfo> paisesElegidos = ultimaListaPaises.get(nombrePais);
        		List<Integer> idsPaisElegidos = new ArrayList<Integer>();
        		for (PaisInfo paisElegido : paisesElegidos)
        			idsPaisElegidos.add(paisElegido.getCatPaisPlatId());
        		lista = BusquedaCiudadPaisDao.searchProvincesByCountry(query, idsPaisElegidos.toArray(new Integer[]{}));
        		
        		Iterator<DestinoInfo> provinciaIt = lista.iterator();
            	while(provinciaIt.hasNext()){
            		DestinoInfo provincia = provinciaIt.next();
            		for (PaisInfo paisElegido : paisesElegidos){
            			if (paisElegido.getCatPaisPlatId() == provincia.getCatPaisPlatId()){
            				provincia.setPaisInfo(paisElegido);
            				break;
            			}
            		}
            		if (ultimaListaProvincias.containsKey(provincia.getDescrip())){
            			ultimaListaProvincias.get(provincia.getDescrip()).add(provincia);
		    		}else{
		    			if(provincia.getCatPlataformaId() != null){
			    			List<DestinoInfo> ciudadInfo = new ArrayList<DestinoInfo>();
		            		ciudadInfo.add(provincia);
		            		ultimaListaProvincias.put(provincia.getDescrip(), ciudadInfo);
		    			}
		    		}
            	}
            	cambioQueryProb = true;
        	}else{
        		Map<String, List<DestinoInfo>> listaProvincias = ultimaListaProvincias;
        		ultimaListaProvincias = new HashMap<String, List<DestinoInfo>>();
        		Iterator<String> cvePaisIt = listaProvincias.keySet().iterator();
        		while(cvePaisIt.hasNext()){
        			String nombreCiudad = cvePaisIt.next();
        			if(nombreCiudad.contains(query))
        				ultimaListaProvincias.put(nombreCiudad, listaProvincias.get(nombreCiudad));
            	}
        	}
        	//fin de bloque de provincias
        	
        	//Bloque para recuperar ciudades
        	if (ultimaCiudad.isEmpty() || !query.contains(ultimaCiudad) || ultimaListaCiudades.isEmpty()){
        		ultimaListaCiudades.clear();
        		List<DestinoInfo> lista = null;
        		
        		
        		List<PaisInfo> paisesElegidos = ultimaListaPaises.get(nombrePais);
        		List<Integer> idsPaisElegidos = new ArrayList<Integer>();
        		for (PaisInfo paisElegido : paisesElegidos)
        			idsPaisElegidos.add(paisElegido.getCatPaisPlatId());
        		lista = BusquedaCiudadPaisDao.searchCiudades(query, idsPaisElegidos.toArray(new Integer[]{}));
        		Iterator<DestinoInfo> ciudadIt = lista.iterator();
            	while(ciudadIt.hasNext()){
            		DestinoInfo ciudad = ciudadIt.next();
            		for (PaisInfo paisElegido : paisesElegidos){
            			if (paisElegido.getCatPaisPlatId() == ciudad.getCatPaisPlatId()){
            				ciudad.setPaisInfo(paisElegido);
            				break;
            			}
            		}
            		if (ultimaListaCiudades.containsKey(ciudad.getDescrip())){
            			ultimaListaCiudades.get(ciudad.getDescrip()).add(ciudad);
		    		}else{
		    			List<DestinoInfo> ciudadInfo = new ArrayList<DestinoInfo>();
	            		ciudadInfo.add(ciudad);
		    			ultimaListaCiudades.put(ciudad.getDescrip(), ciudadInfo);
		    		}
            	}
		    	cambioQueryCity = true;
        	}else{
        		Map<String, List<DestinoInfo>> listaCiudades = ultimaListaCiudades;
        		ultimaListaCiudades = new HashMap<String, List<DestinoInfo>>();
        		Iterator<String> cvePaisIt = listaCiudades.keySet().iterator();
        		while(cvePaisIt.hasNext()){
        			String nombreCiudad = cvePaisIt.next();
        			if(nombreCiudad.contains(query))
        				ultimaListaCiudades.put(nombreCiudad, listaCiudades.get(nombreCiudad));
            	}
        	}
        	//fin del bloque ciudades
        	
        	if(cambioQueryCity || cambioQueryProb){
        		ultimaCiudad = query;
        	}
        	
        	for(String key : ultimaListaProvincias.keySet()){
        		List<DestinoInfo> listaProv = ultimaListaProvincias.get(key);
        		DestinoType destinoType = new DestinoType();
        		destinoType.setNombre(key);
        		destinoType.setType("Provincia");
        		destinoType.setDestinos(listaProv);
        		destinoType.setCode(key+" Prov");
        		resultsDestinoType.add(destinoType);
        	}
        	
        	for(String key : ultimaListaCiudades.keySet()){
        		List<DestinoInfo> listaCiudad = ultimaListaCiudades.get(key);
        		DestinoType ciudadType = new DestinoType();
        		ciudadType.setNombre(key);
        		ciudadType.setType("Zona");
        		ciudadType.setDestinos(listaCiudad);
        		ciudadType.setCode(key+" City");
        		resultsDestinoType.add(ciudadType);
        	}
        	
        	
        	//results = new ArrayList<CiudadType>(ultimaListaCiudades.keySet());
        	if((!resultsDestinoType.isEmpty() && resultsDestinoType.size() < 10) || (!resultsDestinoType.isEmpty() && query.length() > 8 && resultsDestinoType.size() < 20)){
        		DestinoType ciudadType = new DestinoType();
        		ciudadType.setNombre("Todas las zonas");
        		ciudadType.setType("");
        		ciudadType.setCode("0");
        		for(DestinoType dest : resultsDestinoType){
        			if("Zona".equals(dest.getType())){
        				resultsDestinoType.add(ultimaListaProvincias.size(), ciudadType);
        				break;
        			}
        		}
        	}else if(resultsDestinoType.isEmpty()){
        		DestinoType ciudadType = new DestinoType();
        		ciudadType.setNombre("No hay destinos");
        		ciudadType.setType("");
        		ciudadType.setCode("-1");
        		resultsDestinoType.add(ciudadType);
        	}
		} catch (Exception e) {
			e.getCause();
			e.printStackTrace();
		}
        return resultsDestinoType;
    }
	
	public Collection<String> completeCiudades(String query) {
        List<String> results = new ArrayList<String>();
		 if (query!= null)
			   query = query.toUpperCase();
        try {
        	List<DestinoInfo> lista = null;
        	if (ultimaCiudad.isEmpty() || !query.contains(ultimaCiudad) || ultimaListaCiudades.isEmpty()){
        		ultimaListaCiudades.clear();
        		
        		
        		List<PaisInfo> paisesElegidos = ultimaListaPaises.get(nombrePais);
        		List<Integer> idsPaisElegidos = new ArrayList<Integer>();
        		for (PaisInfo paisElegido : paisesElegidos)
        			idsPaisElegidos.add(paisElegido.getCatPaisPlatId());
        		lista = BusquedaCiudadPaisDao.searchCiudades(query, idsPaisElegidos.toArray(new Integer[]{}));
        		Iterator<DestinoInfo> ciudadIt = lista.iterator();
            	while(ciudadIt.hasNext()){
            		DestinoInfo ciudad = ciudadIt.next();
            		for (PaisInfo paisElegido : paisesElegidos){
            			if (paisElegido.getCatPaisPlatId() == ciudad.getCatPaisPlatId()){
            				ciudad.setPaisInfo(paisElegido);
            				break;
            			}
            		}
            		if (ultimaListaCiudades.containsKey(ciudad.getDescrip())){
            			ultimaListaCiudades.get(ciudad.getDescrip()).add(ciudad);
		    		}else{
		    			List<DestinoInfo> ciudadInfo = new ArrayList<DestinoInfo>();
	            		ciudadInfo.add(ciudad);
		    			ultimaListaCiudades.put(ciudad.getDescrip(), ciudadInfo);
		    		}
            	}
		    	ultimaCiudad = query;
        	}else{
        		Map<String, List<DestinoInfo>> listaCiudades = ultimaListaCiudades;
        		ultimaListaCiudades = new HashMap<String, List<DestinoInfo>>();
        		Iterator<String> cvePaisIt = listaCiudades.keySet().iterator();
        		while(cvePaisIt.hasNext()){
        			String nombreCiudad = cvePaisIt.next();
        			if(nombreCiudad.contains(query))
        				ultimaListaCiudades.put(nombreCiudad, listaCiudades.get(nombreCiudad));	
            	}
        	}
        	
        	results = new ArrayList<String>(ultimaListaCiudades.keySet());
        	if((!results.isEmpty() && results.size() < 10) || (!results.isEmpty() && query.length() > 8 && results.size() < 20)){
        		results.add(0, "Todas las zonas");
        	}else if(results.isEmpty()){
        		results.add("No hay ciudades");
        	}
		} catch (Exception e) {
			e.getCause();
			e.printStackTrace();
		}
		
		
        return results;
    }
	
	
	 public List<String> complete(String query) {
	        List<String> results = new ArrayList<String>();   
	           
	        for (int i = 0; i < 10; i++) {   
	            results.add(query + i);   
	        }   
	           
	        return results;
	}  
	
//	public List<String> completeCiudades(String query) {
//        List<String> results = new ArrayList<String>();  
//        try {
//        	List<CiudadInfo> lista = CataCiudadPlatDao.searchCiudades(query, regionId);
//        	Iterator<CiudadInfo> ciudad = lista.iterator();
//        	while(ciudad.hasNext()){
//        		results.add(ciudad.next().getDescripcion());	
//        	}
//		} catch (DBDataAccessException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//          
//        return results;  
//    }

	public void setNumHabitaciones(Integer numHabitaciones) {
		this.numHabitaciones = numHabitaciones;
	}

	public Integer getNumHabitaciones() {
		return numHabitaciones;
	}
	
	public String getNombrePais() {
		return nombrePais;
	}

	public void setNombrePais(String nombrePais) {
		this.nombrePais = nombrePais;
	}

	public String getNombreCiudad() {
		return nombreCiudad;
	}

	public void setNombreCiudad(String nombreCiudad) {
		this.nombreCiudad = nombreCiudad;
	}

	public Map<String, SelectData> getDatosSelect() {
		return datosSelect;
	}
	
	public void setDatosSelect(Map<String, SelectData> datosSelect) {
		this.datosSelect = datosSelect;
	}
	
	public void setDatosSelectChild(Map<String, Integer> datosSelect) {
		this.datosSelectChild = datosSelect;
	}
	
	public Map<String, Integer> getDatosSelectChild() {
		return datosSelectChild;
	}
	
	public Map<String, Integer> getDatosSelectEdades() {
		return datosSelectEdades;
	}

	public void setDatosSelectEdades(Map<String, Integer> datosSelectEdades) {
		this.datosSelectEdades = datosSelectEdades;
	}

	public List<SelectData> getListAdultos() {
		return listAdultos;
	}

	public void setListAdultos(List<SelectData> listAdultos) {
		this.listAdultos = listAdultos;
	}

	public List<Integer> getListChild() {
		return listChild;
	}

	public void setListChild(List<Integer> listChild) {
		this.listChild = listChild;
	}

	public List<SelectData> getListEdad() {
		return listEdad;
	}

	public void setListEdad(List<SelectData> listEdad) {
		this.listEdad = listEdad;
	}
	
//	private SelectData adultoString;
//	
//	public SelectData getAdultosString(){
//		return adultoString;
//	}
//	
//	public void setAdultosString(SelectData adulto){
//		adultoString = adulto;
//	}
	
	public List<NationalityVo> getNationalities() {
		return nationalities;
	}

	public void setNationalities(List<NationalityVo> nationalities) {
		this.nationalities = nationalities;
	}

	public void actualizaPasajeros(){
		//System.out.println("");
	}
	
	public void setAdultos1(SelectData itemAdult) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		listAdultos.get(0).setValor(itemAdult.getValor());
		//System.out.println("");
	}
	
	public SelectData getAdultos1() {
		SelectData data = listAdultos.get(0);
		return datosSelect.get(data.getValor());
		//return ;
	}
	
	public void setAdultos2(SelectData itemAdult) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		listAdultos.get(1).setValor(itemAdult.getValor());
		//System.out.println("");
	}
	
	public SelectData getAdultos2() {
		SelectData data = listAdultos.get(1);
		return datosSelect.get(data.getValor());
	}
	
	public void setAdultos3(SelectData itemAdult) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		listAdultos.get(2).setValor(itemAdult.getValor());
		//System.out.println("");
	}
	
	public SelectData getAdultos3() {
		SelectData data = listAdultos.get(2);
		return datosSelect.get(data.getValor());
	}
	
	public void setAdultos4(SelectData itemAdult) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		listAdultos.get(3).setValor(itemAdult.getValor());
		//System.out.println("");
	}
	
	public SelectData getAdultos4() {
		SelectData data = listAdultos.get(3);
		return datosSelect.get(data.getValor());
	}
	
	public void setAdultos5(SelectData itemAdult) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		listAdultos.get(4).setValor(itemAdult.getValor());
		//System.out.println("");
	}
	
	public SelectData getAdultos5() {
		SelectData data = listAdultos.get(4);
		return datosSelect.get(data.getValor());
	}
	
	public void setChild1(Integer item) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		listChild.remove(0);
		listChild.add(0, item);
		//System.out.println("");
	}
	
	public Integer getChild1() {
		return  listChild.get(0);
		//return ;
	}
	
	public void setChild2(Integer item) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		//listChild.get(1).setValor(itemAdult.getValor());
		//System.out.println("");
		listChild.remove(1);
		listChild.add(1, item);
	}
	
	public Integer getChild2() {
//		SelectData data = listChild.get(1);
//		return datosSelectChild.get(data.getValor());
		return  listChild.get(1);
	}
	
	public void setChild3(Integer item) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		//listChild.get(2).setValor(itemAdult.getValor());
		//System.out.println("");
		listChild.remove(2);
		listChild.add(2, item);
	}
	
	public Integer getChild3() {
//		SelectData data = listChild.get(2);
//		return datosSelectChild.get(data.getValor());
		return listChild.get(2);
	}
	
	public void setChild4(Integer item) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		//listChild.get(3).setValor(itemAdult.getValor());
		//System.out.println("");
		listChild.remove(3);
		listChild.add(3, item);
	}
	
	public Integer getChild4() {
		return  listChild.get(3);
	}
	
	public void setChild5(Integer item) {
		//listAdultos.get(Integer.parseInt(itemAdult.getIndex())).setValor(itemAdult.getValor());
		//listChild.get(3).setValor(itemAdult.getValor());
		//System.out.println("");
		listChild.remove(4);
		listChild.add(4, item);
	}
	
	public Integer getChild5() {
		return  listChild.get(4);
	}
	
	public void actualizaSelectEdades(){
		
	}
	
	public Integer getEdad11() {
		return edades[0][0];
		//return edad11;
	}

	public void setEdad11(Integer edad11) {
		edades[0][0] = edad11;
	}

	public Integer getEdad12() {
		return edades[0][1];
	}

	public void setEdad12(Integer edad12) {
		edades[0][1] = edad12;
	}

	public Integer getEdad13() {
		return edades[0][2];
	}

	public void setEdad13(Integer edad13) {
		edades[0][2] = edad13;
	}

	public Integer getEdad14() {
		return edades[0][3];
	}

	public void setEdad14(Integer edad14) {
		this.edades[0][3] = edad14;
	}

	public Integer getEdad21() {
		return edades[1][0];
	}

	public void setEdad21(Integer edad21) {
		this.edades[1][0] = edad21;
	}

	public Integer getEdad22() {
		return edades[1][1];
	}

	public void setEdad22(Integer edad22) {
		this.edades[1][1] = edad22;
	}

	public Integer getEdad23() {
		return edades[1][2];
	}

	public void setEdad23(Integer edad23) {
		this.edades[1][2] = edad23;
	}

	public Integer getEdad24() {
		return edades[1][3];
	}

	public void setEdad24(Integer edad24) {
		this.edades[1][3] = edad24;
	}

	public Integer getEdad31() {
		return edades[2][0];
	}

	public void setEdad31(Integer edad31) {
		this.edades[2][0] = edad31;
	}

	public Integer getEdad32() {
		return edades[2][1];
	}

	public void setEdad32(Integer edad32) {
		this.edades[2][1] = edad32;
	}

	public Integer getEdad33() {
		return edades[2][2];
	}

	public void setEdad33(Integer edad33) {
		this.edades[2][2] = edad33;
	}

	public Integer getEdad34() {
		return edades[2][3];
	}

	public void setEdad34(Integer edad34) {
		this.edades[2][3] = edad34;
	}

	
	public Integer getEdad41() {
		return edades[3][0];
	}

	public void setEdad41(Integer edad41) {
		this.edades[3][0] = edad41;
	}

	public Integer getEdad42() {
		return edades[3][1];
	}

	public void setEdad42(Integer edad42) {
		this.edades[3][1] = edad42;
	}

	public Integer getEdad43() {
		return edades[3][2];
	}

	public void setEdad43(Integer edad43) {
		this.edades[3][2] = edad43;
	}

	public Integer getEdad44() {
		return edades[3][3];
	}

	public void setEdad44(Integer edad44) {
		this.edades[3][3] = edad44;
	}
	
	public Integer getEdad51() {
		return edades[4][0];
	}

	public void setEdad51(Integer edad51) {
		this.edades[4][0] = edad51;
	}

	public Integer getEdad52() {
		return edades[4][1];
	}

	public void setEdad52(Integer edad52) {
		this.edades[4][1] = edad52;
	}

	public Integer getEdad53() {
		return edades[4][2];
	}

	public void setEdad53(Integer edad53) {
		this.edades[4][2] = edad53;
	}

	public Integer getEdad54() {
		return edades[4][3];
	}

	public void setEdad54(Integer edad54) {
		this.edades[4][3] = edad54;
	}


	public Converter getConvertSelect(){
		ConvertData conv = new ConvertData();
		
		conv.setDatosSelect(datosSelect);
		
		return conv;
	}
	
	public Converter getNatConvert() {
		NationalityConvert conv = new NationalityConvert();
		conv.setResulNat(nationalities);
		
		return conv;
	}
	
	private ConvertCiudadType ciudadConvert = new ConvertCiudadType();
	
	public ConvertCiudadType getConvertCiudad(){
		
		ciudadConvert.setDatosSelect(resultsDestinoType);
		
		return ciudadConvert;
	}
	
	
	public String newSession(){
		
		limipiaDatos();
		
		HttpSession session = FacesContextUtils.getSession();
		DatosGeneralesManaged form = (DatosGeneralesManaged)session.getAttribute("datosGenerales");
		
		if(form!=null){
			form.cleanSesionSearch();
		}
		
		
		return "nueva-busqueda";
		
	}
	
	public void limipiaDatos(){
		nombrePais = null;
		nombreCiudad = null;
		nombreDestinoMapa = null;
		fechaFin = null;
		fechaIni = null;
		ciudadTypeSelect = null;
		numHabitaciones = 1;
		//destinoSelect = null;
		markerSelect = null;
		hoteles = null;
		
		nombrePais = "";	
		nombreCiudad = "";
		
		String distStr = VariablesApp.getParameterInmediate("DISTANCIA_BUSQUEDA_DEFAULT");
		Integer distancia = distStr != null ? Integer.parseInt(distStr) : 9;
		
		radioDistance = distancia;
		//centerGeoMap = "-71.18066715300516, 3.328857421875";
		//centerGeoMap = "-75.09513010041601, -22.763671875";
		centerGeoMap = "0.761858, -6.566383";
		
		for(int i = 0; i < listChild.size();i++){
			listChild.remove(i);
			listChild.add(i,0);
		}
		
		geoModel = new DefaultMapModel();
	}
	
	public void clickPrice(){
		try{
			//System.out.println("Entrando price travel:"+beanUser.getUsua());
			logger.debug("Entrando price travel:"+beanUser.getUsuario());
			
			DatosGeneralesManaged form = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
			
			form.getCurrentSession().setDetail("price");
			int tiempoInactividad = 30*60;
			FacesContextUtils.getSession().setMaxInactiveInterval(tiempoInactividad);
			logger.debug("Modificando el tiempo de Inactividad "+tiempoInactividad);
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void clickCityExpress(){
		try{
			//System.out.println("Entrando city express:"+beanUser.getUsua());
			logger.debug("Entrando city express:"+beanUser.getUsuario());
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public String optionTopDetailSelect(int index){
		if(hotelTopSelect != null){
			if(index == hotelTopSelect.getViewSelect()){
				hotelTopSelect.setViewSelect(0);
			}else{
				hotelTopSelect.setViewSelect(index);
			}
			
			if(hotelTopSelect.getHotelDetail()==null){
				getDetallesHotel(hotelTopSelect);
			}
		}
		
		return "";
		
	}
	
	public String optionPromoDetailSelect(int index){
		if(promoSelect != null){
			if(index == promoSelect.getViewSelect()){
				promoSelect.setViewSelect(0);
			}else{
				promoSelect.setViewSelect(index);
			}
			
			if(promoSelect.getHotelDetail()==null){
				getDetallesHotel(promoSelect);
			}
		}
		
		return "";
		
	}
	
	private void getDetallesHotel(HotelDetailView hotel){
		
		try{
			HotelDetailBean hotelDetail = hotel.getHotelDetail();
			
			if(HotelPlataformEnum.TYPE_HB.toInt() == hotel.getCvePlataforma()){
				
				HotelDetailHbedsDao detail = new HotelDetailHbedsDao();
				
				if(hotelDetail == null ){
					hotelDetail = detail.getDetails(hotel.getCveHotel(), hotel.getCvePlataforma());
					
					hotel.setHotelDetail(hotelDetail);
					hotel.setUrlTripAdv("https://www.tripadvisor.com/WidgetEmbed-cdspropertydetail?display=true&partnerId=6CA95E2409844D6183003CEFCDDC2BDE&lang=es&locationId="+hotel.getCveHotel());
				}
			}
			
		}catch (Exception e) {
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falló al obtener detalles",  "Intente nuevamente");
			FacesContext.getCurrentInstance().addMessage(null,message);
			e.printStackTrace();
		}
	}

	public String getNombreDestinoMapa() {
		return nombreDestinoMapa;
	}

	public void setNombreDestinoMapa(String nombreDestinoMapa) {
		this.nombreDestinoMapa = nombreDestinoMapa;
	}

	public int getSelectIdRow() {
		return selectIdRow;
	}

	public void setSelectIdRow(int selectIdRow) {
		this.selectIdRow = selectIdRow;
	}

	public boolean isLimiteGeo() {
		return limiteGeo;
	}

	public void setLimiteGeo(boolean limiteGeo) {
		this.limiteGeo = limiteGeo;
	}

	public List<HtsPromoHotelVo> getPromosFila1() {
		return promosFila1;
	}

	public void setPromosFila1(List<HtsPromoHotelVo> promosFila1) {
		this.promosFila1 = promosFila1;
	}

	public HtsPromoHotelVo getPromoSelect() {
		return promoSelect;
	}

	public void setPromoSelect(HtsPromoHotelVo promoSelect) {
		this.promoSelect = promoSelect;
	}

	public List<HtsPromoHotelVo> getPromosFila2() {
		return promosFila2;
	}

	public void setPromosFila2(List<HtsPromoHotelVo> promosFila2) {
		this.promosFila2 = promosFila2;
	}

	public List<HtsPromoHotelVo> getPromosFila3() {
		return promosFila3;
	}

	public void setPromosFila3(List<HtsPromoHotelVo> promosFila3) {
		this.promosFila3 = promosFila3;
	}

	public boolean isShowTopRecommended() {
		return showTopRecommended;
	}

	public void setShowTopRecommended(boolean showTopRecommended) {
		this.showTopRecommended = showTopRecommended;
	}

	public boolean isShowPromos() {
		return showPromos;
	}

	public void setShowPromos(boolean showPromos) {
		this.showPromos = showPromos;
	}

	public List<HtsHotelRecommendedVo> getHotelesTop() {
		return hotelesTop;
	}

	public void setHotelesTop(List<HtsHotelRecommendedVo> hotelesTop) {
		this.hotelesTop = hotelesTop;
	}

	public HtsHotelRecommendedVo getHotelTopSelect() {
		return hotelTopSelect;
	}

	public void setHotelTopSelect(HtsHotelRecommendedVo hotelTopSelect) {
		this.hotelTopSelect = hotelTopSelect;
	}

	public int getSelectIdTopRow() {
		return selectIdTopRow;
	}

	public void setSelectIdTopRow(int selectIdTopRow) {
		this.selectIdTopRow = selectIdTopRow;
	}

	public Integer getProgress() {
		if(progress == null) {
			return 0;
		}
		else if(chrono!=null) {
			//System.out.println("Consulta:"+chrono.getTimeInMillis()/1000d);
			if(progress.isFinBusqueda()){
//				if(progress.getChrono() < 90){
//					progress.setChrono(90);
//				}else{
					progress.setChrono(100);
				//}
			}else{
				long tiempo = Math.round((100d/35)*(chrono.getTimeInMillis()/1000));
				progress.setChrono(Integer.parseInt(tiempo+""));
			}
			//progress.setChrono(progress.getChrono()+2); 
			if(progress.getChrono() > 100){
				progress.setChrono(100);
			}
			//System.out.println(progress);
		}
		
		//progress = (int)(Math.random() * 35);
		return progress.getChrono();
	}

	public void setProgress(Integer progress) {
		//this.progress = progress;
	}
	
	public UsuarioSesion getBeanUser() { 
		return beanUser; 
	}
	
	public NationalityVo getNationality() {
		return nationality;
	}

	public void setNationality(NationalityVo nationality) {
		this.nationality = nationality;
	}

	public boolean isMapIni() {
		return mapIni;
	}

	public void setMapIni(boolean mapIni) {
		this.mapIni = mapIni;
	}

}

class SelectData implements Converter , Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String value;
	private String index;
	private Map<String,SelectData> datosSelect;
	private List<SelectData> listAdultos;
	
	
	public SelectData(String value, String index){
		this.value = value;
		this.index = index;
	}
	
	public Map<String, SelectData> getDatosSelect() {
		return datosSelect;
	}
	
	public void setDatosSelect(Map<String, SelectData> datosSelect) {
		this.datosSelect = datosSelect;
	}

	public List<SelectData> getListAdultos() {
		return listAdultos;
	}

	public void setListAdultos(List<SelectData> listAdultos) {
		this.listAdultos = listAdultos;
	}
	
	
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		
		//component.
		SelectData data = datosSelect.get(value);
		listAdultos.get(Integer.parseInt(index)).setValor(value);

		//return listAdultos.get(Integer.parseInt(index));
		return data;
	}

	public String getAsString(FacesContext context, UIComponent component, Object value) {

		return ((SelectData)value).getValor();
	}

	public String getValor() {
		return value;
	}

	public void setValor(String value) {
		this.value = value;
	}
	
	public String getIndex() {
		return index;
	}

	public void setIndex(String index) {
		this.index = index;
	}
	
	public String toString(){
		return "index:"+index+" valor:"+value;
	}

}

class ConvertData implements Converter {
	
	private Map<String,SelectData> datosSelect;
	
	
	
	public Map<String, SelectData> getDatosSelect() {
		return datosSelect;
	}
	
	public void setDatosSelect(Map<String, SelectData> datosSelect) {
		this.datosSelect = datosSelect;
	}

	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		
		//component.
		SelectData data = datosSelect.get(value);

		return data;
	}

	public String getAsString(FacesContext context, UIComponent component, Object value) {

		return ((SelectData)value).getValor();
	}
	
}

class ConvertCiudadType implements Converter, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<DestinoType> resultsCiudadesType;
	
	
	
	public List<DestinoType> getDatosSelect() {
		return resultsCiudadesType;
	}
	
	public void setDatosSelect(List<DestinoType> datosSelect) {
		this.resultsCiudadesType = datosSelect;
	}

	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		
		for(DestinoType ciudad :resultsCiudadesType){
			if(value.equals(ciudad.getCode())){
				return ciudad;
			}
		}

		return null;
	}
	public String getAsString(FacesContext context, UIComponent component, Object value) {

		return ((DestinoType)value).getCode();
	}
}

class ConvertDestinoMap implements Converter, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<Marker> resultsDestinos;
	
	
	
	public List<Marker> getDatosSelect() {
		return resultsDestinos;
	}
	
	public void setDatosSelect(List<Marker> datosSelect) {
		this.resultsDestinos = datosSelect;
	}

	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		
		//System.out.println("ConvertDestinoMap.getAsObject:"+value);
		
		for(Marker destino :resultsDestinos){
			//System.out.println("ConvertDestinoMap.getAsObject.destino:"+destino.getTitle());
			if(value.equals(destino.getId())){
				//System.out.println("ConvertDestinoMap.getAsObject.encontrado:"+destino.getTitle());
				return destino;
			}
		}

		return null;
	}
	public String getAsString(FacesContext context, UIComponent component, Object value) {

		
		Marker destino =  (Marker)value;
		//System.out.println("ConvertDestinoMap.getAsString:"+destino.getTitle());
		return destino.getId();
	}
}

class ConvertDestinoType implements Converter, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<DestinoInfoWs> resultsDestinos;
	
	
	
	public List<DestinoInfoWs> getDatosSelect() {
		return resultsDestinos;
	}
	
	public void setDatosSelect(List<DestinoInfoWs> datosSelect) {
		this.resultsDestinos = datosSelect;
	}

	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		
		for(DestinoInfoWs destino :resultsDestinos){
			if(value.equals(destino.getDestinoId()+""+destino.getCvePais())){
				return destino;
			}
		}

		return null;
	}
	public String getAsString(FacesContext context, UIComponent component, Object value) {

		DestinoInfoWs destino =  (DestinoInfoWs)value;
		return destino.getDestinoId()+""+destino.getCvePais();
	}
}

class NationalityConvert implements Converter, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<NationalityVo> resulNat;
	
	public List<NationalityVo> getResulNat() {
		return resulNat;
	}

	public void setResulNat(List<NationalityVo> resulNat) {
		this.resulNat = resulNat;
	}

	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String cve) {
		// TODO Auto-generated method stub
		for(NationalityVo pais :resulNat){
			if(cve.equals(pais.getCVE())){
				return pais;
			}
		}

		return null;
	}

	@Override
	 public String getAsString(FacesContext facesContext, UIComponent uiComponent, Object nat) {
        return ((NationalityVo)nat).getCVE();
		//return (String)nat;
    }
}