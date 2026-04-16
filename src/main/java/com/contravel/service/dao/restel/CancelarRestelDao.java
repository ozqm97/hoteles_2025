package com.contravel.service.dao.restel;

import java.io.ObjectInputStream;
import java.util.Map;
import java.util.zip.GZIPInputStream;



import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.cancelacion.ParametrosCancela;
import com.contravel.globalizer.restel.cancelacion.PeticionCancela;
import com.contravel.globalizer.restel.cancelacion.output.RespuestaResCancela;
import com.contravel.lang.VariablesApp;

public class CancelarRestelDao{
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";
	
	private static final String RUTA_XML = "/softw/app/contravel/hotelesX/archivos/xmlRestel/";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	private FileHelperXML fileXml = null;
	
	private String comprimido = "0";
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		CancelarRestelDao search = new CancelarRestelDao();
		
		try {
			search.executeAction("21260159", "16970168");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public CancelarRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
		
	}
	
	public RespuestaResCancela executeAction(String localizador, String localizadorCorto){
		
		RespuestaResCancela response = null;
		
			try{
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXML(localizador, localizadorCorto);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				fileXml.archivoXML1(xml, "cancelReserva_"+localizador+".xml",true);
				//System.out.println(nvpXML);
				
				HttpClient client = new HttpClient();
				
				HttpClientParams params = new HttpClientParams();
				
				params.setConnectionManagerTimeout(3*1000);
				params.setSoTimeout(60*1000);
				
				client.setParams(params);
				
				int statuscode = client.executeMethod(post);
				
				if (statuscode != HttpStatus.SC_OK) {
					System.out.println("Method failed: [" + post.getStatusLine() + "]");
				}
				else{
					String XMLRespuesta = "";
					if(comprimido.equals("0")){
						XMLRespuesta = post.getResponseBodyAsString();
						System.out.println("Resposta: [" + XMLRespuesta + "]");
					}
					else{
						//Se obtiene la respuesta y se descomprime directamente usando las
						// clases que hay dentro de java.util.zip
						GZIPInputStream gzipin = new
						GZIPInputStream(post.getResponseBodyAsStream());
						ObjectInputStream ois = new ObjectInputStream(gzipin);
						Object o = ois.readObject();
						XMLRespuesta = (String)o;
						System.out.println("Resposta Comp: [" + XMLRespuesta + "]");
					}
					fileXml.archivoXML1(XMLRespuesta, "cancelReserva_"+localizador+"_resp.xml", true);
					response =  obtenerObjeto(XMLRespuesta);
				}
				
			}catch (Exception e) {
				e.printStackTrace();
			}
				
		return response;
	}
	
	
	private RespuestaResCancela obtenerObjeto(String strXML) {

		RespuestaResCancela response = (RespuestaResCancela)TranslateXML.xmlToClass(strXML, RespuestaResCancela.class);

		return response;
	}
	
	
	private String obtenerXML(String locator, String locator_corto){
		String xml = new String();
		
		try {			
			PeticionCancela peticion = new PeticionCancela();
			
			peticion.setAgencia("contravel");
			peticion.setNombre("Cancelacion Reserva");
			peticion.setTipo("401");
			
			ParametrosCancela param = new ParametrosCancela();
			//param.setHotel("UN RESORT");
			param.setLocalizadorLargo(locator);
			param.setLocalizadorCorto(locator_corto);
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionCancela.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
