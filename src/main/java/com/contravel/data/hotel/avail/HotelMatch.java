package com.contravel.data.hotel.avail;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class HotelMatch implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5936542590696074587L;
	
	private List<HotelAvailExt> hoteles;
	private boolean lista = false;
	
	private boolean showOpinonItem = false;
	private boolean showDescripcionItem = false;
	private boolean showFotosItem = false;
	private boolean showMapaItem = false;
	
	public HotelMatch() {
		hoteles = new ArrayList<HotelAvailExt>();
	}
	
	public HotelAvailExt getHotelBean(){
		if(hoteles.isEmpty()){
			System.out.println("vacio");
		}
		return hoteles.get(0);
	}

	public List<HotelAvailExt> getHoteles() {
		return hoteles;
	}

	public void setHoteles(List<HotelAvailExt> hoteles) {
		this.hoteles = hoteles;
	}
	
	public void setHotelBean(HotelAvailExt hotel){
		hoteles.add(hotel);
	}
	
	public List<Double> getPrecios(){
		List<Double> precios = new ArrayList<Double>();
		for(HotelAvailExt hotel:hoteles){
			precios.add(hotel.getPrecioTotal());
		}
		return precios;
	}
	
	public Double getPrecioMax(){
		Double precio = null;
		for(HotelAvailExt hotel:hoteles){
			if(hoteles.size() == 1){
				return hotel.getPrecioTotal();
			}
			if(precio ==null || precio < hotel.getPrecioTotal()){
				precio = hotel.getPrecioTotal();
			}
		}
		return precio;
	}
	
	public Double getPrecioMin(){
		Double precio = 0.0;
		for(HotelAvailExt hotel:hoteles){
			if(precio == 0.0){
				precio = hotel.getPrecioNetoAgencia();
			}
			if(hoteles.size() == 1){
				return hotel.getPrecioNetoAgencia();
			}
			if(precio > hotel.getPrecioNetoAgencia()){
				precio = hotel.getPrecioNetoAgencia();
			}
		}
		return precio;
	}
	
	public List<Double> getDistancias(){
		List<Double> distancias = new ArrayList<Double>();
		for(HotelAvailExt hotel:hoteles){
			if(hotel.getDistancia() != null){
				distancias.add(hotel.getDistancia());
			}
		}
		return distancias;
	}
	
	public Double getDistanciaMax(){
		Double distancia = null;
		for(HotelAvailExt hotel:hoteles){
			if(hoteles.size() == 1){
				return hotel.getDistancia();
			}
			if(hotel.getDistancia() != null){
				if(distancia ==null || distancia < hotel.getDistancia()){
					distancia = hotel.getDistancia();
				}
			}
		}
		return distancia;
	}
	
	public Double getDistanciaMin(){
		Double distancia = 0.0;
		for(HotelAvailExt hotel:hoteles){
			if(hotel.getDistancia() != null){
				if(distancia == 0.0){
					distancia = hotel.getDistancia();
				}
				if(hoteles.size() == 1){
					return hotel.getDistancia();
				}
				if(distancia > hotel.getDistancia()){
					distancia = hotel.getDistancia();
				}
			}
		}
		return distancia;
	}
	
	public void refreshRulesPromo(){
		
		if(hoteles != null ){
			HotelAvailExt conMenorTarifa = null;
			HotelAvailExt conMejorPromo = null;
			HotelAvailExt conMinPromo = null;
			Double precioPromedio = 0d;
			
			//itera para obtener MejorPromo y MenorTarifa
			for(HotelAvailExt hotel:hoteles){
//				System.out.println(hotel.getPlataforma());
//				if(hotel.getPlanAlimentos()==null){
//					System.out.println();
//				}
				
//				int promo = hotel.getPlanAlimentos().getPorcentajePromo();
//				int porcentaje = 97 - ((int)Math.ceil(hotel.getPlanAlimentos().getPrecioPublico()*100/hotel.getPlanAlimentos().getPrecioSinPromo()));
//				hotel.getPlanAlimentos().setPorcentajePromo(porcentaje);
//				
//				if(conMejorPromo != null){
//					if(promo > conMejorPromo.getPlanAlimentos().getPorcentajePromo()){
//						conMejorPromo = hotel;
//					}
//				}else{
//					//toma en cuenta mayores a 10% en promocion
//					//if(promo >= 10){
//						conMejorPromo = hotel;
//					//}
//				}
				
				double tarifa = hotel.getPrecioTotal();
				
				if(conMenorTarifa != null){
					if(tarifa < conMenorTarifa.getPrecioTotal()){
						conMenorTarifa = hotel;
					}
				}else{
					conMenorTarifa = hotel;
				}
				
				precioPromedio+=hotel.getPrecioTotal();
				
			}
			
			if(hoteles.size() > 1){
				
				precioPromedio=precioPromedio/hoteles.size();
				
				conMenorTarifa.setRecomendado(true);
				
//				for(HotelAvailExt hotel:hoteles){
//					
////					if(hotel.getNombre().indexOf("FLAMINGO CANCUN") >=0){
////						System.out.println();
////					}
//					
//					if(precioPromedio > hotel.getPlanAlimentos().getPrecioPublico()){
//					
//						int diferenciaConPromedio = 100 - ((int)(hotel.getPlanAlimentos().getPrecioPublico()*100/precioPromedio));
//						if(diferenciaConPromedio < 80){
//							hotel.getPlanAlimentos().setPorcentajePromo(diferenciaConPromedio);
//						}else{
//							hotel.getPlanAlimentos().setPorcentajePromo(0);
//						}
//						
//						String descCuarto = hotel.getCuarto().get(0).getDescripcion();
//						
//						if(descCuarto!= null){
//							if(descCuarto.toLowerCase().contains("standar") || descCuarto.toLowerCase().contains("estandar") || descCuarto.toLowerCase().contains("estándar")){
//								hotel.getPlanAlimentos().setPorcentajePromo(hotel.getPlanAlimentos().getPorcentajePromo()-2);
//							}
//						}
//					
//					}
//					
//					int promo = hotel.getPlanAlimentos().getPorcentajePromo();
//					if(conMinPromo != null){
//						if(promo < conMinPromo.getPlanAlimentos().getPorcentajePromo()){
//							conMinPromo = hotel;
//						}
//					}else{
//						conMinPromo = hotel;
//					}					
//				}
//				if(conMinPromo!=null && conMinPromo.getPlanAlimentos().getPorcentajePromo() > 10){
//					//System.out.println(conMinPromo.getNombre()+" : reduciendo -5:"+(conMinPromo.getPlanAlimentos().getPorcentajePromo()-5));
//					conMinPromo.getPlanAlimentos().setPorcentajePromo(conMinPromo.getPlanAlimentos().getPorcentajePromo()-3);
//				}
			}
						
		}
		
	}
	
	private void aplicaReglaPromo(){
		
	}

	public boolean isLista() {
		return lista;
	}

	public void setLista(boolean lista) {
		this.lista = lista;
	}
	public boolean isShowOpinonItem() {
		return showOpinonItem;
	}

	public void setShowOpinonItem(boolean showOpinonItem) {
		this.showOpinonItem = showOpinonItem;
	}

	public boolean isShowDescripcionItem() {
		return showDescripcionItem;
	}

	public void setShowDescripcionItem(boolean showDescripcionItem) {
		this.showDescripcionItem = showDescripcionItem;
	}

	public boolean isShowFotosItem() {
		return showFotosItem;
	}

	public void setShowFotosItem(boolean showFotosItem) {
		this.showFotosItem = showFotosItem;
	}
	
	public boolean isShowMapaItem() {
		return showMapaItem;
	}
	
	public void setShowMapaItem(boolean showMapaItem) {
		this.showMapaItem = showMapaItem;
	}

	@Override
	public String toString() {
		return "HotelMatch [hoteles=" + hoteles + ", lista=" + lista + ", showOpinonItem=" + showOpinonItem
				+ ", showDescripcionItem=" + showDescripcionItem + ", showFotosItem=" + showFotosItem
				+ ", showMapaItem=" + showMapaItem + "]";
	}
	
	
}
