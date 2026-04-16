package com.contravel.service.dao.hoteldo;

import java.util.ArrayList;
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
import org.tempuri.xml.hd.hotelinformation.HotelInformation;
import org.tempuri.xml.hd.hotelinformation.hotel.Hotel;
import org.tempuri.xml.hd.quotehotels.QuoteHotels;
import org.tempuri.xml.hd.quotehotels.hotel.room.Room;
import org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.MealPlan;
import org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.ratedetail.RateDetail;

import com.contravel.utils.FileHelperXML;
import com.contravel.utils.TranslateXML;
import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.AvailityDoResquest;
import com.contravel.data.CuartoVo;
import com.contravel.data.HotelBean;
import com.contravel.data.PlanComidaEnum;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomStateEnum;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.hd.HotelBeanHotelDo;
import com.contravel.data.hd.RoomBeanHotelDo;
import com.contravel.data.hd.RoomTypeBeanHotelDo;
import com.contravel.data.hotel.avail.HotelAvail;
import com.contravel.database.logic.HTSCategoriasVo;
import com.contravel.database.params.ParametersDao;
import com.contravel.database.params.ParametersVo;
import com.contravel.globalizer.hoteldo.raterules.GetHotelRateRules;
import com.contravel.lang.VariablesApp;
import com.contravel.lang.ConnectionData;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.service.RateService;

import org.tempuri.xml.*;
import com.contravel.utils.BasicFunctions;

public class SearchQuoteRateHotelDoHttp {

	private ConnectionData connection;

	// private Remote client = null;

	private FileHelperXML fileXml = null;

	public static String[] keyWords;

	private UsuarioSesion usuario = null;

	private DatosGeneralesManaged datosGenerales;

	public static final Logger logger = Logger.getLogger(SearchQuoteRateHotelDoHttp.class);

	public SearchQuoteRateHotelDoHttp() {

		fileXml = new FileHelperXML(VariablesApp.getRutaXML() + "xmlHoteldo/");

		HttpSession session = FacesContextUtils.getSession();

		datosGenerales = (DatosGeneralesManaged) FacesContextUtils.getSession().getAttribute("datosGenerales");

		Object usu = session.getAttribute("usuarioSesionForm");
		if (usu != null) {
			usuario = (UsuarioSesion) usu;
		}
		if (connection == null) {
			connection = VariablesApp.getConnectHd();
		}
	}

	public HotelBean searchAvailability(SearchVo params, HotelAvail hotelBean) {

		HotelBeanHotelDo hotel = null;

		try {

			SearchHotelDetailHotelDo detail = new SearchHotelDetailHotelDo();
			AvailityDoResquest request = new AvailityDoResquest();
			request.setCheckIn(params.getCheckIn());
			request.setCheckOut(params.getCheckOut());
			request.setCuartos(params.getCuartos());
			request.setIdHotel(params.getIdHotel());
			request.setUsuario(usuario.getUsuario());
			request.setDestino(params.getDestino());
			request.setCuartos(params.getCuartos());
			request.setNumCuartos(params.getNumCuartos());
			QuoteHotels resp = detail.invokeAvality(request);

			ResponseOperations operations = new ResponseOperations();

			if (resp != null) {

				Map<String, ParametersVo> paramMap = ParametersDao.searchParamsMap("COMISION_CONTRAVEL",
						"HDO_TARIFAS_NETAS", "COMISION_RS");
				if (!resp.getHotels().isEmpty()) {
					hotel = new HotelBeanHotelDo();

					org.tempuri.xml.hd.quotehotels.hotel.Hotel h = resp.getHotels().get(0);
					// hotel.setHotelDetail(hotelBean.getHotelDetail());
					hotel.setIdBusqueda(hotelBean.getSessionId());
					// fin informacion de busqueda

					hotel.setIdHotel(h.getId() + "");
					hotel.setIdHotelTripAdv(h.getId() + "");
					String name = BasicFunctions.removeTildes(h.getName());
					hotel.setName(name.toUpperCase());
					String nameCompare = BasicFunctions.removeWords(name, keyWords);
					hotel.setNameCompare(nameCompare);
					hotel.setCityId(h.getCityId());
					hotel.setCityName(h.getCityName());

					Map<String, HTSCategoriasVo> categorias = VariablesApp.getCategorias();

					if (categorias != null
							&& categorias.get(h.getCategoryId() + "_" + HotelPlataformEnum.TYPE_BD.toInt()) != null) {
						HTSCategoriasVo categoria = categorias
								.get(h.getCategoryId() + "_" + HotelPlataformEnum.TYPE_BD.toInt());
						hotel.setCategoriNum(Double.parseDouble(categoria.getNumCategoria() + ""));
						hotel.setCategoriaDesc(categoria.getNombre());
						hotel.setIdCategoria(categoria.getClave());
					} else {
						hotel.setCategoriaDesc(h.getCategoryId());
						hotel.setIdCategoria(h.getCategoryId());
						hotel.setCategoriNum(operations.getCategory(h.getCategoryId()));
					}

					if (h.getImage() != null && h.getImage().startsWith("//")) {
						hotel.setImageURL("https:" + h.getImage());
					} else {
						hotel.setImageURL(h.getImage());
					}
					hotel.setAddress(BasicFunctions.removeTildes(h.getStreet()));

					hotel.setDescripcion(h.getDescription());
					hotel.setExistDetail(true);
					hotel.setObservacionesHotel(h.getAdditionalCharges());

					hotel.setMoneda("MXN");

					Map<String, RoomTypeBean> rooms = hotel.getRoomsType();
					getRoomType(h, rooms, params, paramMap);
					// recordar quitar comentariosgetRoomType(h, rooms, params, paramMap);
					logger.debug(hotel.getIdHotel() + " " + hotel.getName() + " " + hotel.getPrecioNeto() + " "
							+ hotel.getPrecioTotalPublico());

					hotel.actualizaPrecioTotal();

					logger.debug("H:" + hotel.getIdHotel() + " Name: " + hotel.getName() + " $Neto:"
							+ hotel.getPrecioNeto() + " $Publico:" + hotel.getPrecioTotalPublico());

				} else if (resp.getError() != null) {
					logger.debug("Error al obtener Hotel:" + resp.getError().getId() + " "
							+ resp.getError().getDescription());
				}

			}
		} catch (Exception e) {
			logger.debug("Error al crear reserva", e);
		}
		return hotel;
	}

