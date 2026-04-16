package com.contravel.db.daos;

public class HBusquedasVo {

	private int id;
	private String cveHotel;
	private String nombre;
	private String direccion;
	private String ciudad;
	private String plataforma;
	
	
	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getCveHotel() {
		return cveHotel;
	}


	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}


	public String getNombre() {
		return nombre;
	}


	public void setNombre(String nombre) {
		this.nombre = nombre;
	}


	public String getDireccion() {
		return direccion;
	}


	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}


	public String getCiudad() {
		return ciudad;
	}


	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}


	public String getPlataforma() {
		return plataforma;
	}


	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}


	public String toString(){
		StringBuffer buf = new StringBuffer();
		buf.append(" "+id);
		buf.append(" "+cveHotel);
		buf.append(" "+nombre);
		buf.append(" "+direccion);
		buf.append(" "+plataforma);
		
		return buf.toString();
	}
}
