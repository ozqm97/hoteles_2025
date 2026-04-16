package com.geo.data;

public class DestinoGeo {
	
	private String nombre;
	private String nombreLugar;
	private String pais;
	private String cvePais;
	private String adminName;
	
	private double latitud;
	private double longitud;
	
	private String plataforma;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getNombreLugar() {
		return nombreLugar;
	}

	public void setNombreLugar(String nombreLugar) {
		this.nombreLugar = nombreLugar;
	}

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	public double getLatitud() {
		return latitud;
	}

	public void setLatitud(double latitud) {
		this.latitud = latitud;
	}

	public double getLongitud() {
		return longitud;
	}

	public void setLongitud(double longitud) {
		this.longitud = longitud;
	}

	public String getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}

	public String getCvePais() {
		return cvePais;
	}

	public void setCvePais(String cvePais) {
		this.cvePais = cvePais;
	}

	public String getAdminName() {
		return adminName;
	}

	public void setAdminName(String adminName) {
		this.adminName = adminName;
	}

	@Override
	public String toString() {
		return "DestinoGeo [nombre=" + nombre + ", nombreLugar=" + nombreLugar + ", pais=" + pais + ", cvePais="
				+ cvePais + ", adminName=" + adminName + ", latitud=" + latitud + ", longitud=" + longitud
				+ ", plataforma=" + plataforma + "]";
	}
	

}
