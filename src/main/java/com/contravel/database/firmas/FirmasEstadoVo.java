package com.contravel.database.firmas;

public class FirmasEstadoVo {

	private Integer idEstado;
	private String cvePais;
	private String cveEstado;
	private String nombre;
	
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
	public Integer getIdEstado() {
		return idEstado;
	}
	public void setIdEstado(Integer idEstado) {
		this.idEstado = idEstado;
	}
	public String getCveEstado() {
		return cveEstado;
	}
	public void setCveEstado(String cveEstado) {
		this.cveEstado = cveEstado;
	}
	
}
