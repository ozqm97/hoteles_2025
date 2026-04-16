package com.contravel.database.firmas;

import java.io.Serializable;
import java.text.ParseException;
import java.util.Date;
import com.contravel.utils.BasicFunctions;

public class DconAgenciaVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int agenciaId;
	private String numClienteStr;
	private String numCliente;
	private String nombreAgencia;
	private Date fechaIngreso;
	private Date fechaBaja;
	private String esquema;
	private String estatus;
	private String ejecutivoId;
	private String oldEjecutivoId;
	private double limiteContado;
	private double limiteTC;
	private double fianza;
	private double aportacion;
	private String nombreAgente;
	private String membresia;
	private Date pagoMembresia;
	private Double creditoDisponible;
	private Double monto;
	private String garantia;
	private Date expiraGarantia;
	
	//private GlobalizerTypeEnum globaizador;
	private String globalizadorNew;
	private String colorStyle;
	
	private String ciudad;
	
	private String estado;
	
	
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
	public Date getFechaIngreso() {
		return fechaIngreso;
	}
	public void setFechaIngreso(Date fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}
	public String getEsquema() {
		return esquema;
	}
	public void setEsquema(String esquema) {
		this.esquema = esquema;
	}
	public double getLimiteContado() {
		return limiteContado;
	}
	public void setLimiteContado(double limiteContado) {
		this.limiteContado = limiteContado;
	}
	public double getLimiteTC() {
		return limiteTC;
	}
	public void setLimiteTC(double limiteTC) {
		this.limiteTC = limiteTC;
	}
	public double getFianza() {
		return fianza;
	}
	public void setFianza(double fianza) {
		this.fianza = fianza;
	}
	public double getAportacion() {
		return aportacion;
	}
	public void setAportacion(double aportacion) {
		this.aportacion = aportacion;
	}
	public int getAgenciaId() {
		return agenciaId;
	}
	public void setAgenciaId(int agenciaId) {
		this.agenciaId = agenciaId;
	}
	public Date getFechaBaja() {
		return fechaBaja;
	}
	public void setFechaBaja(Date fechaBaja) {
		this.fechaBaja = fechaBaja;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		if(estatus!=null && "BAJA".equals(estatus)){
			colorStyle = "rowBaja";
		}
		this.estatus = estatus;
	}
	public String getEjecutivoId() {
		return ejecutivoId;
	}
	public void setEjecutivoId(String ejecutivoId) {
		this.ejecutivoId = ejecutivoId;
	}
	
	public String getOldEjecutivoId() {
		return oldEjecutivoId;
	}
	public void setOldEjecutivoId(String oldEjecutivoId) {
		this.oldEjecutivoId = oldEjecutivoId;
	}
	public String getFchIngresoStr(){
		if(fechaIngreso!=null){
			try {
				return BasicFunctions.dateToString(fechaIngreso, "dd-MMM-yyyy").toUpperCase();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return "";
	}
	
	public String getFchIngresoMesStr(){
		if(fechaIngreso!=null){
			try {
				return BasicFunctions.dateToString(fechaIngreso, "dd-MMM").toUpperCase();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return "";
	}
	
	public String getFchBajaStr(){
		if(fechaBaja!=null){
			try {
				return BasicFunctions.dateToString(fechaBaja, "dd-MMM-yyyy");
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return "";
	}
	public String getNombreAgente() {
		return nombreAgente;
	}
	public void setNombreAgente(String nombreAgente) {
		this.nombreAgente = nombreAgente;
	}
	public String getMembresia() {
		return membresia;
	}
	public void setMembresia(String membresia) {
		this.membresia = membresia;
	}
	public Date getPagoMembresia() {
		return pagoMembresia;
	}
	public void setPagoMembresia(Date pagoMembresia) {
		this.pagoMembresia = pagoMembresia;
	}
	
	public String getPagoMembresiaStr(){
		if(pagoMembresia!=null){
			try {
				return BasicFunctions.dateToString(pagoMembresia, "dd-MMM-yyyy").toUpperCase();
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		return "";
	}
	public Double getCreditoDisponible() {
		return creditoDisponible;
	}
	public void setCreditoDisponible(Double creditoDisponible) {
		this.creditoDisponible = creditoDisponible;
	}
	public String getNumClienteStr() {
		return numClienteStr;
	}
	public void setNumClienteStr(String numClienteStr) {
		this.numClienteStr = numClienteStr;
	}
	public String getGlobalizadorNew() {
		return globalizadorNew;
	}
	public void setGlobalizadorNew(String globalizadorNew) {
		this.globalizadorNew = globalizadorNew;
	}
	public String getColorStyle() {
		return colorStyle;
	}
	public void setColorStyle(String colorStyle) {
		this.colorStyle = colorStyle;
	}
	public Double getMonto() {
		return monto;
	}
	public void setMonto(Double monto) {
		this.monto = monto;
	}
	public String getGarantia() {
		return garantia;
	}
	public void setGarantia(String garantia) {
		this.garantia = garantia;
	}
	public Date getExpiraGarantia() {
		return expiraGarantia;
	}
	public void setExpiraGarantia(Date expiraGarantia) {
		this.expiraGarantia = expiraGarantia;
	}
	public String getExpiraGarantiaStr(){
		if(expiraGarantia!=null){
			try {
				return BasicFunctions.dateToString(expiraGarantia, "dd-MMM-yyyy").toUpperCase();
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}
		return null;
	}
	public String getCiudad() {
		return ciudad;
	}
	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}
	public String getEstado() {
		return estado;
	}
	public void setEstado(String estado) {
		this.estado = estado;
	}
}
