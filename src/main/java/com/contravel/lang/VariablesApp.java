package com.contravel.lang;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


import com.contravel.utils.FileHelperXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.db.daos.NationalityDao;
import com.contravel.db.daos.NationalityVo;
import com.contravel.email.SMTPAuthenticator;
import com.contravel.database.firmas.FirmasEstadoDao;
import com.contravel.database.firmas.FirmasEstadoVo;
import com.contravel.database.logic.FacilitiesDao;
import com.contravel.database.logic.FacilitiesVo;
import com.contravel.database.logic.HTSCategoriasDao;
import com.contravel.database.logic.HTSCategoriasVo;
import com.contravel.database.logic.HTSConexionesDao;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.database.logic.HTSRegimenDao;
import com.contravel.database.logic.HTSRegimenVo;
import com.contravel.database.params.ParametersDao;
import com.contravel.database.params.ParametersVo;
import com.contravel.managed.DatosGeneralesManaged;

public class VariablesApp {

	public static String rutaXML = "";
	
	public static String m_servletURL = "";
	
	public static String m_secureServletURL = "";
	
	private static String urlPagos;
	
	public static String usuaTrans = "";
    
	public static String passTrans = "";
	
	public static ConnectionData connectBd;
	
	public static ConnectionData connectHd;
	
	public static ConnectionData connectHb;
	
	public static ConnectionData connectHbContent;
	
	public static ConnectionData connectTor;
	
	public static String WS_LOGIN_IRIS;
	
	public static String WS_CREDIT_MANAGEMENT;
	
	private static String idioma = "SPA";
	
	private static int porcientoImpuesto;
	
	private static Map<String, String> parameters;
	
	private static Map<String, HTSConexionesVo> conexiones;
	
	private static boolean mockCredito;
	
	private static boolean mockBusquedaTh;
	
	public static String pathContravel;
	
	private static boolean useIpTest;
	
	private static String ipTest;
	
	private static Map<String,SMTPAuthenticator> authMap;
	
	private static Map<String, HTSCategoriasVo> categorias;
	
	private static Map<String, HTSRegimenVo> regimenes;
	
	private static Map<String, FacilitiesVo> facilities;
	
	private static Map<String, List<FirmasEstadoVo>> firmasPaisEstado;
	
	public static int DIAS_ENTRA_GASTOS_HB = 1;
	
	public static int DIAS_ENTRA_GASTOS_RS = 3;
	
	public static int DIAS_LIMITE_PAGO_HB = 2;
	
	public static int DIAS_LIMITE_PAGO_RS = 2;
	
	public static int DIAS_LIMITE_PAGO_LCI = 2;
	
	public static final String RUTA_PLANTILLAS = "/softw/app/contravel/plantillas/";
	
	private static boolean tarifasNetasHd = false;
	
	private static Double comisionAgenciaDefault;
	
	private static Double comsionContravel;
	
	private static FileHelperXML xmlHoteldo;
	
	private static FileHelperXML xmlHotelbeds;
	
	private static FileHelperXML xmlRestel;
	
	private static FileHelperXML xmlTortravel;
	
	private static List<NationalityVo> nationalities;
	
	private static String wsAvailability;
	
