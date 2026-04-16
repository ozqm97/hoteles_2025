package com.contravel.db.daos;

public class CataPaisesPlatVo {

	private Integer id;
	private String cve;
	private String descripcion;
	private Integer idPlataforma;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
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

	public Integer getIdPlataforma() {
		return idPlataforma;
	}

	public void setIdPlataforma(Integer idPlataforma) {
		this.idPlataforma = idPlataforma;
	}

	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+id);
		buf.append(" "+cve);
		buf.append(" "+descripcion);
		buf.append(" "+idPlataforma);
		return buf.toString();
	}
}
