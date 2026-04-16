package com.contravel.service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.xml.datatype.XMLGregorianCalendar;

import org.apache.log4j.Logger;
import org.xhtmlrenderer.pdf.ITextRenderer;

import com.contravel.data.HotelBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room.Paxes.Pax;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room.Rates.Rate;
import com.contravel.globalizer.hotelbeds.book.rs.BookingRS.Booking.Hotel.Rooms.Room.Rates.Rate.CancellationPolicies.CancellationPolicy;
import com.contravel.globalizer.hoteldo.book.output.BookingResponse;
import com.contravel.globalizer.restel.bono.output.Reserva;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.FileHelperXML;

public class BonoHoteles {
	
	private FileHelperXML fileXml = null;
	
	private String PLANTILLA_BONO = "plantillas/plantillaBono2.html";
	
	private static final Logger logger = Logger.getLogger(BonoHoteles.class);
	
	public BonoHoteles() {
		fileXml = new FileHelperXML(VariablesApp.getRutaXML());
	}
	
	public boolean generaBonoRestel(Reserva reserva, HotelBean hotel,  SearchVo search,  String msgCan, String ref, String context, HuespedInfo huesped){
		
		try{
			List<String> lineas = fileXml.readFileLines(PLANTILLA_BONO);
			
//			replaceWordLine(lineas, "[IMG_PROVEDOR]",context+"image/logo_restel_min1.png", false);
//			replaceWordLine(lineas, "[IMG_AGENCIA]",context+"image/Logo_contravel.gif", false);
			addImg(lineas,reserva.getLocalizadorLargo(),HotelPlataformEnum.TYPE_RS,context);
			replaceWordLine(lineas, "[RECORD]",reserva.getLocalizadorLargo(), false);
			replaceWordLine(lineas, "[REFERENCIA]",ref, false);
			replaceWordLine(lineas, "[NOM_HOTEL]",reserva.getHotelDatos().getHotNombre().replaceAll("&", "&amp;"), false);
			replaceWordLine(lineas, "[DESTINO]",reserva.getHotelDatos().getHotPoblacion(), false);
			replaceWordLine(lineas, "[CATEGORIA]", hotel.getCategoriaDesc(), false);
			replaceWordLine(lineas, "[IMG_HOTEL]", hotel.getImageURL(), false);
			
			double latitude = hotel.getHotelDetail().getLatitude();
			double longitude = hotel.getHotelDetail().getLongitude();
			
			String mapGeo = "<img src=\"http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&amp;zoom=14&amp;key=" + VariablesApp.getParameter("GEO_API_KEY") + "&amp;size=285x235&amp;markers=color:red|"+latitude+","+longitude+"&amp;sensor=false\" class=\"map-image\"/>";
			
			replaceWordLine(lineas, "[MAP_GEO]", mapGeo, false);
			
			//String habNoches = reserva.getTotalNHab();
			String habNoches = hotel.getNumCuartos()+"";
			String noches = !"1".equals(search.getNumNomches())?search.getNumNomches()+" Noches ": " 1 Noche ";
			
			replaceWordLine(lineas, "[HAB_NOCHES]",(habNoches!=null && "1".equals(habNoches)?habNoches+" Habitación":habNoches + " Habitaciones ")+" "+noches, true);
			
			replaceWordLine(lineas, "[FCH_ENTRADA]",search.getFechaEntrada(), false);
			replaceWordLine(lineas, "[FCH_SALIDA]",search.getFechaSalida(), false);
			
			replaceWordLine(lineas, "[TITULAR]",huesped.getNombre() + " " + huesped.getApellido(), false);
			String telefono = reserva.getHotelDatos().getHotTelefono();
			replaceWordLine(lineas, "[TELEFONO]",telefono != null && !telefono.isEmpty()?"Telefono: "+telefono:"", false);
			String direccion = reserva.getHotelDatos().getHotDireccion();
			replaceWordLine(lineas, "[DIRECCION]",direccion != null && !direccion.isEmpty()?" Dirección: "+direccion.replaceAll("&", "&amp;"):"", false);
			replaceWordLine(lineas, "[TEL_ASISTENCIA]"," Asistencia cliente 24H: (+34) 91 310 85 07 ", false);
			
			String servicios = getServicios(hotel);
			replaceWordLine(lineas, "[SERVICIOS]",servicios, false);
			replaceWordLine(lineas, "[POLITICA]",msgCan, false);
			
			StringBuffer bono = new StringBuffer();
			for(String lin :lineas){
				bono.append(lin);
			}
			
			fileXml.archivoXML1(bono.toString(), "bonos/bono"+hotel.getGlobalizerType().toString()+"_"+reserva.getLocalizadorLargo()+".html",false);
			
			//renderPdf("bonoRs_"+reserva.getLocalizadorLargo()+".html", "bonoRs_"+reserva.getLocalizadorLargo()+".pdf");
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
		
	}
	
	private void addImg(List<String> lineas,String localizador,HotelPlataformEnum plataforma, String context){
		
		HConReservationsVo reserva = HConReservationsDao.searchByReservation(localizador, plataforma.toInt());
		
		if("070076".equals(reserva.getRefAgencia())){
			replaceWordLine(lineas, "[IMG_PROVEDOR]","", false);
			replaceWordLine(lineas, "[IMG_AGENCIA]","", false);
		}else{
			
			String logoImg = "";
			if(plataforma == HotelPlataformEnum.TYPE_BD){
				logoImg = context+"image/logo_hoteldo_med.png";
			}else if(plataforma == HotelPlataformEnum.TYPE_HB){
				logoImg = context+"image/logo-hotelbeds_min.png";
			}else if(plataforma == HotelPlataformEnum.TYPE_RS){
				logoImg= context+"image/logo_restel_min1.png";
			}
			
			replaceWordLine(lineas, "[IMG_PROVEDOR]","<img border=\"0\" title=\"Contravel\" width=\"107\" alt=\"Contravel\" src=\""+logoImg+"\"/>", false);
			replaceWordLine(lineas, "[IMG_AGENCIA]","<img border=\"0\" title=\"Contravel\" width=\"107\" alt=\"Contravel\" src=\""+context+"image/Logo_contravel.gif\"/>", false);
		}
	}
	
	private String getServicios(HotelBean hotel){
		
		StringBuffer buf = new StringBuffer();

		Map<String, RoomTypeBean> roomMap = hotel.getRoomsType();
		
		for(RoomTypeBean r : roomMap.values()){
			
			for(RoomBean room: r.getRoomsSelected()){
				
//				buf.append("<tr>");
//				buf.append("<td colspan=\"3\">");
//				buf.append("	<table>");
//				buf.append("		<tr>");
//				buf.append("			<td style=\"width:20px;\">");
//				buf.append("				<span class=\"ui-icon ui-icon-person\"></span>");
//				buf.append("			</td>");
//				
//				buf.append("		</tr>");
//				buf.append("	</table>");
//				buf.append("</td>");
//				buf.append("<tr>");
//				buf.append("	<td>");
//				buf.append("		<br/>");
//				buf.append("	</td>");
//				buf.append("</tr>");
				buf.append("<tr>");
				buf.append("	<td style=\"width:90px;\">");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+((room.getCantidad() != 1) ? room.getCantidad() +" Habitaciones ": "1 Habitación "));
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+room.getDescripcion());
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+room.getRegimenSeleccionado().getDescPlanComida());
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-weight: bold;font-size: 12px;\">");
				buf.append("			"+ ((r.getNumAdultos() != 1) ? r.getNumAdultos() +" Adultos ": "1 Adulto ")+((r.getNumChild() != 1) ? r.getNumChild() +" Niños ": "1 Niño "));
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("</tr>");
				buf.append("<tr>");
				buf.append("	<td colspan=\"4\">");
				buf.append("		<br/>");
				buf.append("		<br/>");
				buf.append("		<br/>");
				buf.append("	</td>");
				buf.append("</tr>");
			}
		}
		if(hotel.getObservacionesHotel()!=null && !hotel.getObservacionesHotel().isEmpty()){
			buf.append("<tr>");
			buf.append("	<td colspan=\"4\" style=\"color: #500e0e;\">");
			buf.append("		"+hotel.getObservacionesHotel());
			buf.append("		<br/>");
			buf.append("	</td>");
			buf.append("</tr>");
		}
		
		return buf.toString();
		
	}
	
	public void actualizaNombre(String archivo, String nomContravel,	String nomRestel) {

		List<String> lineas = fileXml.readFileLines("bonos/"+archivo);
		
		replaceWordLine(lineas, nomContravel, nomRestel, false);
		
		StringBuffer bono = new StringBuffer();
		for(String lin :lineas){
			bono.append(lin);
		}
		
		fileXml.archivoXML1(bono.toString(), "bonos/"+archivo,false);
		
	}
	
	private void replaceWordLine(List<String> lines, String find,String replace, boolean all){

		for(int i = 0; i < lines.size(); i++){
			if(lines.get(i).contains(find)){
				 String newString = BasicFunctions.replaceWords(lines.get(i), find, replace);
				 
				 //lines.remove(i);
				 lines.set(i, newString);
				if(!all){
					break;
				}
			}
		}
	}

	public boolean generaBonoHbeds(Booking infoRes, HotelBean hotelSelect,	SearchVo search, String politicasCancel, String referencia, String context) {
		
		try{
			List<String> lineas = fileXml.readFileLines(PLANTILLA_BONO);
			
//			replaceWordLine(lineas, "[IMG_PROVEDOR]",context+"image/logo-hotelbeds_min.png", false);
//			replaceWordLine(lineas, "[IMG_AGENCIA]",context+"image/Logo_contravel.gif", false);
			addImg(lineas,infoRes.getReference(),HotelPlataformEnum.TYPE_HB, context);
			replaceWordLine(lineas, "[RECORD]",infoRes.getReference(), false);
			replaceWordLine(lineas, "[REFERENCIA]",referencia, false);
			replaceWordLine(lineas, "[NOM_HOTEL]",infoRes.getHotel().getName().replaceAll("&", "&amp;"), false);
			replaceWordLine(lineas, "[DESTINO]",infoRes.getHotel().getZoneName(), false);
			replaceWordLine(lineas, "[CATEGORIA]", hotelSelect.getCategoriaDesc(), false);
			replaceWordLine(lineas, "[IMG_HOTEL]", hotelSelect.getImageURL(), false);
			
			double latitude = hotelSelect.getHotelDetail().getLatitude();
			double longitude = hotelSelect.getHotelDetail().getLongitude();
			
			String mapGeo = "<img src=\"http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&amp;zoom=14&amp;key=" + VariablesApp.getParameter("GEO_API_KEY") + "&amp;size=285x235&amp;markers=color:red|"+latitude+","+longitude+"&amp;sensor=false\" class=\"map-image\"/>";
			
			replaceWordLine(lineas, "[MAP_GEO]", mapGeo, false);
			
			Integer habNoches = hotelSelect.getNumCuartos();
			String noches = 1 != search.getNumNomches()?search.getNumNomches()+" Noches": " 1 Noche";
			
			replaceWordLine(lineas, "[HAB_NOCHES]",(habNoches!=null && habNoches == 1?"1 Habitación":habNoches + " Habitaciones")+" "+noches, true);
			
			replaceWordLine(lineas, "[FCH_ENTRADA]",search.getFechaEntrada(), false);
			replaceWordLine(lineas, "[FCH_SALIDA]",search.getFechaSalida(), false);
			
			replaceWordLine(lineas, "[TITULAR]",infoRes.getHolder().getName()+" "+infoRes.getHolder().getSurname(), false);
			
			String telefono = null;
			if(hotelSelect.getHotelDetail() != null){
				telefono = hotelSelect.getHotelDetail().getTelephone();
			}
			replaceWordLine(lineas, "[TELEFONO]",telefono != null && !telefono.isEmpty()?"Telefono: "+telefono:"", false);
			
			String direccion = null;
			if(hotelSelect.getHotelDetail() != null){
				direccion = hotelSelect.getHotelDetail().getAddress();
			}
			replaceWordLine(lineas, "[DIRECCION]",direccion != null && !direccion.isEmpty()?" Dirección: "+direccion.replaceAll("&", "&amp;"):"", false);
			replaceWordLine(lineas, "[TEL_ASISTENCIA]"," Pagadero a través de la sociedad de Hotelbeds que corresponda en función del destino reservado, actuando como agente respecto a la sociedad explotadora del Hotel.", false);
			
			String servicios = getServiciosHbeds(infoRes);
			replaceWordLine(lineas, "[SERVICIOS]",servicios, false);
			
			replaceWordLine(lineas, "[POLITICA]",politicasCancel, false);
			
			StringBuffer bono = new StringBuffer();
			for(String lin :lineas){
				bono.append(lin);
			}
			
			fileXml.archivoXML1(bono.toString(), "bonos/bono"+hotelSelect.getGlobalizerType().toString()+"_"+infoRes.getReference()+".html",false);
			
			//renderPdf("bonoHb_"+infoRes.getBooking().getReference()+".html", "bonoHb_"+infoRes.getBooking().getReference()+".pdf");
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
		
	}

	private String getServiciosHbeds(Booking infoRes) {
		StringBuffer buf = new StringBuffer();

		Date fechaActual = new Date(System.currentTimeMillis());
		
		List<Room> rooms = infoRes.getHotel().getRooms().getRoom();
		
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
							cancelStr.append("Cancelaciones despues del  "+BasicFunctions.dateToString(fechaCancelActualizada, "dd-MMM-yyyy")+" se hará un cargo del "+porcentaje+"%. ");
						}
						cancelStr.append("<br/>");
					}
				}
			}catch(Exception e){
				e.printStackTrace();
			}
				
