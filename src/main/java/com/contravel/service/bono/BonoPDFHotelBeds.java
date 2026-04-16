package com.contravel.service.bono;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.contravel.data.HotelBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room.Paxes.Pax;
import com.contravel.lang.VariablesApp;
import com.contravel.service.BonoHoteles;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

public class BonoPDFHotelBeds extends BonoPDF {

	public boolean generaBono(BookingResponse resp, HotelBean hotelSelect, String referencia, String context, HuespedInfo huesped) {
		
		try{
			
			Booking book = (Booking)resp.getObjectResponse();
			SearchVo search = huesped.getSearch();
//			//genera bono html
			BonoHoteles bonoHotel = new BonoHoteles();
			bonoHotel.generaBonoHbeds(book, hotelSelect ,search, resp.getPoliticaCancel().getMensajeCanc(), referencia, context);
//			//fin bono html
			
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			String fileDest = VariablesApp.getRutaXML()+"bonos/bono"+hotelSelect.getGlobalizerType().toString()+"_"+resp.getCveReserva()+".pdf";
			
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileDest));
			document.open();
			
			HconLogoVo datoLogo = getLogoAgencia(resp.getCveReserva(), hotelSelect.getGlobalizerType());
			
			if(datoLogo!=null){
				byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
				addImgesHeader(document, writer,bytes,datoLogo.getWidth(),globalizerImg(hotelSelect.getGlobalizerType(), context),datoLogo.isShowOperator());
			}else{
				addImgesHeaderDefault(document, writer,context+"image/logoContravel.jpg",115,globalizerImg(hotelSelect.getGlobalizerType(), context));
			}
			
			setHeader(document, writer, resp.getCveReserva());
			setReference(document, writer, referencia);
			
			DatosReservaBono datosReserva = new DatosReservaBono();
			datosReserva.setTitular(book.getHolder().getName()+" "+book.getHolder().getSurname());
			datosReserva.setEntrada(search.getFechaEntrada());
			datosReserva.setSalida(search.getFechaSalida());
			
			String hab = hotelSelect.getNumCuartos()+"";
			String noches = !"1".equals(search.getNumNomches())?search.getNumNomches()+" Noches ": " 1 Noche ";
			String habNoches = (hab!=null && "1".equals(hab)?hab+" Habitación":hab + " Habitaciones ")+" "+noches;
			datosReserva.setHabNoches(habNoches);
			
			setDatosReserva(document, writer, datosReserva);
			
			
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			Date fechaActual = new Date(System.currentTimeMillis());
			List<Room> rooms = book.getHotel().getRooms().getRoom();
			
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
				
//				StringBuffer cancelStr = new StringBuffer();
//				
//				try{
//					if(r.getRates() != null && r.getRates().getRate() != null &&  r.getRates().getRate().getCancellationPolicies() != null &&  r.getRates().getRate().getCancellationPolicies() != null && ! r.getRates().getRate().getCancellationPolicies().getCancellationPolicy().isEmpty() ){
//						Rate rate = r.getRates().getRate();
//						List<CancellationPolicy> policies = rate.getCancellationPolicies().getCancellationPolicy();
//						
//						for(CancellationPolicy policie : policies){
//							XMLGregorianCalendar fechaCancel = policie.getFrom();
//							Date fechaCancelActualizada = BasicFunctions.addDaysToDate(BasicFunctions.dateRemoveTime(fechaCancel.toGregorianCalendar().getTime()), -1*VariablesApp.DIAS_ENTRA_GASTOS_HB);
//							//int days = BasicFunctions.daysBetweenDatesRound(infoRes.getBooking().getHotel().getCheckIn().toGregorianCalendar().getTime(), fechaCancelActualizada);
//							
//							
//							long porcentaje = Math.round(policie.getAmount()*100/rate.getNet());
//							
//							if("NRF".equals(rate.getRateClass())){
//								cancelStr.append("En caso de cancelación el importe no es reembolsable. ");
//							}else if(fechaActual.after(fechaCancelActualizada)){
//								cancelStr.append("En caso de cancelar esta reservación se hara un cargo del "+porcentaje+"%. ");
//							}else{
//								cancelStr.append("Cancelaciones despues del "+BasicFunctions.dateToString(fechaCancelActualizada, "dd-MMM-yyyy")+" se hará un cargo del "+porcentaje+"%. ");
//							}
//							//cancelStr.append("<br/>");
//						}
//					}
//				}catch(Exception e){
//					e.printStackTrace();
//				}
				
				ServicioBono dato = new ServicioBono();
				dato.setNumHabitaciones((r.getRates().getRate().getRooms() != 1) ? r.getRates().getRate().getRooms() +" Habitaciones ": "1 Habitación ");
				dato.setTipoHabitacion(r.getName());
				dato.setRegimen(r.getRates().getRate().getBoardName());
				dato.setHuespedes(((adultos != 1) ? adultos +" Adultos ": "1 Adulto ")+((child != 1) ? child +" Niños ": "1 Niño ")+ ages);
				//dato.setTituloNotas("08-feb-2018 a \n 09-feb-2018 : ");
//				dato.setNotas(huesped.getPoliticaCanc().getObservacionesHotel().toString());
//				dato.setMsgCancel(resp.getPoliticaCancel().getMensajeCanc());
				
				datos.add(dato);
			}
			
			String obsGeneral = huesped.getPoliticaCanc().getObservacionesHotel()!=null?huesped.getPoliticaCanc().getObservacionesHotel().toString():null;
			
			setServicios(document, writer, datos, resp.getPoliticaCancel().getMensajeCanc(), obsGeneral);
			
			String mapGeo = "";
			if( hotelSelect.getHotelDetail()!=null){
				double latitude = hotelSelect.getHotelDetail().getLatitude();
				double longitude = hotelSelect.getHotelDetail().getLongitude();
				if(latitude==0.0){
					mapGeo = context+"image/mesh.png "; 
				
				}else{
					mapGeo = "http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&zoom=14&size=285x235&markers=color:red|"+latitude+","+longitude+"&sensor=false&key="+VariablesApp.getParameter("GEO_API_KEY"); 
				}
			}
			
			setDatosHotel(document, writer, hotelSelect, mapGeo, context);
			
			List<String> asistencia = new ArrayList<String>();
			asistencia.add("Pagadero a través de la sociedad de Hoteldo que corresponda en función del destino reservado, actuando como agente respecto a la sociedad explotadora del Hotel. Asistencia cliente 24H: (+34) 971 178 711");
			
			setAsistencia(document, writer, asistencia);
			
			document.close();
			
			
			HConPosterioresDao.updateField(resp.getCveReserva(), hotelSelect.getGlobalizerType().toInt(), HConPosterioresDao.FIELD_RUTA_BONO,VariablesApp.getRutaXML()+"bonos/bono"+hotelSelect.getGlobalizerType().toString()+"_"+resp.getCveReserva()+".pdf");
			
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
	}
}
