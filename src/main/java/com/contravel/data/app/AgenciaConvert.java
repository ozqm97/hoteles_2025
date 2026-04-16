package com.contravel.data.app;

import java.io.Serializable;
import java.util.List;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

import com.contravel.db.admin.jpa.AgenciaModelo;

public class AgenciaConvert implements Converter<AgenciaModelo>, Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private List<AgenciaModelo> resultAgenciasType;
	
	public List<AgenciaModelo> getDatosSelect() {
		return resultAgenciasType;
	}
	
	public void setDatosSelect(List<AgenciaModelo> datosSelect) {
		this.resultAgenciasType = datosSelect;
	}

	public AgenciaModelo getAsObject(FacesContext context, UIComponent component, String value) {
		
		for(AgenciaModelo agencia :resultAgenciasType){
			if(value.equals(agencia.getNumCliente())){
				return agencia;
			}
		}

		return null;
	}
	
	@Override
	public String getAsString(FacesContext context, UIComponent component, AgenciaModelo value) {
		return value.getNumCliente();
	}
}