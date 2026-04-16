package com.contravel.data.safekey;

import com.contravel.data.safekey.Result3d.Authentication;
import com.contravel.data.safekey.Result3d.Error;
import com.contravel.data.safekey.Result3d.Order;
import com.contravel.data.safekey.Result3d.Response;
import com.contravel.data.safekey.Result3d.SourceOfFunds;
import com.contravel.data.safekey.Result3d.Transaction;

public class Retrieve3DResult {
	private Authentication authentication;
	private String correlationId;
	private String merchant;
	private Order order;
	private Response response;
	private String result;
	private SourceOfFunds sourceOfFunds;
	private String timeOfLastUpdate;
	private String timeOfRecord;
	private Transaction transaction;
	private String version;
	private Error error;
	
	public Authentication getAuthentication() {
		if(authentication == null) {
			authentication = new Authentication();
		}
		return authentication;
	}
	public void setAuthentication(Authentication authentication) {
		this.authentication = authentication;
	}
	public String getCorrelationId() {
		return correlationId;
	}
	public void setCorrelationId(String correlationId) {
		this.correlationId = correlationId;
	}

	public String getMerchant() {
		return merchant;
	}
	public void setMerchant(String merchant) {
		this.merchant = merchant;
	}
	public Order getOrder() {
		if(order == null) {
			order = new Order();
		}
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public Response getResponse() {
		if(response == null) {
			response = new Response();
		}
		return response;
	}
	public void setResponse(Response response) {
		this.response = response;
	}
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public SourceOfFunds getSourceOfFunds() {
		if(sourceOfFunds == null) {
			sourceOfFunds = new SourceOfFunds();
		}
		return sourceOfFunds;
	}
	public void setSourceOfFunds(SourceOfFunds sourceOfFunds) {
		this.sourceOfFunds = sourceOfFunds;
	}
	public String getTimeOfLastUpdate() {
		return timeOfLastUpdate;
	}
	public void setTimeOfLastUpdate(String timeOfLastUpdate) {
		this.timeOfLastUpdate = timeOfLastUpdate;
	}
	public String getTimeOfRecord() {
		return timeOfRecord;
	}
	public void setTimeOfRecord(String timeOfRecord) {
		this.timeOfRecord = timeOfRecord;
	}
	public Transaction getTransaction() {
		return transaction;
	}
	public void setTransaction(Transaction transaction) {
		this.transaction = transaction;
	}
	public String getVersion() {
		return version;
	}
	public void setVersion(String version) {
		this.version = version;
	}
	
	public Error getError() {
		return error;
	}
	public void setError(Error error) {
		this.error = error;
	}
	@Override
	public String toString() {
		return "Retrieve3DResult [authentication=" + authentication + ", correlationId=" + correlationId + ", merchant="
				+ merchant + ", order=" + order + ", response=" + response + ", result=" + result + ", sourceOfFunds="
				+ sourceOfFunds + ", timeOfLastUpdate=" + timeOfLastUpdate + ", timeOfRecord=" + timeOfRecord
				+ ", transaction=" + transaction + ", version=" + version + ", error=" + error + "]";
	}
	
	
	
}
