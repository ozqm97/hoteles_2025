package com.contravel.service.dao.restel;

import java.util.Date;
import java.util.Map;



import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.GenericResponse;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.hoteldetail.Parametros;
import com.contravel.globalizer.restel.hoteldetail.PeticionHotel;
import com.contravel.globalizer.restel.hoteldetail.output.RespuestaDetalles;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class HotelesDirectorioRestelDao{
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	private FileHelperXML fileXml = null;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		HotelesDirectorioRestelDao search = new HotelesDirectorioRestelDao();
		
		search.getDetails("MECUN");
	}
	
	public HotelesDirectorioRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
	}

	public RespuestaDetalles getDetails(String prov){

		GenericResponse resp = new GenericResponse(99, "Error desconocido",false);
		
		RespuestaDetalles response = null;
		
			try{
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXML(prov);
				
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
					response =  obtenerObjeto(XMLRespuesta);
					fileXml.archivoXML1(xml, "InfoHotelXML"+"_"+prov+BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ddMMMyyyyHHmmss")+".xml", true);
				}
				
			}catch (Exception e) {
				e.printStackTrace();
			}
				
		return response;
	}


	private RespuestaDetalles obtenerObjeto(String strXML) {

		RespuestaDetalles detalleHotel = (RespuestaDetalles)TranslateXML.xmlToClass(strXML, RespuestaDetalles.class);

		return detalleHotel;
	}

	private String obtenerXML(String prov){
		String xml = new String();
		
		try {			
			PeticionHotel peticion = new PeticionHotel();
			
			peticion.setAgencia("contravel");			
			peticion.setNombre("Peticion de hotel");			
			peticion.setTipo("7");
			
			Parametros param = new Parametros();
			//param.setHotel("UN RESORT");
			param.setPais(prov);
			param.setAfiliacion("RS");
			param.setIdioma("1");
			param.setRadio("1");
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionHotel.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
