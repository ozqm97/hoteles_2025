package com.contravel.service.pago;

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
import com.contravel.data.safekey.Response3DSecure;
import com.contravel.data.app.PaymentData;
import com.contravel.data.safekey.AuthenticationPayer;
import com.contravel.data.safekey.InitiateAuthentication;
import com.contravel.data.safekey.OperationPay;
import com.contravel.data.safekey.Retrieve3DResult;
import com.contravel.data.safekey.RetrievePayResult;
import com.contravel.data.safekey.RetrievePayerResult;
import com.contravel.data.safekey.authenticationPayer.Billing;
import com.contravel.data.safekey.authenticationPayer.Customer;
import com.contravel.data.safekey.authenticationPayer.Order;
import com.contravel.data.safekey.authenticationPayer.SourceOfFunds;
import com.contravel.data.safekey.authenticationPayer.Device.BrowserDetails;
import com.contravel.database.logic.HTSConexionesDao;
import com.contravel.database.logic.HTSConexionesVo;
import com.contravel.database.logic.SecuenciasDao;
import com.contravel.exceptions.DBDataAccessException;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;

public class SafeKeyService {

	private static final Logger logger = Logger.getLogger(SafeKeyService.class);

	private Merchant merchant = null;

	public SafeKeyService() {

		// HTSConexionesVo conexion =
		// HTSConexionesDao.searchAll().get("CONEXION_AMEX_TEST");
		HTSConexionesVo conexion = HTSConexionesDao.searchAll().get("CONEXION_AMEX");

		String url = conexion.getValueParam("URL");
		String merchantId = conexion.getValueParam("MERCHANT");
		String passw = conexion.getValueParam("API_PASS");
		String version = conexion.getValueParam("VERSION");

		Map<String, Object> configuration = new HashMap<String, Object>();
		configuration.put("debug", false);
		configuration.put("version", version);
		configuration.put("merchantId", merchantId);
		configuration.put("apiUsername", "merchant." + merchantId);
		configuration.put("password", passw);

		merchant = new Merchant(configuration);
		merchant.setGatewayUrl(url);
	}

	public GenericResponse checkEnrollment(PaymentData payment) {
		GenericResponse response = new GenericResponse(99, "Error al validar SafeKey", false);
		try {
			String data = parseDataEnrollment(payment);
			payment.setSafeKeyId(getNewTransactionId());
			response = sendInitiateAuthentication(data, payment);
			Gson json = new Gson();
			String body = response.getResponseMessage2();
			if (response.getCodeError() == HttpStatus.SC_OK || response.getCodeError() == HttpStatus.SC_CREATED
					|| response.getCodeError() == HttpStatus.SC_ACCEPTED) {
				if (body != null) {
					Retrieve3DResult amexResp = json.fromJson(body, Retrieve3DResult.class);
					System.out.println(amexResp.toString());					
					if (amexResp.getError() != null) {
						response.setMessage(amexResp.getError().getExplanation());
						response.setResponseMessage(amexResp.getError().getCause());
					} else if ("SUCCESS".equals(amexResp.getResult())) {
						if ("DECLINED".equals(amexResp.getResponse().getGatewayCode())
								|| "DO_NOT_PROCEED".equals(amexResp.getResponse().getGatewayRecommendation())) {
							response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
							if ("DECLINED".equals(amexResp.getResponse().getGatewayCode())) {
								response.setMessage("ERROR, PROCESS " + amexResp.getResult() + ": CARD "
										+ amexResp.getResponse().getGatewayCode());
							} else if ("DO_NOT_PROCEED".equals(amexResp.getResponse().getGatewayRecommendation())) {
								response.setMessage("ERROR, PROCESS " + amexResp.getResult() + ": AUTHENTICATION CARD "
										+ amexResp.getResponse().getGatewayRecommendation());
							}
						} else {
							if (amexResp.getAuthentication().get_3dSecureV1() != null) {
								if (!"Y".equals(amexResp.getAuthentication().get_3dSecureV1().getVeResEnrolled())) {
									response.setMessage(
											"ERROR, PROCESS " + amexResp.getResult() + ": TRANSACTION FAILED");
								} else {
									response.setCodeError(HttpStatus.SC_OK);
									response.setMessage(amexResp.getResponse().getGatewayRecommendation());
									response.setObjectResponse(amexResp);
								}
							} else if (amexResp.getAuthentication().get_3dSecureV2() != null) {
								if (!"SUPPORTED"
										.equals(amexResp.getAuthentication().get_3dSecureV2().getMethodSupported())) {
									response.setMessage("ERROR, PROCESS " + amexResp.getResult() + " METHOD "
											+ amexResp.getAuthentication().get_3dSecureV2().getMethodSupported());
									response.setObjectResponse(amexResp);
								} else {
									response.setCodeError(HttpStatus.SC_OK);
									response.setMessage(amexResp.getResponse().getGatewayRecommendation());
									response.setObjectResponse(amexResp);
								}
							}
						}
					} else {
						response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
						response.setMessage("ERROR, PROCESS " + amexResp.getResult() + ": "
								+ amexResp.getOrder().getAuthenticationStatus());
					}
				}
			} else {
				Retrieve3DResult amexResp = json.fromJson(body, Retrieve3DResult.class);
				response.setMessage(response.getMessage() + ": " + amexResp.getError().getExplanation());
				response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
			}

		} catch (Exception e) {
			logger.debug("Error al validar safekey enrollment ");
			response.setCodeError(HttpStatus.SC_CONFLICT);
			response.setMessage("Error en inscripción en Safekey");
		}
		return response;
	}

