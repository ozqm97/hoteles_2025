package com.contravel.database.logic;

import java.util.Map;

import com.contravel.utils.BasicFunctions;

public class HTSConexionesVo {
	private String name;
	private String parameters;
	private Map<String, String> mapaParams;
	
	public String getName() { return name; }
	public void setName(String name) { this.name = name; }
	public String getParameters() { return parameters; }
	
	public void setParameters(String parameters) {
		this.parameters = parameters; 
		mapaParams	= BasicFunctions.stringToMapPams(parameters, "\\|", "=");
	}
	
	public String getValueParam(String key){
		if(mapaParams!=null){
			return mapaParams.get(key);
		}else{
			return null;
		}
	}
	
	public Map<String,String> getMapParams(){
		return mapaParams;
	}
}
