package com.contravel.service;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;

import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.GenericResponse;
import com.geo.geoservice.GeoPlugin;


public class IpCountryService {
	
	public static final Logger logger = Logger.getLogger( IpCountryService.class );
	
	public static String METHOD_POST = "POST";
	
	public static String METHOD_GET = "GET";
	
	public static String METHOD_DELETE = "DELETE";
	
	public String searchCountry(String ip){
		
		try{
			NameValuePair q = new NameValuePair("ip", ip);
			
			NameValuePair[] values = new NameValuePair[]{q};
			
			GenericResponse response = invoke(values, METHOD_GET);
			
			GeoPlugin geoservice = null;
			
			if(response.getCodeError() == 200){
				geoservice = (GeoPlugin)TranslateXML.xmlToClass(response.getResponseMessage(), GeoPlugin.class);
				if(geoservice!= null && geoservice.getGeopluginCountryCode()!=null && !geoservice.getGeopluginCountryCode().isEmpty()){
					return geoservice.getGeopluginCountryCode();
				}else{
					logger.error("No se obtuvo el pais de :"+ ip);
				}
				
			}else{
				logger.error("No se pudo obtener el pais de :"+ ip);
			}
			
			
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return "MX";
		
	}
	
	
	
	
	private synchronized GenericResponse invoke(NameValuePair[] data, String method){
		GenericResponse resp = new GenericResponse(99,"Error desconocido",true);
		try {
			//PostMethod post = new PostMethod("http://"+connection.getIp()+":"+connection.getPort()+connection.getUrlHttp()+"/GetQuoteHotelRate");
			GetMethod get = new GetMethod("http://www.geoplugin.net/xml.gp");
			
			//post.setRequestEntity( new StringRequestEntity(xml, "application/xml", "ISO-8859-1"));
			
			//post.setRequestBody(data);
			get.setQueryString(data);
			
			HttpClient client = new HttpClient();
			
			HttpClientParams params = new HttpClientParams();
			
			params.setConnectionManagerTimeout(1*1000);
			params.setSoTimeout(3*5000);
			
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
