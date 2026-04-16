package com.contravel.service.pago;

import java.text.MessageFormat;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.UsernamePasswordCredentials;
import org.apache.commons.httpclient.auth.AuthScope;
import org.apache.commons.httpclient.methods.PutMethod;
import org.apache.commons.httpclient.methods.StringRequestEntity;
import org.apache.log4j.Logger;

import com.contravel.common.utils.GenericResponse;
import com.contravel.data.app.AmexPay;
import com.contravel.data.app.AmexPayResponse;
import com.contravel.data.app.AmexRefund;
import com.contravel.data.app.PaymentData;
import com.contravel.database.logic.HTSConexionesDao;
import com.contravel.database.logic.HTSConexionesVo;
import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

public class PagoTarjetaAmex {

	private static final Logger logger = Logger.getLogger(PagoTarjetaAmex.class);

	private Merchant merchant = null;

	public PagoTarjetaAmex() {

		// HTSConexionesVo conexion =
		// HTSConexionesDao.searchAll().get("CONEXION_AMEX_TEST");
		HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_AMEX");

		String url = conexion.getValueParam("URL");
		String merchantId = conexion.getValueParam("MERCHANT");
		String passw = conexion.getValueParam("API_PASS");
		String version = conexion.getValueParam("VERSION");

		Map<String, Object> configuration = new HashMap<String, Object>();
		// The host of the Payment Gateway
		// configuration.put("gatewayHost",
		// "https://gateway-na.americanexpress.com/api/rest");
		// Base URL of the Payment Gateway. Do not include the version.
		// configuration.put("gatewayUrl", "https://[INSERT-DOMAIN]/api/rest");
		// configuration.put("gatewayUrl",
		// "https://gateway-na.americanexpress.com/api/rest/version/50/merchant/TEST9357302620/order/HOTELT1000/transaction/HOTELT1000");

		// If no authentication is required, only uncomment proxyServer
		// Server name or IP address and port number of your proxy server
		configuration.put("proxyServer", null);
		configuration.put("proxyPort", null);

		// Username and password for proxy server authentication
		configuration.put("proxyUsername", null);
		configuration.put("proxyPassword", null);
		// Proxy authentication type e.g. (NTLM, BASIC)
		configuration.put("proxyAuthType", null);
		// NT domain to authenticate in
		configuration.put("ntDomain", null);
		// The debug setting controls displaying the raw content of the request and
		// response for a transaction.
		// In production you should ensure this is set to FALSE as to not display/use
		// this debugging information
		configuration.put("debug", false);
		// Version number of the API being used for your integration
		// this is the default value if it isn't being specified in process.jsp
		configuration.put("version", version);
		// Merchant ID supplied by your payments provider
		configuration.put("merchantId", merchantId);
		// API username in the format below where Merchant ID is the same as above
		configuration.put("apiUsername", "merchant." + merchantId);
		// API password which can be configured in Merchant Administration
		configuration.put("password", passw);

		merchant = new Merchant(configuration);
		merchant.setGatewayUrl(url);
	}

	public GenericResponse enviaVenta(PaymentData payment) {

		GenericResponse response = new GenericResponse(99, "Error al pagar AMEX", false);
		try {
			String data = parseDataGson(payment);
			// logger.debug(data);
			String cardNumber = payment.getCreditCardNoSpace();
			if (payment.isPagoConFirma()) {
				cardNumber = payment.getFirma().getNumTarjeta();
			}
			logger.debug("Enviando pago AMEX:" + (data.replaceAll(cardNumber, "XXXX")));

			try {
				response.setCodeError(HttpStatus.SC_OK);
				response.setMessage(String.valueOf(HttpStatus.SC_OK));
				response.setResponseMessage2(data);
			} catch (JsonSyntaxException e) {
				logger.debug(e.getMessage(), e);
				response.setRetry(true);
				response.setCodeError(HttpStatus.SC_UNPROCESSABLE_ENTITY);
			}

		} catch (Exception e) {
			logger.debug("Error al pagar AMEX ", e);
		}

		return response;
	}

