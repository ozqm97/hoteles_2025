package com.contravel.managed;

import java.awt.print.Printable;
import java.io.IOException;
import java.io.Serializable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.faces.event.ActionEvent;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.primefaces.event.MenuActionEvent;
import org.primefaces.model.menu.DefaultMenuItem;
import org.primefaces.model.menu.DefaultMenuModel;
import org.primefaces.model.menu.DefaultSubMenu;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.contravel.common.scheduletask.TimeCounter;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GeneralMessageError;
import com.contravel.data.SearchVo;
import com.contravel.data.TipoPagoEnum;
import com.contravel.data.app.CataConfirma;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.AdmPermisosDao;
import com.contravel.database.logic.AdmPermisosVo;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.database.logic.config.HtsNotificacionesDao;
import com.contravel.database.logic.config.HtsNotificacionesVo;
import com.contravel.database.logic.config.HtsNotificacionesDao.NotifiyStatusEnum;
import com.contravel.database.params.ParametersDao;
import com.contravel.lang.VariablesApp;
import com.contravel.service.RateService;
import com.contravel.service.dao.hbeds.BookingInfoDao;
import com.contravel.service.dao.hoteldo.InfoReservaHotelDo;
import com.contravel.service.dao.restel.InfoReservaRestelDao;
import com.contravel.utils.BasicFunctions;

@Component("datosManaged")
@Scope("session")
public class DatosGeneralesManaged implements Serializable {
	
	/**
	 * 
	 */
	
	public static final Logger logger = Logger.getLogger( DatosGeneralesManaged.class ); 
	
	private static final long serialVersionUID = 1L;

	private Double tipoCambio = null;
	
	private UsuarioSesion usuarioSesion;
	
	private Map<String,List<AdmPermisosVo>> mapaPermisos;
	
	private GeneralMessageError message;
	
	private InfoReservaRestelDao infoReservaDao;
	
	private InfoReservaHotelDo infoReservaHotelDo;
	
	private BookingInfoDao infoReservaHbeds;
	
	private boolean showMapa;
	
	private static List<TimeCounter> sessionList;
	
	private TimeCounter currentSession;
	
	private DefaultMenuModel model;
	
	private Double modificaComisionAgenciaSesion;
	
	private Double comisionRestel;
	private Double comisionHoteldo;
	private Double comisionHotelbeds;
	private Double comisionContravel;
	
	private boolean descComisionBancaria;
	
	private boolean showPromo;
	
	private boolean confirmacionIniciada;
	
	private boolean confirmacionExitosa;
	
	private String previousRecord;
	
	private String agenciaTarjetas;
	
	private Integer countRedirect = 10;
	
	private TipoPagoEnum tipoPago = TipoPagoEnum.TYPE_CONFIRM; //
	
	private Double cargoServicioTpv;
	
	private Double cargoServicioAmex;
	
	public DatosGeneralesManaged(){
		showPromo = "true".equalsIgnoreCase(VariablesApp.getParameterInmediate("HOT_SALE"));
		
		List<AdmPermisosVo> permisos = AdmPermisosDao.searchAllPermisos();
    		mapaPermisos = new HashMap<String, List<AdmPermisosVo>>();
    	
    	if(permisos!=null){
    		for(AdmPermisosVo permiso: permisos){
    			if(mapaPermisos.containsKey(permiso.getCvePermiso())){
    				mapaPermisos.get(permiso.getCvePermiso()).add(permiso);
    			}else{
    				List<AdmPermisosVo> lista = new ArrayList<AdmPermisosVo>();
    				lista.add(permiso);
    				mapaPermisos.put(permiso.getCvePermiso(), lista);
    			}
    		}
    	}
    	
    	cargoServicioTpv = Double.parseDouble(ParametersDao.searchParam("CARGO_SERVICIO_TPV").getParameter());
    	cargoServicioAmex =  Double.parseDouble(ParametersDao.searchParam("CARGO_SERVICIO_AMEX").getParameter());
		
	}
	
	public void setHeaderControl() {
		HttpServletResponse response =  FacesContextUtils.getResponse();
        response.addHeader("Access-Control-Allow-Origin", "meetingsoutlet.com");
        response.addHeader("Access-Control-Allow-Methods", "GET, POST, DELETE, PUT");
        response.addHeader("Access-Control-Allow-Headers", "X-Requested-With, Content-Type, X-Codingpedia");
    }
	
