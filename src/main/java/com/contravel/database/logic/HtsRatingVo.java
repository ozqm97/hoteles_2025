package com.contravel.database.logic;

import java.io.Serializable;
import java.util.Date;

public class HtsRatingVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int idRating;
	private String cveAgencia;
	private String usuario;
	private String estatus;
	private Integer puntos;
	private Date fchRegistro;
	public int getIdRating() {
		return idRating;
	}
	public void setIdRating(int idRating) {
		this.idRating = idRating;
	}
	public String getCveAgencia() {
		return cveAgencia;
	}
	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}
	public String getUsuario() {
		return usuario;
	}
	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public Integer getPuntos() {
		return puntos;
	}
	public void setPuntos(Integer puntos) {
		this.puntos = puntos;
	}
	public Date getFchRegistro() {
		return fchRegistro;
	}
	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}
	
	
}
