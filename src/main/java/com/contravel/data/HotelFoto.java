package com.contravel.data;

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
	private String roomCode;
	
	private int num;	
	private String numTotal;
	
	public HotelFoto(){
		
	}
	
	public HotelFoto(String name, String url){
		this.titulo = name;
		this.imagePath = url;
	}
	public String getTitulo() {
		return titulo;
	}
	public void setTitulo(String name) {
		this.titulo = name;
	}
	public String getImagePath() {
		return imagePath;
	}
	public void setImagePath(String url) {
		this.imagePath = url;
	}
	public int getNum() {
		return num;
	}
	public void setNum(int num) {
		this.num = num;
	}
	public String getNumTotal() {
		return numTotal;
	}
	public void setNumTotal(String numTotal) {
		this.numTotal = numTotal;
	}
	public String getCveHotel() {
		return cveHotel;
	}
	public void setCveHotel(String code) {
		this.cveHotel = code;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public Integer getCvePlat() {
		return cvePlat;
	}

	public void setCvePlat(Integer cvePlat) {
		this.cvePlat = cvePlat;
	}

	public String getIdGrupoHotel() {
		return idGrupoHotel;
	}

	public void setIdGrupoHotel(String idGrupoHotel) {
		this.idGrupoHotel = idGrupoHotel;
	}

	public String getImageCode() {
		return imageCode;
	}

	public void setImageCode(String imageCode) {
		this.imageCode = imageCode;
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

	public Integer getPrincipal() {
		return principal;
	}

	public void setPrincipal(Integer principal) {
		this.principal = principal;
	}

	public String getRoomCode() {
		return roomCode;
	}

	public void setRoomCode(String roomCode) {
		this.roomCode = roomCode;
	}
}
