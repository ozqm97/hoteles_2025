package com.contravel.email;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.email.EmailsDaoJdbc;
import com.contravel.utils.BasicFunctions;

public class MailSenderExecuter {

	public static final Logger logger = Logger.getLogger(MailSenderExecuter.class);
	
	private static EmailsDaoJdbc mail = new EmailsDaoJdbc();
	
	public void sendEnqueuedMail() {
		try {
			int i = 0;
			List<EnviosCorreoVo> correos = EnviosCorreoDao.findAll();
			while (!correos.isEmpty() && i++ < 10) {
				//EmailsDaoJdbc sender = new EmailsDaoJdbc();
				for (EnviosCorreoVo correo : correos) {
					Map<String, String> parametros = BasicFunctions.stringToMap(correo.getParametrosEnvio());
					int tipoEnvio = correo.getTipoEnvio();
//					String mensajeBase = "";
//					String mensajeEnvio = "";
					boolean send = false;
					// String archivoAdjunto = "";
					
					String subject = parametros.get("SUBJECT");

					if (tipoEnvio == 1) {
//						mensajeBase = mensajeA;
//						mensajeEnvio = String.format(mensajeBase, 
//								parametros.get("FCH_LIMITE_PAGO"),
//								correo.getCveReservacion(),
//								parametros.get("NOM_HOTEL"),
//								parametros.get("FCH_ENTRADA"),
//								parametros.get("FCH_SALIDA"),
//								parametros.get("CLIENTE"),
//								parametros.get("CONTACTO_CLIENTE"),
//								parametros.get("LINK_PAGO"),
//								parametros.get("MENSAJE_CANCELA")
//								);
						
						ConfirmacionHotelAgencia confirma = new ConfirmacionHotelAgencia();
						String html = confirma.generaHtml(parametros);
						
						List<String> imgs = new ArrayList<String>();
						imgs.add("/softw/app/contravel/plantillas/lineadivision.gif-linea@contravel");
						imgs.add("/softw/app/contravel/plantillas/Logo_contravel.gif-logoCont@contravel");
						
						send = mail.sendHtmlMail(correo.getCorreoDestino(), "", "", mail.getAuth().getUsername(), subject, html,imgs, null, null);
					}

					if (tipoEnvio == 2) {
//						mensajeBase = mensajeB;
//						mensajeEnvio = String.format(mensajeBase,
//						// parametros.get("PATH_BOUCHER"),
//								parametros.get("FCH_LIMITE_CLIENTE"), 
//								parametros.get("FCH_LIMITE_CANCELACION"), 
//								parametros.get("FCH_ENTRADA"),
//								parametros.get("FCH_SALIDA"),
//								parametros.get("AGENCIA"), 
//								parametros.get("REFERENCIA_AGENCIA"), 
//								parametros.get("USUARIO"),
//								parametros.get("MONTO"),
//								parametros.get("MONTO_NETO"),
//								parametros.get("PLATAFORMA"),
//								parametros.get("COMISION"),
//								parametros.get("COMISION_CLIENTE"));
						
						ConfirmacionHotelContravel confirma = new ConfirmacionHotelContravel();
						String html = confirma.generaHtml(parametros);
						
						
						List<String> imgs = new ArrayList<String>();
						imgs.add("/softw/app/contravel/plantillas/lineadivision.gif-linea@contravel");
						imgs.add("/softw/app/contravel/plantillas/Logo_contravel.gif-logoCont@contravel");
						
						confirma.addProvedorLogo(imgs, parametros.get("PLATAFORMA"));
						
						send = mail.sendHtmlMail(correo.getCorreoDestino(), "", "", mail.getAuth().getUsername(), subject, html,imgs, null, null);
						
					}

					if (tipoEnvio == 3) {
//						mensajeBase = mensajeC;
//						mensajeEnvio = String.format(mensajeBase, 
//								parametros.get("NO_CREDITO"), 
//								parametros.get("AGENCIA"), 
//								parametros.get("REFERENCIA_AGENCIA"), 
//								parametros.get("USUARIO"), 
//								parametros.get("MONTO"),
//								parametros.get("MONTO_NETO"),
//								parametros.get("COMISION"),
//								parametros.get("COMISION_CLIENTE"));
						
						PagoCreditoContravel confirma = new PagoCreditoContravel();
						String html = confirma.generaHtml(parametros);
						
						List<String> imgs = new ArrayList<String>();
						imgs.add("/softw/app/contravel/plantillas/lineadivision.gif-linea@contravel");
						imgs.add("/softw/app/contravel/plantillas/Logo_contravel.gif-logoCont@contravel");
						
						confirma.addProvedorLogo(imgs, parametros.get("PLATAFORMA"));
						
						String bono = parametros.get("PATH_BOUCHER");
						if(bono == null){
							bono = "";
						}
						String fileName = parametros.get("FILE_NAME");
						if(fileName == null){
							String extension = "";
							if(bono!=null && !bono.isEmpty()){
								extension = bono.substring(bono.indexOf("."), bono.length());
							}
							fileName = "bono"+extension;
						}else{
							String extension = "";
							if(bono!=null && !bono.isEmpty()){
								extension = bono.substring(bono.indexOf("."), bono.length());
							}
							fileName = fileName+extension;
						}
						
						send = mail.sendHtmlMail(correo.getCorreoDestino(), "", "", mail.getAuth().getUsername(), subject, html,imgs, bono, fileName);
						
					}

					if (tipoEnvio == 4) {
//						mensajeBase = mensajeD;
//						mensajeEnvio = String.format(mensajeBase, 
//								correo.getCveReservacion(), 
//								parametros.get("CLIENTE"),
//								parametros.get("CONTACTO_CLIENTE"),
//								parametros.get("SUBTOTAL"),
//								parametros.get("IVA"),
//								parametros.get("TOTAL"),
//								parametros.get("MENSAJE_CANCELA")
//								);
						
						PagoCreditoAgencia confirma = new PagoCreditoAgencia();
						String html = confirma.generaHtml(parametros);
						
						List<String> imgs = new ArrayList<String>();
						imgs.add("/softw/app/contravel/plantillas/lineadivision.gif-linea@contravel");
						imgs.add("/softw/app/contravel/plantillas/Logo_contravel.gif-logoCont@contravel");
						
						String bono = parametros.get("PATH_BOUCHER");
						if(bono == null){
							bono = "";
						}
						String fileName = parametros.get("FILE_NAME");
						if(fileName == null){
							String extension = "";
							if(bono!=null && !bono.isEmpty()){
								extension = bono.substring(bono.indexOf("."), bono.length());
							}
							fileName = "bono"+extension;
						}else{
							String extension = "";
							if(bono!=null && !bono.isEmpty()){
								extension = bono.substring(bono.indexOf("."), bono.length());
							}
							fileName = fileName+extension;
						}
						
						send = mail.sendHtmlMail(correo.getCorreoDestino(), "", "", mail.getAuth().getUsername(), subject, html,imgs, bono, fileName);
					}
					
					if (tipoEnvio == 10) {
//						mensajeBase = mensajeD;
//						mensajeEnvio = String.format(mensajeBase, 
//								correo.getCveReservacion(), 
//								parametros.get("CLIENTE"),
//								parametros.get("CONTACTO_CLIENTE"),
//								parametros.get("SUBTOTAL"),
//								parametros.get("IVA"),
//								parametros.get("TOTAL"),
//								parametros.get("MENSAJE_CANCELA")
//								);
						
						NotificaAlertaReserva confirma = new NotificaAlertaReserva();
						String html = confirma.generaHtml(parametros);
						
						List<String> imgs = new ArrayList<String>();
						imgs.add("/softw/app/contravel/plantillas/lineadivision.gif-linea@contravel");
						imgs.add("/softw/app/contravel/plantillas/Logo_contravel.gif-logoCont@contravel");
						
						confirma.addProvedorLogo(imgs, parametros.get("PLATAFORMA"));
						
						String bono = parametros.get("PATH_BOUCHER");
						if(bono == null){
							bono = "";
						}
						String fileName = parametros.get("FILE_NAME");
						if(fileName == null){
							String extension = "";
							if(bono!=null && !bono.isEmpty()){
								extension = bono.substring(bono.indexOf("."), bono.length());
							}
							fileName = "bono"+extension;
						}else{
							String extension = "";
							if(bono!=null && !bono.isEmpty()){
								extension = bono.substring(bono.indexOf("."), bono.length());
							}
							fileName = fileName+extension;
						}
						
						send = mail.sendHtmlMail(correo.getCorreoDestino(), "", "", mail.getAuth().getUsername(), subject, html,imgs, bono, fileName);
					}

//					logger.info(mensajeEnvio);
//					String bono = parametros.get("PATH_BOUCHER");
//					if(bono == null){
//						bono = "";
//					}
//					String fileName = parametros.get("FILE_NAME");
//					if(fileName == null){
//						fileName = "bono.html";
//					}
//					boolean send = true; 
//						send = mail.mandarMail(correo.getCorreoDestino(), "", "", "hoteles@contravel.com.mx", subject, mensajeEnvio, bono,fileName);
					EnviosCorreoDao.updateStatus(correo.getCveEnvio(), send ? 1 : 0);
				}
				correos = EnviosCorreoDao.findAll();
			}
		} catch (Throwable t) {
			logger.info(t, t);
		}

	}

