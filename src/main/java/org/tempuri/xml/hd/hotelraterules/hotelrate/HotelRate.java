package org.tempuri.xml.hd.hotelraterules.hotelrate;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.hotelraterules.hotelrate.room.Room;
import org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan.Contact;

@XmlType(propOrder = { "id", "name", "description", "hotelPath", "checkIn", "checkOut", "totalRooms", "image",
		"adultOnly", "address", "airportReference", "additionalCharges", "available", "services", "rooms", "category",
		"contact", "destinationId", "reviews" })
public class HotelRate {
	private String id;
	private String name;
	private String description;
	private String hotelPath;
	private String checkIn;
	private String checkOut;
	private String totalRooms;
	private String image;
	private String adultOnly;
	private Address address;
	private AirportReference airportReference;
	private String additionalCharges;
	private Available available;
	private List<Service> services;
	private List<Room> rooms;
	private String category;
	private Contact contact;
	private int destinationId;
	private String reviews;

	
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

	@XmlElement(name = "HotelPath")
	public String getHotelPath() {
		return hotelPath;
	}

	public void setHotelPath(String hotelPath) {
		this.hotelPath = hotelPath;
	}

	@XmlElement(name = "CheckIn")
	public String getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(String checkIn) {
		this.checkIn = checkIn;
	}

	@XmlElement(name = "CheckOut")
	public String getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(String checkOut) {
		this.checkOut = checkOut;
	}

	@XmlElement(name = "TotalRooms")
	public String getTotalRooms() {
		return totalRooms;
	}

	public void setTotalRooms(String totalRooms) {
		this.totalRooms = totalRooms;
	}

	
	@XmlElement(name = "Image")
	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	@XmlElement(name = "AdultOnly")
	public String getAdultOnly() {
		return adultOnly;
	}

	public void setAdultOnly(String adultOnly) {
		this.adultOnly = adultOnly;
	}

	@XmlElement(name = "Address")
	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@XmlElement(name = "AirportReference")
	public AirportReference getAirportReference() {
		return airportReference;
	}

	public void setAirportReference(AirportReference airportReference) {
		this.airportReference = airportReference;
	}

	
	@XmlElement(name = "AdditionalCharges")
	public String getAdditionalCharges() {
		return additionalCharges;
	}

	public void setAdditionalCharges(String additionalCharges) {
		this.additionalCharges = additionalCharges;
	}

	
	@XmlElement(name = "Available")
	public Available getAvailable() {
		return available;
	}

	public void setAvailable(Available available) {
		this.available = available;
	}

    @XmlElementWrapper(name = "Services")
    @XmlElement(name = "Service")
	public List<Service> getServices() {
		return services;
	}

	public void setServices(List<Service> services) {
		this.services = services;
	}

	@XmlElementWrapper(name = "Rooms")
	@XmlElement(name = "Room")
	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}

	@XmlElement(name = "Category")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@XmlElement(name = "Contact")
	public Contact getContact() {
		return contact;
	}

	public void setContact(Contact contact) {
		this.contact = contact;
	}

	@XmlElement(name = "DestinationId")
	public int getDestinationId() {
		return destinationId;
	}

	public void setDestinationId(int destinationId) {
		this.destinationId = destinationId;
	}

	@XmlElement(name = "Reviews")
	public String getReviews() {
		return reviews;
	}

	public void setReviews(String reviews) {
		this.reviews = reviews;
	}

	@Override
	public String toString() {
		return "HotelRate [id=" + id + ", name=" + name + ", description=" + description + ", hotelPath=" + hotelPath
				+ ", checkIn=" + checkIn + ", checkOut=" + checkOut + ", totalRooms=" + totalRooms + ", image=" + image
				+ ", adultOnly=" + adultOnly + ", address=" + address + ", airportReference=" + airportReference
				+ ", additionalCharges=" + additionalCharges + ", available=" + available + ", services=" + services
				+ ", rooms=" + rooms + ", category=" + category + ", contact=" + contact + ", destnationId="
				+ destinationId + ", reviews=" + reviews + "]";
	}
}
