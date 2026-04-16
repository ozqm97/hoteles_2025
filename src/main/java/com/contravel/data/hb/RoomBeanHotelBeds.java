package com.contravel.data.hb;

import java.util.ArrayList;
import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.app.CuartoTipo;
import com.contravel.data.app.HuespedData;
import com.contravel.database.logic.TipoHuespedEnum;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class RoomBeanHotelBeds extends RoomBean{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(RoomBeanHotelBeds.class);
	
	private DatosGeneralesManaged datosGenerales;
	
	public RoomBeanHotelBeds(){
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}
	
	@Override
	public Double getPrecioFinal() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		if(regimen == null){
			System.out.println(" Regimen nulo ");
		}
		double precioFinal = regimen.getPrecioPublico();
		
		if(getCantidad() > 0)
			precioFinal = precioFinal * getCantidad();
		
		precioFinal = BasicFunctions.getDecimal(2, precioFinal);
		
		return precioFinal;
	}
	
	public Double getPrecioFinalMx(){
		
		double tipoCambio = getTipoCambio();
		
		if(getPrecioFinal() !=null ){
			 double precioMx = getPrecioFinal() * tipoCambio;
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}
	
	public Double getPrecioFinalMxUnitario(){
		RegimenBean regimen = getRegimenSeleccionado();
		double precioMx = regimen.getPrecioPublico()*getTipoCambio();
		return BasicFunctions.getDecimal(2, precioMx);
	}
	
	public Double getOldPrecioFinalMxUnitario(){
		RegimenBean regimen = getRegimenSeleccionado();
		Double precioFinal = regimen.getOldPrecioPublic();
		
		if(precioFinal!=null){
			 double precioMx = precioFinal * getTipoCambio();
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}
	
	public Double getOldPrecioFinalMx(){
		
		RegimenBean regimen = getRegimenSeleccionado();
		if(regimen == null){
			System.out.println(" Regimen nulo ");
		}
		Double precioFinal = regimen.getOldPrecioPublic();
		
		if(getCantidad() > 0)
			precioFinal = precioFinal * getCantidad();
		
		double tipoCambio = getTipoCambio();
		
		if(precioFinal!=null){
			 double precioMx = precioFinal * tipoCambio;
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}
	
	@Override
	public Double getPrecioAgencia() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		double precioNetoAgencia = regimen.getPrecioNetoAgencia();
		
		if(getCantidad() > 0)
			precioNetoAgencia = precioNetoAgencia * getCantidad();
		
		precioNetoAgencia = BasicFunctions.getDecimal(2, precioNetoAgencia);
		
		return precioNetoAgencia;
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
	
	private double getTipoCambio() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		String moneda = regimen.getMoneda();
		if(moneda!=null && !moneda.isEmpty()){
			if("MXN".equals(moneda)){
				return 1;
			}else if("USD".equals(moneda)){
				return datosGenerales.getTipoCambio();
			}
		}
		return 0;
	}

	private int cantidadCuartos;
	
	@Override
	public List<CuartoTipo> getHuespedes() {
		if(huespedes == null || cantidadCuartos != getCantidad()){

			huespedes = new ArrayList<CuartoTipo>();
			
			int roomId = 0;
			
				
				for(int i = 0 ; i <getCantidad();i++){
					
					
					CuartoTipo tipoCuarto = new CuartoTipo();
//					tipoCuarto.setNombre(getDescripcion());
//					tipoCuarto.setRateKey(getRegimenSeleccionado().getCodeAdults());
//					tipoCuarto.setCuarto(this);
//					tipoCuarto.setAdultos(getNumAdultos());
//					tipoCuarto.setChild(getNumChild());
					
					tipoCuarto.setNombre(getDescripcion());
					tipoCuarto.setRateKey(getRegimenSeleccionado().getCodigoRegimenLin().get(0));
					tipoCuarto.setCuarto(this);
//					tipoCuarto.setAdultos(getNumAdultos());
//					tipoCuarto.setChild(getNumChild());
					//tipoCuarto.setEdades(roomtype.getEdades());
					
					
					List<HuespedData> huespedList = new ArrayList<HuespedData>();
					roomId++;
					
						HuespedData huesped = new HuespedData();
						huesped.setRoomId(roomId);
						huesped.setTipo(TipoHuespedEnum.TIPO_HUESPED_ADULTO);
						huespedList.add(huesped);
					
						if(getNumChild() > 0){
							
							for(int c = 0; c < getNumChild(); c++){
								HuespedData child = new HuespedData();
								child.setRoomId(roomId);
								child.setTipo(TipoHuespedEnum.TIPO_HUESPED_NINO);
								child.setEdad(getChildAges().get(c));
								huespedList.add(child);
							}
						}
					
					tipoCuarto.setHuespedes(huespedList);
					
					huespedes.add(tipoCuarto);
					
				}
				
			cantidadCuartos = getCantidad();
		}
		return huespedes;
	}
	
	
	
}
