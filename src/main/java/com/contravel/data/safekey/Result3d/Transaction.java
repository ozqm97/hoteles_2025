package com.contravel.data.safekey.Result3d;

public class Transaction {

	private Double amount;
	private String authenticationStatus;
	private String currency;
	private String id;
	private String type;

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	public String getAuthenticationStatus() {
		return authenticationStatus;
	}

	public void setAuthenticationStatus(String authenticationStatus) {
		this.authenticationStatus = authenticationStatus;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@Override
	public String toString() {
		return "Transaction [amount=" + amount + ", authenticationStatus=" + authenticationStatus + ", currency="
				+ currency + ", id=" + id + ", type=" + type + "]";
	}


}
