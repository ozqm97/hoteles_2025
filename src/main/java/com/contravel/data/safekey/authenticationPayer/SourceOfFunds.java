package com.contravel.data.safekey.authenticationPayer;

public class SourceOfFunds {
	
	private Provided provided;

	public Provided getProvided() {
		if (provided == null) {
			provided = new Provided();
		}
		return provided;
	}

	public void setProvided(Provided provided) {
		this.provided = provided;
	}

	public static class Provided {

		private Card card;

		public Card getCard() {
			if (card == null) {
				card = new Card();
			}
			return card;
		}

		public void setCard(Card card) {
			this.card = card;
		}

		public static class Card {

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
				if (expiry == null) {
					expiry = new Expiry();
				}
				return expiry;
			}

			public void setExpiry(Expiry expiry) {
				this.expiry = expiry;
			}

			public static class Expiry {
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
