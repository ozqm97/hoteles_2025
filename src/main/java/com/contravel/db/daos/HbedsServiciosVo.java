package com.contravel.db.daos;

import java.io.Serializable;
import java.util.Date;

import com.contravel.lang.HotelPlataformEnum;

public class HbedsServiciosVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String cveHotel;
	private HotelPlataformEnum plataforma;
	private String codigoServicio;
	private String codigoGrupo;
	private String nombre;
	private String descripcion;
	private boolean tieneCosto;
	private String tipoServicio;
	private Date fchActualizacion;
	private double distancia;
	private double latitud;
	private double longitud;
	
	public String getCveHotel() {
		return cveHotel;
	}
	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}
	public HotelPlataformEnum getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}
	public String getCodigoServicio() {
		return codigoServicio;
	}
	public void setCodigoServicio(String codigoServicio) {
		this.codigoServicio = codigoServicio;
	}
	public String getCodigoGrupo() {
		return codigoGrupo;
	}
	public void setCodigoGrupo(String codigoGrupo) {
		this.codigoGrupo = codigoGrupo;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public boolean isTieneCosto() {
		return tieneCosto;
	}
	public void setTieneCosto(boolean tieneCosto) {
		this.tieneCosto = tieneCosto;
	}
	public String getTipoServicio() {
		return tipoServicio;
	}
	public void setTipoServicio(String tipoServicio) {
		this.tipoServicio = tipoServicio;
	}
	public Date getFchActualizacion() {
		return fchActualizacion;
	}
	public void setFchActualizacion(Date fchActualizacion) {
		this.fchActualizacion = fchActualizacion;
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
	public double getDistancia() {
		return distancia;
	}
	public void setDistancia(double distancia) {
		this.distancia = distancia;
	}
	
	

}
