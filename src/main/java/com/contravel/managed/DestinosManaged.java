package com.contravel.managed;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import org.apache.log4j.Logger;
import org.primefaces.event.map.MarkerDragEvent;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.db.daos.HconDestinosGeoDao;
import com.contravel.db.daos.HconDestinosGeoVo;
import com.contravel.db.daos.TblPaisesContravelDao;
import com.contravel.db.daos.TblPaisesContravelVo;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.service.BusquedaService;
import com.geo.data.DestinoGeo;

public class DestinosManaged implements Serializable {
	private static final long serialVersionUID = 1L;
	
	private static final Logger logger = Logger.getLogger( DestinosManaged.class);
	
	private MapModel geoModel;
	
	private String centerGeoMap = "19.433145,-99.133729";
	
	public static BusquedaService busqueda;
	
	public String destino;
	
	private String title;
	
	private double lat;
	
	private double lng;
	
	private Marker markerSelect;
	
	private List<Marker> markerListNew;
	
	private List<TblPaisesContravelVo> paises;
	
	private List<String> paisesCustomStr;
	
	private TblPaisesContravelVo paisSelect;
	
	private UsuarioSesion usuario;
	
	private ConvertPaisType paisConvert = new ConvertPaisType();
	
	private List<HconDestinosGeoVo> listaGeoCustom;
	
	private HconDestinosGeoVo destinoSelectCustom;
	
	private String paisCve;
	
	public DestinosManaged(){
		
		geoModel = new DefaultMapModel();
		LatLng coord4 = new LatLng(36.885233, 30.702323);
		geoModel.addOverlay(new Marker(coord4, "Kaleici"));
		markerListNew = new ArrayList<Marker>();
		
		usuario = (UsuarioSesion)FacesContextUtils.getSession().getAttribute("usuarioSesionForm");
		
		listaGeoCustom = new ArrayList<HconDestinosGeoVo>();
		paisesCustomStr = new ArrayList<String>();
		try {
			paises = TblPaisesContravelDao.searchAll();
			paisConvert.setDatosSelect(paises);
			for(TblPaisesContravelVo pais:paises){
				paisesCustomStr.add(pais.getCve());
			}
			
		} catch (DBDataAccessException e) {
			e.printStackTrace();
		}
		
	}
	
    public void completeDestinosWsGeo() {
		
		try {
				List<DestinoGeo> destinos = busqueda.searchDestinos(destino);
				//GenericResponse response = geoService.getDestino(query);
				List<Marker> markers = new ArrayList<Marker>();
				
				if(destinos != null && !destinos.isEmpty()){
					
					for(DestinoGeo res : destinos){
						LatLng latLon = new LatLng(res.getLatitud(), res.getLongitud());
						
						Marker marker = new Marker(latLon,res.getNombreLugar(), null, "http://maps.google.com/mapfiles/ms/micons/orange-dot.png");
						marker.setData(res.getCvePais());
						marker.setDraggable(true);
						
						markers.add(marker);
					}

					List<Marker> list = new ArrayList<Marker>();
					
					if (markers != null && !markers.isEmpty()) {
			        	geoModel.getMarkers().clear();
			        	//markerSelect = null;
			            LatLng center = markers.get(0).getLatlng();
			            centerGeoMap = center.getLat() + "," + center.getLng();
			             
			            for (int i = 0; i < markers.size(); i++) {
			            	Marker marker = markers.get(i);
			                geoModel.addOverlay(marker);
			                list.add(marker);
			                if(i >= 4) break;
			            }
			        }
					
					//return list;
				}
		}catch(Exception e){
			e.getCause();
			e.printStackTrace();
		}
		
		//return null;
	}
    
    
    
    public void onMarkerDrag(MarkerDragEvent event) {
    	markerSelect = event.getMarker();
    	centerGeoMap = markerSelect.getLatlng().getLat() + "," + markerSelect.getLatlng().getLng();
    }
    
    public Marker getMarkerSelect() {
        return markerSelect;
    }
    
    public void addMarker(){
    	Marker marker = new Marker(new LatLng(lat, lng), title);
    	marker.setDraggable(true);
    	marker.setData(paisSelect);
    	geoModel.addOverlay(marker);
    	
    	markerListNew.add(marker);
    	
    	FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Agregado", "Lat:" + lat + ", Lng:" + lng));
    }
    
    public void guardar(){
    	try{
    		
    		for(Marker marker : markerListNew){
    		
	    		HconDestinosGeoVo destino = new HconDestinosGeoVo();
	    		TblPaisesContravelVo pais = (TblPaisesContravelVo )marker.getData();
	    		destino.setCatPaisId(pais.getPaisId());
	    		destino.setPais(pais.getDescripcion());
	    		destino.setEstatus("AC");
	    		destino.setNombre(marker.getTitle());
	    		destino.setUsuario(usuario.getUsuario());
	    		destino.setLatitud(marker.getLatlng().getLat()+"");
	    		destino.setLongitud(marker.getLatlng().getLng()+"");
	    		
	    		
	    		if(HconDestinosGeoDao.insertRecord(destino)){
	    			markerListNew = new ArrayList<Marker>();
	    		}
    		}
    	}catch(Exception e){
    		e.printStackTrace();
    	}
    }
    
    
    public void searchListaCustom(){
    	
    	try {
    		
			listaGeoCustom = HconDestinosGeoDao.searchAllByPlataforma(paisCve);
			
		} catch (DBDataAccessException e) {
			e.printStackTrace();
		}
    }
    
