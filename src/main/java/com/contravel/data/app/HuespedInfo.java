package com.contravel.data.app;

import java.util.List;

import com.contravel.data.SearchVo;

public class HuespedInfo {

	private String nombre;
	private String apellido;
	private String email;
	private String titulo;
	private String emailAgencia;
	private SearchVo search;
	private int edad;
	private String formaPago;
	private String telefono;
	private String refAgencia;
	private PoliticaCanBean politicaCanc;
	private List<CuartoTipo> cuartoHuesped;
	
	//en caso de necesitar pasar datos adicionales
	private Object dataExtra;
	
	//TODO parche , rompe la logica solicitado 13-marzo-2019 , forma de pago Deposito/transferencia
	private PaymentData payment;
	
	public HuespedInfo(String nombre, String apellido, String email, String titulo){
		this.nombre = nombre;
		this.apellido = apellido;
		this.email = email;
		this.titulo = titulo;
	}
	
	public String getFormaPago() {
		return formaPago;
	}

	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}

	public HuespedInfo(){
		
	}
	
	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getEmailAgencia() {
		return emailAgencia;
	}

	public void setEmailAgencia(String emailAgencia) {
		this.emailAgencia = emailAgencia;
	}

	public SearchVo getSearch() {
		return search;
	}

	public void setSearch(SearchVo search) {
		this.search = search;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}

	public PoliticaCanBean getPoliticaCanc() {
		return politicaCanc;
	}

	public void setPoliticaCanc(PoliticaCanBean politicaCanc) {
		this.politicaCanc = politicaCanc;
	}

	public List<CuartoTipo> getCuartoHuesped() {
		return cuartoHuesped;
	}

	public void setCuartoHuesped(List<CuartoTipo> cuartoHuesped) {
		this.cuartoHuesped = cuartoHuesped;
	}

	public String getRefAgencia() {
		return refAgencia;
	}

	public void setRefAgencia(String refAgencia) {
		this.refAgencia = refAgencia;
	}

	public Object getDataExtra() {
		return dataExtra;
	}

	public void setDataExtra(Object dataExtra) {
		this.dataExtra = dataExtra;
	}

	public PaymentData getPayment() {
		return payment;
	}

	public void setPayment(PaymentData payment) {
		this.payment = payment;
	}
	
}
