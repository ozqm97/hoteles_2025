package com.contravel.data.app;

import java.io.Serializable;
import java.util.Map;

import org.apache.log4j.Logger;

import com.contravel.database.firmas.FirmasEstadoVo;

public class PaymentData implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -5575016439029713902L;
	public static final Logger logger = Logger.getLogger(PaymentData.class);
	
	private String type; //PD, *DT, PC , *CPC , PT
	private String payer;
	private String typeCard; //CR -> CREDITO, DB -> DEBITO
	
	//firma en expediente
	private String cardTypeFirma = "SIN_FIRMA";
	
	private String bankType; // VISA, MC, AX
	private String creditCard;
	private String month;
	private String year;
	private String holderName;
	private String cvv;
	private Double precioBase;
	private Double cargoServicio;
	private Double iva;
	private Double precioTotal;
	
	private String merchantId;
	private String merchantName;
	private String xid;
	private String eci;
	private String cavv;
	private String status3D;
	private String refCliente;
	
	private String firstName;
	private String lastName;
	private String street;
	private String streetNumber;
	private String streetCol;
	private String streetDel;
	private String city;
	private FirmasEstadoVo state;
	private String country;
	private String phoneNumber;
	private String postalCode;
	private String email;
	private FirmasData firma;
	private String accountNumber;
	private String referenceCode;
	private String currency = "MXN";
	private String orderId;
	
	private String cyberRespId;
	
	private String referenciaPago;
	
	private boolean cardPaymentSuccess;
	
	private boolean testMode;
	
	private String urlResp;
	
	//validadores
	private boolean _3dSecure;
	private boolean cybersource = true;
	private boolean safekey = false;
	
	
	//para amex
	private String transactionId;
	private String safeKeyId;
	
	private Map<String, Integer> installmentsMap;
	private Integer installments = 1;
	private boolean showInstallments;
	
	//valores Soberon
	private String typeContravel = "CONFIRMACION";
	private String montoContravel;
	
	public void set3dSecure(boolean _3dSecure){
		this._3dSecure = _3dSecure;
	}
	
	public boolean is3dSecure(){
		return _3dSecure;
	}
	
	public boolean isCybersource() {
		return cybersource;
	}

	public void setCybersource(boolean cybersource) {
		this.cybersource = cybersource;
	}
	
	public String getType() {
		return type;
	}
	public void setType(String type) {
		logger.debug("SetType:"+type);
		this.type = type;
	}
	public String getCreditCard() {
		return creditCard;
	}
	public void setCreditCard(String creditCard) {
		this.creditCard = creditCard;
	}
	public String getCreditCardNoSpace(){
		if(this.creditCard!=null){
			return this.creditCard.replace(" ", "");
		}else{
			return "";
		}
	}
	public String getMonth() {
		return month;
	}
	public void setMonth(String month) {
		this.month = month;
	}
	public String getYear() {
		return year;
	}
	public void setYear(String year) {
		this.year = year;
	}
	public String getHolderName() {
		return holderName;
	}
	public void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	public String getCvv() {
		return cvv;
	}
	public void setCvv(String cvv) {
		this.cvv = cvv;
	}
	public String getBankType() {
		return bankType;
	}
	public void setBankType(String bankType) {
		this.bankType = bankType;
	}
	public String getPayer() {
		return payer;
	}
	public void setPayer(String payer) {
		this.payer = payer;
	}
	public Double getPrecioBase() {
		return precioBase;
	}
	public void setPrecioBase(Double precioBase) {
		this.precioBase = precioBase;
	}
	public Double getCargoServicio() {
		return cargoServicio;
	}
	public void setCargoServicio(Double cargoServicio) {
		this.cargoServicio = cargoServicio;
	}
	public Double getIva() {
		return iva;
	}
	public void setIva(Double iva) {
		this.iva = iva;
	}
	
	public Double getCargoBancario(){
		return this.cargoServicio + this.iva;
	}
	
	public Double getPrecioTotal() {
		return precioTotal;
		//return 5.0;
	}
	public void setPrecioTotal(Double precioTotal) {
		this.precioTotal = precioTotal;
	}
	public String getMerchantId() {
		return merchantId;
	}
	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}
	public String getMerchantName() {
		return merchantName;
	}
	public void setMerchantName(String merchantName) {
		this.merchantName = merchantName;
	}
	public String getXid() {
		return xid;
	}
	public void setXid(String xid) {
		this.xid = xid;
	}
	public String getEci() {
		return eci;
	}
	public void setEci(String eci) {
		this.eci = eci;
	}
	public String getCavv() {
		return cavv;
	}
	public void setCavv(String cavv) {
		this.cavv = cavv;
	}
	public String getStatus3D() {
		return status3D;
	}
	public void setStatus3D(String status3d) {
		status3D = status3d;
	}
	public String getRefCliente() {
		return refCliente;
	}
	public void setRefCliente(String refCliente) {
		this.refCliente = refCliente;
	}
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getStreetNumber() {
		return streetNumber;
	}
	public void setStreetNumber(String streetNumber) {
		this.streetNumber = streetNumber;
	}
	public String getStreetCol() {
		return streetCol;
	}
	public void setStreetCol(String streetCol) {
		this.streetCol = streetCol;
	}
	public String getStreetDel() {
		return streetDel;
	}
	public void setStreetDel(String streetDel) {
		this.streetDel = streetDel;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public FirmasEstadoVo getState() {
		return state;
	}
	public void setState(FirmasEstadoVo state) {
		this.state = state;
	}
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	public String getPhoneNumber() {
		return phoneNumber;
	}
	public void setPhoneNumber(String phoneNumber) {
		this.phoneNumber = phoneNumber;
	}
	public String getPostalCode() {
		return postalCode;
	}
	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}
	public String getReferenceCode() {
		return referenceCode;
	}
	public void setReferenceCode(String referenceCode) {
		this.referenceCode = referenceCode;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getOrderId() {
		return orderId;
	}
	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}
	public FirmasData getFirma() {
		return firma;
	}
	public void setFirma(FirmasData firma) {
		this.firma = firma;
	}
	public String getReferenciaPago() {
		return referenciaPago;
	}
	public void setReferenciaPago(String referenciaPayworks) {
		this.referenciaPago = referenciaPayworks;
	}
	public String getCardTypeFirma() {
		return cardTypeFirma;
	}
	public void setCardTypeFirma(String cardTypeFirma) {
		this.cardTypeFirma = cardTypeFirma;
	}
	
	public boolean isPagoConFirma(){
		return ("CON_FIRMA".equals(cardTypeFirma) || "CON_FIRMA_AG".equals(cardTypeFirma));
	}

	public boolean isTestMode() {
		return testMode;
	}

	public void setTestMode(boolean testMode) {
		this.testMode = testMode;
	}

	public String getCyberRespId() {
		return cyberRespId;
	}

	public void setCyberRespId(String cyberRespId) {
		this.cyberRespId = cyberRespId;
	}

	public String getUrlResp() {
		return urlResp;
	}

	public void setUrlResp(String urlResp) {
		this.urlResp = urlResp;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public boolean isCardPaymentSuccess() {
		return cardPaymentSuccess;
	}

	public void setCardPaymentSuccess(boolean cardPaymentSuccess) {
		this.cardPaymentSuccess = cardPaymentSuccess;
	}

	public boolean isSafekey() {
		return safekey;
	}

	public void setSafekey(boolean safekey) {
		this.safekey = safekey;
	}

	public String getSafeKeyId() {
		return safeKeyId;
	}

	public void setSafeKeyId(String safeKeyId) {
		this.safeKeyId = safeKeyId;
	}

	public Integer getInstallments() {
		return installments;
	}

	public void setInstallments(Integer installments) {
		this.installments = installments;
	}

	public boolean isShowInstallments() {
		return showInstallments;
	}

	public void setShowInstallments(boolean showInstallments) {
		this.showInstallments = showInstallments;
	}

	public Map<String, Integer> getInstallmentsMap() {
		return installmentsMap;
	}

	public void setInstallmentsMap(Map<String, Integer> installmentsMap) {
		this.installmentsMap = installmentsMap;
	}

	public String getMontoContravel() {
		return montoContravel;
	}

	public void setMontoContravel(String montoContravel) {
		this.montoContravel = montoContravel;
	}
	

	public String getTypeCard() {
		return typeCard;
	}

	public void setTypeCard(String typeCard) {
		this.typeCard = typeCard;
	}

	public String getTypeContravel() {
		return typeContravel;
	}

	public void setTypeContravel(String typeContravel) {
		this.typeContravel = typeContravel;
	}

	@Override
	public String toString() {
		return "PaymentData [type=" + type + ", payer=" + payer + ", typeCard=" + typeCard + ", cardTypeFirma="
				+ cardTypeFirma + ", bankType=" + bankType + ", creditCard=" + creditCard + ", month=" + month
				+ ", year=" + year + ", holderName=" + holderName + ", cvv=" + cvv + ", precioBase=" + precioBase
				+ ", cargoServicio=" + cargoServicio + ", iva=" + iva + ", precioTotal=" + precioTotal + ", merchantId="
				+ merchantId + ", merchantName=" + merchantName + ", xid=" + xid + ", eci=" + eci + ", cavv=" + cavv
				+ ", status3D=" + status3D + ", refCliente=" + refCliente + ", firstName=" + firstName + ", lastName="
				+ lastName + ", street=" + street + ", streetNumber=" + streetNumber + ", streetCol=" + streetCol
				+ ", streetDel=" + streetDel + ", city=" + city + ", state=" + state + ", country=" + country
				+ ", phoneNumber=" + phoneNumber + ", postalCode=" + postalCode + ", email=" + email + ", firma="
				+ firma + ", accountNumber=" + accountNumber + ", referenceCode=" + referenceCode + ", currency="
				+ currency + ", orderId=" + orderId + ", cyberRespId=" + cyberRespId + ", referenciaPago="
				+ referenciaPago + ", cardPaymentSuccess=" + cardPaymentSuccess + ", testMode=" + testMode
				+ ", urlResp=" + urlResp + ", _3dSecure=" + _3dSecure + ", cybersource=" + cybersource + ", safekey="
				+ safekey + ", transactionId=" + transactionId + ", safeKeyId=" + safeKeyId + ", installmentsMap="
				+ installmentsMap + ", installments=" + installments + ", showInstallments=" + showInstallments
				+ ", typeContravel=" + typeContravel + ", montoContravel=" + montoContravel + "]";
	}
	
}
	
