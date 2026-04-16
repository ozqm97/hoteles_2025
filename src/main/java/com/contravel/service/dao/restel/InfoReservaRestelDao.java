package com.contravel.service.dao.restel;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;



import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.inforeserva.ParametrosInfoReserva;
import com.contravel.globalizer.restel.inforeserva.PeticionInfoReserva;
import com.contravel.globalizer.restel.inforeserva.output.RESERVA;
import com.contravel.globalizer.restel.inforeserva.output.RespuestaInfoReserva;
import com.contravel.globalizer.restel.inforeserva.output.Error;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class InfoReservaRestelDao implements Serializable{

	

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static final Logger logger = Logger.getLogger(InfoReservaRestelDao.class);
	
	private FileHelperXML fileXML = null;
	
	public static void main(String[] args) {
//		InfoReservaRestelDao search = new InfoReservaRestelDao(false);
//		
//		parametros = new HashMap<String, String>();
//		parametros.put("codigousu", "FPDB");
//		parametros.put("clausu", "xml460613");
//		parametros.put("afiliacio", "RS");
//		parametros.put("secacc", "81657");
//		parametros.put("codusu", "C07891");
		
		//21067626
		//RESERVA reserva = search.getReservaInfo("20895706");
		
	}
	
	public InfoReservaRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXML = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
	}
	
	public InfoReservaRestelDao(boolean validaConexion){
		if(validaConexion){
			Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
			HTSConexionesVo values = conexiones.get("CONEXION_RS");
			parametros = values.getMapParams();
		}	
	}

	public RESERVA getReservaInfo(String codigoReserva){
		
		RESERVA resp = new RESERVA();

		
			try{
				String date = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmm").toUpperCase();
				
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXML(codigoReserva);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				
				HttpClient client = new HttpClient();
				
				HttpClientParams params = new HttpClientParams();
				
				params.setConnectionManagerTimeout(3*1000);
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
					
					fileXML.archivoXML1(XMLRespuesta, "InfoReserva_"+codigoReserva+"_"+date+"_Response.xml", true);
					//System.out.println(XMLRespuesta);
					

					resp = obtenerObjeto(XMLRespuesta);
					
				}
				
				
			}catch (Exception e) {
				e.printStackTrace();
				return null;
			}
				
		return resp;
	}
	
	private RESERVA obtenerObjeto(String strXML) {
		
		RespuestaInfoReserva detalleReserva = (RespuestaInfoReserva)TranslateXML.xmlToClass(strXML, RespuestaInfoReserva.class);
		
		if(detalleReserva != null && detalleReserva.getRESERVA() != null){
			
			return detalleReserva.getRESERVA();
			
		}else{
			RESERVA res = new RESERVA();
			Error error = new Error();
			error.setDescripcion("No se obtuvo respuesta de restel");
			res.setError(error);
			res.setStatus("999");
			
			return res;
		}
		
	}

	private String obtenerXML(String codigo){
		String xml = new String();
		
		try {			
			PeticionInfoReserva peticion = new PeticionInfoReserva();
			
			peticion.setAgencia("contravel");
			peticion.setNombre("Informacion Reserva");
			peticion.setTipo("11");
			
			ParametrosInfoReserva param = new ParametrosInfoReserva();
			param.setLocalizador(codigo);
			param.setAfiliacion("RS");
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionInfoReserva.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