	public GeneralMessageError getMessage() {
		if(message == null){
			HttpSession session = FacesContextUtils.getSession();
			DatosGeneralesManaged form = (DatosGeneralesManaged)session.getAttribute("datosGenerales");
			message = form.getMessage();
		}
		
		return message;
	}

	public void setMessage(GeneralMessageError message) {
		this.message = message;
	}
	
	public String actionSend(){
		String msg = message.getPageRedirect();
		message = null;
		return msg;
	}

	public Double getTipoCambio() {
		return tipoCambio;
	}
	
	public void setTipoCambioStr(Map<String, String> params) {
		
		
		double tipoCambioRs = Double.parseDouble(params.get("TIPO_CAMBIO"));
		double extra = Double.parseDouble(params.get("TIPO_CAMBIO_EXTRA"));
		
		this.tipoCambio = BasicFunctions.getDecimal(2, tipoCambioRs+extra);
		this.tipoCambioConversor =  BasicFunctions.getDecimal(2,tipoCambioRs+extra);
		//System.out.println("Tipo de cambio:"+params);
	}

	public UsuarioSesion getFormBeanUser() {
		if(usuarioSesion == null){
			HttpSession session = FacesContextUtils.getSession();
			DatosGeneralesManaged form = (DatosGeneralesManaged)session.getAttribute("datosGenerales");
			if(form != null){
				usuarioSesion = form.getFormBeanUser();
				tipoCambio = form.getTipoCambio();
			}
			//message = form.getMessage();
		}
		return usuarioSesion;
	}

	public void setFormBeanUser(UsuarioSesion formBeanUser) {
		this.usuarioSesion = formBeanUser;
	}
	
	public String cleanSesionSearch(){
		HttpSession session = FacesContextUtils.getSession();
		
		BusquedaHotel bH = (BusquedaHotel)session.getAttribute("busquedaHotelBean");
		
//		Object datos = session.getAttribute("datosHuesped");
//		DatosHuesped dH = (DatosHuesped)session.getAttribute("datosHuesped");
//		
		if(bH!=null){
			bH.setNombrePais(null);
			bH.setNombreCiudad(null);
			bH.setFechaFin(null);
			bH.setFechaIni(null);
			bH.setCiudadType(null);
			bH.setNombreDestinoMapa(null);
			bH.setNationality(null);
			bH.setNumHabitaciones(1);
			bH.setMapIni(true);
			
			bH.limipiaDatos();
		}
//		if(dH!=null){
//			dH.setApellido("");
//			dH.setNombre("");
//			dH.setEmail("");
//			dH.setEmailAgencia("");
//		}
		
		session.removeAttribute("hotelesList");
		session.removeAttribute("SearchVo");
		session.removeAttribute("busquedaHotelBean");
		session.removeAttribute("datosHuesped");
		session.removeAttribute("datosHuespedRestel");
		session.removeAttribute("requestId");
		session.removeAttribute("CataConfirma");
		session.removeAttribute("hotelDetail");

		session.removeAttribute("politicaRestel");
		session.removeAttribute("politicaCanBean");
		session.removeAttribute("credito");
		message = null;
		

		return "nueva-busqueda";
	}
	
	public String closeSession(){
		try{
			//int value = FacesContextUtils.getSession().getMaxInactiveInterval();
			cleanSesionSearch();
			FacesContextUtils.getSession().removeAttribute("usuarioSesionForm");
			FacesContextUtils.getSession().removeAttribute("datosGenerales");
			//ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
			//context.redirect("http://wwww.contravel.com.mx/login.php");
			
			FacesContextUtils.getSession().invalidate();
			//String hols = CataVariables.getPathContravel();
		}catch (Exception e) {
			logger.debug("Error al cerrar session");
			e.printStackTrace();
		}
		return "inicio";
	}
	
	public void recargarDatosCache(){
		VariablesApp.getConexionesInmediate();
		VariablesApp.loadFirmasPaisEstado();
	}
	
