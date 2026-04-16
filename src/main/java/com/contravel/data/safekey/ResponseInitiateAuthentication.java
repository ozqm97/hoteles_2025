package com.contravel.data.safekey;

import com.contravel.data.BasicResponse;

public class ResponseInitiateAuthentication extends BasicResponse {

	public ResponseInitiateAuthentication() {
	}

	public ResponseInitiateAuthentication(Integer code, String desc) {
		super(code, desc);
	}

	private String correlationId;
	private String merchantId;
	private String orderId;
	private String transactionId;
	private String brand;
	private String bankType;

	public String getCorrelationId() {
		return correlationId;
	}

	public void setCorrelationId(String correlationId) {
		this.correlationId = correlationId;
	}

	public String getMerchantId() {
		return merchantId;
	}

	public void setMerchantId(String merchantId) {
		this.merchantId = merchantId;
	}

	public String getOrderId() {
		return orderId;
	}

	public void setOrderId(String orderId) {
		this.orderId = orderId;
	}

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getBankType() {
		return bankType;
	}

	public void setBankType(String bankType) {
		this.bankType = bankType;
	}

	@Override
	public String toString() {
		return "ResponseInitiateAuthentication [correlationId=" + correlationId + ", merchantId=" + merchantId
				+ ", orderId=" + orderId + ", transactionId=" + transactionId + ", brand=" + brand + "]";
	}

}
