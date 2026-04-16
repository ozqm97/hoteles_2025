package com.contravel.data.safekey.RetrievePay;

public class Transaction {
	private Acquirer acquirer;
	private Double amount;
	private String authenticationStatus;
	private String currency;
	private String id;
	private String receipt;
	private String reference;
	private String source;
	private String stan;
	private String terminal;
	private String type;

	public Acquirer getAcquirer() {
		if(acquirer == null) {
			acquirer = new Acquirer();
		}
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

	public String getReceipt() {
		return receipt;
	}

	public void setReceipt(String receipt) {
		this.receipt = receipt;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getSource() {
		return source;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public String getStan() {
		return stan;
	}

	public void setStan(String stan) {
		this.stan = stan;
	}

	public String getTerminal() {
		return terminal;
	}

	public void setTerminal(String terminal) {
		this.terminal = terminal;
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
				+ authenticationStatus + ", currency=" + currency + ", id=" + id + ", receipt=" + receipt
				+ ", reference=" + reference + ", source=" + source + ", stan=" + stan + ", terminal=" + terminal
				+ ", type=" + type + "]";
	}

	public class Acquirer {
		private String batch;
		private String id;
		private String merchantId;

		public String getBatch() {
			return batch;
		}

		public void setBatch(String batch) {
			this.batch = batch;
		}

		public String getId() {
			return id;
		}

		public void setId(String id) {
			this.id = id;
		}

		public String getMerchantId() {
			return merchantId;
		}

		public void setMerchantId(String merchantId) {
			this.merchantId = merchantId;
		}

		@Override
		public String toString() {
			return "Acquirer [batch=" + batch + ", id=" + id + ", merchantId=" + merchantId + "]";
		}

	}
}
