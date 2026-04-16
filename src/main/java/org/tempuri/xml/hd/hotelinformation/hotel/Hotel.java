package org.tempuri.xml.hd.hotelinformation.hotel;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.hotelinformation.hotel.address.Address;

@XmlType(propOrder = { "id", "name", "description", "accommodationType", "hotelPath", "thumbnailUrl",
		"shortDescription", "checkIn", "checkOut", "totalRooms", "image", "chain", "adultOnly", "destinationPath",
		"address", "additionalCharges", "notices", "services", "category", "destinationId", "location", "galleries" })
public class Hotel {

	private String id;
	private String name;
	private String description;
	private String accommodationType;
	private String hotelPath;
	private String thumbnailUrl;
	private String shortDescription;
	private String checkIn;
	private String checkOut;
	private int totalRooms;
	private String image;
	private Chain chain;
	private String adultOnly;
	private String destinationPath;
	private Address address;
	private String additionalCharges;
	private String notices;
	private List<Service> services;
	private String category;
	private String destinationId;
	private Location location;
	private List<Image> galleries;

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

	@XmlElement(name = "AccommodationType")
	public String getAccommodationType() {
		return accommodationType;
	}

	public void setAccommodationType(String accommodationType) {
		this.accommodationType = accommodationType;
	}

	@XmlElement(name = "HotelPath")
	public String getHotelPath() {
		return hotelPath;
	}

	public void setHotelPath(String hotelPath) {
		this.hotelPath = hotelPath;
	}

	@XmlElement(name = "ThumbnailUrl")
	public String getThumbnailUrl() {
		return thumbnailUrl;
	}

	public void setThumbnailUrl(String thumbnailUrl) {
		this.thumbnailUrl = thumbnailUrl;
	}

	@XmlElement(name = "ShortDescription")
	public String getShortDescription() {
		return shortDescription;
	}

	public void setShortDescription(String shortDescription) {
		this.shortDescription = shortDescription;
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
	public int getTotalRooms() {
		return totalRooms;
	}

	public void setTotalRooms(int totalRooms) {
		this.totalRooms = totalRooms;
	}

	@XmlElement(name = "Image")
	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	@XmlElement(name = "Chain")
	public Chain getChain() {
		return chain;
	}

	public void setChain(Chain chain) {
		this.chain = chain;
	}

	@XmlElement(name = "AdultOnly")
	public String getAdultOnly() {
		return adultOnly;
	}

	public void setAdultOnly(String adultOnly) {
		this.adultOnly = adultOnly;
	}

	@XmlElement(name = "DestinationPath")
	public String getDestinationPath() {
		return destinationPath;
	}

	public void setDestinationPath(String destinationPath) {
		this.destinationPath = destinationPath;
	}

	@XmlElement(name = "Address")
	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@XmlElement(name = "AdditionalCharges")
	public String getAdditionalCharges() {
		return additionalCharges;
	}

	public void setAdditionalCharges(String additionalCharges) {
		this.additionalCharges = additionalCharges;
	}

	@XmlElement(name = "Notices")
	public String getNotices() {
		return notices;
	}

	public void setNotices(String notices) {
		this.notices = notices;
	}

	@XmlElementWrapper(name = "Services")
	@XmlElement(name = "Service")
	public List<Service> getServices() {
		return services;
	}

	public void setServices(List<Service> services) {
		this.services = services;
	}

	@XmlElement(name = "Category")
	public String getCategory() {
		return category;
	}

	public void setCategory(String category) {
		this.category = category;
	}

	@XmlElement(name = "DestinationId")
	public String getDestinationId() {
		return destinationId;
	}

	public void setDestinationId(String destinationId) {
		this.destinationId = destinationId;
	}

	@XmlElement(name = "Location")
	public Location getLocation() {
		return location;
	}

	public void setLocation(Location location) {
		this.location = location;
	}

	@XmlElementWrapper(name = "Galleries")
	@XmlElement(name = "Image")
	public List<Image> getGalleries() {
		return galleries;
	}

	public void setGalleries(List<Image> galleries) {
		this.galleries = galleries;
	}

	@Override
	public String toString() {
		return "Hotel [id=" + id + ", name=" + name + ", description=" + description + ", accommodationType="
				+ accommodationType + ", hotelPath=" + hotelPath + ", thumbnailUrl=" + thumbnailUrl
				+ ", shortDescription=" + shortDescription + ", checkIn=" + checkIn + ", checkOut=" + checkOut
				+ ", totalRooms=" + totalRooms + ", image=" + image + ", chain=" + chain + ", adultOnly=" + adultOnly
				+ ", destinationPath=" + destinationPath + ", address=" + address + ", additionalCharges="
				+ additionalCharges + ", notices=" + notices + ", services=" + services + ", category=" + category
				+ ", location=" + location + ", galleries=" + galleries + "]";
	}

}