	public String mensajeA = "" +
	 "FECHA LIMITE DE PAGO DE HOTEL: %s\r\n" +
	 "\r\n" +
	 "Su reserva de hotel,  ha sido confirmada.\r\n" +
	 "\r\n" +
	 "Clave de reservación: %s\r\n" +
	 "\r\n" +
	 "Hotel: %s\r\n" +
	 "\r\n" +
	 "Fecha de entrada: %s\r\n" +
	 "\r\n" +
	 "Fecha de salida: %s\r\n" +
	 "\r\n" +
	 "Cliente:%s\r\n" +
	 "\r\n" +
	 "Contacto huesped: %s\r\n" +
	 "\r\n" +
	 //"Podr� realizar su pago por medio del Credito de Contravel, de Tarjeta de Crédito (PAYPAL)  o enviando su confirmación del deposito o transferencia bancaria.\r\n" +
	 "Podrá realizar su pago por medio del Crédito de Contravel, de Tarjeta de Crédito  o enviando su confirmación del depósito o transferencia bancaria. (Es importante llamar al Centro de Atención a Agencias de Contravel)\r\n" +
	 "\r\n" +
	 "\r\n" +
	 "Para realizar el pago, favor de entrar al siguiente link: %s\r\n" +
	 "\r\n" +
	 "Favor de consultar el monto a pagar el día que realice el pago. (Utilice el link superior)\r\n" +
	 "\r\n" +
	 "\r\n" +
	 "\r\n" +
	 "	Nota:\r\n" +
	 "	\r\n" +
	 "	%s\r\n" +
	 "	\r\n" +
	 "Esta notificación ha sido generada automáticamente desde nuestros Sistemas, por lo que el correo no permite contestaciones.\r\n" +
	 "Para cualquier gestión relacionada con este asunto, le solicitamos contactar al personal de Contravel\r\n" ;