	public String reservations(){
		
		
//		try{
//			HttpSession session = FacesContextUtils.getSession();
//			Object usu = session.getAttribute("usuarioSesionForm");
//			CataUsuarioSesion usuario = null;
//			if(usu != null){
//				usuario = (CataUsuarioSesion)usu;
//			}else{
//				return "";
//			}
//			
//			long sessionId = SequenciasDao.getNextValueSequence("SESSION_ID_TRANSHOTEL");
//			
//			String url = VariablesApp.getUrlModifyReservas();
//			url = url+"?sessionUsuario=name:"+usuario.getUsua()+"|snbr:"+sessionId+"&opr=reserva";
//			
//			String paramUsuario = "name:"+usuario.getUsua()+"|uuid:"+usuario.getUuid()+"|nombre:"+usuario.getName()
//			+"|expira:"+usuario.getExpira()+"|usua:"+usuario.getUsua()+"|nombreAg:"+usuario.getAgencia().getNombre()
//			+"|referenciaAg:"+usuario.getAgencia().getReferencia()+"|emailAg:"+usuario.getAgencia().getEmail()
//			+"|nombreUser:"+usuario.getUsuario().getNombre()+"|apellidoUser:"+usuario.getUsuario().getApellido1()
//			+"|referenciaUser:|emailUser:"+usuario.getUsuario().getEmail()+"|";
//			
//			HTSSessionesDao.insertRecord(sessionId, usuario.getUsua(), paramUsuario, 0, "", "", "", "ModifyReservas", StatusSessionEnum.ACTIVE.toString(),"");
//			
//			
//			ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
//			context.redirect(url);
//			
//		} catch (IOException e) {
//			e.printStackTrace();
//			logger.debug("Fallo al enviar a Modificacion de reservas");
//		} catch (DBDataAccessException e) {
//			logger.debug("Fallo al crear secuencia de Modificacion de reservas");
//			e.printStackTrace();
//		}
		return "consulta-reservas";
	}
	
	public String returnBusqueda(){
		return "nueva-busqueda";
	}
	
	public String confirmarReservas(){
		return "confirmar-pagos";
	}
	
	public String consultaReservas(){
		return "consulta-reservas";
	}

	public String consultaReservas2(){
		return "consulta-reservas2";
	}
	
	public String configuracion(){
		return "configuracion";
	}
	
	public String regresar(){
		return "regresar-lista";
	}
	
	public String novedades(){
		return "novedadesedit";
	}
	
	public String comentarios(){
		return "comentarios";
	}
	
	public String destinosEdit(){
		return "destinosEdit";
	}
	
	public InfoReservaRestelDao getInfoReservaDao() {
		if(infoReservaDao == null){
			infoReservaDao = new InfoReservaRestelDao();
		}
		return infoReservaDao;
	}
	
	public InfoReservaHotelDo getInfoReservaHdDao() {
		if(infoReservaHotelDo == null){
			infoReservaHotelDo = new InfoReservaHotelDo();
		}
		return infoReservaHotelDo;
	}
	
	public BookingInfoDao getInfoReservaHbedsDao() {
		if(infoReservaHbeds == null){
			infoReservaHbeds = new BookingInfoDao();
		}
		return infoReservaHbeds;
	}
	
	public boolean isShowMapa() {
		return showMapa;
	}

	public void setShowMapa(boolean showMapa) {
		this.showMapa = showMapa;
	}
	
	public String getComisionMercadop(){
		return VariablesApp.getParameter("COMISION_MERCADOP");
	}
	
	public String getComisionPaypal(){
		return VariablesApp.getParameter("COMISION_PAYPAL");
	}
	
	private double tarifaNetaRestel = 0.0;
	
	private double tipoCambioConversor = 0.0;
	
	private String tarifaCalculo = "";
	
	DecimalFormat formateador = new DecimalFormat("###,###.##");
	
	public void convierteTarifaRestel(){
		
		Double precioAgencia = RateService.addCommission(tarifaNetaRestel, getComisionContravel());
		
		Double precioPublico = RateService.publicRateAgency(precioAgencia, getComisionRestel());
		
		//Double comision = getComisionContravel()+getComisionRestel();
		tarifaCalculo = formateador.format((precioPublico)*tipoCambioConversor);
		logger.debug("Realizando conversion:"+usuarioSesion.getUsuario()+":"+tarifaNetaRestel+" - "+tipoCambioConversor+" = "+tarifaCalculo);
	}

