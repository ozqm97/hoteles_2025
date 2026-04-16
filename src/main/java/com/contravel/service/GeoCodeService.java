package com.contravel.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.Serializable;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

import org.apache.log4j.Logger;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.Marker;

import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.GenericResponse;
import com.contravel.database.params.ParametersDao;
import com.contravel.database.params.ParametersVo;
import com.geo.geocode.GeocodeResponse;
import com.geo.geocode.GeocodeResponse.Result;

public class GeoCodeService implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public static final Logger logger = Logger.getLogger(GeoCodeService.class);
	
	public static String METHOD_POST = "POST";
	
	public static String METHOD_GET = "GET";
	
	public static String METHOD_DELETE = "DELETE";
	
	public String apiKey;
	
	public GeoCodeService(){
		ParametersVo param = ParametersDao.searchParam("GEO_API_KEY_BACK");
		if(param!=null){
			apiKey = param.getParameter();
		}
	}
	
	public GenericResponse getDestino(String destino){
		
		//https://maps.googleapis.com/maps/api/geocode/xml?&address=tulum
		List<Marker> markers = new ArrayList<Marker>();
		String dest = null;
		try {
			dest = URLEncoder.encode(destino,"UTF-8");
		} catch (UnsupportedEncodingException e1) {
			e1.printStackTrace();
		}
//		String dest = StringEscapeUtils.escapeHtml(destino);
//		dest = dest.replaceAll(" ", "%20");
		GenericResponse resp = invoke(dest, METHOD_GET,apiKey);
		
		if(resp.getCodeError() == 200){
			String xml = resp.getResponseMessage();
			GeocodeResponse georesp = (GeocodeResponse)TranslateXML.xmlToClass(xml, GeocodeResponse.class);
			
			List<Result> result = georesp.getResult();
			if("OVER_QUERY_LIMIT".equalsIgnoreCase(georesp.getStatus())){
				resp.setCodeError(801);
			}
			if("REQUEST_DENIED".equalsIgnoreCase(georesp.getStatus())){
				logger.debug(xml);
			}
			
			if(result != null){
				for(Result res : result){
					LatLng latLon = new LatLng(res.getGeometry().getLocation().getLat(), res.getGeometry().getLocation().getLng());
					Marker marker = new Marker(latLon,res.getFormattedAddress());
					
					markers.add(marker);
				}
				resp.setObjectResponse(markers);
			}
		
		}else if(resp.getCodeError() == 403){
			try{
				String xml = resp.getResponseMessage();
				GeocodeResponse georesp = (GeocodeResponse)TranslateXML.xmlToClass(xml, GeocodeResponse.class);
				if("OVER_QUERY_LIMIT".equalsIgnoreCase(georesp.getStatus())){
					resp.setCodeError(801);
				}
			}catch(Exception e){
				e.printStackTrace();
			}
		}
		return resp;
	}
	
	private synchronized GenericResponse invoke(String params, String method, String key){
		GenericResponse resp = new GenericResponse(99,"Error desconocido",true);
		
		try{
			
			String url = "https://maps.googleapis.com/maps/api/geocode/xml?language=es&address="+params;
			System.out.println(url);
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
