package com.contravel.data.safekey.operationPay;

public class SourceOfFunds {
	
	private Provided provided;
	private String type;
	
	public Provided getProvided() {
		if(provided == null) {
			provided = new Provided();
		}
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

	@Override
	public String toString() {
		return "SourceOfFunds [provided=" + provided + ", type=" + type + "]";
	}

	public class Provided {
		
		private Card card;
		
		public Card getCard() {
			if(card == null) {
				card = new Card();
			}
			return card;
		}

		public void setCard(Card card) {
			this.card = card;
		}

		@Override
		public String toString() {
			return "provided [card=" + card + "]";
		}

		public class Card {
			private String number;
			private String securityCode;
			private Expiry expiry;
			
			public String getNumber() {
				return number;
			}

			public void setNumber(String number) {
				this.number = number;
			}

			public String getSecurityCode() {
				return securityCode;
			}

			public void setSecurityCode(String securityCode) {
				this.securityCode = securityCode;
			}

			public Expiry getExpiry() {
				if(expiry == null) {
					expiry = new Expiry();
				}
				return expiry;
			}

			public void setExpiry(Expiry expiry) {
				this.expiry = expiry;
			}

			@Override
			public String toString() {
				return "Card [number=" + number + ", securityCode=" + securityCode + ", expiry=" + expiry + "]";
			}

			public class Expiry {
				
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
				@Override
				public String toString() {
					return "Expiry [month=" + month + ", year=" + year + "]";
				}
				
			}
		}
	}
}
