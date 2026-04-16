package com.contravel.data;

import java.util.Map;

import javax.faces.component.UIComponent;
import javax.faces.context.FacesContext;
import javax.faces.convert.Converter;

public class RegimenConverter implements Converter<Object> {

	private Map<String,RegimenBean> regimenes;
	
	public void setRegimenes(Map<String,RegimenBean> reg){
		regimenes = reg;
	}
	@Override
	public Object getAsObject(FacesContext context, UIComponent component, String value) {
		RegimenBean regimen = null;
		//System.out.println(value+" "+regimenes.get(value).getDescPlanComida());
		for(RegimenBean reg:regimenes.values()){
			if(value.equals(reg.getCodeReg())){
				regimen = reg;
				break;
			}
		}
		return regimen;
	}
	@Override
	public String getAsString(FacesContext context, UIComponent component, Object value) {
		return ((RegimenBean)value).getCodeReg();
	}

}
