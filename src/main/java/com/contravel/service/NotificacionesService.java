package com.contravel.service;

import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.utils.FileHelperXML;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.email.EmailService;
import com.contravel.email.EmailUtils;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class NotificacionesService {
	
	public static final Logger logger = Logger.getLogger(NotificacionesService.class);
			
	private EmailService emailService = new EmailService();
	
	public boolean notificaError(BookingResponse response, UsuarioSesion usuario, HotelPlataformEnum plat, List<String> filesXml){
		
		StringBuffer buf = new StringBuffer();
		buf.append(""+response.getDescripcionError()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(""+response.getMessage()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getCodeError()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append("Agencia: "+usuario.getAgencia().getReferencia()+" Usuario:"+usuario.getUsuario()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getResponseMessage()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getResponseMessage2()+"\r\n");
		
		if(filesXml != null && !filesXml.isEmpty()){
			
			FileHelperXML fileXml = VariablesApp.getFileHelperXml(plat);
			
			String currentPath = fileXml.getCurrentPathFilesXml();
			fileXml.copyToFolder(currentPath, filesXml);
			
			String[] filePaths = filesXml.toArray(new String[0]);
			for(int i = 0;i < filePaths.length; i++){
				filePaths[i] = currentPath + filePaths[i];
			}
			EmailUtils.errorXML("Error al crear Reserva "+plat.getName(), buf.toString(), filePaths);
			
		}else{
			EmailUtils.errorMsg("Error al crear Reserva "+plat.getName(), buf.toString());
		}
		
		
		return true;
	}
	
	public boolean notificaErrorPagoTarjeta(GenericResponse response, UsuarioSesion usuario, HotelPlataformEnum plat, List<String> filesXml){
		
		StringBuffer buf = new StringBuffer();
		buf.append(""+response.getMessage()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getCodeError()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append("Agencia: "+usuario.getAgencia().getReferencia()+" Usuario:"+usuario.getUsuario()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getResponseMessage()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getResponseMessage2()+"\r\n");
		
		if(filesXml != null && !filesXml.isEmpty()){
			
			FileHelperXML fileXml = VariablesApp.getFileHelperXml(plat);
			
			String currentPath = fileXml.getCurrentPathFilesXml();
			fileXml.copyToFolder(currentPath, filesXml);
			
			String[] filePaths = filesXml.toArray(new String[0]);
			for(int i = 0;i < filePaths.length; i++){
				filePaths[i] = currentPath + filePaths[i];
			}
			EmailUtils.errorXML("Error al Pagar Reserva "+plat.getName(), buf.toString(), filePaths);
			
		}else{
			EmailUtils.errorMsg("Error al Pagar Reserva "+plat.getName(), buf.toString());
		}
		
		
		return true;
	}
	
	public boolean notificaErrorCancelTarjeta(GenericResponse response, HotelPlataformEnum plat){
		
		StringBuffer buf = new StringBuffer();
		buf.append(""+response.getMessage()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getCodeError()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getResponseMessage()+"\r\n");
		buf.append("\r\n");
		buf.append("\r\n");
		buf.append(response.getResponseMessage2()+"\r\n");
		
		EmailUtils.errorMsg("Error al Cancelar Pago "+plat.getName(), buf.toString());
		
		return true;
	}
	
	
	public boolean notificaEmailPosterior(HotelBean hotel, BookingResponse response, UsuarioSesion usuario ){
		try{
			if(!emailService.sendEmailsPosterior(hotel, response.getCveReserva(), usuario, response.getPoliticaCancel(), 1)){
				return emailService.sendEmailsPosterior(hotel, response.getCveReserva(), usuario, response.getPoliticaCancel(), 1);
			}
			return true;
		}catch(Exception e){
			logger.debug(e.getMessage(),e);
		}
		return false;
	}
	
	public boolean notificaEmailPago(HotelBean hotel, BookingResponse response, UsuarioSesion usuario, PaymentData payment){
		
		try{
			HConReservationsVo reserva = HConReservationsDao.searchByReservation(response.getCveReserva(), hotel.getGlobalizerType().toInt());
			
			reserva.setPrecioTotalMx(hotel.getPrecioTotalMx());
			reserva.setPagoAgenciaMx(hotel.getPrecioAgenciaMx()+"");
			
			if(!emailService.sendEmailsPagada(reserva, hotel.getGlobalizerType(), usuario, null)){
				return emailService.sendEmailsPagada(reserva, hotel.getGlobalizerType(), usuario, null);
			}
			
			String diasStr = VariablesApp.getParameterInmediate("DIAS_NOTIFICA_RESERVAS");
			
			if(diasStr!=null){
				Integer dias = Integer.parseInt(diasStr);
				int diasCheckIn = BasicFunctions.daysBetweenDatesFloor(reserva.getFchCheckin(), new Date(System.currentTimeMillis()));
				if(diasCheckIn <= dias){
					emailService.sendEmailsAlertaReserva(reserva, hotel.getGlobalizerType(), usuario, payment);
				}
			}
			
			return true;
			
		}catch(Exception e){
			logger.debug(e.getMessage()+"",e);
		}
		return false;
		
	}
	

}
