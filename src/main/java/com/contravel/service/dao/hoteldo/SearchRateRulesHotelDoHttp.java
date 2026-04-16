package com.contravel.service.dao.hoteldo;

import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.commons.httpclient.HttpClient;
import org.apache.commons.httpclient.HttpStatus;
import org.apache.commons.httpclient.NameValuePair;
import org.apache.commons.httpclient.methods.GetMethod;
import org.apache.commons.httpclient.methods.PostMethod;
import org.apache.commons.httpclient.params.HttpClientParams;
import org.apache.log4j.Logger;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;
import org.tempuri.xml.hd.hotelraterules.HotelRateRules;
import org.tempuri.xml.hd.hotelraterules.hotelrate.HotelRate;
import org.tempuri.xml.hd.hotelraterules.hotelrate.room.Room;
import org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan.MealPlan;
import org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan.RateDetail;
import org.tempuri.xml.hd.quotehotels.QuoteHotels;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.AvailityDoResquest;
import com.contravel.data.CataCuarto;
import com.contravel.data.CuartoVo;
import com.contravel.data.HotelBean;
import com.contravel.data.RateRulesResquest;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomStateEnum;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.database.params.ParametersDao;
import com.contravel.database.params.ParametersVo;
import com.contravel.globalizer.hoteldo.raterules.GetHotelRateRules;
import com.contravel.globalizer.hoteldo.raterules.output.HotelRateRules.HotelRate.Rooms;
import com.contravel.lang.VariablesApp;
import com.contravel.lang.ConnectionData;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;
import com.contravel.utils.BasicFunctions;

public class SearchRateRulesHotelDoHttp {

	private ConnectionData connection;

	// private Remote client = null;

	private FileHelperXML fileXml = null;

	public static String[] keyWords;

	private UsuarioSesion usuario = null;

	private DatosGeneralesManaged datosGenerales;

	public static final Logger logger = Logger.getLogger(SearchRateRulesHotelDoHttp.class);

	public SearchRateRulesHotelDoHttp() {

		fileXml = new FileHelperXML(VariablesApp.getRutaXML() + "xmlHoteldo/");

		HttpSession session = FacesContextUtils.getSession();

		Object usu = session.getAttribute("usuarioSesionForm");

		datosGenerales = (DatosGeneralesManaged) FacesContextUtils.getSession().getAttribute("datosGenerales");

		if (usu != null) {
			usuario = (UsuarioSesion) usu;
		}
		if (connection == null) {
			connection = VariablesApp.getConnectHd();
		}
	}

	public HotelBean searchChangeRate(SearchVo params, HotelBean hotelSelect, RoomBean room, int count) {

		try {

			RateRulesResquest data = obtenerXML(params, hotelSelect.getIdHotel(), room, usuario.getUsuario(), count);
			// Falta Agregar el destino al request
			HotelRateRules resp = invoke(data);

			// ResponseOperations operations = new ResponseOperations();

			if (resp != null) {
				Map<String, ParametersVo> paramMap = ParametersDao.searchParamsMap("COMISION_CONTRAVEL",
						"HDO_TARIFAS_NETAS", "COMISION_RS");

				if (resp.getHotelRate() != null) {

					// hotel = new HotelBeanHotelDo();

					HotelRate h = resp.getHotelRate();

					List<Room> rooms = h.getRooms();

					getRoomType(rooms, room, paramMap);

					logger.debug(hotelSelect.getIdHotel() + " " + hotelSelect.getName() + " "
							+ hotelSelect.getPrecioNeto() + " " + hotelSelect.getPrecioTotalPublico());

					hotelSelect.actualizaPrecioTotal();

					logger.debug("H:" + hotelSelect.getIdHotel() + " Name:  " + hotelSelect.getName() + " $Neto:"
							+ hotelSelect.getPrecioNeto() + " $Plublico:" + hotelSelect.getPrecioTotalPublico());

				} else if (resp.getError() != null) {
					logger.debug("Error al obtener Hotel:" + resp.getError().getId() + " "
							+ resp.getError().getDescription());
				}

			}
		} catch (Exception e) {
			logger.debug("Error al crear reserva", e);
		}
		return hotelSelect;
	}

