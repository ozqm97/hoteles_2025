package com.contravel.data.safekey.operationPay;

public class Order {
	private Double amount;
	private String currency;
	private String reference;
	public Double getAmount() {
		return amount;
	}
	public void setAmount(Double amount) {
		this.amount = amount;
	}
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	public String getReference() {
		return reference;
	}
	public void setReference(String reference) {
		this.reference = reference;
	}
	@Override
	public String toString() {
		return "Order [amount=" + amount + ", currency=" + currency + ", reference=" + reference + "]";
	}
	
}
