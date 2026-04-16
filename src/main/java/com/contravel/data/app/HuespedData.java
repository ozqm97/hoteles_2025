package com.contravel.data.app;

import com.contravel.database.logic.TipoHuespedEnum;

public class HuespedData {
	
	private String nombres;
	private String apellidos;
	private int edad;
	private int roomId;
	private String titular;
	private TipoHuespedEnum tipo;
	
	//para lci
	private boolean includeEmail;
	private boolean includeTel;
	private boolean includeAge;
	
	public String getNombres() {
		return nombres;
	}
	public void setNombres(String nombres) {
		this.nombres = nombres;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	public int getEdad() {
		return edad;
	}
	public void setEdad(int edad) {
		this.edad = edad;
	}
	public int getRoomId() {
		return roomId;
	}
	public void setRoomId(int roomId) {
		this.roomId = roomId;
	}
	public TipoHuespedEnum getTipo() {
		return tipo;
	}
	public void setTipo(TipoHuespedEnum tipo) {
		this.tipo = tipo;
	}
	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
		
	public boolean isIncludeEmail() {
		return includeEmail;
	}
	public void setIncludeEmail(boolean includeEmail) {
		this.includeEmail = includeEmail;
	}
	public boolean isIncludeTel() {
		return includeTel;
	}
	public void setIncludeTel(boolean includeTel) {
		this.includeTel = includeTel;
	}
	public boolean isIncludeAge() {
		return includeAge;
	}
	public void setIncludeAge(boolean includeAge) {
		this.includeAge = includeAge;
	}
	public String toString(){
		return nombres+""+edad;
	}
}
