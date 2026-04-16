package com.contravel.service;

import java.math.BigDecimal;
import java.util.Date;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.ReservacionBean;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.HTSPagosDao;
import com.contravel.database.logic.HTSPagosVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.database.params.ParametersDao;
import com.contravel.email.EmailService;
import com.contravel.email.EmailUtils;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.lang.TipoMontoPagadoEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.pago.OperationsCard;
import com.contravel.utils.BasicFunctions;

public class PagosContravel {
	
	public static final Logger logger = Logger.getLogger(PagosContravel.class);
	
	public static int SUCCESS = 0;
	
	public static int CREDITO_INSUFICIENTE = 1;
	
	public static int ERROR_DESCONOCIDO = 99;
	
	private DatosGeneralesManaged datosGenerales;
	
	public PagosContravel(){
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}
	
	public int pagoCreditoPosterior(ReservacionBean reserva, UsuarioSesion formBeanUser){
		
		try{
			HConReservationsVo reservation = reserva.getReserva();
			//HConPosterioresVo posteriores = reserva.getPosterior(); 
				
			CreditoDaoJdbc creditoDao = new CreditoDaoJdbc();
			
			BigDecimal pagoCredito = new BigDecimal(reservation.getPrecioTotalMx());
			//BigDecimal pagoCredito = new BigDecimal(reservation.getPagoAgenciaMx());
    		
    		if(ParametersDao.searchParamBoolean("DESCUENTO_COMISIONES")){
    			pagoCredito = new BigDecimal(reservation.getPagoAgenciaMx());
    		}
			
			boolean creditoDescontado = false;
			
			if (creditoDao.verificarCredito(formBeanUser.getUsuario(), formBeanUser.getPassword(), pagoCredito)) {
				//GOPDESARROLLO
//				if(VariablesApp.isMockCredito()){
//					creditoDao.regresaCredito(formBeanUser.getUsua(), formBeanUser.getContra(), pagoCredito, reservation.getCveReservacion());
//				}
				
				if (!VariablesApp.isMockCredito()) {
					creditoDescontado = creditoDao.reduceCredito(formBeanUser.getUsuario(), formBeanUser.getPassword(), pagoCredito, reservation.getCveReservacion());
				}else{
					creditoDescontado = true;
				}
				
				if(creditoDescontado){
				
					boolean update = HConReservationsDao.updateStatus(reservation.getCveReservacion(), reserva.getPlataforma().toInt(), StatusReservaEnum.STATUS_PAID);
	        		if(!update){
	        			update = HConReservationsDao.updateStatus(reservation.getCveReservacion(), reserva.getPlataforma().toInt(), StatusReservaEnum.STATUS_PAID);
	        		}
	        		
	//        		if(!HConReservationsDao.updateConcatData(reservation.getCveReservacion(), GlobalizerTypeEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS, "|PAGO_CREDITO="+precioTotal+"|PAGO_AGENCIA="+pagoCredito+"|CONFIRMPAGO_CONTRAVEL="+formBeanUser.getUsua())){
	//        			HConReservationsDao.updateConcatData(reservation.getCveReservacion(), GlobalizerTypeEnum.TYPE_RS.toInt(), HConReservationsDao.FIELD_PARAMS, "|PAGO_CREDITO="+precioTotal+"|PAGO_AGENCIA="+pagoCredito+"|CONFIRMPAGO_CONTRAVEL="+formBeanUser.getUsua());
	//        		}
	        		
	//        		if(!HConReservationsDao.updateConcatData(reservation.getCveReservacion(), reserva.getPlataforma().toInt(), HConReservationsDao.FIELD_PARAMS, "|PAGO_CREDITO="+pagoCredito+"|CONFIRMPAGO_CONTRAVEL="+formBeanUser.getUsua())){
	//        			HConReservationsDao.updateConcatData(reservation.getCveReservacion(), reserva.getPlataforma().toInt(), HConReservationsDao.FIELD_PARAMS, "|PAGO_CREDITO="+pagoCredito+"|CONFIRMPAGO_CONTRAVEL="+formBeanUser.getUsua());
	//        		}
	        		
	        		// registra el pago con credito
	        		HTSPagosVo pago = new HTSPagosVo();
	    			pago.setCveReservacion(reservation.getCveReservacion());
	    			pago.setCvePlataforma(reservation.getCvePlataforma());
	    			pago.setTipoPago("CREDITO");
	    			pago.setStatusPago(StatusReservaEnum.STATUS_PAID.toString());
	    			pago.setPrecioFinal(""+reservation.getPrecioTotalMx());
	    			pago.setPrecioAgencia(reservation.getPagoAgenciaMx());
	    			pago.setPrecioCobro(""+reservation.getPagoAgenciaMx());
	    			pago.setCurrency("MXN");
	    			pago.setConfirmo(formBeanUser.getUsuario());
	    			pago.setFchOperacion(new Date(System.currentTimeMillis()));
	    			
	    			if(ParametersDao.searchParamBoolean("DESCUENTO_COMISIONES")){
	    				pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_AGENCIA.getName());
	    			}else{
	    				pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_PUBLICO.getName());
	    			}
	    			
	    			HTSPagosDao.insertRecord(pago);
	    			
	    			EmailService emailService = new EmailService(); 
	    			
	    			if(!emailService.sendEmailsPagada(reservation, reserva.getPlataforma(), formBeanUser, null)){
	        			emailService.sendEmailsPagada(reservation, reserva.getPlataforma(), formBeanUser, null);
	        		}
	        		
	        		reserva.getReserva().setStatusReserva(StatusReservaEnum.STATUS_PAID);
	        		reserva.setBtnCancel(false);
	        		reserva.setVerConfirmaPago(false);
	        		
	        		return SUCCESS;
				}else{
					return ERROR_DESCONOCIDO;
				}
//				
			} else {
//				// no tienes credito
//				FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "Credito insuficiente",  "");
//				FacesContext.getCurrentInstance().addMessage(null,message);
				return CREDITO_INSUFICIENTE;
			}
		
		}catch(Exception e){
			logger.error("Error al pagar con credito",e);
			e.printStackTrace();
			return ERROR_DESCONOCIDO;
		}
		
	}
	
	public static String registraPagoCredito(String cveReserva, HotelBean hotel, PaymentData payment){
		try{
			
			boolean update = HConReservationsDao.updateStatus(cveReserva, hotel.getGlobalizerType().toInt() , StatusReservaEnum.STATUS_PAID);
    		if(!update){
    			update = HConReservationsDao.updateStatus(cveReserva, hotel.getGlobalizerType().toInt(), StatusReservaEnum.STATUS_PAID);
    		}
    		
    		if(!HConReservationsDao.updateConcatData(cveReserva, hotel.getGlobalizerType().toInt(), HConReservationsDao.FIELD_PARAMS, "|pagoconcreditoreserva")){
    			HConReservationsDao.updateConcatData(cveReserva, hotel.getGlobalizerType().toInt(), HConReservationsDao.FIELD_PARAMS, "|pagoconcreditoreserva");
    		}
    		
    		DatosGeneralesManaged general = VariablesApp.getDatosGenerales();
    		
    		
    		HTSPagosVo pago = new HTSPagosVo();
    		
    		String formaDePago = "CREDITO";
    		
			pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_AGENCIA.getName());
			pago.setPrecioCobro(""+hotel.getPrecioAgenciaMx());
    		
    		pago.setCveReservacion(cveReserva);
			pago.setCvePlataforma(hotel.getGlobalizerType().toInt());
			pago.setTipoPago(formaDePago);
			pago.setStatusPago(StatusReservaEnum.STATUS_PAID.toString());
			pago.setPrecioFinal(""+hotel.getPrecioTotalMx());
			//pago.setPrecioCobro(""+hotel.getPagoAgenciaMx());
			pago.setPrecioAgencia(""+hotel.getPrecioAgenciaMx());
			pago.setCurrency("MXN");
			pago.setConfirmo(general.getFormBeanUser().getUsuario());
			pago.setFchOperacion(new Date(System.currentTimeMillis()));
			
//			if(ParametersDao.searchParamBoolean("DESCUENTO_COMISIONES")){
//				pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_AGENCIA.getName());
//				pago.setPrecioCobro(""+hotel.getPrecioAgenciaMx());
//			}
			
			HTSPagosDao.insertRecord(pago);
			
		 }catch (Exception e) {
	     	FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Reserva confirmada, Error al enviar email",  "");
				FacesContext.getCurrentInstance().addMessage(null,message);
				return "";
		}
		
		return "";
	}
	
	public static String registraPagoContravel(String cveReserva, HotelBean hotel, PaymentData payment){
		try{
			
			boolean update = HConReservationsDao.updateStatus(cveReserva, hotel.getGlobalizerType().toInt() , StatusReservaEnum.STATUS_PAID);
    		if(!update){
    			update = HConReservationsDao.updateStatus(cveReserva, hotel.getGlobalizerType().toInt(), StatusReservaEnum.STATUS_PAID);
    		}
    		
    		if(!HConReservationsDao.updateConcatData(cveReserva, hotel.getGlobalizerType().toInt(), HConReservationsDao.FIELD_PARAMS, "|CPC")){
    			HConReservationsDao.updateConcatData(cveReserva, hotel.getGlobalizerType().toInt(), HConReservationsDao.FIELD_PARAMS, "|CPC");
    		}
    		
    		DatosGeneralesManaged general = VariablesApp.getDatosGenerales();
    		
    		
    		HTSPagosVo pago = new HTSPagosVo();
    		
    		String formaDePago = "CONFIRMACION";
    		
    		if(general.acceso("REGISTRAR_FORMA_PAGO")){
    			formaDePago = payment.getTypeContravel();
    			TipoMontoPagadoEnum monto = TipoMontoPagadoEnum.toEnum(payment.getMontoContravel());
    			
    			if(monto == TipoMontoPagadoEnum.TYPE_AGENCIA){
    				pago.setPrecioCobro(""+hotel.getPrecioAgenciaMx());
    			}else if(monto == TipoMontoPagadoEnum.TYPE_PUBLICO){
    				pago.setPrecioCobro(""+hotel.getPrecioTotalMx());
    			}
    			
    			pago.setTipoMonto(monto.getName());
    			
    		}else{
				pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_AGENCIA.getName());
				pago.setPrecioCobro(""+hotel.getPrecioAgenciaMx());
			}
    		
    		
			pago.setCveReservacion(cveReserva);
			pago.setCvePlataforma(hotel.getGlobalizerType().toInt());
			pago.setTipoPago(formaDePago);
			pago.setStatusPago(StatusReservaEnum.STATUS_PAID.toString());
			pago.setPrecioFinal(""+hotel.getPrecioTotalMx());
			//pago.setPrecioCobro(""+hotel.getPagoAgenciaMx());
			pago.setPrecioAgencia(""+hotel.getPrecioAgenciaMx());
			pago.setCurrency("MXN");
			pago.setConfirmo(general.getFormBeanUser().getUsuario());
			pago.setFchOperacion(new Date(System.currentTimeMillis()));
			
//			if(ParametersDao.searchParamBoolean("DESCUENTO_COMISIONES")){
//				pago.setTipoMonto(TipoMontoPagadoEnum.TYPE_AGENCIA.getName());
//				pago.setPrecioCobro(""+hotel.getPrecioAgenciaMx());
//			}
			
			System.out.println(pago.toString());
			HTSPagosDao.insertRecord(pago);
			
		 }catch (Exception e) {
	     	FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Reserva confirmada, Error al enviar email",  "");
				FacesContext.getCurrentInstance().addMessage(null,message);
				return "";
		}
		
		return "";
	}
	
	public static String registraPagoTarjeta(String cveReserva, HotelBean hotel, PaymentData payment, String usuario){
		try{
			logger.debug("Registrando Respuesta en BD....");
			DatosGeneralesManaged datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
			boolean update = HConReservationsDao.updateStatus(cveReserva, hotel.getGlobalizerType().toInt() , StatusReservaEnum.STATUS_PAID);
    		if(!update){
    			update = HConReservationsDao.updateStatus(cveReserva, hotel.getGlobalizerType().toInt(), StatusReservaEnum.STATUS_PAID);
    		}
    		
    		if(!HConReservationsDao.updateConcatData(cveReserva, hotel.getGlobalizerType().toInt(), HConReservationsDao.FIELD_PARAMS, "|pagocontarjeta")){
    			HConReservationsDao.updateConcatData(cveReserva, hotel.getGlobalizerType().toInt(), HConReservationsDao.FIELD_PARAMS, "|pagocontarjeta");
    		}
    		
    		String precioFinal = "";
    		
    		if(datosGenerales.getCargoServicioElegido() > 0d){
    			precioFinal = RateService.removeBankCharge(hotel.getPrecioTotalMx(), datosGenerales.getCargoServicioElegido())+"";
    		}else{
    			precioFinal = ""+hotel.getPrecioTotalMx();
    		}
    		
    		HTSPagosVo pago = new HTSPagosVo();
			pago.setCveReservacion(cveReserva);
			pago.setCvePlataforma(hotel.getGlobalizerType().toInt());
			pago.setReferencia(payment.getOrderId());
			pago.setTipoPago("TARJETA_"+payment.getBankType());
			pago.setStatusPago(StatusReservaEnum.STATUS_PAID.toString());
			pago.setPrecioFinal(precioFinal);
			//pago.setPrecioCobro(""+hotel.getPagoAgenciaMx());
			pago.setPrecioAgencia(""+hotel.getPrecioAgenciaMx());
			pago.setCurrency("MXN");
			pago.setConfirmo(usuario);
			pago.setFchOperacion(new Date(System.currentTimeMillis()));
			
			pago.setTipoMonto(payment.getPayer());
			pago.setPrecioCobro(""+payment.getPrecioTotal());
			pago.setParams("TARJETA="+(payment.isPagoConFirma()? (payment.getFirma().getNumTarjetaBulletStr()).substring(8):(BasicFunctions.changeChars(payment.getCreditCardNoSpace(), '\u25CF', 4)).substring(8)));
			
			
			HTSPagosDao.insertRecord(pago);
			
		 }catch (Exception e) {
			logger.debug(e.getMessage(),e);
			EmailUtils.errorMsg("Reserva pagada",  "Error registrar pago "+cveReserva);
	     	FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Reserva pagada, Error registrar pago",  "");
				FacesContext.getCurrentInstance().addMessage(null,message);
				return "";
		}
		
		return "";
	}
	
	public static String registraPagoTarjetaPosterior(ReservacionBean reserva, PaymentData payment, String usuario){
		try{
			
			boolean update = HConReservationsDao.updateStatus(reserva.getReserva().getCveReservacion(), reserva.getPlataforma().toInt() , StatusReservaEnum.STATUS_PAID);
    		if(!update){
    			update = HConReservationsDao.updateStatus(reserva.getReserva().getCveReservacion(), reserva.getPlataforma().toInt(), StatusReservaEnum.STATUS_PAID);
    		}
    		
    		if(!HConReservationsDao.updateConcatData(reserva.getReserva().getCveReservacion(), reserva.getPlataforma().toInt(), HConReservationsDao.FIELD_PARAMS, "|pagocontarjeta")){
    			HConReservationsDao.updateConcatData(reserva.getReserva().getCveReservacion(), reserva.getPlataforma().toInt(), HConReservationsDao.FIELD_PARAMS, "|pagocontarjeta");
    		}
    		
    		OperationsCard operaciones  = new OperationsCard();
    		String precioFinal = "";
    		
    		if(operaciones.getCargoElegido(reserva.getReserva().getFormaPago()) > 0d){
    			
    			if("AX".contentEquals(payment.getBankType())){
	    			//if(payment.getInstallments()==1){
	    				precioFinal = RateService.removeBankCharge(reserva.getReserva().getPrecioTotalMx(), operaciones.getCargoElegido(reserva.getReserva().getFormaPago()))+"";
//	    			}else if(payment.getInstallments()==3){
//	    				precioFinal = RateService.removeBankCharge(reserva.getReserva().getPrecioTotalMx(), 8.1)+"";
//	    			}else if(payment.getInstallments()==6){
//	    				precioFinal = RateService.removeBankCharge(reserva.getReserva().getPrecioTotalMx(), 10.85)+"";
//	    			}else if(payment.getInstallments()==9){
//	    				precioFinal = RateService.removeBankCharge(reserva.getReserva().getPrecioTotalMx(), 13.37)+"";
//	    			}
    			}else{
    				precioFinal = RateService.removeBankCharge(reserva.getReserva().getPrecioTotalMx(), operaciones.getCargoElegido(reserva.getReserva().getFormaPago()))+"";
    			}
    			
    		}else{
    			precioFinal = ""+reserva.getReserva().getPrecioTotalMx();
    		}
    		
    		HTSPagosVo pago = new HTSPagosVo();
			pago.setCveReservacion(reserva.getReserva().getCveReservacion());
			pago.setCvePlataforma(reserva.getPlataforma().toInt());
			pago.setReferencia(payment.getOrderId());
			pago.setTipoPago("TARJETA_"+payment.getBankType());
			pago.setStatusPago(StatusReservaEnum.STATUS_PAID.toString());
			pago.setPrecioFinal(precioFinal);
			//pago.setPrecioCobro(""+hotel.getPagoAgenciaMx());
			pago.setPrecioAgencia(""+reserva.getReserva().getPagoAgenciaMx());
			pago.setCurrency("MXN");
			pago.setConfirmo(usuario);
			pago.setFchOperacion(new Date(System.currentTimeMillis()));
			
			pago.setTipoMonto(payment.getPayer());
			pago.setPrecioCobro(""+payment.getPrecioTotal());
			pago.setParams("TARJETA="+(payment.isPagoConFirma()? (payment.getFirma().getNumTarjetaBulletStr()).substring(8):(BasicFunctions.changeChars(payment.getCreditCardNoSpace(), '\u25CF', 4)).substring(8)));
			
			HTSPagosDao.insertRecord(pago);
			
		 }catch (Exception e) {
			logger.debug(e.getMessage(),e);
			EmailUtils.errorMsg("Reserva pagada",  "Error registrar pago "+reserva);
	     	FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, "Reserva pagada",  "Error registrar pago");
				FacesContext.getCurrentInstance().addMessage(null,message);
				return "";
		}
		
		return "";
	}
}
