package com.contravel.data.hotel.avail;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class RoomAvail implements Serializable {

		/**
	 * 
	 */
	
	private static final long serialVersionUID = 1L;
	
	//public static final Logger logger = Logger.getLogger(TipoCuarto.class);

	private String id;
	private String nombre;
	private String descripcion;
	private int numCuartos;
	private String tipo; //A1C2-1,5|
	private List<RegimenAvail> planAlimentos;
	private RegimenAvail regimenSelect;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public int getNumCuartos() {
		return numCuartos;
	}

	public void setNumCuartos(int numCuartos) {
		this.numCuartos = numCuartos;
	}

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public List<RegimenAvail> getPlanAlimentos() {
		if(planAlimentos == null){
			planAlimentos = new ArrayList<RegimenAvail>(); 
		}
		return planAlimentos;
	}

	public void setPlanAlimentos(List<RegimenAvail> planAlimentos) {
		this.planAlimentos = planAlimentos;
	}
	
	@Override
	public String toString() {
		return "RoomDisp [id=" + id + ", nombre=" + nombre + ", descripcion="
				+ descripcion + ", numCuartos=" + numCuartos + ", tipo=" + tipo
				+ ", planAlimentos=" + planAlimentos + "]";
	}
	
	public RegimenAvail getRegimenSelect() {
		return regimenSelect;
	}

	public void setRegimenSelect(RegimenAvail regimenSelect) {
		this.regimenSelect = regimenSelect;
	}
}
