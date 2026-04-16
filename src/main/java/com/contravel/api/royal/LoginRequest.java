package com.contravel.api.royal;

public class LoginRequest {

	private String agentusername;
	private String password;
	
	public LoginRequest(String agentusername, String password) {
		this.agentusername = agentusername;
		this.password = password;
	}

	public String getAgentusername() {
		return agentusername;
	}

	public void setAgentusername(String agentusername) {
		this.agentusername = agentusername;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
}
