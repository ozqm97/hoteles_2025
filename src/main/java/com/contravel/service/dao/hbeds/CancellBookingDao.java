package com.contravel.service.dao.hbeds;

import java.util.Date;

import org.apache.log4j.Logger;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.SearchVo;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.globalizer.hotelbeds.cancel.BookingCancellationRS;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class CancellBookingDao extends ConnectionHttps{
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(CancellBookingDao.class);
	
	private FileHelperXML fileXml = null;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		//HotelDetailHotelBedsDao search = new HotelDetailHotelBedsDao();
		
		//search.getDetails("723991");
	}
	
	public CancellBookingDao(){

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
	}

	public GenericResponse executeAction(HConReservationsVo reserva, String user){
		
		try{
			
			String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmm").toUpperCase();
			
			String xmlRequest = obtenerXML(reserva);
			
			String urlHttps = connection.getIp()+connection.getSID()+"/bookings";
			
			SearchVo search = new SearchVo();
			//search.setIpCliente(ipCliente)
			
			GenericResponse xmlResponse = invoke(urlHttps, xmlRequest, "", "DELETE", null);
			
			fileXml.archivoXML1(xmlResponse.getResponseMessage(), "Cancel_"+user+"_"+reserva.getCveReservacion()+"_"+fecha+"_resp.xml", true);
			
			if(xmlResponse.getResponseMessage()!= null){
				BookingCancellationRS cancel = (BookingCancellationRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), BookingCancellationRS.class);
				xmlResponse.setObjectResponse(cancel);
			}
			
			return xmlResponse;
			
		}catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	private String obtenerXML(HConReservationsVo reserva){
		String xml = "";
		
		//https://api.test.hotelbeds.com/hotel-content-api/1.0/hotels/7747?language=CAS&useSecondaryLanguage=false
		try {			
			
			xml = "/"+reserva.getCveReservacion()+"?cancellationFlag=CANCELLATION&language=CAS";
			//xml = "/"+reserva.getCveReservacion()+"?cancellationFlag=SIMULATION&language=CAS";
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