	private String parseDataEnrollment(PaymentData payment) {
		Gson json = new Gson();

		String cardNumber = payment.getCreditCardNoSpace();
		if (payment.isPagoConFirma()) {
			cardNumber = payment.getFirma().getNumTarjeta();
		}
		// path para retornar String path =
		// FacesContextUtils.getRequest().getRequestURL().toString();
		InitiateAuthentication initAuthentication = new InitiateAuthentication();
		initAuthentication.getAuthentication().setAcceptVersions("3DS2");
		initAuthentication.getAuthentication().setPurpose("PAYMENT_TRANSACTION");
		initAuthentication.getAuthentication().setChannel("PAYER_BROWSER");
		initAuthentication.setCorrelationId(payment.getSafeKeyId());
		initAuthentication.getOrder().setCurrency(payment.getCurrency());
		initAuthentication.getSourceOfFunds().getProvided().getCard().setNumber(cardNumber);
		initAuthentication.setApiOperation("INITIATE_AUTHENTICATION");

		String gson = json.toJson(initAuthentication);

		return gson;
	}

	private GenericResponse sendInitiateAuthentication(String data, PaymentData payment) throws Exception {
		GenericResponse resp = new GenericResponse(99, "Error desconocido", false);

		HttpClient httpClient = new HttpClient();

		// set the API Username and Password in the header authentication field.
		httpClient.getState().setCredentials(AuthScope.ANY,
				new UsernamePasswordCredentials(merchant.getApiUsername(), merchant.getPassword()));

		/// URL INTEGRACION 3DS 2.0
		String URL = merchant.getGatewayUrl() + "/version/" + merchant.getVersion() + "/merchant/"
				+ merchant.getMerchantId() + "/order/" + payment.getOrderId() + "/transaction/"
				+ payment.getSafeKeyId();

		PutMethod putMethod = new PutMethod(URL);
		// [Snippet] howToSetURL - end
		// [Snippet] howToPut - end
		putMethod.setDoAuthentication(true);
		// set the charset to UTF-8
		StringRequestEntity entity = new StringRequestEntity(data, "application/json", "UTF-8");
		putMethod.setRequestEntity(entity);
		String body = null;

		try {
			// send the transaction
			int statuscode = httpClient.executeMethod(putMethod);
			resp.setCodeError(statuscode);
			logger.debug("RESPUESTA SAFEKEY AUTHENTICATION PAGADOR: " + putMethod.getResponseBodyAsString());
			if (statuscode == HttpStatus.SC_OK) {
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
			} else if (statuscode == HttpStatus.SC_CREATED) {
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
			} else {
				logger.debug("Method failed:  [" + putMethod.getStatusLine() + "]");
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
				resp.setMessage(putMethod.getStatusLine() + "");
			}
		} catch (Exception e) {
			logger.debug(e.getMessage(), e);
			resp.setCodeError(404);
			resp.setMessage("Host no reconocido: " + e.getLocalizedMessage());
			resp.setRetry(true);
		} finally {
			putMethod.releaseConnection();
		}
		// [Snippet] executeSendTransaction - end
		return resp;
	}