		public String mensajeB = "" +
	 "La Reserva ha sido confirmada, una vez que la Agencia realice el pago" +
			 ", favor de reenviar el bono a la misma.\r\n" +
				"\r\n" +
	 "Fecha Limite que se le dio al cliente: %s\r\n" +
	 "\r\n" +
	 "Fecha Limite que tenemos para cancelar: %s\r\n" +
	 "\r\n" +
	 "Fecha Entrada: %s\r\n" +
	 "\r\n" +
	 "Fecha Salida: %s\r\n" +
	 "\r\n" +
	 "Agencia: %s\r\n" +
	 "\r\n" +
	 "Referencia Agencia: %s\r\n" +
	 "\r\n" +
	 "Usuario: %s\r\n" +
	 "\r\n" +
	 "Monto: %s\r\n"+
	 "\r\n" +
	 "Monto Neto: %s\r\n"+
	 "\r\n" +
	 "Plataforma: %s\r\n"+
	 "\r\n" +
	 "Comision: %s\r\n"+
	 "\r\n" +
	 "Comision agencia: %s\r\n";

		public String mensajeC = "" +
	 "La Reserva ha sido PAGADA con credito : %s\r\n" +
	 "\r\n" +
	 "Agencia: %s\r\n" +
	 "\r\n" +
	 "Referencia Agencia: %s \r\n" +
	 "\r\n" +
	 "Usuario: %s\r\n" +
	 "\r\n" +
	 "Monto: %s\r\n"+
	 "\r\n" +
	 "Monto Neto: %s\r\n"+
	 "\r\n" +
	 "Comision: %s\r\n"+
	 "\r\n" +
	 "Comision agencia: %s\r\n";

	public String mensajeD = "" +
	"Su Reserva de hotel, ha sido confirmada. Adjunto encontrará el bono de confirmación.\r\n\n" +
	 "Favor de contactar al Centro de Atención a Agencias (CAA) de Contravel\r\n" +
	 "para reconfirmar la reservación y pago de la misma.\r\n\n" +
	 "Clave de reservación: %s\r\n" +
	 "\r\n" +
	 "Huesped:%s\r\n" +
	 "\r\n" +
	 "Contacto Huesped: %s\r\n" +
	 "\r\n" +
	 "Subtotal:$ %s\r\n"+
	 "IVA:     $ %s\r\n"+
	 "Total:   $ %s\r\n"+
				"\r\n" +
	 "	Nota:\r\n" +
	 "	\r\n" +
	 "	%s\r\n" +
	 "	\r\n" +
	 "Esta notificación ha sido generada automáticamente desde nuestros Sistemas, por lo que el correo no permite contestaciones.\r\n" +
	 "Para cualquier gestión relacionada con este asunto, le solicitamos contactar al personal de Contravel";

}