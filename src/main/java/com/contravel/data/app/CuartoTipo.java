package com.contravel.data.app;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

import com.contravel.data.RoomBean;

public class CuartoTipo implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String codeHab;
	private String nombre;
	private String rateKey;
	private List<HuespedData> huespedes;
	private RoomBean cuarto;
	private int adultos;
	private int child;
	private String edades;
	
	public String getCodeHab() {
		return codeHab;
	}
	public void setCodeHab(String codeHab) {
		this.codeHab = codeHab;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public List<HuespedData> getHuespedes() {
		if(huespedes == null){
			huespedes = new ArrayList<HuespedData>();
		}
		return huespedes;
	}
	public void setHuespedes(List<HuespedData> huespedes) {
		this.huespedes = huespedes;
	}
	public String getRateKey() {
		return rateKey;
	}
	public void setRateKey(String rateKey) {
		this.rateKey = rateKey;
	}
	public RoomBean getCuarto() {
		return cuarto;
	}
	public void setCuarto(RoomBean cuarto) {
		this.cuarto = cuarto;
	}
	public int getAdultos() {
		return adultos;
	}
	public void setAdultos(int adultos) {
		this.adultos = adultos;
	}
	public int getChild() {
		return child;
	}
	public void setChild(int child) {
		this.child = child;
	}
	public String getEdades() {
		return edades;
	}
	public void setEdades(String edades) {
		this.edades = edades;
	}
}