package com.contravel.service.mpago;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;

import com.contravel.common.utils.GenericResponse;
import com.contravel.lang.ConnectionData;
public class ConnectionServicePago {

	protected ConnectionData connection;
	
	public static final Logger logger = Logger.getLogger(ConnectionServicePago.class);
	
	public static String METHOD_POST = "POST";
	
	public static String METHOD_GET = "GET";
	
	public static String METHOD_DELETE = "DELETE";
	
	public static String URL_SERVICE_SERVLET = "/servlet/InfoPagoServlet";
	
	public ConnectionServicePago(){
		
	}
	
	public GenericResponse invoke(String urlHttp, NameValuePair[] params, String method){
		PostMethod post = null;
		GenericResponse response = new GenericResponse();
		response.setCodeError(99);
		response.setResponseMessage("Error desconocido");
		try{
			
			post = new PostMethod(urlHttp);
			
			post.setRequestBody(params);
			
			HttpClient client = new HttpClient();
			
			HttpClientParams httpParams = new HttpClientParams();
			httpParams.setConnectionManagerTimeout(20*1000);
			httpParams.setSoTimeout(60*1000);
			client.setParams(httpParams);
			
			int statuscode = client.executeMethod(post);
			
			if (statuscode == HttpStatus.SC_OK) {
				response.setCodeError(statuscode);
				String urlRespuesta = post.getResponseBodyAsString();
				
				if(urlRespuesta!=null && !urlRespuesta.isEmpty()){
					response.setMessage(urlRespuesta);
				}
				
			}else if (statuscode == HttpStatus.SC_BAD_REQUEST) {
				response.setCodeError(statuscode);
			}
			
			
		}catch(Exception e){
			logger.error("Error en obtener urlpago",e);
			response.setResponseMessage("Error desconocido");
		}
		return response;
	}

}