	public static List<NationalityVo> getNationalities() {
		if(nationalities == null){
			try {
				nationalities = NationalityDao.getNationalities();
//				for (NationalityVo nat : nationalities) {
//					if(nat.getCVE().equals("MX")) {
//						nat.setCount(2);
//					}if(nat.getCVE().equals("US")) {
//						nat.setCount(2);
//					}if(nat.getCVE().equals("CO")) {
//						nat.setCount(2);
//					}if(nat.getCVE().equals("CO")) {
//						nat.setCount(2);
//					}
//				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return nationalities;
	}

	public static void setNationalities(List<NationalityVo> nationalities) {
		VariablesApp.nationalities = nationalities;
	}

	public VariablesApp(){
		Map<String, String> parameters = ParametersDao.searchAll();
		if(parameters == null){
			parameters = ParametersDao.searchAll();
		}
		
		Map<String, HTSConexionesVo> conexiones = HTSConexionesDao.searchAll();
		if(conexiones == null){
			conexiones = HTSConexionesDao.searchAll();
		}
		VariablesApp.setParameters(parameters);
		VariablesApp.setConexiones(conexiones);
		VariablesApp.loadFirmasPaisEstado();
		
		try {
			nationalities = NationalityDao.getNationalities();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void loadFirmasPaisEstado(){
		try {
			List<FirmasEstadoVo> catalogo =  FirmasEstadoDao.searchAll();
			firmasPaisEstado = new HashMap<String, List<FirmasEstadoVo>>();
			for(FirmasEstadoVo firma: catalogo){
				
				if(firmasPaisEstado.containsKey(firma.getCvePais())){
					firmasPaisEstado.get(firma.getCvePais()).add(firma);
				}else{
					List<FirmasEstadoVo> lista = new ArrayList<FirmasEstadoVo>();
					lista.add(firma);
					firmasPaisEstado.put(firma.getCvePais(), lista);
				}
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static FileHelperXML getFileHelperXml(HotelPlataformEnum type){
		
		if(type == HotelPlataformEnum.TYPE_BD){
			if(xmlHoteldo == null){
				xmlHoteldo = new FileHelperXML(getRutaXML()+"xmlHoteldo/");
			}
			return xmlHoteldo;
		}
		if(type == HotelPlataformEnum.TYPE_HB){
			if(xmlHotelbeds == null){
				xmlHotelbeds = new FileHelperXML(getRutaXML()+"xmlHotelBeds/");
			}
			return xmlHotelbeds;
		}
		if(type == HotelPlataformEnum.TYPE_RS){
			if(xmlRestel == null){
				xmlRestel = new FileHelperXML(getRutaXML()+"xmlRestel/");
			}
			return xmlRestel;
		}
		if(type == HotelPlataformEnum.TYPE_TT){
			if(xmlTortravel == null){
				xmlTortravel = new FileHelperXML(getRutaXML()+"xmlTor/");
			}
			return xmlTortravel;
		}
		
		return null;
		
	}
	
	public static SMTPAuthenticator getMailAutenticator(String key){
		if(key != null){
			return authMap.get(key);
		}
		return null;
	}
	
	public static Map<String, HTSCategoriasVo> getCategorias() {
		
		if(categorias == null){
			Map<String, HTSCategoriasVo> cat = HTSCategoriasDao.searchAll();
			categorias = cat;
		}
		return categorias;
	}
	
	public static void setCategorias(Map<String, HTSCategoriasVo> cat){
		categorias = cat; 
	}
	
	public static Map<String, HTSRegimenVo> getRegimenes() {
		
		if(regimenes == null){
			Map<String, HTSRegimenVo> cat = HTSRegimenDao.searchAll();
			regimenes = cat;
		}
		return regimenes;
	}
	
	public static void setRegimenes(Map<String, HTSRegimenVo> cat){
		regimenes = cat; 
	}
	
    
	public static String getRutaXML() {
		return rutaXML;
	}
	
	public void setRutaXML(String rutaXML) {
		VariablesApp.rutaXML = rutaXML;
	}

	public static String getM_servletURL() {
		return m_servletURL;
	}

	public void setM_servletURL(String mServletURL) {
		m_servletURL = mServletURL;
	}
	
	public static String getSecureServletURL() {
		return m_secureServletURL;
	}

	public void setSecureServletURL(String mServletURL) {
		m_secureServletURL = mServletURL;
	}

	public static String getUsuaTrans() {
		return usuaTrans;
	}

	public void setUsuaTrans(String usuaTrans) {
		VariablesApp.usuaTrans = usuaTrans;
	}

	public static String getPassTrans() {
		return passTrans;
	}

	public void setPassTrans(String passTrans) {
		VariablesApp.passTrans = passTrans;
	}

	public static ConnectionData getConnectBd() {
		return connectBd;
	}

	public void setConnectBd(ConnectionData connectBd) {
		VariablesApp.connectBd = connectBd;
	}
	
	public static ConnectionData getConnectHd() {
		HTSConexionesVo values = null;
		if(connectHd == null){
			Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
			values = conexiones.get("CONEXION_HD");
			connectHd = new ConnectionData(1, "WS", 
					values.getMapParams().get("URL"), 
					80, 
					values.getMapParams().get("SID"), 
					values.getMapParams().get("AF"), 
					values.getMapParams().get("codp"));
			connectHd.setReservMethod(values.getMapParams().get("BOOK"));
			connectHd.setUrlHttp(values.getMapParams().get("HTTP"));
		}
		return connectHd;
	}

	public void setConnectHd(ConnectionData connectHd) {
		VariablesApp.connectHd = connectHd;
	}
	
	public static ConnectionData getConnectHb() {
		if(connectHb == null){
			Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
			HTSConexionesVo values = conexiones.get("CONEXION_HB");
			connectHb = new ConnectionData(1, "WS", 
					values.getMapParams().get("URL"), 
					443, 
					values.getMapParams().get("APIHOTEL"), 
					values.getMapParams().get("KEY"), 
					values.getMapParams().get("SIGN"));
			connectHb.setUrlHttp(values.getMapParams().get("HTTP"));
			
		}
		return connectHb;
	}
	public static ConnectionData getConnectHbContent() {
		if(connectHbContent == null){
			Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
			HTSConexionesVo values = conexiones.get("CONEXION_HB");
			connectHbContent = new ConnectionData(1, "WS", 
					values.getMapParams().get("URL"), 
					443, 
					values.getMapParams().get("APICONTENT"), 
					values.getMapParams().get("KEY"), 
					values.getMapParams().get("SIGN"));
			connectHbContent.setUrlHttp(values.getMapParams().get("HTTP"));
			
		}
		return connectHbContent;
	}
	
	public void setConnectHbContent(ConnectionData connectHbContent) {
		VariablesApp.connectHbContent = connectHbContent;
	}
	public void setConnectHb(ConnectionData connectHb) {
		VariablesApp.connectHb = connectHb;
	}
	
	public static ConnectionData getConnectTor() {
		if(connectTor == null){
			Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
			HTSConexionesVo values = conexiones.get("CONEXION_TT");
			connectTor = new ConnectionData(1, "WS", 
					values.getMapParams().get("URL"), 
					Integer.parseInt(values.getMapParams().get("PORT")), 
					values.getMapParams().get("SID"), 
					values.getMapParams().get("RS"), 
					values.getMapParams().get("WP"));
			
		}
		return connectTor;
	}

	public void setConnectTor(ConnectionData connectTor) {
		VariablesApp.connectTor = connectTor;
	}

	public static String getIdioma() {
		return idioma;
	}

	public void setIdioma(String idioma) {
		VariablesApp.idioma = idioma;
	}
	
	public void setLoginIris(String loginIris) {
		VariablesApp.WS_LOGIN_IRIS = loginIris;
	}
	
	public void setCreditIris(String creditIris) {
		VariablesApp.WS_CREDIT_MANAGEMENT = creditIris;
	}

	public static int getPorcientoImpuesto() {
		return porcientoImpuesto;
	}

	public void setPorcientoImpuesto(int porcientoImpuesto) {
		VariablesApp.porcientoImpuesto = porcientoImpuesto;
	}

	public static Map<String, String> getParameters() {
		
		if(parameters == null){
			parameters = ParametersDao.searchAll();
		}
		return parameters;
	}
	
	public static String getParameter(String key) {
		
		if(parameters == null){
			parameters = ParametersDao.searchAll();
		}
		if(parameters != null){
			return parameters.get(key);
		}
		return null;
	}
	
	public static String getParameterInmediate(String key) {
		
		ParametersVo parameter = ParametersDao.searchParam(key);
		if(parameter != null){
			return parameter.getParameter();
		}
		return null;
	}
	
	public static void setConexiones(Map<String, HTSConexionesVo> parameters) {
		VariablesApp.conexiones = parameters;
	}
	
	public static Map<String, HTSConexionesVo> getConexiones() {
		
		if(conexiones == null){
			Map<String, HTSConexionesVo> parameters = HTSConexionesDao.searchAll();
			conexiones = parameters;
		}
		return conexiones;
	}
	
	public static Map<String, FacilitiesVo> getFacilities() {
		
		if(facilities == null){
			Map<String, FacilitiesVo> parameters = FacilitiesDao.searchAll();
			facilities = parameters;
		}
		return facilities;
	}
	
	public static Map<String, HTSConexionesVo> getConexionesInmediate() {
		Map<String, HTSConexionesVo> parameters = HTSConexionesDao.searchAll();
		conexiones = parameters;
		return conexiones;
	}
	
	public static Map<String, List<FirmasEstadoVo>> getFirmasPaisEstado() {
		
		return firmasPaisEstado;
	}

	public static void setParameters(Map<String, String> parameters) {
		VariablesApp.parameters = parameters;
	}

	public static boolean isMockCredito() {
		return mockCredito;
	}

	public void setMockCredito(boolean mockCredito) {
		VariablesApp.mockCredito = mockCredito;
	}
	
	public static boolean isMockBusquedaTh() {
		return mockBusquedaTh;
	}

	public void setMockBusquedaTh(boolean mockBusquedaTh) {
		VariablesApp.mockBusquedaTh = mockBusquedaTh;
	}
	
	public static String getEmailContravel(){
		//return "gmtrejo@gmail.com";
		return VariablesApp.getParameters().get("EMAIL_CON");
	}
	
	public void setPathContravel(String pathContrevel) {
		VariablesApp.pathContravel = pathContrevel;
	}
	
	public static String getPathContravel(){
		//return pathContravel+FacesContextUtils.getRequest().getContextPath();
		return pathContravel+"/hoteles";
	}

	public static boolean isUseIpTest() {
		return useIpTest;
	}

	public void setUseIpTest(boolean useIpTest) {
		VariablesApp.useIpTest = useIpTest;
	}

	public static String getIpTest() {
		return ipTest;
	}

	public void setIpTest(String ipTest) {
		VariablesApp.ipTest = ipTest;
	}

	public static String getUrlPagos() {
		return urlPagos;
	}

	public void setUrlPagos(String urlPagos) {
		VariablesApp.urlPagos = urlPagos;
	}
	
	public void setWsAvailability(String url){
		this.wsAvailability = url;
	}
	
	public static String getWsAvailability() {
		return wsAvailability;
	}
	
	public static DatosGeneralesManaged getDatosGenerales(){
		return (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}
	
	public static boolean isTarifasNetasHd() {
		return tarifasNetasHd;
	}

	public static void setTarifasNetasHd(boolean tarifasNetasHd) {
		VariablesApp.tarifasNetasHd = tarifasNetasHd;
	}

	public static Double getComisionAgenciaDefault() {
		return comisionAgenciaDefault;
	}

	public static void setComisionAgenciaDefault(Double comisionAgenciaDefault) {
		VariablesApp.comisionAgenciaDefault = comisionAgenciaDefault;
	}

	public static Double getComsionContravel() {
		return comsionContravel;
	}

	public static void setComsionContravel(Double comsionContravel) {
		VariablesApp.comsionContravel = comsionContravel;
	}

	
}
