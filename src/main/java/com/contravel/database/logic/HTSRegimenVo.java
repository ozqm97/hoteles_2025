package com.contravel.database.logic;

import com.contravel.lang.HotelPlataformEnum;

public class HTSRegimenVo {
	private int idRegimen;
	private String cve_regimen;
	private String descripcion;
	private HotelPlataformEnum plataforma;
	private String cve_plataforma;
	private String desc_plataforma;
	
	public int getIdRegimen() {
		return idRegimen;
	}
	public void setIdRegimen(int idRegimen) {
		this.idRegimen = idRegimen;
	}
	public String getCve_regimen() {
		return cve_regimen;
	}
	public void setCve_regimen(String cve_regimen) {
		this.cve_regimen = cve_regimen;
	}
	public String getDescripcion() {
		return descripcion;
	}
	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	public HotelPlataformEnum getPlataforma() {
		return plataforma;
	}
	public void setPlataforma(HotelPlataformEnum plataforma) {
		this.plataforma = plataforma;
	}
	public String getCve_plataforma() {
		return cve_plataforma;
	}
	public void setCve_plataforma(String cve_plataforma) {
		this.cve_plataforma = cve_plataforma;
	}
	public String getDesc_plataforma() {
		return desc_plataforma;
	}
	public void setDesc_plataforma(String desc_plataforma) {
		this.desc_plataforma = desc_plataforma;
	}
	


}
