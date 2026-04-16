package com.contravel.reservation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PoliticaCanBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.HConHuespedDao;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.HtsHabitacionDao;
import com.contravel.database.logic.HtsHabitacionVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.database.logic.TipoHuespedEnum;
import com.contravel.globalizer.restel.confirm.output.ErrorConfirm;
import com.contravel.globalizer.restel.confirm.output.ParametrosResConfirm;
import com.contravel.globalizer.restel.confirm.output.RespuestaConfirm;
import com.contravel.globalizer.restel.reserva.output.ParametrosResReserva;
import com.contravel.globalizer.restel.reserva.output.RespuestaReserva;
import com.contravel.interfaces.BookingReserva;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.ServiceActionEnum;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.service.dao.restel.AnnulConfirmRestelDao;
import com.contravel.service.dao.restel.ReservaRestelDao;

public class BookingReservaRestel implements BookingReserva {

	public static final Logger logger = Logger.getLogger(BookingReservaRestel.class);
	
	private ReservaRestelDao reservaRestel = new ReservaRestelDao();
	
	private AnnulConfirmRestelDao confirmDao = new AnnulConfirmRestelDao();
	
	private DatosGeneralesManaged datosGenerales;
	
	public BookingReservaRestel() {
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}
			
	@Override
	public BookingResponse makeReservation(UsuarioSesion usuario, HotelBean hotel, HuespedInfo info) {
		
		BookingResponse response = new BookingResponse(99,"Error Desconocido",true);
		
		response = book(usuario, hotel, info);
		
		if(response.getCodeError() == 200){
			GenericResponse respConfirm = confirmaReserva(response.getCveReserva(), hotel, info.getPoliticaCanc());
			response.setCodeError(respConfirm.getCodeError());
			
			if(respConfirm.getCodeError() == 200){
				
				response.setPlataforma(hotel.getGlobalizerType());
				response.setPoliticaCancel(info.getPoliticaCanc());
				
			}else if(respConfirm.getObjectResponse() != null ){
    			RespuestaConfirm rconfirm = (RespuestaConfirm)respConfirm.getObjectResponse();
    			
        		if(rconfirm.getParametros() != null && rconfirm.getParametros().getError() != null){
        			
        			ErrorConfirm err = rconfirm.getParametros().getError();
        			response.setMessage(err.getDescripcion());
        		}
        	}else{
        		StringBuffer buf = new StringBuffer();
    			buf.append("Error de confirmar reservación IMPORTANTE!\r\n");
    			buf.append("\r\nRevisar duplicidad de reservaciones");
    			response.setDescripcionError(buf.toString());
        		response.setMessage("Error al confirmar reserva");
        	}
			
		}else if(response.getCodeError() != 200){
			StringBuffer buf = new StringBuffer();
			buf.append("Error de crear reservación!\r\n");
			response.setDescripcionError(buf.toString());
		}
		
		
		return response;
	}
	
