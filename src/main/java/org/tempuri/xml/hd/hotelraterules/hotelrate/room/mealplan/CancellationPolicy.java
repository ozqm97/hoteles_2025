package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "description", "amount", "daysToApplyCancellation", "paymentLimitDay", "nightsPenalty",
		"noShow", "isNoRefundable", "desciptionPolicy" })
public class CancellationPolicy {
	private int id;
	private String description;
	private Double amount;
	private int daysToApplyCancellation;
	private Date paymentLimitDay;
	private int nightsPenalty;
	private NoShow noShow;
	private String isNoRefundable;
	private String desciptionPolicy;

	@XmlElement(name = "Id")
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@XmlElement(name = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@XmlElement(name = "Amount")
	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}

	@XmlElement(name = "DaysToApplyCancellation")
	public int getDaysToApplyCancellation() {
		return daysToApplyCancellation;
	}

	public void setDaysToApplyCancellation(int daysToApplyCancellation) {
		this.daysToApplyCancellation = daysToApplyCancellation;
	}

	@XmlElement(name = "PaymentLimitDay")
	public Date getPaymentLimitDay() {
		return paymentLimitDay;
	}

	public void setPaymentLimitDay(Date paymentLimitDay) {
		this.paymentLimitDay = paymentLimitDay;
	}

	@XmlElement(name = "NightsPenalty")
	public int getNightsPenalty() {
		return nightsPenalty;
	}

	public void setNightsPenalty(int nightsPenalty) {
		this.nightsPenalty = nightsPenalty;
	}

	@XmlElement(name = "NoShow")
	public NoShow getNoShow() {
		return noShow;
	}

	public void setNoShow(NoShow noShow) {
		this.noShow = noShow;
	}

	@XmlElement(name = "IsNoRefundable")
	public String getIsNoRefundable() {
		return isNoRefundable;
	}

	public void setIsNoRefundable(String isNoRefundable) {
		this.isNoRefundable = isNoRefundable;
	}

	@XmlElement(name = "DesciptionPolicy")
	public String getDesciptionPolicy() {
		return desciptionPolicy;
	}

	public void setDesciptionPolicy(String desciptionPolicy) {
		this.desciptionPolicy = desciptionPolicy;
	}

	@Override
	public String toString() {
		return "CacellationPolicy [id=" + id + ", description=" + description + ", amount=" + amount
				+ ", daysToApplyCancellation=" + daysToApplyCancellation + ", paymentLimitDay=" + paymentLimitDay
				+ ", nightsPenalty=" + nightsPenalty + ", noShow=" + noShow + ", isNoRefundable=" + isNoRefundable
				+ ", desciptionPolicy=" + desciptionPolicy + "]";
	}

}
