package org.tempuri.xml.hd.quotehotels.hotel;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.quotehotels.hotel.destination.Destination;
import org.tempuri.xml.hd.quotehotels.hotel.room.Room;

@XmlType(propOrder = { "id", "name", "description", "cityId", "cityName", "countryId", "countryName", "street",
		"zipCode", "categoryId", "locationName", "image", "path", "currency", "status", "latitude", "longitude",
		"additionalCharges", "order", "destination", "reviews", "services", "themes", "interfaceInfo", "isBindingRate", "rooms" })
public class Hotel {

	private String id;
	private String name;
	private String description;
	private String cityId;
	private String cityName;
	private String countryId;
	private String countryName;
	private String street;
	private String zipCode;
	private String categoryId;
	private String locationName;
	private String image;
	private String path;
	private String currency;
	private String status;
	private double latitude;
	private double longitude;
	private String additionalCharges;
	private String order;
	private Destination destination;
	private String reviews;
	private List<Service> services;
	private String themes;
	private InterfaceInfo interfaceInfo;
	private String isBindingRate;
	private List<Room> rooms;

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

	@XmlElement(name = "CityId")
	public String getCityId() {
		return cityId;
	}

	public void setCityId(String cityId) {
		this.cityId = cityId;
	}

	@XmlElement(name = "CityName")
	public String getCityName() {
		return cityName;
	}

	public void setCityName(String cityName) {
		this.cityName = cityName;
	}

	@XmlElement(name = "CountryId")
	public String getCountryId() {
		return countryId;
	}

	public void setCountryId(String countryId) {
		this.countryId = countryId;
	}

	@XmlElement(name = "CountryName")
	public String getCountryName() {
		return countryName;
	}

	public void setCountryName(String countryName) {
		this.countryName = countryName;
	}

	@XmlElement(name = "Street")
	public String getStreet() {
		return street;
	}

	public void setStreet(String street) {
		this.street = street;
	}

	@XmlElement(name = "ZipCode")
	public String getZipCode() {
		return zipCode;
	}

	public void setZipCode(String zipCode) {
		this.zipCode = zipCode;
	}

	@XmlElement(name = "CategoryId")
	public String getCategoryId() {
		return categoryId;
	}

	public void setCategoryId(String categoryId) {
		this.categoryId = categoryId;
	}

	@XmlElement(name = "LocationName")
	public String getLocationName() {
		return locationName;
	}

	public void setLocationName(String locationName) {
		this.locationName = locationName;
	}

	@XmlElement(name = "Image")
	public String getImage() {
		return image;
	}

	public void setImage(String image) {
		this.image = image;
	}

	@XmlElement(name = "Path")
	public String getPath() {
		return path;
	}

	public void setPath(String path) {
		this.path = path;
	}

	@XmlElement(name = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@XmlElement(name = "Status")
	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@XmlElement(name = "Latitude")
	public double getLatitude() {
		return latitude;
	}

	public void setLatitude(double latitude) {
		this.latitude = latitude;
	}

	@XmlElement(name = "Longitude")
	public double getLongitude() {
		return longitude;
	}

	public void setLongitude(double longitude) {
		this.longitude = longitude;
	}

	@XmlElement(name = "AdditionalCharges")
	public String getAdditionalCharges() {
		return additionalCharges;
	}

	public void setAdditionalCharges(String additionalCharges) {
		this.additionalCharges = additionalCharges;
	}

	@XmlElement(name = "Order")
	public String getOrder() {
		return order;
	}

	public void setOrder(String order) {
		this.order = order;
	}

	@XmlElement(name = "Destination")
	public Destination getDestination() {
		return destination;
	}

	public void setDestination(Destination destination) {
		this.destination = destination;
	}

	@XmlElement(name = "Reviews")
	public String getReviews() {
		return reviews;
	}

	public void setReviews(String reviews) {
		this.reviews = reviews;
	}

    @XmlElementWrapper(name = "Services")
    @XmlElement(name = "Service")
	public List<Service> getServices() {
		return services;
	}

	public void setServices(List<Service> services) {
		this.services = services;
	}

    @XmlElement(name = "Themes")
	public String getThemes() {
		return themes;
	}

	public void setThemes(String themes) {
		this.themes = themes;
	}

    @XmlElement(name = "InterfaceInfo")
	public InterfaceInfo getInterfaceInfo() {
		return interfaceInfo;
	}

	public void setInterfaceInfo(InterfaceInfo interfaceInfo) {
		this.interfaceInfo = interfaceInfo;
	}

	 @XmlElement(name = "IsBindingRate")
	public String getIsBindingRate() {
		return isBindingRate;
	}

	public void setIsBindingRate(String isBindingRate) {
		this.isBindingRate = isBindingRate;
	}

	@XmlElementWrapper(name = "Rooms")
	@XmlElement(name = "Room")
	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}

	@Override
	public String toString() {
		return "Hotel [id=" + id + ", name=" + name + ", description=" + description + ", cityId=" + cityId
				+ ", cityName=" + cityName + ", countryId=" + countryId + ", countryName=" + countryName + ", street="
				+ street + ", zipCode=" + zipCode + ", categoryId=" + categoryId + ", locationName=" + locationName
				+ ", image=" + image + ", path=" + path + ", currency=" + currency + ", status=" + status
				+ ", latitude=" + latitude + ", longitude=" + longitude + ", additionalCharges=" + additionalCharges
				+ ", order=" + order + ", destination=" + destination + ", reviews=" + reviews + ", services="
				+ services + ", themes=" + themes + ", interfaceInfo=" + interfaceInfo + ", isBindingRate="
				+ isBindingRate + ", rooms=" + rooms + "]";
	}

}