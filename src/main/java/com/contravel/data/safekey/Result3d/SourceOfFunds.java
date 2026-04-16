package com.contravel.data.safekey.Result3d;

public class SourceOfFunds {
	private Provided provided;
	private String type;
	
	
	public String getType() {
		return type;
	}


	public void setType(String type) {
		this.type = type;
	}


	public Provided getProvided() {
		if(provided == null) {
			provided = new Provided();
		}
		return provided;
	}


	public void setProvided(Provided provided) {
		this.provided = provided;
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

		public class Card {
			
			private String brand;
			private String fundingMethod;
			private String number;
			private String scheme;
			
			public String getBrand() {
				return brand;
			}
			public void setBrand(String brand) {
				this.brand = brand;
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
			@Override
			public String toString() {
				return "Card [brand=" + brand + ", fundingMethod=" + fundingMethod + ", number=" + number + ", scheme="
						+ scheme + "]";
			}
			
		}

		@Override
		public String toString() {
			return "Provided [card=" + card + "]";
		}
		
	}

	@Override
	public String toString() {
		return "SourceOfFunds [provided=" + provided + ", type=" + type + "]";
	}
	
	
}