	public GenericResponse enviaReembolso(PaymentData payment) {

		GenericResponse response = new GenericResponse(99, "Error en el sistema", false);
		try {
			String data = parseDataGsonRefund(payment);
			response = sendTransaction(data, payment);
			Gson json = new Gson();
			String body = response.getResponseMessage2();

			try {
				if (response.getCodeError() == HttpStatus.SC_OK || response.getCodeError() == HttpStatus.SC_CREATED
						|| response.getCodeError() == HttpStatus.SC_ACCEPTED) {
					if (body != null) {

						AmexPayResponse amexResp = json.fromJson(body, AmexPayResponse.class);
						if (amexResp.getError() != null) {
							response.setMessage(amexResp.getError().getCause());
							response.setResponseMessage(amexResp.getError().getExplanation());
						} else if ("SUCCESS".equals(amexResp.getResult())) {
							response.setCodeError(HttpStatus.SC_OK);
							response.setMessage(amexResp.getResult());
							response.setObjectResponse(amexResp);
							response.setResponseMessage2(body);
						} else {
							response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
							response.setMessage(amexResp.getResult());
							response.setObjectResponse(amexResp);
							response.setResponseMessage(amexResp.getResponse().getAcquirerMessage());
							response.setResponseMessage2(body);
						}
					}
				} else {
					if (body != null) {
						AmexPayResponse amexResp = json.fromJson(body, AmexPayResponse.class);
						if (amexResp.getError() != null) {
							response.setMessage(amexResp.getError().getCause());
							response.setResponseMessage(amexResp.getError().getExplanation());
						} else if ("SUCCESS".equals(amexResp.getResult())) {
							response.setCodeError(HttpStatus.SC_OK);
							response.setMessage(amexResp.getResult());
							response.setObjectResponse(amexResp);
							response.setResponseMessage2(body);
						} else {
							response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
							response.setMessage(amexResp.getResult());
							response.setObjectResponse(amexResp);
							response.setResponseMessage(amexResp.getResponse().getAcquirerMessage());
							response.setResponseMessage2(body);
						}
					}
				}
			} catch (JsonSyntaxException e) {
				logger.debug(e.getMessage(), e);
				response.setRetry(true);
				response.setCodeError(HttpStatus.SC_UNPROCESSABLE_ENTITY);
			}

		} catch (Exception e) {
			logger.debug("Error registrar Respuesta ", e);
		}
		return response;

	}

	private String parseDataGsonRefund(PaymentData payment) {

		AmexRefund refound = new AmexRefund();
		AmexRefund.Transaction transaction = refound.getTransaction();

		transaction.setAmount(payment.getPrecioTotal());
		transaction.setCurrency("MXN");

		refound.setApiOperation("REFUND");

		Gson json = new Gson();
		String gson = json.toJson(refound);

		return gson;
	}

	public String parseData(PaymentData payment) {
		// Convert to JSON value if not empty or null.
		String cardSecurityCode = convertToJSonOrNull(payment.getCvv());
		String orderReference = convertToJSonOrNull(payment.getOrderId());
		String sourceOfFundsType = convertToJSonOrNull("CARD");
		String cardNumber = convertToJSonOrNull(payment.getCreditCardNoSpace());
		String cardExpiryMonth = convertToJSonOrNull(payment.getMonth());
		String cardExpiryYear = convertToJSonOrNull(payment.getYear());
		String transactionReference = convertToJSonOrNull(payment.getRefCliente());
		// String customerIpAddress = convertToJSonOrNull("189.240.24.114");
		String transactionAmount = convertToJSonOrNull("" + payment.getPrecioTotal());
		String transactionCurrency = convertToJSonOrNull(payment.getCurrency());
		String targetTransactionId = convertToJSonOrNull("");
		String apiOperation = convertToJSonOrNull("PAY");
		String operationCurrency = convertToJSonOrNull(payment.getCurrency());

		// datos de tarjetahabiente
		String nombre = convertToJSonOrNull(payment.getCurrency());
		String apellido = convertToJSonOrNull(payment.getCurrency());
		String calle = convertToJSonOrNull(payment.getCurrency());
		String estado = convertToJSonOrNull(payment.getCurrency());
		String pais = convertToJSonOrNull(payment.getCurrency());
		String ciudad = convertToJSonOrNull(payment.getCurrency());
		String codigoPostal = convertToJSonOrNull(payment.getCurrency());

		// Create JSON formatted data
		String data = MessageFormat.format(
				"'{'\"apiOperation\":{0},"
						+ "\"sourceOfFunds\":'{'\"type\":{1},\"provided\":'{'\"card\":'{'\"number\":{2},"
						+ "\"expiry\":'{'\"month\":{3}, \"year\":{4}'}',\"securityCode\":{5}'}}}',"
						+ "\"order\":'{'\"reference\":{6}','\"currency\":{11}','\"amount\":{7}'}',"
						+ "\"transaction\":'{'\"reference\":{9},\"targetTransactionId\":{10}'}',"
						+ "\"customer\":'{'\"firstName\":{11},\"lastName\":{12}'}}',"
						+ "\" billing\":'{'\"address\":'{'\"card\":'{'\"number\":{2}'}}}," + "}'",
				apiOperation, sourceOfFundsType, cardNumber, cardExpiryMonth, cardExpiryYear, cardSecurityCode,
				orderReference, transactionAmount, transactionCurrency, transactionReference, targetTransactionId,
				// customerIpAddress,
				operationCurrency);
		return data;
	}

