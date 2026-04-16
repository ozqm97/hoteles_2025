package com.contravel.data.safekey;

import com.contravel.data.safekey.authenticationPayer.Authentication;
import com.contravel.data.safekey.authenticationPayer.Billing;
import com.contravel.data.safekey.authenticationPayer.Customer;
import com.contravel.data.safekey.authenticationPayer.Device;
import com.contravel.data.safekey.authenticationPayer.Order;
import com.contravel.data.safekey.authenticationPayer.SourceOfFunds;

public class AuthenticationPayer {
	private Authentication authentication;
	private String correlationId;
	private Device device;
	private Order order;
	private SourceOfFunds sourceOfFunds;
	private Customer customer;
	private Billing billing;
	private String apiOperation;

	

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

	public Device getDevice() {
		if (device == null) {
			device = new Device();
		}
		return device;
	}

	public void setDevice(Device device) {
		this.device = device;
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

	public SourceOfFunds getSourceOfFunds() {
		if (sourceOfFunds == null) {
			sourceOfFunds = new SourceOfFunds();
		}
		return sourceOfFunds;
	}

	public void setSourceOfFunds(SourceOfFunds sourceOfFunds) {
		this.sourceOfFunds = sourceOfFunds;
	}

	public Customer getCustomer() {
		if(customer == null) {
			customer = new Customer();
		}
		return customer;
	}

	public void setCustomer(Customer customer) {
		this.customer = customer;
	}

	public Billing getBilling() {
		if(billing == null) {
			billing = new Billing();
		}
		return billing;
	}

	public void setBilling(Billing billing) {
		this.billing = billing;
	}

	public String getApiOperation() {
		return apiOperation;
	}

	public void setApiOperation(String apiOperation) {
		this.apiOperation = apiOperation;
	}

	@Override
	public String toString() {
		return "AuthenticationPayer [authentication=" + authentication + ", correlationId=" + correlationId
				+ ", device=" + device + ", order=" + order + ", sourceOfFunds=" + sourceOfFunds + ", customer="
				+ customer + ", billing=" + billing + ", apiOperation=" + apiOperation + "]";
	}

}
