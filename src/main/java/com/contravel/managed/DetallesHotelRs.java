package com.contravel.managed;

import java.io.Serializable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.faces.application.FacesMessage;
import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.event.ValueChangeEvent;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.app.PoliticaCanBean;
import com.contravel.globalizer.restel.gastoscan.output.PoliticaCanc;
import com.contravel.globalizer.restel.gastoscan.output.RespuestaGastos;
import com.contravel.globalizer.restel.hotobs.output.Error;
import com.contravel.globalizer.restel.hotobs.output.Hotel;
import com.contravel.globalizer.restel.hotobs.output.Observacion;
import com.contravel.globalizer.restel.hotobs.output.Observaciones;
import com.contravel.globalizer.restel.hotobs.output.ParametrosResObs;
import com.contravel.globalizer.restel.hotobs.output.RespuestaObs;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.iris.VerificaCredito;
import com.contravel.lang.VariablesApp;
import com.contravel.service.dao.restel.ObsPoliticasRestelDao;
import com.contravel.utils.BasicFunctions;

public class DetallesHotelRs implements Serializable{


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(DetallesHotelRs.class);
	
	public HotelBean hotelSelect;
	
	private UsuarioSesion usuario;
	
	private String sessionUsuario;
	
	private HotelDetailBean hotelDetail;
	
	private SearchVo search;
	
	private static ObsPoliticasRestelDao obs = new ObsPoliticasRestelDao();
	
	private static CreditoDaoJdbc creditoDao = new CreditoDaoJdbc();
	
	public DetallesHotelRs() {
		HttpSession session = FacesContextUtils.getSession();
		//FacesContextUtils context = new FacesContextUtils();
		Object usu = session.getAttribute("usuarioSesionForm");
		if(usu != null){
			usuario = (UsuarioSesion)usu;
		}
		
		Object hotel = session.getAttribute("hotelSelect");
		
		if(hotel != null){
			hotelSelect = (HotelBean)hotel;
			hotelDetail = hotelSelect.getHotelDetail();
			session.setAttribute("hotelDetail",hotelDetail);
		}
		
		if(session.getAttribute("SearchVo") != null){
			search = (SearchVo)session.getAttribute("SearchVo");
		}
		
		//sessionUsuario = "name:Gmt|uuid:222|nombre:gmm|expira:10|usua:Gmt|nombreAg:|referenciaAg:|emailAg:|nombreUser:|apellidoUser:|referenciaUser:|emailUser:|";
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
		//hotelSelect.setPrecioTotal(precioTotal);
//		Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();
//		double precio =  0.0;
//		if(roomMap!=null){
//			for(RoomTypeBean r : roomMap.values()){
//				precio += r.getPrecioType();
//			}
////		}
//		
//		hotelSelect.setPrecioTotal(precio);
		hotelSelect.actualizaPrecioTotal();
	}
	
	public void actualizaCantidadCuartos(ValueChangeEvent event){
		//hotelSelect.setPrecioTotal(precioTotal);
		
		//System.out.println("hola");
		

		
//		
//		hotelSelect.setPrecioTotal(precio);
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
						RoomBean room = r.getRooms().get(j);
						if(j == comboId){
							room.setCantidad(newValue);
						}else{
							room.setCantidad(0);
						}
					}
					
					if(rooms.size() >1 && newValue < oldValue){
						for(int j=0 ;j<rooms.size();j++){
							RoomBean room = r.getRooms().get(j);
							if(j != comboId){
								room.setCantidad(oldValue);
								break;
							}
						}
					}
//					int total = getCantidad(r.getRooms());
//					int index = 0;
//					Integer maxSelect = r.getCantidadMax();
//					//caso en que se reduce el numero de cuartos
//					
//					if(oldValue > newValue){
//						while(maxSelect > total){
//							if(rooms.size() == 1){
//								int cant = rooms.get(index).getCantidad();
//								rooms.get(index).setCantidad(cant+1);
//							}else{
//								if(index != comboId){
//									int cant = rooms.get(index).getCantidad();
//									rooms.get(index).setCantidad(cant+1);
//								}
//							}
//							total = getCantidad(r.getRooms());
//							index++;
//							if(index == rooms.size()){
//								index = 0;
//							}
//						}
//					}
//					if(oldValue < newValue){
//						while(maxSelect < total){
//							if(rooms.size() == 1){
//								int cant = rooms.get(index).getCantidad();
//								rooms.get(index).setCantidad(cant-1);
//							}else{
//								if(index != comboId){
//									int cant = rooms.get(index).getCantidad();
//									if(cant > 0)
//										rooms.get(index).setCantidad(cant-1);
//								}
//							}
//							total = getCantidad(r.getRooms());
//							index++;
//							if(index == rooms.size()){
//								index = 0;
//							}
//						}
//					}
					
				}
				i++;
				
			}
		}
	}
	
