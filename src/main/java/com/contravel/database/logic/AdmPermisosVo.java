package com.contravel.database.logic;

import java.io.Serializable;

public class AdmPermisosVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int permisoId;
	private String cvePermiso;
	private String cveRole;
	
	
	public int getPermisoId() {
		return permisoId;
	}
	public void setPermisoId(int permisoId) {
		this.permisoId = permisoId;
	}
	public String getCvePermiso() {
		return cvePermiso;
	}
	public void setCvePermiso(String cvePermiso) {
		this.cvePermiso = cvePermiso;
	}
	public String getCveRole() {
		return cveRole;
	}
	public void setCveRole(String cveRole) {
		this.cveRole = cveRole;
	}
	@Override
	public String toString() {
		return "AdmPermisosVo [permisoId=" + permisoId + ", cvePermiso=" + cvePermiso + ", cveRole=" + cveRole + "]";
	}
	
}
