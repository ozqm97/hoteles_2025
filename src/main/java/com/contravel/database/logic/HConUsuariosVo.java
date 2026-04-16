package com.contravel.database.logic;

public class HConUsuariosVo {

	private String cveUsuario;
	private String cveAgencia;
	private String codigoAgencia;
	private String nomUsuario;
	private String password;
	private String cveRole;
	private int permisos;
	private int vistoInfImportante;

	public String getCveUsuario() {
		return cveUsuario;
	}

	public void setCveUsuario(String cveUsuario) {
		this.cveUsuario = cveUsuario;
	}

	public String getCveAgencia() {
		return cveAgencia;
	}

	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}

	public String getCodigoAgencia() {
		return codigoAgencia;
	}

	public void setCodigoAgencia(String codigoAgencia) {
		this.codigoAgencia = codigoAgencia;
	}

	public String getNomUsuario() {
		return nomUsuario;
	}

	public void setNomUsuario(String nomUsuario) {
		this.nomUsuario = nomUsuario;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getCveRole() {
		return cveRole;
	}

	public void setCveRole(String cveRole) {
		this.cveRole = cveRole;
	}

	public int getPermisos() {
		return permisos;
	}

	public void setPermisos(int permisos) {
		this.permisos = permisos;
	}

	public int getVistoInfImportante() {
		return vistoInfImportante;
	}

	public void setVistoInfImportante(int vistoInfImportante) {
		this.vistoInfImportante = vistoInfImportante;
	}

	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+cveUsuario);
		buf.append(" "+cveAgencia);
		buf.append(" "+nomUsuario);
		buf.append(" "+password);
		buf.append(" "+permisos);
		return buf.toString();
	}
}
