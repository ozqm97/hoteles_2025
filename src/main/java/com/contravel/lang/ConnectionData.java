package com.contravel.lang;

import java.io.Serializable;

import com.contravel.utils.BasicFunctions;

public class ConnectionData implements Serializable{
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3077764593908065615L;
	
	public static final int CONNECTION_UNKNOWN = -1;
	public static final int CONNECTION_SQL = 0;
	public static final int CONNECTION_TELNET = 1;
	public static final int CONNECTION_TUXEDO = 2;
	
	private int m_type;
	private String m_name;
	private String m_ip;
	private int m_port;
	private String m_user;
	private String m_pwd;
	private String m_sid;
	private boolean m_active;
	private String m_reservMethod;
	private String m_urlHttp;
	
	public ConnectionData(int type, String name, String ip, int port,String sid, String user, String pwd) {

		m_type = type;
		m_name = name;
		m_ip = ip;
		m_port = port;
		m_user = user;
		m_pwd = pwd;
		m_sid = sid;
		m_active = true;
	}
	
	public void setConnectionType(int type) {
		if (m_type == CONNECTION_UNKNOWN) {
			m_type = type;
		}
		else if (m_type != type) {
			throw new RuntimeException("Unable to change connectiontype once is already defined.");
		}
	}
	
	public int getConnectionType() {
		return m_type;
	}
	
	public String getIp() {
		return m_ip;
	}
	
	public String getUser() {
		return m_user;
	}
	
	public String getPassword() {
		return m_pwd;
	}
	
	public String getName() {
		return m_name;
	}
	
	public int getPort() {
		return m_port;
	}
	
	public boolean equals(Object b) {
		if (b == null || !(b instanceof ConnectionData)) {
			return false;
		}
		ConnectionData connB = (ConnectionData)b;
		return ( BasicFunctions.equals(m_name, connB.getName()) &&
			BasicFunctions.equals(m_ip, connB.getIp()) &&
			BasicFunctions.equals(m_pwd, connB.getPassword()) &&
			BasicFunctions.equals(m_user, connB.getUser()) &&
			m_port == connB.getPort());
	}

	public String getSID() {
		return m_sid;
	}
	
	public void desactivate() {
		m_active = false;
	}
	
	public void activate() {
		m_active = true;
	}
	
	public boolean isActive() {
		return m_active;
	}
	
	public String getReservMethod() {
		return m_reservMethod;
	}
	
	public void setReservMethod(String method) {
		m_reservMethod = method;
	}
	
	
	public String getUrlHttp() {
		return m_urlHttp;
	}

	public void setUrlHttp(String m_urlHttp) {
		this.m_urlHttp = m_urlHttp;
	}

	public String toString(){
		return "m_type:"+m_type+
		" m_name:"+m_name+
		" m_ip:"+m_ip+
		" m_port:"+m_port+
		" m_user:"+m_user+
		" m_pwd:"+m_pwd+
		" m_sid:"+m_sid+
		" m_sid:"+m_active;
	}
}
