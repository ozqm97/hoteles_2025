package com.contravel.data.safekey.Result3d;

public class Response {
	private String gatewayCode;
	private String gatewayRecommendation;
	
	public String getGatewayCode() {
		return gatewayCode;
	}
	public void setGatewayCode(String gatewayCode) {
		this.gatewayCode = gatewayCode;
	}
	public String getGatewayRecommendation() {
		return gatewayRecommendation;
	}
	public void setGatewayRecommendation(String gatewayRecommendation) {
		this.gatewayRecommendation = gatewayRecommendation;
	}
	@Override
	public String toString() {
		return "Response [gatewayCode=" + gatewayCode + ", gatewayRecommendation=" + gatewayRecommendation + "]";
	}
	
	
}
