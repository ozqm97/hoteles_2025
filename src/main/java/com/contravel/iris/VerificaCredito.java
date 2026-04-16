package com.contravel.iris;

import com.contravel.utils.BasicFunctions;

public class VerificaCredito{
	
	private boolean creditoSuficiente = false;
	private double cantidad = 0.0;
	
	public boolean isCreditoSuficiente() {
		return creditoSuficiente;
	}
	public void setCreditoSuficiente(boolean creditoSuficiente) {
		this.creditoSuficiente = creditoSuficiente;
	}
	public double getCantidad() {
		return cantidad;
	}
	public void setCantidad(double cantidad) {
		this.cantidad = cantidad;
	}
	
	public String getCantidadStr(){
		
		
		if(cantidad > 999){
			return BasicFunctions.formatNumber("###,###.##", cantidad);
		}
		
		return ""+cantidad;
		
	}
	
}