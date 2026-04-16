package com.contravel.database.logic;

import java.util.Calendar;

public class PaymentReservationVo {
	
	private Calendar fecha;
	private String paymentType;
	private String claveReserv;
	private Integer platform;
	private Double netPrice;
	private Double agentPrice;
	private Double publicPrice;
	private Double bankCharge;
	private Double utilityContravel;
	private String propietarioTarjeta;
	
	public String getPropietarioTarjeta() {
		return propietarioTarjeta;
	}
	public void setPropietarioTarjeta(String propietarioTarjeta) {
		this.propietarioTarjeta = propietarioTarjeta;
	}
	public Calendar getFecha() {
		return fecha;
	}
	public void setFecha(Calendar fecha) {
		this.fecha = fecha;
	}
	public String getPaymentType() {
		return paymentType;
	}
	public void setPaymentType(String paymentType) {
		this.paymentType = paymentType;
	}
	public String getClaveReserv() {
		return claveReserv;
	}
	public void setClaveReserv(String claveReserv) {
		this.claveReserv = claveReserv;
	}
	public Integer getPlatform() {
		return platform;
	}
	public void setPlatform(Integer platform) {
		this.platform = platform;
	}
	public Double getNetPrice() {
		return netPrice;
	}
	public void setNetPrice(Double netPrice) {
		this.netPrice = netPrice;
	}
	public Double getAgentPrice() {
		return agentPrice;
	}
	public void setAgentPrice(Double agentPrice) {
		this.agentPrice = agentPrice;
	}
	public Double getPublicPrice() {
		return publicPrice;
	}
	public void setPublicPrice(Double publicPrice) {
		this.publicPrice = publicPrice;
	}
	public Double getBankCharge() {
		return bankCharge;
	}
	public void setBankCharge(Double bankCharge) {
		this.bankCharge = bankCharge;
	}
	public Double getUtilityContravel() {
		return utilityContravel;
	}
	public void setUtilityContravel(Double utilityContravel) {
		this.utilityContravel = utilityContravel;
	}
}
