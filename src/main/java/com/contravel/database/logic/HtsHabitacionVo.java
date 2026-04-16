package com.contravel.database.logic;

import java.io.Serializable;

public class HtsHabitacionVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int cveHabitacion;
	private String cveReservacion;
	private int cvePlataforma;
	private String nomHabitacion;
	private int cantidad;
	private String regimen;
	private int adultos;
	private int chidren;
	private String observaciones;
	
	public int getCveHabitacion() {
		return cveHabitacion;
	}

	public void setCveHabitacion(int cveHabitacion) {
		this.cveHabitacion = cveHabitacion;
	}

	public String getCveReservacion() {
		return cveReservacion;
	}

	public void setCveReservacion(String cveReservacion) {
		this.cveReservacion = cveReservacion;
	}

	public int getCvePlataforma() {
		return cvePlataforma;
	}

	public void setCvePlataforma(int cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}

	public String getNomHabitacion() {
		return nomHabitacion;
	}

	public void setNomHabitacion(String nomHabitacion) {
		this.nomHabitacion = nomHabitacion;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public String getRegimen() {
		return regimen;
	}

	public void setRegimen(String regimen) {
		this.regimen = regimen;
	}
	
	public int getAdultos() {
		return adultos;
	}

	public void setAdultos(int adultos) {
		this.adultos = adultos;
	}

	public int getChidren() {
		return chidren;
	}

	public void setChidren(int chidren) {
		this.chidren = chidren;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	@Override
	public String toString() {
		return "HtsHabitacionVo [cveHabitacion=" + cveHabitacion + ", cveReservacion=" + cveReservacion
				+ ", cvePlataforma=" + cvePlataforma + ", nomHabitacion=" + nomHabitacion + ", cantidad=" + cantidad
				+ ", regimen=" + regimen + ", adultos=" + adultos + ", chidren=" + chidren + ", observaciones="
				+ observaciones + "]";
	}

	
	
}
