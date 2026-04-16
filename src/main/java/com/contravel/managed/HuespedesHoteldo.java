package com.contravel.managed;

import java.io.IOException;
import java.io.Serializable;
import java.math.BigDecimal;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.CuartoTipo;
import com.contravel.data.app.HuespedData;
import com.contravel.data.app.HuespedInfo;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PoliticaCanBean;
import com.contravel.database.firmas.FirmasEstadoVo;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.iris.VerificaCredito;
import com.contravel.lang.TipoMontoPagadoEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.reservation.ValidacionesCheckin;
import com.contravel.service.ValidadorPagoService;
import com.contravel.utils.BasicFunctions;

public class HuespedesHoteldo extends HuespedesAbstract implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2687495344392405236L;
	
	public static final Logger logger = Logger.getLogger(HuespedesHoteldo.class);

	private CreditoDaoJdbc creditoDao = null;
	
	private SearchVo search;
	
	private PoliticaCanBean politicaCancel;
	
	private VerificaCredito credito;
	
	private HuespedInfo huesped;
	
	private boolean creditFunction = false;
	
	public static String REGRESAR = "send-back";
	
	//datos formulario//
	private String nombre;
	private String apellido;
	private String email;
	private String emailAgencia;
	private String telefono;
	private boolean terminosCondiciones;
	
	//fin datos formulario//
	
	public HuespedesHoteldo(){
		//super();
		// valida la session actual
		boolean validaSession = true;
		
		HttpSession session = FacesContextUtils.getSession();
		
		if(session != null){
		
			Object sessionBean = session.getAttribute("usuarioSesionForm");
			
			if(sessionBean != null){
				validaSession = true;
			}
		}else{
			validaSession = false;
		}
		
		if(!validaSession){
			
			//HttpServletResponse response =  FacesContextUtils.getResponse();
			ExternalContext context = FacesContext.getCurrentInstance().getExternalContext();
			try {
				String path = context.getApplicationContextPath();
				context.redirect(path+"/inicio.jsf");
				//response.sendRedirect("/inicio.xhtml");
				
			} catch (IOException e) {
				logger.error("IOException", e);
			}
		}
		
		//fin de validacion session actual
		
		if(session.getAttribute("creditoDao") == null){
			creditoDao = new CreditoDaoJdbc();
			session.setAttribute("creditoDao", creditoDao);
		}else{
			creditoDao = (CreditoDaoJdbc)session.getAttribute("creditoDao");
		}
		
		if(session.getAttribute("credito")!=null){
			credito = (VerificaCredito)session.getAttribute("credito");
		}
		
		search = (SearchVo)session.getAttribute("SearchVo");
		
		creditFunction = Boolean.parseBoolean(VariablesApp.getParameterInmediate("ACTIVA_CREDITO_HD"));
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		
		int diasCancel = 0;
		boolean reembolsable = true;
		Date limitePago = null;
		String msgCancel = null;
		
		for(RoomTypeBean r : hotelSelect.getRoomsType().values()){
			for(RoomBean b : r.getRoomsSelected()){
				RegimenBean rb = b.getRegimenSeleccionado();
				//obtiene el maximo dias para cancelar
				
				diasCancel = diasCancel < rb.getCancelationDays()? rb.getCancelationDays():diasCancel;
				if(limitePago==null){
					limitePago = rb.getFechaLimitePago();
					msgCancel = rb.getCancelationDesc();
				}else if(limitePago.after(rb.getFechaLimitePago())){
					limitePago = rb.getFechaLimitePago();
					msgCancel = rb.getCancelationDesc();
				}
				
				if(!rb.isReembolsable() && reembolsable == true){
					reembolsable = false; 
				}
			}
		}
		
		politicaCancel = getFechaLimite(limitePago, search,diasCancel, reembolsable);
		politicaCancel.setMensajeCanc(msgCancel);
		if(hotelSelect.getObservacionesHotel() != null && !hotelSelect.getObservacionesHotel().isEmpty()){
			politicaCancel.setObservacionesHotel(new ArrayList<String>());
			politicaCancel.getObservacionesHotel().add(hotelSelect.getObservacionesHotel());
		}
	}
	
	@PostConstruct
	public void init() {
	
		iniciaDatos();
		
		HuespedInfo huesped = (HuespedInfo)FacesContextUtils.getSession().getAttribute("huespedInfo");
		
		try{
			
			//DATOS DE INICIO - INICIO
			
			payment = new PaymentData();
			if(!politicaCancel.isEntraEnGastos()){
				payment.setType("PD");
			}
			//credito.setCreditoSuficiente(true);
			
			
			
			if(huesped!=null){
				emailAgencia = huesped.getEmailAgencia();
				telefono = huesped.getTelefono();
				refAgencia = huesped.getRefAgencia();
				email = huesped.getEmail();
				this.huesped = huesped;
				FacesContextUtils.getSession().removeAttribute("huespedInfo");
			}else{
				this.huesped = new HuespedInfo();
			}
			
			//DATOS DE INICIO - FIN
			
			//obtiene los datos de pago previamente llenados
			Object datos = FacesContextUtils.getSession().getAttribute("datosTarjeta");
			if(datos!=null ){
				payment = (PaymentData)datos;
				FacesContextUtils.getSession().removeAttribute("datosTarjeta");
			}else{
				int nextYear = Calendar.getInstance().get(Calendar.YEAR)+1;
				for(FirmasEstadoVo estado : estados){
					if("CX".equals(estado.getCveEstado())){
						payment.setState(estado);
						break;
					}
				}
				
				payment.setPayer(TipoMontoPagadoEnum.TYPE_PUBLICO.getName());
				payment.setYear((nextYear+"").substring(2));
			}
			
			procesa3Dsecure(huesped);
			
		}catch(Exception e){
			logger.debug("Error en 3d secure",e);
		}

	}
	
	
	public String creaReservacion(){
		
		if(emailAgencia == null || emailAgencia.isEmpty()){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Correo de Agencia requerido",  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
			return "";
		}
		HuespedData titular = null;
		
		for(RoomTypeBean tipo: hotelSelect.getRoomsType().values()){
			for(RoomBean room :tipo.getRoomsSelected()){
				for(CuartoTipo c :room.getHuespedes()){
					for(HuespedData data:c.getHuespedes()){
						if(data.getTitular()!=null && "true".equalsIgnoreCase(data.getTitular())){
							titular = data;
						}
						if(data.getNombres() == null || data.getNombres().isEmpty()){
							FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Nombres requeridos",  "");
							FacesContext.getCurrentInstance().addMessage(null,message);
							return "";
						}
						if(data.getApellidos() == null || data.getApellidos().isEmpty()){
							FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Apellidos requeridos",  "");
							FacesContext.getCurrentInstance().addMessage(null,message);
							return "";
						}
					}
				}
			}
		}
		
		if(titular == null){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Seleccione el titular de la reserva",  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
			return "";
		}
		
		if(!terminosCondiciones){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Confirma que has leído y aceptas los terminos y condiciones.",  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
			return "";
		}
		
		if(payment.getType()==null || payment.getType().isEmpty()){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Elija un tipo de pago.",  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
			return "";
		}
		if("PT".equals(payment.getType())){
			if(payment.getBankType()== null || payment.getBankType().isEmpty()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Elige un tipo de tarjeta, VISA o Master Card",  "");
				FacesContext.getCurrentInstance().addMessage(null,message);
				return "";
			}
			if(!payment.isPagoConFirma()){
				if(payment.getCreditCard() == null || payment.getCreditCard().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingresa número de tarjeta",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}
			}
			if(payment.getCvv() == null || payment.getCvv().isEmpty()){
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingresa el código CVV",  "");
				FacesContext.getCurrentInstance().addMessage(null,message);
				return "";
			}
			
			if(payment.getTypeCard() == "false" || payment.getTypeCard().isEmpty()) {
				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Selecciona un tipo de Tarjeta",  "");
				FacesContext.getCurrentInstance().addMessage(null,message);
				return "";
			}
			
				if(payment.getFirstName()== null || payment.getFirstName().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingrese el nombre del Titular de la Tarjeta",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}else if(payment.getLastName() == null || payment.getLastName().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingrese el apellido del Titular de la Tarjeta",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}
				else if(payment.getStreet() == null || payment.getStreet().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta calle",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}else if(payment.getStreetNumber() == null || payment.getStreetNumber().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta número de calle",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}
				else if(payment.getStreetCol() == null || payment.getStreetCol().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta nombre de colonia",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}else if(payment.getStreetDel() == null || payment.getStreetDel().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingrese Delegación/Municipio",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}
				else if(payment.getCountry() == null || payment.getCountry().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta pais",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}else if(payment.getCity() == null || payment.getCity().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta ciudad",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}
				else if(payment.getPostalCode() == null || payment.getPostalCode().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Falta código postal",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}else if(payment.getEmail() == null || payment.getEmail().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingrese email registrado para su tarjeta",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}else if(payment.getPhoneNumber() == null || payment.getPhoneNumber().isEmpty()){
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Ingrese telefono registrado para su tarjeta",  "");
					FacesContext.getCurrentInstance().addMessage(null,message);
					return "";
				}
				
		}
		
		
		if("PC".equals(payment.getType())){
			
			BigDecimal precioCredito = new BigDecimal(hotelSelect.getPrecioTotal());
			
			if(creditFunction && politicaCancel.isEntraEnGastos()){
				VerificaCredito credito = creditoDao.verificarCredito( usuario.getUsuario(), usuario.getPassword(), precioCredito.doubleValue());
				if (!credito.isCreditoSuficiente()) {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al pagar:", "Crédito insuficiente");
	    			FacesContext.getCurrentInstance().addMessage(null,message);
	    			return "";
				}
			}
		}
		
		huesped.setNombre(titular.getNombres());
		huesped.setApellido(titular.getApellidos());
		huesped.setEmailAgencia(emailAgencia);
		huesped.setTelefono(telefono);
		huesped.setEmail(email);
		huesped.setSearch(search);
		huesped.setRefAgencia(refAgencia);
		huesped.setPoliticaCanc(politicaCancel);
		
		try{
			
			if("PT".equals(payment.getType())){
				logger.debug("Iniciando Proceso de Pago con Tarjeta.......");
				HTSConexionesVo conexion = VariablesApp.getConexiones().get("CONEXION_TPV");
				payment.setMerchantId(conexion.getValueParam("AFL"));
				payment.setMerchantName(conexion.getValueParam("NOMBRE_COMERCIAL"));
				
				String modeStr = conexion.getValueParam("MODE");
				payment.setTestMode("AUT".equals(modeStr));
				
				payment.setRefCliente("HOTEL:"+refAgencia+":"+hotelSelect.getGlobalizerType().toString());
				
				
				payment.setReferenceCode(refCode);
				payment.setOrderId(refCode);
				//String path = FacesContextUtils.getRequest().getRequestURL().toString();
				//payment.setUrlResp("https://www.contravel.com.mx:8181/PagosContravel/servlet/ListenerPagos");
				
				
				String path = FacesContextUtils.getRequest().getRequestURL().toString().substring(0, FacesContextUtils
						.getRequest().getRequestURL().indexOf(FacesContextUtils.getRequest().getServletPath()));
				path += "/servlet/listener";
				payment.setUrlResp(path);
				
				// proceso de validadores de tarjetas
				if(payment.isCybersource()){
					logger.debug("Seleccion de Pago con Cybersource procesando.....");
					ValidadorPagoService validador = new ValidadorPagoService();
					GenericResponse respCyber = validador.validaCibersource(payment, hotelSelect.getGlobalizerType().toInt(), null);
					//respCyber.setCodeError(500); //review
					if(respCyber.getCodeError() == 500){
						logger.debug("Iniciando 3DSecure Cybersource(REVIEW)...........");
						send3Dsecure();
						FacesContextUtils.getSession().setAttribute("huespedInfo", huesped);
						return "";
					}else if(respCyber.getCodeError() != 200){
						FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, respCyber.getMessage(), respCyber.getResponseMessage()));
						return "";
					}
				}
				
				if(payment.is3dSecure()){
					logger.debug("Iniciando 3DSecure Cybersource...........");
					send3Dsecure();
					FacesContextUtils.getSession().setAttribute("huespedInfo", huesped);
					return "";
				}
				
				if(payment.isSafekey()){
					logger.debug("Iniciando 3DSecure SafeKey...........");
					sendSafeKey();
					FacesContextUtils.getSession().setAttribute("huespedInfo", huesped);
					return "";
				}
				
				//inicia proceso de confirmacion de reserva
				return confirmaReserva(huesped);
				
			}else{
				return confirmaReserva(huesped);
			}
			
		}catch(Exception e){
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al crear la reservacion","");
			FacesContext.getCurrentInstance().addMessage(null,message);
			e.printStackTrace();
		}
		
		return "";
	}
	
	protected String confirmaReserva(HuespedInfo huesped){
		BookingResponse response = service.confirmaReserva(hotelSelect, search, politicaCancel, payment, huesped);
		if(response!= null && response.getCodeError() == 200){
			response.setObjectResponse(payment);
			FacesContextUtils.getSession().setAttribute("resultBooking", response);
			return SUCCESS;
		}else {
			if(response.isRedirect()){
				dataView.setRedirect(true);
				dataView.setShowBtnNext(false);
			}
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "No se pudo crear la reservacion",  response.getMessage());
			FacesContext.getCurrentInstance().addMessage(null,message);
			return ""; //reserva.redirectOnError(response);
		}
	}

	
	public String success(){
		return SUCCESS;
	}
	
	public String regresar(){
		return REGRESAR;
	}
	
	public VerificaCredito getCredito() {
		return credito;
	}

	public void setCredito(VerificaCredito credito) {
		this.credito = credito;
	}
	
	public SearchVo getSearch() {
		return search;
	}

	public void setSearch(SearchVo search) {
		this.search = search;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String getEmailAgencia() {
		return emailAgencia;
	}

	public void setEmailAgencia(String emailAgencia) {
		this.emailAgencia = emailAgencia;
	}
	

	
	
	private PoliticaCanBean getFechaLimite(Date limitePago, SearchVo info, int diasCancel, boolean reembolsable) {
		PoliticaCanBean politica = new PoliticaCanBean();
		ValidacionesCheckin validaciones = new ValidacionesCheckin();
		try {
			
			politica.setEntraEnGastos(!reembolsable);
			
			Date fchImprimir = limitePago;
			Date fechaActual = new Date(System.currentTimeMillis());
			String diasAdd = VariablesApp.getParameters().get("HDO_ADD_DIAS_FCH_LIMITE_PAGO");
			int diasAddInt = diasAdd != null && !diasAdd.isEmpty() ? Integer.parseInt(diasAdd) : 1;
			
			if(fchImprimir==null){
			
				//hoteldo le agrega X dias a la fecha de cancelacion, contravel le agregamos dos dias mas
				fchImprimir = BasicFunctions.addDaysToDate(info.getCheckIn(), (-1)*(diasCancel+diasAddInt));
			
			}else{
				//hoteldo le agrega X dias a la fecha de cancelacion, contravel le agregamos dos dias mas
				fchImprimir = BasicFunctions.addDaysToDate(fchImprimir, -diasAddInt);
			}
			
			if(fechaActual.before(fchImprimir)){
				// si la fecha limite despues de la fecha actual, se usa la fecha limite
				
			}else{
				// se pone la fecha de hoy como fecha limite de pago
				fchImprimir = new Date(System.currentTimeMillis());
				//politica.setEntraEnGastos(true); // se comenta ya que mas adelante se valida este dato
				politica.setEntraEnGastos(true);
			}
			
			politica.setFechaLimiteDate(fchImprimir);
			
			String dias = VariablesApp.getParameters().get("BD_DIAS_RESERVAS_VALIDAS");
			int diasValidos = dias != null && !dias.isEmpty() ? Integer.parseInt(dias) : 1;
			//Date fchDiasValidos = BasicFunctions.addDaysToDate(info.getCheckIn(),(-1)*(diasCancel+2));
			
			
			validaciones.validaFormaPago(politica, info.getCheckIn(), credito, datosGenerales.acceso("RESERVA_MISMO_DIA"), diasValidos);
			
//			int diferenciaDias =  BasicFunctions.daysBetweenDates(fchImprimir, new Date(System.currentTimeMillis()));
//			
//			if(usuario.getAgencia().isAccesos()){
//				politica.setValidaParaReserv(true);
//				
//			}else if ( !reembolsable && !credito.isCreditoSuficiente() && creditFunction){
//				politica.setCausaInvalida("ESTA RESERVACION DEBE SER PAGADA INMEDIATAMENTE, CREDITO INSUFICIENTE");
//				politica.setValidaCredito(false);
//				politica.setValidaFechaLimite(false);
//				politica.setValidaParaReserv(false);
//			}else if( diferenciaDias < diasValidos){
//				politica.setCausaInvalida("RESERVACIONES CON MENOS DE "+diasValidos+" DIAS ANTES DE LA FECHA LIMITE DE PAGO DEBEN SER PAGADAS INMEDIATAMENTE");
//				politica.setValidaCredito(false);
//				politica.setValidaFechaLimite(false);
//				politica.setValidaParaReserv(false);
//			}else{
//				politica.setValidaParaReserv(true);
//			}
//			
//			if(creditFunction && politica.isEntraEnGastos() && credito.isCreditoSuficiente()){
//				//formaPago.put("Pago con Crédito", "25");
//				politica.setValidaParaReserv(true);
//				politica.setValidaCredito(true);
//			}
			
			return politica;
			
		} catch (ParseException e) {
			logger.debug("error al crear fecha Limite");
			e.printStackTrace();
		}
		
		return null;
	}
	
//	public void updatePayer(){
//		operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx());
//	}
	
//	public void updateCardTypeFirma(){
//		
//		if("CON_FIRMA_AG".equals(payment.getCardTypeFirma())){
//			operationCard.onCardTypeFirmaSelect(payment, estados, tarjetasFirmaAgencia);
//		}else{
//			operationCard.onCardTypeFirmaSelect(payment, estados, tarjetasFirma);
//		}
//	}
	
//	public void updateFirmaSelect(){
//		
//		String bankType = payment.getBankType();
//		
//		
//		operationCard.onFirmaSelect(payment, estados);
//		
//		try {
//			if(!"AX".equals(bankType) && "AX".equals(payment.getBankType())){
//				Thread.sleep(600);
//			}
//		} catch (InterruptedException e) {
//			e.printStackTrace();
//		}
//		
//		operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx());
//	}
	
//	public void updatePayType(){
//		
//		if("PT".equals(payment.getType())){
//			operationCard.updatePayType(payment);
//			operationCard.updateMontos(payment, hotelSelect.getPrecioTotalMx(), hotelSelect.getPrecioAgenciaMx());
//		}
//	}
	
//	public void updateMenuEstado(){
//		
//		estados = mapPaisEstado.get(payment.getCountry());
//	}
	
//	public ConvertEstado getConverterEstado(){
//		ConvertEstado estadoConvert = new ConvertEstado();
//		estadoConvert.setDatosSelect(estados);
//		return estadoConvert;
//	}
//	
//	public ConvertFirma getConverterFirmas(){
//		ConvertFirma estadoConvert = new ConvertFirma();
//		if("CON_FIRMA".equals(payment.getCardTypeFirma())){
//			estadoConvert.setDatosSelect(tarjetasFirma);
//		}else if("CON_FIRMA_AG".equals(payment.getCardTypeFirma())){
//			estadoConvert.setDatosSelect(tarjetasFirmaAgencia);
//		}
//		return estadoConvert;
//	}
	
//	private AgenciaConvert agenciaConvert = new AgenciaConvert();
//	
//	private DconAgenciaVo agenciaSelect;
//	
//	public AgenciaConvert getAgenciaConvert(){
//		
//		agenciaConvert.setDatosSelect(agenciasInicial);
//		
//		return agenciaConvert;
//	}
	
//	private List<DconAgenciaVo> agenciasInicial = null;
//    private List<DconAgenciaVo> ultimaBusqueda = new ArrayList<DconAgenciaVo>();
//    private String strUltimaBusqueda = "";
//    
//    public Collection<DconAgenciaVo> completeFirmasPojo(String filter) {
//    	try {
//    		
//
//    		boolean cambioFiltro = false;
//    		
//    		if(agenciasInicial == null){
//    			agenciasInicial = new ArrayList<DconAgenciaVo>();
//    		}else{
//    			agenciasInicial.clear();
//    		}
//    		
//    		String filtro = filter.replaceAll("[- .]", "");
//    		
//    		if (strUltimaBusqueda.isEmpty() || !filtro.contains(strUltimaBusqueda) || ultimaBusqueda.isEmpty()){
//    			
//    			ultimaBusqueda.clear();
//	    		
//    			ultimaBusqueda = DconAgenciaDao.searchLikeClient(filtro);
//				
//				cambioFiltro = true;
//    		}
//    		
//    		for(DconAgenciaVo agencia:ultimaBusqueda){
//				if(agencia.getNumCliente().contains(filtro)){
//					agenciasInicial.add(agencia);
//				}
//			}
//    		
//    		if(cambioFiltro){
//    			strUltimaBusqueda = filtro;
//        	}
//			
//    	} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
//    	return agenciasInicial;
//    }
    
//    public void setAgenciaSelect(DconAgenciaVo agenciaSelect) {
//    	this.agenciaSelect = agenciaSelect;
//	}
//    public DconAgenciaVo getAgenciaSelect() {
//		return this.agenciaSelect;
//	}
	
//	public String selectAgenciaAction(){
//		if(agenciaSelect!=null){
//			refAgencia = agenciaSelect.getNumCliente();
//			
//			List<DconFirmasVo> tarjetasFirma =  DconFirmasDao.searchListByField2(DconFirmasDao.FIELD_NUM_CLIENTE, refAgencia);
//			
//			if(tarjetasFirma != null){
//				this.tarjetasFirmaAgencia = new ArrayList<DconFirmasVo>();
//				for(DconFirmasVo firma : tarjetasFirma){
//					if("VI".equals(firma.getTipoTarjeta()) || "CA".equals(firma.getTipoTarjeta()) || "AX".equals(firma.getTipoTarjeta())){
//						this.tarjetasFirmaAgencia.add(firma);
//					}
//				}
//			}
//		}
//		return "";
//	}
	
	public PoliticaCanBean getPoliticaCancel() {
		return politicaCancel;
	}

	public void setPoliticaCancel(PoliticaCanBean politicaCancel) {
		this.politicaCancel = politicaCancel;
	}

	public boolean isTerminosCondiciones() {
		return terminosCondiciones;
	}

	public void setTerminosCondiciones(boolean terminosCondiciones) {
		this.terminosCondiciones = terminosCondiciones;
	}

	public boolean isCreditFunction() {
		return creditFunction;
	}

	public void setCreditFunction(boolean creditFunction) {
		this.creditFunction = creditFunction;
	}
}
