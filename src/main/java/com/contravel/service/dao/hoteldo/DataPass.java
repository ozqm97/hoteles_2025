package com.contravel.service.dao.hoteldo;

import org.apache.commons.httpclient.NameValuePair;

class DataPass{
	private String rA = "0", rK = "0", rK1A = "0", rK2A = "0", rK3A = "0";
	
	//private NameValuePair rAVal = null, rKVal = null, rK1AVal = null, rK2AVal = null, rK3AVal = null;
	
	private int indexRoom;
	
	public DataPass(){
		
	}
	
	
	
//	public DataPass(String rA = "-1", rK = "-1", rK1A = "-1", rK2A = "-1", rK3A = "-1") {
//		// TODO Auto-generated constructor stub
//	}

	public String getrA() {
		return rA;
	}

	public void setrA(String rA) {
		this.rA = rA;
	}

	public String getrK() {
		return rK;
	}

	public void setrK(String rK) {
		this.rK = rK;
	}

	public String getrK1A() {
		return rK1A;
	}

	public void setrK1A(String rK1A) {
		this.rK1A = rK1A;
	}

	public String getrK2A() {
		return rK2A;
	}

	public void setrK2A(String rK2A) {
		this.rK2A = rK2A;
	}

	public String getrK3A() {
		return rK3A;
	}

	public void setrK3A(String rK3A) {
		this.rK3A = rK3A;
	}

	public NameValuePair getrAVal() {
		return new NameValuePair("r"+indexRoom+"a", rA);
	}

	public NameValuePair getrKVal() {
		return new NameValuePair("r"+indexRoom+"k", rK);
	}

	public NameValuePair getrK1AVal() {
		return new NameValuePair("r"+indexRoom+"k1a", rK1A);
	}

	public NameValuePair getrK2AVal() {
		return new NameValuePair("r"+indexRoom+"k2a", rK2A);
	}

	public NameValuePair getrK3AVal() {
		return new NameValuePair("r"+indexRoom+"k3a", rK3A);
	}

	public int getIndexRoom() {
		return indexRoom;
	}
	
	public void setIndexRoom(int indexRoom) {
		this.indexRoom = indexRoom;
	}
}