package com.contravel.database.logic;

public class AdmUsuariosVo {

	private String cveUsuario;
	private String cveAgencia;
	private String nomAgencia;
	private String nomUsuario;
	private String cveRole;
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
	
	public String getNomAgencia() {
		return nomAgencia;
	}

	public void setNomAgencia(String nomAgencia) {
		this.nomAgencia = nomAgencia;
	}

	public String getNomUsuario() {
		return nomUsuario;
	}

	public void setNomUsuario(String nomUsuario) {
		this.nomUsuario = nomUsuario;
	}

	public String getCveRole() {
		return cveRole;
	}

	public void setCveRole(String cveRole) {
		this.cveRole = cveRole;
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
		buf.append(" "+nomAgencia);
		buf.append(" "+nomUsuario);
		return buf.toString();
	}
}
