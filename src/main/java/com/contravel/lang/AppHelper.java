package com.contravel.lang;

import com.contravel.utils.CallXMLs;
import com.contravel.service.BusquedaService;
import com.contravel.service.dao.hoteldo.SearchQuoteRateHotelDoHttp;
import com.contravel.service.dao.restel.SearchAvailabilityRestelDao;
import com.contravel.service.wshoteles.SearchAvailRest;

public class AppHelper {

	public void setSearchService(BusquedaService busqueda){
		//BusquedaHotel.busqueda = busqueda;
//		RespuestaHoteles.busquedaService = busqueda;
//		DestinosManaged.busqueda = busqueda;
	}
	
	public void setWordsFilter(String words){
		
		String[] wordsArray = words.split(",");
		//SearchAvailabilityBestDay.keyWords = wordsArray;
		//SearchAvailabilityHotelDo.keyWords = wordsArray;
		SearchAvailabilityRestelDao.keyWords = wordsArray;
		SearchQuoteRateHotelDoHttp.keyWords = wordsArray;
		SearchAvailRest.keyWords = wordsArray;
	}
	
	public void setUseHttps(boolean useHttps){
		CallXMLs.useHttps = useHttps;
	}
}
