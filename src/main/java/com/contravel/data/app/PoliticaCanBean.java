package com.contravel.data.app;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import com.contravel.utils.BasicFunctions;

public class PoliticaCanBean {
	
	private String fecha;
	private int diasAntelacion;
	private String horasAntelacion;
	private int nochesGasto;
	private String porcentajeGasto;
	private String mensajeCanc;
	private String mensajeDesCan;
	private boolean entraEnGastos;
	private boolean validaParaReserv;
	private String causaInvalida;
	private String fechaLimite;
	private Date fechaLimiteDate;
	private boolean validaCredito;
	private boolean validaFechaLimite;
	private String mensajePagoLimite;
	private List<String> observacionesHotel;
	
	private boolean validarReservaCAA;
	
	//para lci
	private Date bookExpirationDate;
	
	public String getFecha() {
		return fecha;
	}
	public void setFecha(String fecha) {
		this.fecha = fecha;
	}
	public int getDiasAntelacion() {
		return diasAntelacion;
	}
	public void setDiasAntelacion(int diasAntelacion) {
		this.diasAntelacion = diasAntelacion;
	}
	public String getHorasAntelacion() {
		return horasAntelacion;
	}
	public void setHorasAntelacion(String horasAntelacion) {
		this.horasAntelacion = horasAntelacion;
	}
	public int getNochesGasto() {
		return nochesGasto;
	}
	public void setNochesGasto(int nochesGasto) {
		this.nochesGasto = nochesGasto;
	}
	public String getPorcentajeGasto() {
		return porcentajeGasto;
	}
	public void setPorcentajeGasto(String porcentajeGasto) {
		this.porcentajeGasto = porcentajeGasto;
	}
	public String getMensajeCanc() {
		return mensajeCanc;
	}
	public void setMensajeCanc(String mensajeCanc) {
		this.mensajeCanc = mensajeCanc;
	}
	
	
	public String getMensajeDesCan() {
		return mensajeDesCan;
	}
	public void setMensajeDesCan(String mensajeDesCan) {
		this.mensajeDesCan = mensajeDesCan;
	}
	public boolean isEntraEnGastos() {
		return entraEnGastos;
	}
	public void setEntraEnGastos(boolean entraEnGastos) {
		this.entraEnGastos = entraEnGastos;
	}
	public boolean isValidaParaReserv() {
		return validaParaReserv;
	}
	public boolean isValidaCredito() {
		return validaCredito;
	}
	public void setValidaCredito(boolean validaCredito) {
		this.validaCredito = validaCredito;
	}
	public boolean isValidaFechaLimite() {
		return validaFechaLimite;
	}
	public void setValidaFechaLimite(boolean validaFechaLimite) {
		this.validaFechaLimite = validaFechaLimite;
	}
	public void setValidaParaReserv(boolean validaParaReserv) {
		this.validaParaReserv = validaParaReserv;
	}
	public String getCausaInvalida() {
		return causaInvalida;
	}
	public void setCausaInvalida(String causaInvalida) {
		this.causaInvalida = causaInvalida;
	}
	
	public String getFechaLimite() {
		if(fechaLimiteDate!=null){
			try {
				fechaLimite = BasicFunctions.dateToString(fechaLimiteDate, "dd-MMM-yyyy");
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		return fechaLimite;
	}
	public Date getFechaLimiteDate() {
		return fechaLimiteDate;
	}
	public void setFechaLimiteDate(Date fechaLimiteDate) {
		this.fechaLimiteDate = fechaLimiteDate;
	}
	public String getMensajePagoLimite() {
		
//		if(validaFechaLimite){
//			return "PAGO DE ACUERDO A FECHA LIMITE";
//		}else{
//			return "PAGO DE ACUERDO A FECHA LIMITE (OPCION VALIDA UNICAMENTE 5 DIAS ANTES DE LA FECHA LIMITE)";
//		}
		return mensajePagoLimite;
	}
	public void setMensajePagoLimite(String mensajePagoLimite) {
		this.mensajePagoLimite = mensajePagoLimite;
	}
	public boolean isValidarReservaCAA() {
		return validarReservaCAA;
	}
	public void setValidarReservaCAA(boolean validarReservaCAA) {
		this.validarReservaCAA = validarReservaCAA;
	}
	public List<String> getObservacionesHotel() {
		if(observacionesHotel==null){
			observacionesHotel = new ArrayList<String>();
		}
		return observacionesHotel;
	}
	public void setObservacionesHotel(List<String> observacionesHotel) {
		this.observacionesHotel = observacionesHotel;
	}
	public Date getBookExpirationDate() {
		return bookExpirationDate;
	}
	public void setBookExpirationDate(Date bookExpirationDate) {
		this.bookExpirationDate = bookExpirationDate;
	}
	@Override
    public boolean equals(Object object) {

        if (object != null && object instanceof PoliticaCanBean) {
        	PoliticaCanBean thing = (PoliticaCanBean) object;
            if (mensajeCanc==null) {
                return (thing.mensajeCanc == null);
            }
            else {
                return mensajeCanc.equalsIgnoreCase(thing.mensajeCanc)&&fecha.equals(thing.fecha);
            }
        }

        return false;
    }
}
