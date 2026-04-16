package com.contravel.data;

import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.faces.convert.Converter;

import com.contravel.data.app.CuartoTipo;

public abstract class RoomBean implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private String id = "";
	private String tipoCuarto = "";
	private String descripcion = "";
	private Double precioNeto;
	private Double precioPublico;
	private Double precioCalculo = 0.0;
	private RoomStateEnum availStatus;
	private String rate;
	private Double discount;
	private Integer numAdultos;
	private Integer numChild;
	private Boolean compararCantidad = false;
	
	private List<Integer> childAges;
	
	private Integer cantMax;
	
	//cantidad de cuartos seleccionados
	private Integer cantidad;
	
	//se obtiene ya con los cambios de habitacion y regimen
	private Double precioFinal;
	
	//es el seleccionado de la lista de regimenes
	protected RegimenBean regimenSeleccionado;
	
	private Map<String,RegimenBean> regimenes;
	
	//inicio datos hoteldo
	private String codePax;
	private String rateKeySelect;
	//fin datos hoteldo
	
	//identifica si la habitacion esta disponible
	private boolean disponible = true;
	
	protected List<CuartoTipo> huespedes;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getTipoCuarto() {
		return tipoCuarto;
	}

	public void setTipoCuarto(String tipoCuarto) {
		this.tipoCuarto = tipoCuarto;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	//se sobreescribe para cada proveedor
	public abstract Double getPrecioNeto();

	public void setPrecioNeto(Double precioNeto) {
		this.precioNeto = precioNeto;
	}

	public Double getPrecioPublico() {
		return precioPublico;
	}

	public void setPrecioPublico(Double precioPublico) {
		this.precioPublico = precioPublico;
	}

	//Se sobreescribe para cada globalizador
	public Double getPrecioCalculo(){
		return precioCalculo;
	}

	public void setPrecioCalculo(Double precioCalculo) {
		this.precioCalculo = precioCalculo;
	}

	public RoomStateEnum getAvailStatus() {
		return availStatus;
	}

	public void setAvailStatus(RoomStateEnum availStatus) {
		this.availStatus = availStatus;
	}

	public String getRate() {
		return rate;
	}

	public void setRate(String rate) {
		this.rate = rate;
	}

	public Integer getCantMax() {
		return cantMax;
	}

	public void setCantMax(Integer cantMax) {
		this.cantMax = cantMax;
	}

	public Double getDiscount() {
		return discount;
	}

	public void setDiscount(Double discount) {
		this.discount = discount;
	}

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

	//se sobreescribe para cada globalizador
	public abstract Double getPrecioFinal();
	
	//se sobreescribe para cada globalizador
	public abstract Double getOldPrecioFinalMx();
	
	public Double getPrecioFinalMx(){
		return precioFinal;
	}

	public void setPrecioFinal(Double precioFinal) {
		this.precioFinal = precioFinal;
	}
	public void setCompararCantidad(Boolean variable) {
		this.compararCantidad = variable;
	}
	public Boolean getCompararCantidad() {
		if(cantidad != cantMax) {
			compararCantidad = false;
		}else {
			compararCantidad = true;
		}
		
		return compararCantidad;
	}

	public RegimenBean getRegimenSeleccionado() {
		if(regimenes != null){
			Iterator<String> arr = regimenes.keySet().iterator();
			while(arr.hasNext()){
				String key = arr.next();
				if("Y".equals(regimenes.get(key).getIncluded())){
					regimenSeleccionado = regimenes.get(key);
					break;
				}
			}
		}
		return regimenSeleccionado;
	}
	
	public void setRegimenSeleccionado(RegimenBean regimenSeleccionado) {
//		String dato = regimenSeleccionado;
		if(this.regimenSeleccionado!=null){
			this.regimenSeleccionado.setIncluded("N");
		}
		if(regimenSeleccionado!=null){
			regimenSeleccionado.setIncluded("Y");
		}
		this.regimenSeleccionado = regimenSeleccionado;
	}

	public Map<String,RegimenBean> getRegimenes() {
		if(regimenes == null){
			regimenes = new LinkedHashMap<String,RegimenBean>();
		}
		return regimenes;
	}

	public void setRegimenes(Map<String,RegimenBean> regimenes) {
		this.regimenes = regimenes;
	}

	public Integer getNumAdultos() {
		return numAdultos;
	}

	public void setNumAdultos(Integer numAdultos) {
		this.numAdultos = numAdultos;
	}

	public Integer getNumChild() {
		return numChild;
	}

	public void setNumChild(Integer numChild) {
		this.numChild = numChild;
	}
	
	public Converter getConvertRegimen(){
		
		RegimenConverter conv = new RegimenConverter();
		
		conv.setRegimenes(regimenes);
		return conv;
	}

	public String getCodePax() {
		return codePax;
	}

	public void setCodePax(String codePax) {
		this.codePax = codePax;
	}

	
	//se sobreescribe para cada proveedor
	public abstract Double getPrecioAgencia();

	public boolean isDisponible() {
		return disponible;
	}

	public void setDisponible(boolean disponible) {
		this.disponible = disponible;
	}
	
	public abstract List<CuartoTipo> getHuespedes();
	
	public void setHuespedes(List<CuartoTipo> huespedes){
		this.huespedes = huespedes;
	}

	public List<Integer> getChildAges() {
		return childAges;
	}

	public void setChildAges(List<Integer> childAges) {
		this.childAges = childAges;
	}

	@Override
	public String toString() {
		return "RoomBean [id=" + id + ", tipoCuarto=" + tipoCuarto + ", descripcion=" + descripcion + ", precioNeto="
				+ precioNeto + ", precioPublico=" + precioPublico + ", precioCalculo=" + precioCalculo
				+ ", availStatus=" + availStatus + ", rate=" + rate + ", discount=" + discount + ", numAdultos="
				+ numAdultos + ", numChild=" + numChild + ", childAges=" + childAges + ", cantMax=" + cantMax
				+ ", cantidad=" + cantidad + ", precioFinal=" + precioFinal + ", regimenSeleccionado="
				+ regimenSeleccionado + ", regimenes=" + regimenes + ", codePax=" + codePax + ", disponible="
				+ disponible + ", huespedes=" + huespedes + "]";
	}
	
	
}
