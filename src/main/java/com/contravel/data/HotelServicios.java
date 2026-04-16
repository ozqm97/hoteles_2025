package com.contravel.data;

import java.io.Serializable;

public class HotelServicios implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String nombre;
	private String id;
	private String idGrupo;
	private String description;
	private boolean tieneCosto;
	private String msgCosto;

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIdGrupo() {
		return idGrupo;
	}

	public void setIdGrupo(String idGrupo) {
		this.idGrupo = idGrupo;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public boolean isTieneCosto() {
		return tieneCosto;
	}

	public void setTieneCosto(boolean tieneCosto) {
		this.tieneCosto = tieneCosto;
	}

	public String getMsgCosto() {
		return msgCosto;
	}

	public void setMsgCosto(String msgCosto) {
		this.msgCosto = msgCosto;
	}

}
