package com.contravel.data.rs;

import java.util.List;

import org.apache.log4j.Logger;

import com.contravel.common.utils.FacesContextUtils;
import com.contravel.data.RegimenBean;
import com.contravel.data.RoomBean;
import com.contravel.data.app.CuartoTipo;
import com.contravel.managed.DatosGeneralesManaged;
import com.contravel.utils.BasicFunctions;

public class RoomBeanRestel extends RoomBean{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	public static final Logger logger = Logger.getLogger(RoomBeanRestel.class);
	
	private DatosGeneralesManaged datosGenerales;
	
	public RoomBeanRestel() {
		datosGenerales = (DatosGeneralesManaged)FacesContextUtils.getSession().getAttribute("datosGenerales");
	}
	
	@Override
	public Double getPrecioFinal() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		double precioFinal = regimen.getPrecioPublico()-getDiscount();
		
//		if(getCantidad() > 0)
//			precioFinal = precioFinal * getCantidad();
		
//		String valor = String.format("%.2f", precioFinal);
		
//		precioFinal = Double.parseDouble(valor);
		
		precioFinal = BasicFunctions.getDecimal(2, precioFinal);
		
		return precioFinal;
	}

	public Double getPrecioFinalMx(){
		
		double tipoCambio = datosGenerales.getTipoCambio();
		
		if(getPrecioFinal() !=null ){
			 //double precioMx = getPrecioFinal() * tipoCambio;
			double precioMx = getPrecioFinal(); 
			 return BasicFunctions.getDecimal(2, precioMx);
		}
		return 0.0;
	}
	
	public Double getPrecioAgencia() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		double precioNetoAgencia = regimen.getPrecioNetoAgencia();
		
		//if(getCantidad() > 0)
		//	precioNetoAgencia = precioNetoAgencia * getCantidad();
		
		precioNetoAgencia = BasicFunctions.getDecimal(2, precioNetoAgencia);
		
		return precioNetoAgencia;
	}
	
	@Override
	public Double getPrecioNeto() {
		
		RegimenBean regimen = getRegimenSeleccionado();
		double precioNeto = regimen.getPrecioNeto();
		
//		if(getCantidad() > 0)
//			precioNeto = precioNeto * getCantidad();
		
		setPrecioNeto(precioNeto);
		return precioNeto;
	}
	
	public void updatePrecio(){
		RegimenBean regimen = getRegimenSeleccionado();
		setPrecioPublico(regimen.getPrecioPublico());
		setPrecioNeto(regimen.getPrecioNeto());
	}

	@Override
	public Double getOldPrecioFinalMx() {
		return null;
	}

	@Override
	public List<CuartoTipo> getHuespedes() {
		return null;
	}
	
}
