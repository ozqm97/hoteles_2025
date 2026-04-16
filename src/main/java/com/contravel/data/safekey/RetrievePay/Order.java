package com.contravel.data.safekey.RetrievePay;

public class Order {
	private Double amount;
	private String authenticationStatus;
	private Chargeback chargeback;
	private String creationTime;
	private String currency;
	private String id;
	private String lastUpdatedTime;
	private Double merchantAmount;
	private String merchantCategoryCode;
	private String merchantCurrency;
	private String reference;
	private String status;
	private Double totalAuthorizedAmount;
	private Double totalCapturedAmount;
	private Double totalRefundedAmount;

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

	public Chargeback getChargeback() {
		if(chargeback == null) {
			chargeback = new Chargeback();
		}
		return chargeback;
	}

	public void setChargeback(Chargeback chargeback) {
		this.chargeback = chargeback;
	}

	public String getCreationTime() {
		return creationTime;
	}

	public void setCreationTime(String creationTime) {
		this.creationTime = creationTime;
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

	public String getLastUpdatedTime() {
		return lastUpdatedTime;
	}

	public void setLastUpdatedTime(String lastUpdatedTime) {
		this.lastUpdatedTime = lastUpdatedTime;
	}

	public Double getMerchantAmount() {
		return merchantAmount;
	}

	public void setMerchantAmount(Double merchantAmount) {
		this.merchantAmount = merchantAmount;
	}

	public String getMerchantCategoryCode() {
		return merchantCategoryCode;
	}

	public void setMerchantCategoryCode(String merchantCategoryCode) {
		this.merchantCategoryCode = merchantCategoryCode;
	}

	public String getMerchantCurrency() {
		return merchantCurrency;
	}

	public void setMerchantCurrency(String merchantCurrency) {
		this.merchantCurrency = merchantCurrency;
	}

	public String getReference() {
		return reference;
	}

	public void setReference(String reference) {
		this.reference = reference;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Double getTotalAuthorizedAmount() {
		return totalAuthorizedAmount;
	}

	public void setTotalAuthorizedAmount(Double totalAuthorizedAmount) {
		this.totalAuthorizedAmount = totalAuthorizedAmount;
	}

	public Double getTotalCapturedAmount() {
		return totalCapturedAmount;
	}

	public void setTotalCapturedAmount(Double totalCapturedAmount) {
		this.totalCapturedAmount = totalCapturedAmount;
	}

	public Double getTotalRefundedAmount() {
		return totalRefundedAmount;
	}

	public void setTotalRefundedAmount(Double totalRefundedAmount) {
		this.totalRefundedAmount = totalRefundedAmount;
	}

	@Override
	public String toString() {
		return "Order [amount=" + amount + ", authenticationStatus=" + authenticationStatus + ", chargeback="
				+ chargeback + ", creationTime=" + creationTime + ", currency=" + currency + ", id=" + id
				+ ", lastUpdatedTime=" + lastUpdatedTime + ", merchantAmount=" + merchantAmount
				+ ", merchantCategoryCode=" + merchantCategoryCode + ", merchantCurrency=" + merchantCurrency
				+ ", reference=" + reference + ", status=" + status + ", totalAuthorizedAmount=" + totalAuthorizedAmount
				+ ", totalCapturedAmount=" + totalCapturedAmount + ", totalRefundedAmount=" + totalRefundedAmount + "]";
	}

	public class Chargeback {
		private Double amount;
		private String currency;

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

		@Override
		public String toString() {
			return "Chargeback [amount=" + amount + ", currency=" + currency + "]";
		}

	}
}