	public double getTarifaNetaRestel() {
		return tarifaNetaRestel;
	}

	public void setTarifaNetaRestel(double tarifaNetaRestel) {
		this.tarifaNetaRestel = tarifaNetaRestel;
	}

	public double getTipoCambioConversor() {
		return tipoCambioConversor;
	}

	public void setTipoCambioConversor(double tipoCambioConversor) {
		this.tipoCambioConversor = tipoCambioConversor;
	}

	public String getTarifaCalculo() {
		return tarifaCalculo;
	}

	public void setTarifaCalculo(String tarifaCalculo) {
		this.tarifaCalculo = tarifaCalculo;
	}
	
	public SearchVo getSearch(){
		HttpSession session = FacesContextUtils.getSession();
		if(session.getAttribute("SearchVo") != null){
			return (SearchVo)session.getAttribute("SearchVo");
			//destino = (DestinoInfoWs)session.getAttribute("DestinoInfo");
		}
		return null;
	}

	public List<TimeCounter> getSessionList() {
		
		if(sessionList == null){
			sessionList = new ArrayList<TimeCounter>();
		}
		
		return sessionList;
	}
	

	public TimeCounter getCurrentSession() {
		return currentSession;
	}

	public void setCurrentSession(TimeCounter currentSession) {
		this.currentSession = currentSession;
	}

	public DefaultMenuModel getModel() {
		return model;
	}

	public void setModel(DefaultMenuModel model) {
		this.model = model;
	}
	
	public void cargarNotificaciones(UsuarioSesion formBeanUser) {
		try {
			List<HtsNotificacionesVo> notificaciones = HtsNotificacionesDao.searchAllByAgenciaEstatus(
					HtsNotificacionesDao.TYPE_NOTIFY, formBeanUser.getAgencia().getReferencia());
			List<HtsNotificacionesVo> responses = HtsNotificacionesDao.searchAllByAgencyUser(
					HtsNotificacionesDao.TYPE_RESPONSE, formBeanUser.getAgencia().getReferencia(),
					formBeanUser.getUsuario());
			DefaultMenuModel model = new DefaultMenuModel();
			List<HtsNotificacionesVo> finalNotifica = new ArrayList<>();
			if (responses != null) {
				notificaciones.addAll(responses);
			}

			if (notificaciones == null || notificaciones.isEmpty()) {
			    DefaultMenuItem item = new DefaultMenuItem();
			    String contenidoHtml = "" + "<span class='empty'><i class='fa fa-info-circle'></i> No hay notificaciones" + "</span><br>";
			    item.setValue(contenidoHtml);
			    item.setEscape(false);
			    item.setDisabled(true);


			    model.addElement(item);
			    this.setModel(model);
			    formBeanUser.setNotificaciones(Collections.emptyList());
			    return;
			}


			DefaultSubMenu firstSubmenu = new DefaultSubMenu("Reservaciones por cancelar");
			for (HtsNotificacionesVo notifica : notificaciones) {

				if (notifica.getVigencia().getTime() + (1000 * 60 * 60 * 24) < System.currentTimeMillis()) {
					HtsNotificacionesDao.updateStatus("" + notifica.getIdNotificacion(),
							HtsNotificacionesDao.NotifiyStatusEnum.TYPE_COMPLETO.toInt());
					continue;
				}

				DefaultMenuItem item = new DefaultMenuItem();

				String[] detalles = notifica.getMensaje1().split(";");
			    String contenidoHtml = ""
			            + "<span class='codigo'><i class='fa fa-hashtag'></i> " + detalles[0] + "</span><br>"
			            + "<span class='fecha'><i class='fa fa-clock'></i> " + detalles[1] + "</span><br>"
			            + "<span class='ubicacion'><i class='fa fa-hotel'></i> " + detalles[2] + "</span>";
			    item.setValue(contenidoHtml);
			    item.setEscape(false);
				item.setParam("reserva", notifica.getCveMsg());
				item.setParam("reserva", notifica.getIdNotificacion());
				if (HtsNotificacionesDao.TYPE_NOTIFY.equals(notifica.getTipoMsg())) {
					item.setCommand("#{datosManaged.reservaAlert}");
				} else if (HtsNotificacionesDao.TYPE_RESPONSE.equals(notifica.getTipoMsg())) {
					item.setCommand("#{datosManaged.comentarioVisto}");
				}

				if (notifica.getEstatus() == NotifiyStatusEnum.TYPE_NUEVO.toInt()) {
					item.setContainerStyleClass("itemContainerNoView");
				} else if (notifica.getEstatus() == NotifiyStatusEnum.TYPE_VISTO.toInt()) {
					item.setContainerStyleClass("itemContainerView");
				}

				firstSubmenu.addElement(item);
				finalNotifica.add(notifica);
			}

			model.addElement(firstSubmenu);
			this.setModel(model);
			formBeanUser.setNotificaciones(finalNotifica);

		} catch (Exception e) {
			logger.error("Error cargando notificaciones: ", e);
		}
	}
	
