package com.contravel.db.daos;

import java.util.Date;

public class TblPaisesContravelVo {

	
	private Integer paisId;
	private String cve;
	private String descripcion ;
	private Date fechaCarga ;

	public Integer getPaisId() {
		return paisId;
	}

	public void setPaisId(Integer paisId) {
		this.paisId = paisId;
	}

	public String getCve() {
		return cve;
	}

	public void setCve(String cve) {
		this.cve = cve;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Date getFechaCarga() {
		return fechaCarga;
	}

	public void setFechaCarga(Date fechaCarga) {
		this.fechaCarga = fechaCarga;
	}


	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+paisId);
		buf.append(" "+cve);
		buf.append(" "+descripcion);
		buf.append(" "+fechaCarga);
		return buf.toString();
	}
}
