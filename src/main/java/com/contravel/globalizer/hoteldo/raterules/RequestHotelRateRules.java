package com.contravel.globalizer.hoteldo.raterules;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "GetQuoteHotelRate")
@XmlType(name = "", propOrder = { "a", "ip", "c", "l", "h", "sd", "ed", "r", "r1A", "r1K", "r1K1A", "r1K2A", "r1K3A",
		"r2A", "r2K", "r2K1A", "r2K2A", "r2K3A", "r3A", "r3K", "r3K1A", "r3K2A", "r3K3A", "r4A", "r4K", "r4K1A",
		"r4K2A", "r4K3A", "hash" })
public class RequestHotelRateRules {

	private String a;
	private String ip;
	private String c;
	private String l;
	private String h;
	private String sd;
	private String ed;
	private int r;
	private String r1A;
	private String r1K;
	private String r1K1A;
	private String r1K2A;
	private String r1K3A;
	private String r2A;
	private String r2K;
	private String r2K1A;
	private String r2K2A;
	private String r2K3A;
	private String r3A;
	private String r3K;
	private String r3K1A;
	private String r3K2A;
	private String r3K3A;
	private String r4A;
	private String r4K;
	private String r4K1A;
	private String r4K2A;
	private String r4K3A;
	private String hash;

	@XmlElement(name = "a")
	public String getA() {
		return a;
	}

	public void setA(String a) {
		this.a = a;
	}

	@XmlElement(name = "ip")
	public String getIp() {
		return ip;
	}

	public void setIp(String ip) {
		this.ip = ip;
	}

	@XmlElement(name = "c")
	public String getC() {
		return c;
	}

	public void setC(String c) {
		this.c = c;
	}

	@XmlElement(name = "l")
	public String getL() {
		return l;
	}

	public void setL(String l) {
		this.l = l;
	}

	@XmlElement(name = "h")
	public String getH() {
		return h;
	}

	public void setH(String h) {
		this.h = h;
	}

	@XmlElement(name = "sd")
	public String getSd() {
		return sd;
	}

	public void setSd(String sd) {
		this.sd = sd;
	}

	@XmlElement(name = "ed")
	public String getEd() {
		return ed;
	}

	public void setEd(String ed) {
		this.ed = ed;
	}

	@XmlElement(name = "r")
	public int getR() {
		return r;
	}

	public void setR(int r) {
		this.r = r;
	}

	@XmlElement(name = "r1a")
	public String getR1A() {
		return r1A;
	}

	public void setR1A(String r1a) {
		r1A = r1a;
	}

	@XmlElement(name = "r1k")
	public String getR1K() {
		return r1K;
	}

	public void setR1K(String r1k) {
		r1K = r1k;
	}

	@XmlElement(name = "r1k1a")
	public String getR1K1A() {
		return r1K1A;
	}

	public void setR1K1A(String r1k1a) {
		r1K1A = r1k1a;
	}

	@XmlElement(name = "r1k2a")
	public String getR1K2A() {
		return r1K2A;
	}

	public void setR1K2A(String r1k2a) {
		r1K2A = r1k2a;
	}

	@XmlElement(name = "r1k3a")
	public String getR1K3A() {
		return r1K3A;
	}

	public void setR1K3A(String r1k3a) {
		r1K3A = r1k3a;
	}

	@XmlElement(name = "r2a")
	public String getR2A() {
		return r2A;
	}

	public void setR2A(String r2a) {
		r2A = r2a;
	}

	@XmlElement(name = "r2k")
	public String getR2K() {
		return r2K;
	}

	public void setR2K(String r2k) {
		r2K = r2k;
	}

	@XmlElement(name = "r2k1a")
	public String getR2K1A() {
		return r2K1A;
	}

	public void setR2K1A(String r2k1a) {
		r2K1A = r2k1a;
	}

	@XmlElement(name = "r2k2a")
	public String getR2K2A() {
		return r2K2A;
	}

	public void setR2K2A(String r2k2a) {
		r2K2A = r2k2a;
	}

	@XmlElement(name = "r2k3a")
	public String getR2K3A() {
		return r2K3A;
	}

	public void setR2K3A(String r2k3a) {
		r2K3A = r2k3a;
	}

	@XmlElement(name = "r3a")
	public String getR3A() {
		return r3A;
	}

	public void setR3A(String r3a) {
		r3A = r3a;
	}

	@XmlElement(name = "r3k")
	public String getR3K() {
		return r3K;
	}

	public void setR3K(String r3k) {
		r3K = r3k;
	}

	@XmlElement(name = "r3k1a")
	public String getR3K1A() {
		return r3K1A;
	}

	public void setR3K1A(String r3k1a) {
		r3K1A = r3k1a;
	}

	@XmlElement(name = "r3k2a")
	public String getR3K2A() {
		return r3K2A;
	}

	public void setR3K2A(String r3k2a) {
		r3K2A = r3k2a;
	}

	@XmlElement(name = "r3k3a")
	public String getR3K3A() {
		return r3K3A;
	}

	public void setR3K3A(String r3k3a) {
		r3K3A = r3k3a;
	}

	@XmlElement(name = "r4a")
	public String getR4A() {
		return r4A;
	}

	public void setR4A(String r4a) {
		r4A = r4a;
	}

	@XmlElement(name = "r4k")
	public String getR4K() {
		return r4K;
	}

	public void setR4K(String r4k) {
		r4K = r4k;
	}

	@XmlElement(name = "r4k1a")
	public String getR4K1A() {
		return r4K1A;
	}

	public void setR4K1A(String r4k1a) {
		r4K1A = r4k1a;
	}

	@XmlElement(name = "r4k2a")
	public String getR4K2A() {
		return r4K2A;
	}

	public void setR4K2A(String r4k2a) {
		r4K2A = r4k2a;
	}

	@XmlElement(name = "r4k3a")
	public String getR4K3A() {
		return r4K3A;
	}

	public void setR4K3A(String r4k3a) {
		r4K3A = r4k3a;
	}

	public String getHash() {
		return hash;
	}

	public void setHash(String hash) {
		this.hash = hash;
	}

}
