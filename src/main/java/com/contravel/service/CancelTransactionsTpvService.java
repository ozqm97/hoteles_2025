package com.contravel.service;

import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.common.utils.GenericResponse;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PaymentPlataformEnum;
import com.contravel.database.logic.HtsPagosCancelDao;
import com.contravel.database.logic.HtsPagosCancelVo;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.service.pago.PagoTarjeta;
import com.contravel.service.pago.PagoTarjetaAmex;

public class CancelTransactionsTpvService {
	
	public static final Logger logger = Logger.getLogger(CancelTransactionsTpvService.class);
	
	public static void main(String[] args) {
		
		
		//pago.enviaPago(data);

	}
	
	
	public void cancelTransactions(){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try{
			
			List<HtsPagosCancelVo> cancelList =  HtsPagosCancelDao.getPagosCancel();
			
			if(cancelList != null){
				for(HtsPagosCancelVo cancelVo: cancelList){
					if(cancelVo.getReintentos() < 5){
						PagoTarjeta pago = new PagoTarjeta();
						
						logger.debug("Cancelando:"+cancelVo);
						
						try{
						
							if(HtsPagosCancelDao.PLAT_BANCARIA.equals(cancelVo.getPlataforma())){
								
								GenericResponse cancela = pago.enviaPayworksCancelacion(cancelVo);
								PaymentData payment = new PaymentData();
								payment.setOrderId(cancelVo.getReferencia());
								payment.setRefCliente(cancelVo.getRefCliente());
								payment.setReferenciaPago(cancelVo.getReferenciaPago());
								payment.setReferenceCode(cancelVo.getReferencia());
								pago.registraRespuestaSolicitud(payment, null, cancelVo.getPlatHotel(), PaymentPlataformEnum.PAYWORKS.name()+"_CANCEL", cancela);
								if(cancela.getCodeError()!=200){
									NotificacionesService notificaciones = new NotificacionesService();
									cancela.setMessage(cancela.getMessage()+" - Error al cancelar preautorización");
									notificaciones.notificaErrorCancelTarjeta(cancela, HotelPlataformEnum.toEnum(cancelVo.getPlatHotel()));
								}else{
									HtsPagosCancelDao.updateField(cancelVo.getIdCancel(), HtsPagosCancelDao.FIELD_EJECUTADO, "1");
								}
							}else if(HtsPagosCancelDao.PLAT_AMEX.equals(cancelVo.getPlataforma())){
								PagoTarjetaAmex amex = new PagoTarjetaAmex();
								
								PaymentData payment = new PaymentData();
								payment.setOrderId(cancelVo.getReferencia());
								payment.setRefCliente(cancelVo.getRefCliente());
								payment.setReferenciaPago(cancelVo.getReferenciaPago());
								payment.setReferenceCode(cancelVo.getReferencia());
								
								GenericResponse cancela = amex.enviaReembolso(payment);
								
								pago.registraRespuestaSolicitud(payment, null, cancelVo.getPlatHotel() , PaymentPlataformEnum.AMEX.name()+"_REFUND", cancela);
								if(cancela.getCodeError()!=200){
									NotificacionesService notificaciones = new NotificacionesService();
									cancela.setMessage(cancela.getMessage()+" - Error al realizar reembolso AMEX");
									notificaciones.notificaErrorCancelTarjeta(cancela, HotelPlataformEnum.toEnum(cancelVo.getPlatHotel()));
								}else{
									HtsPagosCancelDao.updateField(cancelVo.getIdCancel(), HtsPagosCancelDao.FIELD_EJECUTADO, "1");
								}
							}
						}catch(Exception e){
							e.printStackTrace();
						}
						
						HtsPagosCancelDao.updateField(cancelVo.getIdCancel(), HtsPagosCancelDao.FIELD_REINTENTOS, ""+(cancelVo.getReintentos()+1));
					}
				}
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
}
