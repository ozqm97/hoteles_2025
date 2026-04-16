package com.contravel.managed;

import java.io.IOException;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.annotation.PostConstruct;
import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedProperty;
import javax.faces.context.FacesContext;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang.SerializationUtils;
import org.apache.log4j.Logger;
import org.primefaces.event.SlideEndEvent;
import org.primefaces.event.map.OverlaySelectEvent;
import org.primefaces.model.map.Circle;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

import com.contravel.service.BusquedaService;
import com.contravel.service.RateService;
import com.contravel.service.bono.BonoPDF;
import com.contravel.service.dao.hbeds.CheckRateHotelBedsDao;
import com.contravel.service.dao.hbeds.HotelDetailHotelBedsDao;
import com.contravel.service.dao.hbeds.SearchAvailabilityHotelBeds;
import com.contravel.service.dao.hoteldo.SearchHotelDetailHotelDo;
import com.contravel.service.dao.hoteldo.SearchQuoteRateHotelDoHttp;
import com.contravel.service.dao.restel.HotelDetailRestelDao;
import com.contravel.service.dao.restel.SearchAvailabilityRestelDao;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.common.utils.GenericResponse;
import com.contravel.data.CuartoVo;
import com.contravel.data.HotelBean;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.data.hotel.avail.GeoLocation;
import com.contravel.data.hotel.avail.HotelAvailExt;
import com.contravel.data.hotel.avail.HotelMatch;
import com.contravel.data.hotel.avail.RegimenAvail;
import com.contravel.data.hotel.avail.RoomAvail;
import com.contravel.db.daos.PromocionesDao;
import com.contravel.db.daos.PromocionesVo;
import com.contravel.interfaces.BookingReserva;
import com.contravel.database.logic.HTSCategoriasVo;
import com.contravel.lang.Chronometer;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.ComparadorDistanciaAsc;
import com.contravel.utils.ComparadorDistanciaDesc;
import com.contravel.utils.ComparadorNombreHotelAsc;
import com.contravel.utils.ComparadorNombreHotelDesc;
import com.contravel.utils.ComparadorPrecioHotelAsc;
import com.contravel.utils.ComparadorPrecioHotelDesc;
import com.contravel.utils.ComparadorPrecioHotelNumPlatDesc;
import com.contravel.utils.SpringApplicationContext;