	public HotelRateRules invoke(RateRulesResquest request) {
		HotelRateRules rateRules = new HotelRateRules();

		try {

			RestTemplate template = new RestTemplate();
			HttpHeaders requestHeaders = new HttpHeaders();
			requestHeaders.setContentType(MediaType.APPLICATION_JSON);
			requestHeaders.setAccept(Arrays.asList(MediaType.APPLICATION_JSON));
			HttpEntity<RateRulesResquest> requestEntity = new HttpEntity<>(request, requestHeaders);
			ResponseEntity<HotelRateRules> response = template.exchange(
					VariablesApp.getConexiones().get("CONEXION_WSCON_REST").getValueParam("URL")
							+ "/rest/hotelRateRules",
					HttpMethod.POST, requestEntity, new ParameterizedTypeReference<HotelRateRules>() {
					});
			rateRules = response.getBody();
		} catch (Exception e) {
			e.printStackTrace();
		}
		return rateRules;
	}

	private DataPass fillRooms(CataCuarto cuarto, Integer index) {

		DataPass pass = new DataPass();
		pass.setIndexRoom(index + 1);
		if (cuarto != null) {

			pass.setrA("" + cuarto.getAdultos());
			pass.setrK("" + cuarto.getNinos());
			if (cuarto.getListaEdades() != null) {
				Integer[] edades = cuarto.getListaEdades();
				if (cuarto.getNinos() > 0) {
					pass.setrK1A("" + edades[0]);
				}
				if (cuarto.getNinos() > 1) {
					pass.setrK2A("" + edades[1]);
				}
				if (cuarto.getNinos() > 2) {
					pass.setrK3A("" + edades[2]);
				}
			}
		}
		return pass;
	}

	private RateRulesResquest obtenerXML(SearchVo search, String idHotel, RoomBean room, String usuario, int count) {
		String xml = new String();
		NameValuePair[] values = null;

		try {

			RegimenBean regimen = room.getRegimenSeleccionado();
			Map<String, CuartoVo> mapaCuartos = getMapaCuartos(search);

			CuartoVo cuarto = mapaCuartos.get(room.getCodePax());
			RateRulesResquest request = new RateRulesResquest();
			request.setDestino(search.getDestino());
			request.setCheckIn(search.getCheckIn());
			request.setCheckOut(search.getCheckOut());
			request.setContract(regimen.getContract());
			request.setIdHotel(idHotel);
			request.setCuartos(cuarto);
			request.setMarketId(regimen.getMarketId());
			request.setRoomId(room.getId());
			request.setCodeReg(regimen.getCodeReg());
			request.setIpcliente(search.getIpLocal());
			request.setUsuario(usuario);
			request.setRateRules(room.getRegimenSeleccionado().getRateKey());
			request.setCount(count);
			// DataPass data1 = fillRooms(cuarto,0);
			return request;
		} catch (Exception e) {
			e.printStackTrace();
			logger.error(e.getMessage(), e);
		}
		return null;
	}