	public GenericResponse checkAuthenticationPayer(PaymentData payment) {
		GenericResponse response = new GenericResponse(99, "Error al validar SafeKey", false);
		try {

			response = AuthenticarPayer(payment);
			Gson json = new Gson();
			String body = response.getResponseMessage2();
			if (response.getCodeError() == HttpStatus.SC_OK || response.getCodeError() == HttpStatus.SC_CREATED
					|| response.getCodeError() == HttpStatus.SC_ACCEPTED) {
				if (body != null) {
					RetrievePayerResult payerResult = json.fromJson(body, RetrievePayerResult.class);
					System.out.println(payerResult.toString());
					if (payerResult.getError() != null) {
						response.setMessage(payerResult.getError().getExplanation());
						response.setResponseMessage(payerResult.getError().getCause());
					} else if ("SUCCESS".equals(payerResult.getResult()) || "PENDING".equals(payerResult.getResult())) {
						if ("DECLINED".equals(payerResult.getResponse().getGatewayCode())
								|| "DO_NOT_PROCEED".equals(payerResult.getResponse().getGatewayRecommendation())) {
							response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
							if ("DECLINED".equals(payerResult.getResponse().getGatewayCode())) {
								response.setMessage("ERROR, PROCESS " + payerResult.getResult() + ": CARD "
										+ payerResult.getResponse().getGatewayCode());
							} else if ("DO_NOT_PROCEED".equals(payerResult.getResponse().getGatewayRecommendation())) {
								response.setMessage(
										"ERROR, PROCESS " + payerResult.getResult() + ": AUTHENTICATION CARD "
												+ payerResult.getResponse().getGatewayRecommendation());
							}
						} else {
							if (payerResult.getAuthentication().get_3dSecureV1() != null) {
								if (!"Y".equals(payerResult.getAuthentication().get_3dSecureV1().getVeResEnrolled())) {
									response.setMessage(
											"ERROR, PROCESS " + payerResult.getResult() + ": TRANSACTION FAILED");
								} else {
									response.setCodeError(HttpStatus.SC_OK);
									response.setMessage(payerResult.getResponse().getGatewayRecommendation());
									response.setObjectResponse(payerResult);
								}
							} else if (payerResult.getAuthentication().get_3dSecureV2() != null) {
								if (!"SUPPORTED".equals(
										payerResult.getAuthentication().get_3dSecureV2().getMethodSupported())) {
									response.setMessage("ERROR, PROCESS " + payerResult.getResult() + "METHOD "
											+ payerResult.getAuthentication().get_3dSecureV2().getMethodSupported());
									response.setObjectResponse(payerResult);
								} else {
									response.setCodeError(HttpStatus.SC_OK);
									response.setMessage(payerResult.getResponse().getGatewayRecommendation());
									response.setObjectResponse(payerResult);
								}
							}
						}
					} else {
						response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
						response.setMessage(payerResult.getResponse().getGatewayRecommendation());
					}
				}
			} else {
				response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
				Retrieve3DResult payerResp = json.fromJson(body, Retrieve3DResult.class);
				response.setMessage(response.getMessage() + ": " + payerResp.getError().getExplanation());
			}

		} catch (Exception e) {
		}
		return response;
	}

	private GenericResponse AuthenticarPayer(PaymentData payment) throws Exception {
		GenericResponse resp = new GenericResponse(99, "Error desconocido", false);

		HttpClient httpClient = new HttpClient();

		String URL = merchant.getGatewayUrl() + "/version/" + merchant.getVersion() + "/merchant/"
				+ merchant.getMerchantId() + "/order/" + payment.getOrderId() + "/transaction/"
				+ payment.getSafeKeyId();
		logger.debug("Authenticando Pagador: " + URL);
		httpClient.getState().setCredentials(AuthScope.ANY,
				new UsernamePasswordCredentials(merchant.getApiUsername(), merchant.getPassword()));
		PutMethod putMethod = new PutMethod(URL);
		String data = parseDataAthenticationPayer(payment);
		logger.debug("Datos del Pagador: " + data);
		putMethod.setDoAuthentication(true);
		StringRequestEntity entity = new StringRequestEntity(data, "application/json", "UTF-8");

		putMethod.setRequestEntity(entity);
		String body = null;

		try {

			int statuscode = httpClient.executeMethod(putMethod);
			resp.setCodeError(statuscode);
			if (statuscode == HttpStatus.SC_ACCEPTED || statuscode == HttpStatus.SC_CREATED) {
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
				logger.debug("Respuesta authentication Payer: " + body);
			} else {
				logger.debug("Method failed:  [" + putMethod.getStatusLine() + "]");
				logger.debug("Method failed:  [" + putMethod.getStatusText() + "]");
				logger.debug("Method failed:  [" + putMethod.getResponseBodyAsString() + "]");
				logger.debug("Method failed:  [" + putMethod.getStatusCode() + "]");
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
				resp.setMessage(putMethod.getStatusLine() + "");
			}
		} catch (Exception e) {
			logger.debug(e.getMessage(), e);
			resp.setRetry(true);
		} finally {
			putMethod.releaseConnection();
		}
		return resp;
	}

