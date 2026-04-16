package com.contravel.data.safekey;

import com.contravel.data.safekey.RetrievePay.Authentication;
import com.contravel.data.safekey.RetrievePay.AuthorizationResponse;
import com.contravel.data.safekey.RetrievePay.Customer;
import com.contravel.data.safekey.RetrievePay.Device;
import com.contravel.data.safekey.RetrievePay.Order;
import com.contravel.data.safekey.RetrievePay.Response;
import com.contravel.data.safekey.RetrievePay.Risk;
import com.contravel.data.safekey.RetrievePay.SourceOfFunds;
import com.contravel.data.safekey.RetrievePay.Transaction;
import com.contravel.data.safekey.RetrievePay.Error;

public class RetrievePayResult {
	private Authentication authentication;
	private AuthorizationResponse authorizationResponse;
	private Customer customer;
	private Device device;
	private String gatewayEntryPoint;
	private String merchant;
	private Order order;
	private Response response;
	private String result;
	private Risk risk;
	private SourceOfFunds sourceOfFunds;
	private String timeOfLastUpdate;
	private String timeOfRecord;
	private Transaction transaction;
	private String version;
	private Error error;

	public Authentication getAuthentication() {
		if (authentication == null) {
			authentication = new Authentication();
		}
		return authentication;
	}

	public void setAuthentication(Authentication authentication) {
		this.authentication = authentication;
	}

	public AuthorizationResponse getAuthorizationResponse() {
		if (authorizationResponse == null) {
			authorizationResponse = new AuthorizationResponse();
		}
		return authorizationResponse;
	}

	public void setAuthorizationResponse(AuthorizationResponse authorizationResponse) {
		this.authorizationResponse = authorizationResponse;
	}

	public Customer getCustomer() {
		if (customer == null) {
			customer = new Customer();
		}
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Device getDevice() {
		if (device == null) {
			device = new Device();
		}
		return device;
	}

	public void setDevice(Device device) {
		this.device = device;
	}

	public String getGatewayEntryPoint() {
		return gatewayEntryPoint;
	}

	public void setGatewayEntryPoint(String gatewayEntryPoint) {
		this.gatewayEntryPoint = gatewayEntryPoint;
	}

	public String getMerchant() {
		return merchant;
	}

	public void setMerchant(String merchant) {
		this.merchant = merchant;
	}

	public Order getOrder() {
		if (order == null) {
			order = new Order();
		}
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public Response getResponse() {
		if (response == null) {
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

	public Risk getRisk() {
		if (risk == null) {
			risk = new Risk();
		}
		return risk;
	}

	public void setRisk(Risk risk) {
		this.risk = risk;
	}

	public SourceOfFunds getSourceOfFunds() {
		if (sourceOfFunds == null) {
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
		if (transaction == null) {
			transaction = new Transaction();
		}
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
		return "RetrievePayResult [authentication=" + authentication + ", authorizationResponse="
				+ authorizationResponse + ", customer=" + customer + ", device=" + device + ", gatewayEntryPoint="
				+ gatewayEntryPoint + ", merchant=" + merchant + ", order=" + order + ", response=" + response
				+ ", result=" + result + ", risk=" + risk + ", sourceOfFunds=" + sourceOfFunds + ", timeOfLastUpdate="
				+ timeOfLastUpdate + ", timeOfRecord=" + timeOfRecord + ", transaction=" + transaction + ", version="
				+ version + ", error=" + error + "]";
	}

}
