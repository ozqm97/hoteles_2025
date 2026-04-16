package com.contravel.service.bono;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.datatype.XMLGregorianCalendar;

import org.apache.log4j.Logger;
import com.contravel.data.HotelBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailRS;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailRS.Booking.Hotel.Rooms.Room;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailRS.Booking.Hotel.Rooms.Room.Paxes.Pax;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailRS.Booking.Hotel.Rooms.Room.Rates.Rate;
import com.contravel.globalizer.hotelbeds.bookinfo.BookingDetailRS.Booking.Hotel.Rooms.Room.Rates.Rate.CancellationPolicies.CancellationPolicy;
import com.contravel.globalizer.hoteldo.book.output.BookingResponse;
import com.contravel.globalizer.restel.bono.output.Reserva;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

public class BonoHotelesPdf {
	
	private static final Logger logger = Logger.getLogger(BonoHotelesPdf.class);
	
	private BonoFunctions functions;
	
	public BonoHotelesPdf() {
		//fileXml = new FileHelperXML(VariablesApp.getRutaXML());
		functions = new BonoFunctions();
	}
	
	public boolean generaBonoRestel(Reserva reserva, HotelBean hotel,  SearchVo search,  String msgCan, String referencia, String context){
		
		try{
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			String fileDest = VariablesApp.getRutaXML()+"bonos/bono"+hotel.getGlobalizerType().toString()+"_"+reserva.getLocalizadorLargo()+".pdf";
			
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileDest));
			document.open();
			
			HconLogoVo datoLogo = functions.getLogoAgencia(reserva.getLocalizadorLargo(), hotel.getGlobalizerType());
			
			if(datoLogo!=null){
				byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
				functions.addImgesHeader(document, writer,bytes,datoLogo.getWidth(),functions.globalizerImg(hotel.getGlobalizerType(), context), datoLogo.isShowOperator());
			}else{
				functions.addImgesHeaderDefault(document, writer,context+"image/logoContravel.jpg",115,functions.globalizerImg(hotel.getGlobalizerType(), context));
			}
			
			functions.setHeader(document, writer, reserva.getLocalizadorLargo());
			functions.setReference(document, writer, referencia);
			
			DatosReservaBono datosReserva = new DatosReservaBono();
			datosReserva.setTitular(reserva.getTitular().getTitNombre());
			datosReserva.setEntrada(search.getFechaEntrada());
			datosReserva.setSalida(search.getFechaSalida());
			
			String hab = hotel.getNumCuartos()+"";
			String noches = !"1".equals(search.getNumNomches())?search.getNumNomches()+" Noches ": " 1 Noche ";
			String habNoches = (hab!=null && "1".equals(hab)?hab+" Habitación":hab + " Habitaciones ")+" "+noches;
			datosReserva.setHabNoches(habNoches);
			
			functions.setDatosReserva(document, writer, datosReserva);
			
			
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			
			Map<String, RoomTypeBean> roomMap = hotel.getRoomsType();
			
			for(RoomTypeBean r : roomMap.values()){
				
				for(RoomBean room: r.getRoomsSelected()){
					ServicioBono dato = new ServicioBono();
					dato.setNumHabitaciones((room.getCantidad() != 1) ? room.getCantidad() +" Habitaciones ": "1 Habitación ");
					dato.setTipoHabitacion(room.getDescripcion());
					dato.setRegimen(room.getRegimenSeleccionado().getDescPlanComida());
					dato.setHuespedes(((r.getNumAdultos() != 1) ? r.getNumAdultos() +" Adultos ": "1 Adulto ")+((r.getNumChild() != 1) ? r.getNumChild() +" Niños ": "1 Niño "));
					//dato.setTituloNotas("08-feb-2018 a \n 09-feb-2018 : ");
					//dato.setNotas();
					//dato.setMsgCancel("Cancelaciones despues del 15-dic-2017 se hará un cargo del 100%. ");
					
					datos.add(dato);
				}
			}
			
			functions.setServicios(document, writer, datos, msgCan, hotel.getObservacionesHotel());
			
			String mapGeo = "";
			if(hotel.getHotelDetail()!=null){
				double latitude = hotel.getHotelDetail().getLatitude();
				double longitude = hotel.getHotelDetail().getLongitude();
				
				if(latitude==0.0){
					mapGeo = context+"image/mesh.png "; 
				
				}else{
					mapGeo = "http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&zoom=14&size=285x235&markers=color:red|"+latitude+","+longitude+"&sensor=false"; 
				}
			}
			
			
			
			functions.setDatosHotel(document, writer, hotel, mapGeo, context);
			
			functions.setAsistencia(document, writer, "Asistencia cliente 24H: (+34) 91 310 85 07");
			
