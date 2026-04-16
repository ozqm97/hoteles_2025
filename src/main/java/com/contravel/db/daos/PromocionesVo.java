package com.contravel.db.daos;

public class PromocionesVo {
	
	private Integer id;
	private String destination;
	private String hb_id;
	private String hotel_name;
	private String h_and_s;
	
	public Integer getId() {
		return id;
	}
	public void setId(Integer id) {
		this.id = id;
	}
	public String getDestination() {
		return destination;
	}
	public void setDestination(String destination) {
		this.destination = destination;
	}
	public String getHb_id() {
		return hb_id;
	}
	public void setHb_id(String hb_id) {
		this.hb_id = hb_id;
	}
	public String getHotel_name() {
		return hotel_name;
	}
	public void setHotel_name(String hotel_name) {
		this.hotel_name = hotel_name;
	}
	public String getH_and_s() {
		return h_and_s;
	}
	public void setH_and_s(String h_and_s) {
		this.h_and_s = h_and_s;
	}
	public String getTripadvisor_rating() {
		return tripadvisor_rating;
	}
	public void setTripadvisor_rating(String tripadvisor_rating) {
		this.tripadvisor_rating = tripadvisor_rating;
	}
	public String getHotels_sellings_points() {
		return hotels_sellings_points;
	}
	public void setHotels_sellings_points(String hotels_sellings_points) {
		this.hotels_sellings_points = hotels_sellings_points;
	}
	private String tripadvisor_rating;
	private String hotels_sellings_points;

}
