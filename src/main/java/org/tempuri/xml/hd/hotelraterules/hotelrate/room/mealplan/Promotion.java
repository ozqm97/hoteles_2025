package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = {"id", "description", "rate", "saving"})
public class Promotion {
	private int id;
	private String description;
	private Double rate;
	private String saving;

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

	@XmlElement(name = "Rate")
	public Double getRate() {
		return rate;
	}

	public void setRate(Double rate) {
		this.rate = rate;
	}

	@XmlElement(name = "Saving")
	public String getSaving() {
		return saving;
	}

	public void setSaving(String saving) {
		this.saving = saving;
	}

	@Override
	public String toString() {
		return "Promotion [id=" + id + ", description=" + description + ", rate=" + rate + ", saving=" + saving + "]";
	}

}
