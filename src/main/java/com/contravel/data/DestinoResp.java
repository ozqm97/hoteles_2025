package com.contravel.data;

import java.io.Serializable;
import java.util.List;

import com.geo.data.DestinoGeo;

public class DestinoResp implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<DestinoGeo> destinos;
	private int estatus;
	
	public List<DestinoGeo> getDestinos() {
		return destinos;
	}
	public void setDestinos(List<DestinoGeo> destinos) {
		this.destinos = destinos;
	}
	public int getEstatus() {
		return estatus;
	}
	public void setEstatus(int estatus) {
		this.estatus = estatus;
	}
	@Override
	public String toString() {
		return "DestinoResp [destinos=" + destinos + ", estatus=" + estatus + "]";
	}

	
}
