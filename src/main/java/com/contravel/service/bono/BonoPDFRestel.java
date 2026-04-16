package com.contravel.service.bono;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import com.contravel.data.HotelBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.config.HconLogoVo;
import com.contravel.globalizer.restel.bono.output.Linea;
import com.contravel.globalizer.restel.bono.output.Reserva;
import com.contravel.lang.VariablesApp;
import com.contravel.service.BonoHoteles;
import com.contravel.service.dao.restel.BonoRestelDao;
import com.itextpdf.text.Document;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.pdf.PdfWriter;

public class BonoPDFRestel extends BonoPDF {

	public boolean generaBono(BookingResponse resp, HotelBean hotel, String referencia, String context, HuespedInfo huesped) {
		
		try{
			
			
			
			BonoRestelDao bonoRestel = new BonoRestelDao();
			
			Reserva reserva = bonoRestel.getBono(resp.getCveReserva());
			SearchVo search = huesped.getSearch();
			
			//bono html
			BonoHoteles bonoHotel = new BonoHoteles();
			bonoHotel.generaBonoRestel(reserva, hotel ,search, resp.getPoliticaCancel().getMensajeCanc(), referencia, context, huesped);
			//fin html
			
			Document document = new Document(PageSize.LETTER, -25, -25, 5, 10);
			
			String fileDest = VariablesApp.getRutaXML()+"bonos/bono"+ resp.getPlataforma().toString()+"_"+reserva.getLocalizadorLargo()+".pdf";
			
			PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(fileDest));
			document.open();
			
			HconLogoVo datoLogo = getLogoAgencia(reserva.getLocalizadorLargo(), resp.getPlataforma());
			
			if(datoLogo!=null){
				byte[] bytes = datoLogo.getImgData().getBytes(1, (int)datoLogo.getImgData().length());
				addImgesHeader(document, writer,bytes,datoLogo.getWidth(),globalizerImg(resp.getPlataforma(), context), datoLogo.isShowOperator());
			}else{
				addImgesHeaderDefault(document, writer,context+"image/logoContravel.jpg",115,globalizerImg(resp.getPlataforma(), context));
			}
			
			setHeader(document, writer, reserva.getLocalizadorLargo());
			setReference(document, writer, referencia);
			
			DatosReservaBono datosReserva = new DatosReservaBono();
			datosReserva.setTitular(huesped.getNombre() + " " + huesped.getApellido());
			datosReserva.setEntrada(search.getFechaEntrada());
			datosReserva.setSalida(search.getFechaSalida());
			
			String hab = reserva.getTotalNHab();
			String noches = !"1".equals(search.getNumNomches())?search.getNumNomches()+" Noches ": " 1 Noche ";
			String habNoches = (hab!=null && "1".equals(hab)?hab+" Habitación":hab + " Habitaciones ")+" "+noches;
			datosReserva.setHabNoches(habNoches);
			
			setDatosReserva(document, writer, datosReserva);
			
			
			List<ServicioBono> datos = new ArrayList<ServicioBono>();
			
//			Map<String, RoomTypeBean> roomMap = hotel.getRoomsType();
//			
//			for(RoomTypeBean r : roomMap.values()){
//				
//				for(RoomBean room: r.getRoomsSelected()){
//					ServicioBono dato = new ServicioBono();
//					dato.setNumHabitaciones((room.getCantidad() != 1) ? room.getCantidad() +" Habitaciones ": "1 Habitación ");
//					dato.setTipoHabitacion(room.getDescripcion());
//					dato.setRegimen(room.getRegimenSeleccionado().getDescPlanComida());
//					dato.setHuespedes(((r.getNumAdultos() != 1) ? r.getNumAdultos() +" Adultos ": "1 Adulto ")+((r.getNumChild() != 1) ? r.getNumChild() +" Niños ": "1 Niño "));
//					//dato.setTituloNotas("08-feb-2018 a \n 09-feb-2018 : ");
//					//dato.setNotas();
//					//dato.setMsgCancel("Cancelaciones despues del 15-dic-2017 se hará un cargo del 100%. ");
//					
//					datos.add(dato);
//				}
//			}
			
			for(Linea r : reserva.getLineas().getLinea()){
				
					ServicioBono dato = new ServicioBono();
					dato.setNumHabitaciones((!r.getLinNHabitaciones().equals("1")) ? r.getLinNHabitaciones() +" Habitaciones ": "1 Habitación ");
					dato.setTipoHabitacion(r.getLinTipoHabitaciones());
					dato.setRegimen(descripcionRegimen(r.getLinCodRegimen()));
					dato.setHuespedes(((!r.getLinAdultos().equals("1")) ? r.getLinAdultos() +" Adultos ": "1 Adulto ")+((!r.getLinNinos().equals("1")) ? r.getLinNinos() +" Niños ": "1 Niño "));
					dato.setTituloNotas(r.getLinFecha()+" - "+r.getLinFecha2());
					dato.setNotas("");
					//dato.setMsgCancel("Cancelaciones despues del 15-dic-2017 se hará un cargo del 100%. ");
					
					datos.add(dato);
			}
			
			setServicios(document, writer, datos, resp.getPoliticaCancel().getMensajeCanc(), resp.getPoliticaCancel().getObservacionesHotel().toString());
			
			String mapGeo = "";
			if(hotel.getHotelDetail()!=null){
				double latitude = hotel.getHotelDetail().getLatitude();
				double longitude = hotel.getHotelDetail().getLongitude();
				
				if(latitude==0.0){
					mapGeo = context+"image/mesh.png "; 
				
				}else{
					mapGeo = "http://maps.googleapis.com/maps/api/staticmap?center="+latitude+","+longitude+"&zoom=14&size=285x235&markers=color:red|"+latitude+","+longitude+"&sensor=false&key="+VariablesApp.getParameter("GEO_API_KEY"); 
				}
				
				if(reserva.getHotelDatos()!=null){
					if(reserva.getHotelDatos().getHotTelefono()!=null){
						hotel.getHotelDetail().setTelephone(reserva.getHotelDatos().getHotTelefono());
					}
				}
			}
			
			setDatosHotel(document, writer, hotel, mapGeo, context);
			
			List<String> asistencia = new ArrayList<String>();
			asistencia.add("Asistencia cliente 24H: (+34) 91 310 85 07");
			
			
			setAsistencia(document, writer, asistencia);
			
			document.close();
			
			HConPosterioresDao.updateField(resp.getCveReserva(),  resp.getPlataforma().toInt(), HConPosterioresDao.FIELD_RUTA_BONO, fileDest);
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
	}
	
	private String descripcionRegimen(String cod) {
		if("OB".equals(cod)||"RO".equals(cod)||"SA".equals(cod)){
			return "Solo habitacion";
		} else if("BB".equals(cod)||"AD".equals(cod)){
			return "Desayuno incluido";
		} else if("HB".equals(cod)||"MP".equals(cod)){
			return "Media pension";
		} else if("FB".equals(cod)||"PC".equals(cod)){
			return "Pension completa";
		} else if("TI".equals(cod)||"AI".equals(cod)){
			return "Todo incluido";
		}
		return "";
	}
}
