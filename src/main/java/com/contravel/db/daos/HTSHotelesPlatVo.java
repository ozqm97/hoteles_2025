package com.contravel.db.daos;

import java.io.Serializable;
import java.util.Date;

import com.contravel.lang.HotelPlataformEnum;

public class HTSHotelesPlatVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String cveHotel;
	private HotelPlataformEnum plataforma;
	private String cveCiudad;
	private String cvePais;
	private String nombre;
	private String cveCategoria;
	private String nomCategoria;
	private String urlImagen;
	private String descripcion;
	private String direccion;
	private Date fchRegistro;
	private Double latitud;
	private Double longitud;
	
	
	public String getCveHotel() {
		return cveHotel;
	}
	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}
	public String getCveCiudad() {
		return cveCiudad;
	}
	public void setCveCiudad(String cveCiudad) {
		this.cveCiudad = cveCiudad;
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
}
