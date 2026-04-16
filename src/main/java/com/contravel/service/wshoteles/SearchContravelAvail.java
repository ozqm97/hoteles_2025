package com.contravel.service.wshoteles;

import java.util.List;

import com.contravel.data.DisponibilidadResult;
import com.contravel.data.SearchRequest;
import com.contravel.data.SearchVo;
import com.contravel.data.app.ChronoVo;
import com.contravel.data.hotel.avail.HotelAvailExt;

public interface SearchContravelAvail {

	DisponibilidadResult invokeSearch(SearchRequest data, ChronoVo progress);

	List<HotelAvailExt> fillHoteles(DisponibilidadResult result, SearchVo data);

}