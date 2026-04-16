package com.contravel.service.pago;

import java.util.Calendar;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.TipoPagoEnum;
import com.contravel.data.app.FirmasData;
import com.contravel.data.app.PaymentData;
import com.contravel.data.safekey.Response3DSecure;
import com.contravel.database.firmas.FirmasEstadoVo;
import com.contravel.database.logic.SecuenciasDao;
import com.contravel.db.hoteles.ParametersHotelesRepository;
import com.contravel.exceptions.DBDataAccessException;
import com.contravel.lang.TipoMontoPagadoEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;
import com.contravel.utils.SpringApplicationContext;

public class OperationsCard {
	
	
	public static final Logger logger = Logger.getLogger(OperationsCard.class);
	
	private Double cargoServicioTpv;
	
	private Double cargoServicioAmex;
	
	//private DatosGeneralesManaged datosGenerales;
	
	public OperationsCard(){
		init();
	}
	
	public void init(){
		ParametersHotelesRepository rep = (ParametersHotelesRepository)SpringApplicationContext.getBean("parametersHotelesRepository");
		
		cargoServicioTpv = Double.parseDouble(rep.findByNombre("CARGO_SERVICIO_TPV").getParametro());
		cargoServicioAmex = Double.parseDouble(rep.findByNombre("CARGO_SERVICIO_AMEX").getParametro());
		//datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
		logger.debug("Cargo TPV:"+cargoServicioTpv+" Cargo AMEX:"+cargoServicioAmex );
	}
	
	public String getCodigoReferencia(){
		try {
			String prefijo = VariablesApp.getParameter("PAGO_TARJETA_PREFIJO");
			return prefijo+SecuenciasDao.getNextValueSequence("CONTROL_CYBERSOURCE");
		} catch (DBDataAccessException e) {
			e.printStackTrace();
		}
		return null;
	}
	
