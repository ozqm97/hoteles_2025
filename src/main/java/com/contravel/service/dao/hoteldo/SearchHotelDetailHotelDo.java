package com.contravel.service.dao.hoteldo;

import java.net.URL;
import java.rmi.Remote;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.apache.log4j.Logger;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.Marker;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.tempuri.AffiliateServiceLocator;
import org.tempuri.IAffiliateService;

import com.contravel.data.AvailityDoResquest;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.HotelFoto;
import com.contravel.data.HotelInformationRequest;
import com.contravel.data.HotelServicios;
import com.contravel.data.SearchRequest;
import com.contravel.data.SearchVo;
import com.contravel.data.hotel.avail.HotelAvail;
import com.contravel.lang.VariablesApp;
import com.contravel.lang.ConnectionData;

import org.tempuri.xml.hd.hotelinformation.HotelInformation;
import org.tempuri.xml.hd.hotelinformation.hotel.Hotel;
import org.tempuri.xml.hd.hotelinformation.hotel.Image;
import org.tempuri.xml.hd.hotelinformation.hotel.Service;
import org.tempuri.xml.hd.quotehotels.QuoteHotels;

public class SearchHotelDetailHotelDo {

	public static final Logger logger = Logger.getLogger(SearchHotelDetailHotelDo.class);

	private ConnectionData connection;

	private static Remote client = null;

