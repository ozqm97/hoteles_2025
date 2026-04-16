package com.contravel.db.hoteles;

import java.util.Map;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Transient;

import com.contravel.utils.BasicFunctions;


@Entity
@Table(name="hts_conexiones")
public class HtsConexiones {
	
	@Id
	@Column
	private Integer id;
	@Column
	private String nombre;
	@Column
	private String parametros;
	
	@Transient
	private Map<String, String> mapParams;
	
	@Transient
	public String getValueParam(String key){
		if(mapParams!=null){
			return mapParams.get(key);
		}else{
			return null;
		}
	}
	
	@Transient
	public Map<String,String> getMapParams(){
		
		if(mapParams == null){
			mapParams	= BasicFunctions.stringToMapPams(parametros, "\\|", "=");
		}
		return mapParams;
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getParametros() {
		return parametros;
	}

	public void setParametros(String parametros) {
		this.parametros = parametros;
	}
}
