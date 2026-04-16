package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = {"available", "date", "grossNormal", "grossTotal", "normal", "promoId", "total"})
public class NightlyRate {
	private String available;
	private Date date;
	private Double grossNormal;
	private Double grossTotal;
	private Double normal;
	private int promoId;
	private Double total;

	@XmlElement( name = "Available")
	public String getAvailable() {
		return available;
	}

	public void setAvailable(String available) {
		this.available = available;
	}

	@XmlElement( name = "Data")
	public Date getDate() {
		return date;
	}

	public void setDate(Date date) {
		this.date = date;
	}

	@XmlElement( name = "GrossNormal")
	public Double getGrossNormal() {
		return grossNormal;
	}

	public void setGrossNormal(Double grossNormal) {
		this.grossNormal = grossNormal;
	}

	@XmlElement( name = "GrossTotal")
	public Double getGrossTotal() {
		return grossTotal;
	}

	public void setGrossTotal(Double grossTotal) {
		this.grossTotal = grossTotal;
	}

	@XmlElement( name = "Normal")
	public Double getNormal() {
		return normal;
	}

	public void setNormal(Double normal) {
		this.normal = normal;
	}

	@XmlElement( name = "PromoId")
	public int getPromoId() {
		return promoId;
	}

	public void setPromoId(int promoId) {
		this.promoId = promoId;
	}

	@XmlElement( name = "Total")
	public Double getTotal() {
		return total;
	}

	public void setTotal(Double total) {
		this.total = total;
	}

	@Override
	public String toString() {
		return "NightlyRate [Available=" + available + ", date=" + date + ", grossNormal=" + grossNormal
				+ ", grossTotal=" + grossTotal + ", normal=" + normal + ", promoId=" + promoId + ", total=" + total
				+ "]";
	}

}
