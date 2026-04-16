package com.contravel.db.daos;

import java.io.Serializable;
import java.util.Date;

import com.contravel.lang.HotelPlataformEnum;

public class HconServiciosVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String cveHotel;
	private HotelPlataformEnum plataforma;
	private String idGrupoHotel;
	private String codigoServicio;
	private String codigoGrupo;
	private String nombre;
	private String descripcion;
	private boolean tieneCosto;
	private String tipoServicio;
	private Date fchActualizacion;
	private Double distancia;
	private Double latitud;
	private Double longitud;
	private String descripcionGrupo;
	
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
	public Double getLatitud() {
		return latitud;
	}
	public void setLatitud(Double latitud) {
		this.latitud = latitud;
	}
	public Double getLongitud() {
		return longitud;
	}
	public void setLongitud(Double longitud) {
		this.longitud = longitud;
	}
	public Double getDistancia() {
		return distancia;
	}
	public void setDistancia(Double distancia) {
		this.distancia = distancia;
	}
	public String getDescripcionGrupo() {
		return descripcionGrupo;
	}
	public void setDescripcionGrupo(String descripcionGrupo) {
		this.descripcionGrupo = descripcionGrupo;
	}
	public String getIdGrupoHotel() {
		return idGrupoHotel;
	}
	public void setIdGrupoHotel(String idGrupoHotel) {
		this.idGrupoHotel = idGrupoHotel;
	}
	
	

}
