package com.contravel.data.safekey.RetrievePay;

public class AuthorizationResponse {
	private String posData;
	private String transactionIdentifier;

	public String getPosData() {
		return posData;
	}

	public void setPosData(String posData) {
		this.posData = posData;
	}

	public String getTransactionIdentifier() {
		return transactionIdentifier;
	}

	public void setTransactionIdentifier(String transactionIdentifier) {
		this.transactionIdentifier = transactionIdentifier;
	}

	@Override
	public String toString() {
		return "AuthorizationResponse [posData=" + posData + ", transactionIdentifier=" + transactionIdentifier + "]";
	}

}
