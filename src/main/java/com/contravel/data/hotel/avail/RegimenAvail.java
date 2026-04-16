package com.contravel.data.hotel.avail;

import java.io.Serializable;
import java.util.List;

import com.contravel.utils.BasicFunctions;

public class RegimenAvail implements Serializable  {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	private String clave;
	private String promoId;
	private String descripcionPlan;
	private List<String> codigoPlan;
	
	private boolean sugerido;
	private String moneda;
	private Double precioSinPromo;
	private Double precioPublico;
	private Double precioNeto;
	private Double precioNetoAgencia;
	
	//datos extra
	private int porcentajePromo;
	private boolean incluido;
	
	@Override
	public String toString() {
		return "RegimenAvail [clave=" + clave + ", promoId=" + promoId + ", descripcionPlan=" + descripcionPlan
				+ ", codigoPlan=" + codigoPlan + ", sugerido=" + sugerido + ", moneda=" + moneda + ", precioSinPromo="
				+ precioSinPromo + ", precioPublico=" + precioPublico + ", precioNeto=" + precioNeto
				+ ", precioNetoAgencia=" + precioNetoAgencia + ", porcentajePromo=" + porcentajePromo + ", incluido="
				+ incluido + "]";
	}

	public Double getPrecioSinPromo() {
		return precioSinPromo;
	}

	public void setPrecioSinPromo(Double precioSinPromo) {
		this.precioSinPromo = precioSinPromo;
	}

	public String getPromoId() {
		return promoId;
	}

	public void setPromoId(String promoId) {
		this.promoId = promoId;
	}

	public String getDescripcionPlan() {
		return descripcionPlan;
	}

	public void setDescripcionPlan(String descripcionPlan) {
		this.descripcionPlan = descripcionPlan;
	}

	public String getMoneda() {
		return moneda;
	}

	public void setMoneda(String moneda) {
		this.moneda = moneda;
	}

	public List<String> getCodigoPlan() {
		return codigoPlan;
	}

	public void setCodigoPlan(List<String> codigoPlan) {
		this.codigoPlan = codigoPlan;
	}

	public Double getPrecioPublico() {
		return precioPublico;
	}
	
	public void setPrecioPublico(Double precioPublico) {
		this.precioPublico = BasicFunctions.getDecimal(2, precioPublico);
	}
	
	public Double getPrecioNeto() {
		return precioNeto;
	}
	
	public void setPrecioNeto(Double precioNeto) {
		this.precioNeto = precioNeto;
	}
	
	public boolean isSugerido() {
		return sugerido;
	}

	public void setSugerido(boolean sugerido) {
		this.sugerido = sugerido;
	}

	public String getClave() {
		return clave;
	}

	public void setClave(String clave) {
		this.clave = clave;
	}

	public Double getPrecioNetoAgencia() {
		return precioNetoAgencia;
	}

	public void setPrecioNetoAgencia(Double precioNetoAgencia) {
		this.precioNetoAgencia = precioNetoAgencia;
	}
	
	public boolean isIncluido() {
		return incluido;
	}

	public void setIncluido(boolean incluido) {
		this.incluido = incluido;
	}

	public int getPorcentajePromo() {
		return porcentajePromo;
	}

	public void setPorcentajePromo(int porcentajePromo) {
		this.porcentajePromo = porcentajePromo;
	}
	
	public String getEstiloPromo(){
		
		if(porcentajePromo < 19){
			//return "promoCircleGreen";
			return "promoCircleOrange";
		}else if(porcentajePromo < 30){
			return "promoCircleOrange2";
		}else if(porcentajePromo < 40){
			return "promoCircleOrange3";
		}else if(porcentajePromo >= 40){
			return "promoCircleRed";
		}
		
		return "";
		
	}
	
	

}
