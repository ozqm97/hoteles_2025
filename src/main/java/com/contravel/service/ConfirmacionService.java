package com.contravel.service;

import java.math.BigDecimal;
import java.util.Calendar;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpServletRequest;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.HotelBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.BookingResponse;
import com.contravel.data.app.HuespedInfo;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.PaymentPlataformEnum;
import com.contravel.data.app.PoliticaCanBean;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.firmas.FirmasDatosTitularDao;
import com.contravel.database.firmas.FirmasDatosTitularVo;
import com.contravel.database.logic.HtsPagosCancelDao;
import com.contravel.database.logic.HtsPagosCancelVo;
import com.contravel.database.logic.PaymentReservationDao;
import com.contravel.database.logic.PaymentReservationVo;
import com.contravel.database.logic.SecuenciasDao;
import com.contravel.database.params.ParametersDao;
import com.contravel.email.EmailUtils;
import com.contravel.interfaces.BookingReserva;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.lang.VariablesApp;
import com.contravel.service.bono.BonoPDF;
import com.contravel.service.pago.PagoTarjeta;
import com.contravel.service.pago.PagoTarjetaAmex;

public class ConfirmacionService {
	
	public static final Logger logger = Logger.getLogger(ConfirmacionService.class);
	
	public BookingResponse confirmaReserva(HotelBean hotel, SearchVo search, PoliticaCanBean politicaCancel, PaymentData payment, HuespedInfo huesped){
		
		BookingResponse response = new BookingResponse(99, "Error en el sistema", false);
		NotificacionesService notificaciones = new NotificacionesService();
		UsuarioSesion usuario = (UsuarioSesion)FacesContextUtils.getSession().getAttribute("usuarioSesionForm");
		try{		
			huesped.setPayment(payment);
			if("PD".equals(payment.getType()) || "DT".equals(payment.getType())){
				//pago con fecha limite, paga despues
				BookingReserva book = hotel.getBookingReserva();
				
				response = book.makeReservation(usuario, hotel,huesped);
				
				if(response.getCodeError() == 200){
					notificaciones.notificaEmailPosterior(hotel,response,usuario);
				}else{
					notificaciones.notificaError(response, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
				}
				
			}else if("PC".equals(payment.getType()) || "CPC".equals(payment.getType())){
				//pago con credito contravel o confirma pago contravel
				
				BookingReserva book = hotel.getBookingReserva();
				response = book.makeReservation(usuario, hotel,huesped);
				
				if(response.getCodeError() == 200){
					//se notifica el pago despues de crear el bono
					//notificaciones.notificaEmailPago(hotel,response,usuario, payment);
					
					CreditoDaoJdbc creditoDao = getCreditoDao();
					BigDecimal cobroCredito = new BigDecimal(hotel.getPrecioTotalMx());
					if(ParametersDao.searchParamBoolean("DESCUENTO_COMISIONES")){
						cobroCredito = new BigDecimal(hotel.getPrecioAgenciaMx());
					}
					
					if("CPC".equals(payment.getType())){
						PagosContravel.registraPagoContravel(response.getCveReserva(), hotel, payment);
						response.setPagado(true);
					}else{
						if(!VariablesApp.isMockCredito()){
							if (creditoDao.reduceCredito(usuario.getUsuario(), usuario.getPassword(), cobroCredito, response.getCveReserva())) {
								PagosContravel.registraPagoCredito(response.getCveReserva(), hotel, payment);
								response.setPagado(true);
							}else if (creditoDao.reduceCredito(usuario.getUsuario(), usuario.getPassword(), cobroCredito, response.getCveReserva())) {
								PagosContravel.registraPagoCredito(response.getCveReserva(), hotel, payment);
								response.setPagado(true);
							}else{
								
								StringBuffer buf = new StringBuffer();
								buf.append("Reserva pagada con Credito Contravel, Error al descontar credito\r\n");
								buf.append("\r\n");
								buf.append("\r\n");
								buf.append("Reserva:"+response.getCveReserva()+"\r\n");
								buf.append("\r\n");
								buf.append("\r\n");
								buf.append("Usuario:"+usuario.getUsuario()+"\r\n");
								buf.append("\r\n");
								
								EmailUtils.errorMsg("Error al descontar credito Iris", buf.toString());
								
								FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Error al pagar con crédito:", "");
				    			FacesContext.getCurrentInstance().addMessage(null,message);
							}
						}
	    			}
					
				}else{
					notificaciones.notificaError(response, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
				}
				
				
			}else if("PT".equals(payment.getType()) && politicaCancel.isEntraEnGastos()){
				
				PagoTarjeta pago = new PagoTarjeta();
				
				GenericResponse respPago = new GenericResponse(99, "Error desconocido", false);
				
				if("AX".equals(payment.getBankType())){
					Long transactionSeq = SecuenciasDao.getNextValueSequence("CONTROL_SEQ_AMEX");
					String transactionId = "T"+transactionSeq;
					payment.setTransactionId(transactionId);
					PagoTarjetaAmex amex = new PagoTarjetaAmex();
					respPago = amex.enviaVenta(payment);
					pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt(), PaymentPlataformEnum.AMEX.name()+"_PAY", respPago);
					
					if(respPago.getCodeError()!=200 && respPago.isRetry()){
						respPago = amex.enviaVenta(payment);
						pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt(), PaymentPlataformEnum.AMEX.name()+"_PAY", respPago);
					}
				
				}else{
					respPago = pago.enviaPayworksPreAutorizacion(payment);
					pago.registraRespuestaSolicitud(payment, null, hotel.getGlobalizerType().toInt(), PaymentPlataformEnum.PAYWORKS.name()+"_PREAUTH", respPago);
				}
					
				if(respPago.getCodeError() == 200){
					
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
					
					//CREA LA RESERVACION
					BookingReserva book = hotel.getBookingReserva();
					response = book.makeReservation(usuario, hotel,huesped);
					//response = new BookingResponse(300, "Reservacion test", false);
					
					if(response.getCodeError() == 200){
						
						payment.setRefCliente(payment.getRefCliente()+":"+response.getCveReserva());
						if(!"AX".equals(payment.getBankType())){
							
							//Envia la POSTAUTORIZACION
							GenericResponse respPaywPost = pago.enviaPayworksPOSTAutorizacion(payment);
							pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt() , PaymentPlataformEnum.PAYWORKS.name()+"_POSTAUTH", respPaywPost);
							
							if(respPaywPost.getCodeError() == 200){
								//actualiza estatus a pagado
								payment.setCardPaymentSuccess(true);
								PagosContravel.registraPagoTarjeta(response.getCveReserva(), hotel, payment, usuario.getUsuario());
								response.setPagado(true);
								
							}else{
								notificaciones.notificaEmailPosterior(hotel,response,usuario);
								respPaywPost.setMessage(response.getCveReserva()+"  -  "+respPaywPost.getMessage());
								notificaciones.notificaErrorPagoTarjeta(respPaywPost, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
							}
						}else if("AX".equals(payment.getBankType())){
							//PAGO TARJETA AMERICAN EXPRESS
							
								//actualiza estatus a pagado
								payment.setCardPaymentSuccess(true);
								PagosContravel.registraPagoTarjeta(response.getCveReserva(), hotel, payment, usuario.getUsuario());
								response.setPagado(true);
							
						}
						
					}else{
						//en caso de error en la reserva
						
						notificaciones.notificaError(response, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
						GenericResponse cancela = new GenericResponse(99, "Error desconocido", false);
						response.setRedirect(true);
						
						if("AX".equals(payment.getBankType())){
							
							//reembolso amex
//							PagoTarjetaAmex amex = new PagoTarjetaAmex();
//							cancela = amex.enviaReembolso(payment);
//							pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt() , PaymentPlataformEnum.AMEX.name()+"_REFUND", cancela);
//							if(cancela.getCodeError()!=200){
//								cancela.setMessage(cancela.getMessage()+" - Error al realizar reembolso AMEX");
//								notificaciones.notificaErrorPagoTarjeta(cancela, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
//							}
							
							HtsPagosCancelVo pagos = new HtsPagosCancelVo(HtsPagosCancelDao.PLAT_AMEX, hotel.getGlobalizerType().toInt(),payment.getReferenceCode(),
									payment.getReferenciaPago(),payment.getRefCliente(),payment.getPrecioTotal());
							Calendar cal = Calendar.getInstance();
							cal.add(Calendar.MINUTE, 5);
							pagos.setFchEjecucion(cal.getTime());
							HtsPagosCancelDao.insertRecord(pagos);
							
						}else{
							//envia cancelacion a payworks
//							cancela = pago.enviaPayworksCancelacion(payment);
//							pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt() , PaymentPlataformEnum.PAYWORKS.name()+"_CANCEL", cancela);
//							if(cancela.getCodeError()!=200){
//								cancela.setMessage(cancela.getMessage()+" - Error al cancelar preautorización");
//								notificaciones.notificaErrorPagoTarjeta(cancela, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
//							}
							
							//crea registro para su cancelacion
							HtsPagosCancelVo pagos = new HtsPagosCancelVo(HtsPagosCancelDao.PLAT_BANCARIA,hotel.getGlobalizerType().toInt(),payment.getReferenceCode(),
									payment.getReferenciaPago(),payment.getRefCliente(),payment.getPrecioTotal());
							Calendar cal = Calendar.getInstance();
							cal.add(Calendar.MINUTE, 5);
							pagos.setFchEjecucion(cal.getTime());
							HtsPagosCancelDao.insertRecord(pagos);
							
						}
					}
					
				}else{
					response.setCodeError(respPago.getCodeError());
					response.setMessage(respPago.getMessage() +" "+respPago.getResponseMessage());
					response.setResponseMessage(respPago.getResponseMessage());
					
					notificaciones.notificaErrorPagoTarjeta(response, usuario, hotel.getGlobalizerType(), null);
				}
				
			}else if("PT".equals(payment.getType())){
				
				PagoTarjeta pago = new PagoTarjeta();
				
				BookingReserva book = hotel.getBookingReserva();
				response = book.makeReservation(usuario, hotel,huesped);
				logger.debug("Respuesta de confirmacion de Reserva:");
				logger.debug(response);
				
				if(response.getCodeError() == 200){
					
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
					
					payment.setRefCliente(payment.getRefCliente()+":"+response.getCveReserva());
					
					//pago tarejta bancara o amex
					GenericResponse resp = null;
					
					if("AX".equals(payment.getBankType())){
						//PAGO TARJETA AMERICAN EXPRESS
						
						Long transactionSeq = SecuenciasDao.getNextValueSequence("CONTROL_SEQ_AMEX");
						String transactionId = "T"+transactionSeq;
						payment.setTransactionId(transactionId);
						PagoTarjetaAmex amex = new PagoTarjetaAmex();
						resp = amex.enviaVenta(payment); 
						pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt(), PaymentPlataformEnum.AMEX.name()+"_PAY", resp);
						
						if(resp.getCodeError()!=200 && resp.isRetry()){
							resp = amex.enviaVenta(payment);
							pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt(), PaymentPlataformEnum.AMEX.name()+"_PAY", resp);
						}
						
						if(resp.getCodeError() != 200){
							response.setMessage(response.getCveReserva()+"  -  "+response.getMessage());
							notificaciones.notificaErrorPagoTarjeta(response, usuario, hotel.getGlobalizerType(), null);
						}
						
					}else{
						//PAGO TARJETA BANCARIA
						
						resp = pago.enviaPayworksVenta(payment);
						logger.debug("Recibiendo respuesta Pago....");
						pago.registraRespuestaSolicitud(payment, response.getCveReserva(), hotel.getGlobalizerType().toInt(), PaymentPlataformEnum.PAYWORKS.name()+"_AUTH", resp);
					}
					
					if(resp.getCodeError() == 200){
						//actualiza estatus a pagado
						payment.setCardPaymentSuccess(true);
						logger.debug("Registrando Pago en BD....");
						PagosContravel.registraPagoTarjeta(response.getCveReserva(), hotel, payment, usuario.getUsuario());
						response.setPagado(true);
					}else{
						notificaciones.notificaEmailPosterior(hotel,response,usuario);
						//envia notificacion de error
						response.setMessage(response.getCveReserva()+"  -  "+response.getMessage());
						notificaciones.notificaErrorPagoTarjeta(response, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
					}
					
				}
			}
			
			if(response.getCodeError() == 200){
				
				BonoPDF bono = hotel.getBonoPDF();
				String referencia = huesped.getRefAgencia()!=null&&!huesped.getRefAgencia().isEmpty()?huesped.getRefAgencia():usuario.getAgencia().getReferencia();
				HttpServletRequest request = FacesContextUtils.getRequest();
				String context = request.getRequestURL()!=null?request.getRequestURL().toString().substring(0, request.getRequestURL().toString().indexOf(request.getContextPath())+request.getContextPath().length()+1):"";
				bono.generaBono(response, hotel, referencia, context, huesped);
				
				if(response.isPagado()){
					notificaciones.notificaEmailPago(hotel,response,usuario, payment);
					//CREAR OBJETO NUEVO
					PaymentReservationVo reservation = new PaymentReservationVo();
					reservation.setAgentPrice(hotel.getPrecioAgenciaMx());
					reservation.setPublicPrice(hotel.getPrecioTotalMx());
					reservation.setClaveReserv(response.getCveReserva());
					reservation.setPlatform(hotel.getGlobalizerType().toInt());	
					
					if("PT".equals(payment.getType())){
						reservation.setPaymentType(payment.getBankType());
						reservation.setBankCharge(getCharge(payment.getPrecioTotal(), reservation.getPaymentType()));
						reservation.setPropietarioTarjeta(payment.getPayer());
					}
					else {
						reservation.setPaymentType("CASH");
						reservation.setBankCharge(0d);
						reservation.setPropietarioTarjeta(payment.getMontoContravel());
					}
					
					if(hotel.getMoneda().equals("MXN") || hotel.getMoneda().equals("PE")) {
						reservation.setNetPrice(hotel.getPrecioNeto());
					}
					else {
						reservation.setNetPrice(transformCurrency(hotel.getPrecioNeto()));
					}
					
					reservation.setUtilityContravel(reservation.getAgentPrice() - reservation.getNetPrice());
					
					PaymentReservationDao.insertReservation(reservation);
				}
			}
			
		}catch(Exception e){
			logger.debug(" error ",e);
			notificaciones.notificaError(response, usuario, hotel.getGlobalizerType(), search.getSearchFiles());
		}
		
		return response;
		
	}
	
