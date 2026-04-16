package com.contravel.service.dao.restel;

import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPInputStream;

import javax.servlet.http.HttpSession;



import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.globalizer.restel.reserva.Lin;
import com.contravel.globalizer.restel.reserva.ParametrosReserva;
import com.contravel.globalizer.restel.reserva.PeticionReserva;
import com.contravel.globalizer.restel.reserva.Res;
import com.contravel.globalizer.restel.reserva.output.RespuestaReserva;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class ReservaRestelDao{
	
	public static final Logger logger = Logger.getLogger(ReservaRestelDao.class);
	
	private static final String URL = "http://xml.hotelresb2b.com/xml/listen_xml.jsp";

	private static Map<String, String> parametros;
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	private FileHelperXML fileXml = null;
	
	private UsuarioSesion usuario = null;
	
	private String comprimido = "0";
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		ReservaRestelDao search = new ReservaRestelDao();

		List<String> lista = new ArrayList<String>();
		
		lista.add("DU#1#TB#57.04#0#OB#OK#20141012#20141013#DO#1-1#1237720:4216536:4634257:2,1#");
		lista.add("DB#2#TB#114.08#0#OB#OK#20141012#20141013#DO#2-0#1237720:4216536:4634257:2,1#");
		
		try {
			HuespedInfo info = new HuespedInfo();
			search.makeReserva(info,null, lista);
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public ReservaRestelDao(){
		Map<String, HTSConexionesVo> conexiones = VariablesApp.getConexiones();
		HTSConexionesVo values = conexiones.get("CONEXION_RS");
		parametros = values.getMapParams();
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlRestel/");
		
		HttpSession session = FacesContextUtils.getSession();

		Object usu = session.getAttribute("usuarioSesionForm");
		if(usu != null){
			usuario = (UsuarioSesion)usu;
		}
		
	}
	
	public RespuestaReserva makeReserva(HuespedInfo info, HotelBean hotel, List<String> linList){
		
		RespuestaReserva response = null;
		
			try{
				PostMethod post = new PostMethod(URL);
				
				
				String xml = obtenerXML(info, hotel, linList);
				String fileRequest = "MakeReservationRestel_"+usuario.getUsuario()+"_"+BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd-HHmmss")+"_request.xml";
				fileXml.archivoXML1(xml, fileRequest, true);
				info.getSearch().getSearchFiles().add(fileRequest);
				
				NameValuePair codigousu = new NameValuePair("codigousu", parametros.get("codigousu"));
				NameValuePair nvpClausu = new NameValuePair("clausu",parametros.get("clausu"));
				NameValuePair nvpAfiliacio = new NameValuePair("afiliacio",parametros.get("afiliacio"));
				NameValuePair nvpSecacc = new NameValuePair("secacc",parametros.get("secacc"));
				NameValuePair nvpXML = new NameValuePair("xml",xml);
				
				post.setRequestBody(new NameValuePair[] {codigousu,nvpClausu,nvpAfiliacio,nvpSecacc,nvpXML});
				
				HttpClient client = new HttpClient();
				
				HttpClientParams params = new HttpClientParams();
				
				params.setConnectionManagerTimeout(10*1000);
				params.setSoTimeout(65*1000);
				
				client.setParams(params);
				
				int statuscode = client.executeMethod(post);
				
				if (statuscode != HttpStatus.SC_OK) {
					logger.debug("Method failed: [" + post.getStatusLine() + "]");
				}
				else{
					String XMLRespuesta = "";
					if(comprimido.equals("0")){
						XMLRespuesta = post.getResponseBodyAsString();
						logger.debug("Resposta: [" + XMLRespuesta + "]");
					}
					else{
						//Se obtiene la respuesta y se descomprime directamente usando las
						// clases que hay dentro de java.util.zip
						GZIPInputStream gzipin = new GZIPInputStream(post.getResponseBodyAsStream());
						ObjectInputStream ois = new ObjectInputStream(gzipin);
						Object o = ois.readObject();
						XMLRespuesta = (String)o;
						logger.debug("Resposta Comp: [" + XMLRespuesta + "]");
					}
					String fileResponse = "MakeReservationRestel_"+usuario.getUsuario()+"_"+BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "ddHHmmss")+"_response.xml";
					fileXml.archivoXML1(XMLRespuesta, fileResponse, true);
					info.getSearch().getSearchFiles().add(fileResponse);
					
					response =  obtenerObjeto(XMLRespuesta);
				}
				
			}catch (Exception e) {
				e.printStackTrace();
			}
				
		return response;
	}
	
	
	private RespuestaReserva obtenerObjeto(String strXML) {

		RespuestaReserva response = (RespuestaReserva)TranslateXML.xmlToClass(strXML, RespuestaReserva.class);

		return response;
	}
	
	
	private String obtenerXML(HuespedInfo info, HotelBean hotel, List<String> linList){
		String xml = new String();
		
		try {			
			PeticionReserva peticion = new PeticionReserva();
			
			peticion.setAgencia("Contravel");
			peticion.setNombre("Reservacion Hotel");
			peticion.setTipo("202");
			
			ParametrosReserva param = new ParametrosReserva();
			//param.setHotel("UN RESORT");
			param.setCodigoHotel(hotel.getIdHotel());
			param.setNombreCliente(info.getNombre()+" "+info.getApellido());
			param.setObservaciones("");
			param.setFormaPago("44");
			if(!"44".equals(info.getFormaPago())){
				param.setFormaPago(info.getFormaPago());
			}
			
			Res datosRes = new Res();
			
			for(String valor : linList){
				Lin lin = new Lin();
				lin.setvalue(valor);
				datosRes.getLin().add(lin);
			}
			
			param.setRes(datosRes);
			
			peticion.setParametros(param);
			
			xml = TranslateXML.classToXML(peticion, PeticionReserva.class);
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
