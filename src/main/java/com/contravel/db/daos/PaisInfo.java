package com.contravel.db.daos;

import java.io.Serializable;


public class PaisInfo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	// tbl_cat_pais
	private int catPaisId;
	private String cve;
	private String descrip;

	// tbl_pais_pais_plat
	private int paisPaisPlatId;

	// tbl_cat_pais_plat
	private int catPaisPlatId;
	private String cvePlat;
	private String descripPlat;
	private int catPlataformaId;

	@Override
	public String toString() {
		return "PaisInfo [catPaisId=" + catPaisId + ", catPaisPlatId=" + catPaisPlatId + ", catPlataformaId=" + catPlataformaId + ", cve=" + cve + ", cvePlat=" + cvePlat + ", descrip=" + descrip
				+ ", descripPlat=" + descripPlat + ", paisPaisPlatId=" + paisPaisPlatId + "]";
	}
	
	public int getCatPaisId() {
		return catPaisId;
	}
	public void setCatPaisId(int catPaisId) {
		this.catPaisId = catPaisId;
	}
	public String getCve() {
		return cve;
	}
	public void setCve(String cve) {
		this.cve = cve;
	}
	public String getDescrip() {
		return descrip;
	}
	public void setDescrip(String descrip) {
		this.descrip = descrip;
	}
	public int getPaisPaisPlatId() {
		return paisPaisPlatId;
	}
	public void setPaisPaisPlatId(int paisPaisPlatId) {
		this.paisPaisPlatId = paisPaisPlatId;
	}
	public int getCatPaisPlatId() {
		return catPaisPlatId;
	}
	public void setCatPaisPlatId(int catPaisPlatId) {
		this.catPaisPlatId = catPaisPlatId;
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
	public int getCatPlataformaId() {
		return catPlataformaId;
	}
	public void setCatPlataformaId(int catPlataformaId) {
		this.catPlataformaId = catPlataformaId;
	}

}