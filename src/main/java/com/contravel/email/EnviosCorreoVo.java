package com.contravel.email;


import java.sql.Timestamp;

public class EnviosCorreoVo {
	private Long m_cveEnvio;
	private int m_tipoEnvio;
	private String m_correoDestino;
	private String m_cveReservacion;
	private String m_parametrosEnvio;
	private boolean m_enviado;
	private Timestamp m_fchEnvioMail;
	private Timestamp m_fchSolicitudEnvio;
	private int m_reintentos;
	
	public void setCveEnvio(Long cveEnvio) {
		this.m_cveEnvio = cveEnvio;
	}
	public Long getCveEnvio() {
		return m_cveEnvio;
	}
	
	public void setTipoEnvio(int tipoEnvio) {
		this.m_tipoEnvio = tipoEnvio;
	}
	public int getTipoEnvio() {
		return m_tipoEnvio;
	}
	
	public void setCveReservacion(String cveReservacion) {
		this.m_cveReservacion = cveReservacion;
	}
	public String getCveReservacion() {
		return m_cveReservacion;
	}
	
	public void setParametrosEnvio(String parametrosEnvio) {
		this.m_parametrosEnvio = parametrosEnvio;
	}
	public String getParametrosEnvio() {
		return m_parametrosEnvio;
	}
	
	public void setEnviado(boolean enviado) {
		this.m_enviado = enviado;
	}
	public boolean getEnviado() {
		return m_enviado;
	}
	
	public void setFchEnvioMail(Timestamp fchEnvioMail) {
		this.m_fchEnvioMail = fchEnvioMail;
	}
	public Timestamp getFchEnvioMail() {
		return m_fchEnvioMail;
	}
	
	public void setFchSolicitudEnvio(Timestamp fchSolicitudEnvio) {
		this.m_fchSolicitudEnvio = fchSolicitudEnvio;
	}
	public Timestamp getFchSolicitudEnvio() {
		return m_fchSolicitudEnvio;
	}
	
	public void setReintentos(int reintentos) {
		this.m_reintentos = reintentos;
	}
	public int getReintentos() {
		return m_reintentos;
	}
	public void setCorreoDestino(String correoDestino) {
		this.m_correoDestino = correoDestino;
	}
	public String getCorreoDestino() {
		return m_correoDestino;
	}
}
