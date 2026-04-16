package com.contravel.reservation;

import java.util.Date;

import com.contravel.data.app.PoliticaCanBean;
import com.contravel.email.EmailUtils;
import com.contravel.iris.VerificaCredito;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class ValidacionesCheckin {

	public void validaFormaPago(PoliticaCanBean politica, Date checkIn, VerificaCredito credito, boolean agenciaAdmin, int diasValidosFechaLimite){
		
		int diferenciaDias =  BasicFunctions.daysBetweenDatesFloor(politica.getFechaLimiteDate(), new Date(System.currentTimeMillis()));
		
		int diferenciaDiasTarejta =  BasicFunctions.daysBetweenDatesFloor(checkIn, new Date(System.currentTimeMillis()));
		
		String diasValidosCreditoStr = VariablesApp.getParameterInmediate("DIAS_VALIDOS_RESERVAS_CREDITO");
		String diasValidosTarjetaStr = VariablesApp.getParameterInmediate("DIAS_VALIDOS_RESERVAS_TARJETA");
		
		int diasValidosCredito = diasValidosCreditoStr != null && !diasValidosCreditoStr.isEmpty() ? Integer.parseInt(diasValidosCreditoStr) : 1;
		int diasValidosTarjeta = diasValidosTarjetaStr != null && !diasValidosTarjetaStr.isEmpty() ? Integer.parseInt(diasValidosTarjetaStr) : 1;
		politica.setValidaCredito(credito.isCreditoSuficiente());
		
		if(agenciaAdmin){
			politica.setCausaInvalida("");
			politica.setValidaFechaLimite(true);
			politica.setValidaParaReserv(true);
			//politicaBeanPrim.setMensajePagoLimite("Favor de contactar al CAA para confirmar que su reservación este correctamente CONFIRMADA");
		}else if(diferenciaDiasTarejta >= diasValidosTarjeta){
			politica.setCausaInvalida("");
			politica.setValidaFechaLimite(true);
			politica.setValidaParaReserv(true);
		}else{
			
			if(politica.isEntraEnGastos() && !politica.isValidaParaReserv()){
				
				politica.setValidaCredito(false);
				politica.setValidaFechaLimite(false);
				
			}else if ( politica.isEntraEnGastos() && !credito.isCreditoSuficiente()){
				politica.setCausaInvalida("ESTA RESERVACION DEBE SER PAGADA INMEDIATAMENTE, CREDITO INSUFICIENTE");
				politica.setValidaCredito(false);
				politica.setValidaFechaLimite(false);
				politica.setValidaParaReserv(false);
			}else if( diferenciaDias < diasValidosFechaLimite ){
				politica.setCausaInvalida("RESERVACIONES CON MENOS DE "+diasValidosFechaLimite+(diasValidosFechaLimite==1?" DIA":" DIAS")+" ANTES DE LA FECHA LIMITE DE PAGO DEBEN SER PAGADAS INMEDIATAMENTE");
				politica.setValidaCredito(false);
				politica.setValidaFechaLimite(false);
				politica.setValidaParaReserv(false);
			}else{
				politica.setValidaParaReserv(true);
			}
			
			if(politica.isValidaParaReserv()){
				politica.setCausaInvalida("");
				politica.setValidaFechaLimite(true);
			}
		}
		
		if(credito.isCreditoSuficiente() && politica.isEntraEnGastos() && !agenciaAdmin){
			
			diferenciaDias =  BasicFunctions.daysBetweenDatesFloor(checkIn,new Date(System.currentTimeMillis()));
			
			if(diferenciaDias < diasValidosCredito+1){
				//politica.setMensajePagoLimite("Favor de contactar al CAA para validar que su reservación este correctamente CONFIRMADA");
				politica.setValidarReservaCAA(true);
			}
			
			if( diferenciaDias < diasValidosCredito ){
				String msg = VariablesApp.getParameterInmediate("DIAS_VALIDOS_RESERVA_CREDITO_MSG");
				politica.setCausaInvalida(msg);
				politica.setValidaCredito(false);
				politica.setValidaFechaLimite(false);
				//politica.setValidaParaReserv(false);
			}else{
				politica.setValidaParaReserv(true);
				politica.setValidaCredito(true);
			}
			
			
			
		}
		
	}
	
	public void sendMsgValidacion(String cveReserva, PoliticaCanBean politica){
		
		try{
			String email = VariablesApp.getParameterInmediate("EMAIL_VALIDA_RESERVAS");
			
			if(politica.isValidarReservaCAA()){
				StringBuffer buf = new StringBuffer();
				buf.append("Reservacion pagada con credito proxima al checkin, validar con el operador\r\n");
				buf.append("\r\n");
				buf.append("\r\n");
				buf.append("Reserva:"+cveReserva+"\r\n");
				buf.append("\r\n");
				buf.append("\r\n");
				buf.append("Usuario:"+politica.getMensajeCanc()+"\r\n");
				buf.append("\r\n");
				
				EmailUtils.emailMsg("Validar reserva pagada "+cveReserva, buf.toString(), email);
			}
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}

}