	public String reservaAlert(ActionEvent event) {
		DefaultMenuItem menuItem = (DefaultMenuItem)((MenuActionEvent) event).getMenuItem();
		//String resNum = menuItem.getParams().get("reserva").get(0);
		menuItem.setContainerStyleClass("itemContainerView");
		
		String idNotify = menuItem.getParams().get("reserva").get(1);
		
		HtsNotificacionesVo notify = null;
		
		for(HtsNotificacionesVo notifica: usuarioSesion.getNotificaciones()){
			if(notifica.getIdNotificacion() == Integer.parseInt(idNotify)){
				notify = notifica;
				break;
			}
		}
		
		if(notify != null){
			
			logger.debug(usuarioSesion.getUsuario()+": Select Notificacion:"+menuItem.getValue()+" "+menuItem.getId()+ " "+notify.getCveMsg()+ " "+idNotify);
			
			CataConfirma conf = new CataConfirma();
			
			conf.setIdentificador(notify.getCveMsg());
			
			FacesContextUtils.getSession().setAttribute("CataConfirmaInit",conf);
			
			notify.setEstatus(HtsNotificacionesDao.NotifiyStatusEnum.TYPE_VISTO.toInt());
		
			HtsNotificacionesDao.updateStatus(idNotify, HtsNotificacionesDao.NotifiyStatusEnum.TYPE_VISTO.toInt());
			
			List<HConReservationsVo> reservas = HConReservationsDao.searchByReservation(notify.getCveMsg(), notify.getAgencia(), false);
			
			if(reservas != null && reservas.size() == 1){
				HConReservationsVo reserva = reservas.get(0);
				
				if(reserva.getStatusReserva() != StatusReservaEnum.STATUS_CONFIM){
					HtsNotificacionesDao.updateStatus(idNotify, HtsNotificacionesDao.NotifiyStatusEnum.TYPE_COMPLETO.toInt());
				}
				
			}
			
		}
		
		return consultaReservas2();
		
	}
	
	public String comentarioVisto(ActionEvent event) {
		DefaultMenuItem menuItem = (DefaultMenuItem)((MenuActionEvent) event).getMenuItem();
		//String resNum = menuItem.getParams().get("reserva").get(0);
		menuItem.setContainerStyleClass("itemContainerView");
		
		String idNotify = menuItem.getParams().get("reserva").get(1);
		
		HtsNotificacionesVo notify = null;
		
		for(HtsNotificacionesVo notifica: usuarioSesion.getNotificaciones()){
			if(notifica.getIdNotificacion() == Integer.parseInt(idNotify)){
				notify = notifica;
				break;
			}
		}
		
		if(notify != null){
			
			//logger.debug(formBeanUser.getUsua()+": Select Notificacion:"+menuItem.getValue()+" "+menuItem.getId()+ " "+notify.getCveMsg()+ " "+idNotify);
			
			
			notify.setEstatus(HtsNotificacionesDao.NotifiyStatusEnum.TYPE_VISTO.toInt());
		
			HtsNotificacionesDao.updateStatus(idNotify, HtsNotificacionesDao.NotifiyStatusEnum.TYPE_VISTO.toInt());
			HtsNotificacionesDao.updateExpira(idNotify, BasicFunctions.getDatePlusDays(0));
			
		}
		
		return "";
		
	}
	
	public String sendDetallesHotel(HConReservationsVo reserva, boolean redirect){
		
		CataConfirma conf = new CataConfirma();
		
		conf.setIdentificador(reserva.getCveReservacion());
		conf.setRedirect(redirect);
		
		FacesContextUtils.getSession().setAttribute("CataConfirmaInit",conf);
		
		return consultaReservas2();
	}
	
