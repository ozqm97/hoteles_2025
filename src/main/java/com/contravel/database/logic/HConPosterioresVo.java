package com.contravel.database.logic;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;

import com.contravel.utils.BasicFunctions;

public class HConPosterioresVo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private int cvePosteriores;
	private String cveReservacion;
	private int cvePlataforma;
	private String rutaBono;
	//private String fechaLimiteStr;
	private String mensajeCancel;
	private String observaciones;
	private String porcentajeCancel;
	private String timeBefore;
	private String correoAgencia;
	private Date fechaLimite;
	
	public int getCvePosteriores() {
		return cvePosteriores;
	}

	public void setCvePosteriores(int cvePosteriores) {
		this.cvePosteriores = cvePosteriores;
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

	public void setCvePlataforma(int cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}

	public String getRutaBono() {
		return rutaBono;
	}

	public void setRutaBono(String rutaBono) {
		this.rutaBono = rutaBono;
	}

	public String getMensajeCancel() {
		return mensajeCancel;
	}

	public void setMensajeCancel(String mensajeCancel) {
		this.mensajeCancel = mensajeCancel;
	}

	public String getPorcentajeCancel() {
		return porcentajeCancel;
	}

	public void setPorcentajeCancel(String porcentajeCancel) {
		this.porcentajeCancel = porcentajeCancel;
	}

	public String getTimeBefore() {
		return timeBefore;
	}

	public void setTimeBefore(String timeBefore) {
		this.timeBefore = timeBefore;
	}

	public String getCorreoAgencia() {
		return correoAgencia;
	}

	public void setCorreoAgencia(String correoAgencia) {
		this.correoAgencia = correoAgencia;
	}

	public Date getFechaLimite() {
		return fechaLimite;
	}

	public void setFechaLimite(Date fechaLimite) {
		this.fechaLimite = fechaLimite;
	}
	
	public String getFechaLimiteStr(){
		if(fechaLimite!=null){
			try {
				return BasicFunctions.dateToString(fechaLimite, "dd-MMMM-yyyy");
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return "";
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+cvePosteriores);
		buf.append(" "+cveReservacion);
		buf.append(" "+rutaBono);
		buf.append(" "+getFechaLimiteStr());
		buf.append(" "+mensajeCancel);
		buf.append(" "+porcentajeCancel);
		buf.append(" "+correoAgencia);
		return buf.toString();
	}
}
