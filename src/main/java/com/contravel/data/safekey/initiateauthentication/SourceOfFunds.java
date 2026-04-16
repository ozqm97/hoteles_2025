package com.contravel.data.safekey.initiateauthentication;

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

			public String getNumber() {
				return number;
			}

			public void setNumber(String number) {
				this.number = number;
			}

		}
	}
}
