package com.contravel.managed;

import java.io.Serializable;

import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.servlet.http.HttpSession;

import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.iris.VerificaCredito;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.service.dao.hbeds.CheckRateHotelBedsDao;

public class DetallesHotelHb implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private HotelBean hotelSelect;
	
	private UsuarioSesion usuario;
	
	private String sessionUsuario;
	
	private SearchVo search;
	
	private HotelDetailBean hotelDetail;
	
	public DetallesHotelHb() {
		HttpSession session = FacesContextUtils.getSession();
		
		Object usu = session.getAttribute("usuarioSesionForm");
		if(usu != null){
			usuario = (UsuarioSesion)usu;
		}
		
		Object hotel = session.getAttribute("hotelSelect");
		
		if(hotel != null){
			hotelSelect = (HotelBean)hotel;
			hotelDetail = hotelSelect.getHotelDetail();

		}
		
		if(session.getAttribute("SearchVo") != null){
			search = (SearchVo)session.getAttribute("SearchVo");
		}
		
	}
	
	public String seleccionarAction(){
		return "detallesHotel";
	}
	
	
	
	public String regresar(){
		
		return "regresar-lista";
		
		
	}

	public HotelBean getHotelSelect() {
		return hotelSelect;
		//return hotelSelect;
	}
	
	public HotelDetailBean getHotelDetail() {
		return hotelDetail;
		//return hotelSelect;
	}
	
	public void setHotelSelect(HotelBean hotelSelect) {
		this.hotelSelect = hotelSelect;
	}

	public void actualizaPrecioAction(){
		
		//Limpia el valor de la lista de huespedes, en caso de que se elegir un regimen distinto cuando se regresa de la pantalla de huespedes
		Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();
		for(RoomTypeBean r : roomMap.values()){
			for(RoomBean room : r.getRoomsSelected()){
				room.setHuespedes(null);
			}
		}
		hotelSelect.actualizaPrecioTotal();
	}
	
	public void actualizaCantidadCuartos(ValueChangeEvent event){
		
		UIComponent comp = event.getComponent();
		String clientId = comp.getClientId(FacesContext.getCurrentInstance());
		Integer oldValue = (Integer)event.getOldValue();
		Integer newValue = (Integer)event.getNewValue();
		
		String[] IDs = clientId.split(":");
		Integer tipoCuartoId = Integer.parseInt(IDs[2]);
		Integer comboId = Integer.parseInt(IDs[4]);
//		detallesForm:tableDesc:0:roomDesc:2:cantCuartos
		
		
		Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();

		if(roomMap!=null){
			int i = 0;
			for(RoomTypeBean r : roomMap.values()){
				
				if(tipoCuartoId == i){
				
					Integer maxSelect = r.getCantidadMax();
					
//					List<RoomBean> listRoomAux = new ArrayList<RoomBean>(r.getRooms());
//					
//					int diferencia = oldValue - newValue;
					
//					for(RoomBean room:listRoomAux){
//						
//						int cantidad = room.getCantidad();
//						
//					}
					
					List<RoomBean> rooms = r.getRooms();
					
					for(int j=0 ;j<rooms.size();j++){
						if(j == comboId){
							RoomBean roomSelect = r.getRooms().get(j);
								roomSelect.setCantidad(newValue);
						}
					}
					int total = getCantidad(r.getRooms());
					int index = 0;
					//caso en que se reduce el numero de cuartos
					
					if(oldValue > newValue){
						while(maxSelect > total){
							if(rooms.size() == 1){
								int cant = rooms.get(index).getCantidad();
								rooms.get(index).setCantidad(cant+1);
							}else{
								if(index != comboId){
									int cant = rooms.get(index).getCantidad();
									rooms.get(index).setCantidad(cant+1);
								}
							}
							total = getCantidad(r.getRooms());
							index++;
							if(index == rooms.size()){
								index = 0;
							}
						}
					}
					if(oldValue < newValue){
						while(maxSelect < total){
							if(rooms.size() == 1){
								int cant = rooms.get(index).getCantidad();
								rooms.get(index).setCantidad(cant-1);
							}else{
								if(index != comboId){
									int cant = rooms.get(index).getCantidad();
									if(cant > 0)
										rooms.get(index).setCantidad(cant-1);
								}
							}
							total = getCantidad(r.getRooms());
							index++;
							if(index == rooms.size()){
								index = 0;
							}
						}
					}
				}
				i++;
				
			}
		}
	}
	
	private int getCantidad(List<RoomBean> rooms) {
		int total = 0;
		for(RoomBean room: rooms){
			total += room.getCantidad();
		}
		
		return total;
	}

	public String getGeo(){
		String geo = hotelDetail.getLatitude() + ","+hotelDetail.getLongitude();
		//return "21.12099273025827000000, -86.75518691539764000000";
		return geo;
	}
	
	public MapModel getGeoMarker(){
		MapModel simpleModel = new DefaultMapModel();
		LatLng coord1 = new LatLng(hotelDetail.getLatitude(), hotelDetail.getLongitude());
		simpleModel.addOverlay(new Marker(coord1, hotelSelect.getName()));
		return simpleModel; 
	}
	
	public String creaReservacion(){
		//TODO agregar cuando se termina la sesion
		HttpSession session = FacesContextUtils.getSession();
		if(hotelSelect!=null){
			
			try{
				CheckRateHotelBedsDao rateDao = new CheckRateHotelBedsDao();
				
				if(hotelSelect.getGlobalizerType() == HotelPlataformEnum.TYPE_HB){
					// valida las tarifas antes del Book
					GenericResponse resp = rateDao.searchChangeRate(search, hotelSelect,false);
					if(resp.getCodeError() != 200){
						FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No se pudo verificar la tarifa",  "Regrese a la lista de hoteles");
						FacesContext.getCurrentInstance().addMessage(null,message);
						return "";
					}
					
					CreditoDaoJdbc creditoDao = null;
					if(session.getAttribute("creditoDao")==null){
						creditoDao = new CreditoDaoJdbc();
						session.setAttribute("creditoDao", creditoDao);
					}else{
						creditoDao = (CreditoDaoJdbc)session.getAttribute("creditoDao");
					}
					VerificaCredito credito =  creditoDao.verificarCredito(usuario.getUsuario(), usuario.getPassword(), hotelSelect.getPrecioTotalMx());
					session.setAttribute("credito", credito);
					
					session.setAttribute("hotelSelect", hotelSelect);
					
					return "send-validar";
				}
			}catch(Exception e){
				e.printStackTrace();
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_FATAL, "No se pudo verificar la tarifa",  "Regrese a la lista de hoteles");
				FacesContext.getCurrentInstance().addMessage(null,message);
			}
		}
		return "";
	}

	public String getSessionUsuario() {
		return sessionUsuario;
	}

	public void setSessionUsuario(String usuarioSesion) {
		this.sessionUsuario = usuarioSesion;
	}
	
	
	public List<String> getImagesHotel(){
		return null;
	}

	public SearchVo getSearch() {
		return search;
	}

	public void setSearch(SearchVo search) {
		this.search = search;
	}
	
}