	private RoomBean getRoomType(List<Room> rooms, RoomBean roomBean, Map<String, ParametersVo> paramMap) {

		// Map<String, CataCuarto> mapaCuartos = getMapaCuartos(search);

		RegimenBean regimen = roomBean.getRegimenSeleccionado();

		for (Room room : rooms) {
			Room rWs = room;

			if (rWs != null) {
				List<MealPlan> mealPlans = rWs.getMealplans();
				for (MealPlan plan : mealPlans) {
					if (regimen.getCodeReg().equals(plan.getId())) {
						List<RateDetail> rateDetails = plan.getRateDetails();
						for (RateDetail rateDetail : rateDetails) {
							if (RoomStateEnum.AVAILABLE == RoomStateEnum
									.toEnumHd(rateDetail.getAvailable().getStatus())) {

								// CataCuarto cuarto = mapaCuartos.get(detail.getPaxCount());

								// creo el plan de comida
								double precioOldNeto = BasicFunctions.getDecimal(2, regimen.getPrecioNeto());
								double precioOldPublic = BasicFunctions.getDecimal(2, regimen.getPrecioPublico());
								double precioNewNeto = BasicFunctions.getDecimal(2, rateDetail.getTotal());
								ResponseOperations.asignaPrecioPublicoRateRules(regimen, rateDetail, datosGenerales);
								// double precioNewPublico = obtienePrecioPublico(detail, paramMap);

								// regimen.setPrecioPublico(precioNewPublico);
								// double precioNewPublic = BasicFunctions.getDecimal(2,
								// detail.getAgencyPublic().getAgencyPublic());
								
								
								// cacular precio publico y agencia
								Map<String, ParametersVo> paramDo = ParametersDao.searchParamsMap("COMISION_HD");
								Double comisionDo = Double.parseDouble(paramDo.get("COMISION_HD").getParameter());
								
								regimen.setPrecioNetoAgencia(
										RateService.addCommission(regimen.getPrecioNeto(), comisionDo));
								regimen.setPrecioPublico(RateService.addBankCharge(
										RateService.publicRateAgency(regimen.getPrecioNetoAgencia(),
												datosGenerales.getComisionHoteldo()),
										datosGenerales.getCargoServicioElegido()));
								
								double difPublico = Math.abs(precioOldPublic - regimen.getPrecioPublico());

								if (precioOldNeto != precioNewNeto) {

									logger.debug("Actualizando precio neto RateRules, Antes:" + regimen.getPrecioNeto()
											+ " Nuevo:" + rateDetail.getTotal());
									regimen.setOldPrecioNeto(regimen.getPrecioNeto());
									regimen.setPrecioNeto(rateDetail.getTotal());
								}

								if (difPublico > 1) {
									logger.debug(" Actualizando precio neto RateRules, Antes:" + precioOldPublic
											+ " Nuevo:" + regimen.getPrecioPublico());
									regimen.setChangeRate(true);
									regimen.setOldPrecioPublic(precioOldPublic);
									regimen.setPrecioPublico(regimen.getPrecioPublico());
								}

								regimen.setCodeAdults(rateDetail.getRateKey());
								regimen.setCodeChildren(rateDetail.getRateKey());

								if (rateDetail.getCancellationPolicy() != null) {
									if (9 == rateDetail.getCancellationPolicy().getId()) {
										regimen.setReembolsable(false);
									}
									regimen.setCancelationDesc(rateDetail.getCancellationPolicy().getDescription());
									regimen.setCancelationDays(
											rateDetail.getCancellationPolicy().getDaysToApplyCancellation());
									regimen.setFechaLimitePago(rateDetail.getCancellationPolicy().getPaymentLimitDay());
								}
								
							} else {
								logger.debug("Plan de comida no disponible:" + rWs.getId() + " " + rWs.getName() + " - "
										+ rateDetail.getId() + " " + plan.getName());
							}
						}
					}
				}
			}
		}
		return roomBean;
	}

	private Map<String, CuartoVo> getMapaCuartos(SearchVo search) {

		Map<String, CuartoVo> mapCuartos = new HashMap<String, CuartoVo>();
		for (CuartoVo cuarto : search.getCuartos()) {
			String clave = "A" + cuarto.getAdultos() + "C" + cuarto.getChild() + "-";
			if (cuarto.getListaEdades() != null && cuarto.getListaEdades().length > 0) {
				for (int i = 0; i < cuarto.getChild(); i++) {
					clave = clave + (i > 0 ? "," : "") + cuarto.getListaEdades()[i];
				}
				// clave = clave+BasicFunctions.concat(cuarto.getListaEdades(), ",");
			}

			if (mapCuartos.containsKey(clave)) {
				// Para agrupar cuartos iguales
				CuartoVo c = mapCuartos.get(clave);
				c.setNumCuartos(c.getNumCuartos() + 1);
			} else {
				CuartoVo c = new CuartoVo();
				c.setAdultos(cuarto.getAdultos());
				c.setListaEdades(cuarto.getListaEdades());
				c.setChild(cuarto.getChild());
				c.setNumCuartos(1);
				mapCuartos.put(clave, c);
			}
		}
		return mapCuartos;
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
		return "1 Estrella";

	}

}