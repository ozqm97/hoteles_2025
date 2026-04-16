package com.contravel.db.daos;

public class CataCiudadPlatVo {

	private String ciudadId;
	private String ciudadCve;
	private String descripcion;
	private String paisId;
	private String paisCve;
	private String regionCve;
	private String plataformaId;
	
	public String getCiudadId() {
		return ciudadId;
	}

	public void setCiudadId(String ciudadId) {
		this.ciudadId = ciudadId;
	}

	public String getCiudadCve() {
		return ciudadCve;
	}

	public void setCiudadCve(String ciudadCve) {
		this.ciudadCve = ciudadCve;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getPaisId() {
		return paisId;
	}

	public void setPaisId(String paisId) {
		this.paisId = paisId;
	}

	public String getPaisCve() {
		return paisCve;
	}

	public void setPaisCve(String paisCve) {
		this.paisCve = paisCve;
	}

	public String getRegionCve() {
		return regionCve;
	}

	public void setRegionCve(String regionCve) {
		this.regionCve = regionCve;
	}

	public String getPlataformaId() {
		return plataformaId;
	}

	public void setPlataformaId(String plataformaId) {
		this.plataformaId = plataformaId;
	}

	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+ciudadId);
		buf.append(" "+ciudadCve);
		buf.append(" "+descripcion);
		buf.append(" "+paisId);
		buf.append(" "+paisCve);
		buf.append(" "+regionCve);
		buf.append(" "+plataformaId);
		return buf.toString();
	}
}
