package org.tempuri.xml.hd.quotehotels.hotel.room.mealplan;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "available", "date", "grossNormal", "grossTotal", "normal", "promoId", "total" })
public class NightlyRate {
	private String available;
	private String date;
	private double grossNormal;
	private double grossTotal;
	private double normal;
	private int promoId;
	private double total;

	@XmlElement(name = "Available")
	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}

	@XmlElement(name = "Date")
	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

	@XmlElement(name = "GrossNormal")
	public double getGrossNormal() {
		return grossNormal;
	}

	public void setGrossNormal(double grossNormal) {
		this.grossNormal = grossNormal;
	}

	@XmlElement(name = "GrossTotal")
	public double getGrossTotal() {
		return grossTotal;
	}

	public void setGrossTotal(double grossTotal) {
		this.grossTotal = grossTotal;
	}

	@XmlElement(name = "Normal")
	public double getNormal() {
		return normal;
	}

	public void setNormal(double normal) {
		this.normal = normal;
	}

	@XmlElement(name = "PromoId")
	public int getPromoId() {
		return promoId;
	}

	public void setPromoId(int promoId) {
		this.promoId = promoId;
	}

	@XmlElement(name = "Total")
	public double getTotal() {
		return total;
	}

	public void setTotal(double total) {
		this.total = total;
	}

}
