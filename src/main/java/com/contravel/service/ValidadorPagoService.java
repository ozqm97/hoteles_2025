package com.contravel.service;

import org.apache.log4j.Logger;

import com.contravel.common.utils.GenericResponse;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PaymentPlataformEnum;
import com.contravel.service.pago.PagoTarjeta;

public class ValidadorPagoService {

	public static final Logger logger = Logger.getLogger(ValidadorPagoService.class);
			
	public GenericResponse validaCibersource(PaymentData payment, Integer cvePlat, String cveReserva){
		GenericResponse resp = new GenericResponse(99,"Error desconocido",false);
		logger.debug("Validando Pago Cybersource espere......");
		try{
			
			PagoTarjeta pago = new PagoTarjeta();
			
			resp = pago.enviaCybersource(payment);
			pago.registraRespuestaSolicitud(payment, cveReserva, cvePlat, PaymentPlataformEnum.CYBERSOURCE.name(), resp);
			
			payment.setCyberRespId(resp.getResponseMessage());
			
			
		}catch(Exception e){
			logger.debug("Error en Validador Cybersource",e);
		}
		
		return resp;
		
	}
}
