package com.contravel.data;

import java.io.Serializable;
import java.util.Date;
import java.util.List;

public class SearchRequest implements Serializable {


	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String usuario = "";
	private int comisionAgencia = 12;
	private Date checkIn = null;
	private Date checkOut = null;
	private Integer numCuartos = 1;
	private String destino = null;
	private int tipoDestino;
	private String ipCliente = null;
	private double latitude;
	private double longitude;
	private String cvePais;
	private int radio;
	private String nationality;
	private List<CuartoVo> cuartos;
	
	public String getNationality() {
		return nationality;
	}

	public void setNationality(String nationality) {
		this.nationality = nationality;
	}
	
	public String getUsuario() {
		return usuario;
	}

	public void setUsuario(String usuario) {
		this.usuario = usuario;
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

	public Integer getNumCuartos() {
		return numCuartos;
	}

	public void setNumCuartos(Integer numCuartos) {
		this.numCuartos = numCuartos;
	}

	public String getDestino() {
		return destino;
	}

	public void setDestino(String destino) {
		this.destino = destino;
	}

	public String getIpCliente() {
		return ipCliente;
	}

	public void setIpCliente(String ipCliente) {
		this.ipCliente = ipCliente;
	}

	public List<CuartoVo> getCuartos() {
		return cuartos;
	}

	public void setCuartos(List<CuartoVo> cuartos) {
		this.cuartos = cuartos;
	}

	public int getTipoDestino() {
		return tipoDestino;
	}

	public void setTipoDestino(int tipoDestino) {
		this.tipoDestino = tipoDestino;
	}

	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}
	
	public int getRadio() {
		return radio;
	}

	public void setRadio(int radio) {
		this.radio = radio;
	}

	public int getComisionAgencia() {
		return comisionAgencia;
	}

	public void setComisionAgencia(int comisionAgencia) {
		this.comisionAgencia = comisionAgencia;
	}

	public String getCvePais() {
		return cvePais;
	}

	public void setCvePais(String cvePais) {
		this.cvePais = cvePais;
	}

	@Override
	public String toString() {
		return "SearchRequest [usuario=" + usuario + ", comisionAgencia=" + comisionAgencia + ", checkIn=" + checkIn
				+ ", checkOut=" + checkOut + ", numCuartos=" + numCuartos + ", destino=" + destino + ", tipoDestino="
				+ tipoDestino + ", ipCliente=" + ipCliente + ", latitude=" + latitude + ", longitude=" + longitude
				+ ", cvePais=" + cvePais + ", radio=" + radio + ", nationality=" + nationality + ", cuartos=" + cuartos
				+ "]";
	}
	
	

	
}
