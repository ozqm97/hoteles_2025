package com.contravel.service.dao.hbeds;

import java.net.URLEncoder;
import java.util.Date;

import org.apache.log4j.Logger;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.globalizer.hotelbeds.ratecomments.RateCommentDetailsRS;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class CommentsDetailHotelBedsDao extends ConnectionHttps{
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(CommentsDetailHotelBedsDao.class);
	
	private FileHelperXML fileXml = null;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		//HotelDetailHotelBedsDao search = new HotelDetailHotelBedsDao();
		
		//search.getDetails("723991");
	}
	
	public CommentsDetailHotelBedsDao(){

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
	}

	public RateCommentDetailsRS getCommentsDetails(String cityId, String commentId, SearchVo search){
		RateCommentDetailsRS detail = null;
		try{
			
			DatosGeneralesManaged dataGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
			
			UsuarioSesion usuario = dataGenerales.getFormBeanUser();
			String user = usuario.getUsuario();
			
			String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "_dd_HHmm").toUpperCase();
			
			String commentStr = commentId.replace("|", "_");
			
			String xmlRequest = obtenerXML(commentId,search.getCheckIn());
			
			String urlHttps = connection.getIp()+connection.getUrlHttp();
			
			fileXml.archivoXML1(urlHttps+xmlRequest, "Comments_"+user+"_"+cityId+"_"+commentStr+fecha+"_RQ.txt", true);
			
			GenericResponse xmlResponse = invoke(urlHttps, xmlRequest, "", METHOD_GET, search.getIpLocal());
			
			fileXml.archivoXML1(xmlResponse.getResponseMessage(), "Comments_"+user+"_"+cityId+"_"+commentStr+fecha+"_RS.xml", true);
			
				
			detail = (RateCommentDetailsRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), RateCommentDetailsRS.class);
			
			
		}catch (Exception e) {
			e.printStackTrace();
			return null;
		}
				
		return detail;
	}

	private String obtenerXML(String codigo,Date date){
		String xml = "";
		
		//https://api.test.hotelbeds.com/hotel-content-api/1.0/hotels/7747?language=CAS&useSecondaryLanguage=false
		try {			
			String dateStr = BasicFunctions.dateToString(date, "yyyy-MM-dd");
			codigo = URLEncoder.encode(codigo, "UTF-8");
			xml = "/types/ratecommentdetails?code="+codigo+"&fields=all&date="+dateStr+"&language=CAS&from=1&to=100";
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