	public boolean acceso(String opcion){
		if(mapaPermisos.containsKey(opcion)){
			
			if(usuarioSesion!=null){
				for(AdmPermisosVo permiso : mapaPermisos.get(opcion)){
					for(String role : usuarioSesion.getRoles()){
						if(permiso.getCveRole().equals(role)){
							return true;
						}
					}	
				}
			}
		}
		
		return false;
	}
	
//	public boolean acceso(String opcion){
//		
//		if(opcion.equals("MENU_CONFIGURACION")){
//			
//			return checkUserAccess(UserRoleEnum.TYPE_ADMIN, UserRoleEnum.TYPE_DESARROLLO, UserRoleEnum.TYPE_USUARIO_CONTRAVEL, UserRoleEnum.TYPE_AGENCIA_ADMIN, UserRoleEnum.TYPE_USUARIO_AGENCIA);
//		}
//	
//		if(opcion.equals("COMISIONES")){
//			if("100100".equals(usuarioSesion.getAgencia().getReferencia())){
//				return checkUserAccess(UserRoleEnum.TYPE_ADMIN, UserRoleEnum.TYPE_DESARROLLO, UserRoleEnum.TYPE_AGENCIA_ADMIN);
//			}else{
//				return checkUserAccess(UserRoleEnum.TYPE_ADMIN, UserRoleEnum.TYPE_DESARROLLO, UserRoleEnum.TYPE_USUARIO_CONTRAVEL, UserRoleEnum.TYPE_AGENCIA_ADMIN, UserRoleEnum.TYPE_USUARIO_AGENCIA);
//			}
//		}
//		
//		if(opcion.equals("COMISIONES_SESSION")){
//			return checkUserAccess(UserRoleEnum.TYPE_ADMIN, UserRoleEnum.TYPE_DESARROLLO, UserRoleEnum.TYPE_USUARIO_CONTRAVEL, UserRoleEnum.TYPE_AGENCIA_ADMIN, UserRoleEnum.TYPE_USUARIO_AGENCIA);
//		}
//		
//		if(opcion.equals("NOVEDADES_EDIT")){
//			return checkUserAccess(UserRoleEnum.TYPE_ADMIN, UserRoleEnum.TYPE_DESARROLLO);
//		}
//		
//		if(opcion.equals("DETALLES_PAGO")){
//			return checkUserAccess(UserRoleEnum.TYPE_ADMIN, UserRoleEnum.TYPE_DESARROLLO);
//		}
//		
//		if(opcion.equals("VER_PAGO_AGENCIA")){
//			return checkUserAccess(UserRoleEnum.TYPE_ADMIN, UserRoleEnum.TYPE_USUARIO_CONTRAVEL, UserRoleEnum.TYPE_DESARROLLO,UserRoleEnum.TYPE_AGENCIA_ADMIN, UserRoleEnum.TYPE_USUARIO_AGENCIA);
//		}
//		if(opcion.equals("DESCARGA_FILES_DEBUG")){
//			return checkUserAccess(UserRoleEnum.TYPE_DESARROLLO);
//		}
//		if(opcion.equals("BTN_CANCELA")){
//			return checkUserAccess(UserRoleEnum.TYPE_DESARROLLO);
//		}
//		if(opcion.equals("BTN_CONFIRMA_PAGO")){
//			return checkUserAccess(UserRoleEnum.TYPE_DESARROLLO, UserRoleEnum.TYPE_USUARIO_CONTRAVEL, UserRoleEnum.TYPE_ADMIN);
//		}
//		
//		
//		return false;
//		
//	}
	
	public boolean sesionValida(){
		HttpSession session = FacesContextUtils.getSession();
		
		if(session != null){
		
			Object sessionBean = session.getAttribute("usuarioSesionForm");
			
			if(sessionBean != null){
				UsuarioSesion beanUser = (UsuarioSesion)sessionBean;
				return true;
			}
		}
		ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
		try {
			String path = context.getApplicationContextPath();
			context.redirect(path+"/inicio.jsf");
		} catch (IOException e) {
			logger.error("IOException", e);
		}
		return false;
	}
	
//	private boolean checkUserAccess(UserRoleEnum...roleList){
//		
//		for(UserRoleEnum role:roleList){
//			if(formBeanUser != null && formBeanUser.getRoles().getRole() == role){
//				return true;
//			}
//		}
//		
//		return false;
//	}
	
