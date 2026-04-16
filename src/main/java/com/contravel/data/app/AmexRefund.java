package com.contravel.data.app;

public class AmexRefund {

	private String apiOperation;
	private Transaction transaction;
	
	public String getApiOperation() {
		return apiOperation;
	}
	public void setApiOperation(String apiOperation) {
		this.apiOperation = apiOperation;
	}
	public Transaction getTransaction() {
		if(transaction == null){
			transaction = new Transaction();
		}
		return transaction;
	}
	public void setTransaction(Transaction transaction) {
		this.transaction = transaction;
	}
	public static class Transaction{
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
		
	}
	
}
