package com.contravel.db.hoteles;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="tbl_destinos")
public class TblDestinos {
	
	@Id
	@Column(name="ID")
	private Integer id;
	@Column
	private String cve;
	@Column
	private String descripcion;
	@Column(name="CVE_PAIS")
	private String cvePais;
	@Column(name="DESC_PAIS")
	private String descPais;
	@Column(name="CVE_PROVINCIA_REGION")
	private String cveProvinciaRegion;
	@Column(name="DESC_PROVINCIA_REGION")
	private String descProvinciaRegion;
	@Column
	private String plataforma;
	@Column
	private Double latitud;
	@Column
	private Double longitud;
//	@Column(name="ID")
//	private Date fchRegistro;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getCve() {
		return cve;
	}

	public void setCve(String cve) {
		this.cve = cve;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public String getCvePais() {
		return cvePais;
	}

	public void setCvePais(String cvePais) {
		this.cvePais = cvePais;
	}

	public String getDescPais() {
		return descPais;
	}

	public void setDescPais(String descPais) {
		this.descPais = descPais;
	}

	public String getCveProvinciaRegion() {
		return cveProvinciaRegion;
	}

	public void setCveProvinciaRegion(String cveProvinciaRegion) {
		this.cveProvinciaRegion = cveProvinciaRegion;
	}

	public String getPlataforma() {
		return plataforma;
	}

	public void setPlataforma(String plataforma) {
		this.plataforma = plataforma;
	}

//	public Date getFchRegistro() {
//		return fchRegistro;
//	}
//
//	public void setFchRegistro(Date fchRegistro) {
//		this.fchRegistro = fchRegistro;
//	}

	public String getDescProvinciaRegion() {
		return descProvinciaRegion;
	}

	public void setDescProvinciaRegion(String descProvinciaRegion) {
		this.descProvinciaRegion = descProvinciaRegion;
	}

	public Double getLatitud() {
		return latitud;
	}

	public void setLatitud(Double latitud) {
		this.latitud = latitud;
	}

	public Double getLongitud() {
		return longitud;
	}

	public void setLongitud(Double longitud) {
		this.longitud = longitud;
	} 
	

}
