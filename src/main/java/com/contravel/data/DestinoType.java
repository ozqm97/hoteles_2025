package com.contravel.data;

import java.util.List;

import com.contravel.db.daos.DestinoInfo;

public class DestinoType {
	private String type;
	private String nombre;
	private String code;
	private  List<DestinoInfo> destinos;
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		this.type = type;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public List<DestinoInfo> getDestinos() {
		return destinos;
	}
	public void setDestinos(List<DestinoInfo> destinos) {
		this.destinos = destinos;
	}

}
