package com.contravel.database.logic;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;

import com.contravel.utils.BasicFunctions;

public class HtsHotelRecommendedVo extends HotelDetailView implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private long id;
	private int cvePlataforma;
	private String nombreHotel;
	private String cveHotel;
	private String cvePais;
	private String paisDesc;
	private String destino;
	private int categoria;
	private Date checkIn;
	private Date checkOut;
	private Date vigencia;
	private String imgHotel;
	private String cadenaHotelera;
	private String tipoProducto;
	private int diasCheckinPromo = 15;
	private int diasEstancia = 1;
	private String estatus;
	private int ckics;
	
	public Date getCheckIn() {
		return checkIn;
	}
	public String getCheckInStr(){
		if(checkIn!=null){
			try {
				return BasicFunctions.dateToString(checkIn, "dd MMM yyyy");
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return "";
	}
	public void setCheckIn(Date checkIn) {
		this.checkIn = checkIn;
	}
	public Date getCheckOut() {
		return checkOut;
	}
	public String getCheckOutStr(){
		if(checkOut!=null){
			try {
				return BasicFunctions.dateToString(checkOut, "dd MMM yyyy");
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return "";
	}
	public void setCheckOut(Date checkOut) {
		this.checkOut = checkOut;
	}
	public Date getVigencia() {
		return vigencia;
	}
	public void setVigencia(Date vigencia) {
		this.vigencia = vigencia;
	}
	public String getImgHotel() {
		return imgHotel;
	}
	public void setImgHotel(String imgHotel) {
		this.imgHotel = imgHotel;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public int getCkics() {
		return ckics;
	}
	public void setCkics(int ckics) {
		this.ckics = ckics;
	}
	public int getCategoria() {
		return categoria;
	}
	public void setCategoria(int categoria) {
		this.categoria = categoria;
	}
	public int getDiasCheckinPromo() {
		return diasCheckinPromo;
	}
	public void setDiasCheckinPromo(int diasCheckinPromo) {
		this.diasCheckinPromo = diasCheckinPromo;
	}
	public int getDiasEstancia() {
		return diasEstancia;
	}
	public void setDiasEstancia(int diasEstancia) {
		this.diasEstancia = diasEstancia;
	}
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	public int getCvePlataforma() {
		return cvePlataforma;
	}
	public void setCvePlataforma(int cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}
	public String getNombreHotel() {
		return nombreHotel;
	}
	public void setNombreHotel(String nombreHotel) {
		this.nombreHotel = nombreHotel;
	}
	public String getCveHotel() {
		return cveHotel;
	}
	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}
	public String getCvePais() {
		return cvePais;
	}
	public void setCvePais(String cvePais) {
		this.cvePais = cvePais;
	}
	public String getPaisDesc() {
		return paisDesc;
	}
	public void setPaisDesc(String paisDesc) {
		this.paisDesc = paisDesc;
	}
	public String getDestino() {
		return destino;
	}
	public void setDestino(String destino) {
		this.destino = destino;
	}
	public String getCadenaHotelera() {
		return cadenaHotelera;
	}
	public void setCadenaHotelera(String cadenaHotelera) {
		this.cadenaHotelera = cadenaHotelera;
	}
	public String getTipoProducto() {
		return tipoProducto;
	}
	public void setTipoProducto(String tipoProducto) {
		this.tipoProducto = tipoProducto;
	}
}
