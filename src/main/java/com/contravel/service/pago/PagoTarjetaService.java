package com.contravel.service.pago;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.ReservacionBean;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PaymentPlataformEnum;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.firmas.FirmasDatosTitularDao;
import com.contravel.database.firmas.FirmasDatosTitularVo;
import com.contravel.database.logic.SecuenciasDao;
import com.contravel.email.EmailUtils;
import com.contravel.service.NotificacionesService;
import com.contravel.service.PagosContravel;

public class PagoTarjetaService {
	
	public static final Logger logger = Logger.getLogger(PagoTarjetaService.class);
	
	public GenericResponse pagaTarjetaBancaria(ReservacionBean reserva, PaymentData payment){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		
		try{
			
			UsuarioSesion usuario = (UsuarioSesion)FacesContextUtils.getSession().getAttribute("usuarioSesionForm");
			NotificacionesService notificaciones = new NotificacionesService();
			
			
			
			if("PT".equals(payment.getType())){
				
				PagoTarjeta pago = new PagoTarjeta();
					
					if(payment.isPagoConFirma()){
						//
						if(payment.getFirma().getTitular()==null){
							if(FirmasDatosTitularDao.insertRecord(payment)){
								FirmasDatosTitularVo dato = FirmasDatosTitularDao.searchLast(payment.getFirma().getNumCliente());
								payment.getFirma().setTitular(dato);
							}
						}else{
							FirmasDatosTitularDao.updateRecord(payment.getFirma().getId(), payment.getFirma().getNumCliente(), payment);
						}
					}
					
					GenericResponse resp = pago.enviaPayworksVenta(payment);
					pago.registraRespuestaSolicitud(payment, reserva.getReserva().getCveReservacion(), reserva.getPlataforma().toInt(), PaymentPlataformEnum.PAYWORKS.name()+"_AUTH", resp);
					
					if(resp.getCodeError() == 200){
						//actualiza estatus a pagado
						payment.setCardPaymentSuccess(true);
						PagosContravel.registraPagoTarjetaPosterior(reserva, payment, usuario.getUsuario());
						
					}else{
						//envia notificacion de error
						resp.setMessage(reserva.getReserva().getCveReservacion()+"  -  "+resp.getMessage());
						notificaciones.notificaErrorPagoTarjeta(resp, usuario, reserva.getPlataforma(), null);
					}
					return resp;
			}
			
		}catch(Exception e){
			EmailUtils.errorMsg("Error al PAGAR reserva",  "Error al pagar "+reserva);
			logger.debug(" ",e);
		}
		
		return response;
		
	}
	
	public GenericResponse pagaTarjetaAmex(ReservacionBean reserva, PaymentData payment, GenericResponse respPay){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		
		try{
			
			UsuarioSesion usuario = (UsuarioSesion)FacesContextUtils.getSession().getAttribute("usuarioSesionForm");
			NotificacionesService notificaciones = new NotificacionesService();
			PagoTarjeta pago = new PagoTarjeta();
			
			
			if("PT".equals(payment.getType())){
					if(payment.isPagoConFirma()){
						//
						if(payment.getFirma().getTitular()==null){
							if(FirmasDatosTitularDao.insertRecord(payment)){
								FirmasDatosTitularVo dato = FirmasDatosTitularDao.searchLast(payment.getFirma().getNumCliente());
								payment.getFirma().setTitular(dato);
							}
						}else{
							FirmasDatosTitularDao.updateRecord(payment.getFirma().getId(), payment.getFirma().getNumCliente(), payment);
						}
					}
					
					
					Long transactionSeq = SecuenciasDao.getNextValueSequence("CONTROL_SEQ_AMEX");
					String transactionId = "T"+transactionSeq;
					payment.setTransactionId(transactionId);
					pago.registraRespuestaSolicitud(payment, reserva.getReserva().getCveReservacion(), reserva.getPlataforma().toInt(), PaymentPlataformEnum.AMEX.name()+"_PAY", respPay);
					
					if(respPay.getCodeError() == 200){
						//actualiza estatus a pagado
						payment.setCardPaymentSuccess(true);
						PagosContravel.registraPagoTarjetaPosterior(reserva, payment, usuario.getUsuario());
						
					}else{
						//envia notificacion de error
						respPay.setMessage(reserva.getReserva().getCveReservacion()+"  -  "+respPay.getMessage());
						notificaciones.notificaErrorPagoTarjeta(respPay, usuario, reserva.getPlataforma(), null);
					}
					return respPay;
			}
			
		}catch(Exception e){
			EmailUtils.errorMsg("Error al PAGAR reserva",  "Error al pagar "+reserva);
			logger.debug(" ",e);
		}
		
		return response;
		
	}

}
