package com.contravel.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.contravel.data.DestinoResp;
import com.contravel.data.DisponibilidadResult;
import com.contravel.data.SearchRequest;
import com.contravel.data.SearchVo;
import com.contravel.data.app.ChronoVo;
import com.contravel.data.hotel.avail.HotelAvailExt;
import com.contravel.data.hotel.avail.HotelMatch;
import com.contravel.exceptions.MessageXMLException;
import com.contravel.lang.HotelPlataformEnum;
import com.contravel.service.dao.hbeds.SearchAvailabilityHotelBeds;
import com.contravel.service.dao.restel.SearchAvailabilityRestelDao;
import com.contravel.service.wshoteles.DestinosInterfase;
import com.contravel.service.wshoteles.SearchContravelAvail;
import com.geo.data.DestinoGeo;

@Service
public class BusquedaService {

	@Autowired
	private SearchAvailabilityRestelDao rsWsDao;
	@Autowired
	private SearchAvailabilityHotelBeds hbWsDao;

	@Autowired
	private SearchContravelAvail wsCtvDao;

	@Autowired
	private DestinosInterfase wsHotelDao;

	public static final Logger logger = Logger.getLogger(BusquedaService.class);

	public List<DestinoGeo> searchDestinos(String destino) {

		DestinoResp resp = wsHotelDao.searchDestinos(destino);
		if (resp != null && resp.getDestinos() != null) {
			return resp.getDestinos();
		}
		return null;
	}

	public List<DestinoGeo> searchDestinosLatLong(String latitud, String longitud) {

		DestinoResp resp = wsHotelDao.searchDestinoLatLong(latitud, longitud);
		if (resp != null && resp.getDestinos() != null) {
			return resp.getDestinos();
		}
		return null;
	}

//	public List<HotelMatch> obtenerDisponibilidad(SearchRequest data, ChronoVo progress) throws MessageXMLException{
//		
//		
//		List<HotelAvail> hotelList = wsCtvDao.searchHotels(data,progress);
//		
//		List<HotelMatch> match = comparaHoteles(hotelList);
//		
//		return match;
//	}

	public DisponibilidadResult searchHotels(SearchRequest data, ChronoVo progress) throws MessageXMLException {
		DisponibilidadResult listHoteles = null;
		try {
			listHoteles = wsCtvDao.invokeSearch(data, progress);
		} catch (Exception e) {
			logger.debug(e, e);
			e.printStackTrace();
		}
		return listHoteles;
	}

	public List<HotelMatch> convertHotels(DisponibilidadResult result, SearchVo data) {
		List<HotelAvailExt> hotels = wsCtvDao.fillHoteles(result, data);
		List<HotelMatch> match = comparaHoteles(hotels);
		return match;

	}

	public void setRsWsDao(SearchAvailabilityRestelDao rsWsDao) {
		this.rsWsDao = rsWsDao;
	}

	public SearchAvailabilityRestelDao getRsWsDao() {
		return this.rsWsDao;
	}

	public void setHbWsDao(SearchAvailabilityHotelBeds hbWsDao) {
		this.hbWsDao = hbWsDao;
	}

	public SearchAvailabilityHotelBeds getHbWsDao() {
		return this.hbWsDao;
	}

	private List<HotelMatch> comparaHoteles(List<HotelAvailExt> hotelList) {
		List<HotelMatch> hoteles = new ArrayList<HotelMatch>();

		Map<String, HotelMatch> matchList = new HashMap<String, HotelMatch>();
		// for(List<HotelAvail> listHotel :hotelList){
		int num = 0;
		if (hotelList != null) {
			for (HotelAvailExt hotel : hotelList) {
				if (matchList.containsKey(hotel.getNombreCompare())) {
					boolean existPlat = false;
					num = 0;
					// recorre para ver que sea diferente plataforma
					for (HotelAvailExt h : matchList.get(hotel.getNombreCompare()).getHoteles()) {
						num++;
						if (h.getPlataforma() == hotel.getPlataforma()) {
							existPlat = true;
							break;
						}
					}
					// si existe , es un hotel diferente
					if (existPlat) {
						HotelMatch match = new HotelMatch();
						match.setHotelBean(hotel);
						matchList.put(hotel.getNombreCompare() + " " + num, match);
					} else {
						// primero asigna hoteldo
						if (hotel.getPlataforma() == HotelPlataformEnum.TYPE_BD) {
							matchList.get(hotel.getNombreCompare()).getHoteles().add(0, hotel);
						} else if (hotel.getPlataforma() == HotelPlataformEnum.TYPE_HB) {
							matchList.get(hotel.getNombreCompare()).getHoteles().add(0, hotel);
						} else {
							matchList.get(hotel.getNombreCompare()).setHotelBean(hotel);
						}
					}
				} else {
					HotelMatch match = new HotelMatch();
					match.setHotelBean(hotel);
					matchList.put(hotel.getNombreCompare(), match);
				}
			}
		}
		for (HotelMatch match : matchList.values()) {
			match.refreshRulesPromo();
			hoteles.add(match);
		}

		return hoteles;
	}
}
