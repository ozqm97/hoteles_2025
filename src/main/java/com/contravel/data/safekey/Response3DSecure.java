package com.contravel.data.safekey;

import com.contravel.data.BasicResponse;

public class Response3DSecure extends BasicResponse{
	
	public Response3DSecure(){
	}
	
	public Response3DSecure(Integer code, String desc) {
		super(code, desc);
	}

	private String urlAction;
	private String bankType;
	
	private String merchantId;
	private String merchantName;
	private String cert3D;
	private String merchantCity;
	
	//para safekey
	private String paReq;
	private String safeKeyId;
	
	//para PaySafeKey
	private String transactionId;
	private String orderId;
	private String card;
	private String cvv;
	private String month;
	private String year;

	public String getUrlAction() {
		return urlAction;
	}

	public void setUrlAction(String urlAction) {
		this.urlAction = urlAction;
	}

	public String getBankType() {
		return bankType;
	}

	public void setBankType(String bankType) {
		this.bankType = bankType;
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

	public String getCert3D() {
		return cert3D;
	}

	public void setCert3D(String cert3d) {
		cert3D = cert3d;
	}

	public String getMerchantCity() {
		return merchantCity;
	}

	public void setMerchantCity(String merchantCity) {
		this.merchantCity = merchantCity;
	}

	public String getPaReq() {
		return paReq;
	}

	public void setPaReq(String paReq) {
		this.paReq = paReq;
	}

	public String getSafeKeyId() {
		return safeKeyId;
	}

	public void setSafeKeyId(String safeKeyId) {
		this.safeKeyId = safeKeyId;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getCard() {
		return card;
	}

	public void setCard(String card) {
		this.card = card;
	}

	public String getCvv() {
		return cvv;
	}

	public void setCvv(String cvv) {
		this.cvv = cvv;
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

	@Override
	public String toString() {
		return "Response3DSecure [urlAction=" + urlAction + ", bankType=" + bankType + ", merchantId=" + merchantId
				+ ", merchantName=" + merchantName + ", cert3D=" + cert3D + ", merchantCity=" + merchantCity
				+ ", paReq=" + paReq + ", safeKeyId=" + safeKeyId + ", transactionId=" + transactionId + ", orderId="
				+ orderId + ", card=" + card + ", month=" + month + ", year=" + year + "]";
	}
	
}
