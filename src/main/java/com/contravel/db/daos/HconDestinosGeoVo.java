package com.contravel.db.daos;

import java.util.Date;

public class HconDestinosGeoVo {

	private Integer idDestinoGeo;
	private Integer catPaisId;
	private String nombre;
	private String usuario;
	private String pais;
	private String estatus;
	private String latitud;
	private String longitud;
	private Date fchRegistro;
	
	public int getIdDestinoGeo() {
		return idDestinoGeo;
	}
	public void setIdDestinoGeo(Integer idDestinoGeo) {
		this.idDestinoGeo = idDestinoGeo;
	}
	public int getCatPaisId() {
		return catPaisId;
	}
	public void setCatPaisId(Integer catPaisId) {
		this.catPaisId = catPaisId;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getPais() {
		return pais;
	}
	public void setPais(String pais) {
		this.pais = pais;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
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
	public Date getFchRegistro() {
		return fchRegistro;
	}
	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}
	
}

