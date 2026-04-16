package com.contravel.service.dao.restel;

import java.io.ObjectInputStream;
import java.util.Date;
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
import com.contravel.common.utils.GenericResponse;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.confirm.ParametrosConfirm;
import com.contravel.globalizer.restel.confirm.PeticionConfirm;
import com.contravel.globalizer.restel.confirm.output.RespuestaConfirm;
import com.contravel.lang.ServiceActionEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class AnnulConfirmRestelDao{
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	private FileHelperXML fileXml = null;
	
	private String comprimido = "0";
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		AnnulConfirmRestelDao search = new AnnulConfirmRestelDao();
		
		try {
			search.executeAction("20866", ServiceActionEnum.TYPE_RS_ANNUL);
			
		} catch (Exception e) {
			e.printStackTrace();
		}		
	}
	
	public AnnulConfirmRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
		
	}
	
	public GenericResponse executeAction(String locator, ServiceActionEnum action){
		
		RespuestaConfirm response = null;
		GenericResponse resp = new GenericResponse();
		
		try{
			String date = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "MMMdd_HHmmss");
			
			PostMethod post = new PostMethod(URL);
			
			String xml = obtenerXML(locator, action);
			resp.setResponseMessage(xml);
			
			NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
			NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
			NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
			NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
			NameValuePair nvpXML = new NameValuePair("xml",xml);
			
			post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
			
			fileXml.archivoXML1(xml, "confirmaReserva_"+locator+"_"+date+"_request.xml",true);
			
			HttpClient client = new HttpClient();
			
			HttpClientParams params = new HttpClientParams();
			
			params.setConnectionManagerTimeout(0);
			params.setSoTimeout(0);
			
			client.setParams(params);
			
			int statuscode = client.executeMethod(post);
			
			if (statuscode != HttpStatus.SC_OK) {
				resp.setCodeError(11);
				resp.setMessage("Method failed: [" + post.getStatusLine() + "]");
			}
			else{
				String XMLRespuesta = "";
				if(comprimido.equals("0")){
					XMLRespuesta = post.getResponseBodyAsString();
				}
				else{
					//Se obtiene la respuesta y se descomprime directamente usando las
					// clases que hay dentro de java.util.zip
					GZIPInputStream gzipin = new
					GZIPInputStream(post.getResponseBodyAsStream());
					ObjectInputStream ois = new ObjectInputStream(gzipin);
					Object o = ois.readObject();
					XMLRespuesta = (String)o;
					//System.out.println("Resposta Comp: [" + XMLRespuesta + "]");
				}
				
				resp.setResponseMessage2(XMLRespuesta);
				
				fileXml.archivoXML1(XMLRespuesta, "confirmaReserva_"+locator+"_"+date+"_response.xml",true);
				response =  obtenerObjeto(XMLRespuesta);
				
				resp.setObjectResponse(response);
				resp.setCodeError(200);
				
				if(response != null && response.getParametros() != null && !"00".equals(response.getParametros().getEstado()) && !"10".equals(response.getParametros().getEstado())){
					resp.setCodeError(20);
					resp.setMessage("Error code:"+response.getParametros().getEstado());
				}
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
				
		return resp;
	}
	
	
	private RespuestaConfirm obtenerObjeto(String strXML) {

		RespuestaConfirm response = (RespuestaConfirm)TranslateXML.xmlToClass(strXML, RespuestaConfirm.class);

		return response;
	}
	
	private String obtenerXML(String locator, ServiceActionEnum action){
		String xml = new String();
		
		try {			
			PeticionConfirm peticion = new PeticionConfirm();
			
			peticion.setAgencia("contravel");
			peticion.setNombre("Anulacion/Confirmacion de reserva");
			peticion.setTipo("3");
			
			ParametrosConfirm param = new ParametrosConfirm();
			//param.setHotel("UN RESORT");
			param.setLocalizador(locator);
			param.setAccion(action.toString());
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionConfirm.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