	public String parseDataGson(PaymentData payment) {

		String cardSecurityCode = convertToJSonOrNull2(payment.getCvv());
		String orderReference = convertToJSonOrNull2(payment.getOrderId());
		String sourceOfFundsType = convertToJSonOrNull2("CARD");
		// String cardNumber = convertToJSonOrNull2(payment.getCreditCardNoSpace());
		String cardNumber = payment.getCreditCardNoSpace();
		if (payment.isPagoConFirma()) {
			cardNumber = payment.getFirma().getNumTarjeta();
		}
		String cardExpiryMonth = convertToJSonOrNull2(payment.getMonth());
		String cardExpiryYear = convertToJSonOrNull2(payment.getYear());
		String transactionReference = convertToJSonOrNull2(payment.getRefCliente());
		// String customerIpAddress = convertToJSonOrNull("189.240.24.114");
		String transactionAmount = convertToJSonOrNull2("" + payment.getPrecioTotal());
		String transactionCurrency = convertToJSonOrNull2(payment.getCurrency());
		String targetTransactionId = convertToJSonOrNull2("");
		String apiOperation = convertToJSonOrNull2("PAY");
		String operationCurrency = convertToJSonOrNull2(payment.getCurrency());

		// datos de tarjetahabiente
		String nombre = convertToJSonOrNull2(payment.getCurrency());
		String apellido = convertToJSonOrNull2(payment.getCurrency());
		String calle = convertToJSonOrNull2(payment.getCurrency());
		String estado = convertToJSonOrNull2(payment.getCurrency());
		String pais = convertToJSonOrNull2(payment.getCurrency());
		String ciudad = convertToJSonOrNull2(payment.getCurrency());
		String codigoPostal = convertToJSonOrNull2(payment.getCurrency());

		Gson json = new Gson();
		AmexPay pay = new AmexPay();

//		AmexPay.Billing.Address add = pay.getBilling().getAddress();
//		add.setCity(ciudad);
//		add.setPostalCodeZip(codigoPostal);
//		add.setCountry(pais);
//		add.setStateProvince(estado);

		pay.setApiOperation(apiOperation);

		if (payment.getSafeKeyId() != null) {
			pay.setId3DSecure(payment.getSafeKeyId());
		}

		AmexPay.SourceOfFunds founds = pay.getSourceOfFunds();
		founds.setType(sourceOfFundsType);

		AmexPay.SourceOfFunds.Provided.Card card = founds.getProvided().getCard();
		card.setNumber(cardNumber);
		card.setSecurityCode(cardSecurityCode);
		card.getExpiry().setMonth(cardExpiryMonth);
		card.getExpiry().setYear(cardExpiryYear);

		pay.getOrder().setAmount(transactionAmount);
		pay.getOrder().setCurrency(transactionCurrency);
		pay.getOrder().setReference(orderReference);

		pay.getCustomer().setFirstName(payment.getFirstName());
		pay.getCustomer().setLastName(payment.getLastName());
		pay.getCustomer().setEmail(payment.getEmail());
		pay.getCustomer().setMobilePhone(payment.getPhoneNumber());

		if (payment.getInstallments() > 1) {
			pay.getPaymentPlan().setPlanId("PLANN");
			pay.getPaymentPlan().setNumberOfPayments(payment.getInstallments());
		}

		String gson = json.toJson(pay);

		return gson;
	}

