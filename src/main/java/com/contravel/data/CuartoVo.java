package com.contravel.data;

import java.io.Serializable;
import java.util.Arrays;

public class CuartoVo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int adultos = 0;
	private int child = 0;
	private int numCuartos;
	private Integer[] listaEdades = {};
	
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
	public int getNumCuartos() {
		return numCuartos;
	}
	public void setNumCuartos(int numCuartos) {
		this.numCuartos = numCuartos;
	}
	public Integer[] getListaEdades() {
		return listaEdades;
	}
	public void setListaEdades(Integer[] listaEdades) {
		this.listaEdades = listaEdades;
	}
	@Override
	public String toString() {
		return "CuartoVo [adultos=" + adultos + ", child=" + child + ", numCuartos=" + numCuartos + ", listaEdades="
				+ Arrays.toString(listaEdades) + "]";
	}
	
}
