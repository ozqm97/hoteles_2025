package com.contravel.database.logic;

import java.io.Serializable;
import java.util.Date;
import java.util.Map;

import com.contravel.utils.BasicFunctions;

public class HConReservationsVo implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private String cveReservacion;
	private Integer cvePlataforma;
	private String cveExterna;
	private String cveUsuario;
	private String cveAgencia;
	private String refAgencia;
	private String nomAgencia;
	private Date fchReservacion;
	private String fchReservacionStr;
	private Date fchCheckin;
	private Date fchCheckout;
	private String fchCheckinString;
	private String fchCheckoutString;
	private String cveHotel;
	private String nomHotel;
	private Integer nochesTotales;
	private String precioTotal;
	private String precioNeto;
	private String pagoAgencia;
	private String precioResponse;
	private String availStatus;
	private String currency;
	private double comision;
	private double comisionCliente;
	private StatusReservaEnum statusReserva;
	private String formaPago;
	private String destino;
	private String pais;
	
	private Map<String, String> params;

	private Double precioTotalMx;
	
	private String pagoAgenciaMx;
	
	private String precioPaypal;
	
	private String precioMercadop;
	
	private String precioPaypalAgencia;
	
	private String precioMercadopAgencia;
	
	public String getCveReservacion() {
		return cveReservacion;
	}



	public void setCveReservacion(String cveReservacion) {
		this.cveReservacion = cveReservacion;
	}



	public Integer getCvePlataforma() {
		return cvePlataforma;
	}



	public void setCvePlataforma(Integer cvePlataforma) {
		this.cvePlataforma = cvePlataforma;
	}



	public String getCveUsuario() {
		return cveUsuario;
	}



	public void setCveUsuario(String cveUsuario) {
		this.cveUsuario = cveUsuario;
	}



	public String getCveAgencia() {
		return cveAgencia;
	}



	public void setCveAgencia(String cveAgencia) {
		this.cveAgencia = cveAgencia;
	}



	public Date getFchReservacion() {
		return fchReservacion;
	}



	public void setFchReservacion(Date fchReservacion) {
		this.fchReservacion = fchReservacion;
	}



	public String getCveHotel() {
		return cveHotel;
	}



	public void setCveHotel(String cveHotel) {
		this.cveHotel = cveHotel;
	}



	public String getNomHotel() {
		return nomHotel;
	}



	public void setNomHotel(String nomHotel) {
		this.nomHotel = nomHotel;
	}



	public Date getFchCheckin() {
		return fchCheckin;
	}



	public void setFchCheckin(Date fchCheckin) {
		this.fchCheckin = fchCheckin;
	}



	public Date getFchCheckout() {
		return fchCheckout;
	}



	public void setFchCheckout(Date fchCheckout) {
		this.fchCheckout = fchCheckout;
	}



	public String getFchCheckinString() {
		return fchCheckinString;
	}



	public void setFchCheckinString(String fchCheckinString) {
		this.fchCheckinString = fchCheckinString;
	}



	public String getFchCheckoutString() {
		return fchCheckoutString;
	}



	public void setFchCheckoutString(String fchCheckoutString) {
		this.fchCheckoutString = fchCheckoutString;
	}



	public Integer getNochesTotales() {
		return nochesTotales;
	}



	public void setNochesTotales(Integer nochesTotales) {
		this.nochesTotales = nochesTotales;
	}



	public String getPrecioTotal() {
		return precioTotal;
	}



	public void setPrecioTotal(String precioTotal) {
		this.precioTotal = precioTotal;
	}


	public Double getPrecioTotalMx() {
		return precioTotalMx;
	}



	public String getFormaPago() {
		return formaPago;
	}



	public void setFormaPago(String formaPago) {
		this.formaPago = formaPago;
	}



	public void setPrecioTotalMx(Double precioTotalMx) {
		this.precioTotalMx = precioTotalMx;
	}



	public String getAvailStatus() {
		return availStatus;
	}



	public void setAvailStatus(String availStatus) {
		this.availStatus = availStatus;
	}



	public String getCurrency() {
		return currency;
	}



	public void setCurrency(String currency) {
		if(currency != null){
			if(currency.equalsIgnoreCase("PE")){
				this.currency = "MXN";
			}else if(currency.equalsIgnoreCase("DO")){
				this.currency = "USD";
			}else{
				this.currency = currency;
			}
		}
	}



	public StatusReservaEnum getStatusReserva() {
		return statusReserva;
	}
	
	public String getStatusReservaStr(){
		return statusReserva.toString();
	}



	public String getPrecioNeto() {
		return precioNeto;
	}



	public void setPrecioNeto(String precioNeto) {
		this.precioNeto = precioNeto;
	}



	public String getPagoAgencia() {
		return pagoAgencia;
	}



	public void setPagoAgencia(String pagoAgencia) {
		this.pagoAgencia = pagoAgencia;
	}



	public String getPrecioResponse() {
		return precioResponse;
	}



	public void setPrecioResponse(String precioResponse) {
		this.precioResponse = precioResponse;
	}



	public void setStatusReserva(StatusReservaEnum statusReserva) {
		this.statusReserva = statusReserva;
	}



	public double getComision() {
		return comision;
	}



	public void setComision(double comision) {
		this.comision = comision;
	}
	
	public double getComisionCliente() {
		return comisionCliente;
	}



	public void setComisionCliente(double comisionCliente) {
		this.comisionCliente = comisionCliente;
	}

	public Double comisionContravel = null;
	
	public Double getComisionContravel(){
		if(comisionContravel == null){
			comisionContravel = BasicFunctions.getDecimal(2, Double.parseDouble(pagoAgencia) - Double.parseDouble(precioNeto));
		}
		return comisionContravel;
	}


	public Map<String, String> getParams() {
		return params;
	}



	public void setParams(Map<String,String> params) {
		this.params = params;
	}

	public String getNomAgencia() {
		return nomAgencia;
	}



	public void setNomAgencia(String nomAgencia) {
		this.nomAgencia = nomAgencia;
	}



	public boolean isPaid(){
		if(statusReserva == StatusReservaEnum.STATUS_PAID){
			return true;
		}else{
			return false;
		}
	}


	public String getDestino() {
		if(params!=null && !params.isEmpty()){
			String ciudad = params.get("CiudadNombre");
			if(ciudad!=null && !ciudad.isEmpty()){
				return ciudad;
			}else{
				return destino;
			}
		}
		return destino;
	}
	
	public String getReferencia(){
		if(params!=null && !params.isEmpty() && params.get("REF_AG")!=null){
			String ref = params.get("REF_AG");
			if(ref!=null && !ref.isEmpty()){
				return ref;
			}
		}else{
			return refAgencia;
		}
		return null;
	}



	public void setDestino(String destino) {
		this.destino = destino;
	}



	public String getPagoAgenciaMx() {
		return pagoAgenciaMx;
	}
	public void setPagoAgenciaMx(String pagoAgenciaMx) {
		this.pagoAgenciaMx = pagoAgenciaMx;
	}
	public String getPrecioPaypal() {
		return precioPaypal;
	}
	public void setPrecioPaypal(String precioPaypal) {
		this.precioPaypal = precioPaypal;
	}
	public String getPrecioMercadop() {
		return precioMercadop;
	}
	public void setPrecioMercadop(String precioMercadop) {
		this.precioMercadop = precioMercadop;
	}
	public String getPrecioPaypalAgencia() {
		return precioPaypalAgencia;
	}
	public void setPrecioPaypalAgencia(String precioPaypalAgencia) {
		this.precioPaypalAgencia = precioPaypalAgencia;
	}

	public String getPrecioMercadopAgencia() {
		return precioMercadopAgencia;
	}

	public void setPrecioMercadopAgencia(String precioMercadopAgencia) {
		this.precioMercadopAgencia = precioMercadopAgencia;
	}
	
	public String getFchReservacionStr() {
		return fchReservacionStr;
	}



	public void setFchReservacionStr(String fchReservacionStr) {
		this.fchReservacionStr = fchReservacionStr;
	}



	public String getRefAgencia() {
		return refAgencia;
	}



	public void setRefAgencia(String refAgencia) {
		this.refAgencia = refAgencia;
	}



	public String getPais() {
		return pais;
	}



	public void setPais(String pais) {
		this.pais = pais;
	}



	public String getCveExterna() {
		return cveExterna;
	}



	public void setCveExterna(String cveExterna) {
		this.cveExterna = cveExterna;
	}



	public String toString(){

		StringBuffer buf = new StringBuffer();
		buf.append(" "+cveUsuario);
		buf.append(" "+cveAgencia);
		buf.append(" "+statusReserva);
		buf.append(" "+fchReservacion);
		buf.append(" "+fchCheckin);
		buf.append(" "+fchCheckout);
		buf.append(" "+cveHotel);
		buf.append(" "+nomHotel);
		buf.append(" "+nochesTotales);
		buf.append(" "+precioTotal);
		buf.append(" "+availStatus);
		buf.append(" "+currency);
		buf.append(" "+comision);
		buf.append(" "+comisionCliente);
		return buf.toString();
	}
}
