package com.contravel.service.bono;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import com.contravel.data.HotelBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.lang.VariablesApp;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

import es.juniper.www.webservice._2007.JP_Reservation;

public class BonoPDFLCI extends BonoPDF {

	public boolean generaBono(BookingResponse resp, HotelBean hotel, String referencia, String context, HuespedInfo huesped) {
		
		try{
			
			JP_Reservation respConfirm = (JP_Reservation)resp.getObjectResponse();
			
			
			//inicia bono pdf
			
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			String fileDest = VariablesApp.getRutaXML()+"bonos/bono"+hotel.getGlobalizerType().toString()+"_"+resp.getCveReserva()+".pdf";
			
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileDest));
			document.open();
			
			HconLogoVo datoLogo = getLogoAgencia(resp.getCveReserva(), hotel.getGlobalizerType());
			
			if(datoLogo!=null){
				byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
				addImgesHeader(document, writer,bytes,datoLogo.getWidth(),globalizerImg(hotel.getGlobalizerType(), context),datoLogo.isShowOperator());
			}else{
				addImgesHeaderDefault(document, writer,context+"image/logoContravel.jpg",115,globalizerImg(hotel.getGlobalizerType(), context));
			}
			
			setHeader(document, writer, resp.getCveReserva());
			setReference(document, writer, referencia+"-"+respConfirm.getLocator());
			
			DatosReservaBono datosReserva = new DatosReservaBono();
			
			datosReserva.setTitular(huesped.getNombre()+" "+huesped.getApellido());
			
			datosReserva.setEntrada(huesped.getSearch().getFechaEntrada());
			datosReserva.setSalida(huesped.getSearch().getFechaSalida());
			 
			String hab = hotel.getNumCuartos()+"";
			String noches = !"1".equals(huesped.getSearch().getNumNomches())?huesped.getSearch().getNumNomches()+" Noches ": " 1 Noche ";
			String habNoches = (hab!=null && "1".equals(hab)?hab+" Habitación":hab + " Habitaciones ")+" "+noches;
			datosReserva.setHabNoches(habNoches);
			
			setDatosReserva(document, writer, datosReserva);
			
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			
			RoomTypeBean roomType = hotel.getRoomTypeSelected();
			for(RoomBean room : roomType.getRooms()){
				ServicioBono dato = new ServicioBono();
				dato.setNumHabitaciones((room.getCantidad() != 1) ? room.getCantidad() +" Habitaciones ": "1 Habitación  ");
				dato.setTipoHabitacion(room.getDescripcion());
				dato.setRegimen(room.getRegimenSeleccionado().getDescPlanComida());
				dato.setHuespedes(((room.getNumAdultos() != 1) ? room.getNumAdultos() +" Adultos ": "1 Adulto ")+((room.getNumChild() != 1) ? room.getNumChild() +" Niños ": "1 Niño "));
				
				datos.add(dato);
			}
			
			String obs = "";
			if(huesped.getPoliticaCanc().getObservacionesHotel()!=null){
				obs = huesped.getPoliticaCanc().getObservacionesHotel().toString().replace("<br>", "");
			}
			
			setServicios(document, writer, datos, huesped.getPoliticaCanc().getMensajeCanc(), obs);
			
			String mapGeo = "";
			
			if(hotel.getHotelDetail() != null){
				double latitude = hotel.getHotelDetail().getLatitude();
				double longitude = hotel.getHotelDetail().getLongitude();
				
				
				if(latitude==0.0){
					mapGeo = context+"image/mesh.png "; 
				
				}else{
					mapGeo = "http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&zoom=14&size=285x235&markers=color:red|"+latitude+","+longitude+"&sensor=false&key="+VariablesApp.getParameter("GEO_API_KEY"); 
				}
			}else{
				mapGeo = context+"image/mesh.png";
			}
			
			setDatosHotel(document, writer, hotel, mapGeo, context);
			
			List<String> asistencia = new ArrayList<>();
			asistencia.add("Asistencia cliente 24H: +7 499 350 79 91");
			asistencia.add("                                     +1 305 529 36 38");
			asistencia.add("                                     +1 305 529 36 38");
			asistencia.add("LATIN AMERICA : +52 1 55 6656 07 46");
			asistencia.add("SWITZERLAND / GERMANY / AUSTRIA : +41 (0)22 501 70 33");
			
			setAsistencia(document, writer, asistencia);
			
			document.close();
			
			HConPosterioresDao.updateField(resp.getCveReserva(), hotel.getGlobalizerType().toInt(), HConPosterioresDao.FIELD_RUTA_BONO,VariablesApp.getRutaXML()+"bonos/bono"+hotel.getGlobalizerType().toString()+"_"+resp.getCveReserva()+".pdf");
			
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
	}
}
