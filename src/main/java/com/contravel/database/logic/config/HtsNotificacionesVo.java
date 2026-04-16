package com.contravel.database.logic.config;

import java.io.Serializable;
import java.util.Date;

public class HtsNotificacionesVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int idNotificacion;
	private String cveMsg;
	private String destinos;
	private String agencia;
	private String tipoMsg;
	private String mensaje1;
	private String mensaje2;
	private String parametros;
	private int estatus;
	private String estatusDesc;
	private Date vigencia;
	private Date fechaRegistro;
	private Date fechaModificacion;
	
	public int getIdNotificacion() {
		return idNotificacion;
	}
	public void setIdNotificacion(int idNotificacion) {
		this.idNotificacion = idNotificacion;
	}
	public String getCveMsg() {
		return cveMsg;
	}
	public void setCveMsg(String cveMsg) {
		this.cveMsg = cveMsg;
	}
	public String getDestinos() {
		return destinos;
	}
	public void setDestinos(String destinos) {
		this.destinos = destinos;
	}
	public String getTipoMsg() {
		return tipoMsg;
	}
	public void setTipoMsg(String tipoMsg) {
		this.tipoMsg = tipoMsg;
	}
	public String getMensaje1() {
		return mensaje1;
	}
	public void setMensaje1(String mensaje1) {
		this.mensaje1 = mensaje1;
	}
	public String getMensaje2() {
		return mensaje2;
	}
	public void setMensaje2(String mensaje2) {
		this.mensaje2 = mensaje2;
	}
	public String getParametros() {
		return parametros;
	}
	public void setParametros(String parametros) {
		this.parametros = parametros;
	}
	public int getEstatus() {
		return estatus;
	}
	public void setEstatus(int estatus) {
		this.estatus = estatus;
	}
	public String getEstatusDesc() {
		return estatusDesc;
	}
	public void setEstatusDesc(String estatusDesc) {
		this.estatusDesc = estatusDesc;
	}
	public Date getFechaRegistro() {
		return fechaRegistro;
	}
	public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
	public Date getFechaModificacion() {
		return fechaModificacion;
	}
	public void setFechaModificacion(Date fechaModificacion) {
		this.fechaModificacion = fechaModificacion;
	}

	public String getAgencia() {
		return agencia;
	}
	public void setAgencia(String agencia) {
		this.agencia = agencia;
	}
	public Date getVigencia() {
		return vigencia;
	}
	public void setVigencia(Date vigencia) {
		this.vigencia = vigencia;
	}
	@Override
	public String toString() {
		return "HtsNotificacionesVo [idNotificacion=" + idNotificacion + ", cveMsg=" + cveMsg + ", destinos=" + destinos
				+ ", agencia=" + agencia + ", tipoMsg=" + tipoMsg + ", mensaje1=" + mensaje1 + ", mensaje2=" + mensaje2
				+ ", parametros=" + parametros + ", estatus=" + estatus + ", estatusDesc=" + estatusDesc + ", vigencia="
				+ vigencia + ", fechaRegistro=" + fechaRegistro + ", fechaModificacion=" + fechaModificacion + "]";
	}

	
}
