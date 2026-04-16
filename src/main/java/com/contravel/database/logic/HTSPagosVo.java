package com.contravel.database.logic;

import java.io.Serializable;
import java.util.Date;

public class HTSPagosVo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer cvePagos;
	private String cveReservacion;
	private int cvePlataforma;
	private String referencia;
	private String tipoPago;
	private String statusPago;
	private String precioFinal;
	private String precioAgencia;
	private String precioCobro;
	private String currency;
	private String confirmo;
	private Date fchOperacion;
	private Date fchRegistro;
	private String params;
	private String tipoMonto;

	public Integer getCvePagos() {
		return cvePagos;
	}

	public void setCvePagos(Integer cvePagos) {
		this.cvePagos = cvePagos;
	}

	public void setCvePlataforma(int cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}

	public String getCveReservacion() {
		return cveReservacion;
	}

	public void setCveReservacion(String cveReservacion) {
		this.cveReservacion = cveReservacion;
	}

	public int getCvePlataforma() {
		return cvePlataforma;
	}

	public String getTipoPago() {
		return tipoPago;
	}

	public void setTipoPago(String tipoPago) {
		this.tipoPago = tipoPago;
	}

	public String getStatusPago() {
		return statusPago;
	}

	public void setStatusPago(String statusPago) {
		this.statusPago = statusPago;
	}

	public String getPrecioFinal() {
		return precioFinal;
	}

	public void setPrecioFinal(String precioFinal) {
		this.precioFinal = precioFinal;
	}

	public String getPrecioCobro() {
		return precioCobro;
	}

	public void setPrecioCobro(String precioCobro) {
		this.precioCobro = precioCobro;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getConfirmo() {
		return confirmo;
	}

	public void setConfirmo(String confirmo) {
		this.confirmo = confirmo;
	}

	public Date getFchOperacion() {
		return fchOperacion;
	}

	public void setFchOperacion(Date fchOperacion) {
		this.fchOperacion = fchOperacion;
	}

	public Date getFchRegistro() {
		return fchRegistro;
	}

	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}

	public String getParams() {
		return params;
	}

	public void setParams(String params) {
		this.params = params;
	}

	public String getReferencia() {
		return referencia;
	}

	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}

	public String getPrecioAgencia() {
		return precioAgencia;
	}

	public void setPrecioAgencia(String precioAgencia) {
		this.precioAgencia = precioAgencia;
	}

	public String getTipoMonto() {
		return tipoMonto;
	}

	public void setTipoMonto(String tipoMonto) {
		this.tipoMonto = tipoMonto;
	}

	public String toString(){

		StringBuffer buf = new StringBuffer();
		buf.append(" "+cveReservacion);
		buf.append(" "+cvePlataforma);
		buf.append(" "+tipoPago);
		buf.append(" "+statusPago);
		buf.append(" "+precioFinal);
		buf.append(" "+precioCobro);
		buf.append(" "+currency);
		buf.append(" "+confirmo);
		buf.append(" "+fchOperacion);
		buf.append(" "+fchRegistro);
		return buf.toString();
	}
}
