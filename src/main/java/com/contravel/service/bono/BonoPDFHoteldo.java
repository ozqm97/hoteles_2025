package com.contravel.service.bono;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.tempuri.xml.hd.book.Booking;
import org.tempuri.xml.hd.book.Room;

import com.contravel.data.HotelBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.lang.VariablesApp;
import com.contravel.service.BonoHoteles;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

public class BonoPDFHoteldo extends BonoPDF {

	public boolean generaBono(BookingResponse resp, HotelBean hotelSelect, String referencia, String context, HuespedInfo huesped) {
		
		try{
			
			Booking bookResp = (Booking)resp.getObjectResponse();
			SearchVo search = huesped.getSearch();
			
			//genera bono html
			BonoHoteles bonoHotel = new BonoHoteles();
			bonoHotel.generaBonoHoteldo(bookResp, hotelSelect ,search, referencia, context, huesped);
			//fin bono html
			
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			String fileDest = VariablesApp.getRutaXML()+"bonos/bono"+hotelSelect.getGlobalizerType().toString()+"_"+bookResp.getConfirmationid()+".pdf";
			
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileDest));
			document.open();
			
			HconLogoVo datoLogo = getLogoAgencia(bookResp.getConfirmationid(), hotelSelect.getGlobalizerType());
			
			if(datoLogo!=null){
				byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
				addImgesHeader(document, writer,bytes,datoLogo.getWidth(),globalizerImg(hotelSelect.getGlobalizerType(), context),datoLogo.isShowOperator());
			}else{
				addImgesHeaderDefault(document, writer,context+"image/logoContravel.jpg",115,globalizerImg(hotelSelect.getGlobalizerType(), context));
			}
			
			setHeader(document, writer, bookResp.getConfirmationid());
			setReference(document, writer, referencia);
			
			DatosReservaBono datosReserva = new DatosReservaBono();
			datosReserva.setTitular(huesped.getNombre()+" "+huesped.getApellido());
			datosReserva.setEntrada(search.getFechaEntrada());
			datosReserva.setSalida(search.getFechaSalida());
			
			String hab = hotelSelect.getNumCuartos()+"";
			String noches = !"1".equals(search.getNumNomches())?search.getNumNomches()+" Noches ": " 1 Noche ";
			String habNoches = (hab!=null && "1".equals(hab)?hab+" Habitación":hab + " Habitaciones ")+" "+noches;
			datosReserva.setHabNoches(habNoches);
			
			setDatosReserva(document, writer, datosReserva);
			
			
			//servicios
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();
			List<Room> roomBook =  bookResp.getRooms();
			Map<String, Room> roomBookMap = new HashMap<String, Room>(); 
			
			for(Room room: roomBook){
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
			
			setServicios(document, writer, datos, null, hotelSelect.getObservacionesHotel());
			
			
			//fin servicios
			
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
			asistencia.add("Pagadero a través de la sociedad de Hoteldo que corresponda en función del destino reservado, actuando como agente respecto a la sociedad explotadora del Hotel.");
			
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