//				buf.append("<tr>");
//				buf.append("<td colspan=\"3\">");
//				buf.append("	<table>");
//				buf.append("		<tr>");
//				buf.append("			<td style=\"width:20px;\">");
//				buf.append("				<span class=\"ui-icon ui-icon-person\"></span>");
//				buf.append("			</td>");
//				buf.append("			<td>");
//				buf.append("				<span style=\"font-weight: bold;font-size: 12px;\">");
//				buf.append("					"+ ((adultos != 1) ? adultos +" Adultos ": "1 Adulto ")+((child != 1) ? child +" Niños ": "1 Niño ")+ ages);
//				buf.append("				</span>");
//				buf.append("			</td>");
//				buf.append("		</tr>");
//				buf.append("	</table>");
//				buf.append("</td>");
//				buf.append("</tr>");
//				buf.append("<tr>");
//				buf.append("	<td>");
//				buf.append("		<br/>");
//				buf.append("	</td>");
//				buf.append("</tr>");
				buf.append("<tr>");
				buf.append("	<td style=\"width:90px;\">");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+((r.getRates().getRate().getRooms() != 1) ? r.getRates().getRate().getRooms() +" Habitaciones ": "1 Habitación "));
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-weight: bold;font-size: 12px;\">");
				buf.append("			"+r.getName());
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+r.getRates().getRate().getBoardName());
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("				<span class=\"textBody\" style=\"font-weight: bold;font-size: 12px;\">");
				buf.append("					"+ ((adultos != 1) ? adultos +" Adultos ": "1 Adulto ")+((child != 1) ? child +" Niños ": "1 Niño ")+ ages);
				buf.append("				</span>");
				buf.append("	</td>");
				buf.append("</tr>");
				buf.append("<tr>");
				buf.append("	<td>");
				buf.append("	</td>");
				buf.append("	<td colspan=\"3\">");
				buf.append("		<table>");
				buf.append("			<tr>");
				buf.append("				<td class=\"textBody\" style=\"font-size: 11px; text-align:left;\"> <br/>");
				//buf.append("					<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("						"+ (r.getRates().getRate().getRateComments()!=null?r.getRates().getRate().getRateComments():"")+"<br/><br/>"+cancelStr.toString());
				//buf.append("					</span>");
				buf.append("				</td>");
				buf.append("			</tr>");
