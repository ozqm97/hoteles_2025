package org.tempuri.xml.hd.cancellation;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


@XmlRootElement(name = "Book")
@XmlType(propOrder = { "affiliate", "number", "consecutive", "status", "amount", "currency" })
public class Book {
	private String affiliate;
	private String number;
	private int consecutive;
	private String status;
	private Double amount;
	private String currency;

	@XmlElement(name = "affiliate")
	public String getAffiliate() {
		return affiliate;
	}

	public void setAffiliate(String affiliate) {
		this.affiliate = affiliate;
	}

	@XmlElement(name = "number")
	public String getNumber() {
		return number;
	}

	public void setNumber(String number) {
		this.number = number;
	}

	@XmlElement(name = "consecutive")
	public int getConsecutive() {
		return consecutive;
	}

	public void setConsecutive(int consecutive) {
		this.consecutive = consecutive;
	}

	@XmlElement(name = "status")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@XmlElement(name = "amount")
	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
	
	@XmlElement(name = "currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@Override
	public String toString() {
		return "Book [affiliate=" + affiliate + ", number=" + number + ", consecutive=" + consecutive + ", status="
				+ status + ", amount=" + amount + ", currency=" + currency + ", error=" + "]";
	}
	

}
