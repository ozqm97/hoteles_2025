package com.contravel.data;

import java.io.Serializable;

public class DestinoRequest implements Serializable {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = 4317366419887175653L;
	
	private String address;
	private Integer limit;
	private String user;
	
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public Integer getLimit() {
		return limit;
	}
	public void setLimit(Integer limit) {
		this.limit = limit;
	}
	public String getUser() {
		return user;
	}
	public void setUser(String user) {
		this.user = user;
	}
	
}
