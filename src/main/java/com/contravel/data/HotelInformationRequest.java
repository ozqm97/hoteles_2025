package com.contravel.data;

public class HotelInformationRequest {

	private String id;

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	private String ip;

	@Override
	public String toString() {
		return "HotelInformationRequest [id=" + id + ", ip=" + ip + "]";
	}
	
	

}