//				buf.append("			<tr>");
//				buf.append("				<td>");
//				buf.append("					<span class=\"textBody\" style=\"font-size: 12px;\">");
//				buf.append("						"+cancelStr.toString());
//				buf.append("					</span>");
//				buf.append("				</td>");
//				buf.append("			</tr>");
				buf.append("		</table>");
				buf.append("	</td>");
				buf.append("</tr>");
				buf.append("<tr>");
				buf.append("	<td colspan=\"4\">");
				buf.append("		<br/>");
				buf.append("	</td>");
				buf.append("</tr>");
		}
		
		return buf.toString();
	}
	
	
	public boolean generaBonoHoteldo(org.tempuri.xml.hd.book.Booking bookResp, HotelBean hotelSelect, SearchVo search, String referencia, String context, HuespedInfo huesped) {
		
		try{
			List<String> lineas = fileXml.readFileLines(PLANTILLA_BONO);
			
//			replaceWordLine(lineas, "[IMG_PROVEDOR]",context+"image/logo_hoteldo_med.png", false);
//			replaceWordLine(lineas, "[IMG_AGENCIA]",context+"image/Logo_contravel.gif", false);
			addImg(lineas,bookResp.getConfirmationid(),HotelPlataformEnum.TYPE_BD, context);
			replaceWordLine(lineas, "[RECORD]",bookResp.getConfirmationid(), false);
			replaceWordLine(lineas, "[REFERENCIA]",referencia, false);
			replaceWordLine(lineas, "[NOM_HOTEL]",hotelSelect.getName().replaceAll("&", "&amp;"), false);
			replaceWordLine(lineas, "[DESTINO]",hotelSelect.getCityName(), false);
			replaceWordLine(lineas, "[CATEGORIA]", hotelSelect.getCategoriaDesc(), false);
			
			URI uri = new URI(hotelSelect.getImageURL());
            URL url = new URL("https", uri.getHost(),uri.getPath());
            URLConnection connection = url.openConnection();
			connection.connect();
			InputStream inputStream = connection.getInputStream();
			ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
			byte[] buffer = new byte[1024];
			int bytesRead;
			
			while((bytesRead = inputStream.read(buffer))!= -1) {
				byteArrayOutputStream.write(buffer,0,bytesRead);
			}
			
			byte[] imagwebP = byteArrayOutputStream.toByteArray();
			
			String base64Image = Base64.getEncoder().encodeToString(imagwebP);
			replaceWordLine(lineas, "[IMG_HOTEL]", "data:image/webp;base64," + base64Image, false);
			double latitude = hotelSelect.getHotelDetail().getLatitude();
			double longitude = hotelSelect.getHotelDetail().getLongitude();
			
			String mapGeo = "<img src=\"http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&amp;zoom=14&amp;key=" + VariablesApp.getParameter("GEO_API_KEY") + "&amp;size=285x235&amp;markers=color:red|"+latitude+","+longitude+"&amp;sensor=false\" class=\"map-image\"/>";
			
			replaceWordLine(lineas, "[MAP_GEO]", mapGeo, false);
			
			Integer habNoches = hotelSelect.getNumCuartos();
			String noches = 1 != search.getNumNomches()?search.getNumNomches()+" Noches": " 1 Noche";
			
			replaceWordLine(lineas, "[HAB_NOCHES]",(habNoches!=null && habNoches == 1?"1 Habitación":habNoches + " Habitaciones")+" "+noches, true);
			
			replaceWordLine(lineas, "[FCH_ENTRADA]",search.getFechaEntrada(), false);
			replaceWordLine(lineas, "[FCH_SALIDA]",search.getFechaSalida(), false);
			
			replaceWordLine(lineas, "[TITULAR]",huesped.getNombre()+" "+huesped.getApellido(), false);
			
			String telefono = null;
			if(hotelSelect.getHotelDetail() != null){
				telefono = hotelSelect.getHotelDetail().getTelephone();
			}
			replaceWordLine(lineas, "[TELEFONO]",telefono != null && !telefono.isEmpty()?"Telefono: "+telefono:"", false);
			
			String direccion = null;
			if(hotelSelect.getHotelDetail() != null){
				direccion = hotelSelect.getHotelDetail().getAddress();
			}
			replaceWordLine(lineas, "[DIRECCION]",direccion != null && !direccion.isEmpty()?" Dirección: "+direccion.replaceAll("&", "&amp;"):"", false);
			replaceWordLine(lineas, "[TEL_ASISTENCIA]"," Pagadero a través de la sociedad de Hoteldo que corresponda en función del destino reservado, actuando como agente respecto a la sociedad explotadora del Hotel.", false);
			
			String servicios = getServiciosHoteldo(hotelSelect, bookResp);
			replaceWordLine(lineas, "[SERVICIOS]",servicios, false);
			
//			String politica = "";
//			if(politicasCancel != null){
//				for(String pol: politicasCancel){
//					politica+= "<p>"+pol+"</p>";
//				}
//			}
			
			replaceWordLine(lineas, "[POLITICA]","", false);
			
			StringBuffer bono = new StringBuffer();
			for(String lin :lineas){
				bono.append(lin);
			}
			
			fileXml.archivoXML1(bono.toString(), "bonos/bono"+hotelSelect.getGlobalizerType().toString()+"_"+bookResp.getConfirmationid()+".html",false);
			
			//renderPdf("bonoHb_"+infoRes.getBooking().getReference()+".html", "bonoHb_"+infoRes.getBooking().getReference()+".pdf");
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
		
	}

	
	private String getServiciosHoteldo(HotelBean hotel, org.tempuri.xml.hd.book.Booking bookResp){
		
		StringBuffer buf = new StringBuffer();

		Map<String, RoomTypeBean> roomMap = hotel.getRoomsType();
		
		List<org.tempuri.xml.hd.book.Room> roomBook =  bookResp.getRooms();
		
		
		Map<String, org.tempuri.xml.hd.book.Room> roomBookMap = new HashMap<String, org.tempuri.xml.hd.book.Room>(); 
		
		for(org.tempuri.xml.hd.book.Room room: roomBook){
			roomBookMap.put(room.getPaxId(), room);
		}
		
		for(RoomTypeBean r : roomMap.values()){
			
			for(RoomBean room: r.getRoomsSelected()){
				
//					buf.append("<tr>");
//					buf.append("<td colspan=\"3\">");
//					buf.append("	<table>");
//					buf.append("		<tr>");
//					buf.append("			<td style=\"width:20px;\">");
//					buf.append("				<span class=\"ui-icon ui-icon-person\"></span>");
//					buf.append("			</td>");
//					
//					buf.append("		</tr>");
//					buf.append("	</table>");
//					buf.append("</td>");
//					buf.append("<tr>");
//					buf.append("	<td>");
//					buf.append("		<br/>");
//					buf.append("	</td>");
//					buf.append("</tr>");
				
				room.getId();
				
				
				buf.append("<tr>");
				buf.append("	<td style=\"width:90px;\">");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+((room.getCantidad() != 1) ? room.getCantidad() +" Habitaciones ": "1 Habitación "));
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+room.getDescripcion());
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-size: 12px;\">");
				buf.append("			"+room.getRegimenSeleccionado().getDescPlanComida());
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("	<td>");
				buf.append("		<span class=\"textBody\" style=\"font-weight: bold;font-size: 12px;\">");
				buf.append("			"+ ((r.getNumAdultos() != 1) ? r.getNumAdultos() +" Adultos ": "1 Adulto ")+((r.getNumChild() != 1) ? r.getNumChild() +" Niños ": "1 Niño "));
				buf.append("		</span>");
				buf.append("	</td>");
				buf.append("</tr>");
				buf.append("<tr>");
				buf.append("	<td>");
				buf.append("	</td>");
				buf.append("	<td colspan=\"3\">");
				buf.append("		<table>");
				buf.append("			<tr>");
				buf.append("				<td class=\"textBody\" style=\"font-size: 11px; text-align:left;\"> <br/>");
				buf.append("						"+ room.getRegimenSeleccionado().getCancelationDesc());
				buf.append("				</td>");
				buf.append("			</tr>");
				buf.append("		</table>");
				buf.append("	</td>");
				buf.append("</tr>");
				buf.append("<tr>");
				buf.append("	<td colspan=\"4\">");
				buf.append("		<br/>");
				buf.append("		<br/>");
				buf.append("	</td>");
				buf.append("</tr>");
			}
		}
		
		if(hotel.getObservacionesHotel()!=null && !hotel.getObservacionesHotel().isEmpty()){
			buf.append("<tr>");
			buf.append("	<td colspan=\"4\" style=\"color: #a40000;text-align: center;\">");
			buf.append("		"+hotel.getObservacionesHotel());
			buf.append("		<br/>");
			buf.append("	</td>");
			buf.append("</tr>");
		}
		
		return buf.toString();
		
	}
	
	public void generaBonoTor(String file, String voucher){
		
		try{
		
			fileXml.archivoXML1(voucher, "bonos/"+file,false);
		
		}catch(Exception e){
			logger.debug(e.getMessage(), e);
		}
	}
	
	public void renderPdf(String ficheroHTML, String archivo){
		try{
			OutputStream stream = new FileOutputStream(VariablesApp.getRutaXML()+"/bonos/"+archivo);
	//		String ficheroPDF = VariablesApp.getRutaXML()"G:\\plantilla3.pdf";
	//        OutputStream os = new FileOutputStream(ficheroPDF);
			
			ITextRenderer renderer = new ITextRenderer();
			String url = new File(VariablesApp.getRutaXML()+"bonos/"+ficheroHTML).toURI().toURL().toString();
			renderer.setDocument(url);
	        renderer.layout();
	        //renderer.createPDF(stream);
	        System.out.println("archivoCreado");
	        stream.close();
		} catch (Exception e) {
	      e.printStackTrace(); 
	    } 
	}
}
