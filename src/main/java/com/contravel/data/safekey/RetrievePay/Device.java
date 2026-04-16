package com.contravel.data.safekey.RetrievePay;

public class Device {
	private String browser;

	public String getBrowser() {
		return browser;
	}

	public void setBrowser(String browser) {
		this.browser = browser;
	}

	@Override
	public String toString() {
		return "Device [browser=" + browser + "]";
	}

}
