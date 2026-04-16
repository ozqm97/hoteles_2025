package org.tempuri.xml.hd.cancellation;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "RequestCancellation")
@XmlType(propOrder = { "a", "language", "bn", "rc", "c", "co", "ip" })
public class RequestCancellation {
	private String user;
	private String a;
	private String language;
	private String bn;
	private String rc;
	private String c;
	private String co;
	private String ip;

	@XmlElement(name = "a")
	public String getA() {
		return a;
	}

	public void setA(String a) {
		this.a = a;
	}

	@XmlElement(name = "language")
	public String getLanguage() {
		return language;
	}

	public void setLanguage(String language) {
		this.language = language;
	}

	@XmlElement(name = "bn")
	public String getBn() {
		return bn;
	}

	public void setBn(String bn) {
		this.bn = bn;
	}

	@XmlElement(name = "rc")
	public String getRc() {
		return rc;
	}

	public void setRc(String rc) {
		this.rc = rc;
	}

	@XmlElement(name = "c")
	public String getC() {
		return c;
	}

	public void setC(String c) {
		this.c = c;
	}

	@XmlElement(name = "co")
	public String getCo() {
		return co;
	}

	public void setCo(String co) {
		this.co = co;
	}

	@XmlElement(name = "ip")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@XmlTransient
	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "RequestCancellation [a=" + a + ", language=" + language + ", bn=" + bn + ", rc=" + rc + ", c=" + c
				+ ", co=" + co + ", ip=" + ip + "]";
	}

	
}
