package org.tempuri.xml.hd.hotelraterules.hotelrate.room;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan.MealPlan;
import org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan.ServiceRoom;

@XmlType(propOrder = { "id", "name", "description", "bedding", "adultOnly", "adults", "children", "childrenAgeFrom",
		"childrenAgeTo", "extras", "mealplans", "services", "image" })
public class Room {
	private String id;
	private String name;
	private String description;
	private String bedding;
	private String adultOnly;
	private int adults;
	private int children;
	private int childrenAgeFrom;
	private int childrenAgeTo;
	private int extras;
	private List<MealPlan> mealplans;
	private List<ServiceRoom> services;
	private String image;

	@XmlElement(name = "Id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@XmlElement(name = "Name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	@XmlElement(name = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@XmlElement(name = "Bedding")
	public String getBedding() {
		return bedding;
	}

	public void setBedding(String bedding) {
		this.bedding = bedding;
	}

	@XmlElement(name = "AdultOnly")
	public String getAdultOnly() {
		return adultOnly;
	}

	public void setAdultOnly(String adultOnly) {
		this.adultOnly = adultOnly;
	}

	@XmlElement(name = "Adults")
	public int getAdults() {
		return adults;
	}

	public void setAdults(int adults) {
		this.adults = adults;
	}

	@XmlElement(name = "Children")
	public int getChildren() {
		return children;
	}

	public void setChildren(int children) {
		this.children = children;
	}

	@XmlElement(name = "ChildrenAgeFrom")
	public int getChildrenAgeFrom() {
		return childrenAgeFrom;
	}

	public void setChildrenAgeFrom(int childrenAgeFrom) {
		this.childrenAgeFrom = childrenAgeFrom;
	}

	@XmlElement(name = "ChildrenAgeTo")
	public int getChildrenAgeTo() {
		return childrenAgeTo;
	}

	public void setChildrenAgeTo(int childrenAgeTo) {
		this.childrenAgeTo = childrenAgeTo;
	}

	@XmlElement(name = "Extras")
	public int getExtras() {
		return extras;
	}

	public void setExtras(int extras) {
		this.extras = extras;
	}

	@XmlElementWrapper(name = "MealPlans")
	@XmlElement(name = "MealPlan")
	public List<MealPlan> getMealplans() {
		return mealplans;
	}

	public void setMealplans(List<MealPlan> mealplans) {
		this.mealplans = mealplans;
	}

	@XmlElementWrapper(name = "Services")
	@XmlElement(name = "Service")
	public List<ServiceRoom> getServices() {
		return services;
	}

	public void setServices(List<ServiceRoom> services) {
		this.services = services;
	}

	@XmlElement(name = "Image")
	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	@Override
	public String toString() {
		return "Room [id=" + id + ", name=" + name + ", description=" + description + ", bedding=" + bedding
				+ ", adultOnly=" + adultOnly + ", adults=" + adults + ", children=" + children + ", childrenAgeFrom="
				+ childrenAgeFrom + ", childrenAgeTo=" + childrenAgeTo + ", extras=" + extras + ", mealplans="
				+ mealplans + ", services=" + services + ", image=" + image + "]";
	}

}
