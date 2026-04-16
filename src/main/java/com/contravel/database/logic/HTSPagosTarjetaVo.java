package com.contravel.database.logic;

import java.io.Serializable;
import java.util.Date;

public class HTSPagosTarjetaVo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private Integer pagosId;
	private String ordenId;
	private String cveReservacion;
	private Integer cvePlataforma;
	private String referencia;
	private String plataformaPago;
	private String codigoRespuesta;
	private String respuesta;
	private Date fchRegistro;
	
	public Date getFchRegistro() {
		return fchRegistro;
	}
	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}
	public Integer getPagosId() {
		return pagosId;
	}
	public void setPagosId(Integer pagosId) {
		this.pagosId = pagosId;
	}
	public String getOrdenId() {
		return ordenId;
	}
	public void setOrdenId(String ordenId) {
		this.ordenId = ordenId;
	}
	public String getCveReservacion() {
		return cveReservacion;
	}
	public void setCveReservacion(String cveReservacion) {
		this.cveReservacion = cveReservacion;
	}
	public Integer getCvePlataforma() {
		return cvePlataforma;
	}
	public void setCvePlataforma(Integer cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}
	public String getReferencia() {
		return referencia;
	}
	public void setReferencia(String referencia) {
		this.referencia = referencia;
	}
	public String getPlataformaPago() {
		return plataformaPago;
	}
	public void setPlataformaPago(String plataformaPago) {
		this.plataformaPago = plataformaPago;
	}
	public String getCodigoRespuesta() {
		return codigoRespuesta;
	}
	public void setCodigoRespuesta(String codigoRespuesta) {
		this.codigoRespuesta = codigoRespuesta;
	}
	public String getRespuesta() {
		return respuesta;
	}
	public void setRespuesta(String respuesta) {
		this.respuesta = respuesta;
	}
	
	
}
