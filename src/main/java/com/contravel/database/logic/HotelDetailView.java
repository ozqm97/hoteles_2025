package com.contravel.database.logic;

import com.contravel.data.HotelDetailBean;

public class HotelDetailView {
	
	private int viewSelect=0;
	
	private HotelDetailBean hotelDetail;
	
	private String urlTripAdv;
	
	private int cvePlataforma;
	
	private String cveHotel;

	public int getViewSelect() {
		return viewSelect;
	}

	public void setViewSelect(int viewSelect) {
		this.viewSelect = viewSelect;
	}

	public HotelDetailBean getHotelDetail() {
		return hotelDetail;
	}

	public void setHotelDetail(HotelDetailBean hotelDetail) {
		this.hotelDetail = hotelDetail;
	}

	public String getUrlTripAdv() {
		return urlTripAdv;
	}

	public void setUrlTripAdv(String urlTripAdv) {
		this.urlTripAdv = urlTripAdv;
	}

	public int getCvePlataforma() {
		return cvePlataforma;
	}

	public void setCvePlataforma(int cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}

	public String getCveHotel() {
		return cveHotel;
	}

	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}

}