public class RespuestaHoteles implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3626821545616612055L;

	public static final Logger logger = Logger.getLogger(RespuestaHoteles.class);

	@ManagedProperty("#{datosManaged}")
	private DatosGeneralesManaged datosManaged;

	private UsuarioSesion beanUser;

	private List<HotelMatch> hoteles;

	private List<HotelMatch> hotelesFiltro;

	@ManagedProperty("#{busquedaHotel}")
	private BusquedaHotel busqueda;

	public BusquedaService busquedaService;

	public String idHotel;

	private HotelAvailExt hotelSelect;

	private HotelMatch hotelMatchSelect;

	private double precioMin;

	private double precioMax;

	private double precioMaxSelect;

	private double precioMinSelect;

	private double distanciaMin;

	private double distanciaMax;

	private double distanciaMaxSelect;

	private double distanciaMinSelect;

	private Map<String, String> categoriasMapa;

	private Map<String, String> regimenMapa;

	private Map<String, String> opinionesMapa;

	private List<String> selectedNombres;

	private Map<String, String> nombresMapa;

	private String categoriaSelect;

	private String regimenSelect;

	private String opinionSelect;

	private Map<String, Integer> ordenMapa;

	private int ordenSelect;

	private int selectIdRow;

	private Map<String, Integer> filtroGlobalizador;

	private Integer globalizadorSelect = 0;

	private SearchVo search;

	// private DestinoInfoWs destino;

	// datos para el mapa//
	private String centerMap;

	private MapModel advancedModel;

	private Marker marker;

	private Map<String, HTSCategoriasVo> categorias;

	// fin de datos mapa//

	public RespuestaHoteles() {
		logger.debug("Iniciando Respuesta Hoteles");
		categoriaSelect = "0";
		regimenSelect = "0";
		opinionSelect = "0";
		// ordenSelect = 1;
		// Object obj = context.getObjectContext("hotelesList");
		// hoteles = (List<HotelBean>)obj;
		// hoteles = busqueda.getHoteles();
		HttpSession session = FacesContextUtils.getSession();
		if (session.getAttribute("SearchVo") != null) {
			search = (SearchVo) session.getAttribute("SearchVo");
			// destino = (DestinoInfoWs)session.getAttribute("DestinoInfo");
		}

		ordenMapa = new LinkedHashMap<String, Integer>();
		ordenMapa.put("Búsqueda Alfabetica y por precio", 0);
		ordenMapa.put("Precio (Menor - Mayor)", 1);
		ordenMapa.put("Precio (Mayor - Menor)", 2);
		ordenMapa.put("Nombre (A - Z)", 3);
		ordenMapa.put("Nombre (Z - A)", 4);

		filtroGlobalizador = new LinkedHashMap<String, Integer>();

		filtroGlobalizador.put("Todos los buscadores", 0);
		filtroGlobalizador.put("Solo coincidencias", 1);
		// filtroGlobalizador.put("Solo Transhotel", 3);
		filtroGlobalizador.put("Solo Hoteldo", 2);
		filtroGlobalizador.put("Solo Restel", 4);
		filtroGlobalizador.put("Solo Hotelbeds", 5);

		// showMapa = false;
		categorias = VariablesApp.getCategorias();

		downloadInDirectory();

	}

	@PostConstruct
	public void init() {

		busquedaService = (BusquedaService) SpringApplicationContext.getBean("busquedaService");
	}

	public MapModel getAdvancedModel() {
		return advancedModel;
	}

	public void onMarkerSelect(OverlaySelectEvent event) {
//    	Marker select = (Marker) event.getOverlay();
//    	if(select != null && select.getData() != null){
		if (event.getOverlay() instanceof Marker) {
			marker = (Marker) event.getOverlay();
		}
		// }
	}

	public void verRadioBusqueda() {
		if (advancedModel != null) {

			if (radioBusqueda) {
				if (advancedModel.getCircles() != null) {
					advancedModel.getCircles().clear();
				}
				double latDestino = search.getLatitude();
				double lonDestino = search.getLongitude();

				LatLng coord = new LatLng(latDestino, lonDestino);

				Circle circle1 = new Circle(coord, busqueda.getRadioDistance() * 1000);
				circle1.setStrokeColor("#d93c3c");
				circle1.setFillColor("#d93c3c");

				circle1.setFillOpacity(0);
				advancedModel.addOverlay(circle1);
			} else {
				if (advancedModel.getCircles() != null) {
					advancedModel.getCircles().clear();
				}
			}
		}
	}

	public boolean radioBusqueda;

	public boolean isRadioBusqueda() {
		return radioBusqueda;
	}

	public void setRadioBusqueda(boolean radioBusqueda) {
		this.radioBusqueda = radioBusqueda;
	}

	public Marker getMarker() {
		return marker;
	}

	public String getCenterMap() {
//    	double lat = (36.879466 + 36.883707 + 36.879703 + 36.885233) / 4;
//    	double lon = (30.667648 + 30.689216 + 30.706707 + 30.702323) / 4;

		return centerMap;
	}

	public void onChangeDestination() {
		// datosManaged.setShowMapa(true);
	}

	public void showMapaAction() {
		if (datosManaged.isShowMapa()) {
			datosManaged.setShowMapa(false);
		} else {
			datosManaged.setShowMapa(true);
			generaModelMapa();
		}
//    	if(showMapa){
//    		showMapa = false;
//    	}else{
//    		showMapa = true;
//    		generaModelMapa();
//    	}
	}

	public void generaModelMapa() {
		if (hotelesFiltro != null) {
			advancedModel = new DefaultMapModel();
			double latDestino = search.getLatitude();
			double lonDestino = search.getLongitude();

			LatLng coord = new LatLng(latDestino, lonDestino);
			advancedModel.addOverlay(new Marker(coord, search.getDestino(), null, "image/marker_pin_blue.png"));

			for (HotelMatch hotel : hotelesFiltro) {

				HotelAvailExt h = hotel.getHoteles().get(0);
				GeoLocation detail = h.getUbicacionGeo();

				// if(i++ < 6)
				if (detail != null) {

					if (detail.getLatitude() != 0.0 && detail.getLongitude() != 0.0) {
						LatLng coord1 = new LatLng(detail.getLatitude(), detail.getLongitude());
						Marker marcador = new Marker(coord1, h.getNombre(), hotel);
						advancedModel.addOverlay(marcador);

						if (this.marker != null) {
							HotelMatch match = (HotelMatch) marker.getData();
							if (match.getHotelBean().getHotelId().equals(hotel.getHotelBean().getHotelId())
									&& match.getHotelBean().getPlataforma() == hotel.getHotelBean().getPlataforma()) {
								this.marker = marcador;
							}
						}

					}

				}

			}

			double lat = 0;
			double lon = 0;

			if (advancedModel.getMarkers() != null && !advancedModel.getMarkers().isEmpty()) {

				for (Marker marker : advancedModel.getMarkers()) {
					lat += marker.getLatlng().getLat();
					lon += marker.getLatlng().getLng();
				}

				lat = lat / advancedModel.getMarkers().size();
				lon = lon / advancedModel.getMarkers().size();

				centerMap = lat + "," + lon;
			}
		}
		// marker = null;
	}

	public void changePage() {
//		DataGrid dataTable = (DataGrid) FacesContext.getCurrentInstance().getViewRoot().findComponent("formHoteles:listaHoteles");
//		int page = dataTable.getPage();
//		dataTable.setFirst(0);
//		 page = dataTable.getPage();
		// System.out.println();
	}

	public int getCurrentPage() {
		HttpSession session = FacesContextUtils.getSession();
		Integer page = 0;
		if (session.getAttribute("currentPage") != null) {
			page = (Integer) session.getAttribute("currentPage");
		}

		return page;
	}

	public String seleccionarAction() {

		//AGREGAR ENVIO A PANTALLA DE INICIO CUANDO SE TERMINE LA SESION
		boolean encontrado = false;
		HttpSession session = FacesContextUtils.getSession();
		HotelMatch hotelMatch = null;
		int count = -1;

		if (hoteles != null) {
			for (HotelMatch hotelM : hoteles) {
				count = -1;
				for (HotelAvailExt hotel : hotelM.getHoteles()) {
					count++;
					if (hotel.getHotelId().equals(idHotel)) {
						hotelSelect = hotel;
						hotelMatch = hotelM;
						encontrado = true;
						break;
					}
				}
				if (encontrado) {
					break;
				}
			}

		}

		try {
			HotelBean hotel = null;
			search.setIdHotel(hotelSelect.getHotelId());
			HotelDetailBean hotelDetail = hotelSelect.getHotelDetail();
			search.setSearchFiles(null); // limpia la lista de archivos

			if (HotelPlataformEnum.TYPE_BD == hotelSelect.getPlataforma()) {

				SearchHotelDetailHotelDo detail = new SearchHotelDetailHotelDo();
				SearchQuoteRateHotelDoHttp searchRate = new SearchQuoteRateHotelDoHttp();
				
				if (hotelDetail == null) {
					hotelDetail = detail.obtenHotel(getIdHotel(), search.getIpCliente());
					hotelSelect.setHotelDetail(hotelDetail);
				}
				
				 hotel = searchRate.searchAvailability(search, hotelSelect);
				 hotel.setHotelDetail(hotelDetail);
			} else if (HotelPlataformEnum.TYPE_RS == hotelSelect.getPlataforma()) {

				SearchAvailabilityRestelDao searchRs = busquedaService.getRsWsDao();
				HotelDetailRestelDao detail = new HotelDetailRestelDao();

				if (hotelDetail == null) {
					hotelDetail = detail.getDetails(getIdHotel(), search.getDestinoName());
					hotelSelect.setHotelDetail(hotelDetail);
				}

				SearchVo search2 = new SearchVo(search);

				String alerta = null;

				if (hotelSelect.isReordenaChilds()) {
					for (CuartoVo cuarto : search2.getCuartos()) {
						if (cuarto.getListaEdades() != null) {
							Integer[] edades = cuarto.getListaEdades();
							for (int i = 0; i < edades.length; i++) {
								if (edades[i] > hotelSelect.getMaxchildage()) {
									edades[i] = 0;
									cuarto.setAdultos(cuarto.getAdultos() + 1);
									cuarto.setChild(cuarto.getChild() - 1);
									alerta = "Se han actualizado los pasajeros y tarifas.";
								}
							}
						}
					}
				}

				List<HotelBean> hoteles = searchRs.search(search2);
				hotel = hoteles.get(0);
				hotel.setMsgAlerta(alerta);
				hotel.setHotelDetail(hotelDetail);

			}
			if (HotelPlataformEnum.TYPE_HB == hotelSelect.getPlataforma()) {
				SearchAvailabilityHotelBeds searchHb = busquedaService.getHbWsDao();
				HotelDetailHotelBedsDao detail = new HotelDetailHotelBedsDao();
				List<HotelBean> hoteles = searchHb.search(search);
				if (hoteles != null && !hoteles.isEmpty()) {
					hotel = hoteles.get(0);

					if (hotelDetail == null) {
						hotelDetail = detail.getDetails(hotelSelect, search);
						hotelSelect.setHotelDetail(hotelDetail);
						if (hotelDetail == null) {
							hotel.setDescripcion(hotelSelect.getDescripcionHotel());
							hotel.setImageURL(hotelSelect.getImageURL());
						}
					}
					if (hotelSelect.getDescripcionHotel() == null
							|| hotelSelect.getDescripcionHotel().trim().isEmpty()) {

						if (hotelDetail != null) {
							hotelSelect.setDescripcionHotel(hotelDetail.getDescripcion());
							hotelSelect.setImageURL(hotelDetail.getImage());
						}
					}

					hotel.setHotelDetail(hotelDetail);

					CheckRateHotelBedsDao rateDao = new CheckRateHotelBedsDao();

					GenericResponse resp = rateDao.searchChangeRate(search, hotel, true);
					if (resp.getCodeError() != 200) {

						hotel.setMsgAlerta(resp.getMessage());
					}
				} else {
					FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falló al obtener el hotel",
							"Intente nuevamente");
					FacesContext.getCurrentInstance().addMessage(null, message);
					return "";
				}
			}

			// codigo para obtener servicios de otro proveedor en caso de que no este la
			// informacion en uno
			if (hotel.getIdHotelTripAdv() == null || hotel.getIdHotelTripAdv().isEmpty()) {
				if (hotelMatch.getHoteles().size() > 1) {

					for (int i = 0; i < hotelMatch.getHoteles().size(); i++) {
						HotelAvailExt hot = hotelMatch.getHoteles().get(i);
						if (hot.getPlataforma() == HotelPlataformEnum.TYPE_BD) {
							hotel.setIdHotelTripAdv(hot.getHotelId());
						}
					}
				}
			}
			// fin para obtener detalle de los servicios
			session.setAttribute("hotelSelect", hotel);

			// asigna plan de alimentos en caso de haber sido seleccionado

			if (regimenSelect != null && !regimenSelect.isEmpty() && !"0".equals(regimenSelect)) {

				assignRegimen(regimenSelect, hotel);

			}

//			HotelAvail beanCopy = (HotelAvail)SerializationUtils.clone(hotelSelect);
//			System.out.println("ID Hotel:"+hotelSelect.getHotelId());
//			//crea mapa copia
//			Map<String, RoomTypeBean> roomsTypeCopy = new HashMap<String, RoomTypeBean>();
//			Set<String> rooms = beanCopy.getRoomsType().keySet();
//			for(String key:rooms){
//				RoomTypeBean roomType = (RoomTypeBean)SerializationUtils.clone(beanCopy.getRoomsType().get(key));
//				
//				List<RoomBean> listRoom = roomType.getRooms();
//				
//				//crea lista copia
//				List<RoomBean> listCopy = new ArrayList<RoomBean>();
//				
//				for(RoomBean roomBean :listRoom){
//					listCopy.add((RoomBean)SerializationUtils.clone(roomBean));
//				}
//				
//				roomType.setRooms(listCopy);
//				roomsTypeCopy.put(key,roomType);
//				
//			}
//			beanCopy.setRoomsType(roomsTypeCopy);
//			
//			hotelSelect = beanCopy;
//			
//			if(hotelSelect.updateInfo() && hotelSelect.getPlataforma() == GlobalizerTypeEnum.TYPE_BD){
//				
//				SearchQuoteRateHotelDoHttp searchRate = new SearchQuoteRateHotelDoHttp();
//				
//				hotelSelect = searchRate.searchAvailability(search, hotelSelect.getIdHotel(),hotelSelect);
//				
//			}
//			
//			DataGrid dataTable = (DataGrid) FacesContext.getCurrentInstance().getViewRoot().findComponent("formHoteles:listaHoteles");
//			Integer page = dataTable.getPage();
//			
//			session.setAttribute("currentPage", page);
//			session.setAttribute("hotelSelect", hotelSelect);
//			
			if (hotelSelect.getPlataforma() == HotelPlataformEnum.TYPE_RS) {
				return "select-hotelRs";
			} else if (hotelSelect.getPlataforma() == HotelPlataformEnum.TYPE_BD) {
				return "select-hotelHd";
			} else if (hotelSelect.getPlataforma() == HotelPlataformEnum.TYPE_HB) {
				return "select-hotelHb";
			} else if (hotelSelect.getPlataforma() == HotelPlataformEnum.TYPE_TT) {
				return "select-hotelTor";
			} else if (hotelSelect.getPlataforma() == HotelPlataformEnum.TYPE_LCI) {
				return "select-hotel-lci";
			}

		} catch (Exception e) {

			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falló al obtener detalles",
					"Intente nuevamente");
			FacesContext.getCurrentInstance().addMessage(null, message);
			e.printStackTrace();
		}

		return "";

	}

	private void assignRegimen(String regimenSelect2, HotelBean hotel) {

		if (HotelPlataformEnum.TYPE_LCI != hotel.getGlobalizerType()) {
			for (RoomTypeBean roomType : hotel.getRoomsType().values()) {
				for (RoomBean room : roomType.getRooms()) {
					for (RegimenBean regimen : room.getRegimenes().values()) {
						if (regimen.getCodeReg().startsWith(regimenSelect2)) {
							if (regimen != room.getRegimenSeleccionado()) {
								room.setRegimenSeleccionado(regimen);
							}
							break;
						}
					}
				}
			}
			hotel.actualizaPrecioTotal();
		}
	}

	public void opionesSelect() {
		if (!hotelMatchSelect.isShowOpinonItem()) {
			closeTabsItems();
			getDetallesHotel(hotelMatchSelect);
			hotelMatchSelect.setShowOpinonItem(true);
		} else {
			closeTabsItems();
		}
	}

	public void mapaSelect() {

		if (!hotelMatchSelect.isShowMapaItem()) {
			closeTabsItems();
			getDetallesHotel(hotelMatchSelect);
			hotelMatchSelect.setShowMapaItem(true);
		} else {
			closeTabsItems();
		}
	}

	public void fotosSelect() {

		if (!hotelMatchSelect.isShowFotosItem()) {
			closeTabsItems();
			getDetallesHotel(hotelMatchSelect);
			hotelMatchSelect.setShowFotosItem(true);
		} else {
			closeTabsItems();
		}
	}

	public void descripcionSelect() {

		if (!hotelMatchSelect.isShowDescripcionItem()) {
			closeTabsItems();
			getDetallesHotel(hotelMatchSelect);
			hotelMatchSelect.setShowDescripcionItem(true);
		} else {
			closeTabsItems();
		}
	}

	private void getDetallesHotel(HotelMatch hotelMatchSelect) {

		try {

			HotelAvailExt hotelSelect = hotelMatchSelect.getHotelBean();
			HotelAvailExt hotelSelectList = null;

			boolean encontrado = false;
			if (hoteles != null) {
				for (HotelMatch hotelM : hoteles) {
					for (HotelAvailExt hotel : hotelM.getHoteles()) {
						if (hotel.getHotelId().equals(hotelSelect.getHotelId())) {
							hotelSelectList = hotel;
							encontrado = true;
							break;
						}
					}
					if (encontrado) {
						break;
					}
				}
			}

			HotelDetailBean hotelDetail = hotelSelect.getHotelDetail();

			if (HotelPlataformEnum.TYPE_BD == hotelSelect.getPlataforma()) {
				SearchHotelDetailHotelDo detail = new SearchHotelDetailHotelDo();
				if (hotelDetail == null) {
					hotelDetail = detail.obtenHotel(hotelSelect.getHotelId(), search.getIpCliente());
					
					if(hotelDetail != null) {
						hotelSelect.setDescripcionHotel(hotelDetail.getDescripcion());
						hotelSelect.setImageURL(hotelDetail.getImage());
					}
					hotelSelect.setHotelDetail(hotelDetail);
					hotelSelect.setUrlTripAdv("https://www.tripadvisor.com.mx/WidgetEmbed-cdspropertydetail?locationId="
							+ hotelSelect.getHotelId()
							+ "&partnerId=C54CBF672E6144089C8B1A873F183355&lang=es_MX&display=true");
					hotelSelectList.setHotelDetail(hotelDetail);
					hotelSelectList.setUrlTripAdv(hotelSelect.getUrlTripAdv());

					LatLng coord = new LatLng(search.getLatitude(), search.getLongitude());
					hotelDetail.getAdvancedModel()
							.addOverlay(new Marker(coord, search.getDestino(), null, "image/marker_pin_blue.png"));
				}

			} else if (HotelPlataformEnum.TYPE_RS == hotelSelect.getPlataforma()) {

				HotelDetailRestelDao detail = new HotelDetailRestelDao();

				if (hotelDetail == null) {
					hotelDetail = detail.getDetails(hotelSelect.getHotelId(), search.getDestinoName());
					if(hotelDetail != null) {
						hotelSelect.setDescripcionHotel(hotelDetail.getDescripcion());
						hotelSelect.setImageURL(hotelDetail.getImage());
					}
					hotelSelect.setHotelDetail(hotelDetail);
					hotelSelectList.setHotelDetail(hotelDetail);
					// hotelSelectList.setUrlTripAdv(hotelSelect.getUrlTripAdv());
					LatLng coord = new LatLng(search.getLatitude(), search.getLongitude());
					hotelDetail.getAdvancedModel()
							.addOverlay(new Marker(coord, search.getDestino(), null, "image/marker_pin_blue.png"));
				}

			} else if (HotelPlataformEnum.TYPE_HB == hotelSelect.getPlataforma()) {

				HotelDetailHotelBedsDao detail = new HotelDetailHotelBedsDao();

				if (hotelDetail == null) {
					hotelDetail = detail.getDetails(hotelSelect, search);

					if (hotelDetail != null) {
						hotelSelect.setDescripcionHotel(hotelDetail.getDescripcion());
						hotelSelect.setImageURL(hotelDetail.getImage());
					}
					hotelSelect.setHotelDetail(hotelDetail);
					hotelSelect.setUrlTripAdv(
							"https://www.tripadvisor.com/WidgetEmbed-cdspropertydetail?display=true&partnerId=6CA95E2409844D6183003CEFCDDC2BDE&lang=es&locationId="
									+ hotelSelect.getHotelId());

					hotelSelectList.setHotelDetail(hotelDetail);
					hotelSelectList.setUrlTripAdv(hotelSelect.getUrlTripAdv());

					LatLng coord = new LatLng(search.getLatitude(), search.getLongitude());
					hotelDetail.getAdvancedModel()
							.addOverlay(new Marker(coord, search.getDestino(), null, "image/marker_pin_blue.png"));
				}
			}
			// codigo para obtener servicios de otro proveedor en caso de que no este la
			// informacion en uno
			if (hotelSelect.getUrlTripAdv() == null || hotelSelect.getUrlTripAdv().isEmpty()) {
				if (hotelMatchSelect.getHoteles().size() > 1) {

					for (int i = 0; i < hotelMatchSelect.getHoteles().size(); i++) {
						HotelAvailExt hot = hotelMatchSelect.getHoteles().get(i);
						if (hot.getPlataforma() == HotelPlataformEnum.TYPE_BD) {
							hotelSelect.setUrlTripAdv(hot.getUrlTripAdv());
							hotelSelectList.setUrlTripAdv(hotelSelect.getUrlTripAdv());
						} else if (hot.getPlataforma() == HotelPlataformEnum.TYPE_HB) {
							hotelSelect.setUrlTripAdv(hot.getUrlTripAdv());
							hotelSelectList.setUrlTripAdv(hotelSelect.getUrlTripAdv());
						}
					}
				}
			}

		} catch (Exception e) {
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_WARN, "Falló al obtener detalles",
					"Intente nuevamente");
			FacesContext.getCurrentInstance().addMessage(null, message);
			e.printStackTrace();
		}
	}

	private void closeTabsItems() {
		hotelMatchSelect.setShowDescripcionItem(false);
		hotelMatchSelect.setShowFotosItem(false);
		hotelMatchSelect.setShowMapaItem(false);
		hotelMatchSelect.setShowOpinonItem(false);
	}

	public List<HotelMatch> getHoteles() {
		return hotelesFiltro;
	}

