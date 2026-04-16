package com.contravel.data.safekey.RetrievePayer;

public class _3DSecure {
	private String acsEci;
	private String authenticationToken;
	private String transactionId;
	
	public String getAcsEci() {
		return acsEci;
	}
	public void setAcsEci(String acsEci) {
		this.acsEci = acsEci;
	}
	public String getAuthenticationToken() {
		return authenticationToken;
	}
	public void setAuthenticationToken(String authenticationToken) {
		this.authenticationToken = authenticationToken;
	}
	public String getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(String transactionId) {
		this.transactionId = transactionId;
	}
	@Override
	public String toString() {
		return "_3DSecure [acsEci=" + acsEci + ", authenticationToken=" + authenticationToken + ", transactionId="
				+ transactionId + "]";
	}
	
	
}
