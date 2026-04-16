package com.contravel.service.dao.hoteldo;

import java.io.Serializable;
import java.net.URL;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.Arrays;
import java.util.Date;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.tempuri.AffiliateServiceLocator;
import org.tempuri.BasicHttpBinding_IAffiliateServiceStub;
import org.tempuri.IAffiliateService;
import org.tempuri.xml.hd.book.Booking;
import org.tempuri.xml.hd.book.reservation.Bookings;
import org.tempuri.xml.hd.book.reservation.RequestReservation;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.data.BookingRequestDo;
import com.contravel.database.logic.HConReservationsVo;
import com.contravel.globalizer.hoteldo.info.ItineraryResponse;
import com.contravel.lang.VariablesApp;
import com.contravel.lang.ConnectionData;
import com.contravel.utils.BasicFunctions;

public class InfoReservaHotelDo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 4455325306348870934L;

	public static final Logger logger = Logger.getLogger(InfoReservaHotelDo.class);

	private ConnectionData connection;

	private static Remote client = null;

	private FileHelperXML fileXml;

	public InfoReservaHotelDo() {
		fileXml = new FileHelperXML(VariablesApp.getRutaXML() + "xmlHoteldo/");
	}

	public Remote getClent() {
		try {
			if (connection == null) {
				connection = VariablesApp.getConnectHd();
			}
			if (client == null) {
				AffiliateServiceLocator locator = new AffiliateServiceLocator();
				String url = connection.getIp() + connection.getSID();
				IAffiliateService engine = locator.getBasicHttpBinding_IAffiliateService(new URL(url));

				client = engine;
				return engine;
			} else {
				return client;
			}
		} catch (Throwable t) {
			return null;
		}
	}

	public ItineraryResponse getReservaItineray(String codigoReserva) {
		ItineraryResponse info = null;
		try {
			IAffiliateService wsClient = (IAffiliateService) getClent();

			info = invokeItineray(wsClient, codigoReserva);
		} catch (Exception e) {
			logger.debug(e);
			e.printStackTrace();
		}
		return info;
	}

	public Bookings getReservaInfo(HConReservationsVo reserva) {
		Bookings info = null;
		try {
			info = invokeInfo(reserva);
		} catch (Exception e) {
			logger.debug(e);
			e.printStackTrace();
		}
		return info;
	}

	private Bookings invokeInfo(HConReservationsVo reserva) throws RemoteException {

		Bookings info = null;
		RequestReservation request = new RequestReservation();
		connection = VariablesApp.getConnectHd();
		try {

			request.setAsoc(connection.getUser());
			request.setFrom(reserva.getFchReservacion());
			request.setTo(reserva.getFchReservacion());
			request.setBookId(reserva.getCveReservacion());
			RestTemplate template = new RestTemplate();
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.setContentType(MediaType.APPLICATION_JSON);
			requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			HttpEntity<RequestReservation> requestEntity = new HttpEntity<>(request, requestHeaders);
			ResponseEntity<Bookings> response = template.exchange(
					VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL") + "/rest/bookingByDate",
					HttpMethod.POST, requestEntity, new ParameterizedTypeReference<Bookings>() {
					});
			
			info = response.getBody();

		} catch (Exception e) {
			logger.error("Error al recuper reserva", e);
		}

		return info;

	}

	private ItineraryResponse invokeItineray(IAffiliateService wsClient, String reserva) throws RemoteException {

		// ItineraryResponse info = wsClient.getItinerary(connection.getUser(), "PE",
		// "ESP", Integer.parseInt(reserva), "", "");
		try {

			String url = connection.getIp() + connection.getUrlHttp() + "/GetItinerary";
			NameValuePair[] values = new NameValuePair[] { new NameValuePair("a", connection.getUser()),
					new NameValuePair("c", "PE"), new NameValuePair("l", "ESP"), new NameValuePair("bn", reserva) };

			String xmlResponse = invoke(values, url);


			String date = BasicFunctions.dateToString(new Date(System.currentTimeMillis()), "MMMdd_HH");

			// String fileRequest = "GetItineray_"+reserva+"_"+date+"_Request.xml";
			String fileResponse = "GetItineray_" + reserva + "_" + date + "_Response.xml";

			fileXml.archivoXML1(xmlResponse, fileResponse, true);

			ItineraryResponse response = (ItineraryResponse) TranslateXML.xmlToClass(xmlResponse,
					ItineraryResponse.class);

			return response;

		} catch (Exception e) {
			logger.debug("Error al obtener XMLs de Busqueda");
		}

		return null;

	}

	public String invoke(NameValuePair[] data, String url) {

		String xmlRespuesta = null;

		try {
			// PostMethod post = new
			// PostMethod("http://"+connection.getIp()+":"+connection.getPort()+connection.getUrlHttp()+"/GetQuoteHotelRate");
			GetMethod get = new GetMethod(url);

			// post.setRequestEntity( new StringRequestEntity(xml, "application/xml",
			// "ISO-8859-1"));

			// post.setRequestBody(data);
			get.setQueryString(data);
			HttpClient client = new HttpClient();

			HttpClientParams params = new HttpClientParams();

			params.setConnectionManagerTimeout(3 * 1000);
			params.setSoTimeout(30 * 1000);
			client.setParams(params);

			int statuscode = client.executeMethod(get);

			if (statuscode != HttpStatus.SC_OK) {
				logger.debug("Method failed: [" + get.getStatusLine() + "]");
			} else {
				xmlRespuesta = get.getResponseBodyAsString();
				// fileXml.archivoXML1(xmlRespuesta, fileResponse, true);
				// response = (QuoteHotelRate)TranslateXML.xmlToClass(xmlRespuesta,
				// QuoteHotelRate.class);
			}
		} catch (Exception e) {
			// throw new RuntimeException(e);
			e.printStackTrace();
		}
		return xmlRespuesta;
	}

	public String getCategory(String category) {
		if ("S1".equalsIgnoreCase(category)) {
			return "1 Estrella";
		} else if ("S15".equalsIgnoreCase(category)) {
			return "1.5 Estrellas";
		} else if ("S2".equalsIgnoreCase(category)) {
			return "2 Estrellas";
		} else if ("S25".equalsIgnoreCase(category)) {
			return "2.5 Estrellas";
		} else if ("S3".equalsIgnoreCase(category)) {
			return "3 Estrellas";
		} else if ("S35".equalsIgnoreCase(category)) {
			return "3.5 Estrellas";
		} else if ("S4".equalsIgnoreCase(category)) {
			return "4 Estrellas";
		} else if ("S45".equalsIgnoreCase(category)) {
			return "4.5 Estrellas";
		} else if ("S5".equalsIgnoreCase(category)) {
			return "5 Estrellas";
		} else if ("S55".equalsIgnoreCase(category)) {
			return "5.5 Estrellas";
		} else if ("S6".equalsIgnoreCase(category)) {
			return "6 Estrellas";
		}
		return category;

	}

}
