package com.contravel.data.app;

import java.util.Date;

public class AmexPayResponse {

	private String result;
	private AuthorizationResponse authorizationResponse;
	private String gatewayEntryPoint;
	private String merchant;
	private Order order;
	private Error error;
	private Response response;
	private Risk risk;
	private SourceOfFunds sourceOfFunds;
	private Date timeOfRecord;
	private Transaction transaction;
	private String version;
	
	public String getResult() {
		return result;
	}
	public void setResult(String result) {
		this.result = result;
	}
	public AuthorizationResponse getAuthorizationResponse() {
		return authorizationResponse;
	}
	public void setAuthorizationResponse(AuthorizationResponse authorizationResponse) {
		this.authorizationResponse = authorizationResponse;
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
		return order;
	}
	public void setOrder(Order order) {
		this.order = order;
	}
	public Error getError() {
		return error;
	}
	public void setError(Error error) {
		this.error = error;
	}
	public Response getResponse() {
		return response;
	}
	public void setResponse(Response response) {
		this.response = response;
	}
	public Risk getRisk() {
		return risk;
	}
	public void setRisk(Risk risk) {
		this.risk = risk;
	}
	public SourceOfFunds getSourceOfFunds() {
		return sourceOfFunds;
	}
	public void setSourceOfFunds(SourceOfFunds sourceOfFunds) {
		this.sourceOfFunds = sourceOfFunds;
	}
	public Date getTimeOfRecord() {
		return timeOfRecord;
	}
	public void setTimeOfRecord(Date timeOfRecord) {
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
	public static class Error{
		private String cause;
		private String explanation;
		private String field;
		private String supportcode;
		private String validationType;
		public String getCause() {
			return cause;
		}
		public void setCause(String cause) {
			this.cause = cause;
		}
		public String getExplanation() {
			return explanation;
		}
		public void setExplanation(String explanation) {
			this.explanation = explanation;
		}
		public String getField() {
			return field;
		}
		public void setField(String field) {
			this.field = field;
		}
		public String getSupportcode() {
			return supportcode;
		}
		public void setSupportcode(String supportcode) {
			this.supportcode = supportcode;
		}
		public String getValidationType() {
			return validationType;
		}
		public void setValidationType(String validationType) {
			this.validationType = validationType;
		}
	}
	
	public static class AuthorizationResponse{
		private String autoExpiry;
		private String avsCode;
		private String cardLevelIndicator;
		private String cardSecurityCodeError;
		private String posData;
		private String transactionIdentifier;
		public String getAutoExpiry() {
			return autoExpiry;
		}
		public void setAutoExpiry(String autoExpiry) {
			this.autoExpiry = autoExpiry;
		}
		public String getAvsCode() {
			return avsCode;
		}
		public void setAvsCode(String avsCode) {
			this.avsCode = avsCode;
		}
		public String getCardLevelIndicator() {
			return cardLevelIndicator;
		}
		public void setCardLevelIndicator(String cardLevelIndicator) {
			this.cardLevelIndicator = cardLevelIndicator;
		}
		public String getCardSecurityCodeError() {
			return cardSecurityCodeError;
		}
		public void setCardSecurityCodeError(String cardSecurityCodeError) {
			this.cardSecurityCodeError = cardSecurityCodeError;
		}
		public String getPosData() {
			return posData;
		}
		public void setPosData(String posData) {
			this.posData = posData;
		}
		public String getTransactionIdentifier() {
			return transactionIdentifier;
		}
		public void setTransactionIdentifier(String transactionIdentifier) {
			this.transactionIdentifier = transactionIdentifier;
		}
	}
	
	public static class Order{
		private Double amount;
		private Chargeback chargeback;
		private String currency;
		private String customerReference;
		private Date creationTime;
		private String id;
		private String merchantCategoryCode;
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
		public Chargeback getChargeback() {
			return chargeback;
		}
		public void setChargeback(Chargeback chargeback) {
			this.chargeback = chargeback;
		}
		public String getCurrency() {
			return currency;
		}
		public void setCurrency(String currency) {
			this.currency = currency;
		}
		public String getCustomerReference() {
			return customerReference;
		}
		public void setCustomerReference(String customerReference) {
			this.customerReference = customerReference;
		}
		public Date getCreationTime() {
			return creationTime;
		}
		public void setCreationTime(Date creationTime) {
			this.creationTime = creationTime;
		}
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public String getMerchantCategoryCode() {
			return merchantCategoryCode;
		}
		public void setMerchantCategoryCode(String merchantCategoryCode) {
			this.merchantCategoryCode = merchantCategoryCode;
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
		public static class Chargeback{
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
	
	public static class Response{
		private String acquirerCode;
		private String acquirerMessage;
		private CardSecurityCode cardSecurityCode;
		private String gatewayCode;
		public String getAcquirerCode() {
			return acquirerCode;
		}
		public void setAcquirerCode(String acquirerCode) {
			this.acquirerCode = acquirerCode;
		}
		public String getAcquirerMessage() {
			return acquirerMessage;
		}
		public void setAcquirerMessage(String acquirerMessage) {
			this.acquirerMessage = acquirerMessage;
		}
		public CardSecurityCode getCardSecurityCode() {
			return cardSecurityCode;
		}
		public void setCardSecurityCode(CardSecurityCode cardSecurityCode) {
			this.cardSecurityCode = cardSecurityCode;
		}
		public String getGatewayCode() {
			return gatewayCode;
		}
		public void setGatewayCode(String gatewayCode) {
			this.gatewayCode = gatewayCode;
		}
		public static class CardSecurityCode{
			private String acquirerCode;
			private String gatewayCode;
			public String getAcquirerCode() {
				return acquirerCode;
			}
			public void setAcquirerCode(String acquirerCode) {
				this.acquirerCode = acquirerCode;
			}
			public String getGatewayCode() {
				return gatewayCode;
			}
			public void setGatewayCode(String gatewayCode) {
				this.gatewayCode = gatewayCode;
			}
		}
	}
	public static class Risk{
		private Response response;
		public Response getResponse() {
			return response;
		}
		public void setResponse(Response response) {
			this.response = response;
		}
		public static class Response{
			private String gatewayCode;
			private Review review;
			public String getGatewayCode() {
				return gatewayCode;
			}
			public void setGatewayCode(String gatewayCode) {
				this.gatewayCode = gatewayCode;
			}
			public Review getReview() {
				return review;
			}
			public void setReview(Review review) {
				this.review = review;
			}
			public static class Review{
				private String decision;
				public String getDecision() {
					return decision;
				}
				public void setDecision(String decision) {
					this.decision = decision;
				}
			}
		}
	}
	public static class SourceOfFunds{
		
		private Provided provided;
		private String type;
		public Provided getProvided() {
			return provided;
		}
		public void setProvided(Provided provided) {
			this.provided = provided;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public static class Provided{
			private Card card;
			public Card getCard() {
				return card;
			}
			public void setCard(Card card) {
				this.card = card;
			}
			public static class Card{
				private String brand;
				private Expiry expiry;
				private String fundingMethod;
				private String number;
				private String scheme;
				private String storedOnFile;
				public String getBrand() {
					return brand;
				}
				public void setBrand(String brand) {
					this.brand = brand;
				}
				public Expiry getExpiry() {
					return expiry;
				}
				public void setExpiry(Expiry expiry) {
					this.expiry = expiry;
				}
				public String getFundingMethod() {
					return fundingMethod;
				}
				public void setFundingMethod(String fundingMethod) {
					this.fundingMethod = fundingMethod;
				}
				public String getNumber() {
					return number;
				}
				public void setNumber(String number) {
					this.number = number;
				}
				public String getScheme() {
					return scheme;
				}
				public void setScheme(String scheme) {
					this.scheme = scheme;
				}
				public String getStoredOnFile() {
					return storedOnFile;
				}
				public void setStoredOnFile(String storedOnFile) {
					this.storedOnFile = storedOnFile;
				}
				public static class Expiry{
					private String month;
					private String year;
					public String getMonth() {
						return month;
					}
					public void setMonth(String month) {
						this.month = month;
					}
					public String getYear() {
						return year;
					}
					public void setYear(String year) {
						this.year = year;
					}
				}
			}
		}
	}
	
	public static class Transaction{
		private Acquirer acquirer;
		private Double amount;
		private String authorizationCode;
		private String currency;
		private String frequency;
		private String id;
		private String receipt;
		private String source;
		private String terminal;
		private String type;
		public Acquirer getAcquirer() {
			return acquirer;
		}
		public void setAcquirer(Acquirer acquirer) {
			this.acquirer = acquirer;
		}
		public Double getAmount() {
			return amount;
		}
		public void setAmount(Double amount) {
			this.amount = amount;
		}
		public String getAuthorizationCode() {
			return authorizationCode;
		}
		public void setAuthorizationCode(String authorizationCode) {
			this.authorizationCode = authorizationCode;
		}
		public String getCurrency() {
			return currency;
		}
		public void setCurrency(String currency) {
			this.currency = currency;
		}
		public String getFrequency() {
			return frequency;
		}
		public void setFrequency(String frequency) {
			this.frequency = frequency;
		}
		public String getId() {
			return id;
		}
		public void setId(String id) {
			this.id = id;
		}
		public String getReceipt() {
			return receipt;
		}
		public void setReceipt(String receipt) {
			this.receipt = receipt;
		}
		public String getSource() {
			return source;
		}
		public void setSource(String source) {
			this.source = source;
		}
		public String getTerminal() {
			return terminal;
		}
		public void setTerminal(String terminal) {
			this.terminal = terminal;
		}
		public String getType() {
			return type;
		}
		public void setType(String type) {
			this.type = type;
		}
		public static class Acquirer{
			private String batch;
			private String id;
			private String merchantId;
			public String getBatch() {
				return batch;
			}
			public void setBatch(String batch) {
				this.batch = batch;
			}
			public String getId() {
				return id;
			}
			public void setId(String id) {
				this.id = id;
			}
			public String getMerchantId() {
				return merchantId;
			}
			public void setMerchantId(String merchantId) {
				this.merchantId = merchantId;
			}
		}
	}
	
}
