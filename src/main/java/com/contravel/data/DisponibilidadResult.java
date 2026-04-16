package com.contravel.data;

import java.io.Serializable;
import java.util.List;

import com.contravel.data.hotel.avail.HotelAvail;
import com.contravel.data.hotel.avail.InfoPlat;

public class DisponibilidadResult implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<HotelAvail> hotel;
	private int estatus;
	private InfoPlat info;

	
	public int getEstatus() {
		return estatus;
	}
	public void setEstatus(int estatus) {
		this.estatus = estatus;
	}
	public List<HotelAvail> getHotel() {
		return hotel;
	}
	public void setHotel(List<HotelAvail> hotel) {
		this.hotel = hotel;
	}
	public InfoPlat getInfo() {
		return info;
	}
	public void setInfo(InfoPlat info) {
		this.info = info;
	}
	@Override
	public String toString() {
		return "DisponibilidadResult [hotel=" + hotel + ", estatus=" + estatus + ", info=" + info + "]";
	}
	
	

}