	private GenericResponse sendTransaction(String data, PaymentData payment) throws Exception {
		GenericResponse resp = new GenericResponse(99, "Error desconocido", false);

		HttpClient httpClient = new HttpClient();
		// [Snippet] howToSetCredentials - start
		// set the API Username and Password in the header authentication field.
		httpClient.getState().setCredentials(AuthScope.ANY,
				new UsernamePasswordCredentials(merchant.getApiUsername(), merchant.getPassword()));
		// [Snippet] howToSetCredentials - end
		// [Snippet] howToPut - start
		// [Snippet] howToSetURL - start

		// https://gateway-na.americanexpress.com/api/rest/version/50/merchant/TEST9357302620/order/HOTELT1000/transaction/HOTELT1000

		String URL = merchant.getGatewayUrl() + "/version/" + merchant.getVersion() + "/merchant/"
				+ merchant.getMerchantId() + "/order/" + payment.getOrderId() + "/transaction/"
				+ payment.getTransactionId();
		PutMethod putMethod = new PutMethod(URL);
		// [Snippet] howToSetURL - end
		// [Snippet] howToPut - end
		putMethod.setDoAuthentication(true);
		// [Snippet] howToSetHeaders - start
		// set the charset to UTF-8
		StringRequestEntity entity = new StringRequestEntity(data, "application/json", "UTF-8");
		putMethod.setRequestEntity(entity);

		String body = null;

		try {
			// send the transaction
			// httpClient.executeMethod(hostConfig, putMethod);
			int statuscode = httpClient.executeMethod(putMethod);

			resp.setCodeError(statuscode);

			if (statuscode != HttpStatus.SC_OK) {
				logger.debug("Method failed:  [" + putMethod.getStatusLine() + "]");
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
				resp.setMessage(putMethod.getStatusLine() + "");
			} else {
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
				logger.info(body);
			}

		} catch (Exception e) {
			logger.debug(e.getMessage(), e);
			resp.setRetry(true);
		} finally {
			putMethod.releaseConnection();
		}
		// [Snippet] executeSendTransaction - end
		return resp;
	}

	private String convertToJSonOrNull(String fieldValue) {
		if (fieldValue == null || fieldValue.trim().equals("")) {
			fieldValue = null;
		} else {
			fieldValue = "\"" + fieldValue + "\"";
		}
		return fieldValue;
	}

	private String convertToJSonOrNull2(String fieldValue) {
		if (fieldValue == null || fieldValue.trim().equals("")) {
			fieldValue = null;
		}
		return fieldValue;
	}

}

final class Merchant {
	private String gatewayHost;
	private String gatewayUrl;
	private String proxyServer;
	private Integer proxyPort;
	private String proxyUsername;
	private String proxyPassword;
	private String proxyAuthType;
	private String ntDomain;
	private boolean debug;
	private String version;
	private String merchantId;
	private String apiUsername;
	private String password;
	private String trustStorePath;
	private String trustStorePassword;

	Merchant(Map<String, Object> configuration) {
		gatewayHost = (String) configuration.get("gatewayHost");
		proxyServer = (String) configuration.get("proxyServer");
		proxyPort = (Integer) configuration.get("proxyPort");
		proxyUsername = (String) configuration.get("proxyUsername");
		proxyPassword = (String) configuration.get("proxyPassword");
		proxyAuthType = (String) configuration.get("proxyAuthType");
		ntDomain = (String) configuration.get("ntDomain");
		gatewayUrl = (String) configuration.get("gatewayUrl");
		debug = (Boolean) configuration.get("debug");
		version = (String) configuration.get("version");
		merchantId = (String) configuration.get("merchantId");
		password = (String) configuration.get("password");
		apiUsername = (String) configuration.get("apiUsername");
	}

	String getGatewayHost() {
		return gatewayHost;
	}

	String getNtDomain() {
		return ntDomain;
	}

	String getProxyServer() {
		return proxyServer;
	}

	String getProxyUsername() {
		return proxyUsername;
	}

	String getProxyPassword() {
		return proxyPassword;
	}

	String getProxyAuthType() {
		return proxyAuthType;
	}

	Boolean debugMode() {
		return debug;
	}

	Integer getProxyPort() {
		return proxyPort;
	}

	String getGatewayUrl() {
		return gatewayUrl;
	}

	String getMerchantId() {
		return merchantId;
	}

	String getPassword() {
		return password;
	}

	void setGatewayUrl(String gatewayUrl) {
		this.gatewayUrl = gatewayUrl;
	}

	void setVersion(String version) {
		this.version = version;
	}

	String getVersion() {
		return version;
	}

	String getApiUsername() {
		return apiUsername;
	}

}
