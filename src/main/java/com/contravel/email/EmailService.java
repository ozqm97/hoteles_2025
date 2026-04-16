package com.contravel.email;

import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.TipoPagoEnum;
import com.contravel.data.app.PaymentData;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.app.PoliticaCanBean;
import com.contravel.database.logic.HConHuespedDao;
import com.contravel.database.logic.HConHuespedVo;
import com.contravel.database.logic.HConPosterioresDao;
import com.contravel.database.logic.HConPosterioresVo;
import com.contravel.database.logic.HConReservationsDao;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.database.logic.HTSPagosDao;
import com.contravel.database.logic.HTSPagosVo;
import com.contravel.database.logic.StatusReservaEnum;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class EmailService {
	
	public static final Logger logger = Logger.getLogger(EmailService.class);
	
	private DatosGeneralesManaged datosGenerales;
	
	public EmailService(){
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}
	
	public boolean sendEmailsPagada(HConReservationsVo reservacion, HotelPlataformEnum globalizador, UsuarioSesion userBean, String email) {
		
		try{
			
			HConHuespedVo huesped = HConHuespedDao.searchTitularByReserva(reservacion.getCveReservacion(), globalizador.toInt());
			List<HConPosterioresVo> posterioresList = HConPosterioresDao.searchByReservation(reservacion.getCveReservacion(), globalizador.toInt());
			
			HConPosterioresVo posteriores = null;
			if(posterioresList.size() > 0){
				posteriores = posterioresList.get(0);
			}
			
			//List<HConReservationsVo> res = HConReservationsDao.searchByReservation(reservacion.getCveReservacion(), globalizador.toInt());
			//HConReservationsVo reservacion = res.get(0);
			String tipoPagoContravel = null;
			String tipoPagoAgencia = null;
			String descPagoSubject = "";
			List<HTSPagosVo> pagos = HTSPagosDao.searchByReservation(reservacion.getCveReservacion(), reservacion.getCvePlataforma());
			
			double precioMx = reservacion.getPrecioTotalMx();
			double pagoAgencia = Double.parseDouble(reservacion.getPagoAgenciaMx());
			
			if(pagos!=null && StatusReservaEnum.STATUS_PAID.toString().equalsIgnoreCase(pagos.get(0).getStatusPago())){
				HTSPagosVo pago = pagos.get(0);
				tipoPagoAgencia = TipoPagoEnum.toEnum(pago.getTipoPago()).getDescripcion() +"<br/>"+pago.getPrecioCobro()+" MXN";
				tipoPagoContravel = TipoPagoEnum.toEnum(pago.getTipoPago()).getDescripcion() +"<br/>"+(pago.getReferencia()!=null?pago.getReferencia():"");
				descPagoSubject = TipoPagoEnum.toEnum(pago.getTipoPago()).getDescripcionEmail();
				
				precioMx = Double.parseDouble(pago.getPrecioFinal());
//				if(pago.getParams()!=null){
//					Map<String, String> params = BasicFunctions.stringToMapPams(pago.getParams(), "\\|", "=");
//					//bean.setTarjeta(params.get("TARJETA"));
//				}
			}
			
			String emailContravel = VariablesApp.getEmailContravel();
			HotelPlataformEnum plataforma = HotelPlataformEnum.toEnum(reservacion.getCvePlataforma());
			
			String subject1 = "RESERVACION PAGADA "+descPagoSubject+": "+reservacion.getCveReservacion() +" "+ plataforma.getName();
			
			double comisionMonto = 0d;
			if(reservacion.getComisionCliente() > 0){
				//comisionMonto = Double.parseDouble(reservacion.getPrecioTotalMx())/100*reservacion.getComisionCliente();
				comisionMonto =  precioMx-Double.parseDouble(reservacion.getPagoAgenciaMx());
			}
			
			
			
			String parametrosEnvioContravel = 
					"RECORD=="+reservacion.getCveReservacion()+
					"||HUESPED=="+huesped.getNombre()+" "+huesped.getApellidos()+
					"||AGENCIA=="+userBean.getAgencia().getReferencia()+" "+userBean.getAgencia().getNombre()+
					"||USUARIO=="+userBean.getUsuario()+
					"||MONTO=="+precioMx+" MXN"+
					"||MONTO_NETO=="+reservacion.getPrecioResponse()+" "+reservacion.getCurrency()+
					"||COMISION=="+(reservacion.getComision())+" %"+
					"||COM_AGENCIA=="+reservacion.getComisionCliente()+" %"+
					"||COM_MONTO=="+String.format("%.2f", comisionMonto)+" MXN"+
					"||PLATAFORMA=="+plataforma.getName()+
					"||HOTEL=="+reservacion.getNomHotel()+
					"||DESTINO=="+reservacion.getDestino()+
					"||FORMA_PAGO=="+tipoPagoContravel+
					"||SUBJECT=="+subject1+
					"||FCH_ENTRADA=="+reservacion.getFchCheckinString()+
					"||FCH_SALIDA=="+reservacion.getFchCheckoutString()+
					"||PAGO_AGENCIA=="+reservacion.getPagoAgenciaMx()+" MXN"+
					"||OBSERVACIONES=="+(posteriores.getObservaciones()!=null && posteriores.getObservaciones().length()>2?posteriores.getObservaciones():"")+
					"||NOTAS=="+posteriores.getMensajeCancel();
			
			EnviosCorreoDao.insertRecord(3, emailContravel, reservacion.getCveReservacion()+"", parametrosEnvioContravel);
			
			String subject2 = "RESERVACION PAGADA "+reservacion.getCveReservacion() +" "+reservacion.getNomHotel();
			
			String parametrosEnvioAgencia1 = 
					"HUESPED=="+huesped.getNombre()+" "+huesped.getApellidos()
					+"||HOTEL=="+reservacion.getNomHotel()
					+"||DESTINO=="+reservacion.getDestino()
					+"||FORMA_PAGO=="+tipoPagoAgencia
					+"||CONTACTO=="+huesped.getEmail()
					+"||NOTAS=="+posteriores.getMensajeCancel()
					+"||OBSERVACIONES=="+(posteriores.getObservaciones()!=null && posteriores.getObservaciones().length()>2?posteriores.getObservaciones():"")
			//					+"||SUBTOTAL=="+String.format("%.2f", subtotal)
			//					+"||IVA=="+String.format("%.2f", iva)
					+"||MONTO=="+ precioMx + " MXN"
					+"||SUBJECT=="+subject2
					+"||PAGO_AGENCIA=="+BasicFunctions.formatNumber("###,###.##", pagoAgencia)+" MXN"
					+"||FCH_ENTRADA=="+reservacion.getFchCheckinString()
					+"||FCH_SALIDA=="+reservacion.getFchCheckoutString()
					+"||RECORD=="+reservacion.getCveReservacion()
					+"||COM_AGENCIA=="+reservacion.getComisionCliente()+" %"
					+"||COM_MONTO=="+String.format("%.2f", comisionMonto)+" MXN"
					+"||PATH_BOUCHER=="+posteriores.getRutaBono()
					+"||FILE_NAME==bono_"+reservacion.getCveReservacion();
			
			EnviosCorreoDao.insertRecord(4, email != null ? email: posteriores.getCorreoAgencia(), reservacion.getCveReservacion()+"", parametrosEnvioAgencia1);
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
	}
	
	public boolean sendEmailsAlertaReserva(HConReservationsVo reservacion, HotelPlataformEnum globalizador, UsuarioSesion userBean, PaymentData payment) {
		
		try{
			
			List<HConPosterioresVo> posterioresList = HConPosterioresDao.searchByReservation(reservacion.getCveReservacion(), globalizador.toInt());
			HConHuespedVo huesped = HConHuespedDao.searchTitularByReserva(reservacion.getCveReservacion(), globalizador.toInt());
			
			HConPosterioresVo posteriores = null;
			if(posterioresList.size() > 0){
				posteriores = posterioresList.get(0);
			}
			
			//List<HConReservationsVo> res = HConReservationsDao.searchByReservation(reservacion.getCveReservacion(), globalizador.toInt());
			//HConReservationsVo reservacion = res.get(0);
			
			String emailContravel = VariablesApp.getParameterInmediate("EMAIL_NOTIFICA_RESERVAS");
			HotelPlataformEnum plataforma = HotelPlataformEnum.toEnum(reservacion.getCvePlataforma());
			
			String subject1 = "ALERTA Validar Reservación de Hotel: "+reservacion.getCveReservacion() +" "+ plataforma.getName();
			
			double comisionMonto = 0d;
			if(reservacion.getComisionCliente() > 0){
				//comisionMonto = Double.parseDouble(reservacion.getPrecioTotalMx())/100*reservacion.getComisionCliente();
				comisionMonto =  reservacion.getPrecioTotalMx()-Double.parseDouble(reservacion.getPagoAgenciaMx());
			}
			
			String tipoPago = "PT".equals(payment.getType())? TipoPagoEnum.toEnum(payment.getBankType()).getDescripcion():TipoPagoEnum.toEnum(payment.getType()).getDescripcion(); 
			
			String parametrosEnvioAgencia = 
					"RECORD=="+reservacion.getCveReservacion()+
					"||AGENCIA=="+userBean.getAgencia().getReferencia()+" "+userBean.getAgencia().getNombre()+
					"||USUARIO=="+userBean.getUsuario()+
					"||MONTO=="+reservacion.getPrecioTotalMx()+" MXN"+
					"||MONTO_NETO=="+reservacion.getPrecioResponse()+" "+reservacion.getCurrency()+
					"||COMISION=="+(reservacion.getComision())+" %"+
					"||COM_AGENCIA=="+reservacion.getComisionCliente()+" %"+
					"||COM_MONTO=="+String.format("%.2f", comisionMonto)+" MXN"+
					"||PLATAFORMA=="+plataforma.getName()+
					"||HOTEL=="+reservacion.getNomHotel()+
					"||DESTINO=="+reservacion.getDestino()+
					"||SUBJECT=="+subject1+
					"||FCH_ENTRADA=="+reservacion.getFchCheckinString()+
					"||FCH_SALIDA=="+reservacion.getFchCheckoutString()+
					"||TITULAR=="+huesped.getNombre()+" "+huesped.getApellidos()+
					"||PAGO_AGENCIA=="+reservacion.getPagoAgenciaMx()+" MXN"+
					"||FORMA_PAGO=="+tipoPago+
					"||OBSERVACIONES=="+(posteriores.getObservaciones()!=null && posteriores.getObservaciones().length()>2?posteriores.getObservaciones():"")+
					"||NOTAS=="+posteriores.getMensajeCancel();
			
			EnviosCorreoDao.insertRecord(10, emailContravel, reservacion.getCveReservacion()+"", parametrosEnvioAgencia);
			logger.debug("Envio de mensaje: "+parametrosEnvioAgencia);
			
			return true;
		
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return false;
	}
	
	public boolean sendEmailsPosterior(HotelBean hotelBean, String cveReserva, UsuarioSesion userBean, PoliticaCanBean polCan, double tipoCambio) {
		//Envio de Email
		
		String emailContravel =  VariablesApp.getEmailContravel();
		
		String link = VariablesApp.getPathContravel()+"/inicio.jsf?ahs=" + userBean.getUsuario() + "&uej=" + cveReserva+"&glb="+ hotelBean.getGlobalizerType().toString();
		String linkTarifas = VariablesApp.getPathContravel()+"/inicio.jsf?uej=" + cveReserva+"&glb="+ hotelBean.getGlobalizerType().toString();
		
		try{
		
			HConHuespedVo huesped = HConHuespedDao.searchTitularByReserva(cveReserva, hotelBean.getGlobalizerType().toInt());
			List<HConPosterioresVo> posteriores = HConPosterioresDao.searchByReservation(cveReserva, hotelBean.getGlobalizerType().toInt());
			HConPosterioresVo posterior = null;
			if(posteriores.size() > 0){
				posterior = posteriores.get(0);
			}
			
			//List<HConReservationsVo> res = 
			HConReservationsVo reservation = HConReservationsDao.searchByReservation(cveReserva, hotelBean.getGlobalizerType().toInt());
			
			double comisionMonto = 0d;
			if(hotelBean.getComisionCliente() > 0){
				//comisionMonto = (hotelBean.getPrecioTotalMx()/100)*hotelBean.getComisionCliente();
				comisionMonto =  hotelBean.getPrecioTotalMx()-hotelBean.getPrecioAgenciaMx();
			}
			
			
			String subject1 = "FECHA LIMITE DE PAGO DE HOTEL: " + polCan.getFechaLimite()+" CLAVE:"+cveReserva;
			
			String parametrosEnvioAgencia = "FCH_LIMITE_AG=="+polCan.getFechaLimite().toUpperCase()
					+"||RECORD=="+cveReserva
					+"||DESTINO=="+reservation.getDestino()
					+"||FCH_ENTRADA=="+BasicFunctions.dateToString(reservation.getFchCheckin(),"dd-MMM-yyyy").toUpperCase()
					+"||FCH_SALIDA=="+BasicFunctions.dateToString(reservation.getFchCheckout(),"dd-MMM-yyyy").toUpperCase()
					+"||HUESPED=="+huesped.getNombre()+" "+huesped.getApellidos()
					+"||CONTACTO=="+huesped.getEmail()
					+"||NOTAS=="+posterior.getMensajeCancel()
					+"||HOTEL=="+hotelBean.getName()
					+"||MONTO==$"+BasicFunctions.formatNumber("###,###.##", hotelBean.getPrecioTotalMx())+" MXN"
					+"||MONTO_USD=="+ (getTipoCambio(hotelBean.getMoneda()) > 1 ?"<br/>$"+(BasicFunctions.formatNumber("###,###.##", hotelBean.getPrecioTotal())+" "+hotelBean.getMoneda()+"<br/><br/>"):"")
					+"||PAGO_AGENCIA==$"+BasicFunctions.formatNumber("###,###.##", hotelBean.getPrecioAgenciaMx())+" MXN"
					+"||PAGO_AGENCIA_USD=="+(getTipoCambio(hotelBean.getMoneda()) > 1 ?"<br/>$"+(BasicFunctions.formatNumber("###,###.##", hotelBean.getPrecioAgencia())+" "+hotelBean.getMoneda())+"<br/><br/>":"")
					+"||LINK_PAGO=="+link
					+"||COM_AGENCIA=="+hotelBean.getComisionCliente()+"%"
					+"||COM_MONTO==$"+String.format("%.2f", comisionMonto)+" MXN"
					+"||OBSERVACIONES=="+(polCan.getObservacionesHotel()!=null && !polCan.getObservacionesHotel().isEmpty()?polCan.getObservacionesHotel().toString():"")
					+"||SUBJECT=="+subject1;
			
			EnviosCorreoDao.insertRecord(1, posterior.getCorreoAgencia(), cveReserva, parametrosEnvioAgencia);
			logger.debug("Envio de mensaje: "+parametrosEnvioAgencia);
			
			String subject2 = polCan.getFechaLimite() + "_" + userBean.getAgencia().getReferencia() + "_" + userBean.getAgencia().getNombre() + "_" + userBean.getUsuario() + "Posterior" + cveReserva+"_"+hotelBean.getGlobalizerType().getName();
			
			String parametrosEnvioContravel = 
					"RECORD=="+cveReserva
					//+"||FCH_LIMITE_CANCELACION=="+BasicFunctions.changeFormatDate(polCan.getFechaLimite(),"dd-MMM-yyyy", "dd 'de' MMMM 'del' yyyy")
					+"||AGENCIA=="+userBean.getAgencia().getReferencia()+" "+userBean.getAgencia().getNombre()
					+"||REFERENCIA_AGENCIA=="+userBean.getAgencia().getReferencia()
					+"||PLATAFORMA=="+hotelBean.getGlobalizerType().getName()
					+"||HOTEL=="+hotelBean.getName()
					+"||DESTINO=="+reservation.getDestino()
					+"||FCH_ENTRADA=="+reservation.getFchCheckinString()
					+"||FCH_SALIDA=="+reservation.getFchCheckoutString()
					+"||FCH_LIMITE_AG=="+polCan.getFechaLimite()
					+"||USUARIO=="+userBean.getUsuario()
					+"||HUESPED=="+huesped.getNombre()+" "+huesped.getApellidos()
					+"||MONTO==$"+hotelBean.getPrecioTotalMx() + " MXN"
					+"||MONTO_USD=="+ (getTipoCambio(hotelBean.getMoneda()) > 1 ?"$"+(BasicFunctions.formatNumber("###,###.##", hotelBean.getPrecioTotal())+" "+hotelBean.getMoneda()):"")
					+"||NETO==$"+String.format("%.2f",hotelBean.getPrecioNeto())+" "+hotelBean.getMoneda() // se cambio el monto res.getTotal() ya que no regresa siempre lo mismo
					+"||PAGO_AGENCIA==$"+BasicFunctions.formatNumber("###,###.##", hotelBean.getPrecioAgenciaMx())+" MXN"
					+"||PAGO_AGENCIA_USD=="+(getTipoCambio(hotelBean.getMoneda()) > 1 ?"$"+(BasicFunctions.formatNumber("###,###.##", hotelBean.getPrecioAgencia())+" "+hotelBean.getMoneda()):"")
					+"||COMISION=="+hotelBean.getComision()+"%"
					+"||COM_AGENCIA=="+hotelBean.getComisionCliente()+"%"
					+"||COM_MONTO=="+String.format("%.2f", comisionMonto)+" MXN"
					+"||SUBJECT=="+subject2
					+"||LINK_TARIFAS=="+linkTarifas
					+"||PATH_BOUCHER=="+posterior.getRutaBono()
					+"||FILE_NAME==bono_"+reservation.getCveReservacion()
					+"||NOTAS=="+posterior.getMensajeCancel()
					+"||OBSERVACIONES=="+(polCan.getObservacionesHotel()!=null && !polCan.getObservacionesHotel().isEmpty()?polCan.getObservacionesHotel().toString():"")
					+(getTipoCambio(hotelBean.getMoneda()) > 1?"||TIP_CAMBIO=="+String.format("%.2f", getTipoCambio(hotelBean.getMoneda())):"");
			
			EnviosCorreoDao.insertRecord(2, emailContravel, cveReserva, parametrosEnvioContravel);
			logger.debug("Envio de mensaje: "+parametrosEnvioContravel);
			
			return true;
		
		}catch (Exception e){
			e.printStackTrace();
			logger.error("Error al crear Mensaje de correo posteriores", e);
		}
		return false;
	}
	
	private double getTipoCambio(String moneda) {
		if(moneda!=null && !moneda.isEmpty()){
			if("MXN".equals(moneda)){
				return 1;
			}else if("USD".equals(moneda)){
				return datosGenerales.getTipoCambio();
			}else if("PE".equals(moneda)){
				return 1;
			}else if("DO".equals(moneda)){
				return datosGenerales.getTipoCambio();
			}
		}
		return 0;
	}

}
