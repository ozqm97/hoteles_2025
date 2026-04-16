package com.contravel.data.safekey.RetrievePay;

public class Risk {
	private Response response;

	public Response getResponse() {
		if(response == null) {
			response = new Response();
		}
		return response;
	}

	public void setResponse(Response response) {
		this.response = response;
	}

	@Override
	public String toString() {
		return "Risk [response=" + response + "]";
	}

	public class Response {
		private String gatewayCode;
		private Review review;

		public String getGatewayCode() {
			return gatewayCode;
		}

		public void setGatewayCode(String gatewayCode) {
			this.gatewayCode = gatewayCode;
		}

		public Review getReview() {
			if(review == null) {
				review = new Review();
			}
			return review;
		}

		public void setReview(Review review) {
			this.review = review;
		}

		@Override
		public String toString() {
			return "Response [gatewayCode=" + gatewayCode + ", review=" + review + "]";
		}

		public class Review {
			private String decision;

			public String getDecision() {
				return decision;
			}

			public void setDecision(String decision) {
				this.decision = decision;
			}

			@Override
			public String toString() {
				return "Review [decision=" + decision + "]";
			}

		}
	}
}
