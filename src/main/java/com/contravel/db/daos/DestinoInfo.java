package com.contravel.db.daos;

import java.io.Serializable;

import com.contravel.lang.DestinoTypeEnum;
import com.contravel.lang.HotelPlataformEnum;

public class DestinoInfo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// tbl_cat_ciudad
	private int idDestino;
	
	private String descrip;
	private int catPaisId;

	// tbl_ciudad_ciudad_plat
	private int matchId;

	// tbl_cat_ciudad_plat
	private int destinoPlatId;
	private String cvePlat;
	private String descripPlat;
	private int catPaisPlatId;
	private String paisCve;
	private HotelPlataformEnum catPlataformaId;
	private String catProvinciaCve;
	private String catProvinciaDesc;

	private PaisInfo paisInfo;
	
	private DestinoTypeEnum tipoDestino;

	
	@Override
	public String toString() {
		return "CiudadInfo [catCiudadId=" + idDestino + ", catCiudadPlatId=" + destinoPlatId + ", catPaisId=" + catPaisId + ", catPaisPlatId=" + catPaisPlatId + ", catPlataformaId="
				+ catPlataformaId + ", ciudadCiudadPlatId=" + matchId + ", cve2=" + cvePlat + ", descrip=" + descrip + ", descrip2=" + descripPlat + ", paisCve=" + paisCve
				+ ", paisInfo=" + paisInfo + "]";
	}

	
	public int getIdDestino() {
		return idDestino;
	}

	public void setIdDestino(int catCiudadId) {
		this.idDestino = catCiudadId;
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

	public void setMatchId(int ciudadCiudadPlatId) {
		this.matchId = ciudadCiudadPlatId;
	}

	public int getDestinoPlatId() {
		return destinoPlatId;
	}

	public void setDestinoPlatId(int catCiudadPlatId) {
		this.destinoPlatId = catCiudadPlatId;
	}

	public String getCvePlat() {
		return cvePlat;
	}

	public void setCvePlat(String cve2) {
		this.cvePlat = cve2;
	}

	public String getDescripPlat() {
		return descripPlat;
	}

	public void setDescripPlat(String descrip2) {
		this.descripPlat = descrip2;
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


	public PaisInfo getPaisInfo() {
		return paisInfo;
	}

	public void setPaisInfo(PaisInfo paisInfo) {
		this.paisInfo = paisInfo;
	}


	public DestinoTypeEnum getTipoDestino() {
		return tipoDestino;
	}


	public void setTipoDestino(DestinoTypeEnum tipoDestino) {
		this.tipoDestino = tipoDestino;
	}


	public String getCatProvinciaDesc() {
		return catProvinciaDesc;
	}


	public void setCatProvinciaDesc(String catProvinciaDesc) {
		this.catProvinciaDesc = catProvinciaDesc;
	}
}
