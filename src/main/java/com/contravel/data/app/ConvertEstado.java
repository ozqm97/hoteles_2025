package com.contravel.data.app;

import java.io.Serializable;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import com.contravel.database.firmas.FirmasEstadoVo;

public class ConvertEstado implements Converter<FirmasEstadoVo>, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<FirmasEstadoVo> estados;
	
	public List<FirmasEstadoVo> getDatosSelect() {
		return estados;
	}
	
	public void setDatosSelect(List<FirmasEstadoVo> datosSelect){
		this.estados = datosSelect;
	}

	public FirmasEstadoVo getAsObject(FacesContext context, UIComponent component, String value) {
		
		for(FirmasEstadoVo estado :estados){
			
			if(value.equals(estado.getCveEstado())){
				return estado;
			}
		}

		return null;
	}
	
	public String getAsString(FacesContext context, UIComponent component, FirmasEstadoVo value) {

		return ((FirmasEstadoVo)value).getCveEstado();
	}
}
