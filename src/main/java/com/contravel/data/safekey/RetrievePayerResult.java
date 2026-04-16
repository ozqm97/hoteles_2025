package com.contravel.data.safekey;

import com.contravel.data.safekey.RetrievePayer.Authentication;
import com.contravel.data.safekey.RetrievePayer.Device;
import com.contravel.data.safekey.RetrievePayer.Error;
import com.contravel.data.safekey.RetrievePayer.Order;
import com.contravel.data.safekey.RetrievePayer.Response;
import com.contravel.data.safekey.RetrievePayer.SourceOfFunds;
import com.contravel.data.safekey.RetrievePayer.Transaction;

public class RetrievePayerResult {
	private Authentication authentication;
	private String correlationId;
	private Device device;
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
	public Device getDevice() {
		return device;
	}
	public void setDevice(Device device) {
		this.device = device;
	}
	public String getMerchant() {
		return merchant;
	}
	public void setMerchant(String merchant) {
		this.merchant = merchant;
	}
	public Order getOrder() {
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public Response getResponse() {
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
		return "RetrievePayerResult [authentication=" + authentication + ", correlationId=" + correlationId
				+ ", device=" + device + ", merchant=" + merchant + ", order=" + order + ", response=" + response
				+ ", result=" + result + ", sourceOfFunds=" + sourceOfFunds + ", timeOfLastUpdate=" + timeOfLastUpdate
				+ ", timeOfRecord=" + timeOfRecord + ", transaction=" + transaction + ", version=" + version
				+ ", error=" + error + "]";
	}
	
}
