package com.contravel.data.app;

import com.google.gson.annotations.SerializedName;

public class AmexPay {
	
	private String apiOperation;
	private SourceOfFunds sourceOfFunds;
	private Order order;
	private Billing billing;
	private Custormer customer;
	@SerializedName("3DSecureId")
	private String id3DSecure;
	private PaymentPlan paymentPlan;

	public String getId3DSecure() {
		return id3DSecure;
	}

	public void setId3DSecure(String id3dSecure) {
		id3DSecure = id3dSecure;
	}
	
	public String getApiOperation() {
		return apiOperation;
	}

	public void setApiOperation(String apiOperation) {
		this.apiOperation = apiOperation;
	}

	public SourceOfFunds getSourceOfFunds() {
		if(sourceOfFunds == null){
			sourceOfFunds = new SourceOfFunds();
		}
		return sourceOfFunds;
	}

	public void setSourceOfFunds(SourceOfFunds sourceOfFunds) {
		this.sourceOfFunds = sourceOfFunds;
	}
	
	public Order getOrder() {
		if(order == null){
			order = new Order();
		}
		return order;
	}

	public void setOrder(Order order) {
		this.order = order;
	}

	public Billing getBilling() {
		if(billing == null){
			billing = new Billing();
		}
		return billing;
	}

	public void setBilling(Billing billing) {
		this.billing = billing;
	}

	public Custormer getCustomer() {
		if(customer == null){
			customer = new Custormer();
		}
		return customer;
	}

	public void setCustomer(Custormer customer) {
		this.customer = customer;
	}

	public PaymentPlan getPaymentPlan() {
		if(paymentPlan == null){
			paymentPlan = new PaymentPlan();
		}
		return paymentPlan;
	}

	public void setPaymentPlan(PaymentPlan paymentPlan) {
		this.paymentPlan = paymentPlan;
	}

	public static class SourceOfFunds{
		
		private String type;
		private Provided provided;
		
		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}
		
		public Provided getProvided() {
			if(provided == null){
				provided = new Provided();
			}
			return provided;
		}

		public void setProvided(Provided provided) {
			this.provided = provided;
		}


		public static class Provided{
			
			private Card card ;

			public Card getCard() {
				if(card == null){
					card = new Card();
				}
				return card;
			}

			public void setCard(Card card) {
				this.card = card;
			}

			public static class Card{
				
				private String number;
				private Expiry expiry;
				private String securityCode;

				public String getNumber() {
					return number;
				}

				public void setNumber(String number) {
					this.number = number;
				}

				public Expiry getExpiry() {
					if(expiry == null){
						expiry = new Expiry();
					}
					return expiry;
				}

				public void setExpiry(Expiry expiry) {
					this.expiry = expiry;
				}
				
				public String getSecurityCode() {
					return securityCode;
				}

				public void setSecurityCode(String securityCode) {
					this.securityCode = securityCode;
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
	
	public static class Billing{
		
		private Address address;

		public Address getAddress() {
			if(address== null){
				address = new Address();
			}
			return address;
		}

		public void setAddress(Address address) {
			this.address = address;
		}
		
		public static class Address{
			private String city;
			private String country;
			private String postalCodeZip;
			private String stateProvince;
			
			public String getCity() {
				return city;
			}
			public void setCity(String city) {
				this.city = city;
			}
			public String getCountry() {
				return country;
			}
			public void setCountry(String country) {
				this.country = country;
			}
			public String getPostalCodeZip() {
				return postalCodeZip;
			}
			public void setPostalCodeZip(String postalCodeZip) {
				this.postalCodeZip = postalCodeZip;
			}
			public String getStateProvince() {
				return stateProvince;
			}
			public void setStateProvince(String stateProvince) {
				this.stateProvince = stateProvince;
			}
		}
	}
	
	public static class Order{
			
			private String reference;
			
			private String currency;
			
			private String amount;

			public String getReference() {
				return reference;
			}

			public void setReference(String reference) {
				this.reference = reference;
			}

			public String getCurrency() {
				return currency;
			}

			public void setCurrency(String currency) {
				this.currency = currency;
			}

			public String getAmount() {
				return amount;
			}

			public void setAmount(String amount) {
				this.amount = amount;
			}
	}
	
	public static class Custormer{
		
		private String firstName;
		private String lastName;
		private String email;
		private String mobilePhone;
		
		public String getFirstName() {
			return firstName;
		}
		public void setFirstName(String firstName) {
			this.firstName = firstName;
		}
		public String getLastName() {
			return lastName;
		}
		public void setLastName(String lastName) {
			this.lastName = lastName;
		}
		public String getEmail() {
			return email;
		}
		public void setEmail(String email) {
			this.email = email;
		}
		public String getMobilePhone() {
			return mobilePhone;
		}
		public void setMobilePhone(String mobilePhone) {
			this.mobilePhone = mobilePhone;
		}
	}
	
	public static class PaymentPlan{
		public Integer numberOfDeferrals;
		public Integer numberOfPayments;
		public String planId;
		public Integer getNumberOfDeferrals() {
			return numberOfDeferrals;
		}
		public void setNumberOfDeferrals(Integer numberOfDeferrals) {
			this.numberOfDeferrals = numberOfDeferrals;
		}
		public Integer getNumberOfPayments() {
			return numberOfPayments;
		}
		public void setNumberOfPayments(Integer numberOfPayments) {
			this.numberOfPayments = numberOfPayments;
		}
		public String getPlanId() {
			return planId;
		}
		public void setPlanId(String planId) {
			this.planId = planId;
		}
	}
}

