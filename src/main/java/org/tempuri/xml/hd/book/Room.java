package org.tempuri.xml.hd.book;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "MealPlanId", "paxId", "cancellationPolicy" })
public class Room {
	private String id;
	private String mealPlanId;
	private String paxId;
	private CancellationPolicy cancellationPolicy;

	@XmlElement(name = "Id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@XmlElement(name = "MealPlanId")
	public String getMealPlanId() {
		return mealPlanId;
	}

	public void setMealPlanId(String mealPlanId) {
		this.mealPlanId = mealPlanId;
	}

	@XmlElement(name = "PaxId")
	public String getPaxId() {
		return paxId;
	}

	public void setPaxId(String paxId) {
		this.paxId = paxId;
	}

	@XmlElement(name = "CancellationPolicy")
	public CancellationPolicy getCancellationPolicy() {
		return cancellationPolicy;
	}

	public void setCancellationPolicy(CancellationPolicy cancellationPolicy) {
		this.cancellationPolicy = cancellationPolicy;
	}

	@Override
	public String toString() {
		return "Room [id=" + id + ", mealPlanId=" + mealPlanId + ", paxId=" + paxId + ", cancellationPolicy="
				+ cancellationPolicy + "]";
	}

}
