package com.contravel.database.logic;

import java.io.Serializable;

public class HConHuespedVo implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	
	private int cveHuesped;
	private String cveReservacion;
	private int cvePlataforma;
	private String cveAgencia;
	private TipoHuespedEnum tipoHuesped;
	private String titulo;
	private String nombre;
	private String apellidos;
	private String edad;
	private String email;
	private String telefono;
	private String cveHabitacion;

	public int getCveHuesped() {
		return cveHuesped;
	}

	public void setCveHuesped(int cveHuesped) {
		this.cveHuesped = cveHuesped;
	}

	public String getCveReservacion() {
		return cveReservacion;
	}

	public void setCveReservacion(String cveReservacion) {
		this.cveReservacion = cveReservacion;
	}

	public int getCvePlataforma() {
		return cvePlataforma;
	}

	public void setCvePlataforma(int cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}

	public String getCveAgencia() {
		return cveAgencia;
	}

	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}

	public TipoHuespedEnum getTipoHuesped() {
		return tipoHuesped;
	}

	public void setTipoHuesped(TipoHuespedEnum tipoHuesped) {
		this.tipoHuesped = tipoHuesped;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellidos() {
		return apellidos;
	}

	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}

	public String getEdad() {
		return edad;
	}

	public void setEdad(String edad) {
		this.edad = edad;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getCveHabitacion() {
		return cveHabitacion;
	}

	public void setCveHabitacion(String cveHabitacion) {
		this.cveHabitacion = cveHabitacion;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public String toString(){

		StringBuffer buf = new StringBuffer();
		buf.append(" "+cveHuesped);
		buf.append(" "+cveReservacion);
		buf.append(" "+cvePlataforma);
		buf.append(" "+tipoHuesped.toInt());
		buf.append(" "+titulo);
		buf.append(" "+nombre);
		buf.append(" "+apellidos);
		buf.append(" "+edad);
		buf.append(" "+email);
		buf.append(" "+cveHabitacion);
		return buf.toString();
	}
}
