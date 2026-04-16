package com.contravel.data.safekey;

import com.contravel.data.safekey.initiateauthentication.Authentication;
import com.contravel.data.safekey.initiateauthentication.Order;
import com.contravel.data.safekey.initiateauthentication.SourceOfFunds;

public class InitiateAuthentication {
	
	private Authentication authentication;
	private String correlationId;
	private Order order;
	private SourceOfFunds sourceOfFunds;
	private String apiOperation;
	private String id;

	public Authentication getAuthentication() {
		if (authentication == null) {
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

	public Order getOrder() {
		if (order == null) {
			order = new Order();
		}
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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

	public String getApiOperation() {
		return apiOperation;
	}

	public void setApiOperation(String apiOperation) {
		this.apiOperation = apiOperation;
	}
}

