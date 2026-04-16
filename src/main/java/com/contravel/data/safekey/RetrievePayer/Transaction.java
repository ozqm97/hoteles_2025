package com.contravel.data.safekey.RetrievePayer;

public class Transaction {
	private Acquirer acquirer;
	private Double amount;
	private String authenticationStatus;
	private String currency;
	private String id;
	private String type;

	public Acquirer getAcquirer() {
		return acquirer;
	}

	public void setAcquirer(Acquirer acquirer) {
		this.acquirer = acquirer;
	}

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
		return "Transaction [acquirer=" + acquirer + ", amount=" + amount + ", authenticationStatus="
				+ authenticationStatus + ", currency=" + currency + ", id=" + id + ", type=" + type + "]";
	}

	public class Acquirer {
		private String merchantId;

		public String getMerchantId() {
			return merchantId;
		}

		public void setMerchantId(String merchantId) {
			this.merchantId = merchantId;
		}

		@Override
		public String toString() {
			return "Acquirer [merchantId=" + merchantId + "]";
		}
		
	}
}
