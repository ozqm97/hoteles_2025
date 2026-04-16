package com.contravel.database.logic;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;

import com.contravel.utils.BasicFunctions;

public class HtsPromoHotelVo  extends HotelDetailView implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	
	private long cvePromo;
	private int cvePlataforma;
	private String nombreHotel;
	private String cveHotel;
	private String cvePais;
	private String destino;
	private Date bookIni;
	private Date bookFin;
	private int categoria;
	private Date checkIn;
	private Date checkOut;
	private Date vigencia;
	private String imgHotel;
	private String textoPromo;
	private String porcentaje;
	private String tipoHotel;
	private int idTipoPromo = 99;
	private String estatus;
	private int fila;
	private int ckics;
	private int diasEstancia = 1;
	
	private int diasCheckinPromo = 15;
	
	public long getCvePromo() {
		return cvePromo;
	}
	public void setCvePromo(long cvePromo) {
		this.cvePromo = cvePromo;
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
	public String getDestino() {
		return destino;
	}
	public void setDestino(String destino) {
		this.destino = destino;
	}
	public Date getBookIni() {
		return bookIni;
	}
	public void setBookIni(Date bookIni) {
		this.bookIni = bookIni;
	}
	
	public String getBookIniStr(){
		if(bookIni!=null){
			try {
				return BasicFunctions.dateToString(bookIni, "dd MMM yyyy");
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return "";
	}
	
	public Date getBookFin() {
		return bookFin;
	}
	public void setBookFin(Date bookFin) {
		this.bookFin = bookFin;
	}
	
	public String getBookFinStr(){
		if(bookFin!=null){
			try {
				return BasicFunctions.dateToString(bookFin, "dd MMM yyyy");
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return "";
	}
	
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
	public String getTextoPromo() {
		return textoPromo;
	}
	public void setTextoPromo(String textoPromo) {
		this.textoPromo = textoPromo;
	}
	public String getPorcentaje() {
		return porcentaje;
	}
	public void setPorcentaje(String porcentaje) {
		this.porcentaje = porcentaje;
	}
	public String getTipoHotel() {
		return tipoHotel;
	}
	public void setTipoHotel(String tipoHotel) {
		this.tipoHotel = tipoHotel;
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
	public int getFila() {
		return fila;
	}
	public void setFila(int fila) {
		this.fila = fila;
	}
	public int getDiasCheckinPromo() {
		return diasCheckinPromo;
	}
	public void setDiasCheckinPromo(int diasCheckinPromo) {
		this.diasCheckinPromo = diasCheckinPromo;
	}

	public int getIdTipoPromo() {
		return idTipoPromo;
	}
	public void setIdTipoPromo(int idTipoPromo) {
		this.idTipoPromo = idTipoPromo;
	}
	public int getDiasEstancia() {
		return diasEstancia;
	}
	public void setDiasEstancia(int diasEstancia) {
		this.diasEstancia = diasEstancia;
	}
}