	private String parseDataAthenticationPayer(PaymentData payment) {
		Gson json = new Gson();

		String cardNumber = payment.getCreditCardNoSpace();

		BrowserDetails details = new BrowserDetails();
		details.set_3DSecureChallengeWindowSize("FULL_SCREEN");
		details.setAcceptHeaders("application/json");
		details.setColorDepth(24);
		details.setJavaEnabled(true);
		details.setLanguage("es-MX");
		details.setScreenHeight(640);
		details.setScreenWidth(480);
		details.setTimeZone(273);

		Order order = new Order();
		order.setAmount(payment.getPrecioTotal().toString());
		order.setCurrency(payment.getCurrency());

		SourceOfFunds source = new SourceOfFunds();
		source.getProvided().getCard().setNumber(cardNumber);
		source.getProvided().getCard().setSecurityCode(payment.getCvv());
		source.getProvided().getCard().getExpiry().setYear(payment.getYear());
		source.getProvided().getCard().getExpiry().setMonth(payment.getMonth());

		Customer customer = new Customer();
		customer.setEmail(payment.getEmail());
		customer.setFirstName(payment.getFirstName());
		customer.setLastName(payment.getLastName());
		customer.setMobilePhone(payment.getPhoneNumber());

		Billing billing = new Billing();
		billing.getAddress().setCity(payment.getCity());
		if (payment.getCountry().equals("MX")) {
			billing.getAddress().setCountry("MEX");
		}
		billing.getAddress().setPostCodeZip(payment.getPostalCode());
		// 14/09/2023 SE HARA PREUBA CON UN PAGO EN 3DSECURE CAMBIANDO CD MX A CMX
		billing.getAddress().setStateProvinceCode("CMX");
		billing.getAddress().setStreet(payment.getStreet());
		billing.getAddress().setStreet2(payment.getStreetCol());

		AuthenticationPayer authenticationPayer = new AuthenticationPayer();
		authenticationPayer.getAuthentication().setRedirectResponseUrl(payment.getUrlResp());
		authenticationPayer.setCorrelationId(payment.getSafeKeyId());
		authenticationPayer.getDevice().setBrowser("MOZILLA");
		authenticationPayer.getDevice().setBrowserDetails(details);
		authenticationPayer.setOrder(order);
		authenticationPayer.setCorrelationId(payment.getSafeKeyId());
		authenticationPayer.setSourceOfFunds(source);
		authenticationPayer.setCustomer(customer);
		authenticationPayer.setBilling(billing);
		authenticationPayer.setApiOperation("AUTHENTICATE_PAYER");

		String gson = json.toJson(authenticationPayer);
		return gson;
	}

