package com.contravel.data.safekey.RetrievePay;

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
			return "Provided [card=" + card + "]";
		}

		public class Card {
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
				if(expiry == null) {
					expiry = new Expiry();
				}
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

			@Override
			public String toString() {
				return "Card [brand=" + brand + ", expriy=" + expiry + ", fundingMethod=" + fundingMethod + ", number="
						+ number + ", scheme=" + scheme + ", storedOnFile=" + storedOnFile + "]";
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
