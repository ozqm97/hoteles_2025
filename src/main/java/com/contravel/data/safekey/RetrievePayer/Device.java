package com.contravel.data.safekey.RetrievePayer;

public class Device {
	private String browser;
	private String ipAddress;
	public String getBrowser() {
		return browser;
	}
	public void setBrowser(String browser) {
		this.browser = browser;
	}
	public String getIpAddress() {
		return ipAddress;
	}
	public void setIpAddress(String ipAddress) {
		this.ipAddress = ipAddress;
	}
	@Override
	public String toString() {
		return "Device [browser=" + browser + ", ipAddress=" + ipAddress + "]";
	}

}
