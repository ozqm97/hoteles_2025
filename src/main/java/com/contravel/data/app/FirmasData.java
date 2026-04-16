package com.contravel.data.app;

import java.util.Date;

import com.contravel.database.firmas.FirmasDatosTitularVo;
import com.contravel.utils.BasicFunctions;

public class FirmasData {
	
	private Integer id;
	private String numCliente;
	private String apellido;
	private String estatus;
	private String nombre;
	private String numTarjeta;
	private String banco;
	private String tipo;
	private Date vigencia;
	private boolean mostrar;
	
	private FirmasDatosTitularVo titular;
	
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
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public String getEstatus() {
		return estatus;
	}
	public void setEstatus(String estatus) {
		this.estatus = estatus;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getNumTarjeta() {
		return numTarjeta;
	}
	public void setNumTarjeta(String numTarjeta) {
		if(numTarjeta != null){ 
			numTarjeta = numTarjeta.trim(); 
		} 
		this.numTarjeta = numTarjeta;
	}
	public String getTipo() {
		return tipo;
	}
	public void setTipo(String tipo) {
		this.tipo = tipo;
	}
	public Date getVigencia() {
		return vigencia;
	}
	public void setVigencia(Date vigencia) {
		this.vigencia = vigencia;
	}
	public boolean isMostrar() {
		return mostrar;
	}
	public void setMostrar(boolean mostrar) {
		this.mostrar = mostrar;
	}
	public String getBanco() {
		return banco;
	}
	public void setBanco(String banco) {
		this.banco = banco;
	}
	public FirmasDatosTitularVo getTitular() {
		return titular;
	}
	public void setTitular(FirmasDatosTitularVo titular) {
		this.titular = titular;
	}
	
	public String getNumTarjetaHiddenStr() { 
		if(numTarjeta!=null && !numTarjeta.isEmpty() && numTarjeta.matches("\\d*") && numTarjeta.length() > 6){ 
			if(BasicFunctions.isNumber(numTarjeta)){ 
				if(numTarjeta.length() >= 16 ){ 
					return BasicFunctions.insertCharacterForEveryNDistance(4, BasicFunctions.changeChars(numTarjeta, 'x', 6), ' '); 
				}else if(numTarjeta.length() < 16 && numTarjeta.length() > 10){ 
					return BasicFunctions.insertCharacterForEveryNDistance(4, BasicFunctions.changeChars(numTarjeta, 'x', 5), ' '); 
				} 
			} 
		} 
		return numTarjeta; 
	} 
	 
	public String getNumTarjetaBulletStr() { 
		if(numTarjeta!=null && !numTarjeta.isEmpty() && numTarjeta.matches("\\d*") && numTarjeta.length() > 6){ 
			if(BasicFunctions.isNumber(numTarjeta)){
				if(numTarjeta.length() >= 16 ){ 
					return BasicFunctions.insertCharacterForEveryNDistance(4, BasicFunctions.changeChars(numTarjeta, '\u25CF', 4), ' '); 
				}else if(numTarjeta.length() < 16 && numTarjeta.length() > 10){ 
					return BasicFunctions.insertCharacterForEveryNDistance(4, BasicFunctions.changeChars(numTarjeta, '\u25CF', 4), ' '); 
				} 
			} 
		} 
		return numTarjeta; 
	} 
 
	public String getNumTarjetaStr() { 
		if(numTarjeta!=null && !numTarjeta.isEmpty() && numTarjeta.matches("\\d*")){ 
			return BasicFunctions.insertCharacterForEveryNDistance(4, numTarjeta, ' '); 
		}else{ 
			return numTarjeta; 
		} 
	}
	
	public String getColorStyle(){ 
		if("BAJA".equals(estatus)){
			return "colorRowGray"; 
		}else if("VENCIDA".equals(estatus)){ 
			return "colorRowGray"; 
		} 
		return ""; 
	} 
 
	public boolean isShowNumberCC() {
		return mostrar; 
	} 
 
	public void setShowNumberCC(boolean showNumberCC) { 
		this.mostrar = showNumberCC; 
	}
	
	public String getFechaStr() { 
		try { 
			if(vigencia!=null){ 
				return BasicFunctions.dateToString(vigencia, "MMM-yyyy").toUpperCase(); 
			} 
		} catch (Exception e) {
			e.printStackTrace(); 
		} 
		return ""; 
	}

}
