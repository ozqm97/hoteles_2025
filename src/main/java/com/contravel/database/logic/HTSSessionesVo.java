package com.contravel.database.logic;

import java.io.Serializable;
import java.sql.Date;

public class HTSSessionesVo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private long idSession;
	private String usuario;
	private int numCuartos;
	private String paramUsuario;
	private String numAdultos;
	private String numChild;
	private String edadesChild;
	private String operacion;
	private StatusSessionEnum estatus;
	private Date fchRegistro;
	private String paramsDatos;


	public long getIdSession() {
		return idSession;
	}



	public void setIdSession(long idSession) {
		this.idSession = idSession;
	}



	public String getUsuario() {
		return usuario;
	}



	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}



	public int getNumCuartos() {
		return numCuartos;
	}



	public void setNumCuartos(int numCuartos) {
		this.numCuartos = numCuartos;
	}



	public String getParamUsuario() {
		return paramUsuario;
	}



	public void setParamUsuario(String paramUsuario) {
		this.paramUsuario = paramUsuario;
	}



	public String getNumAdultos() {
		return numAdultos;
	}



	public void setNumAdultos(String numAdultos) {
		this.numAdultos = numAdultos;
	}



	public String getNumChild() {
		return numChild;
	}



	public void setNumChild(String numChild) {
		this.numChild = numChild;
	}



	public String getEdadesChild() {
		return edadesChild;
	}



	public void setEdadesChild(String edadesChild) {
		this.edadesChild = edadesChild;
	}



	public String getOperacion() {
		return operacion;
	}



	public void setOperacion(String operacion) {
		this.operacion = operacion;
	}



	public StatusSessionEnum getEstatus() {
		return estatus;
	}



	public void setEstatus(StatusSessionEnum estatus) {
		this.estatus = estatus;
	}



	public Date getFchRegistro() {
		return fchRegistro;
	}



	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}



	public String getParamsDatos() {
		return paramsDatos;
	}



	public void setParamsDatos(String paramsDatos) {
		this.paramsDatos = paramsDatos;
	}



	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+idSession);
		buf.append(" "+usuario);
		buf.append(" "+paramUsuario);
		buf.append(" "+numCuartos);
		buf.append(" "+numAdultos);
		buf.append(" "+numChild);
		buf.append(" "+edadesChild);
		return buf.toString();
	}
}
