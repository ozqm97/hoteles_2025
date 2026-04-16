package com.contravel.data.safekey.RetrievePay;

public class Response {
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
		if(cardSecurityCode == null) {
			cardSecurityCode = new CardSecurityCode();
		}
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

	@Override
	public String toString() {
		return "Response [acquirerCode=" + acquirerCode + ", acquirerMessage=" + acquirerMessage + ", cardSecurityCode="
				+ cardSecurityCode + ", gatewayCode=" + gatewayCode + "]";
	}

	public class CardSecurityCode {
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

		@Override
		public String toString() {
			return "CardSecurityCode [acquirerCode=" + acquirerCode + ", gatewayCode=" + gatewayCode + "]";
		}

	}

}