			document.close();
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
		
	}
	
	
	public boolean generaBonoHbeds(BookingDetailRS infoRes, HotelBean hotelSelect,	SearchVo search, String referencia, String context) {
		
		
		try{
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			String fileDest = VariablesApp.getRutaXML()+"bonos/bono"+hotelSelect.getGlobalizerType().toString()+"_"+infoRes.getBooking().getReference()+".pdf";
			
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileDest));
			document.open();
			
			HconLogoVo datoLogo = functions.getLogoAgencia(infoRes.getBooking().getReference(), hotelSelect.getGlobalizerType());
			
			if(datoLogo!=null){
				byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
				functions.addImgesHeader(document, writer,bytes,datoLogo.getWidth(),functions.globalizerImg(hotelSelect.getGlobalizerType(), context),datoLogo.isShowOperator());
			}else{
				functions.addImgesHeaderDefault(document, writer,context+"image/logoContravel.jpg",115,functions.globalizerImg(hotelSelect.getGlobalizerType(), context));
			}
			
			functions.setHeader(document, writer, infoRes.getBooking().getReference());
			functions.setReference(document, writer, referencia);
			
			DatosReservaBono datosReserva = new DatosReservaBono();
			datosReserva.setTitular(infoRes.getBooking().getHolder().getName()+" "+infoRes.getBooking().getHolder().getSurname());
			datosReserva.setEntrada(search.getFechaEntrada());
			datosReserva.setSalida(search.getFechaSalida());
			
			String hab = hotelSelect.getNumCuartos()+"";
			String noches = !"1".equals(search.getNumNomches())?search.getNumNomches()+" Noches ": " 1 Noche ";
			String habNoches = (hab!=null && "1".equals(hab)?hab+" Habitación":hab + " Habitaciones ")+" "+noches;
			datosReserva.setHabNoches(habNoches);
			
			functions.setDatosReserva(document, writer, datosReserva);
			
			
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			Date fechaActual = new Date(System.currentTimeMillis());
			List<Room> rooms = infoRes.getBooking().getHotel().getRooms().getRoom();
			
			for(Room r : rooms){
				int adultos = 0;
				int child = 0;
				String ages = "";
				for(Pax pax: r.getPaxes().getPax()){
					if("AD".equals(pax.getType())){
						adultos++;
					}else if("CH".equals(pax.getType())){
						child++;
						ages += "("+pax.getAge()+" "+(pax.getAge()==1?"Año":"Años")+")";
					}
				}
				
				StringBuffer cancelStr = new StringBuffer();
				
				try{
					if(r.getRates() != null && r.getRates().getRate() != null &&  r.getRates().getRate().getCancellationPolicies() != null &&  r.getRates().getRate().getCancellationPolicies() != null && ! r.getRates().getRate().getCancellationPolicies().getCancellationPolicy().isEmpty() ){
						Rate rate = r.getRates().getRate();
						List<CancellationPolicy> policies = rate.getCancellationPolicies().getCancellationPolicy();
						
						for(CancellationPolicy policie : policies){
							XMLGregorianCalendar fechaCancel = policie.getFrom();
							Date fechaCancelActualizada = BasicFunctions.addDaysToDate(BasicFunctions.dateRemoveTime(fechaCancel.toGregorianCalendar().getTime()), -1*VariablesApp.DIAS_ENTRA_GASTOS_HB);
							//int days = BasicFunctions.daysBetweenDatesRound(infoRes.getBooking().getHotel().getCheckIn().toGregorianCalendar().getTime(), fechaCancelActualizada);
							
							
							long porcentaje = Math.round(policie.getAmount()*100/rate.getNet());
							
							if("NRF".equals(rate.getRateClass())){
								cancelStr.append("En caso de cancelación el importe no es reembolsable. ");
							}else if(fechaActual.after(fechaCancelActualizada)){
								cancelStr.append("En caso de cancelar esta reservación se hara un cargo del "+porcentaje+"%. ");
							}else{
								cancelStr.append("Cancelaciones despues del "+BasicFunctions.dateToString(fechaCancelActualizada, "dd-MMM-yyyy")+" se hará un cargo del "+porcentaje+"%. ");
							}
							//cancelStr.append("<br/>");
						}
					}
				}catch(Exception e){
					e.printStackTrace();
				}
				
				ServicioBono dato = new ServicioBono();
				dato.setNumHabitaciones((r.getRates().getRate().getRooms() != 1) ? r.getRates().getRate().getRooms() +" Habitaciones ": "1 Habitación ");
				dato.setTipoHabitacion(r.getName());
				dato.setRegimen(r.getRates().getRate().getBoardName());
				dato.setHuespedes(((adultos != 1) ? adultos +" Adultos ": "1 Adulto ")+((child != 1) ? child +" Niños ": "1 Niño ")+ ages);
				//dato.setTituloNotas("08-feb-2018 a \n 09-feb-2018 : ");
				dato.setNotas(r.getRates().getRate().getRateComments()!=null?r.getRates().getRate().getRateComments():"");
				dato.setMsgCancel(cancelStr.toString());
				
				datos.add(dato);
			}
			
			functions.setServicios(document, writer, datos, null, null);
			
