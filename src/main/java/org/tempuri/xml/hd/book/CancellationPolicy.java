package org.tempuri.xml.hd.book;

import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "description", "amount", "daysToApplyCacellation", "paymentLimitDay", "nightsPenalty",
		"noShow", "isNonReundable", "descriptionPolicy", "idPolicyInterface" })
public class CancellationPolicy {
	private int id;
	private String description;
	private Double amount;
	private Double daysToApplyCacellation;
	private Date paymentLimitDay;
	private int nightsPenalty;
	private NoShow noShow;
	private String isNonReundable;
	private String descriptionPolicy;
	private int idPolicyInterface;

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

	@XmlElement(name = "DaysToApplyCacellation")
	public Double getDaysToApplyCacellation() {
		return daysToApplyCacellation;
	}

	public void setDaysToApplyCacellation(Double daysToApplyCacellation) {
		this.daysToApplyCacellation = daysToApplyCacellation;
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

	@XmlElement(name = "IsNonReundable")
	public String getIsNonReundable() {
		return isNonReundable;
	}

	public void setIsNonReundable(String isNonReundable) {
		this.isNonReundable = isNonReundable;
	}

	@XmlElement(name = "DescriptionPolicy")
	public String getDescriptionPolicy() {
		return descriptionPolicy;
	}

	public void setDescriptionPolicy(String descriptionPolicy) {
		this.descriptionPolicy = descriptionPolicy;
	}

	@XmlElement(name = "IdPolicyInterface")
	public int getIdPolicyInterface() {
		return idPolicyInterface;
	}

	public void setIdPolicyInterface(int idPolicyInterface) {
		this.idPolicyInterface = idPolicyInterface;
	}

	@Override
	public String toString() {
		return "CancellationPolicy [id=" + id + ", description=" + description + ", amount=" + amount
				+ ", daysToApplyCacellation=" + daysToApplyCacellation + ", paymentLimitDay=" + paymentLimitDay
				+ ", nightsPenalty=" + nightsPenalty + ", noShow=" + noShow + ", isNonReundable=" + isNonReundable
				+ ", descriptionPolicy=" + descriptionPolicy + ", idPolicyInterface=" + idPolicyInterface + "]";
	}

}