	public void refreshComisionCliente(){
		logger.debug(usuarioSesion+":Modifica comision de sesion:"+modificaComisionAgenciaSesion);
		if(modificaComisionAgenciaSesion!=null){
			setComisionHoteldo(modificaComisionAgenciaSesion);
			setComisionRestel(modificaComisionAgenciaSesion);
			setComisionHotelbeds(modificaComisionAgenciaSesion);
		}
		FacesContext.getCurrentInstance().addMessage("avisoUtilidad",new FacesMessage(FacesMessage.SEVERITY_WARN, "La utilidad configurada es:", "   "+modificaComisionAgenciaSesion+" % " ));
	}
	
	public void refreshComisionCliente(Long com){
		modificaComisionAgenciaSesion = com.doubleValue();
		logger.debug(usuarioSesion+":Modifica comision de sesion:"+modificaComisionAgenciaSesion);
		if(modificaComisionAgenciaSesion!=null){
			setComisionHoteldo(modificaComisionAgenciaSesion);
			setComisionRestel(modificaComisionAgenciaSesion);
			setComisionHotelbeds(modificaComisionAgenciaSesion);
		}
		
		FacesContext.getCurrentInstance().addMessage("avisoUtilidad",new FacesMessage(FacesMessage.SEVERITY_WARN, "La utilidad configurada es:", "   "+modificaComisionAgenciaSesion+" % " ));
	}
	
	public void selectTipoPago(String pago){
		tipoPago = TipoPagoEnum.toEnum(pago);
		//System.out.println();
	}
	
	
	public void setComisionRestel(Double porcentajeComision){
		//System.out.println("ComisionRs:"+porcentajeComision);
		this.comisionRestel = porcentajeComision;
	}
	
	public Double getComisionRestel(){
		return comisionRestel;
	}

	public Double getComisionHoteldo() {
		return comisionHoteldo;
	}

	public void setComisionHoteldo(Double comisionHoteldo) {
		//System.out.println("ComisionHdo:"+comisionHoteldo);
		this.comisionHoteldo = comisionHoteldo;
	}

	public Double getComisionHotelbeds() {
		return comisionHotelbeds;
	}

	public void setComisionHotelbeds(Double comisionHotelbeds) {
		//System.out.println("ComisionHbeds:"+comisionHotelbeds);
		this.comisionHotelbeds = comisionHotelbeds;
	}

	public Double getComisionContravel() {
		return comisionContravel;
	}

	public Double getModificaComisionAgenciaSesion() {
		if(modificaComisionAgenciaSesion==null){
			modificaComisionAgenciaSesion = getComisionRestel();
		}
		return modificaComisionAgenciaSesion;
	}

	public void setModificaComisionAgenciaSesion(Double modificaComisionAgenciaSesion) {
		this.modificaComisionAgenciaSesion = modificaComisionAgenciaSesion;
	}

	public void setComisionContravel(Double comisionContravel) {
		//System.out.println("ComisionContravel:"+comisionContravel);
		this.comisionContravel = comisionContravel;
	}

	public void auxButtonEnter(){
		System.out.println("Enter");
	}
	
	public String getApiKeyMaps(){
		String key = VariablesApp.getParameter("GEO_API_KEY");
		if(key != null){
			return key;
		}
		return "";
	}
	public boolean isShowPromo(){
		return showPromo;
	}

	public boolean isConfirmacionIniciada() {
		return confirmacionIniciada;
	}

	public void setConfirmacionIniciada(boolean confirmacionIniciada) {
		this.confirmacionIniciada = confirmacionIniciada;
	}

	public boolean isConfirmacionExitosa() {
		return confirmacionExitosa;
	}

	public void setConfirmacionExitosa(boolean confirmacionExitosa) {
		this.confirmacionExitosa = confirmacionExitosa;
	}

	public String getPreviousRecord() {
		return previousRecord;
	}

	public void setPreviousRecord(String previousRecord) {
		this.previousRecord = previousRecord;
	}