    public void verEnMapa(){
    	
    	Marker marker = new Marker(new LatLng(Double.parseDouble(destinoSelectCustom.getLatitud()),Double.parseDouble(destinoSelectCustom.getLongitud())), destinoSelectCustom.getNombre());
    	marker.setDraggable(true);
    	//marker.setData();
    	geoModel.getMarkers().clear();
    	geoModel.addOverlay(marker);
    	centerGeoMap = destinoSelectCustom.getLatitud()+","+destinoSelectCustom.getLongitud();
    }
    
    public void verTodosDestinos(){
    	
    	try {
    		
			listaGeoCustom = HconDestinosGeoDao.searchAllByPlataforma(paisCve);
			
			List<Marker> markers = new ArrayList<Marker>();
			
			if(listaGeoCustom != null && !listaGeoCustom.isEmpty()){
				
				for(HconDestinosGeoVo res : listaGeoCustom){
					LatLng latLon = new LatLng(Double.parseDouble(res.getLatitud()), Double.parseDouble(res.getLongitud()));
					
					Marker marker = new Marker(latLon,res.getNombre());
					for(TblPaisesContravelVo pais:paises){
						if(pais.getPaisId().equals(res.getCatPaisId())){
							marker.setData(pais);
							break;
						}
					}
					//marker.setDraggable(true);
					
					markers.add(marker);
				}

				List<Marker> list = new ArrayList<Marker>();
				
				if (markers != null && !markers.isEmpty()) {
		        	geoModel.getMarkers().clear();
		        	//markerSelect = null;
		            LatLng center = markers.get(0).getLatlng();
		            centerGeoMap = center.getLat() + "," + center.getLng();
		             
		            for (int i = 0; i < markers.size(); i++) {
		            	Marker marker = markers.get(i);
		                geoModel.addOverlay(marker);
		                list.add(marker);
		                if(i >= 4) break;
		            }
		        }
				
				//return list;
			}
			
		} catch (DBDataAccessException e) {
			e.printStackTrace();
		}
    }
    
    public void deleteCustom(){
    	try {
    		
			if( HconDestinosGeoDao.delete(destinoSelectCustom.getIdDestinoGeo()) > 0){
				for(HconDestinosGeoVo geo : listaGeoCustom){
					if(geo.equals(destinoSelectCustom)){
						listaGeoCustom.remove(geo);
						System.out.println("Removiendo item");
						break;
					}
				}
				FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_INFO, "Registro Borrado", ""));
			}
			
		} catch (DBDataAccessException e) {
			e.printStackTrace();
		}
    }

	public MapModel getGeoModel() {
		return geoModel;
	}

	public void setGeoModel(MapModel geoModel) {
		this.geoModel = geoModel;
	}

	public String getCenterGeoMap() {
		return centerGeoMap;
	}

	public void setCenterGeoMap(String centerGeoMap) {
		this.centerGeoMap = centerGeoMap;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public double getLat() {
		return lat;
	}

	public void setLat(double lat) {
		this.lat = lat;
	}

	public double getLng() {
		return lng;
	}

	public void setLng(double lng) {
		this.lng = lng;
	}

	public List<TblPaisesContravelVo> getPaises() {
		return paises;
	}

	public void setPaises(List<TblPaisesContravelVo> paises) {
		this.paises = paises;
	}

	public TblPaisesContravelVo getPaisSelect() {
		return paisSelect;
	}

	public void setPaisSelect(TblPaisesContravelVo paisSelect) {
		this.paisSelect = paisSelect;
	}

	public List<Marker> getMarkerListNew() {
		return markerListNew;
	}

	public void setMarkerListNew(List<Marker> markerListNew) {
		this.markerListNew = markerListNew;
	}
	
	public ConvertPaisType getPaisConvert(){
		
		//System.out.println("getDestinoConvertMap:"+geoModel);
//		if(paisConvert != null){
//			
//			paisConvert.setDatosSelect(geoModel.getMarkers());
//		}
		
		return paisConvert;
	}

	public List<HconDestinosGeoVo> getListaGeoCustom() {
		return listaGeoCustom;
	}

	public void setListaGeoCustom(List<HconDestinosGeoVo> listaGeoCustom) {
		this.listaGeoCustom = listaGeoCustom;
	}

	public String getPaisCve() {
		return paisCve;
	}

	public void setPaisCve(String paisCve) {
		this.paisCve = paisCve;
	}

	public HconDestinosGeoVo getDestinoSelectCustom() {
		return destinoSelectCustom;
	}

	public void setDestinoSelectCustom(HconDestinosGeoVo destinoSelectCustom) {
		this.destinoSelectCustom = destinoSelectCustom;
	}

	public List<String> getPaisesCustomStr() {
		return paisesCustomStr;
	}

	public void setPaisesCustomStr(List<String> paisesCustomStr) {
		this.paisesCustomStr = paisesCustomStr;
	}
		
}

class ConvertPaisType implements Converter, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<TblPaisesContravelVo> paises;
	
	public List<TblPaisesContravelVo> getDatosSelect() {
		return paises;
	}
	
	public void setDatosSelect(List<TblPaisesContravelVo> datosSelect) {
		this.paises = datosSelect;
	}

	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		
		for(TblPaisesContravelVo pais :paises){
			if(value.equals(pais.getDescripcion())){
				return pais;
			}
		}

		return null;
	}
	
	public String getAsString(FacesContext context, UIComponent component, Object value) {

		return ((TblPaisesContravelVo)value).getDescripcion();
	}
	
}
