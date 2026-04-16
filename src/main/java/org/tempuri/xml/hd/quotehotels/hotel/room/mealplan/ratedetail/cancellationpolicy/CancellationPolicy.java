package org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.ratedetail.cancellationpolicy;

import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "description", "amount", "daysToApplyCancellation", "paymentLimitDay", "nightsPenalty",
		"noShow", "isNonRefundable", "desciptionPolicy", "idPolicyInterface" })
public class CancellationPolicy {

	private String id;
	private String description;
	private double amount;
	private int daysToApplyCancellation;
	private Date paymentLimitDay;
	private int nightsPenalty;
	private NoShow noShow;
	private String isNonRefundable;
	private String descriptionPolicy;
	private int idPolicyInterface;

	
    @XmlElement(name = "Id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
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
	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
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

    @XmlElement(name = "IsNonRefundable")
	public String getIsNonRefundable() {
		return isNonRefundable;
	}

	public void setIsNonRefundable(String isNonRefundable) {
		this.isNonRefundable = isNonRefundable;
	}

	   @XmlElement(name = "DesciptionPolicy")
	public String getDescriptionPolicy() {
		return descriptionPolicy;
	}

	public void setDescriptionPolicy(String desciptionPolicy) {
		this.descriptionPolicy = desciptionPolicy;
	}

	@XmlElement(name = "IdPolicyInterface")
	public int getIdPolicyInterface() {
		return idPolicyInterface;
	}

	public void setIdPolicyInterface(int idPolicyInterface) {
		this.idPolicyInterface = idPolicyInterface;
	}

}