	private GenericResponse confirmaReserva(String cveReserva, HotelBean hotel, PoliticaCanBean politicaCancel){
		
		GenericResponse resp = confirmDao.executeAction(cveReserva, ServiceActionEnum.TYPE_RS_CONFIRM);
		
		try{
			if(200 == resp.getCodeError()){
	    		
	    		RespuestaConfirm response = (RespuestaConfirm)resp.getObjectResponse();
	        	
	        	ParametrosResConfirm confirmRes =response.getParametros();
	    		//getPoliticaRes(conf); // se actualizan las politicas
	    		
	    		confirmRes.getLocalizador();
	    		String localizador = confirmRes.getLocalizadorCorto();
	    		boolean update = HConReservationsDao.updateConcatData(confirmRes.getLocalizador(),HotelPlataformEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS, "|localizador_corto="+localizador);
	    		if(!update){
	    			update = HConReservationsDao.updateConcatData(confirmRes.getLocalizador(),HotelPlataformEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS, "|localizador_corto="+localizador);
	    		}
	    		
	    		actualizaHabitacionesBaseDatos(confirmRes, hotel);
	    		
	    		if(update){
	        		update = HConReservationsDao.updateStatus(cveReserva, HotelPlataformEnum.TYPE_RS.toInt(), StatusReservaEnum.STATUS_CONFIM);
	        		if(!update){
	        			update = HConReservationsDao.updateStatus(cveReserva, HotelPlataformEnum.TYPE_RS.toInt(), StatusReservaEnum.STATUS_CONFIM);
	        		}
	        			
					//Se actualizan las fechas limite para cancelar
					//HConPosterioresDao.updateField(conf.getIdentificador(), GlobalizerTypeEnum.TYPE_RS.toInt(), HConPosterioresDao.FIELD_FECHA_IMPRIMIR,BasicFunctions.dateToString(politicaCancel.getFechaLimiteDate(), "dd 'de' MMMM 'del' yyyy"));
					HConPosterioresDao.updateFieldFecha(cveReserva, HotelPlataformEnum.TYPE_RS.toInt(), HConPosterioresDao.FIELD_FECHA_LIMITE,politicaCancel.getFechaLimiteDate());
					HConPosterioresDao.updateField(cveReserva, HotelPlataformEnum.TYPE_RS.toInt(), HConPosterioresDao.FIELD_MENSAJE_CANCELAR,politicaCancel.getMensajeCanc());
					
	    		}
	    		
	    	}
		}catch (Exception e) {
	    	resp.setMessage("Error al confirmar reserva");
			logger.debug("Error al confirmar reserva:",e);
		}
		
		return resp;
	}
	
	
	private BookingResponse book(UsuarioSesion usuario, HotelBean hotel, HuespedInfo info){
		
		BookingResponse response = new BookingResponse(99,"Error Desconocido",true);

		try {
			Collection<RoomTypeBean> roomsType = hotel.getRoomsType().values();
			List<String> linList = new ArrayList<String>();
			
			for(RoomTypeBean roomT: roomsType){
				for(RoomBean room: roomT.getRooms()){
					
					// unicamente se toma en cuenta la cantidad para saber si es el cuarto seleccionado
					int cantidad = room.getCantidad();
					if(cantidad > 0){
						RegimenBean regimen = room.getRegimenSeleccionado();
						linList.addAll(regimen.getCodigoRegimenLin());
					}
					
				}
			}
			
			
			RespuestaReserva result = reservaRestel.makeReserva(info,hotel, linList);

			if(result == null){
				response = new BookingResponse(11,"No se completo la reservacion", true);
			}else{
				ParametrosResReserva param = result.getParametros();
				
				if(!"00".equals(param.getEstado())){
					logger.debug(hotel.getIdHotel()+""+hotel.getName()+" "+(param.getError()!= null?param.getError().getDescripcion():"")+" "+param.getDatos());
						response = new BookingResponse(99, param.getError()!= null?param.getError().getDescripcion():param.getDatos(), true);
						response.setObjectResponse(response);
					
				} else {
					
					String refAg = null;
					if(info.getRefAgencia()!=null && !info.getRefAgencia().isEmpty()){
						refAg = info.getRefAgencia().replaceAll("-", "");
					}
					
					Double precioTotal = calculaMontoTotal(hotel, info);
					
					HConReservationsVo reserva = new HConReservationsVo();
					reserva.setCveReservacion(param.getNLocalizador());
					reserva.setCveUsuario(usuario.getUsuario());
					reserva.setCveAgencia(usuario.getAgencia().getReferencia());
					reserva.setRefAgencia(refAg);
					reserva.setNomAgencia(usuario.getAgencia().getNombre());
					
					reserva.setStatusReserva(StatusReservaEnum.STATUS_INPROGRESS);
					
					reserva.setFchCheckin(info.getSearch().getCheckIn());
					reserva.setFchCheckout(info.getSearch().getCheckOut());
					reserva.setCveHotel(hotel.getIdHotel());
					reserva.setNomHotel(hotel.getName());
					reserva.setNochesTotales(info.getSearch().getNumNomches());
					reserva.setPrecioTotal(""+precioTotal);
					reserva.setAvailStatus(hotel.getAvailStatus());
					reserva.setCurrency(param.getDivisaTotal());
					reserva.setCvePlataforma(hotel.getGlobalizerType().toInt());
					reserva.setPrecioNeto( ""+hotel.getPrecioNeto());
					reserva.setPagoAgencia(""+hotel.getPrecioAgencia());
					reserva.setPrecioResponse(param.getImporteTotalReserva());
					reserva.setComision(hotel.getComision());
					reserva.setComisionCliente(hotel.getComisionCliente());
					reserva.setFormaPago(datosGenerales.getTipoPago());
					reserva.setDestino(hotel.getCityName());
					reserva.setPais(hotel.getCountry());
					
//					boolean insertReserva = HConReservationsDao.insertRecord(param.getNLocalizador(),HotelPlataformEnum.TYPE_RS.toInt(), usuario.getUsuario(),usuario.getAgencia().getReferencia(), refAg, usuario.getAgencia().getNombre(),
//							StatusReservaEnum.STATUS_INPROGRESS,
//							info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
//							hotel.getName(), info.getSearch().getNumNomches(), precioTotal,
//							hotel.getAvailStatus(), param.getDivisaTotal(), hotel.getPrecioNeto(), hotel.getPrecioAgencia(), param.getImporteTotalReserva(), hotel.getComision() ,
//							hotel.getComisionCliente(),datosGenerales.getTipoPago(),
//							hotel.getCityName(), hotel.getCountry());
//					
//					if(!insertReserva){
//						HConReservationsDao.insertRecord(param.getNLocalizador(),HotelPlataformEnum.TYPE_RS.toInt(), usuario.getUsuario(), usuario.getAgencia().getReferencia(), refAg, usuario.getAgencia().getNombre(),
//								StatusReservaEnum.STATUS_INPROGRESS,
//								info.getSearch().getCheckIn(), info.getSearch().getCheckOut(), hotel.getIdHotel(),
//								hotel.getName(), info.getSearch().getNumNomches(), precioTotal,
//								hotel.getAvailStatus(), param.getDivisaTotal(), hotel.getPrecioNeto(), hotel.getPrecioAgencia(), param.getImporteTotalReserva(), hotel.getComision() ,
//								hotel.getComisionCliente(),datosGenerales.getTipoPago(),
//								hotel.getCityName(), hotel.getCountry());
//					}
					
					if(!HConReservationsDao.insertRecord(reserva)){
						HConReservationsDao.insertRecord(reserva);
					}
					
					
					boolean insertHuesped = HConHuespedDao.insertRecord(param.getNLocalizador()+"",HotelPlataformEnum.TYPE_RS.toInt(), usuario.getAgencia().getReferencia(), TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(), info.getNombre(), info.getApellido(), info.getEdad()+"", info.getEmail(),info.getTelefono(), "");
					
					if(!insertHuesped){
						HConHuespedDao.insertRecord(param.getNLocalizador()+"",HotelPlataformEnum.TYPE_RS.toInt(), usuario.getAgencia().getReferencia(), TipoHuespedEnum.TIPO_CLIENTE, info.getTitulo(), info.getNombre(), info.getApellido(), info.getEdad()+"", info.getEmail(), info.getTelefono(), "");
					}
					
					//TODO lista de respuestas en genericResponse
					response = new BookingResponse(200,"success",false);
					
					String msgCancelar = info.getPoliticaCanc().getMensajeCanc(); //creaMensajeCancelacion(canPol);
					HConPosterioresDao.insertRecord(param.getNLocalizador()+"",HotelPlataformEnum.TYPE_RS.toInt(), "", info.getPoliticaCanc().getFechaLimiteDate(), msgCancelar, info.getPoliticaCanc().getObservacionesHotel().toString(), info.getPoliticaCanc().getPorcentajeGasto(), info.getPoliticaCanc().getHorasAntelacion(), info.getEmailAgencia());
					
					response.setCveReserva(param.getNLocalizador());
					response.setObjectResponse(param);
				}
			}
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			logger.debug("Fallo al realizar reservacion: "+e.getMessage());
			e.printStackTrace();
		}
		return response;
		
		
	}
	
