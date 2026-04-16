package com.contravel.data.app;

public class ChronoVo implements java.io.Serializable{
	
	private Integer chrono;
	private boolean finBusqueda;
	private Integer anterior;
	
	public ChronoVo(){
		chrono = (int)(Math.random() * 35);
		if(chrono < 5){
			chrono = 8;
		}
		//System.out.println(chrono);
		anterior= 0;
	}

	public Integer getChrono() {
		if(chrono != null && anterior != null && chrono == anterior){
			//System.out.println("aumentando1");
			chrono++;
		}
		return chrono;
	}

	public void setChrono(Integer chrono) {
		if(this.chrono!=null && this.chrono>0){
			anterior = this.chrono;
		}
		if(this.chrono > 0 && this.chrono < chrono){
			this.chrono = chrono;
		}
	}

	public boolean isFinBusqueda() {
		return finBusqueda;
	}

	public void setFinBusqueda(boolean finBusqueda) {
		this.finBusqueda = finBusqueda;
	}

	@Override
	public String toString() {
		return "ChronoVo [chrono=" + chrono + ", finBusqueda=" + finBusqueda
				+ "]";
	}
	
	

}
