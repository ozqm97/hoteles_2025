package com.contravel.service.pago;

import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.httpclient.Header;
import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;

import com.contravel.common.utils.GenericResponse;
import com.contravel.data.app.PaymentData;
import com.contravel.data.safekey.Response3DSecure;
import com.contravel.database.logic.HTSConexionesDao;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.database.logic.HTSPagosTarjetaDao;
import com.contravel.database.logic.HTSPagosTarjetaVo;
import com.contravel.database.logic.HtsPagosCancelVo;
import com.contravel.lang.EncodeDecode;
import com.contravel.utils.BasicFunctions;

public class PagoTarjeta {
	
	public static final Logger logger = Logger.getLogger(PagoTarjeta.class);
	
	public static void main(String[] args) {
	
		PagoTarjeta pago = new PagoTarjeta();
		
		PaymentData data = new PaymentData();
		data.setCreditCard("544204904500001");
		data.setMerchantId("7702661");
		data.setPrecioTotal(100d);
		data.setMonth("09");
		data.setYear("18");
		
		//pago.enviaPago(data);

	}
	
	
	public GenericResponse enviaCybersource(PaymentData payment){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try{
			
			HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_TPV");
			
			EncodeDecode enc = new EncodeDecode();
			String pwd = enc.desencriptar(conexion.getValueParam("PWD"), "contravel");
			String terminal = conexion.getValueParam("TERM");
			String user =  conexion.getValueParam("USR");
			
			String modeStr = conexion.getValueParam("MODE"); //"AUT";//conexion.getValueParam("MODE");
			String cardTypeparam = payment.getBankType().equals("VISA")?"001":(payment.getBankType().equals("MC")?"002":"");
			String cardNumber = payment.isPagoConFirma() ? payment.getFirma().getNumTarjeta() : payment.getCreditCardNoSpace();
			
			String monto = payment.isTestMode() ? "3" : payment.getPrecioTotal()+"";
			
//			payment.setMerchantId("7702661");
//			terminal = "77026611";
//			user = "a7702661";
//			pwd = "6)2$DaHvV";
			
			NameValuePair firstName = new NameValuePair("BillTo_firstName", payment.getFirstName());
			NameValuePair lastName = new NameValuePair("BillTo_lastName", ""+payment.getLastName());
			NameValuePair street = new NameValuePair("BillTo_street", payment.getStreet());
			NameValuePair streetNumber = new NameValuePair("BillTo_streetNumber", payment.getStreetNumber());
			NameValuePair streetCol = new NameValuePair("BillTo_street2Col", payment.getStreetCol());
			NameValuePair streetDel = new NameValuePair("BillTo_street2Del", payment.getStreetDel());
			NameValuePair city = new NameValuePair("BillTo_city", payment.getCity());
			NameValuePair state = new NameValuePair("BillTo_state", payment.getState().getCveEstado());
			NameValuePair country = new NameValuePair("BillTo_country", payment.getCountry());
			NameValuePair phoneNumber = new NameValuePair("BillTo_phoneNumber", payment.getPhoneNumber());
			NameValuePair postalCode = new NameValuePair("BillTo_postalCode", payment.getPostalCode());
			NameValuePair email = new NameValuePair("BillTo_email", payment.getEmail());
			NameValuePair accountNumber = new NameValuePair("Card_accountNumber", cardNumber);
			NameValuePair cardType = new NameValuePair("Card_cardType", cardTypeparam);
			
			NameValuePair expirationMonth = new NameValuePair("Card_expirationMonth", payment.getMonth());
			NameValuePair year = new NameValuePair("Card_expirationYear", "20"+payment.getYear());
			NameValuePair merchantID = new NameValuePair("MerchantID", "banorteixe");
			NameValuePair referenceCode = new NameValuePair("MerchantReferenceCode", payment.getReferenceCode());
			NameValuePair currency = new NameValuePair("PurchaseTotals_currency", payment.getCurrency());
			NameValuePair totalAmount = new NameValuePair("PurchaseTotals_grandTotalAmount", monto);
			
			NameValuePair review = new NameValuePair("Review", "Secure3D");
			NameValuePair name = new NameValuePair("Name", user);
			NameValuePair password = new NameValuePair("Password", pwd);
			NameValuePair merchantNumber = new NameValuePair("MerchantNumber",  payment.getMerchantId());
			NameValuePair terminalId = new NameValuePair("TerminalId", terminal);
			NameValuePair orderId = new NameValuePair("OrderId", payment.getOrderId());
			NameValuePair mode = new NameValuePair("Mode", modeStr);
			
			NameValuePair DfingerId = new NameValuePair("DeviceFingerprintID", payment.getOrderId());
			
			
			NameValuePair MDD1 = new NameValuePair("MerchantDefinedData_field1", payment.getMerchantId());
			NameValuePair MDD2 = new NameValuePair("MerchantDefinedData_field2", "Secure3D");
			
			
			
			
			NameValuePair[] data = new NameValuePair[]{firstName, lastName, street, streetNumber, streetCol,streetDel, city, state, country, phoneNumber, postalCode,
					email, accountNumber, cardType, expirationMonth, year, merchantID, referenceCode, currency, totalAmount, review,name,password,merchantNumber, terminalId, 
					orderId,mode,DfingerId, MDD1, MDD2};
			
			
			logger.debug("Enviando Cybersource data......");
			for(NameValuePair value : data){
				if("Card_accountNumber".equals(value.getName())){
					logger.debug("name="+value.getName()+", value="+BasicFunctions.changeChars(value.getValue(), '\u25CF', 4).substring(6));
				}else{
					logger.debug(value);
				}
			}
			
			GenericResponse resp = invoke("https://via.banorte.com/bancyb/procesadorHttp.htm", data);
			
			Header[] headers = (Header[])resp.getObjectResponse();
			
			if(headers!=null){
				Map<String, String> map = new HashMap<String, String>();
				for(Header header: headers){
					logger.debug(header.getName()+" : "+header.getValue());
					map.put(header.getName(), header.getValue());
				}
				
				response.setResponseMessage2(map.toString());
				logger.debug("Revisando Cybersource repuesta: " + map.get("Decision"));
				
				if("00".equals(map.get("Bnte_code"))){
					if("ACCEPT".equals(map.get("Decision"))){
						response.setCodeError(200);
						response.setMessage("Aceptada");
						response.setResponseMessage(map.get("RequestID"));
					}else if("ERROR".equals(map.get("Decision"))){
						response.setCodeError(300);
						response.setMessage("Error");
						response.setResponseMessage(map.get("Bnte_text"));
					}else if("REJECT".equals(map.get("Decision"))){
						response.setCodeError(400);
						response.setMessage("Reject");
						response.setResponseMessage(map.get("Bnte_text"));
					}else if("REVIEW".equals(map.get("Decision"))){
						response.setCodeError(500);
						response.setMessage("Review");
						response.setResponseMessage(map.get("Bnte_text"));
						response.setResponseMessage(map.get("RequestID"));
					}
				}else{
					response.setCodeError(Integer.parseInt(map.get("Bnte_code")));
					response.setMessage("Rechazada");
					response.setResponseMessage(map.get("Bnte_text"));
				}
			}
			//System.out.println(resp);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return response;
		
	}
	
	public GenericResponse enviaPayworksVenta(PaymentData payment){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try{
			logger.debug("Ultimo proceso Cybersource, Realizando Pago....");
			HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_TPV");
			
			EncodeDecode enc = new EncodeDecode();
			String pwd = enc.desencriptar(conexion.getValueParam("PWD"), "contravel");
			String terminal = conexion.getValueParam("TERM");
			String user =  conexion.getValueParam("USR");
			String modeStr = conexion.getValueParam("MODE");
			
			String cardNumber = payment.getCreditCardNoSpace();
			if(payment.isPagoConFirma()){
				cardNumber = payment.getFirma().getNumTarjeta();
			}
			
			String montoTotal = payment.isTestMode() ? "3" : payment.getPrecioTotal()+"";
//			payment.getCreditCardNoSpace();
//			payment.setMerchantId("7702661");
//			terminal = "77026611";
//			user = "a7702661";
//			pwd = "6)2$DaHvV";
			
			
			NameValuePair afiliacion = new NameValuePair("ID_AFILIACION", payment.getMerchantId());
			NameValuePair command = new NameValuePair("CMD_TRANS", "VENTA");
			
			//SE AGREGAR 3 PESOS PARA HACER UNA PRUEBA DEL MONTO TOTAL AL MOMENTO DE REALIZAR EL PAGO
			//NameValuePair monto = new NameValuePair("MONTO", "3");
			NameValuePair monto = new NameValuePair("MONTO", montoTotal);
			NameValuePair modo = new NameValuePair("MODO", modeStr);
			NameValuePair usuario = new NameValuePair("USUARIO", user);
			NameValuePair cveUsuario = new NameValuePair("CLAVE_USR", pwd);
			NameValuePair idTerminal = new NameValuePair("ID_TERMINAL", terminal);
			NameValuePair tarjeta = new NameValuePair("NUMERO_TARJETA", cardNumber);
			NameValuePair numControl = new NameValuePair("NUMERO_CONTROL", payment.getOrderId());
			NameValuePair fechaExp = new NameValuePair("FECHA_EXP", payment.getMonth()+payment.getYear());
			NameValuePair modoEntrada = new NameValuePair("MODO_ENTRADA", "MANUAL");
			NameValuePair xid = new NameValuePair("XID", payment.getXid());
			NameValuePair cavv = new NameValuePair("CAVV", payment.getCavv());
			NameValuePair eci = new NameValuePair("ECI", payment.getEci());
			NameValuePair cvv = new NameValuePair("CODIGO_SEGURIDAD", payment.getCvv());
			NameValuePair estatus3D = new NameValuePair("ESTATUS_3D", payment.getStatus3D());
			NameValuePair refCliente = new NameValuePair("REF_CLIENTE1", payment.getRefCliente());
			NameValuePair cybId = new NameValuePair("CYBERSOURCE_ID", payment.getCyberRespId());
			//NameValuePair urlResp = new NameValuePair("URL_RESPUESTA", payment.getUrlResp());
			
			
			NameValuePair[] data = null;
			
			if(payment.getXid() !=null){
				data = new NameValuePair[]{afiliacion, command, monto, modo, usuario, cveUsuario,idTerminal, tarjeta,
					fechaExp,modoEntrada,xid,cavv,eci,cvv,estatus3D,refCliente,numControl,cybId};
			}else{
				data = new NameValuePair[]{afiliacion, command, monto, modo, usuario, cveUsuario,idTerminal, tarjeta,
						fechaExp,modoEntrada,cvv,refCliente,numControl,cybId};
			}
			
			logger.debug("-------------PAYWORKS INI------------");
			for(NameValuePair value : data){
				if("NUMERO_TARJETA".equals(value.getName())){
					logger.debug("name="+value.getName()+", value="+BasicFunctions.changeChars(value.getValue(), '\u25CF', 4).substring(6));
				}else if("CODIGO_SEGURIDAD".equals(value.getName())){
					logger.debug("name="+value.getName()+", value="+(value.getValue()!=null?value.getValue().length():null));
				}else{
					logger.debug(value);
				}
			}
			
			GenericResponse resp = invoke("https://via.pagosbanorte.com/payw2", data);
			
			Header[] headers = (Header[])resp.getObjectResponse();
			
			if(headers!=null){
				Map<String, String> map = new HashMap<String, String>();
				for(Header header: headers){
					logger.debug(header.getName()+" : "+header.getValue());
					map.put(header.getName(), header.getValue());
				}
				
				response.setResponseMessage2(map.toString());
					
				if("A".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(200);
					response.setMessage("Aprobada");
					response.setResponseMessage(map.get("TEXTO"));
					payment.setReferenciaPago(map.get("REFERENCIA"));
				}else if("D".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(300);
					response.setMessage("Declinada");
					response.setResponseMessage(map.get("TEXTO"));
				}else if("R".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(400);
					response.setMessage("Rechazada");
					response.setResponseMessage(map.get("TEXTO"));
				}else if("T".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(500);
					response.setMessage("Sin respuesta");
					response.setResponseMessage(map.get("TEXTO"));
				}
			}
			logger.debug("-------------PAYWORKS FIN------------");
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return response;
		
	}
	
	
	public GenericResponse enviaPayworksPreAutorizacion(PaymentData payment){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try{
			
			HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_TPV");
			
			EncodeDecode enc = new EncodeDecode();
			String pwd = enc.desencriptar(conexion.getValueParam("PWD"), "contravel");
			String terminal = conexion.getValueParam("TERM");
			String user =  conexion.getValueParam("USR");
			String modeStr = conexion.getValueParam("MODE");
			
			String cardNumber = payment.getCreditCardNoSpace();
			if(payment.isPagoConFirma()){
				cardNumber = payment.getFirma().getNumTarjeta();
			}
			
			//asigna precio de 3 si es modo de prueba
			String montoTotal = payment.isTestMode() ? "3" : payment.getPrecioTotal()+"";
			
//			payment.getCreditCardNoSpace();
//			payment.setMerchantId("7702661");
//			terminal = "77026611";
//			user = "a7702661";
//			pwd = "6)2$DaHvV";
			
			
			NameValuePair afiliacion = new NameValuePair("ID_AFILIACION", payment.getMerchantId());
			NameValuePair command = new NameValuePair("CMD_TRANS", "PREAUTORIZACION");
			NameValuePair monto = new NameValuePair("MONTO", montoTotal);
			NameValuePair modo = new NameValuePair("MODO", modeStr);
			NameValuePair usuario = new NameValuePair("USUARIO", user);
			NameValuePair cveUsuario = new NameValuePair("CLAVE_USR", pwd);
			NameValuePair idTerminal = new NameValuePair("ID_TERMINAL", terminal);
			NameValuePair tarjeta = new NameValuePair("NUMERO_TARJETA", cardNumber);
			NameValuePair numControl = new NameValuePair("NUMERO_CONTROL", payment.getOrderId());
			NameValuePair fechaExp = new NameValuePair("FECHA_EXP", payment.getMonth()+payment.getYear());
			NameValuePair modoEntrada = new NameValuePair("MODO_ENTRADA", "MANUAL");
			NameValuePair xid = new NameValuePair("XID", payment.getXid());
			NameValuePair cavv = new NameValuePair("CAVV", payment.getCavv());
			NameValuePair eci = new NameValuePair("ECI", payment.getEci());
			NameValuePair cvv = new NameValuePair("CODIGO_SEGURIDAD", payment.getCvv());
			NameValuePair estatus3D = new NameValuePair("ESTATUS_3D", payment.getStatus3D());
			NameValuePair refCliente = new NameValuePair("REF_CLIENTE1", payment.getRefCliente());
			NameValuePair cybId = new NameValuePair("CYBERSOURCE_ID", payment.getCyberRespId());
			
			
			
			NameValuePair[] data = null;
			
			if(payment.getXid() !=null){
				data = new NameValuePair[]{afiliacion, command, monto, modo, usuario, cveUsuario,idTerminal, tarjeta,
					fechaExp,modoEntrada,xid,cavv,eci,cvv,estatus3D,refCliente,numControl,cybId};
			}else{
				data = new NameValuePair[]{afiliacion, command, monto, modo, usuario, cveUsuario,idTerminal, tarjeta,
						fechaExp,modoEntrada,cvv,refCliente,numControl,cybId};
			}
			
			logger.debug("-------------PAYWORKS PREAUTH INI------------");
			for(NameValuePair value : data){
				if("NUMERO_TARJETA".equals(value.getName())){
					logger.debug("name="+value.getName()+", value="+BasicFunctions.changeChars(value.getValue(), '\u25CF', 4).substring(6));
				}else if("CODIGO_SEGURIDAD".equals(value.getName())){
					logger.debug("name="+value.getName()+", value="+(value.getValue()!=null?value.getValue().length():null));
				}else{
					logger.debug(value);
				}
			}
			
			GenericResponse resp = invoke("https://via.pagosbanorte.com/payw2", data);
			
			Header[] headers = (Header[])resp.getObjectResponse();
			
			if(headers!=null){
				Map<String, String> map = new HashMap<String, String>();
				for(Header header: headers){
					logger.debug(header.getName()+" : "+header.getValue());
					map.put(header.getName(), header.getValue());
				}
				
				response.setResponseMessage2(map.toString());
				
				if("A".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(200);
					response.setMessage("Aprobada");
					payment.setReferenciaPago(map.get("REFERENCIA"));
				}else if("D".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(300);
					response.setMessage("Declinada");
					response.setResponseMessage(map.get("TEXTO"));
				}else if("R".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(400);
					response.setMessage("Rechazada");
					response.setResponseMessage(map.get("TEXTO"));
				}else if("T".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(500);
					response.setMessage("Sin respuesta");
				}
			}
			logger.debug("-------------PAYWORKS FIN------------");
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return response;
		
	}
	
	
	public GenericResponse enviaPayworksPOSTAutorizacion(PaymentData payment){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try{
			
			HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_TPV");
			
			EncodeDecode enc = new EncodeDecode();
			String pwd = enc.desencriptar(conexion.getValueParam("PWD"), "contravel");
			String terminal = conexion.getValueParam("TERM");
			String user =  conexion.getValueParam("USR");
			String modeStr = conexion.getValueParam("MODE");
			
			String montoTotal = payment.isTestMode() ? "3" : payment.getPrecioTotal()+"";
			
			NameValuePair afiliacion = new NameValuePair("ID_AFILIACION", payment.getMerchantId());
			NameValuePair command = new NameValuePair("CMD_TRANS", "POSTAUTORIZACION");
			NameValuePair monto = new NameValuePair("MONTO",montoTotal);
			NameValuePair modo = new NameValuePair("MODO", modeStr);
			NameValuePair refPayworks = new NameValuePair("REFERENCIA", payment.getReferenciaPago());
			
			NameValuePair usuario = new NameValuePair("USUARIO", user);
			NameValuePair cveUsuario = new NameValuePair("CLAVE_USR", pwd);
			NameValuePair idTerminal = new NameValuePair("ID_TERMINAL", terminal);
			NameValuePair refCliente = new NameValuePair("REF_CLIENTE1", payment.getRefCliente());
			//NameValuePair numControl = new NameValuePair("NUMERO_CONTROL", payment.getOrderId());
			
			
			NameValuePair[] data =  new NameValuePair[]{afiliacion, command, monto, modo, refPayworks, usuario, cveUsuario,idTerminal,refCliente};
			
			
			GenericResponse resp = invoke("https://via.pagosbanorte.com/payw2", data);
			
			Header[] headers = (Header[])resp.getObjectResponse();
			
			if(headers!=null){
				Map<String, String> map = new HashMap<String, String>();
				for(Header header: headers){
					logger.debug(header.getName()+" : "+header.getValue());
					map.put(header.getName(), header.getValue());
				}
				
				response.setResponseMessage2(map.toString());
					
				if("A".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(200);
					response.setMessage("Aprobada");
				}else if("D".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(300);
					response.setMessage("Declinada");
				}else if("R".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(400);
					response.setMessage("Rechazada");
					response.setResponseMessage(map.get("TEXTO"));
				}else if("T".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(500);
					response.setMessage("Sin respuesta");
				}
			}
			//System.out.println(resp);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return response;
		
	}
	
	
	public GenericResponse enviaPayworksCancelacion(PaymentData payment){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try{
			
			HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_TPV");
			
			EncodeDecode enc = new EncodeDecode();
			String pwd = enc.desencriptar(conexion.getValueParam("PWD"), "contravel");
			String terminal = conexion.getValueParam("TERM");
			String user =  conexion.getValueParam("USR");
			String modeStr = conexion.getValueParam("MODE");
			String afl = conexion.getValueParam("AFL");
			
			
			NameValuePair afiliacion = new NameValuePair("ID_AFILIACION", afl);
			NameValuePair command = new NameValuePair("CMD_TRANS", "REVERSA");
			NameValuePair modo = new NameValuePair("MODO", modeStr);
			NameValuePair refPayworks = new NameValuePair("REFERENCIA", payment.getReferenciaPago());
			
			NameValuePair usuario = new NameValuePair("USUARIO", user);
			NameValuePair cveUsuario = new NameValuePair("CLAVE_USR", pwd);
			NameValuePair idTerminal = new NameValuePair("ID_TERMINAL", terminal);
			NameValuePair refCliente = new NameValuePair("REF_CLIENTE1", payment.getRefCliente());
			
			
			
			NameValuePair[] data =  new NameValuePair[]{afiliacion, command, modo, refPayworks, usuario, cveUsuario,idTerminal,refCliente};
			
			GenericResponse resp = invoke("https://via.pagosbanorte.com/payw2", data);
			
			Header[] headers = (Header[])resp.getObjectResponse();
			
			if(headers!=null){
				Map<String, String> map = new HashMap<String, String>();
				for(Header header: headers){
					logger.debug(header.getName()+" : "+header.getValue());
					map.put(header.getName(), header.getValue());
				}
				
				response.setResponseMessage2(map.toString());
					
				if("A".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(200);
					response.setMessage("Aprobada");
				}else if("D".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(300);
					response.setMessage("Declinada");
				}else if("R".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(400);
					response.setMessage("Rechazada");
					response.setResponseMessage(map.get("TEXTO"));
				}else if("T".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(500);
					response.setMessage("Sin respuesta");
				}
			}
			//System.out.println(resp);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return response;
		
	}
	
	public GenericResponse enviaPayworksCancelacion(HtsPagosCancelVo cancel){
		
		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try{
			
			HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_TPV");
			
			EncodeDecode enc = new EncodeDecode();
			String pwd = enc.desencriptar(conexion.getValueParam("PWD"), "contravel");
			String terminal = conexion.getValueParam("TERM");
			String user =  conexion.getValueParam("USR");
			String modeStr = conexion.getValueParam("MODE");
			String afl = conexion.getValueParam("AFL");
			
			
			NameValuePair afiliacion = new NameValuePair("ID_AFILIACION", afl);
			NameValuePair command = new NameValuePair("CMD_TRANS", "REVERSA");
			NameValuePair modo = new NameValuePair("MODO", modeStr);
			NameValuePair refPayworks = new NameValuePair("REFERENCIA", cancel.getReferenciaPago());
			
			NameValuePair usuario = new NameValuePair("USUARIO", user);
			NameValuePair cveUsuario = new NameValuePair("CLAVE_USR", pwd);
			NameValuePair idTerminal = new NameValuePair("ID_TERMINAL", terminal);
			NameValuePair refCliente = new NameValuePair("REF_CLIENTE1", cancel.getRefCliente());
			
			
			
			NameValuePair[] data =  new NameValuePair[]{afiliacion, command, modo, refPayworks, usuario, cveUsuario,idTerminal,refCliente};
			
			GenericResponse resp = invoke("https://via.pagosbanorte.com/payw2", data);
			
			Header[] headers = (Header[])resp.getObjectResponse();
			
			if(headers!=null){
				Map<String, String> map = new HashMap<String, String>();
				for(Header header: headers){
					logger.debug(header.getName()+" : "+header.getValue());
					map.put(header.getName(), header.getValue());
				}
				
				response.setResponseMessage2(map.toString());
					
				if("A".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(200);
					response.setMessage("Aprobada");
				}else if("D".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(300);
					response.setMessage("Declinada");
				}else if("R".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(400);
					response.setMessage("Rechazada");
					response.setResponseMessage(map.get("TEXTO"));
				}else if("T".equals(map.get("RESULTADO_PAYW"))){
					response.setCodeError(500);
					response.setMessage("Sin respuesta");
				}
			}
			//System.out.println(resp);
			
		}catch(Exception e){
			e.printStackTrace();
		}
		
		return response;
		
	}
	
	
	protected GenericResponse invoke(String urlHttps, NameValuePair[] paramsValue){
		GenericResponse resp = new GenericResponse(99,"Error desconocido",true);
		
		try{
			
			PostMethod post = new PostMethod(urlHttps);
			
//			NameValuePair paramXml = new NameValuePair("pXML", xml);
//			NameValuePair paramFunction = new NameValuePair("pCall","BuildSearchForm");
			
			post.setRequestBody(paramsValue);
			
			HttpClient client = new HttpClient();
			
			HttpClientParams params = new HttpClientParams();
			
			params.setConnectionManagerTimeout(3*1000);
			params.setSoTimeout(80*1000);
			
			client.setParams(params);
			
			int statuscode = client.executeMethod(post);
			
			if (statuscode != HttpStatus.SC_OK) {
				logger.debug("Method failed: [" + post.getStatusLine() + "]");
				logger.debug(post.getResponseBodyAsString());
			}
			else{
				String XMLRespuesta = null;
				InputStream stream = post.getResponseBodyAsStream();
				XMLRespuesta = GetResponse(stream);
				resp.setCodeError(statuscode);
				resp.setMessage(null);
				//Header[] head = post.getResponseHeaders();
				resp.setObjectResponse(post.getResponseHeaders());
				resp.setResponseMessage(XMLRespuesta);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
		return resp;
	}
	
	public String GetResponse(InputStream ie) throws IOException{

		StringBuffer sb = new StringBuffer();
		InputStreamReader in = new InputStreamReader(ie);
		char[] buffer = new char[4096];
		int numchars = 0;
		while ((numchars = in.read(buffer)) != -1) {
			sb.append(buffer, 0, numchars);
		}
		return sb.toString();
	}
	
	public boolean registraRespuestaSolicitud(PaymentData data, String cveReserva, Integer cvePlat, String plataformaPago, GenericResponse respuesta){
		
		try{
			HTSPagosTarjetaVo pago = new HTSPagosTarjetaVo();
			pago.setOrdenId(data.getOrderId());
			pago.setCveReservacion(cveReserva);
			pago.setCvePlataforma(cvePlat);
			pago.setPlataformaPago(plataformaPago);
			pago.setCodigoRespuesta(respuesta.getMessage());
			pago.setReferencia(data.getReferenciaPago());
			pago.setRespuesta(respuesta.getResponseMessage2());
			logger.debug("Registrando Cybersource " + plataformaPago + " en BD.....");
			return HTSPagosTarjetaDao.insertRecord(pago);
			
		}catch(Exception e){
			logger.debug(data);
			logger.debug("Error registrar Respuesta",e);
		}
		return false;
	}	
	
	public boolean registraRespuestaSolicitudAuthentication(PaymentData data, String cveReserva, Integer cvePlat, String plataformaPago, Response3DSecure respuesta){
		
		try{
			HTSPagosTarjetaVo pago = new HTSPagosTarjetaVo();
			pago.setOrdenId(data.getOrderId());
			pago.setCveReservacion(cveReserva);
			pago.setCvePlataforma(cvePlat);
			pago.setPlataformaPago(plataformaPago);
			pago.setCodigoRespuesta(respuesta.getCode().toString());
			pago.setReferencia(data.getReferenciaPago());
			pago.setRespuesta(respuesta.toString());
			logger.debug("Registrando Cybersource " + plataformaPago + " en BD.....");
			return HTSPagosTarjetaDao.insertRecord(pago);
			
		}catch(Exception e){
			logger.debug(data);
			logger.debug("Error registrar Respuesta",e);
		}
		return false;
	}	
	
	public boolean registraRespuestaSolicitudPayer(PaymentData data, String cveReserva, Integer cvePlat, String plataformaPago, GenericResponse respuesta){
		
		try{
			HTSPagosTarjetaVo pago = new HTSPagosTarjetaVo();
			pago.setOrdenId(data.getOrderId());
			pago.setCveReservacion(cveReserva);
			pago.setCvePlataforma(cvePlat);
			pago.setPlataformaPago(plataformaPago);
			pago.setCodigoRespuesta(respuesta.getMessage());
			pago.setReferencia(data.getReferenciaPago());
			pago.setRespuesta(respuesta.getResponseMessage2());
			logger.debug("Registrando Cybersource " + plataformaPago + " en BD.....");
			return HTSPagosTarjetaDao.insertRecord(pago);
			
		}catch(Exception e){
			logger.debug(data);
			logger.debug("Error registrar Respuesta",e);
		}
		return false;
	}	
	
}