	//TODO parche forma de pago Deposito/transferencia
	private Double calculaMontoTotal(HotelBean hotel, HuespedInfo info) {
		PaymentData payment = info.getPayment();
		if("DT".equals(payment.getType()) && datosGenerales.getCargoServicioElegido() > 0d){
			
			hotel.setPrecioTotal(RateService.removeBankCharge(hotel.getPrecioTotal(), datosGenerales.getCargoServicioElegido()));
			datosGenerales.setTipoPago(payment.getType());
		}
		return hotel.getPrecioTotal();
	}
	
	private void actualizaHabitacionesBaseDatos(ParametrosResConfirm confirmRes, HotelBean hotel) {
		
		try{
			
			List<RoomTypeBean> roomsType = hotel.getListTypeRoom();
			
			for(RoomTypeBean roomT: roomsType){
				for(RoomBean room: roomT.getRooms()){
					
					
					// unicamente se toma en cuenta la cantidad para saber si es el cuarto seleccionado
					int cantidad = room.getCantidad();
					if(cantidad > 0){
						RegimenBean regimen = room.getRegimenSeleccionado();
						
						HtsHabitacionVo dato = new HtsHabitacionVo();
						dato.setCveReservacion(confirmRes.getLocalizador());
						dato.setCvePlataforma(HotelPlataformEnum.TYPE_RS.toInt());
						dato.setNomHabitacion(room.getDescripcion());
						dato.setRegimen(regimen.getDescPlanComida());
						dato.setCantidad(cantidad);
						dato.setAdultos(roomT.getNumAdultos());
						dato.setChidren(roomT.getNumChild());
						HtsHabitacionDao.insertRecord(dato);
					}
					
				}
			}
			
		}catch(Exception e){
			logger.debug("Error al obtener habitaciones Restel", e);
		}
		
	}

}
