package com.contravel.api.royal;

import com.fasterxml.jackson.annotation.JsonProperty;

public class LoginResponse {
	@JsonProperty("Status")
	private Boolean status;
	
	@JsonProperty("Token")
	private String token;
	
	@JsonProperty("AgentId")
	private Integer agentId;
	
	@JsonProperty("AgentUserName")
	private String agentUserName;
	
	@JsonProperty("AgentFullName")
	private String agentFullName;
	
	@JsonProperty("DkNumber")
	private String dkNumber;
	
	@JsonProperty("AgencyName")
	private String agencyName;
	
	@JsonProperty("message")
	private String message;

	public Boolean getStatus() {
		return status;
	}

	public void setStatus(Boolean status) {
		this.status = status;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public Integer getAgentId() {
		return agentId;
	}

	public void setAgentId(Integer agentId) {
		this.agentId = agentId;
	}

	public String getAgentUserName() {
		return agentUserName;
	}

	public void setAgentUserName(String agentUserName) {
		this.agentUserName = agentUserName;
	}

	public String getAgentFullName() {
		return agentFullName;
	}

	public void setAgentFullName(String agentFullName) {
		this.agentFullName = agentFullName;
	}

	public String getDkNumber() {
		return dkNumber;
	}

	public void setDkNumber(String dkNumber) {
		this.dkNumber = dkNumber;
	}

	public String getAgencyName() {
		return agencyName;
	}

	public void setAgencyName(String agencyName) {
		this.agencyName = agencyName;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	@Override
	public String toString() {
		return "LoginResponse [status=" + status + ", token=" + token + ", agentId=" + agentId + ", agentUserName="
				+ agentUserName + ", agentFullName=" + agentFullName + ", dkNumber=" + dkNumber + ", agencyName="
				+ agencyName + ", message=" + message + "]";
	}

}
