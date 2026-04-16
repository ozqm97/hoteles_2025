package com.contravel.data.hd;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.app.CuartoTipo;
import com.contravel.data.app.HuespedData;
import com.contravel.database.logic.TipoHuespedEnum;
import com.contravel.lang.VariablesApp;
import com.contravel.utils.BasicFunctions;

public class RoomBeanHotelDo extends RoomBean{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(RoomBeanHotelDo.class);
	
	
	@Override
	public Double getPrecioFinal() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		if(regimen == null){
			System.out.println(" Regimen nulo ");
		}
		double precioFinal = regimen.getPrecioPublico();
		
		if(getCantidad() > 0)
			precioFinal = precioFinal * getCantidad();
		
//		String valor = String.format("%.2f", precioFinal);
//		
//		precioFinal = Double.parseDouble(valor);
//		
//		setPrecioFinal(precioFinal);
		
		precioFinal = BasicFunctions.getDecimal(2, precioFinal);
		
		return precioFinal;
	}
	
	public Double getPrecioFinalMx(){
		
		
		return getPrecioFinal();
	}

	@Override
	public Double getPrecioCalculo() {
		RegimenBean regimen = getRegimenSeleccionado();
		Map<String, String> parameters = VariablesApp.getParameters();
		
		int porcientoImpuesto = Integer.parseInt(parameters.get("IMPUESTO"));
		
		int porcientoComision = Integer.parseInt(parameters.get("COMISION"));
		
		double precioNeto = regimen.getPrecioNeto();
		
		double impuesto = precioNeto * (porcientoImpuesto/100d);
		
		double comision = (precioNeto - impuesto) * (porcientoComision/100d);
		
		double precioCalculo = precioNeto + comision+ impuesto;
		
		if(getCantidad() > 0){
			precioCalculo = precioCalculo * getCantidad();
		}
		
		setPrecioCalculo(precioCalculo);
		
		return precioCalculo;
	}
	
	public Double getOldPrecioFinalMx(){
		
		RegimenBean regimen = getRegimenSeleccionado();
		if(regimen == null){
			System.out.println(" Regimen nulo ");
		}
		Double precioFinal = regimen.getOldPrecioPublic();
		
		if(getCantidad() > 0)
			precioFinal = precioFinal * getCantidad();
		
		if(precioFinal!=null){
			 //double precioMx = precioFinal * tipoCambio;
			 return BasicFunctions.getDecimal(2, precioFinal);
		}
		return 0.0;
	}
	
	@Override
	public Double getPrecioNeto() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		double precioNeto = regimen.getPrecioNeto();
		
		if(getCantidad() > 0)
			precioNeto = precioNeto * getCantidad();
		
		setPrecioNeto(precioNeto);
		return precioNeto;
	}
	
	@Override
	public RegimenBean getRegimenSeleccionado() {
		
		if(super.regimenSeleccionado == null){
			regimenSeleccionado = super.getRegimenSeleccionado();
		}else{
			regimenSeleccionado.setIncluded("Y");
		}
		return regimenSeleccionado;
	}
	
	@Override
	public Double getPrecioAgencia() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		if(regimen == null){
			System.out.println(" Regimen nulo ");
		}
		double precioAgencia = regimen.getPrecioNetoAgencia();
		
		if(getCantidad() > 0)
			precioAgencia = precioAgencia * getCantidad();
		
//		String valor = String.format("%.2f", precioFinal);
//		
//		precioFinal = Double.parseDouble(valor);
//		
//		setPrecioFinal(precioFinal);
		
		precioAgencia = BasicFunctions.getDecimal(2, precioAgencia);
		
		return precioAgencia;
	}
	
	private int cantidadCuartos;

	@Override
	public List<CuartoTipo> getHuespedes() {
		if(huespedes == null || cantidadCuartos != getCantidad()){

			huespedes = new ArrayList<CuartoTipo>();
			
			int roomId = 0;
			
				
				for(int i = 0 ; i <getCantidad();i++){
					
					
					CuartoTipo tipoCuarto = new CuartoTipo();
					tipoCuarto.setNombre(getDescripcion());
					tipoCuarto.setRateKey(getRegimenSeleccionado().getCodeAdults());
					tipoCuarto.setCuarto(this);
//					tipoCuarto.setAdultos(getNumAdultos());
//					tipoCuarto.setChild(getNumChild());
					
					
					List<HuespedData> huespedList = new ArrayList<HuespedData>();
					roomId++;
					
						HuespedData huesped = new HuespedData();
						huesped.setRoomId(roomId);
						huesped.setTipo(TipoHuespedEnum.TIPO_HUESPED_ADULTO);
						huespedList.add(huesped);
					
					
					tipoCuarto.setHuespedes(huespedList);
					
					huespedes.add(tipoCuarto);
					
				}
				
			cantidadCuartos = getCantidad();
		}
		return huespedes;
	}
	
}
