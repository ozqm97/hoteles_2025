package com.contravel.db.daos;

import java.io.Serializable;
import java.util.Date;

import com.contravel.lang.HotelPlataformEnum;


public class TblHotelesPlatVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String cveHotel;
	private HotelPlataformEnum plataforma;
	private String idGrupoHotel;
	private String cveDestino;
	private String cvePais;
	private String nombre;
	private String cveCategoria;
	private String nomCategoria;
	private String urlImagen;
	private String descripcion;
	private String direccion;
	private Date fchRegistro;
	private Integer numHabitaciones;
	private String telefono;
	private String checkInTime;
	private String checkOutTime;
	private String latitud;
	private String longitud;
	
	
	public String getCveHotel() {
		return cveHotel;
	}
	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}
	public String getCveDestino() {
		return cveDestino;
	}
	public void setCveDestino(String cveDestino) {
		this.cveDestino = cveDestino;
	}
	public String getCvePais() {
		return cvePais;
	}
	public void setCvePais(String cvePais) {
		this.cvePais = cvePais;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCveCategoria() {
		return cveCategoria;
	}
	public void setCveCategoria(String cveCategoria) {
		this.cveCategoria = cveCategoria;
	}
	public String getNomCategoria() {
		return nomCategoria;
	}
	public void setNomCategoria(String nomCategoria) {
		this.nomCategoria = nomCategoria;
	}
	public String getUrlImagen() {
		return urlImagen;
	}
	public void setUrlImagen(String urlImagen) {
		this.urlImagen = urlImagen;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public HotelPlataformEnum getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}
	public String getDireccion() {
		return direccion;
	}
	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}
	public Date getFchRegistro() {
		return fchRegistro;
	}
	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}
	public String getLatitud() {
		return latitud;
	}
	public void setLatitud(String latitud) {
		this.latitud = latitud;
	}
	public String getLongitud() {
		return longitud;
	}
	public void setLongitud(String longitud) {
		this.longitud = longitud;
	}
	public Integer getNumHabitaciones() {
		return numHabitaciones;
	}
	public void setNumHabitaciones(Integer numHabitaciones) {
		this.numHabitaciones = numHabitaciones;
	}
	public String getCheckInTime() {
		return checkInTime;
	}
	public void setCheckInTime(String checkInTime) {
		this.checkInTime = checkInTime;
	}
	public String getCheckOutTime() {
		return checkOutTime;
	}
	public void setCheckOutTime(String checkOutTime) {
		this.checkOutTime = checkOutTime;
	}
	public String getIdGrupoHotel() {
		return idGrupoHotel;
	}
	public void setIdGrupoHotel(String idGrupoHotel) {
		this.idGrupoHotel = idGrupoHotel;
	}
	public String getTelefono() {
		return telefono;
	}
	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}
}
