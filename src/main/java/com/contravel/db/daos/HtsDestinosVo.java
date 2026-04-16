package com.contravel.db.daos;

import java.io.Serializable;

import com.contravel.lang.DestinoTypeEnum;
import com.contravel.lang.HotelPlataformEnum;

public class HtsDestinosVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int idDestino;
	
	private String descrip;
	private int catPaisId;
	
	private int matchId;

	// tbl_cat_ciudad_plat
	private int destinoPlatId;
	private String cvePlataforma;
	private String descripcionPlat;
	private int catPaisPlatId;
	private String paisCve;
	private HotelPlataformEnum catPlataformaId;
	private String catProvinciaCve;
	private String catProvinciaDesc;
	
	private DestinoTypeEnum tipoDestino;

	
	@Override
	public String toString() {
		return "CiudadInfo [catCiudadId=" + idDestino + ", catCiudadPlatId=" + destinoPlatId + ", catPaisId=" + catPaisId + ", catPaisPlatId=" + catPaisPlatId + ", catPlataformaId="
				+ catPlataformaId + ", ciudadCiudadPlatId=" + matchId + ", cve2=" + cvePlataforma + ", descrip=" + descrip + ", descrip2=" + descripcionPlat + ", paisCve=" + paisCve
				+ "";
	}


	public int getIdDestino() {
		return idDestino;
	}


	public void setIdDestino(int idDestino) {
		this.idDestino = idDestino;
	}


	public String getDescrip() {
		return descrip;
	}


	public void setDescrip(String descrip) {
		this.descrip = descrip;
	}


	public int getCatPaisId() {
		return catPaisId;
	}


	public void setCatPaisId(int catPaisId) {
		this.catPaisId = catPaisId;
	}


	public int getMatchId() {
		return matchId;
	}


	public void setMatchId(int matchId) {
		this.matchId = matchId;
	}


	public int getDestinoPlatId() {
		return destinoPlatId;
	}


	public void setDestinoPlatId(int destinoPlatId) {
		this.destinoPlatId = destinoPlatId;
	}


	public String getCvePlataforma() {
		return cvePlataforma;
	}


	public void setCvePlataforma(String cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}


	public String getDescripcionPlat() {
		return descripcionPlat;
	}


	public void setDescripcionPlat(String descripcionPlat) {
		this.descripcionPlat = descripcionPlat;
	}


	public int getCatPaisPlatId() {
		return catPaisPlatId;
	}


	public void setCatPaisPlatId(int catPaisPlatId) {
		this.catPaisPlatId = catPaisPlatId;
	}


	public String getPaisCve() {
		return paisCve;
	}


	public void setPaisCve(String paisCve) {
		this.paisCve = paisCve;
	}


	public HotelPlataformEnum getCatPlataformaId() {
		return catPlataformaId;
	}


	public void setCatPlataformaId(HotelPlataformEnum catPlataformaId) {
		this.catPlataformaId = catPlataformaId;
	}


	public String getCatProvinciaCve() {
		return catProvinciaCve;
	}


	public void setCatProvinciaCve(String catProvinciaCve) {
		this.catProvinciaCve = catProvinciaCve;
	}


	public String getCatProvinciaDesc() {
		return catProvinciaDesc;
	}


	public void setCatProvinciaDesc(String catProvinciaDesc) {
		this.catProvinciaDesc = catProvinciaDesc;
	}


	public DestinoTypeEnum getTipoDestino() {
		return tipoDestino;
	}


	public void setTipoDestino(DestinoTypeEnum tipoDestino) {
		this.tipoDestino = tipoDestino;
	}

}