	private Double getCharge(Double precioPublico, String tipoPago){
		
		Double charge;
		Double carBanc;
		Double iva = (Double.parseDouble(VariablesApp.getParameterInmediate("IVA")) / 100) + 1;
		
		if(tipoPago.equals("AX")) {
			carBanc = Double.parseDouble(VariablesApp.getParameterInmediate("CARGO_SERVICIO_AMEX_RESERV")) / 100;
		}
		else {
			carBanc = Double.parseDouble(VariablesApp.getParameterInmediate("CARGO_SERVICIO_TPV_RESERV")) / 100;
		}
		 
		charge = (precioPublico * carBanc) * iva;
		
		return charge;
	}
	
	private Double transformCurrency(Double precioNeto){
		
		Double tipoCambio = Double.parseDouble(VariablesApp.getParameterInmediate("TIPO_CAMBIO"));
		
		precioNeto = precioNeto * tipoCambio;
		
		return precioNeto;
	}
	
	private CreditoDaoJdbc getCreditoDao(){
		
		CreditoDaoJdbc creditoDao = null;
		if(FacesContextUtils.getSession().getAttribute("creditoDao")==null){
			creditoDao = new CreditoDaoJdbc();
			FacesContextUtils.getSession().setAttribute("creditoDao", creditoDao);
		}else{
			creditoDao = (CreditoDaoJdbc)FacesContextUtils.getSession().getAttribute("creditoDao");
		}
		
		return creditoDao;
	}
	

}
