package com.contravel.interfaces;

import java.util.List;

import com.contravel.data.HotelBean;
import com.contravel.data.SearchVo;

public interface SearchAvailability{

	public abstract List<HotelBean> search(SearchVo search);
}
