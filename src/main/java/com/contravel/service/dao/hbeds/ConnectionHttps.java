package com.contravel.service.dao.hbeds;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;

import org.apache.commons.codec.digest.DigestUtils;
import org.apache.log4j.Logger;

import com.contravel.common.utils.GenericResponse;
import com.contravel.lang.ConnectionData;
import com.contravel.lang.VariablesApp;

public class ConnectionHttps {

	protected ConnectionData connection;
	
	public static final Logger logger = Logger.getLogger(ConnectionHttps.class);
	
	public static String METHOD_POST = "POST";
	
	public static String METHOD_GET = "GET";
	
	public static String METHOD_DELETE = "DELETE";
	
	public ConnectionHttps(){
		if(connection == null){
			connection = VariablesApp.getConnectHb();
		}
	}
	
	protected GenericResponse invoke(String urlHttps, String params, String xml, String method, String ip){
		GenericResponse resp = new GenericResponse(99,"Error desconocido",true);
		
		try{
			
			if(connection == null){
				connection = VariablesApp.getConnectHb();
			}
			
			URL servletURL = new URL(urlHttps+params);
			
			String sharedSecret = connection.getPassword();
			
			String data = connection.getUser() + sharedSecret + (System.currentTimeMillis() / 1000);
			//String signature0 = BasicFunctions.sha256Hex(data);
			String signature = DigestUtils.sha256Hex(data);
			
			HttpsURLConnection httpsConn = (HttpsURLConnection) servletURL.openConnection();
			
			httpsConn.setRequestProperty("Accept", "application/xml");
			httpsConn.setRequestProperty("Api-Key",connection.getUser());
			httpsConn.setRequestProperty("X-Signature",signature);
			if(ip!=null && !ip.isEmpty()){
				httpsConn.setRequestProperty("X-Originating-Ip",ip);
				//httpsConn.setRequestProperty("Accept-Encoding","gzip");
			}
			httpsConn.setRequestProperty("Content-Type","application/xml");

			//System.out.println(xml);
			httpsConn.setHostnameVerifier(new HostnameVerifier() {
        	    public boolean verify(String hostname, SSLSession session)  {  
        		return true;
        	    }
        	});
			
			//wout.write(URLEncoder.encode(xml, "UTF-8"));
			//httpsConn.setConnectTimeout(40*1000);
			
//			System.out.println("TimeOutConnection:"+httpsConn.getConnectTimeout());
//			System.out.println("TimeOut:"+httpsConn.getReadTimeout());
			
			if(METHOD_POST.equals(method)){
				
				httpsConn.setRequestMethod(method);
				httpsConn.setDoOutput(true);
				httpsConn.setDoInput(true);
				
				OutputStream sout = httpsConn.getOutputStream();
				Writer wout = new OutputStreamWriter(sout);
				
				wout.write(xml);
				
				wout.flush();
				wout.close();
			}else if (METHOD_GET.equals(method)){
				httpsConn.setRequestMethod(method);
				httpsConn.setDoInput(true);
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
				ie = httpsConn.getInputStream();
				resp.setResponseMessage2(httpsConn.getHeaderFields().toString());
			}else{
				ie = httpsConn.getErrorStream();
				if(httpsConn.getHeaderFields()!=null){
					resp.setResponseMessage2(httpsConn.getHeaderFields().toString());
					logger.debug(resp.getMessage());
					logger.debug(resp.getResponseMessage2());
				}
			}
			
			String XMLResponse = GetResponse(ie);
			
			resp.setResponseMessage(XMLResponse);
			
			httpsConn.disconnect();
			
		}catch(Exception e){
			logger.error(e.getMessage(),e);
			resp.setResponseMessage("error");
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
