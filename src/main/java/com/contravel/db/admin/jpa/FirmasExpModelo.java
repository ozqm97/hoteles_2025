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
@Table(name = "tbl_agencia_firmas_expediente")
public class FirmasExpModelo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final String REGISTRO_AC = "AC";
	public static final String REGISTRO_DEL = "DEL";

	@Id
	@Column(name = "firmas_id")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name = "num_cliente")
	private String numCliente;

	@Column(name = "tipo_tarjeta")
	private String tipoTarjeta;
	
	@Column(name = "num_tarjeta")
	private String numTarjeta;

	@Column(name = "num_ultimos")
	private String numUltimos;
	
	@Column
	private String banco;
	
	@Column 
	private String nombre;
	
	@Column
	private String apellido;
	
	@Column 
	private Date vencimiento;
	
	@Column(name="estatus_firma") 
	private String estatusFirma;
	
	@Column(name="estatus_reg") 
	private String estatusRegistro;
	
	@Column(name="keyf")
	private String key;

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNumCliente() {
		return numCliente;
	}

	public void setNumCliente(String numCliente) {
		this.numCliente = numCliente;
	}

	public String getTipoTarjeta() {
		return tipoTarjeta;
	}

	public void setTipoTarjeta(String tipoTarjeta) {
		this.tipoTarjeta = tipoTarjeta;
	}

	public String getNumTarjeta() {
		return numTarjeta;
	}

	public void setNumTarjeta(String numTarjeta) {
		this.numTarjeta = numTarjeta;
	}
	
	public String getNumUltimos() {
		return numUltimos;
	}

	public void setNumUltimos(String numUltimos) {
		this.numUltimos = numUltimos;
	}

	public String getBanco() {
		return banco;
	}

	public void setBanco(String banco) {
		this.banco = banco;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public Date getVencimiento() {
		return vencimiento;
	}

	public void setEstatusFirma(String estatusFirma) {
		this.estatusFirma = estatusFirma;
	}

	public String getEstatusRegistro() {
		return estatusRegistro;
	}

	public void setEstatusRegistro(String estatusRegistro) {
		this.estatusRegistro = estatusRegistro;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}
	public void setVencimiento(Date vencimiento) {
		this.vencimiento = vencimiento;
	}

	public String getEstatusFirma() {
		return estatusFirma;
	}
}
