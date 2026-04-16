package com.contravel.db.daos;

import java.util.Date;

public class HConTempAltaVo {

	private int cveTemporada;
	private Date inicio;
	private Date fin;
	private String descripcion;
	private int dias;
	
	public int getCveTemporada() {
		return cveTemporada;
	}
	public void setCveTemporada(int cveTemporada) {
		this.cveTemporada = cveTemporada;
	}
	public Date getInicio() {
		return inicio;
	}
	public void setInicio(Date inicio) {
		this.inicio = inicio;
	}
	public Date getFin() {
		return fin;
	}
	public void setFin(Date fin) {
		this.fin = fin;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public int getDias() {
		return dias;
	}
	public void setDias(int dias) {
		this.dias = dias;
	}
}