	public Response3DSecure secureAthenticationPayer(PaymentData payment) {
		Response3DSecure response = new Response3DSecure(99, "Error desconocido");
		try {
			if (payment != null) {
				if ("AX".equals(payment.getBankType())) {
					GenericResponse respPayer = checkAuthenticationPayer(payment);
					if (respPayer.getCodeError() == 200) {
						RetrievePayerResult resultPayer = (RetrievePayerResult) respPayer.getObjectResponse();
						response.setMerchantName(resultPayer.getMerchant());
						response.setMerchantId(resultPayer.getTransaction().getAcquirer().getMerchantId());
						response.setCode(respPayer.getCodeError());
						response.setDesc(respPayer.getMessage());
						response.setTransactionId(resultPayer.getMerchant());
						response.setOrderId(resultPayer.getOrder().getId());
						response.setCard(payment.getCreditCardNoSpace());
						response.setCvv(payment.getCvv());
						response.setMonth(payment.getMonth());
						response.setYear(payment.getYear());
						if ("REQUIRED".equals(resultPayer.getAuthentication().getPayerInteraction())) {
							if (resultPayer.getAuthentication().getRedirect().getCustomized() == null) {
								response.setUrlAction(null);
								response.setPaReq(resultPayer.getResponse().getGatewayRecommendation());
							} else {
								response.setUrlAction(resultPayer.getAuthentication().getRedirect().getCustomized()
										.get_3ds().getAcsUrl());
								response.setPaReq(resultPayer.getAuthentication().getRedirect().getCustomized()
										.get_3ds().getcReq());
							}
						} else {
							if (resultPayer.getAuthentication().getRedirect().getCustomized() == null) {
								response.setUrlAction(null);
								response.setPaReq(null);
							} else {
								response.setUrlAction(resultPayer.getAuthentication().getRedirect().getCustomized()
										.get_3ds().getAcsUrl());
								response.setPaReq(resultPayer.getAuthentication().getRedirect().getCustomized()
										.get_3ds().getcReq());
							}
						}
					} else {
						response.setCode(respPayer.getCodeError());
						response.setDesc(respPayer.getMessage());
					}
					return response;
				} else {
					response.setCode(200);
					response.setDesc("ACCEPT");
					response.setBankType(payment.getBankType());
				}
			}
		} catch (Exception e) {
			response.setCode(30);
			response.setDesc("Error al validar");
			e.printStackTrace();
		}
		return response;
	}

	GenericResponse sendTransactionPut(String data, PaymentData payment) throws Exception {
		GenericResponse resp = new GenericResponse(99, "Error desconocido", false);

		HttpClient httpClient = new HttpClient();

		// set the API Username and Password in the header authentication field.
		httpClient.getState().setCredentials(AuthScope.ANY,
				new UsernamePasswordCredentials(merchant.getApiUsername(), merchant.getPassword()));

		String URL = merchant.getGatewayUrl() + "/version/" + merchant.getVersion() + "/merchant/"
				+ merchant.getMerchantId() + "/3DSecureId/" + payment.getSafeKeyId();
		PutMethod putMethod = new PutMethod(URL);
		// [Snippet] howToSetURL - end
		// [Snippet] howToPut - end
		putMethod.setDoAuthentication(true);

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
				logger.debug("Method Response:  [" + putMethod.getStatusLine() + "]");
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
				resp.setMessage(putMethod.getStatusLine() + "");
			} else {
				body = putMethod.getResponseBodyAsString();
				resp.setResponseMessage2(body);
				// logger.info(body);
			}

