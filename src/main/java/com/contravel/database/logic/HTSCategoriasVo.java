package com.contravel.database.logic;

import com.contravel.lang.HotelPlataformEnum;

public class HTSCategoriasVo {
	private int idCategoria;
	private String clave;
	private int numCategoria;
	private String descripcion;
	private HotelPlataformEnum plataforma;
	private String nombre;
	
	public int getIdCategoria() {
		return idCategoria;
	}
	public void setIdCategoria(int idCategoria) {
		this.idCategoria = idCategoria;
	}
	public String getClave() {
		return clave;
	}
	public void setClave(String clave) {
		this.clave = clave;
	}
	public int getNumCategoria() {
		return numCategoria;
	}
	public void setNumCategoria(int numCategoria) {
		this.numCategoria = numCategoria;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public HotelPlataformEnum getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	


}
