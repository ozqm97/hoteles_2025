package com.contravel.database.logic;

import java.util.Date;

public class HtsPagosCancelVo {

	private Integer idCancel;
	private String plataforma;
	private Integer platHotel;
	private String referencia;
	private String referenciaPago;
	private String refCliente;
	private Integer ejecutado;
	private Integer reintentos;
	private Date fchEjecucion;
	private Double precioTotal;
	
	public HtsPagosCancelVo(){
		
	}
	
	public HtsPagosCancelVo(String plataforma, Integer platHotel, String referencia, String referenciaPago,
			String refCliente, Double precioTotal) {
		super();
		this.plataforma = plataforma;
		this.platHotel = platHotel;
		this.referencia = referencia;
		this.referenciaPago = referenciaPago;
		this.refCliente = refCliente;
		this.precioTotal = precioTotal;
	}
	public Integer getIdCancel() {
		return idCancel;
	}
	public void setIdCancel(Integer idCancel) {
		this.idCancel = idCancel;
	}
	public String getReferencia() {
		return referencia;
	}
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
	public String getRefCliente() {
		return refCliente;
	}
	public void setRefCliente(String refCliente) {
		this.refCliente = refCliente;
	}
	public Integer getEjecutado() {
		return ejecutado;
	}
	public void setEjecutado(Integer ejecutado) {
		this.ejecutado = ejecutado;
	}
	public Integer getReintentos() {
		return reintentos;
	}
	public void setReintentos(Integer reintentos) {
		this.reintentos = reintentos;
	}
	public Date getFchEjecucion() {
		return fchEjecucion;
	}
	public void setFchEjecucion(Date fchEjecucion) {
		this.fchEjecucion = fchEjecucion;
	}
	public String getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}
	public Integer getPlatHotel() {
		return platHotel;
	}
	public void setPlatHotel(Integer platHotel) {
		this.platHotel = platHotel;
	}
	public String getReferenciaPago() {
		return referenciaPago;
	}
	public void setReferenciaPago(String referenciaPago) {
		this.referenciaPago = referenciaPago;
	}
	public Double getPrecioTotal() {
		return precioTotal;
	}

	public void setPrecioTotal(Double precioTotal) {
		this.precioTotal = precioTotal;
	}

	@Override
	public String toString() {
		return "HtsPagosCancelVo [idCancel=" + idCancel + ", plataforma=" + plataforma + ", platHotel=" + platHotel
				+ ", referencia=" + referencia + ", referenciaPago=" + referenciaPago + ", refCliente=" + refCliente
				+ ", ejecutado=" + ejecutado + ", reintentos=" + reintentos + ", fchEjecucion=" + fchEjecucion + "]";
	}
	
	
	
	
}
