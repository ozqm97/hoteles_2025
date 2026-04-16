package com.contravel.managed;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import javax.faces.component.UIComponent;
import javax.faces.component.UIViewRoot;
import javax.faces.component.html.HtmlDataTable;
import javax.faces.context.FacesContext;
import javax.faces.context.PartialViewContext;
import javax.faces.event.ValueChangeEvent;
import javax.servlet.http.HttpSession;

import org.primefaces.component.datatable.DataTable;
import org.primefaces.component.selectonemenu.SelectOneMenu;
import org.primefaces.model.map.DefaultMapModel;
import org.primefaces.model.map.LatLng;
import org.primefaces.model.map.MapModel;
import org.primefaces.model.map.Marker;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.HotelBean;
import com.contravel.data.HotelDetailBean;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.RoomTypeBean;
import com.contravel.data.SearchVo;
import com.contravel.data.app.UsuarioSesion;
import com.contravel.iris.CreditoDaoJdbc;
import com.contravel.iris.VerificaCredito;
import com.contravel.service.dao.hoteldo.SearchRateRulesHotelDoHttp;
import com.contravel.lang.HotelPlataformEnum;

public class DetallesHotel implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private HotelBean hotelSelect;

	private UsuarioSesion usuario;

	private String sessionUsuario;

	private SearchVo search;

	private HotelDetailBean hotelDetail;

	public DetallesHotel() {
		HttpSession session = FacesContextUtils.getSession();
		
		System.out.println(session);
		// FacesContextUtils context = new FacesContextUtils();
		Object usu = session.getAttribute("usuarioSesionForm");
		if (usu != null) {
			usuario = (UsuarioSesion) usu;
		}

		Object hotel = session.getAttribute("hotelSelect");

		if (hotel != null) {
			hotelSelect = (HotelBean) hotel;
			hotelDetail = hotelSelect.getHotelDetail();
		}

		if (session.getAttribute("SearchVo") != null) {
			search = (SearchVo) session.getAttribute("SearchVo");
		}
		// sessionUsuario =
		// "name:Gmt|uuid:222|nombre:gmm|expira:10|usua:Gmt|nombreAg:|referenciaAg:|emailAg:|nombreUser:|apellidoUser:|referenciaUser:|emailUser:|";
	}

	public String seleccionarAction() {
		return "detallesHotel";

	}

	public String regresar() {

		return "regresar-lista";

	}

	public HotelBean getHotelSelect() {
		return hotelSelect;
		// return hotelSelect;
	}

	public HotelDetailBean getHotelDetail() {
		return hotelDetail;
		// return hotelSelect;
	}

	public void setHotelSelect(HotelBean hotelSelect) {
		this.hotelSelect = hotelSelect;
	}

	public void actualizaPrecioAction() {
		hotelSelect.actualizaPrecioTotal();
	}

	public void changeSelect(ValueChangeEvent event) {
		UIComponent comp = event.getComponent();
		String clientId = comp.getClientId(FacesContext.getCurrentInstance());
		String[] IDs = clientId.split(":");
		Integer comboRoom = Integer.parseInt(IDs[2]);

		Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();
		if (roomMap != null) {
			for (RoomTypeBean r : roomMap.values()) {
				List<RoomBean> rooms = r.getRooms();
				for (int j = 0; j < rooms.size(); j++) {
					if (j == comboRoom) {
						rooms.get(j).setCantidad(rooms.get(j).getCantMax());
					} else {
						rooms.get(j).setCantidad(0);
					}
				}
			}

		}
	}

	public void actualizaRegimen(ValueChangeEvent event) {
		RegimenBean regimenSelect = (RegimenBean) event.getNewValue();
		UIComponent comp = event.getComponent();
		String clientId = comp.getClientId(FacesContext.getCurrentInstance());
		String[] IDs = clientId.split(":");
		Integer comboRoom = Integer.parseInt(IDs[2]);
		Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();
		if (roomMap != null) {
			for (RoomTypeBean r : roomMap.values()) {
				List<RoomBean> rooms = r.getRooms();
				for (int j = 0; j < rooms.size(); j++) {
					if (j == comboRoom) {
						rooms.get(j).setRegimenSeleccionado(regimenSelect);
					} else {

						rooms.get(j).setRegimenSeleccionado(rooms.get(j).getRegimenes().values().iterator().next());
					}
				}
			}

			this.actualizaPrecioAction();
		}

	}

	public void actualizaCantidadCuartos(ValueChangeEvent event) {
		// hotelSelect.setPrecioTotal(precioTotal);

		// System.out.println("hola");

//		
//		hotelSelect.setPrecioTotal(precio);
		UIComponent comp = event.getComponent();
		String clientId = comp.getClientId(FacesContext.getCurrentInstance());
		Integer oldValue = (Integer) event.getOldValue();
		Integer newValue = (Integer) event.getNewValue();
		String[] IDs = clientId.split(":");
		Integer tipoCuartoId = Integer.parseInt(IDs[2]);
		Integer comboId = Integer.parseInt(IDs[4]);
		Integer puntero = null;
		Integer punteroTab = null;
//		detallesForm:tableDesc:0:roomDesc:2:cantCuartos

		Map<String, RoomTypeBean> roomMap = hotelSelect.getRoomsType();

		if (roomMap != null) {
			int i = 0;
			for (RoomTypeBean r : roomMap.values()) {

				if (tipoCuartoId == i) {
					Integer maxSelect = r.getCantidadMax();

					List<RoomBean> rooms = r.getRooms();

					for (int j = 0; j < rooms.size(); j++) {
						if (j == comboId) {
							RoomBean roomSelect = r.getRooms().get(j);
							roomSelect.setCantidad(newValue);
							puntero = j;
						} else {
							RoomBean roomSelect = r.getRooms().get(j);
							roomSelect.setCantidad(0);
						}
					}
					int total = getCantidad(r.getRooms());
					int index = 0;

				}
				i++;
			}

			for (RoomTypeBean r : roomMap.values()) {
				Integer maxSelect = r.getCantidadMax();

				List<RoomBean> rooms = r.getRooms();
				Integer punteroVal = 0;
				for (int j = 0; j < rooms.size(); j++) {
					RoomBean roomSelect = r.getRooms().get(j);
					if (roomSelect.getCantidad() > 0) {
						punteroVal = roomSelect.getCantidad();
						roomSelect.setCantidad(0);
						j = rooms.size();
					}
				}
				r.getRooms().get(puntero).setCantidad(punteroVal);
			}
		}
	}

	private int getCantidad(List<RoomBean> rooms) {
		int total = 0;
		for (RoomBean room : rooms) {
			total += room.getCantidad();
		}

		return total;
	}

	public String getGeo() {
		String geo = hotelDetail.getLatitude() + "," + hotelDetail.getLongitude();
		// return "21.12099273025827000000, -86.75518691539764000000";
		return geo;
	}

	public MapModel getGeoMarker() {
		MapModel simpleModel = new DefaultMapModel();
		LatLng coord1 = new LatLng(hotelDetail.getLatitude(), hotelDetail.getLongitude());
		simpleModel.addOverlay(new Marker(coord1, hotelSelect.getName()));
		return simpleModel;
	}

	public String creaReservacion() {
		// TODO agregar cuando se termina la sesion

		HttpSession session = FacesContextUtils.getSession();
		if (hotelSelect != null) {

			SearchRateRulesHotelDoHttp rules = new SearchRateRulesHotelDoHttp();

			if (hotelSelect.getGlobalizerType() == HotelPlataformEnum.TYPE_BD) { //
				// valida las tarifas antes del Book
				int count = 1;
				for (RoomTypeBean type : hotelSelect.getListTypeRoom()) {

					for (RoomBean room : type.getRoomsSelected()) {
						rules.searchChangeRate(search, hotelSelect, room, count++);
					}
				}

				// valida el credito disponible
				CreditoDaoJdbc creditoDao = null;
				if (session.getAttribute("creditoDao") == null) {
					creditoDao = new CreditoDaoJdbc();
					session.setAttribute("creditoDao", creditoDao);
				} else {
					creditoDao = (CreditoDaoJdbc) session.getAttribute("creditoDao");
				}
				VerificaCredito credito = creditoDao.verificarCredito(usuario.getUsuario(), usuario.getPassword(),
						hotelSelect.getPrecioTotalMx());
				session.setAttribute("credito", credito);

				session.setAttribute("hotelSelect", hotelSelect);

				// return "send-validar";
				return "send-huesped";

			}

		}
		return "";
	}

	public String getSessionUsuario() {
		return sessionUsuario;
	}

	public void setSessionUsuario(String usuarioSesion) {
		this.sessionUsuario = usuarioSesion;
	}

	public List<String> getImagesHotel() {
		return null;
	}

	public SearchVo getSearch() {
		return search;
	}

	public void setSearch(SearchVo search) {
		this.search = search;
	}

}
