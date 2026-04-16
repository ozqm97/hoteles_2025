package org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.ratedetail.cancellationpolicy;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "dateFrom", "amount" })
public class NoShow {

	private String dateFrom;
	private double amount;

    @XmlElement(name = "DateFrom")
	public String getDateFrom() {
		return dateFrom;
	}

	public void setDateFrom(String dateFrom) {
		this.dateFrom = dateFrom;
	}

    @XmlElement(name = "Amount")
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

}
