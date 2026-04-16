package com.contravel.data;

import java.io.Serializable;

public class HotelCuratosTipos implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String tipoCuarto;
	private String descripcion;
	public String getTipoCuarto() {
		return tipoCuarto;
	}
	public void setTipoCuarto(String tipoCuarto) {
		this.tipoCuarto = tipoCuarto;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

}