	public SearchHotelDetailHotelDo() {
		// Comment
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

	public HotelDetailBean obtenHotel(String idHotel, String ip) {

		HotelDetailBean hotel = new HotelDetailBean();

		try {

			HotelInformation info = invoke(idHotel, ip);

			Hotel det = info.getHotel();
			if (info.getError() != null) {
				logger.debug("Errores: " + info.getError().getId() + " " + info.getError().getDescription());
			}

			// for(Detailhotel det: detail){

			hotel.setName(det.getName());
			hotel.setAddress(det.getAddress().getStreet());
			hotel.setCity(det.getAddress().getCity().getName());
			hotel.setCityId(det.getAddress().getCity().getId());
			hotel.setCountry(det.getAddress().getCountry().getName());
			hotel.setIdHotel("" + idHotel);
			hotel.setPostalCode(det.getAddress().getZipCode());
			hotel.setLatitude(det.getAddress().getGeoLocation().getLatitude());
			hotel.setLongitude(det.getAddress().getGeoLocation().getLongitude());
			hotel.setDescripcion(det.getDescription());
			hotel.setCategoria(getCategory(det.getCategory()));
			hotel.setDestino(det.getDestinationPath());
			hotel.setLocationDesc(det.getLocation().getDescription());
			hotel.setCheckinTime(det.getCheckIn());
			hotel.setCheckoutTime(det.getCheckOut());
			hotel.setNumCuartos(det.getTotalRooms());
			// }

			/*
			 * Comfort[] facilities = det.getFacilities(); List<HotelInstalaciones>
			 * hotelIntalacion = new ArrayList<HotelInstalaciones>();
			 * 
			 * if (facilities != null) { for (Comfort facility : facilities) {
			 * HotelInstalaciones instalacion = new HotelInstalaciones();
			 * instalacion.setNombre(facility.getName());
			 * instalacion.setId(facility.getId());
			 * instalacion.setDescription(facility.getDescription());
			 * instalacion.setImage(facility.getImage());
			 * instalacion.setTieneCosto(facility.isExtraCharge());
			 * instalacion.setMsgCosto("(Costo extra)"); hotelIntalacion.add(instalacion); }
			 * hotel.setInstalaciones(hotelIntalacion); }
			 */

			List<Service> services = det.getServices();
			List<HotelServicios> hotelServicios = new ArrayList<HotelServicios>();

			if (services != null) {
				for (Service service : services) {
					HotelServicios servicio = new HotelServicios();
					servicio.setNombre(service.getName());
					servicio.setId(service.getId());
					servicio.setTieneCosto(service.getExtraCharge());
					servicio.setMsgCosto("(Costo extra)");
					hotelServicios.add(servicio);
				}
				hotel.setServicios(hotelServicios);
			}

			/*
			 * Facilities[] restaurants = det.getRestaurants(); List<HotelRestaurant> rest =
			 * new ArrayList<HotelRestaurant>();
			 * 
			 * if (restaurants != null) { for (Facilities restaurant : restaurants) {
			 * HotelRestaurant servicio = new HotelRestaurant();
			 * servicio.setNombre(restaurant.getName());
			 * servicio.setDescripcion(restaurant.getDescription()); if
			 * (restaurant.getImage() != null && restaurant.getImage().startsWith("//")) {
			 * servicio.setImage("http:" + restaurant.getImage()); } else {
			 * servicio.setImage(restaurant.getImage()); } rest.add(servicio); }
			 * hotel.setRestaurat(rest); }
			 */

			/*
			 * InterestPoint[] pointsInterest = det.getPointsOfInterest();
			 * List<HotelPuntosInteres> points = new ArrayList<HotelPuntosInteres>();
			 * 
			 * if (pointsInterest != null) { for (InterestPoint point : pointsInterest) {
			 * HotelPuntosInteres interes = new HotelPuntosInteres();
			 * interes.setNombre(point.getName());
			 * interes.setTipo(point.getType().getName());
			 * interes.setLatitude(point.getAddress().getGeoLocation().getLatitude());
			 * interes.setLongitude(point.getAddress().getGeoLocation().getLongitude());
			 * interes.setDistancia(point.getAddress().getGeoLocation().getDistance());
			 * interes.setCiudad(point.getAddress().getCity().getName());
			 * 
			 * LatLng coordPoint = new LatLng(interes.getLatitude(),
			 * interes.getLongitude()); hotel.getAdvancedModel().addOverlay(new
			 * Marker(coordPoint, interes.getNombre(), null,
			 * "http://maps.google.com/mapfiles/ms/micons/orange-dot.png"));
			 * 
			 * points.add(interes); } hotel.setPuntosInteres(points); }
			 */
			// Mapa

			LatLng coord = new LatLng(hotel.getLatitude(), hotel.getLongitude());
			hotel.getAdvancedModel().addOverlay(new Marker(coord, det.getName(), null));

			List<Image> galeria = det.getGalleries();
			List<HotelFoto> hotelFotos = new ArrayList<HotelFoto>();
			int num = 1;
			if (galeria != null) {
				for (Image foto : galeria) {
					String img = null;
					if (foto.getUrl() != null && foto.getUrl().startsWith("//")) {
						img = "http:" + foto.getUrl();
					} else {
						img = foto.getUrl();
					}
					HotelFoto hfoto = new HotelFoto(foto.getTitle(), img);
					hfoto.setNum(num);
					hfoto.setNumTotal(num++ + "/" + galeria.size());
					hotelFotos.add(hfoto);
				}
				hotel.setImagesHotel(hotelFotos);
			}

		} catch (RemoteException e) {
			logger.debug(e);
			e.printStackTrace();
		} catch (Exception e) {
			e.printStackTrace();
			logger.debug(e);
		}
		return hotel;
	}

	public HotelInformation invoke(String idHotel, String ip) throws RemoteException {
		HotelInformation resp = new HotelInformation();
		try {
			HotelInformationRequest data = new HotelInformationRequest();
			data.setId(idHotel);
			data.setIp(ip);
			RestTemplate template = new RestTemplate();
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.setContentType(MediaType.APPLICATION_JSON);
			requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			HttpEntity<HotelInformationRequest> requestEntity = new HttpEntity<>(data, requestHeaders);
			ResponseEntity<HotelInformation> response = template.exchange(
					VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL")
							+ "/rest/hotelInformation",
					HttpMethod.POST, requestEntity, new ParameterizedTypeReference<HotelInformation>() {
					});

			resp = response.getBody();
		} catch (Exception e) {
			e.printStackTrace();
		}

		// HotelInformation info = wsClient.getHotelInformation(connection.getUser(),
		// ip, "PE", "ESP", idHotel, "");

		// return info;

		return resp;

	}

	public QuoteHotels invokeAvality(AvailityDoResquest request) throws RemoteException {
		QuoteHotels hotelAvaility = new QuoteHotels();
		try {

			RestTemplate template = new RestTemplate();
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.setContentType(MediaType.APPLICATION_JSON);
			requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			HttpEntity<AvailityDoResquest> requestEntity = new HttpEntity<>(request, requestHeaders);
			ResponseEntity<QuoteHotels> response = template.exchange(
					VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL")
							+ "/rest/hotelDoAvailityHotel",
					HttpMethod.POST, requestEntity, new ParameterizedTypeReference<QuoteHotels>() {
					});
			hotelAvaility = response.getBody();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return hotelAvaility;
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
