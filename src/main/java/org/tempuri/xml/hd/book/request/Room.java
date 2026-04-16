package org.tempuri.xml.hd.book.request;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "name", "lastname", "amount", "status", "ratekey", "adults", "kids", "k1a", "k2a", "k3a" })
public class Room {
	private String name;
	private String lastname;
	private String amount;
	private String status;
	private String ratekey;
	private int adults;
	private int kids;
	private int k1a;
	private int k2a;
	private int k3a;

	@XmlElement(name = "name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@XmlElement(name = "lastname")
	public String getLastname() {
		return lastname;
	}

	public void setLastname(String lastname) {
		this.lastname = lastname;
	}

	@XmlElement(name = "amount")
	public String getAmount() {
		return amount;
	}

	public void setAmount(String amount) {
		this.amount = amount;
	}

	@XmlElement(name = "status")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@XmlElement(name = "ratekey")
	public String getRatekey() {
		return ratekey;
	}

	public void setRatekey(String ratekey) {
		this.ratekey = ratekey;
	}

	@XmlElement(name = "adults")
	public int getAdults() {
		return adults;
	}

	public void setAdults(int adults) {
		this.adults = adults;
	}

	@XmlElement(name = "kids")
	public int getKids() {
		return kids;
	}

	public void setKids(int kids) {
		this.kids = kids;
	}

	@XmlElement(name = "k1a")
	public int getK1a() {
		return k1a;
	}

	public void setK1a(int k1a) {
		this.k1a = k1a;
	}

	@XmlElement(name = "k2a")
	public int getK2a() {
		return k2a;
	}

	public void setK2a(int k2a) {
		this.k2a = k2a;
	}

	@XmlElement(name = "k3a")
	public int getK3a() {
		return k3a;
	}

	public void setK3a(int k3a) {
		this.k3a = k3a;
	}

	@Override
	public String toString() {
		return "Room [name=" + name + ", lastname=" + lastname + ", amount=" + amount + ", status=" + status
				+ ", ratekey=" + ratekey + ", adults=" + adults + ", kids=" + kids + ", k1a=" + k1a + ", k2a=" + k2a
				+ ", k3a=" + k3a + "]";
	}

}