//	public void ordenaAction(ActionEvent event){
//		aplicarOrdenamiento();
//	}

	private int ordenValue = 0;

	public void aplicarOrdenamiento() {
		ordenValue = ordenSelect;
		if (ordenValue == 1) {

			Collections.sort(hotelesFiltro, new ComparadorPrecioHotelAsc());
		} else if (ordenValue == 2) {
			Collections.sort(hotelesFiltro, new ComparadorPrecioHotelDesc());
		} else if (ordenValue == 3) {
			Collections.sort(hotelesFiltro, new ComparadorNombreHotelDesc());
		} else if (ordenValue == 4) {
			Collections.sort(hotelesFiltro, new ComparadorNombreHotelAsc());
		} else if (ordenValue == 5) {
			Collections.sort(hotelesFiltro, new ComparadorDistanciaDesc());
		} else if (ordenValue == 6) {
			Collections.sort(hotelesFiltro, new ComparadorDistanciaAsc());
		} else {
			Collections.sort(hotelesFiltro, new ComparadorPrecioHotelNumPlatDesc());
		}
	}

	public void aplicarOrdenamiento(List<HotelMatch> hoteles) {
	}

	public void vistaLista() {
		if (hoteles != null) {
			for (HotelMatch hotelM : hoteles) {
				hotelM.setLista(true);
			}
		}
		if (hotelesFiltro != null) {
			for (HotelMatch hotelM : hotelesFiltro) {
				hotelM.setLista(true);
			}
		}
		datosManaged.setShowMapa(false);
		// showMapa = false;
	}

	public void vistaDetalle() {
		if (hoteles != null) {
			for (HotelMatch hotelM : hoteles) {
				hotelM.setLista(false);
			}
		}

		if (hotelesFiltro != null) {
			for (HotelMatch hotelM : hotelesFiltro) {
				hotelM.setLista(false);
			}
		}
		datosManaged.setShowMapa(false);
		// showMapa = false;
	}

	public void vistaListaItem() {
		if (hotelMatchSelect != null) {
			hotelMatchSelect.setLista(true);
		}
	}

	public void vistaDetalleItem() {
		if (hotelMatchSelect != null) {
			hotelMatchSelect.setLista(false);
		}
	}

	public void aplicarFiltroRegimen() {

		if (!"0".equals(regimenSelect)) {

			Chronometer time = new Chronometer();
			List<HotelMatch> listaFiltro2 = new ArrayList<HotelMatch>(hotelesFiltro);

			logger.debug(beanUser.getUsuario() + "::Filtrando por:" + regimenSelect);

			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				List<HotelAvailExt> hotelesBean2 = new ArrayList<HotelAvailExt>(hotelesBean);
				// HotelAvailExt hEncont = null;
				boolean hotelEncontrado = false;

				hotelesBean.clear();

				for (HotelAvailExt h : hotelesBean2) {

					boolean cuartoEncontrado = false;

//					if(h.getNombre().startsWith("CLASSIC DIAGONAL")){
//						System.out.println("aa");
//					}

					Map<String, List<RoomAvail>> mapaCuartos = h.getMapCuartos();
					h.getCuarto().clear();

					for (String key : mapaCuartos.keySet()) {

						RoomAvail previousRoom = null;
						boolean regimenEncontrado = false;
						for (RoomAvail room : mapaCuartos.get(key)) {

							// si previamente encontro un cuarto con una habitacion mas barata
//							if(regimenEncontrado && previousRoom!= null && room.getRegimenSelect().getPrecioPublico() < previousRoom.getRegimenSelect().getPrecioPublico()){
//								continue;
//							}

							for (RegimenAvail reg : room.getPlanAlimentos()) {

								// si previamente encontro el regimen con un regimen ma barato
								if (regimenEncontrado && previousRoom != null && previousRoom.getRegimenSelect()
										.getPrecioPublico() < reg.getPrecioPublico()) {
									continue;
								}

								if (regimenSelect.equals(reg.getClave())) {
									room.getRegimenSelect().setIncluido(false);
									reg.setIncluido(true);
									room.setRegimenSelect(reg);
									regimenEncontrado = true;
									hotelEncontrado = true;
									cuartoEncontrado = true;
									previousRoom = room;
									// para recalcular el precio
									h.setPrecioTotal(0.0);

									break;
								}
							}
//							if(regimenEncontrado){
//								continue;
//							}
						}

						if (regimenEncontrado) {
							h.getCuarto().add(previousRoom);
						}
					}

					if (cuartoEncontrado) {
						hotelesBean.add(h);
					}

					// GlobalizerTypeEnum type = h.getPlataforma();
					// if(GlobalizerTypeEnum.TYPE_BD == type){
					// encontrado = true;
					// hEncont = h;
					// break;
					// }
				}
				if (!hotelEncontrado) {
					hotelesFiltro.remove(hotel);
				}
			}
			logger.debug(beanUser.getUsuario() + "::Tiempo Ejecucion filtroRegimen:" + time.getTimeInMillis() / 1000.0
					+ " - Resultados:" + hotelesFiltro.size());
		}

	}

	public void aplicarFiltros() {
		Chronometer time = new Chronometer();
		hotelesFiltro = new ArrayList<HotelMatch>();
		if (hoteles != null) {
			selectedNombres = new ArrayList<String>();

			// comento este texto para
//			if(precioMinSelect <= precioMin && precioMaxSelect >= precioMax){
//				for(HotelMatch hotel: hoteles ){
//					
//					try {
//						if(hotel.getHoteles().size() > 1){
//							HotelMatch hMatch = (HotelMatch)SerializationUtils.clone(hotel);
//							
//							List<HotelAvail> listBean = new ArrayList<HotelAvail>();
//							for(HotelAvail bean:hotel.getHoteles()){
//								listBean.add((HotelAvail)SerializationUtils.clone(bean));
//							}
//							hMatch.setHoteles(listBean);
//							hotelesFiltro.add(hMatch);
//						}else{
//							hotelesFiltro.add(hotel);
//						}
//					} catch (Exception e) {
//						// TODO Auto-generated catch block
//						e.printStackTrace();
//					}
//				}
//			}else{
//			
//				for(HotelMatch hotel: hoteles ){
//					boolean cumpleRango = false;
//					for(Double precio: hotel.getPrecios() ){
//						if(precio >= precioMinSelect && precio <= precioMaxSelect){
//							cumpleRango = true;
//						}
//						
//					}
//					if(cumpleRango){
//						hotelesFiltro.add(hotel);
//					}
//				}
//			}

			for (HotelMatch hotel : hoteles) {
				boolean cumpleRango = false;
				for (Double precio : hotel.getPrecios()) {
					if (precio >= precioMinSelect && precio <= precioMaxSelect) {
						cumpleRango = true;
					}
				}
				boolean cumpleDist = false;
				// para el caso de tortravel hoteles que no tengan distancia
				if (hotel.getDistancias().isEmpty()) {
					cumpleDist = true;
				} else {

					for (Double distancia : hotel.getDistancias()) {
						if (distancia >= distanciaMinSelect && distancia <= distanciaMaxSelect) {
							cumpleDist = true;
						}
					}
				}
				if (cumpleRango && cumpleDist) {
					// if(true){//TODO pruebas LCI, quitar para prod
					try {
						// se clona para no modificar los valores que se cambien en la pantalla de
						// seleccion de habitacion

						// Nuevo, clonar tambien afecta en el filtro plataforma, asi no se modifica la
						// lista principal
						// if(hotel.getHoteles().size() > 1){
						HotelMatch hMatch = (HotelMatch) SerializationUtils.clone(hotel);

						List<HotelAvailExt> listBean = new ArrayList<HotelAvailExt>();
						for (HotelAvailExt bean : hotel.getHoteles()) {
							listBean.add((HotelAvailExt) SerializationUtils.clone(bean));
						}
						hMatch.setHoteles(listBean);
						hotelesFiltro.add(hMatch);
//						}else{
//							hotelesFiltro.add(hotel);
//						}

					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}

			aplicaFiltroPlataforma();
			aplicarFiltroRegimen();

			List<HotelMatch> listaFiltro2 = new ArrayList<HotelMatch>(hotelesFiltro);

//			if(categoriaSelect > 0){
//				for(HotelMatch hotel: listaFiltro2){
//					int categoria = hotel.getHotelBean().getCategoriNum();
//					if(categoria != categoriaSelect){
//						hotelesFiltro.remove(hotel);
//					}
//				}
//			}
//			if(categoriaSelect < 0){
//				for(HotelMatch hotel: listaFiltro2){
//					int categoria = hotel.getHotelBean().getCategoriNum();
//					if(categoria != categoriaSelect){
//						hotelesFiltro.remove(hotel);
//					}
//				}
//			}

			if (!categoriaSelect.equals("0")) {
				logger.debug(beanUser.getUsuario() + "::Filtrando por:" + categoriaSelect);
				for (HotelMatch hotel : listaFiltro2) {
					String categoria = hotel.getHotelBean().getCategoriaDesc();
					if (!categoriaSelect.equals(categoria)) {
						hotelesFiltro.remove(hotel);
					}
				}
			}

			if (!opinionSelect.equals("0")) {
				logger.debug(beanUser.getUsuario() + "::Filtrando por opinion:" + opinionSelect);
				for (HotelMatch hotel : listaFiltro2) {
					String opinion = hotel.getHotelBean().getRatingTripAdvisor() + "";
					if (!opinionSelect.equals(opinion)) {
						hotelesFiltro.remove(hotel);
					}
				}
			}

		}

		aplicarOrdenamiento();
		if (datosManaged.isShowMapa()) {
			generaModelMapa();
		}
		// return hotelesFiltro;
		logger.debug(beanUser.getUsuario() + "::Tiempo Ejecucion filtros:" + time.getTimeInMillis() / 1000.0
				+ " - Resultados:" + hotelesFiltro.size());
	}

	public void aplicaFiltroPlataforma() {

		List<HotelMatch> listaFiltro2 = new ArrayList<HotelMatch>(hotelesFiltro);
		if (globalizadorSelect == 0) {
			// ordenSelect = 0;
		} else if (globalizadorSelect == 1) {
			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				if (hotelesBean.size() == 1) {
					hotelesFiltro.remove(hotel);
				}
			}
		} else if (globalizadorSelect == 2) {
			boolean encontrado = false;
			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				HotelAvailExt hEncont = null;
				for (HotelAvailExt h : hotelesBean) {
					HotelPlataformEnum type = h.getPlataforma();
					if (HotelPlataformEnum.TYPE_BD == type) {
						encontrado = true;
						hEncont = h;
						break;
					}
				}
				if (!encontrado) {
					hotelesFiltro.remove(hotel);
				} else {
					//Modificar en caso de agregar mas globalizadores
					if (hotelesBean.size() > 1) {

						hotelesBean.clear();
						hotelesBean.add(hEncont);
					}
				}
				encontrado = false;
			}

		} else if (globalizadorSelect == 3) {
			boolean encontrado = false;
			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				for (HotelAvailExt h : hotelesBean) {
					HotelPlataformEnum type = h.getPlataforma();
					if (HotelPlataformEnum.TYPE_TH == type) {
						encontrado = true;
						break;
					}
				}
				if (!encontrado) {
					hotelesFiltro.remove(hotel);
				} else {
					// TODO Modificar en caso de agregar mas globalizadores
					if (hotelesBean.size() > 1) {
						hotelesFiltro.get(hotelesFiltro.indexOf(hotel)).getHoteles().remove(1);
					}
				}

				encontrado = false;
			}
		} else if (globalizadorSelect == 4) {
			boolean encontrado = false;
			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				HotelAvailExt hEncont = null;
				for (HotelAvailExt h : hotelesBean) {
					HotelPlataformEnum type = h.getPlataforma();
					if (HotelPlataformEnum.TYPE_RS == type) {
						encontrado = true;
						hEncont = h;
						break;
					}
				}
				if (!encontrado) {
					hotelesFiltro.remove(hotel);
				} else {
					// TODO Modificar en caso de agregar mas globalizadores
					if (hotelesBean.size() > 1) {

						hotelesBean.clear();
						hotelesBean.add(hEncont);
					}
				}

				encontrado = false;
			}
		} else if (globalizadorSelect == 5) {
			boolean encontrado = false;
			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				HotelAvailExt hEncont = null;
				for (HotelAvailExt h : hotelesBean) {
					HotelPlataformEnum type = h.getPlataforma();
					if (HotelPlataformEnum.TYPE_HB == type) {
						encontrado = true;
						hEncont = h;
						break;
					}
				}
				if (!encontrado) {
					hotelesFiltro.remove(hotel);
				} else {
					//Modificar en caso de agregar mas globalizadores
					if (hotelesBean.size() > 1) {

						hotelesBean.clear();
						hotelesBean.add(hEncont);
					}
				}

				encontrado = false;
			}
		} else if (globalizadorSelect == 6) {
			boolean encontrado = false;
			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				HotelAvailExt hEncont = null;
				for (HotelAvailExt h : hotelesBean) {
					HotelPlataformEnum type = h.getPlataforma();
					if (HotelPlataformEnum.TYPE_TT == type) {
						encontrado = true;
						hEncont = h;
						break;
					}
				}
				if (!encontrado) {
					hotelesFiltro.remove(hotel);
				} else {
					// TODO Modificar en caso de agregar mas globalizadores
					if (hotelesBean.size() > 1) {

						hotelesBean.clear();
						hotelesBean.add(hEncont);
					}
				}

				encontrado = false;
			}
		} else if (globalizadorSelect == 7) {
			boolean encontrado = false;
			for (HotelMatch hotel : listaFiltro2) {
				List<HotelAvailExt> hotelesBean = hotel.getHoteles();
				HotelAvailExt hEncont = null;
				for (HotelAvailExt h : hotelesBean) {
					HotelPlataformEnum type = h.getPlataforma();
					if (HotelPlataformEnum.TYPE_LCI == type) {
						encontrado = true;
						hEncont = h;
						break;
					}
				}
				if (!encontrado) {
					hotelesFiltro.remove(hotel);
				} else {
					// TODO Modificar en caso de agregar mas globalizadores
					if (hotelesBean.size() > 1) {

						hotelesBean.clear();
						hotelesBean.add(hEncont);
					}
				}

				encontrado = false;
			}
		}

		if (hotelesFiltro.isEmpty()) {
			// globalizadorSelect = 0;
			setGlobalizadorSelect(0);
			FacesMessage message = new FacesMessage(FacesMessage.SEVERITY_INFO, "No hay coincidencias para el filtro",
					"");
			FacesContext.getCurrentInstance().addMessage(null, message);

		}
		// System.out.println();
	}

	public void eventToggleAll() {
		hotelesFiltro = new ArrayList<HotelMatch>();
		if (hoteles != null) {
			if (selectedNombres.size() == nombresMapa.size()) {
				hotelesFiltro.addAll(hoteles);
			} else {
				aplicarFiltros();
			}
		}
	}

	public void aplicarFiltroNombre() {
		hotelesFiltro = new ArrayList<HotelMatch>();
		if (hoteles != null) {

			// prioridad para el filtro de nombre hoteles
			if (selectedNombres.size() == nombresMapa.size()) {
				hotelesFiltro.addAll(hoteles);
			} else if (selectedNombres.size() > 0) {
				precioMinSelect = precioMin;
				precioMaxSelect = precioMax;
				distanciaMaxSelect = distanciaMax;
				distanciaMinSelect = distanciaMin;
				categoriaSelect = "0";
				opinionSelect = "0";
				for (String idHotel : selectedNombres) {
					for (HotelMatch hotel : hoteles) {
						if (hotel.getHotelBean().getHotelId().equals(idHotel)) {
							hotelesFiltro.add(hotel);
							continue;
						}
					}
				}
				if (datosManaged.isShowMapa()) {
					generaModelMapa();
				}
			} else {
				aplicarFiltros();
			}
		}
	}

	public void setHoteles(List<HotelMatch> hoteles) {

		// TODO agregar cuando se termina la sesion

		Chronometer timeCarga = new Chronometer();

		this.hoteles = hoteles;

		// System.out.println("Inicializando lista de hoteles");

		// aplicarOrdenamiento(this.hoteles);

		// Categoria Filtro
		if (categoriasMapa == null) {
			categoriasMapa = new TreeMap<String, String>();
			regimenMapa = new TreeMap<String, String>();
			if (hoteles != null) {
				for (HotelMatch hotelM : hoteles) {
					// hotelM.refreshRulesPromo(); // se aplican las reglas antes de este punto
					String name = hotelM.getHotelBean().getCategoriaDesc();
					// Integer num = hotelM.getHotelBean().getCategoriNum();
					String idCategoria = hotelM.getHotelBean().getCategoriaDesc();
					if (name != null) {
						categoriasMapa.put(name, idCategoria);
					}

					for (HotelAvailExt avail : hotelM.getHoteles()) {
						for (String key : avail.getMapCuartos().keySet()) {
							for (RoomAvail cuarto : avail.getMapCuartos().get(key)) {
								for (RegimenAvail reg : cuarto.getPlanAlimentos()) {

									if (!regimenMapa.containsKey(reg.getDescripcionPlan())) {
										// reg.getClave();
										// reg.getDescripcionPlan();
										regimenMapa.put(reg.getDescripcionPlan(), reg.getClave());
									}
								}
							}
						}
					}

				}
				regimenMapa.put(" Plan de Alimentos", "0");
				categoriasMapa.put(" Todas las categorias", "0");
			}
		}

		if (opinionesMapa == null) {
			opinionesMapa = new TreeMap<String, String>();
			if (hoteles != null) {
				for (HotelMatch hotelM : hoteles) {
					if (hotelM.getHotelBean().getRatingTripAdvisor() != null) {
						String name = "" + hotelM.getHotelBean().getRatingTripAdvisor();
						// Integer num = hotelM.getHotelBean().getCategoriNum();
						String idCategoria = "" + hotelM.getHotelBean().getRatingTripAdvisor();
						if (name != null) {
							opinionesMapa.put(name, idCategoria);
						}
					}
				}
				opinionesMapa.put(" Todas las Opiniones", "0");
			}
		}

		// Datos de filtro precio, y distancia
		if (precioMax == 0.0) {
			Double precio = 0.0;
			Double distancia = 0.0;
			for (HotelMatch hotel : hoteles) {
				if (precio < hotel.getPrecioMax()) {
					precio = hotel.getPrecioMax();
				}

//				if(hotel.getDistanciaMax()>6.0){
//					//System.out.println();
//				}
				if (hotel.getDistanciaMax() != null && distancia < hotel.getDistanciaMax()) {
					distancia = hotel.getDistanciaMax();
				}
			}
			precioMax = Math.ceil(precio);
			// distanciaMax = Math.ceil(distancia);
			distanciaMax = 100;

			HttpSession session = FacesContextUtils.getSession();
			Object max = session.getAttribute("FiltroPrecioMax");

			if (max == null || (max != null && ((Double) max) == 0.0)) {
				precioMaxSelect = Math.ceil(precio);
			} else {
				precioMaxSelect = (Double) max;
			}

			// distanciaMaxSelect = distanciaMax;
			// distanciaMaxSelect = Math.ceil(distancia);
			distanciaMaxSelect = busqueda.getRadioDistance();
		}

		if (precioMin == 0.0) {
			Double precio = 0.0;
			Double distancia = 0.0;
			for (HotelMatch hotel : hoteles) {
				if (precio == 0.0) {
					precio = hotel.getPrecioMin();
				}
				if (precio > hotel.getPrecioMin()) {
					precio = hotel.getPrecioMin();
				}

				if (distancia == 0.0) {
					distancia = hotel.getDistanciaMin();
				}
				if (hotel.getDistanciaMin() != null && distancia > hotel.getDistanciaMin()) {
					distancia = hotel.getDistanciaMin();
				}
			}
			precioMin = Math.floor(precio);
			distanciaMin = Math.floor(distancia);

			HttpSession session = FacesContextUtils.getSession();
			Object min = session.getAttribute("FiltroPrecioMin");
			if (min == null) {
				precioMinSelect = Math.floor(precio);
			} else {
				precioMinSelect = (Double) min;
			}
			distanciaMinSelect = distanciaMin;
		}

		// Datos de filtro de nombres

		if (nombresMapa == null) {
			nombresMapa = new TreeMap<String, String>();
			selectedNombres = new ArrayList<String>();
			if (hoteles != null) {
				for (HotelMatch hotel : hoteles) {
					String name = hotel.getHotelBean().getNombre();
					String idHotel = hotel.getHotelBean().getHotelId();
					nombresMapa.put(name, idHotel);
					// selectedNombres.add(idHotel);
				}
				// nombresMapa.put(" Selecciona", 0);
			}
		}

		aplicarFiltros();
		// ordenarPromocion();
		logger.debug(beanUser.getUsuario() + "::Tiempo carga: " + timeCarga.getTimeInMillis() / 1000.0);
		// hotelesFiltro = hoteles;

	}

	public void ordenarPromocion() {
		List<HotelMatch> listTemp = new ArrayList<>();
		List<HotelMatch> listPre = new ArrayList<>(hoteles);
		List<PromocionesVo> listPromo = new ArrayList<>();

		try {
			listPromo = PromocionesDao.getPromociones();
			for (HotelMatch hotel : hoteles) {
				for (HotelAvailExt hotelavail : hotel.getHoteles()) {
					if (hotelavail.getPlataforma().equals(HotelPlataformEnum.TYPE_HB)) {
						for (PromocionesVo promociones : listPromo) {
							if (promociones.getHb_id().equals(hotelavail.getHotelId())) {
								System.out.println("coincidencia " + "id: " + hotelavail.getHotelId() + " nom: "
										+ hotelavail.getNombre());
								// listTemp.remove(hotel);
								listTemp.add(0, hotel);
							}
						}
					}
				}
			}

			Collections.sort(listTemp, new ComparadorPrecioHotelNumPlatDesc());
			// hoteles = listTemp;
			for (int i = 0; i < listTemp.size(); i++) {
				listPre.remove(hoteles.get(i));
				listPre.add(i, listTemp.get(i));
			}

			hotelesFiltro = listPre;

		} catch (Exception e) {
			System.out.println("Error al obtener promociones");
			e.printStackTrace();
		}

	}

	private Double modificaComisionAgencia;

	public void refreshComisionCliente() {
		if (hoteles != null) {
			for (HotelMatch hotel : hoteles) {
				for (HotelAvailExt hotelAvail : hotel.getHoteles()) {

					Map<String, List<RoomAvail>> mapaCuartos = hotelAvail.getMapCuartos();

					for (String key : mapaCuartos.keySet()) {

						for (RoomAvail room : mapaCuartos.get(key)) {

//						}
//					}
//					
//					for(RoomAvail room:hotelAvail.getCuarto()){

							for (RegimenAvail regimen : room.getPlanAlimentos()) {

								// Double precioNeto = regimen.getPrecioNeto();
								// Double precioPublicoOld = regimen.getPrecioPublico();
								//
								Double precioNetoAgencia = regimen.getPrecioNetoAgencia();

								// Double comisionAgencia = datosManaged.getComisionRestel();
								// if(hotelAvail.getPlataforma() == GlobalizerTypeEnum.TYPE_BD){
								// comisionAgencia = datosManaged.getComisionHoteldo();
								// }else if(hotelAvail.getPlataforma() == GlobalizerTypeEnum.TYPE_HB){
								// comisionAgencia = datosManaged.getComisionHotelbeds();
								// }

								if (hotelAvail.getNombre().indexOf("VILLAS LA LUPITA") >= 0) {
									hotelAvail.getNombre().indexOf("TERRACA");
								}
								Double precioPublicoNew = RateService.addBankCharge(
										RateService.publicRateAgency(precioNetoAgencia, modificaComisionAgencia),
										datosManaged.getCargoServicioElegido());
								regimen.setPrecioPublico(precioPublicoNew);
								// regimen.setPrecioPublico(ResponseOperations.obtienePrecioPublicoDelNeto(precioNeto,
								// precioPublicoOld, comisionAgencia, modificaComisionAgencia));
							}
							// para recalcular el precio publico
							hotelAvail.setPrecioTotal(0.0);
						}
					}
				}
				hotel.refreshRulesPromo();
			}
			// Actualiza hotel en mapa
			if (modificaComisionAgencia != null) {
				logger.debug("Modifica comision de sesion:" + modificaComisionAgencia);
				datosManaged.setComisionHoteldo(modificaComisionAgencia);
				datosManaged.setComisionRestel(modificaComisionAgencia);
				datosManaged.setComisionHotelbeds(modificaComisionAgencia);
				datosManaged.setModificaComisionAgenciaSesion(null);
			}

			aplicarFiltros();
		}
	}

	public void refreshPrecioCargo(String tipo) {

		// Actualiza hotel en mapa
		if (tipo != null) {
			logger.debug(beanUser.getUsuario() + ":Modifica tipo de pago:" + tipo);
			datosManaged.setTipoPago(tipo);
		}

		if (hoteles != null) {
			for (HotelMatch hotel : hoteles) {
				for (HotelAvailExt hotelAvail : hotel.getHoteles()) {

					Map<String, List<RoomAvail>> mapaCuartos = hotelAvail.getMapCuartos();

					for (String key : mapaCuartos.keySet()) {

						for (RoomAvail room : mapaCuartos.get(key)) {

							for (RegimenAvail regimen : room.getPlanAlimentos()) {
								Double precioNetoAgencia = regimen.getPrecioNetoAgencia();

								if (hotelAvail.getNombre().indexOf("VILLAS LA LUPITA") >= 0) {
									hotelAvail.getNombre().indexOf("TERRACA");
								}

								Double precioPublicoNew = RateService.addBankCharge(
										RateService.publicRateAgency(precioNetoAgencia,
												datosManaged.getComisionRestel()),
										datosManaged.getCargoServicioElegido());
								regimen.setPrecioPublico(precioPublicoNew);
							}
							// para recalcular el precio publico
							hotelAvail.setPrecioTotal(0.0);
						}
					}
				}
				hotel.refreshRulesPromo();
			}

			aplicarFiltros();
		}
	}

	public static void main(String[] args) {

	}

	public void onSlideEnd(SlideEndEvent event) {
		// System.out.println(event.getValue()+" "+precioMinSelect+" "+precioMaxSelect);
		aplicarFiltros();
	}

	public void onSlideDistanceEnd(SlideEndEvent event) {
		// System.out.println(event.getValue()+" "+precioMinSelect+" "+precioMaxSelect);

		if (busqueda.getRadioDistance() >= event.getValue()) {
			aplicarFiltros();
		} else {

			busqueda.setRadioDistance(Double.valueOf(event.getValue()).intValue());
			busqueda.actionSearchGeo();
			try {
				FacesContext.getCurrentInstance().getExternalContext().redirect("./resultBusqueda.jsf");

			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}

	public BusquedaHotel getBusqueda() {
		return busqueda;
	}

	public int getNumHoteles() {
		if (hoteles != null) {
			return hoteles.size();
		}
		return 0;
	}

	public void setBusqueda(BusquedaHotel busqueda) {
		this.busqueda = busqueda;
	}

	public SearchVo getSearch() {
		return search;
	}

	public String getIdHotel() {
		return idHotel;
	}

	public void setIdHotel(String idHotel) {
		this.idHotel = idHotel;
	}

	public HotelAvailExt getHotelSelect() {
		return hotelSelect;
	}

	public void setHotelSelect(HotelAvailExt hotelSelect) {
		this.hotelSelect = hotelSelect;
	}

	public double getPrecioMin() {

		return precioMin;
	}

	public void setPrecioMin(double precioMin) {
		this.precioMin = precioMin;
	}

	public double getPrecioMax() {

		return precioMax;
	}

	public void setPrecioMax(double precioMax) {
		this.precioMax = precioMax;
	}

	public double getPrecioMinSelect() {
		return precioMinSelect;
	}

	public void setPrecioMinSelect(double precioMin) {
		HttpSession session = FacesContextUtils.getSession();
		session.setAttribute("FiltroPrecioMin", precioMin);
		this.precioMinSelect = precioMin;
	}

	public double getPrecioMaxSelect() {
		return precioMaxSelect;
	}

	public void setPrecioMaxSelect(double precioMax) {
		HttpSession session = FacesContextUtils.getSession();
		session.setAttribute("FiltroPrecioMax", precioMax);
		this.precioMaxSelect = precioMax;
	}

	public double getDistanciaMin() {

		return distanciaMin;
	}

	public void setDistanciaMin(double distanciaMin) {
		this.distanciaMin = distanciaMin;
	}

	public double getDistanciaMax() {

		return distanciaMax;
	}

	public void setDistanciaMax(double distanciaMax) {
		this.distanciaMax = distanciaMax;
	}

	public double getDistanciaMinSelect() {
		return distanciaMinSelect;
	}

	public void setDistanciaMinSelect(double distanciaMin) {
		HttpSession session = FacesContextUtils.getSession();
		session.setAttribute("FiltroDistanciaMin", distanciaMin);
		this.distanciaMinSelect = distanciaMin;
	}

	public double getDistanciaMaxSelect() {
		return distanciaMaxSelect;
	}

	public void setDistanciaMaxSelect(double distanciaMax) {
		HttpSession session = FacesContextUtils.getSession();
		session.setAttribute("FiltroDistanciaMax", distanciaMax);
		this.distanciaMaxSelect = distanciaMax;
	}
//	
//	public Map<String, String> getDatosSelectEdades() {
//		return datosSelectEdades;
//	}
//	

	public Map<String, String> getCategoriasMapa() {
		return categoriasMapa;
	}

	public void setCategoriasMapa(Map<String, String> categoriasMapa) {
		this.categoriasMapa = categoriasMapa;
	}

	public Map<String, String> getOpinionesMapa() {
		return opinionesMapa;
	}

	public void setOpinionesMapa(Map<String, String> opinionesMapa) {
		this.opinionesMapa = opinionesMapa;
	}

	public Map<String, String> getRegimenMapa() {
		return regimenMapa;
	}

	public void setRegimenMapa(Map<String, String> regimenMapa) {
		this.regimenMapa = regimenMapa;
	}

	public String getCategoriaSelect() {
		return categoriaSelect;
	}

	public void setCategoriaSelect(String categoriaSelect) {
		this.categoriaSelect = categoriaSelect;
	}

	public String getRegimenSelect() {
		return regimenSelect;
	}

	public void setRegimenSelect(String regimenSelect) {
		this.regimenSelect = regimenSelect;
	}

	public String getOpinionSelect() {
		return opinionSelect;
	}

	public void setOpinionSelect(String opinionSelect) {
		this.opinionSelect = opinionSelect;
	}

	public Map<String, String> getNombresMapa() {
		return nombresMapa;
	}

	public Map<String, Integer> getOrdenMapa() {
		return ordenMapa;
	}

	public void setOrdenMapa(Map<String, Integer> ordenMapa) {
		this.ordenMapa = ordenMapa;
	}

	public int getOrdenSelect() {
		return ordenSelect;
	}

	public void setOrdenSelect(int ordenSelect) {
		this.ordenSelect = ordenSelect;
	}

	public int getOrdenValue() {
		return ordenValue;
	}

	public Map<String, Integer> getFiltroGlobalizador() {
		return filtroGlobalizador;
	}

	public void setFiltroGlobalizador(Map<String, Integer> filtroGlobalizador) {
		this.filtroGlobalizador = filtroGlobalizador;
	}

	public Integer getGlobalizadorSelect() {
		return globalizadorSelect;
	}

	public void setGlobalizadorSelect(Integer globalizadorSelect) {
		this.globalizadorSelect = globalizadorSelect;
	}

	public List<String> getSelectedNombres() {
		return selectedNombres;
	}

	public void setSelectedNombres(List<String> selectedNombres) {
		this.selectedNombres = selectedNombres;
	}

//	public DestinoInfoWs getDestino() {
//		return destino;
//	}

	public HotelMatch getHotelMatchSelect() {
		return hotelMatchSelect;
	}

	public void setHotelMatchSelect(HotelMatch hotelMatchSelect) {
		this.hotelMatchSelect = hotelMatchSelect;
	}

	public int getSelectIdRow() {
		return selectIdRow;
	}

	public void setSelectIdRow(int selectIdRow) {
		this.selectIdRow = selectIdRow;
	}

	public DatosGeneralesManaged getDatosManaged() {
		return datosManaged;
	}

	public void setDatosManaged(DatosGeneralesManaged datosManaged) {
		this.datosManaged = datosManaged;
		if (datosManaged != null) {
			modificaComisionAgencia = datosManaged.getComisionRestel();
			beanUser = datosManaged.getFormBeanUser();
		}
	}

	public void downloadInDirectory() {

		try {
//			if(datosManaged.acceso("DESCARGA_FILES_DEBUG")){
//				downloadRestel();
//				downloadHotelbeds();
//				downloadHoteldo();
//			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void downloadRestel() {
		try {

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void downloadHotelbeds() {
		try {

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private void downloadHoteldo() {

	}

	public Double getModificaComisionAgencia() {
		return modificaComisionAgencia;
	}

	public void setModificaComisionAgencia(Double modificaComisionAgencia) {
		this.modificaComisionAgencia = modificaComisionAgencia;
	}
}