	public void onFirmaSelect(PaymentData payment, List<FirmasEstadoVo> estados){
		try{
			if(payment.isPagoConFirma()){
				
				FirmasData firma = payment.getFirma();
				
				if(firma.getTipo().equals("VI")){
					payment.setBankType("VISA");
				}else if(firma.getTipo().equals("CA")){
					payment.setBankType("MC");
				}else if(firma.getTipo().equals("AX")){
					payment.setBankType("AX");
				}
				
				payment.setMonth(BasicFunctions.dateToString(firma.getVigencia(),"MM"));
				payment.setYear(BasicFunctions.dateToString(firma.getVigencia(),"yy"));
				
				
				if(firma.getTitular() != null){
					FirmasEstadoVo estado = null;
					for(FirmasEstadoVo e: estados){
						if(e.getCveEstado().equals(firma.getTitular().getEstado())){
							estado = e;
							break;
						}
					}
					
					payment.setFirstName(firma.getTitular().getNombre());
					payment.setLastName(firma.getTitular().getApellido());
					payment.setStreet(firma.getTitular().getCalle());
					payment.setStreetNumber(firma.getTitular().getNumCalle());
					payment.setStreetCol(firma.getTitular().getColonia());
					payment.setStreetDel(firma.getTitular().getDelegacion());
					payment.setCity(firma.getTitular().getCiudad());
					payment.setState(estado);
					payment.setCountry(firma.getTitular().getPais());
					payment.setPhoneNumber(firma.getTitular().getTelefono());
					payment.setPostalCode(firma.getTitular().getCodigoPostal());
					payment.setEmail(firma.getTitular().getEmail());
					
					
				}else{
					payment.setFirstName(null);
					payment.setLastName(null);
					payment.setStreet(null);
					payment.setStreetNumber(null);
					payment.setStreetCol(null);
					payment.setStreetDel(null);
					payment.setCity(null);
					for(FirmasEstadoVo estado : estados){
						if("DF".equals(estado.getCveEstado())){
							payment.setState(estado);
							break;
						}
					}
					payment.setCountry(null);
					payment.setPhoneNumber(null);
					payment.setPostalCode(null);
					payment.setEmail(null);
					
				}
			}else{
				payment.setFirstName(null);
				payment.setLastName(null);
				payment.setStreet(null);
				payment.setStreetNumber(null);
				payment.setStreetCol(null);
				payment.setStreetDel(null);
				payment.setCity(null);
				for(FirmasEstadoVo estado : estados){
					if("DF".equals(estado.getCveEstado())){
						payment.setState(estado);
						break;
					}
				}
				payment.setCountry(null);
				payment.setPhoneNumber(null);
				payment.setPostalCode(null);
				payment.setEmail(null);
				
			}
			
			
			if("AX".contentEquals(payment.getBankType())){
				payment.set3dSecure(false);
				payment.setCybersource(false);
				payment.setSafekey(!payment.isPagoConFirma());
			}else if(payment.isPagoConFirma()){
				payment.set3dSecure(false);
				payment.setCybersource(true);
				payment.setSafekey(false);
			}else{
				payment.set3dSecure(true);
				payment.setCybersource(true);
				payment.setSafekey(false);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void onCardTypeFirmaSelect(PaymentData payment, List<FirmasEstadoVo> estados, List<FirmasData> tarjetasFirma){
		
		try{
			if(payment.isPagoConFirma()){
				FirmasData firma = tarjetasFirma.get(0);
				
				if(firma.getTipo().equals("VI")){
					payment.setBankType("VISA");
				}else if(firma.getTipo().equals("CA")){
					payment.setBankType("MC");
				}else if(firma.getTipo().equals("AX")){
					payment.setBankType("AX");
				}
				
				payment.setMonth(BasicFunctions.dateToString(firma.getVigencia(),"MM"));
				payment.setYear(BasicFunctions.dateToString(firma.getVigencia(),"yy"));
				payment.setFirma(firma);
				
				if(firma.getTitular() != null){
					//FirmasDatosTitularVo titular = new FirmasDatosTitularVo();
					FirmasEstadoVo estado = null;
					for(FirmasEstadoVo e: estados){
						if(e.getCveEstado().equals(firma.getTitular().getEstado())){
							estado = e;
							break;
						}
					}
					
					payment.setFirstName(firma.getTitular().getNombre());
					payment.setLastName(firma.getTitular().getApellido());
					payment.setStreet(firma.getTitular().getCalle());
					payment.setStreetNumber(firma.getTitular().getNumCalle());
					payment.setStreetCol(firma.getTitular().getColonia());
					payment.setStreetDel(firma.getTitular().getDelegacion());
					payment.setCity(firma.getTitular().getCiudad());
					payment.setState(estado);
					payment.setCountry(firma.getTitular().getPais());
					payment.setPhoneNumber(firma.getTitular().getTelefono());
					payment.setPostalCode(firma.getTitular().getCodigoPostal());
					payment.setEmail(firma.getTitular().getEmail());
					
					
				}else{
					payment.setFirstName(null);
					payment.setLastName(null);
					payment.setStreet(null);
					payment.setStreetNumber(null);
					payment.setStreetCol(null);
					payment.setStreetDel(null);
					payment.setCity(null);
					for(FirmasEstadoVo estado : estados){
						if("DF".equals(estado.getCveEstado())){
							payment.setState(estado);
							break;
						}
					}
					payment.setCountry(null);
					payment.setPhoneNumber(null);
					payment.setPostalCode(null);
					payment.setEmail(null);
					
					
				}
			}else{
				payment.setFirstName(null);
				payment.setLastName(null);
				payment.setStreet(null);
				payment.setStreetNumber(null);
				payment.setStreetCol(null);
				payment.setStreetDel(null);
				payment.setCity(null);
				for(FirmasEstadoVo estado : estados){
					if("DF".equals(estado.getCveEstado())){
						payment.setState(estado);
						break;
					}
				}
				payment.setCountry(null);
				payment.setPhoneNumber(null);
				payment.setPostalCode(null);
				payment.setEmail(null);
			}
			
			if("AX".contentEquals(payment.getBankType())){
				payment.set3dSecure(false);
				payment.setCybersource(false);
				payment.setSafekey(!payment.isPagoConFirma());
			}else if(payment.isPagoConFirma()){
				payment.set3dSecure(false);
				payment.setCybersource(true);
				payment.setSafekey(false);
			}else{
				payment.set3dSecure(true);
				payment.setCybersource(true);
				payment.setSafekey(false);
			}
			
		}catch(Exception e){
			e.printStackTrace();
		}
	}
	
	public void updateMontos(PaymentData payment, Double total, Double agencia, Double cargoElegido){
		
		Double cargoServicio =  cargoServicioTpv;
		Double cargo1Servicio = cargoServicioAmex;
		Double cargo3Servicio = 5.1d;
		Double cargo6Servicio = 7.85d;
				
		if("AX".equals(payment.getBankType())){
			Integer num = payment.getInstallments();
			if(num==1){
				cargoServicio = cargoServicioAmex;
				cargo1Servicio = cargoServicioAmex;
			}else if(num == 3){
				cargoServicio = 5.1d;
			}else if(num == 6){
				cargoServicio = 7.85d;
			}
			payment.setShowInstallments(true);
		}else{
			payment.setShowInstallments(false);
		}
		
		if(cargoElegido > 1 && TipoMontoPagadoEnum.TYPE_PUBLICO.getName().equalsIgnoreCase(payment.getPayer())){
			cargoServicio = cargoServicio-cargoElegido;
			cargo1Servicio = cargo1Servicio-cargoElegido;
			cargo3Servicio = cargo3Servicio-cargoElegido;
			cargo6Servicio = cargo6Servicio-cargoElegido;
			if(cargoServicio < 0d){
				cargoServicio = 0d;
			}
		}
		
		
//		if(TipoMontoPagadoEnum.TYPE_PUBLICO_SIN_COMISION_BANCARIA.getName().equalsIgnoreCase(payment.getPayer())){
//			
//			if(!datosGenerales.getIsCargoBancario()){
//				cargoServicio = 0.0;
//			}
//			
//			Double montoCargo = BasicFunctions.getDecimal(2,total*(cargoServicio/100));
//			
//			Double iva = BasicFunctions.getDecimal(2, montoCargo*0.16);
//			
//			payment.setPrecioBase(total);
//			payment.setCargoServicio(montoCargo);
//			payment.setIva(iva);
//			payment.setPrecioTotal(BasicFunctions.getDecimal(2, total+montoCargo+iva));
//			
//		}
		else if(TipoMontoPagadoEnum.TYPE_PUBLICO.getName().equalsIgnoreCase(payment.getPayer())){
			
			Double montoCargo = BasicFunctions.getDecimal(2,total*(cargoServicio/100));
			
			Double iva = BasicFunctions.getDecimal(2, montoCargo*0.16);
			
			payment.setPrecioBase(total);
			payment.setCargoServicio(montoCargo);
			payment.setIva(iva);
			payment.setPrecioTotal(BasicFunctions.getDecimal(2, total+montoCargo+iva));
			
			Map<String, Integer> cuotas = new TreeMap<String, Integer>();
			cuotas.put("1 pago de  $ "+BasicFunctions.getDecimal(2,getPrecioFinal(total,cargo1Servicio)/1),1);
			cuotas.put("3 pagos de  $ "+BasicFunctions.getDecimal(2,getPrecioFinal(total,cargo3Servicio)/3),3);
			cuotas.put("6 pagos de  $ "+BasicFunctions.getDecimal(2,getPrecioFinal(total,cargo6Servicio)/6),6);
			
			payment.setInstallmentsMap(cuotas);
			
		}else if(TipoMontoPagadoEnum.TYPE_AGENCIA.getName().equalsIgnoreCase(payment.getPayer())){
			//Double total = hotelSelect.getPrecioAgenciaMx();
			
			Double montoCargo = BasicFunctions.getDecimal(2,agencia*(cargoServicio/100));
			
			Double iva = BasicFunctions.getDecimal(2, montoCargo*0.16);
			
			payment.setPrecioBase(agencia);
			payment.setCargoServicio(montoCargo);
			payment.setIva(iva);
			payment.setPrecioTotal(BasicFunctions.getDecimal(2, agencia+montoCargo+iva));
			
			
			Map<String, Integer> cuotas = new TreeMap<String, Integer>();
			cuotas.put("1 pago de  $ "+BasicFunctions.getDecimal(2,getPrecioFinal(agencia,cargo1Servicio)/1),1);
			cuotas.put("3 pagos de  $ "+BasicFunctions.getDecimal(2,getPrecioFinal(agencia,cargo3Servicio)/3),3);
			cuotas.put("6 pagos de  $ "+BasicFunctions.getDecimal(2,getPrecioFinal(agencia,cargo6Servicio)/6),6);
			
			payment.setInstallmentsMap(cuotas);
		}
	}
	
	public Double getPrecioFinal(Double total, Double cargoServicio){
		
		Double montoCargo = BasicFunctions.getDecimal(2,total*(cargoServicio/100));
		
		Double iva = BasicFunctions.getDecimal(2, montoCargo*0.16);
		
		return BasicFunctions.getDecimal(2, total+montoCargo+iva);
	}
	
	public String html3Dsecure(PaymentData payment){
		logger.debug("Generando html3DSecure.....");
		String path = FacesContextUtils.getRequest().getRequestURL().toString().substring(0,
				FacesContextUtils.getRequest().getRequestURL().indexOf(FacesContextUtils.getRequest().getServletPath()));
		
		path += "/servlet/listener";
		
		StringBuffer buf = new StringBuffer();
		String cardNumber = payment.isPagoConFirma() ? payment.getFirma().getNumTarjeta() : payment.getCreditCardNoSpace();
		
		buf.append("$('#inset_form').html('");
		//buf.append("<form action=\"https://eps.banorte.com/secure3d/Solucion3DSecure.htm\" ");
		buf.append("<form action=\"https://via.banorte.com/secure3d/Solucion3DSecure.htm\" ");
		buf.append("name=\"form1\" ");
		buf.append("method=\"POST\" ");
		buf.append("style=\"display:none;\"");
		buf.append(">");
		//NUMERO DE TARJETA
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"CARD_NUMBER\" ");
		buf.append("value=\""+cardNumber+"\" ");
		buf.append("/>");
		
		//FECHA DE EXPIRACION
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"CARD_EXP\" ");
		buf.append("value=\""+payment.getMonth()+"/"+payment.getYear()+"\" ");
		buf.append("/>");
		
		//AMOUNT
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"AMOUNT\" ");
		
		if(payment.isTestMode()){
			buf.append("value=\"3\" ");
		}else{
			//buf.append("value=\"3\" ");
			buf.append("value=\""+payment.getPrecioTotal()+"\" ");
		}
		
		buf.append("/>");
		
		//CARD TYPE
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"CARD_TYPE\" ");
		buf.append("value=\""+payment.getBankType()+"\" ");
		buf.append("/>");
		
		
		//MERCHANT_ID
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"MERCHANT_ID\" ");
		buf.append("value=\""+payment.getMerchantId()+"\" ");
		buf.append("/>");
		
		//MERCHANT_NAME
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"MERCHANT_NAME\" ");
		buf.append("value=\""+payment.getMerchantName()+"\" ");
		buf.append("/>");
		
		//MERCHANT_CITY
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"MERCHANT_CITY\" ");
		buf.append("value=\"MEXICO DF\" ");
		buf.append("/>");
		
		//FORWARD_PATH
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"FORWARD_PATH\" ");
		buf.append("value=\""+path+"\" ");
		buf.append("/>");
		
		//3D_CERTIFICATION
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"3D_CERTIFICATION\" ");
		buf.append("value=\"03\" ");
		buf.append("/>");
		
		//REFERENCE3D
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"REFERENCE3D\" ");
		buf.append("value=\"3D"+payment.getOrderId()+"\" ");
		buf.append("/>");
		
		
		//CITY
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"CITY\" ");
		buf.append("value=\""+payment.getCity()+"\" ");
		buf.append("/>");
		
		//COUNTRY
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"COUNTRY\" ");
		buf.append("value=\""+payment.getCountry()+"\" ");
		buf.append("/>");
		
		//EMAIL
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"EMAIL\" ");
		buf.append("value=\""+payment.getEmail()+"\" ");
		buf.append("/>");
		
		//NAME
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"NAME\" ");
		buf.append("value=\""+payment.getFirstName()+"\" ");
		buf.append("/>");
		
		//LASTNAME
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"LAST_NAME\" ");
		buf.append("value=\""+payment.getLastName()+"\" ");
		buf.append("/>");
		
		//POSTALCODE
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"POSTAL_CODE\" ");
		buf.append("value=\""+payment.getPostalCode()+"\" ");
		buf.append("/>");
		
		//STATE
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"STATE\" ");
		buf.append("value=\""+payment.getState().getCveEstado()+"\" ");
		buf.append("/>");
		
		//STREET
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"STREET\" ");
		buf.append("value=\""+payment.getStreet()+"\" ");
		buf.append("/>");
		
		//THREED_VERSION
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"THREED_VERSION\" ");
		buf.append("value=\"2\" ");
		buf.append("/>");
		
		//MOBILE_PHONE
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"MOBILE_PHONE\" ");
		buf.append("value=\""+payment.getPhoneNumber()+"\" ");
		buf.append("/>");
		
		//CREDIT_TYPE
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"CREDIT_TYPE\" ");
		buf.append("value=\""+payment.getTypeCard()+"\" ");
		buf.append("/>");
		
		buf.append("</form>");
		buf.append("')");

		return buf.toString();
	}
	
	public void procesaError3D(GenericResponse resp, String estatus){
		
		if("201".equals(estatus)){
			resp.setResponseMessage2("Se detecto un error general en el sistema de Visa o Master Cardn");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "Se recomienda esperar unos momentos para reintentar la transacción");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("421".equals(estatus)){
			resp.setResponseMessage2("El servicio 3D Secure no está disponible");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "Se recomienda esperar unos momentos para reintentar la transacción");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("422".equals(estatus)){
			resp.setResponseMessage2("Hubo un problema genérico al momento de realizar la Autenticación");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("423".equals(estatus)){
			resp.setResponseMessage2("La Autenticación no fue exitosa");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "Intente con otra tarjeta");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("424".equals(estatus)){
			resp.setResponseMessage2("Autenticación 3D Secure no fue completada");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "No está ingresando correctamente la contraseña 3D Secure");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("425".equals(estatus)){
			resp.setResponseMessage2("Autenticación Inválida");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "La variable ForwardPath se envió vacía");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("434".equals(estatus)){
			resp.setResponseMessage2("Liga de retorno nula");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "No está ingresando correctamente la contraseña 3D Secure");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("436".equals(estatus)){
			resp.setResponseMessage2("Tarjeta incorrecta");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("439".equals(estatus)){
			resp.setResponseMessage2("Monto incorrecto");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("443".equals(estatus)){
			resp.setResponseMessage2("El Bin de la tarjeta indica que esta no es Visa");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("444".equals(estatus)){
			resp.setResponseMessage2("El Bin de la tarjeta indica que esta no es Master Card");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("446".equals(estatus)){
			resp.setResponseMessage2("Monto Incorrecto.");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "Tardo en capturar la información de 3D Secure mayor al tiempo esperado");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("498".equals(estatus)){
			resp.setResponseMessage2("Transacción expirada");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "La transacción sobre paso el límite de tiempo de respuesta esperado");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else if("499".equals(estatus)){
			resp.setResponseMessage2("Excedió en tiempo de respuesta");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "Tardo en capturar la información de 3D Secure mayor al tiempo esperado");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}else{
			resp.setResponseMessage2("Error en forma de pago");
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_ERROR, resp.getResponseMessage2(),  "");
			FacesContext.getCurrentInstance().addMessage(null,message);
		}
	}
	
	public void cargaParametrosIniciales(Map<String, String> months, Map<String, String> years){
		months.put("01 - Enero", "01");
		months.put("02 - Febrero", "02");
		months.put("03 - Marzo", "03");
		months.put("04 - Abril", "04");
		months.put("05 - Mayo", "05");
		months.put("06 - Junio", "06");
		months.put("07 - Julio", "07");
		months.put("08 - Agosto", "08");
		months.put("09 - Septiembre", "09");
		months.put("10 - Octubre", "10");
		months.put("11 - Noviembre", "11");
		months.put("12 - Diciembre", "12");
		
		int year = Calendar.getInstance().get(Calendar.YEAR);
		
		for(int i = year; i < year + 20 ; i++){
			years.put(i+"", (i+"").substring(2));
		}
	}

	public void updatePayType(PaymentData payment) {
		if(payment.isPagoConFirma()){
			payment.set3dSecure(false);
		}else{
			payment.set3dSecure(true);
		}
	}
	
	public String htmlSafeKey(Response3DSecure respObj){
		
		//String path = FacesContextUtils.getRequest().getRequestURL().toString();
		
		String path = FacesContextUtils.getRequest().getRequestURL().toString().substring(0,
				FacesContextUtils.getRequest().getRequestURL().indexOf(FacesContextUtils.getRequest().getServletPath()));
		
		path += "/servlet/listener";
		StringBuffer buf = new StringBuffer();
		//String cardNumber = payment.isPagoConFirma() ? payment.getFirma().getNumTarjeta() : payment.getCreditCardNoSpace();
		
		buf.append("$('#inset_form').html('");
		buf.append("<form action=\""+respObj.getUrlAction()+"\" ");
		buf.append("name=\"form1\" ");
		buf.append("method=\"POST\" ");
		buf.append("style=\"display:none;\"");
		buf.append(">");
		
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"creq\" ");
		buf.append("value=\""+respObj.getPaReq()+"\" ");
		buf.append("/>");
		
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"TermUrl\" ");
		buf.append("value=\""+path+"\" ");
		buf.append("/>");
		
		buf.append("<input ");
		buf.append("type=\"hidden\" ");
		buf.append("name=\"MD\" ");
		buf.append("value=\""+""+"\" ");
		buf.append("/>");
		
		buf.append("/>");
		
		buf.append("</form>");
		buf.append("')");
		
		return buf.toString();
	}
	
	public Double getCargoElegido(String tipo){
		
		TipoPagoEnum tipoPago = TipoPagoEnum.toEnum(tipo);
		
		//revisar por que no toma correctamente datosGenerales
		
		if(tipoPago ==  TipoPagoEnum.TYPE_VISA){
			return 0d;//return datosGenerales.getCargoServicioTpv();
		}else if(tipoPago ==  TipoPagoEnum.TYPE_MC){
			return 0d;//return datosGenerales.getCargoServicioTpv();
		}else if(tipoPago ==  TipoPagoEnum.TYPE_AX){
			return 0d;//return datosGenerales.getCargoServicioAmex();
		}
		return 0d;
	}

}
