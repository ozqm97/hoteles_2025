package com.contravel.service.dao.hoteldo;

import java.io.Serializable;
import java.net.URL;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.axis.message.MessageElement;
import org.apache.log4j.Logger;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.tempuri.AffiliateServiceLocator;
import org.tempuri.BasicHttpBinding_IAffiliateServiceStub;
import org.tempuri.CancelItineraryHotelResponseCancelItineraryHotelResult;
import org.tempuri.IAffiliateService;
import org.tempuri.xml.hd.book.reservation.Bookings;
import org.tempuri.xml.hd.book.reservation.booking.Booking;
import org.tempuri.xml.hd.cancellation.Book;
import org.tempuri.xml.hd.cancellation.RequestCancellation;
import org.tempuri.xml.hd.cancellation.ResponseBook;
import org.tempuri.xml.hd.hotelraterules.HotelRateRules;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.data.RateRulesResquest;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.globalizer.hoteldo.cancel.output.CancelItineraryHotelResult;
import com.contravel.lang.VariablesApp;
import com.contravel.lang.ConnectionData;

public class CancelarReservaHotelDo implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4455325306348870934L;

	public static final Logger logger = Logger.getLogger(CancelarReservaHotelDo.class);
	
	private ConnectionData connection;
	
	private static Remote client = null;
	
	private FileHelperXML fileXml = null;
	
	public CancelarReservaHotelDo(){
		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHoteldo/");
	}


	public Remote getClent(){
		try{
			if(connection == null){
				connection = VariablesApp.getConnectHd();
			}
			if(client == null){
				AffiliateServiceLocator locator = new AffiliateServiceLocator();
				String url = connection.getIp()+connection.getSID();
				IAffiliateService engine = locator.getBasicHttpBinding_IAffiliateService(new URL(url));
				
				client = engine;
				return engine;
			}else{
				return client;
			}
		}catch(Throwable t){
			return null;
		}
	}
	
	public ResponseBook executeAction(Bookings infoRes,  UsuarioSesion usuario){
		ResponseBook info = null;
		try{
			info = invoke(infoRes, usuario);
			return info;
		}catch(Exception e){
			logger.debug(e);
			e.printStackTrace();
		}
		return info;
	}
	
	private ResponseBook invoke(Bookings reservas, UsuarioSesion usuario) {
		ResponseBook responseBook = null;
		
		try{
			
			Map<String, Booking> mapBook = new HashMap<String, Booking>();
			
			for(Booking book : reservas.getBooking()){
				if(!mapBook.containsKey(book.getBookingId())){
					mapBook.put(book.getBookingId(), book);
				}
			}
			
			for(Booking book : mapBook.values()){
				String idbook = book.getBookingId();
				connection = VariablesApp.getConnectHd();
				RequestCancellation request = new RequestCancellation();
				request.setA(connection.getUser());
				request.setLanguage("ESP");
				request.setBn(idbook);
				request.setC("PE");
				request.setCo("MX");
				request.setIp(usuario.getIpLocal());
				request.setRc("CANCELACION HOTEL XML");
				request.setUser(usuario.getUsuario());
				RestTemplate template = new RestTemplate();
				HttpHeaders requestHeaders = new HttpHeaders();
				requestHeaders.setContentType(MediaType.APPLICATION_JSON);
				requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
				HttpEntity<RequestCancellation> requestEntity = new HttpEntity<>(request, requestHeaders);
				ResponseEntity<ResponseBook> response = template.exchange(
						VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL")
								+ "/rest/cancelItineraryHotel",
						HttpMethod.POST, requestEntity, new ParameterizedTypeReference<ResponseBook>() {
						});
				responseBook = response.getBody();
			}
			
		}catch(Exception e){
			logger.error("Error al cancelar reserva",e);
		}
		
		return responseBook;
		
	}
	
	public static void main(String[] args) {
		String msgXML = "<CancelItineraryHotelResult><Book><affiliate>CONTRAXML</affiliate><number>25183375</number><consecutive>1</consecutive><status>CA</status><amount>0</amount><currency>PE</currency></Book></CancelItineraryHotelResult>";
		CancelItineraryHotelResult result = (CancelItineraryHotelResult)TranslateXML.xmlToClass(msgXML, CancelItineraryHotelResult.class);
		
		System.out.println(result);
	}
	
}
