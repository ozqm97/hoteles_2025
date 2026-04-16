package com.contravel.data.safekey.Result3d;

public class Order {
	
	private String authenticationStatus;
	private String creationTime;
	private String currency;
	private String id;
	private String lastUpdatedTime;
	private String merchantCategoryCode;
	private String status;
	private Double totalAuthorizedAmount;
	private Double totalCapturedAmount;
	private Double totalRefundedAmount;

	public String getAuthenticationStatus() {
		return authenticationStatus;
	}

	public void setAuthenticationStatus(String authenticationStatus) {
		this.authenticationStatus = authenticationStatus;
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

	public String getMerchantCategoryCode() {
		return merchantCategoryCode;
	}

	public void setMerchantCategoryCode(String merchantCategoryCode) {
		this.merchantCategoryCode = merchantCategoryCode;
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
		return "Order [authenticationStatus=" + authenticationStatus + ", creationTime=" + creationTime + ", currency="
				+ currency + ", id=" + id + ", lastUpdatedTime=" + lastUpdatedTime + ", merchantCategoryCode="
				+ merchantCategoryCode + ", status=" + status + ", totalAuthorizedAmount=" + totalAuthorizedAmount
				+ ", totalCapturedAmount=" + totalCapturedAmount + ", totalRefundedAmount=" + totalRefundedAmount + "]";
	}
	
	
}
