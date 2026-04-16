package com.geo.geocode;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.List;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.springframework.stereotype.Service;

import com.contravel.utils.GenericResponse;
import com.contravel.utils.TranslateXML;
import com.geo.geocode.GeocodeResponse.Result;

@Service
public class GeoCodeService {
	
	public static final Logger logger = Logger.getLogger( GeoCodeService.class );
	
	public static String METHOD_POST = "POST";
	
	public static String METHOD_GET = "GET";
	
	public static String METHOD_DELETE = "DELETE";
	
	public String apiKey = "AIzaSyDrdrh39usDl04b3D81MUHD6ESMGuDUm-w";
	
	private String TYPE_GEOCODE= "1";
	
	private String TYPE_LATLANG = "2";
	
	public List<Result> search(String nombre, int limiteDestinos){
		
		//List<DestinoGeo> destinos = new ArrayList<DestinoGeo>();
		try{
			
			//ParametersVo param = ParametersDao.searchParam("GEO_API_KEY_BACK");
//			if(param!=null){
//				apiKey = param.getParameter();
//			}
			String dest = null;
			try {
				dest = URLEncoder.encode(nombre,"UTF-8");
			} catch (UnsupportedEncodingException e1) {
				e1.printStackTrace();
			}
			GenericResponse response = invokeGeocode(dest, METHOD_GET, apiKey, TYPE_GEOCODE);
			

			if(response.getCodeError() == 200){
				GeocodeResponse georesp = (GeocodeResponse)TranslateXML.xmlToClass(response.getResponseMessage(), GeocodeResponse.class);
				
				List<Result> result = georesp.getResult();
				
				return result;
				
			}
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return null;
		
	}
	
	private synchronized GenericResponse invokeGeonames(NameValuePair[] data, String method){
		GenericResponse resp = new GenericResponse(99,"Error desconocido",true);
		try {
			//PostMethod post = new PostMethod("http://"+connection.getIp()+":"+connection.getPort()+connection.getUrlHttp()+"/GetQuoteHotelRate");
			GetMethod get = new GetMethod("http://api.geonames.org/search");
			
			//post.setRequestEntity( new StringRequestEntity(xml, "application/xml", "ISO-8859-1"));
			
			//post.setRequestBody(data);
			get.setQueryString(data);
			
			HttpClient client = new HttpClient();
			
			HttpClientParams params = new HttpClientParams();
			
			params.setConnectionManagerTimeout(1*1000);
			params.setSoTimeout(3*3000);
			
			client.setParams(params);
			
			int statuscode = client.executeMethod(get);
			
			resp.setCodeError(statuscode);
			resp.setMessage(""+get.getStatusLine());
			
			if (statuscode != HttpStatus.SC_OK) {
				logger.debug("Method failed: [" + get.getStatusLine() + "]");
			}else{
				//String xmlRespuesta = get.getResponseBodyAsString();
				InputStream ie = get.getResponseBodyAsStream();
				String xmlRespuesta = GetResponse(ie);
				
				resp.setResponseMessage(xmlRespuesta);
			}
		} catch (Exception e) {
			//throw new RuntimeException(e);
			e.printStackTrace();
		}
		
		return resp;
		
	}
	
	
	private synchronized GenericResponse invokeGeocode(String params, String method, String key, String type){
		GenericResponse resp = new GenericResponse(99,"Error desconocido",true);
		
		try{
			String url = "https://maps.googleapis.com/maps/api/geocode/xml?language=es";
			
			if(TYPE_GEOCODE.equals(type)){
				url= url +"&address="+params;
			}else if(TYPE_LATLANG.equals(type)){
				url= url +"&latlng="+params;
			}
			
			if(key != null && !key.isEmpty()){
				url= url +"&key="+key;
			}
			URL servletURL = new URL(url);
			
			HttpsURLConnection httpsConn = (HttpsURLConnection) servletURL.openConnection();
			
//			httpsConn.setRequestProperty("Accept", "application/xml");
//			httpsConn.setRequestProperty("Api-Key",connection.getUser());
//			httpsConn.setRequestProperty("X-Signature",signature);
			//httpsConn.setRequestProperty("X-Originating-Ip",search.getIpCliente());
//			httpsConn.setRequestProperty("Content-Type","application/xml");

			//System.out.println(xml);
			httpsConn.setHostnameVerifier(new HostnameVerifier() {
        	    public boolean verify(String hostname, SSLSession session)  {  
        		return true;
        	    }
        	});
			
			if (METHOD_GET.equals(method)){
				//wout.write(params);
			}else if (METHOD_DELETE.equals(method)){
				//wout.write(params);
				httpsConn.setRequestMethod(method);
			}
			
			int code = httpsConn.getResponseCode();
			String respMessage = httpsConn.getResponseMessage();
			//post.getStatusLine();
			resp.setCodeError(code);
			resp.setMessage(respMessage);
			
			InputStream ie = null;
			if(code == 200){
				logger.debug(respMessage+" "+params);
				ie = httpsConn.getInputStream();
			}else{
				ie = httpsConn.getErrorStream();
				if(httpsConn.getHeaderFields()!=null){
					resp.setResponseMessage2(httpsConn.getHeaderFields().toString());
					logger.debug(respMessage+" "+params);
					logger.debug(resp.getResponseMessage2());
				}
			}
			
			String XMLResponse = GetResponse(ie);
			
			//System.out.println(XMLResponse);
			
			resp.setResponseMessage(XMLResponse);
			
			httpsConn.disconnect();
			
			
			
		}catch(Exception e){
			logger.error(e.getMessage(),e);
		}
		logger.debug("busqueda geocode:"+params);
		return resp;
	}
	
	 public String GetResponse(InputStream ie) throws IOException{
        StringBuffer sb = new StringBuffer();

        Reader in = new InputStreamReader(ie, "UTF8");

        char[] buffer = new char[4096];
        int numchars = 0;

        while ((numchars = in.read(buffer)) != -1) {
            sb.append(buffer, 0, numchars);
        }
        
        return sb.toString();
    }

}
