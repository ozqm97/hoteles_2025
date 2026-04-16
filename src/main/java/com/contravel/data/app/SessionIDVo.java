package com.contravel.data.app;

import java.rmi.Remote;

import com.contravel.utils.Chronometer;


public class SessionIDVo {
	
	private String id;
	private boolean running;
	private Chronometer timer;
	private boolean expired = false;
	private int minutesLife = 28;
	private Remote clientSoap;
	private String usr;
	private String key;
	
	public SessionIDVo(){
		timer = new Chronometer();
	}
	
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public boolean isRunning() {
		return running;
	}
	public void setRunning(boolean running) {
		this.running = running;
	}
	
	public void setExpired(boolean expired){
		this.expired = expired;
	}
	
	public boolean isExpired(){
		
		if(expired){
			return true;
		}
		
		long time = timer.getTimeInMillis();
		if(time < (60*1000*minutesLife)){
			return false;
		}
		
		return true;
	}
	
	public Long getSecondsAlive(){
		return timer.getTimeInMillis()/ 1000;
	}

	public int getMinutesLife() {
		return minutesLife;
	}

	public void setMinutesLife(int minutesLife) {
		timer.start();
		this.minutesLife = minutesLife;
	}

	public Remote getClientSoap() {
		return clientSoap;
	}

	public void setClientSoap(Remote clientSoap) {
		this.clientSoap = clientSoap;
	}

	public String getUsr() {
		return usr;
	}

	public void setUsr(String usr) {
		this.usr = usr;
	}

	public String getKey() {
		return key;
	}

	public void setKey(String key) {
		this.key = key;
	}


}
