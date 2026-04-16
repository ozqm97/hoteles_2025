package com.contravel.db.hoteles;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="hts_parameters")
public class ParametersHoteles {
	
	@Id
	@Column(name="NAME")
	@GeneratedValue(strategy=GenerationType.IDENTITY)
	private String nombre;
	@Column(name="PARAMETER")
	private String parametro;
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getParametro() {
		return parametro;
	}
	public void setParametro(String parametro) {
		this.parametro = parametro;
	}

}
