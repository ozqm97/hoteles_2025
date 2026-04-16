package com.contravel.data.hotel.avail;

import java.io.Serializable;

public class HotelFoto implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String cveHotel;
	private Integer cvePlat;
	private String idGrupoHotel;
	private String imageCode;
	private String titulo;
	private String tipo;
	private Integer order;
	private Integer orderVisual;
	private String imagePath;
	private Integer principal;
	
	public String getCveHotel() {
		return cveHotel;
	}
	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}
	public String getImageCode() {
		return imageCode;
	}
	public void setImageCode(String imageCode) {
		this.imageCode = imageCode;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public Integer getOrder() {
		return order;
	}
	public void setOrder(Integer order) {
		this.order = order;
	}
	public Integer getOrderVisual() {
		return orderVisual;
	}
	public void setOrderVisual(Integer orderVisual) {
		this.orderVisual = orderVisual;
	}
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String imagePath) {
		this.imagePath = imagePath;
	}
	public Integer getCvePlat() {
		return cvePlat;
	}
	public void setCvePlat(Integer cvePlat) {
		this.cvePlat = cvePlat;
	}
	public Integer getPrincipal() {
		return principal;
	}
	public void setPrincipal(Integer principal) {
		this.principal = principal;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	public String getIdGrupoHotel() {
		return idGrupoHotel;
	}
	public void setIdGrupoHotel(String idGrupoHotel) {
		this.idGrupoHotel = idGrupoHotel;
	}
	
	
	
}
