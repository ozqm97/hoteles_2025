package com.contravel.data.app;

import java.io.Serializable;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

public class ConvertFirma implements Converter<FirmasData>, Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private List<FirmasData> firmas;
	
	public List<FirmasData> getDatosSelect() {
		return firmas;
	}
	
	public void setDatosSelect(List<FirmasData> datosSelect){
		this.firmas = datosSelect;
	}

	public FirmasData getAsObject(FacesContext context, UIComponent component, String value) {
		
		for(FirmasData data :firmas){
			
			if(value.equals(""+data.getId())){
				return data;
			}
		}

		return null;
	}
	
	public String getAsString(FacesContext context, UIComponent component, FirmasData value) {

		return ((FirmasData)value).getId()+"";
	}
	
}
