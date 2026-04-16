package com.contravel.database.params;

import java.io.Serializable;
import java.util.Date;

public class ParamAgenciaVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int paramId;
	private String cveAgencia;
	private String comision;
	private int cargoBancarioDecComisiones;
	private Date fchRegistro;
	private Date fchActualizacion;
	
	public ParamAgenciaVo(){
		
	}
	
	public ParamAgenciaVo(String cveAgencia, String comision){
		this.cveAgencia = cveAgencia;
		this.comision = comision;
	}
	
	public int getParamId() {
		return paramId;
	}
	public void setParamId(int paramId) {
		this.paramId = paramId;
	}
	public String getCveAgencia() {
		return cveAgencia;
	}
	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}
	public String getComision() {
		return comision;
	}
	public void setComision(String comision) {
		this.comision = comision;
	}
	public Date getFchRegistro() {
		return fchRegistro;
	}
	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}
	public Date getFchActualizacion() {
		return fchActualizacion;
	}
	public void setFchActualizacion(Date fchActualizacion) {
		this.fchActualizacion = fchActualizacion;
	}

	public int getCargoBancarioDecComisiones() {
		return cargoBancarioDecComisiones;
	}

	public void setCargoBancarioDecComisiones(int cargoBancarioDecComisiones) {
		this.cargoBancarioDecComisiones = cargoBancarioDecComisiones;
	}
	
}