//	private int getCantidad(List<RoomBean> rooms) {
//		int total = 0;
//		for(RoomBean room: rooms){
//			total += room.getCantidad();
//		}
//		
//		return total;
//	}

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
		
		HttpSession session = FacesContextUtils.getSession();
		VerificaCredito credito =  creditoDao.verificarCredito(usuario.getUsuario(), usuario.getPassword(), hotelSelect.getPrecioTotalMx());
		session.setAttribute("credito", credito);
		DatosGeneralesManaged datosForm = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		datosForm.setConfirmacionIniciada(false);
		
		if(!getPoliticasPago()){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "No se pudieron recuperar las politicas",  "Intente nuevamente");
			FacesContext.getCurrentInstance().addMessage(null,message);
			return "";
		}
		String observaciones = getObservacionesHotel();
		
		hotelSelect.setObservacionesHotel(observaciones);
		
		session.setAttribute("hotelSelect", hotelSelect);
		
		return "send-restel-datos";
	}
	
	private boolean getPoliticasPago(){
		String politicas = "";
		
		try{
		
			Collection<RoomTypeBean> roomsType = hotelSelect.getRoomsType().values();
			List<String> linList = new ArrayList<String>();
			
			List<PoliticaCanBean> politicasCancel = null;
			
			PoliticaCanBean politicaPincipal = null;
			
			boolean isReembolsable = true;
			
			for(RoomTypeBean roomT: roomsType){
				for(RoomBean room: roomT.getRoomsSelected()){
//					for(RegimenBean regimen: room.getRegimenes().values()){
//						linList.addAll(regimen.getCodigoRegimenLin());
//					}
					RegimenBean regimen = room.getRegimenSeleccionado();
					linList.addAll(regimen.getCodigoRegimenLin());
					if(isReembolsable){
						isReembolsable = regimen.isReembolsable();
					}
				}
			}
			
			RespuestaGastos gastos = obs.getPoliticas(hotelSelect.getIdHotel(), linList);
			
			List<Object> result = gastos.getParametros().getPoliticaCancOrError();
			
			//politicaCan = new ArrayList<PoliticaCanc>();
			politicasCancel = new ArrayList<PoliticaCanBean>();
			
			int diferenciaDias =  BasicFunctions.daysBetweenDatesFloor(search.getCheckIn(), new Date(System.currentTimeMillis()));
			
			for(Object res: result){
				if(res instanceof PoliticaCanc){
					
					PoliticaCanc politica = (PoliticaCanc) res;
					
					politicas = politica.getConcepto();
					
					//politicaCan.add(politica);
					
					
					PoliticaCanBean polbean = new PoliticaCanBean();
					
					//se agregan 3 dias mas
					int diasAnt = (politica.getDiasAntelacion()!=null && !politica.getDiasAntelacion().isEmpty() && !"0".equals(politica.getDiasAntelacion()))?Integer.parseInt(politica.getDiasAntelacion())+VariablesApp.DIAS_ENTRA_GASTOS_RS:0;
					
					polbean.setDiasAntelacion(diasAnt);
					polbean.setEntraEnGastos(("1".equals(politica.getEntraEnGastos()) || !isReembolsable)?true:false);
					int nochesGasto = politica.getNochesGasto()!=null && !politica.getNochesGasto().isEmpty()?Integer.parseInt(politica.getNochesGasto()):0;
					polbean.setNochesGasto(nochesGasto);
					polbean.setPorcentajeGasto(politica.getEstComGasto());
					polbean.setFecha(politica.getFecha());
					polbean.setHorasAntelacion(politica.getHorasAntelacion());
					
					if(polbean.isEntraEnGastos() && polbean.getDiasAntelacion() >= 100){
						polbean.setValidaParaReserv(false);
						polbean.setMensajeCanc("En caso de cancelar esta reservación se hará un cargo por cancelación del "+polbean.getPorcentajeGasto()+"% de la estancia.");
						polbean.setCausaInvalida("ESTA RESERVACION DEBE SER PAGADA INMEDIATAMENTE");
						// se pone la fecha de hoy como fecha limite de pago
						polbean.setFechaLimiteDate(new Date(System.currentTimeMillis()));
						//polbean.setFechaLimite(BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd-MMM-yyyy"));
					}else if(polbean.isEntraEnGastos() && polbean.getDiasAntelacion() >= diferenciaDias){
						polbean.setValidaParaReserv(false);
						String mensaje = politica.getConcepto();
						mensaje = BasicFunctions.replaceWords(mensaje, "facturará", "hará un cargo de ");
						polbean.setMensajeCanc(mensaje);
						polbean.setCausaInvalida("ESTA RESERVACION DEBE SER PAGADA INMEDIATAMENTE");
						// se pone la fecha de hoy como fecha limite de pago
						polbean.setFechaLimiteDate(new Date(System.currentTimeMillis()));
						//polbean.setFechaLimite(BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd-MMM-yyyy"));
					}else{
						polbean.setValidaParaReserv(true);
						
						StringBuffer msgCan = new StringBuffer();
						
						if(polbean.getDiasAntelacion() == 0){
							msgCan.append("En caso de cancelar el día de la llegada del cliente al hotel, ");
						}else if(polbean.getDiasAntelacion() >= diferenciaDias){
							msgCan.append("En caso de cancelar esta reservación, ");
							polbean.setEntraEnGastos(true);
						}else{
							msgCan.append("En caso de cancelar "+ (polbean.getDiasAntelacion()) + " dias antes de la llegada del cliente al hotel, ");
						}
						
						if(polbean.getNochesGasto() > 0){
							if(polbean.getNochesGasto() == 1){
								msgCan.append("se hará un cargo por cancelación de "+polbean.getNochesGasto()+" noche.");
							}else{
								msgCan.append("se hará un cargo por cancelación de "+polbean.getNochesGasto()+" noches.");
							}
						}else{
							msgCan.append("se hará un cargo por cancelación del "+polbean.getPorcentajeGasto()+"% de la estancia.");
						}
						
						polbean.setMensajeCanc(msgCan.toString());
						Date fechaLimite = BasicFunctions.addDaysToDate(search.getCheckIn(), (polbean.getDiasAntelacion())*-1);
						if(fechaLimite.compareTo(search.getCheckIn())==0){
							fechaLimite = BasicFunctions.addDaysToDate(search.getCheckIn(), -3);
						}
						
						// Si la fecha limite es mayor a la fecha actual, se usa la fecha limite
						if(fechaLimite.getTime() > System.currentTimeMillis()){
							polbean.setFechaLimiteDate(fechaLimite);
							//polbean.setFechaLimite(BasicFunctions.dateToString(fechaLimite, "dd-MMM-yyyy"));
						}else{
							// se pone la fecha de hoy como fecha limite de pago
							polbean.setFechaLimiteDate(new Date(System.currentTimeMillis()));
							//polbean.setFechaLimite(BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd-MMM-yyyy"));
						}
						
//						if(nochesGasto > 0){
//							polbean.setMensajeCanc("En caso de cancelación con menos de "+polbean.getDiasAntelacion()+" dias de la entrada del cliente  el hotel facturará "+nochesGasto+" noches por gastos de cancelación.");
//						}else{
//							polbean.setMensajeCanc("En caso de cancelación el hotel facturará "+polbean.getPorcentajeGasto()+" de la estancia.");
//						}
						//polbean.setMensajeCanc(politica.getConcepto());
					}
					
					if(!politicasCancel.contains(polbean)){
						politicasCancel.add(polbean);
						politicaPincipal = polbean;
					}
					
				}else{
					com.contravel.globalizer.restel.gastoscan.output.Error error = (com.contravel.globalizer.restel.gastoscan.output.Error) res;
					logger.debug(error.getNumError()+" "+error.getDescripcion());
					System.out.println(error.getNumError()+" "+error.getDescripcion());
				}
			}
			if(politicasCancel!=null){
				for(PoliticaCanBean polCan:politicasCancel){
					
					if(polCan.getDiasAntelacion() > politicaPincipal.getDiasAntelacion()){
						politicaPincipal = polCan;
					}
				}
			
				HttpSession session = FacesContextUtils.getSession();
				session.setAttribute("politicasRestel", politicasCancel);
				session.setAttribute("politicaPrincipal", politicaPincipal);
				
				return true;
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
	}
	
	private String getObservacionesHotel(){
		StringBuffer obsRes = new StringBuffer();
		try{
			RespuestaObs observaciones = obs.getObservaciones(hotelSelect.getIdHotel(), search.getCheckIn(), search.getCheckOut());
			ParametrosResObs resObs = observaciones.getParametros();
			
			List<Object> result = resObs.getHotelOrError();
			
			for(Object res: result){
				if(res instanceof Hotel){
					Hotel hotel = (Hotel) res;
					
					Observaciones obs = (Observaciones)hotel.getObservaciones();
					List<Observacion> obsList =  obs.getObservacion();
					int i = 0;
					for(Observacion ob : obsList){
						if(i++>0){
							obsRes.append("\n");
						}
						//obsRes.append("<b>");
						if(ob.getObsDesde() != null && !ob.getObsDesde().isEmpty()){
							obsRes.append(" "+BasicFunctions.changeFormatDate(ob.getObsDesde(), "yyyyMMdd", "dd-MMM-yyyy"));
						}
						if(ob.getObsHasta() != null && !ob.getObsHasta().isEmpty()){
							obsRes.append(" a "+BasicFunctions.changeFormatDate(ob.getObsHasta(), "yyyyMMdd", "dd-MMM-yyyy"));
						}
						//obsRes.append("</b>");
						if(ob.getObsTexto() != null && !ob.getObsTexto().isEmpty()){
							
							if(ob.getObsTexto().trim().toLowerCase().startsWith("general policy:cancellations")){
								continue;
							}
							
							obsRes.append(":  "+ob.getObsTexto());
						}
					}
				}else{
					Error error = (Error) res;
					logger.debug(error.getNumError()+" "+error.getDescripcion());
					System.out.println(error.getNumError()+" "+error.getDescripcion());
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return obsRes.toString();
	}

	public String getSessionUsuario() {
		return sessionUsuario;
	}

	public void setSessionUsuario(String usuarioSesion) {
		this.sessionUsuario = usuarioSesion;
	}

	public SearchVo getSearch() {
		return search;
	}

	public void setSearch(SearchVo search) {
		this.search = search;
	}
	
}