			logger.debug(body);
		} catch (Exception e) {
			logger.debug(e.getMessage(), e);
			resp.setRetry(true);
		} finally {
			putMethod.releaseConnection();
		}
		// [Snippet] executeSendTransaction - end
		return resp;
	}

	GenericResponse sendTransactionPost(String data, PaymentData payment) throws Exception {
		GenericResponse resp = new GenericResponse(99, "Error desconocido", false);
		HttpClient httpClient = new HttpClient();
		httpClient.getState().setCredentials(AuthScope.ANY,
				new UsernamePasswordCredentials(merchant.getApiUsername(), merchant.getPassword()));

		String URL = merchant.getGatewayUrl() + "/version/" + merchant.getVersion() + "/merchant/"
				+ merchant.getMerchantId() + "/order/" + payment.getOrderId() + "/transaction/"
				+ payment.getSafeKeyId();
		logger.debug("Iniciando Pago: " + URL);

		PutMethod putMethod = new PutMethod(URL);

		putMethod.setDoAuthentication(true);
		StringRequestEntity entity = new StringRequestEntity(data, "application/json", "UTF-8");
		putMethod.setRequestEntity(entity);

		String body = null;

		try {
			// send the transaction
			int statuscode = httpClient.executeMethod(putMethod);
			resp.setCodeError(statuscode);
			if (statuscode != HttpStatus.SC_OK || statuscode != HttpStatus.SC_ACCEPTED
					|| statuscode != HttpStatus.SC_CREATED) {
				logger.debug("Method:  [" + putMethod.getStatusLine() + "]");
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

	private String getNewTransactionId() throws DBDataAccessException {
		Long transactionSeq = SecuenciasDao.getNextValueSequence("CONTROL_SEQ_AMEX");
		return "3D" + transactionSeq;
	}

	public GenericResponse processResult(PaymentData payment, String paRes) {

		GenericResponse response = new GenericResponse(99, "Error al validar respuesta ACS SafeKey ", false);
		try {
			payment.setSafeKeyId(getNewTransactionId());
			String data = parseDataACS(payment);
			logger.debug("Haciendo transaccion: " + data);

			response = sendTransactionPost(data, payment);
			Gson json = new Gson();
			String body = response.getResponseMessage2();
			if (response.getCodeError() == HttpStatus.SC_OK || response.getCodeError() == HttpStatus.SC_CREATED
					|| response.getCodeError() == HttpStatus.SC_ACCEPTED) {
				if (body != null) {
					RetrievePayResult amexPayResp = json.fromJson(body, RetrievePayResult.class);
					if (amexPayResp.getError() != null) {
						response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
						response.setMessageCode(amexPayResp.getError().getCause());
						response.setMessage("SafeKey - " + amexPayResp.getError().getCause() + ": "
								+ amexPayResp.getError().getExplanation());
					} else if ("SUCCESS".equals(amexPayResp.getResult())
							|| "CAPTURED".equals(amexPayResp.getOrder().getStatus())
							|| "APPROVED".equals(amexPayResp.getResponse().getGatewayCode())) {
						response.setCodeError(HttpStatus.SC_OK);
						response.setMessage(amexPayResp.getResponse().getGatewayCode());
						response.setObjectResponse(amexPayResp);
						response.setReference(amexPayResp.getTransaction().getReceipt());

					} else {
						response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
						response.setMessage(amexPayResp.getResponse().getGatewayCode() + ": "
								+ amexPayResp.getResponse().getAcquirerMessage());
					}

				}
			} else {
				Retrieve3DResult amexPayResp = json.fromJson(body, Retrieve3DResult.class);
				response.setCodeError(HttpStatus.SC_METHOD_FAILURE);
				response.setMessageCode(amexPayResp.getError().getCause());
				response.setMessage("SafeKey - " + amexPayResp.getError().getCause() + ": "
						+ amexPayResp.getError().getExplanation());
			}

		} catch (Exception e) {
			logger.debug("Error al validar respuesta ACS safekey");
			response.setCodeError(HttpStatus.SC_CONFLICT);
			response.setMessage("Error respuesta ACS Safekey");
		}
		return response;

	}

	private String parseDataACS(PaymentData data) {
		Gson json = new Gson();
		OperationPay enrollment = new OperationPay();
		enrollment.setApiOperation("PAY");
		enrollment.getAuthentication().setTransactionId(data.getTransactionId());
		enrollment.getOrder().setAmount(data.getPrecioTotal());
		enrollment.getOrder().setCurrency(data.getCurrency());
		enrollment.getOrder().setReference(data.getOrderId());
		enrollment.getSourceOfFunds().getProvided().getCard().setNumber(data.getCreditCardNoSpace());
		enrollment.getSourceOfFunds().getProvided().getCard().setSecurityCode(data.getCvv());
		enrollment.getSourceOfFunds().getProvided().getCard().getExpiry().setMonth(data.getMonth());
		enrollment.getSourceOfFunds().getProvided().getCard().getExpiry().setYear(data.getYear());
		enrollment.getSourceOfFunds().setType("CARD");
		enrollment.getTransaction().setReference(data.getOrderId());
		String gson = json.toJson(enrollment);
		return gson;
	}
}

class ProcessACS {
	private String apiOperation;
	@SerializedName("3DSecure")
	private D3Secure _3DSecure;

	public D3Secure get_3DSecure() {
		if (_3DSecure == null) {
			_3DSecure = new D3Secure();
		}
		return _3DSecure;
	}

	public void set_3DSecure(D3Secure _3dSecure) {
		_3DSecure = _3dSecure;
	}

	public String getApiOperation() {
		return apiOperation;
	}

	public void setApiOperation(String apiOperation) {
		this.apiOperation = apiOperation;
	}

	public static class D3Secure {
		private String paRes;

		public String getPaRes() {
			return paRes;
		}

		public void setPaRes(String paRes) {
			this.paRes = paRes;
		}
	}
}

class ProcessACSResult {
	private String id3dSecure;
	private String merchant;
	private Response response;

	public String getId3dSecure() {
		return id3dSecure;
	}

	public void setId3dSecure(String id3dSecure) {
		this.id3dSecure = id3dSecure;
	}

	public String getMerchant() {
		return merchant;
	}

	public void setMerchant(String merchant) {
		this.merchant = merchant;
	}

	public Response getResponse() {
		return response;
	}

	public void setResponse(Response response) {
		this.response = response;
	}

	public static class Response {
		private String gatewayRecommendation;

		public String getGatewayRecommendation() {
			return gatewayRecommendation;
		}

		public void setGatewayRecommendation(String gatewayRecommendation) {
			this.gatewayRecommendation = gatewayRecommendation;
		}
	}
}

class Enrollment {

	@SerializedName("3DSecure")
	private D3Secure _3DSecure;
	private String apiOperation;
	private Order order;
	private String id;
	private SourceOfFunds sourceOfFunds;

	public D3Secure get_3DSecure() {
		if (_3DSecure == null) {
			_3DSecure = new D3Secure();
		}
		return _3DSecure;
	}

	public void set_3DSecure(D3Secure _3dSecure) {
		_3DSecure = _3dSecure;
	}

	public String getApiOperation() {
		return apiOperation;
	}

	public void setApiOperation(String apiOperation) {
		this.apiOperation = apiOperation;
	}

	public Order getOrder() {
		if (order == null) {
			order = new Order();
		}
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public SourceOfFunds getSourceOfFunds() {
		if (sourceOfFunds == null) {
			sourceOfFunds = new SourceOfFunds();
		}
		return sourceOfFunds;
	}

	public void setSourceOfFunds(SourceOfFunds sourceOfFunds) {
		this.sourceOfFunds = sourceOfFunds;
	}

	public static class D3Secure {
		private AuthenticationRedirect authenticationRedirect;

		public AuthenticationRedirect getAuthenticationRedirect() {
			if (authenticationRedirect == null) {
				authenticationRedirect = new AuthenticationRedirect();
			}
			return authenticationRedirect;
		}

		public void setAuthenticationRedirect(AuthenticationRedirect authenticationRedirect) {
			this.authenticationRedirect = authenticationRedirect;
		}

		public static class AuthenticationRedirect {
			private String responseUrl;
			private String pageGenerationMode;

			public String getPageGenerationMode() {
				return pageGenerationMode;
			}

			public void setPageGenerationMode(String pageGenerationMode) {
				this.pageGenerationMode = pageGenerationMode;
			}

			public String getResponseUrl() {
				return responseUrl;
			}

			public void setResponseUrl(String responseUrl) {
				this.responseUrl = responseUrl;
			}
		}
	}

	public static class Order {
		private Double amount;
		private String currency;

		public Double getAmount() {
			return amount;
		}

		public void setAmount(Double amount) {
			this.amount = amount;
		}

		public String getCurrency() {
			return currency;
		}

		public void setCurrency(String currency) {
			this.currency = currency;
		}
	}

	public static class SourceOfFunds {

		private String type;
		private Provided provided;

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public Provided getProvided() {
			if (provided == null) {
				provided = new Provided();
			}
			return provided;
		}

		public void setProvided(Provided provided) {
			this.provided = provided;
		}

		public static class Provided {

			private Card card;

			public Card getCard() {
				if (card == null) {
					card = new Card();
				}
				return card;
			}

			public void setCard(Card card) {
				this.card = card;
			}

			public static class Card {

				private String number;
				private Expiry expiry;
				private String securityCode;

				public String getNumber() {
					return number;
				}

				public void setNumber(String number) {
					this.number = number;
				}

				public Expiry getExpiry() {
					if (expiry == null) {
						expiry = new Expiry();
					}
					return expiry;
				}

				public void setExpiry(Expiry expiry) {
					this.expiry = expiry;
				}

				public String getSecurityCode() {
					return securityCode;
				}

				public void setSecurityCode(String securityCode) {
					this.securityCode = securityCode;
				}

				public static class Expiry {

					private String month;
					private String year;

					public String getMonth() {
						return month;
					}

					public void setMonth(String month) {
						this.month = month;
					}

					public String getYear() {
						return year;
					}

					public void setYear(String year) {
						this.year = year;
					}
				}
			}
		}
	}

}
