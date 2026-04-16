package com.contravel.service.dao.restel;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.nio.charset.Charset;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
import com.contravel.globalizer.restel.gastoscan.DatosReserva;
import com.contravel.globalizer.restel.gastoscan.Lin;
import com.contravel.globalizer.restel.gastoscan.Parametros;
import com.contravel.globalizer.restel.gastoscan.PeticionGastos;
import com.contravel.globalizer.restel.gastoscan.output.RespuestaGastos;
import com.contravel.globalizer.restel.hotobs.ParametrosObs;
import com.contravel.globalizer.restel.hotobs.PeticionObs;
import com.contravel.globalizer.restel.hotobs.output.RespuestaObs;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class ObsPoliticasRestelDao{
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	private String comprimido = "0";
	
	private FileHelperXML fileXml = null;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		ObsPoliticasRestelDao search = new ObsPoliticasRestelDao();

			List<String> lista = new ArrayList<String>();
			
			lista.add("DU#1#TB#57.04#0#OB#OK#20141012#20141013#DO#1-1#1237720:4216536:4634257:2,1#");
			lista.add("DB#2#TB#114.08#0#OB#OK#20141012#20141013#DO#2-0#1237720:4216536:4634257:2,1#");
			
			search.getPoliticas("770180", lista );
			
			
			try {
				search.getObservaciones("770180", BasicFunctions.stringToDate("12-10-2014", "dd-MM-yyyy"), BasicFunctions.stringToDate("13-10-2014", "dd-MM-yyyy"));
				
			} catch (ParseException e) {
				
				e.printStackTrace();
			}

		
	}
	
	public ObsPoliticasRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
		
	}
	
	public RespuestaObs getObservaciones(String codHotel, Date entrada, Date salida){
		
		RespuestaObs response = null;
		
			try{
				String date = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmmss");
				
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXMLObs(codHotel, entrada, salida);
				
				fileXml.archivoXML1(xml, "Obs_"+date+"_request.xml", true);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				//NameValuePair content = new NameValuePair("Content-type","text/xml; charset=ISO-8859-1");
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				HttpClient client = new HttpClient();
				
				HttpClientParams params = new HttpClientParams();
				
				params.setConnectionManagerTimeout(3*1000);
				params.setSoTimeout(30*1000);
				
				client.setParams(params);
				
				//post.getParams().setParameter(HttpMethodParams.HTTP_CONTENT_CHARSET, "ISO-8859-1");
				
				int statuscode = client.executeMethod(post);
				
				if (statuscode != HttpStatus.SC_OK) {
					System.out.println("Method failed: [" + post.getStatusLine() + "]");
				}
				else{
					String XMLRespuesta = "";
					if(comprimido.equals("0")){
						XMLRespuesta = post.getResponseBodyAsString();
//						InputStream ie = post.getResponseBodyAsStream();
//						XMLRespuesta = GetResponse(ie);
						//System.out.println("Resposta: [" + XMLRespuesta + "]");
						fileXml.archivoXML1(XMLRespuesta, "Obs_"+date+"_response.xml", true);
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
						fileXml.archivoXML1(XMLRespuesta, "Obs_"+date+"_response.xml", true);
					}
					response =  obtenerObjetoObs(XMLRespuesta);
				}
				
			}catch (Exception e) {
				e.printStackTrace();
			}
				
		return response;
	}
	
	

	public RespuestaGastos getPoliticas(String codHotel, List<String> lin){
		
		RespuestaGastos response = null;
		
			try{
				
				String date = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmmss");
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXMLGastos(codHotel,lin);
				
				fileXml.archivoXML1(xml, "Politicas_"+date+"_request.xml", true);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				
				//System.out.println(nvpXML);
				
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
						//System.out.println("Resposta: [" + XMLRespuesta + "]");
						fileXml.archivoXML1(XMLRespuesta, "Politicas_"+date+"_response.xml", true);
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
						fileXml.archivoXML1(XMLRespuesta, "Politicas_"+date+"_response.xml", true);
					}
					response =  obtenerObjeto(XMLRespuesta);
				}
				
			}catch (Exception e) {
				e.printStackTrace();
			}
				
		return response;
	}

	private RespuestaObs obtenerObjetoObs(String strXML) {

		RespuestaObs detalleHotel = (RespuestaObs)TranslateXML.xmlToClass(strXML, RespuestaObs.class);

		return detalleHotel;
	}

	private RespuestaGastos obtenerObjeto(String strXML) {

		RespuestaGastos detalleHotel = (RespuestaGastos)TranslateXML.xmlToClass(strXML, RespuestaGastos.class);

		return detalleHotel;
	}
	
	
	private String obtenerXMLObs(String claveHotel, Date entrada, Date salida){
		String xml = new String();
		
		try {			
			PeticionObs peticion = new PeticionObs();
			
			peticion.setAgencia("contravel");
			peticion.setNombre("Observaciones Hotel");
			peticion.setTipo("24");
			
			ParametrosObs param = new ParametrosObs();
			//param.setHotel("UN RESORT");
			param.setCodigoCobol(claveHotel);
			
			param.setEntrada(BasicFunctions.dateToString(entrada, "dd-MM-yyyy"));
			param.setSalida(BasicFunctions.dateToString(salida, "dd-MM-yyyy"));
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionObs.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
	

	private String obtenerXMLGastos(String claveHotel, List<String> lin){
		String xml = new String();
		
		try {			
			PeticionGastos peticion = new PeticionGastos();
			
			peticion.setAgencia("contravel");			
			peticion.setNombre("Gastos de cancelacion");
			peticion.setTipo("144");
			
			Parametros param = new Parametros();
			//param.setHotel("UN RESORT");
			DatosReserva datosRes = new DatosReserva();
			param.setIdioma("1");
			datosRes.setHotel(claveHotel);
			
			
			List<Lin> listLin = new ArrayList<Lin>();
			
			for(String valor: lin){
				Lin linea = new Lin();
				linea.setvalue(valor);
				listLin.add(linea);
			}
			
			datosRes.getLin().addAll(listLin);
			param.setDatosReserva(datosRes);
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionGastos.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
	
	public String GetResponse(InputStream ie) throws IOException{
		StringBuffer sb = new StringBuffer();
		InputStreamReader in = new InputStreamReader(ie,Charset.forName("ISO-8859-1"));
		System.out.println(in.getEncoding());
		char[] buffer = new char[4096];
		int numchars = 0;
		while ((numchars = in.read(buffer)) != -1) {
			sb.append(buffer, 0, numchars);
		}
		return sb.toString();
	}
}
