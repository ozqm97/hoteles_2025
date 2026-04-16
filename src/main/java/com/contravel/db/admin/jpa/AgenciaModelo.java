package com.contravel.db.admin.jpa;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "tbl_agencias")
public class AgenciaModelo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String ESTATUS_ACTIVA = "ACTIVA";
	public static final String ESTATUS_BAJA = "BAJA";
	
	@Id
	@Column(name = "AGENCIA_ID")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer agenciaId;
	
	@Column(name = "NUM_CLIENTE")
	private String numCliente;
	
	@Column(name = "NOMBRE")
	private String nombreAgencia;
	
	@Column(name = "FCH_INGRESO")
	private Date fchIngreso;
	
	@Column(name = "ESTATUS")
	private String estatus;
	
	@Column(name = "EJECUTIVO_ID")
	private String ejecutivoId;
	
	@Column(name = "FCH_REGISTRO")
	private Date fchRegistro;
	
	@Column(name = "ESQUEMA_ID")
	private String esquemaId;
	
	@Column(name = "GDS")
	private String gds;
	
	public Integer getAgenciaId() {
		return agenciaId;
	}

	public void setAgenciaId(Integer agenciaId) {
		this.agenciaId = agenciaId;
	}

	public String getNumCliente() {
		return numCliente;
	}

	public void setNumCliente(String numCliente) {
		this.numCliente = numCliente;
	}

	public String getNombreAgencia() {
		return nombreAgencia;
	}

	public void setNombreAgencia(String nombreAgencia) {
		this.nombreAgencia = nombreAgencia;
	}

	public Date getFchIngreso() {
		return fchIngreso;
	}

	public void setFchIngreso(Date fchIngreso) {
		this.fchIngreso = fchIngreso;
	}

	public String getEstatus() {
		return estatus;
	}

	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}

	public Date getFchRegistro() {
		return fchRegistro;
	}

	public void setFchRegistro(Date fchRegistro) {
		this.fchRegistro = fchRegistro;
	}

	public String getEsquemaId() {
		return esquemaId;
	}

	public void setEsquemaId(String esquema) {
		this.esquemaId = esquema;
	}

	public String getEjecutivoId() {
		return ejecutivoId;
	}

	public void setEjecutivoId(String ejecutivoId) {
		this.ejecutivoId = ejecutivoId;
	}

	public String getGds() {
		return gds;
	}

	public void setGds(String gds) {
		this.gds = gds;
	}

}
