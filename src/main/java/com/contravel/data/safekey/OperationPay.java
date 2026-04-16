package com.contravel.data.safekey;

import com.contravel.data.safekey.operationPay.Transaction;
import com.contravel.data.safekey.operationPay.Authentication;
import com.contravel.data.safekey.operationPay.Order;
import com.contravel.data.safekey.operationPay.SourceOfFunds;

public class OperationPay {
	private String apiOperation;
	private Authentication authentication;
	private Order order;
	private SourceOfFunds sourceOfFunds;
	private Transaction transaction;
	
	public String getApiOperation() {
		return apiOperation;
	}
	public void setApiOperation(String apiOperation) {
		this.apiOperation = apiOperation;
	}
	public Authentication getAuthentication() {
		if(authentication == null) {
		authentication = new Authentication();	
		}
		return authentication;
	}
	public void setAuthentication(Authentication authentication) {
		this.authentication = authentication;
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
	public SourceOfFunds getSourceOfFunds() {
		if(sourceOfFunds == null) {
			sourceOfFunds = new SourceOfFunds();
		}
		return sourceOfFunds;
	}
	public void setSourceOfFunds(SourceOfFunds sourceOfFunds) {
		this.sourceOfFunds = sourceOfFunds;
	}
	public Transaction getTransaction() {
		if(transaction == null) {
			transaction = new Transaction();
		}
		return transaction;
	}
	public void setTransaction(Transaction transaction) {
		this.transaction = transaction;
	}
	
	
	@Override
	public String toString() {
		return "OperationPay [apiOperation=" + apiOperation + ", authentication=" + authentication + ", order=" + order
				+ ", sourceOfFunds=" + sourceOfFunds + ", transaction=" + transaction + "]";
	}

}