	private Map<String, RoomTypeBean> getRoomType(org.tempuri.xml.hd.quotehotels.hotel.Hotel hot,
			Map<String, RoomTypeBean> roomMapType, SearchVo search, Map<String, ParametersVo> paramMap) {

		Map<String, CuartoVo> mapaCuartos = getMapaCuartos(search);
		// Map<String, RoomTypeBean> roomMapType = new HashMap<String, RoomTypeBean>();

		// Res res = hot.getRes();
		List<Room> rooms = hot.getRooms();
		for (Room roomWs : rooms) {
			RoomTypeBeanHotelDo roomType = null;

			List<MealPlan> mealPlans = roomWs.getMealPlans();
			for (MealPlan plan : mealPlans) {
				List<RateDetail> rateDetail = plan.getRateDetails();
				for (RateDetail detail : rateDetail) {

					if (RoomStateEnum.AVAILABLE == RoomStateEnum.toEnumHd(detail.getAvailable().getStatus())) {

						String[] paxes = detail.getPaxCount().split("\\|");
						List<String> paxesCount = Arrays.asList(paxes);
						List<CuartoVo> cuartos = new ArrayList<CuartoVo>();
						// mapaCuartos.get(paxesCount.get(0));
						for (String paxCount : paxesCount) {
							cuartos.add(mapaCuartos.get(paxCount));
						}
						int index = 0;
						for (CuartoVo cuarto : cuartos) {
							if (!roomMapType.containsKey(paxesCount.get(index))) {

								roomType = new RoomTypeBeanHotelDo();
								roomType.setMaxAdultos(roomWs.getCapacityAdults());
								roomType.setMaxChild(roomWs.getCapacityKids());
								roomType.setNumAdultos(cuarto.getAdultos());
								roomType.setNumChild(cuarto.getChild());
								roomType.setCantidadMax(cuarto.getNumCuartos());

								if (roomType.getNumChild() > 0) {
									String edades = "";
									for (int i = 0; i < roomType.getNumChild(); i++) {
										if (cuarto.getListaEdades()[i] == 1) {
											edades += (i > 0 ? "," : "") + cuarto.getListaEdades()[i] + "año";
										} else {
											edades += (i > 0 ? "," : "") + cuarto.getListaEdades()[i] + "años";
										}
									}
									roomType.setEdades(edades);
								}

								roomMapType.put(paxesCount.get(index), roomType);

							} else {
								roomType = (RoomTypeBeanHotelDo) roomMapType.get(paxesCount.get(index));
							}

							// obtengo la lista de cuartos
							RoomBeanHotelDo roomBean = roomType.getRoomById(roomWs.getId());
							if (roomBean == null) {
								roomBean = new RoomBeanHotelDo();
								roomBean.setId(roomWs.getId());
								roomBean.setRate(plan.getRateKey());
								// TODO pendiente ver como poner el estatus
								// roomBean.setAvailStatus(RoomStateEnum.AVAILABLE.toString());

								roomBean.setTipoCuarto(roomWs.getName());
								roomBean.setCodePax(paxesCount.get(index));
								// Se actualiza despues de obtener los planes de comida
								roomBean.setPrecioNeto(0.0);
								roomBean.setPrecioPublico(0.0);

								roomBean.setDescripcion("<b>" + roomWs.getName() + "</b> - " + roomWs.getBedding());
								roomBean.setCantMax(cuarto.getNumCuartos());
								// roomBean.setCantidad(cuarto.getNumCuartos());
								// TODO pendiente ver como poner el estatus
								roomBean.setAvailStatus(RoomStateEnum.toEnumHd(detail.getAvailable().getStatus()));

								roomType.getRooms().add(roomBean);

							}

							// creo el plan de comida
							RegimenBean regimen = new RegimenBean();
							regimen.setPrecioNeto(
									detail.getRoomsCount() > 0 ? detail.getTotal() / detail.getRoomsCount()
											: detail.getTotal());

							ResponseOperations.asignaPrecioPublico(regimen, detail, datosGenerales);
							Map<String, ParametersVo> paramDo = ParametersDao.searchParamsMap("COMISION_HD");
							Double comisionDo = Double.parseDouble(paramDo.get("COMISION_HD").getParameter());
							
							// cacular precio publico y agencia

							regimen.setPrecioNetoAgencia(
									RateService.addCommission(regimen.getPrecioNeto(), comisionDo));
							regimen.setPrecioPublico(RateService.addBankCharge(
									RateService.publicRateAgency(regimen.getPrecioNetoAgencia(),
											datosGenerales.getComisionHoteldo()),
									datosGenerales.getCargoServicioElegido()));
							
							System.out.println(regimen.getPrecioPublico());
							System.out.println(regimen.getPrecioNetoAgencia());
							// regimen.setPrecioPublico(precioNewPublico);

							// regimen.setCodeAdults(plan.getId());
							// regimen.setDescAdultos(r.getMealplanname());
							// regimen.setCodeChildren(r.getMealplan());
							// regimen.setDescChildren(r.getMealplanname());
							regimen.setDescPlanComida(plan.getName());
							regimen.setDiasAdultos(PlanComidaEnum.TODOS_DIAS);
							regimen.setDiasChildren(PlanComidaEnum.TODOS_DIAS);
							regimen.setCodeReg(BasicFunctions.removeTildes(plan.getId()));
							regimen.setCodeAdults(detail.getRateKey());
							regimen.setCodeChildren(detail.getRateKey());
							regimen.setRateKey(detail.getRateKey());
							regimen.setMarketId(plan.getMarketId());
							regimen.setContract(plan.getContract());
							logger.debug(hot.getName() + " " + regimen.getPrecioNeto() + " "
									+ plan.getAgencyPublic().getAgencyPublic() + " Publico despues de calculo:"
									+ regimen.getPrecioPublico());

							if (detail.getCancellationPolicy() != null) {
								if ("9" == detail.getCancellationPolicy().getId()) {
									regimen.setReembolsable(false);
								}
								regimen.setCancelationDesc(detail.getCancellationPolicy().getDescription());
								regimen.setCancelationDays(detail.getCancellationPolicy().getDaysToApplyCancellation());
							}

							if (plan.getPromotions() != null) {
								regimen.setPromoId(plan.getPromotions().get(0).getId() + "");
								regimen.setDescPromo(plan.getPromotions().get(0).getDescription());
								regimen.setPrecioSinPromo(plan.getNormal());
							}

							regimen.setIncluded("N");
							RegimenBean regSelect = roomBean.getRegimenSeleccionado();
							if (regSelect == null) {
								regimen.setIncluded("Y");
								roomBean.setRegimenSeleccionado(regimen);
							} else if (regSelect.getPrecioPublico() > regimen.getPrecioPublico()) {
								regSelect.setIncluded("N");
								regimen.setIncluded("Y");
								roomBean.setRegimenSeleccionado(regimen);

							}
							roomBean.getRegimenes().put(BasicFunctions.removeTildes(regimen.getDescPlanComida()) + "-"
									+ regimen.getCodeReg(), regimen);
							index++;
						}

					} else {
						logger.debug("Plan de comida no disponible:" + roomWs.getId() + " " + roomWs.getName() + " - "
								+ detail.getId() + " " + plan.getName());
					}
				}
			}
		}

		RoomBean roomBeanLast = null;

		for (RoomTypeBean type : roomMapType.values()) {

			for (RoomBean roomBean : type.getRooms()) {

				if (roomBeanLast == null) {
					roomBean.setCantidad(roomBean.getCantMax());
					roomBeanLast = roomBean;
				} else if (roomBean.getPrecioPublico() < roomBeanLast.getPrecioPublico()) {
					roomBean.setCantidad(roomBean.getCantMax());
					roomBeanLast.setCantidad(0);
					roomBeanLast = roomBean;
				} else {
					roomBean.setCantidad(0);
				}
			}
			roomBeanLast = null;
		}

		return roomMapType;
	}

