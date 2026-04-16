package com.contravel.database.logic;

public class AdmAgenciaVo {

	private int agenciaId;
	private String cveAgencia;
	private String cveRole;
	
	public String getCveAgencia() {
		return cveAgencia;
	}
	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}
	public String getCveRole() {
		return cveRole;
	}
	public void setCveRole(String cveRole) {
		this.cveRole = cveRole;
	}
	
	public int getAgenciaId() {
		return agenciaId;
	}
	public void setAgenciaId(int agenciaId) {
		this.agenciaId = agenciaId;
	}
	@Override
	public String toString() {
		return "AdmAgenciaVo [cveAgencia=" + cveAgencia + ", cveRole=" + cveRole + "]";
	}

}
