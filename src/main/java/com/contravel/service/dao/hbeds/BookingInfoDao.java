package com.contravel.service.dao.hbeds;

import java.text.ParseException;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailAux;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailRS;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingListRS;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class BookingInfoDao extends ConnectionHttps{
	
	public static ClassPathXmlApplicationContext appCtx = null;
	
	public static final Logger logger = Logger.getLogger(BookingInfoDao.class);
	
	private FileHelperXML fileXml = null;
	
	private UsuarioSesion usuario = null;
	
	private DatosGeneralesManaged datosGenerales = null;
	
	public static void main(String[] args) {
		String[] var = {"appContext.xml","jdbcContext.xml"};
		appCtx = new ClassPathXmlApplicationContext( var );
		
		//HotelDetailHotelBedsDao search = new HotelDetailHotelBedsDao();
		
		//search.getDetails("723991");
		
		
		BookingInfoDao info = new BookingInfoDao(true);
		
		try {
			
			info.getReservaList(BasicFunctions.stringToDate("10-07-2017", "dd-MM-yyyy"), BasicFunctions.stringToDate("11-07-2017", "dd-MM-yyyy"));
			
		} catch (ParseException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public BookingInfoDao(boolean mock){

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
		//datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		
		usuario = new UsuarioSesion();
		usuario.setUsuario("prueba");
	}
	
	public BookingInfoDao(){

		fileXml = new FileHelperXML(VariablesApp.getRutaXML()+"xmlHotelBeds/");
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		
		usuario = datosGenerales.getFormBeanUser();
	}

	public BookingDetailRS getReservaInfo(String reserva){
		
		try{
			
			
			String user = usuario.getUsuario();
			
			String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmm").toUpperCase();
			
			String xmlRequest = obtenerXML(reserva);
			
			String urlHttps = connection.getIp()+connection.getSID()+"/bookings";
			
			SearchVo search = new SearchVo();
			//search.setIpCliente(ipCliente)
			
			GenericResponse xmlResponse = invoke(urlHttps, xmlRequest, "", METHOD_GET, null);
			
			fileXml.archivoXML1(xmlResponse.getResponseMessage(), "InfoReserva_"+user+"_"+reserva+"_"+fecha+"_RS.xml", true);
			
			//if(xmlResponse != null){
				
				BookingDetailRS detail = (BookingDetailRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), BookingDetailRS.class);
				
				//List<HotelBean> hotelList = getHotels(avail, search);
				
				//resp.addAll(detail);
				return detail;
				
//			}else{
//				return null;
//			}
			
		}catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}
	
	public List<Booking> getReservaList(Date start, Date end){
		
		try{
			
			String user = usuario.getUsuario();
			
			String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmm").toUpperCase();
			
			String xmlRequest = "?start="+BasicFunctions.dateToString(start, "yyyy-MM-dd")+"&end="+BasicFunctions.dateToString(end, "yyyy-MM-dd")+"&filterType=CREATION&status=CONFIRMED&from=1&to=25";
			
			String urlHttps = connection.getIp()+connection.getSID()+"/bookings";
			
			SearchVo search = new SearchVo();
			//search.setIpCliente(ipCliente)
			logger.debug(urlHttps+xmlRequest);
			
			GenericResponse xmlResponse = invoke(urlHttps, xmlRequest, "", METHOD_GET, null);
			
			fileXml.archivoXML1(xmlResponse.getResponseMessage(), "ListBookings_"+user+"_"+fecha+"_RS.xml", true);
			
			BookingListRS detail = (BookingListRS) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), BookingListRS.class);
			
			if(detail!=null && detail.getBookings() != null && detail.getBookings().getTotal() > 0){
				
				return detail.getBookings().getBooking();
				
			}
			
		}catch (Exception e) {
			e.printStackTrace();
			
		}
		return null;
	}
	
	
	/**
	 * Metodo creado para combinar BookDetailRS, pero con la clase de BookingRS
	 * @param reserva
	 * @return
	 */
	
	public Booking getBookInfoAux(String reserva){
		
		try{
			
			
			String user = usuario.getUsuario();
			
			String fecha = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "dd_HHmm").toUpperCase();
			
			String xmlRequest = obtenerXML(reserva);
			
			String urlHttps = connection.getIp()+connection.getSID()+"/bookings";
			
			SearchVo search = new SearchVo();
			//search.setIpCliente(ipCliente)
			logger.debug(urlHttps+xmlRequest);
			
			GenericResponse xmlResponse = invoke(urlHttps, xmlRequest, "", METHOD_GET, null);
			
			fileXml.archivoXML1(xmlResponse.getResponseMessage(), "BookInfoAux_"+user+"_"+reserva+"_"+fecha+"_RS.xml", true);
			
			
				
			BookingDetailAux detail = (BookingDetailAux) TranslateXML.xmlToClass(xmlResponse.getResponseMessage(), BookingDetailAux.class);
				
			if(detail!=null && detail.getBooking() != null){
				return detail.getBooking();
			}
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	private String obtenerXML(String reserva){
		String xml = "";
		
		
		try {			
			
			xml = "/"+reserva+"?language=CAS";
			
			
		}catch (Exception e) {
			e.printStackTrace();
		}
		
		return xml;
	}
}