	private DataPass fillRooms(List<CuartoVo> cuartos, Integer index) {

		DataPass pass = new DataPass();
		pass.setIndexRoom(index + 1);
		if (cuartos != null) {
			if (cuartos.size() > index) {

				CuartoVo cuarto = cuartos.get(index);

				if (cuarto != null) {
					pass.setrA("" + cuarto.getAdultos());
					pass.setrK("" + cuarto.getChild());
					if (cuarto.getListaEdades() != null) {
						Integer[] edades = cuarto.getListaEdades();
						if (cuarto.getChild() > 0) {
							pass.setrK1A("" + edades[0]);
						}
						if (cuarto.getChild() > 1) {
							pass.setrK2A("" + edades[1]);
						}
						if (cuarto.getChild() > 2) {
							pass.setrK3A("" + edades[2]);
						}
					}
				}
			}
		}
		return pass;
	}

	/*
	 * RECORDAR QUITAR COMENTARIOS PARA SEGUIR DESARROLLO private Map<String,
	 * RoomTypeBean> getRoomType(Hotel hot, Map<String, RoomTypeBean> roomMapType,
	 * SearchVo search, Map<String, ParametersVo> paramMap) { Map<String, CuartoVo>
	 * mapaCuartos = getMapaCuartos(search); Rooms rooms = hot.getRooms();
	 * 
	 * for (Room roomWs : rooms.getRoom()) { RoomTypeBeanHotelDo roomType = null;
	 * 
	 * MealPlans mealPlans = roomWs.getMealPlans();
	 * 
	 * for (MealPlan plan : mealPlans.getMealPlan()) {
	 * 
	 * RateDetails rateDetail = plan.getRateDetails();
	 * 
	 * for (RateDetail detail : rateDetail.getRateDetail()) {
	 * 
	 * if (RoomStateEnum.AVAILABLE ==
	 * RoomStateEnum.toEnumHd(detail.getAvailable().getStatus())) {
	 * 
	 * CuartoVo cuarto = mapaCuartos.get(detail.getPaxCount());
	 * 
	 * if (!roomMapType.containsKey(detail.getPaxCount())) {
	 * 
	 * roomType = new RoomTypeBeanHotelDo();
	 * roomType.setMaxAdultos(roomWs.getAdults());
	 * roomType.setMaxChild(roomWs.getChildren());
	 * roomType.setNumAdultos(cuarto.getAdultos());
	 * roomType.setNumChild(cuarto.getChild());
	 * roomType.setCantidadMax(cuarto.getNumCuartos());
	 * 
	 * if (roomType.getNumChild() > 0) { String edades = ""; for (int i = 0; i <
	 * roomType.getNumChild(); i++) { if (cuarto.getListaEdades()[i] == 1) { edades
	 * += (i > 0 ? "," : "") + cuarto.getListaEdades()[i] + "año"; } else { edades
	 * += (i > 0 ? "," : "") + cuarto.getListaEdades()[i] + "años"; } }
	 * roomType.setEdades(edades); }
	 * 
	 * roomMapType.put(detail.getPaxCount(), roomType);
	 * 
	 * } else { roomType = (RoomTypeBeanHotelDo)
	 * roomMapType.get(detail.getPaxCount()); }
	 * 
	 * // obtengo la lista de cuartos RoomBeanHotelDo roomBean =
	 * roomType.getRoomById(roomWs.getId());
	 * 
	 * if (roomBean == null) { roomBean = new RoomBeanHotelDo();
	 * roomBean.setId(roomWs.getId()); // pendiente ver como poner el estatus //
	 * roomBean.setAvailStatus(RoomStateEnum.AVAILABLE.toString());
	 * 
	 * roomBean.setTipoCuarto(roomWs.getName());
	 * roomBean.setCodePax(detail.getPaxCount()); // Se actualiza despues de obtener
	 * los planes de comida roomBean.setPrecioNeto(0.0);
	 * roomBean.setPrecioPublico(0.0);
	 * 
	 * roomBean.setDescripcion("<b>" + roomWs.getName() + "</b> - " +
	 * roomWs.getBedding()); roomBean.setCantMax(cuarto.getNumCuartos()); //
	 * roomBean.setCantidad(cuarto.getNumCuartos());
	 * 
	 * roomBean.setAvailStatus(RoomStateEnum.toEnumHd(detail.getAvailable().
	 * getStatus()));
	 * 
	 * roomType.getRooms().add(roomBean);
	 * 
	 * }
	 * 
	 * // creo el plan de comida RegimenBean regimen = new RegimenBean();
	 * regimen.setPrecioNeto(detail.getRoomsCount() > 0 ? detail.getTotal() /
	 * detail.getRoomsCount() : detail.getTotal());
	 * 
	 * // regimen.setPrecioPublico(detail.getRoomsCount() > 0 ? //
	 * detail.getAgencyPublic().getAgencyPublic()/detail.getRoomsCount():detail.
	 * getAgencyPublic().getAgencyPublic());
	 * 
	 * ResponseOperations.asignaPrecioPublico(regimen, detail, datosGenerales);
	 * 
	 * // regimen.setPrecioPublico(precioNewPublico);
	 * 
	 * // regimen.setCodeAdults(plan.getId()); //
	 * regimen.setDescAdultos(r.getMealplanname()); //
	 * regimen.setCodeChildren(r.getMealplan()); //
	 * regimen.setDescChildren(r.getMealplanname());
	 * regimen.setDescPlanComida(plan.getName());
	 * regimen.setDiasAdultos(PlanComidaEnum.TODOS_DIAS);
	 * regimen.setDiasChildren(PlanComidaEnum.TODOS_DIAS);
	 * regimen.setCodeReg(BasicFunctions.removeTildes(plan.getId()));
	 * regimen.setCodeAdults(detail.getRateKey());
	 * regimen.setCodeChildren(detail.getRateKey());
	 * regimen.setMarketId(plan.getMarketId());
	 * regimen.setContract(plan.getContract());
	 * 
	 * logger.debug(hot.getName() + " " + regimen.getPrecioNeto() + " " +
	 * plan.getAgencyPublic().getAgencyPublic() + " Publico despues de calculo:" +
	 * regimen.getPrecioPublico());
	 * 
	 * if (detail.getCancellationPolicy() != null) { if (9 ==
	 * detail.getCancellationPolicy().getId()) { regimen.setReembolsable(false); }
	 * regimen.setCancelationDesc(detail.getCancellationPolicy().getDescription());
	 * regimen.setCancelationDays(detail.getCancellationPolicy().
	 * getDaysToApplyCancellation()); }
	 * 
	 * if (plan.getPromotions() != null && plan.getPromotions().getPromotion() !=
	 * null) { regimen.setPromoId(plan.getPromotions().getPromotion().getId() + "");
	 * regimen.setDescPromo(plan.getPromotions().getPromotion().getDescription());
	 * regimen.setPrecioSinPromo(plan.getNormal()); }
	 * 
	 * regimen.setIncluded("N"); RegimenBean regSelect =
	 * roomBean.getRegimenSeleccionado(); if (regSelect == null) {
	 * regimen.setIncluded("Y"); roomBean.setRegimenSeleccionado(regimen); } else if
	 * (regSelect.getPrecioPublico() > regimen.getPrecioPublico()) {
	 * regSelect.setIncluded("N"); regimen.setIncluded("Y");
	 * roomBean.setRegimenSeleccionado(regimen);
	 * 
	 * } roomBean.getRegimenes().put(
	 * BasicFunctions.removeTildes(regimen.getDescPlanComida()) + "-" +
	 * regimen.getCodeReg(), regimen);
	 * 
	 * } else { logger.debug("Plan de comida no disponible:" + roomWs.getId() + " "
	 * + roomWs.getName() + " - " + detail.getId() + " " + plan.getName()); } } } }
	 * 
	 * RoomBean roomBeanLast = null;
	 * 
	 * for (RoomTypeBean type : roomMapType.values()) {
	 * 
	 * for (RoomBean roomBean : type.getRooms()) {
	 * 
	 * if (roomBeanLast == null) { roomBean.setCantidad(roomBean.getCantMax());
	 * roomBeanLast = roomBean; } else if (roomBean.getPrecioPublico() <
	 * roomBeanLast.getPrecioPublico()) {
	 * roomBean.setCantidad(roomBean.getCantMax()); roomBeanLast.setCantidad(0);
	 * roomBeanLast = roomBean; } else { roomBean.setCantidad(0); } } roomBeanLast =
	 * null; }
	 * 
	 * return roomMapType; }
	 */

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