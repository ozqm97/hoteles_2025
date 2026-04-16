package org.tempuri.xml.hd.quotehotels.hotel.room;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.quotehotels.hotel.room.mealplan.MealPlan;

import java.util.List;

@XmlType(propOrder = { "id", "name", "description", "mealPlans", "capacityAdults", "capacityKids", "capacityExtras",
		"capacityTotal", "capacityChildAgeFrom", "capacityChildAgeTo", "capacityJuniorAgeFrom", "capacityJuniorAgeTo",
		"roomView", "bedding", "imageUrl" })
public class Room {

	private String id;
	private String name;
	private String description;
	private List<MealPlan> mealPlans;
	private int capacityAdults;
	private int capacityKids;
	private int capacityExtras;
	private int capacityTotal;
	private int capacityChildAgeFrom;
	private int capacityChildAgeTo;
	private int capacityJuniorAgeFrom;
	private int capacityJuniorAgeTo;
	private String roomView;
	private String bedding;
	private String imageUrl;
	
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
	
	@XmlElementWrapper(name = "MealPlans")
	@XmlElement(name = "MealPlan")
	public List<MealPlan> getMealPlans() {
		return mealPlans;
	}

	public void setMealPlans(List<MealPlan> mealPlans) {
		this.mealPlans = mealPlans;
	}

	@XmlElement(name = "CapacityAdults")
	public int getCapacityAdults() {
		return capacityAdults;
	}

	public void setCapacityAdults(int capacityAdults) {
		this.capacityAdults = capacityAdults;
	}

	@XmlElement(name = "CapacityKids")
	public int getCapacityKids() {
		return capacityKids;
	}

	public void setCapacityKids(int capacityKids) {
		this.capacityKids = capacityKids;
	}

	@XmlElement(name = "CapacityExtras")
	public int getCapacityExtras() {
		return capacityExtras;
	}

	public void setCapacityExtras(int capacityExtras) {
		this.capacityExtras = capacityExtras;
	}

	@XmlElement(name = "CapacityTotal")
	public int getCapacityTotal() {
		return capacityTotal;
	}

	public void setCapacityTotal(int capacityTotal) {
		this.capacityTotal = capacityTotal;
	}

	@XmlElement(name = "CapacityChildAgeFrom")
	public int getCapacityChildAgeFrom() {
		return capacityChildAgeFrom;
	}

	public void setCapacityChildAgeFrom(int capacityChildAgeFrom) {
		this.capacityChildAgeFrom = capacityChildAgeFrom;
	}

	@XmlElement(name = "CapacityChildAgeTo")
	public int getCapacityChildAgeTo() {
		return capacityChildAgeTo;
	}

	public void setCapacityChildAgeTo(int capacityChildAgeTo) {
		this.capacityChildAgeTo = capacityChildAgeTo;
	}

	@XmlElement(name = "CapacityJuniorAgeFrom")
	public int getCapacityJuniorAgeFrom() {
		return capacityJuniorAgeFrom;
	}

	public void setCapacityJuniorAgeFrom(int capacityJuniorAgeFrom) {
		this.capacityJuniorAgeFrom = capacityJuniorAgeFrom;
	}

	@XmlElement(name = "CapacityJuniorAgeTo")
	public int getCapacityJuniorAgeTo() {
		return capacityJuniorAgeTo;
	}

	public void setCapacityJuniorAgeTo(int capacityJuniorAgeTo) {
		this.capacityJuniorAgeTo = capacityJuniorAgeTo;
	}

	@XmlElement(name = "RoomView")
	public String getRoomView() {
		return roomView;
	}

	public void setRoomView(String roomView) {
		this.roomView = roomView;
	}

	@XmlElement(name = "Bedding")
	public String getBedding() {
		return bedding;
	}

	public void setBedding(String bedding) {
		this.bedding = bedding;
	}

	@XmlElement(name = "ImageUrl")
	public String getImageUrl() {
		return imageUrl;
	}

	public void setImageUrl(String imageUrl) {
		this.imageUrl = imageUrl;
	}

	@Override
	public String toString() {
		return "Room [id=" + id + ", name=" + name + ", description=" + description + ", mealPlans=" + mealPlans
				+ ", capacityAdults=" + capacityAdults + ", capacityKids=" + capacityKids + ", capacityExtras="
				+ capacityExtras + ", capacityTotal=" + capacityTotal + ", capacityChildAgeFrom=" + capacityChildAgeFrom
				+ ", capacityChildAgeTo=" + capacityChildAgeTo + ", capacityJuniorAgeFrom=" + capacityJuniorAgeFrom
				+ ", capacityJuniorAgeTo=" + capacityJuniorAgeTo + ", roomView=" + roomView + ", bedding=" + bedding
				+ ", imageUrl=" + imageUrl + "]";
	}
	
	
	
}