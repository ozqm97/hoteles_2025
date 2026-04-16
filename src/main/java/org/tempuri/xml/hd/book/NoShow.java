package org.tempuri.xml.hd.book;

import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "dateFrom", "amount" })
public class NoShow {
	private Date dateFrom;
	private Double amount;

	@XmlElement(name = "DateFrom")
	public Date getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(Date dateFrom) {
		this.dateFrom = dateFrom;
	}

	@XmlElement(name = "Amount")
	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

}
