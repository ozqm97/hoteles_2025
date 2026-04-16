package com.contravel.data;

import java.util.Date;
import java.util.List;

public class AvailityDoResquest {

	private String idHotel;
	private Date checkIn;
	private Date checkOut;
	private String usuario;
	private String Destino;
	private Integer numCuartos;
	private List<CuartoVo> cuartos;

	public String getIdHotel() {
		return idHotel;
	}

	public void setIdHotel(String idHotel) {
		this.idHotel = idHotel;
	}

	public Date getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(Date checkIn) {
		this.checkIn = checkIn;
	}

	public Date getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(Date checkOut) {
		this.checkOut = checkOut;
	}

	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
	}

	
	public String getDestino() {
		return Destino;
	}

	public void setDestino(String destino) {
		Destino = destino;
	}

	public Integer getNumCuartos() {
		return numCuartos;
	}

	public void setNumCuartos(Integer numCuartos) {
		this.numCuartos = numCuartos;
	}

	public List<CuartoVo> getCuartos() {
		return cuartos;
	}

	public void setCuartos(List<CuartoVo> cuartos) {
		this.cuartos = cuartos;
	}

}