	public String getAgenciaTarjetas() {
		return agenciaTarjetas;
	}

	public void setAgenciaTarjetas(String agenciaTarjetas) {
		this.agenciaTarjetas = agenciaTarjetas;
	}

	public Integer getCountRedirect() {
		return countRedirect;
	}

	public void setCountRedirect(Integer countRedirect) {
		this.countRedirect = countRedirect;
	}
	
	public void countRedirect(){
		
			ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
			try {
				String path = context.getApplicationContextPath();
				context.redirect(path+"/resultBusqueda.jsf");
				//response.sendRedirect("/inicio.xhtml");
				
			} catch (IOException e) {
				logger.error("IOException", e);
			}
	}

	public boolean isDescComisionBancaria() {
		return descComisionBancaria;
	}

	public void setDescComisionBancaria(boolean descComisionBancaria) {
		this.descComisionBancaria = descComisionBancaria;
	}
	
	public boolean getIsCargoBancario(){
		if(comisionRestel>=5 && descComisionBancaria){
			return false;
		}
		return true;
	}

	public String getTipoPago() {
		if(tipoPago == null){
			tipoPago = TipoPagoEnum.TYPE_CONFIRM;
		}
		return tipoPago.getDescVista();
	}

	public void setTipoPago(String pago) {
		tipoPago = TipoPagoEnum.toEnum(pago);
	}
	
	public Double getCargoServicioElegido(){
		if(tipoPago == null){
			tipoPago = TipoPagoEnum.TYPE_CONFIRM;
			cargoServicioTpv = Double.parseDouble(ParametersDao.searchParam("CARGO_SERVICIO_TPV").getParameter());
	    	cargoServicioAmex =  Double.parseDouble(ParametersDao.searchParam("CARGO_SERVICIO_AMEX").getParameter());
		}
		
		if(tipoPago ==  TipoPagoEnum.TYPE_VISA){
			return cargoServicioTpv;
		}else if(tipoPago ==  TipoPagoEnum.TYPE_MC){
			return cargoServicioTpv;
		}else if(tipoPago ==  TipoPagoEnum.TYPE_AX){
			return cargoServicioAmex;
		}
		return 0d;
	}

	public Double getCargoServicioTpv() {
		return cargoServicioTpv;
	}

	public void setCargoServicioTpv(Double cargoServicioTpv) {
		this.cargoServicioTpv = cargoServicioTpv;
	}

	public Double getCargoServicioAmex() {
		return cargoServicioAmex;
	}

	public void setCargoServicioAmex(Double cargoServicioAmex) {
		this.cargoServicioAmex = cargoServicioAmex;
	}

	@Override
	public String toString() {
		return "DatosGeneralesManaged [tipoCambio=" + tipoCambio + ", usuarioSesion=" + usuarioSesion
				+ ", mapaPermisos=" + mapaPermisos + ", message=" + message + ", infoReservaDao=" + infoReservaDao
				+ ", infoReservaHotelDo=" + infoReservaHotelDo + ", infoReservaHbeds=" + infoReservaHbeds
				+ ", showMapa=" + showMapa + ", currentSession=" + currentSession + ", model=" + model
				+ ", modificaComisionAgenciaSesion=" + modificaComisionAgenciaSesion + ", comisionRestel="
				+ comisionRestel + ", comisionHoteldo=" + comisionHoteldo + ", comisionHotelbeds=" + comisionHotelbeds
				+ ", comisionContravel=" + comisionContravel + ", descComisionBancaria=" + descComisionBancaria
				+ ", showPromo=" + showPromo + ", confirmacionIniciada=" + confirmacionIniciada
				+ ", confirmacionExitosa=" + confirmacionExitosa + ", previousRecord=" + previousRecord
				+ ", agenciaTarjetas=" + agenciaTarjetas + ", countRedirect=" + countRedirect + ", tipoPago=" + tipoPago
				+ ", cargoServicioTpv=" + cargoServicioTpv + ", cargoServicioAmex=" + cargoServicioAmex
				+ ", tarifaNetaRestel=" + tarifaNetaRestel + ", tipoCambioConversor=" + tipoCambioConversor
				+ ", tarifaCalculo=" + tarifaCalculo + ", formateador=" + formateador + "]";
	}

	
	
}
