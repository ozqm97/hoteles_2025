package com.contravel.data.safekey.operationPay;

public class Authentication {
	private String transactionId;

	public String getTransactionId() {
		return transactionId;
	}

	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}

	@Override
	public String toString() {
		return "Authentication [transactionId=" + transactionId + "]";
	}
	
}
