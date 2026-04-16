package com.contravel.service.dao.restel;

import java.util.Map;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.bono.ParametrosBono;
import com.contravel.globalizer.restel.bono.PeticionBono;
import com.contravel.globalizer.restel.bono.output.ParametrosRespBono;
import com.contravel.globalizer.restel.bono.output.Reserva;
import com.contravel.globalizer.restel.bono.output.RespuestaBono;
import com.contravel.lang.VariablesApp;

public class BonoRestelDao{
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(BonoRestelDao.class);
	
	private static FileHelperXML fileXml;
	
//	public static void main(String[] args) {
////		String[] var = {"appContext.xml","jdbcContext.xml"};
////		appCtx = new ClassPathXmlApplicationContext( var );
//		BonoRestelDao search = new BonoRestelDao(false);
//		
//		parametros = new HashMap<String, String>();
//		parametros.put("codigousu", "FPDB");
//		parametros.put("clausu", "xml460613");
//		parametros.put("afiliacio", "RS");
//		parametros.put("secacc", "81657");
//		parametros.put("codusu", "C07891");
//		fileXml = new FileHelperXML("C:\\softw\\app\\contravel\\hotelesX\\archivos\\xmlRestel\\");
//		
//		
//		Reserva reserva = search.getBono("21156193");
//		
//		FileHelperXML f = new FileHelperXML("G:\\tmp\\");
////		String bono = search.generaBono(reserva, "cancelacion", "060001");
////		f.archivoXML1(bono, "bonotest.html",true);
//		
//		
//	}
	
	public BonoRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
	}
	
	public BonoRestelDao(boolean validaConexion){
		if(validaConexion){
			Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
			HTSConexionesVo values = conexiones.get("CONEXION_RS");
			parametros = values.getMapParams();
			fileXml = new FileHelperXML("/softw/app/contravel/hotelesX/archivos/xmlRestel/");
		}	
	}

	public Reserva getBono(String codigoCobol){

		Reserva resp = new Reserva();

		
			try{
				PostMethod post = new PostMethod(URL);
				
				String xml = obtenerXML(codigoCobol);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				fileXml.archivoXML1(xml, "consultaBono_"+codigoCobol+".xml",true);
				
				
				HttpClient client = new HttpClient();
				
				HttpClientParams params = new HttpClientParams();
				
				params.setConnectionManagerTimeout(3*1000);
				params.setSoTimeout(30*1000);
				
				client.setParams(params);
				
				//client.executeMethod(post);
				
				int statuscode = client.executeMethod(post);
				
				if (statuscode != HttpStatus.SC_OK) {
					System.out.println("Method failed: [" + post.getStatusLine() + "]");
					fileXml.archivoXML1("Respuesta fallida: [" + post.getStatusLine() + "]", "responseBono_"+codigoCobol+".xml",true);
				}
				else{
					String XMLRespuesta = "";
//					if(sComprimido.equals("0")){
					XMLRespuesta = post.getResponseBodyAsString();
					fileXml.archivoXML1(XMLRespuesta, "responseBono_"+codigoCobol+".xml",true);
//					}
//					else{
//						//Se obtiene la respuesta y se descomprime directamente usando las
//						// clases que hay dentro de java.util.zip
//						GZIPInputStream gzipin = new
//						GZIPInputStream(post.getResponseBodyAsStream());
//						ObjectInputStream ois = new ObjectInputStream(gzipin);
//						Object o = ois.readObject();
//						XMLRespuesta = (String)o;
//						System.out.println("Resposta: [" + XMLRespuesta + "]");
//					}
					resp =  obtenerObjeto(XMLRespuesta);
					
				}
				
				
			}catch (Exception e) {
				e.printStackTrace();
				return null;
			}
				
		return resp;
	}
	
