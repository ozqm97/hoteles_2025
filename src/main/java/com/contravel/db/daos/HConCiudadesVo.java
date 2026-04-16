package com.contravel.db.daos;

public class HConCiudadesVo {

	private String cveCiudad;
	private String cvePais;
	private String descripcion;
	
	public String getCveCiudad() {
		return cveCiudad;
	}
	public void setCveCiudad(String cveCiudad) {
		this.cveCiudad = cveCiudad;
	}
	public String getCvePais() {
		return cvePais;
	}
	public void setCvePais(String cvePais) {
		this.cvePais = cvePais;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	
	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+cvePais);
		buf.append(" "+cveCiudad);
		buf.append(" "+descripcion);
		return buf.toString();
	}
}