//			double latitude = hotelSelect.getHotelDetail().getLatitude();
//			double longitude = hotelSelect.getHotelDetail().getLongitude();
//			
//			String mapGeo = "http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&zoom=14&size=285x235&markers=color:red|"+latitude+","+longitude+"&sensor=false";
			
			String mapGeo = "";
			if( hotelSelect.getHotelDetail()!=null){
				double latitude = hotelSelect.getHotelDetail().getLatitude();
				double longitude = hotelSelect.getHotelDetail().getLongitude();
				if(latitude==0.0){
					mapGeo = context+"image/mesh.png "; 
				
				}else{
					mapGeo = "http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&zoom=14&size=285x235&markers=color:red|"+latitude+","+longitude+"&sensor=false"; 
				}
			}
			
			functions.setDatosHotel(document, writer, hotelSelect, mapGeo, context);
			
			functions.setAsistencia(document, writer, "Pagadero a través de la sociedad de Hotelbeds que corresponda en función del destino reservado, actuando como agente respecto a la sociedad explotadora del Hotel.");
			
			document.close();
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
		
		
	}
	
	public boolean generaBonoHoteldo(BookingResponse bookResp, HotelBean hotelSelect, SearchVo search, String referencia, String context, HuespedInfo huesped) {
		
		try{
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			String fileDest = VariablesApp.getRutaXML()+"bonos/bono"+hotelSelect.getGlobalizerType().toString()+"_"+bookResp.getConfirmationid()+".pdf";
			
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileDest));
			document.open();
			
			HconLogoVo datoLogo = functions.getLogoAgencia(bookResp.getConfirmationid(), hotelSelect.getGlobalizerType());
			
			if(datoLogo!=null){
				byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
				functions.addImgesHeader(document, writer,bytes,datoLogo.getWidth(),functions.globalizerImg(hotelSelect.getGlobalizerType(), context),datoLogo.isShowOperator());
			}else{
				functions.addImgesHeaderDefault(document, writer,context+"image/logoContravel.jpg",115,functions.globalizerImg(hotelSelect.getGlobalizerType(), context));
			}
			
			functions.setHeader(document, writer, bookResp.getConfirmationid());
			functions.setReference(document, writer, referencia);
			
			DatosReservaBono datosReserva = new DatosReservaBono();
			datosReserva.setTitular(huesped.getNombre()+" "+huesped.getApellido());
			datosReserva.setEntrada(search.getFechaEntrada());
			datosReserva.setSalida(search.getFechaSalida());
			
			String hab = hotelSelect.getNumCuartos()+"";
			String noches = !"1".equals(search.getNumNomches())?search.getNumNomches()+" Noches ": " 1 Noche ";
			String habNoches = (hab!=null && "1".equals(hab)?hab+" Habitación":hab + " Habitaciones ")+" "+noches;
			datosReserva.setHabNoches(habNoches);
			
			functions.setDatosReserva(document, writer, datosReserva);
			
			
			//servicios
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();
			List<BookingResponse.Rooms.Room> roomBook =  bookResp.getRooms().getRoom();
			Map<String, BookingResponse.Rooms.Room> roomBookMap = new HashMap<String, BookingResponse.Rooms.Room>(); 
			
			for(com.contravel.globalizer.hoteldo.book.output.BookingResponse.Rooms.Room room: roomBook){
				roomBookMap.put(room.getPaxId(), room);
			}
			
			for(RoomTypeBean r : roomMap.values()){
				
				for(RoomBean room: r.getRoomsSelected()){
					
					ServicioBono dato = new ServicioBono();
					dato.setNumHabitaciones((room.getCantidad() != 1) ? room.getCantidad() +" Habitaciones ": "1 Habitación ");
					String tipo = room.getDescripcion()!=null?room.getDescripcion().replace("<b>", "").replace("</b>", ""):"";
					dato.setTipoHabitacion(tipo);
					dato.setRegimen(room.getRegimenSeleccionado().getDescPlanComida());
					dato.setHuespedes(((r.getNumAdultos() != 1) ? r.getNumAdultos() +" Adultos ": "1 Adulto ")+((r.getNumChild() != 1) ? r.getNumChild() +" Niños ": "1 Niño "));
					//dato.setTituloNotas("08-feb-2018 a \n 09-feb-2018 : ");
					//dato.setNotas();
					dato.setMsgCancel(room.getRegimenSeleccionado().getCancelationDesc());
					
					datos.add(dato);
				}
			}
			
			functions.setServicios(document, writer, datos, null, hotelSelect.getObservacionesHotel());
			
			
			//fin servicios
			
			String mapGeo = "";
			if( hotelSelect.getHotelDetail()!=null){
				double latitude = hotelSelect.getHotelDetail().getLatitude();
				double longitude = hotelSelect.getHotelDetail().getLongitude();

				if(latitude==0.0){
					mapGeo = context+"image/mesh.png "; 
				
				}else{
					mapGeo = "http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&zoom=14&size=285x235&markers=color:red|"+latitude+","+longitude+"&sensor=false"; 
				}
			}
			
			functions.setDatosHotel(document, writer, hotelSelect, mapGeo, context);
			
			functions.setAsistencia(document, writer, "Pagadero a través de la sociedad de Hoteldo que corresponda en función del destino reservado, actuando como agente respecto a la sociedad explotadora del Hotel.");
			
			document.close();
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
	}
}