//	public String generaBono(Reserva reserva, String msgCan, String ref){
//		
//		try{
//			List<String> lineas = fileXml.readFileLines("plantillas\\Bono.html");
//			int i = -1;
//			
//			lineas.set(i+55,String.format(lineas.get(i+55), reserva.getHotelDatos().getHotNombre())); // nombre hotel
//			lineas.set(i+56,String.format(lineas.get(i+56), reserva.getLocalizadorLargo())); // record localizador
//			lineas.set(i+59,String.format(lineas.get(i+59), reserva.getLocalizadorCorto())); // record CORTO
//			lineas.set(i+69,String.format(lineas.get(i+69), reserva.getTitular().getTitNombre())); // NOMBRE huesped
//			lineas.set(i+70,String.format(lineas.get(i+70), ref)); // referencia de la agencia
//			
//			
//			StringBuffer sb = new StringBuffer();
//			
//			String lineaHab = "<td align=\"center\" class=\"tableServiciosSinFondo\"><span	class=\"texto\">&nbsp;%s</span></td>";
//			
//			for(Linea lin :reserva.getLineas().getLinea()){
//				sb.append("<tr>"+String.format(lineaHab, lin.getLinFecha()));
//				sb.append(String.format(lineaHab, lin.getLinFecha2()));
//				sb.append(String.format(lineaHab, lin.getLinTipoHabitaciones()));
//				sb.append(String.format(lineaHab, lin.getLinNHabitaciones()));
//				sb.append(String.format(lineaHab, lin.getLinAdultos()));			
//				sb.append(String.format(lineaHab, lin.getLinNinos())+"</tr>");
//			}
//			
//			lineas.set(i+106,String.format(lineas.get(i+106), sb.toString())); // habitaciones
//			lineas.set(i+119,String.format(lineas.get(i+119), reserva.getObservaciones())); // observaciones
//			lineas.set(i+150,String.format(lineas.get(i+150), reserva.getHotelDatos().getHotCodcobol())); // record para la imagen
//			lineas.set(i+165,String.format(lineas.get(i+165), reserva.getHotelDatos().getHotNombre())); // nombre hotel
//			lineas.set(i+176 ,String.format(lineas.get(i+176), reserva.getHotelDatos().getHotDireccion())); // direccion
//			lineas.set(i+187 ,String.format(lineas.get(i+187), reserva.getHotelDatos().getHotPoblacion())); // poblacion
//			
//			//lineas.set(176 ,String.format(lineas.get(176), reserva.getHotelDatos().); // pais
//			lineas.set(i+211 ,String.format(lineas.get(i+211), reserva.getHotelDatos().getHotTelefono()));
//			lineas.set(i+231 ,String.format(lineas.get(i+231), reserva.getHotelDatos().getHotDescripciones()));
//			lineas.set(i+234 ,String.format(lineas.get(i+234), reserva.getHotelDatos().getHotComoLlegar()));
//			lineas.set(i+247 ,String.format(lineas.get(i+247), msgCan));  // politica de cancelacion
//			
//			StringBuffer bono = new StringBuffer();
//			for(String lin :lineas){
//				bono.append(lin);
//			}
//			
//			fileXml.archivoXML1(bono.toString(), "bonos\\bonoRs_"+reserva.getLocalizadorLargo()+".html",false);
//			
//			return bono.toString();
//			
//		}catch(Exception e){
//			logger.debug("No se pudo crear el bono",e);
//		}
//		
//		return null;
//	}


	private Reserva obtenerObjeto(String strXML) {
		
		try{
			RespuestaBono detalleHotel = (RespuestaBono)TranslateXML.xmlToClass(strXML, RespuestaBono.class);
			
			ParametrosRespBono params = detalleHotel.getParametros();
			
			Reserva reserva = params.getReserva();
			
			return reserva;
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return null;
		
	}

	private String obtenerXML(String codigo){
		String xml = new String();
		
		try {
			PeticionBono peticion = new PeticionBono();
			
			peticion.setAgencia("contravel");
			peticion.setNombre("Peticion de bono");
			peticion.setTipo("12");
			
			ParametrosBono param = new ParametrosBono();
			param.setLocalizador(codigo);
			param.setIdioma("1");
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionBono.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}	
}
