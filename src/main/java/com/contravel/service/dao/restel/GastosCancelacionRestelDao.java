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
import com.contravel.globalizer.restel.gastoscanres.Parametros;
import com.contravel.globalizer.restel.gastoscanres.PeticionGastosRes;
import com.contravel.globalizer.restel.gastoscanres.output.RespuestaGastosRes;
import com.contravel.lang.VariablesApp;

public class GastosCancelacionRestelDao{
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	private FileHelperXML fileXml = null;
	
	private String comprimido = "0";
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		GastosCancelacionRestelDao search = new GastosCancelacionRestelDao();
		
			try {
				search.getGastosCancelacion("20895706");
				
			} catch (Exception e) {
				
				e.printStackTrace();
			}

		
	}
	
	public GastosCancelacionRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
		
	}
	
	public RespuestaGastosRes getGastosCancelacion(String record){
		
		RespuestaGastosRes response = null;
		
			try{
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXMLGastos(record);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				
				//System.out.println(nvpXML);
				
				fileXml.archivoXML1(xml, "gastosReserva_"+record+"_request.xml", true);
				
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
					if(comprimido.equals("0")){
						XMLRespuesta = post.getResponseBodyAsString();
						fileXml.archivoXML1(XMLRespuesta, "gastosReserva_"+record+"_resp.xml", true);
						//System.out.println("Resposta: [" + XMLRespuesta + "]");
					}
					else{
						//Se obtiene la respuesta y se descomprime directamente usando las
						// clases que hay dentro de java.util.zip
						GZIPInputStream gzipin = new
						GZIPInputStream(post.getResponseBodyAsStream());
						ObjectInputStream ois = new ObjectInputStream(gzipin);
						Object o = ois.readObject();
						XMLRespuesta = (String)o;
						fileXml.archivoXML1(XMLRespuesta, "gastosReserva_"+record+"_resp.xml", true);
						//System.out.println("Resposta Comp: [" + XMLRespuesta + "]");
					}
					response =  obtenerObjeto(XMLRespuesta);
				}
				
			}catch (Exception e) {
				e.printStackTrace();
			}
				
		return response;
	}
	

	private RespuestaGastosRes obtenerObjeto(String strXML) {

		RespuestaGastosRes detalleHotel = (RespuestaGastosRes)TranslateXML.xmlToClass(strXML, RespuestaGastosRes.class);

		return detalleHotel;
	}

	private String obtenerXMLGastos(String record){
		String xml = new String();
		
		try {			
			PeticionGastosRes peticion = new PeticionGastosRes();
			
			peticion.setAgencia("Contravel");			
			peticion.setNombre("Gastos de cancelacion reserva");
			peticion.setTipo("142");
			
			Parametros param = new Parametros();
			param.setIdioma("1");
			param.setUsuario(parametros.get("codusu"));
			param.setLocalizador(record);
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionGastosRes.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
