package com.contravel.globalizer.hotelbeds.hotels;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "name", "description", "zoneCode", "coordinates", "address", "city", "license",
		"phones", "rooms", "images" })
public class Hotel {
	@XmlAttribute
	protected String code;
	@XmlAttribute
	protected String countryCode;
	@XmlAttribute
	protected String stateCode;
	@XmlAttribute
	protected String destinationCode;
	@XmlAttribute
	protected String categoryCode;
	@XmlAttribute
	protected String categoryGroupCode;
	@XmlAttribute
	protected String chainCode;
	@XmlElement(required = true)
	protected String name;
	@XmlElement(required = true)
	protected String description;
	@XmlElement(required = true)
	protected String zoneCode;
	@XmlElement(required = true)
	protected Coordinates coordinates;
	@XmlElement(required = true)
	protected String address;
	@XmlElement(required = true)
	protected String city;
	@XmlElement(required = true)
	protected String license;
	@XmlElement(required = true)
	protected Phones phones;
	@XmlElement(required = true)
	protected Rooms rooms;
	@XmlElement(required = true)
	protected Images images;
	public String getCode() {
		return code;
	}
	public void setCode(String code) {
		this.code = code;
	}
	public String getCountryCode() {
		return countryCode;
	}
	public void setCountryCode(String countryCode) {
		this.countryCode = countryCode;
	}
	public String getStateCode() {
		return stateCode;
	}
	public void setStateCode(String stateCode) {
		this.stateCode = stateCode;
	}
	public String getDestinationCode() {
		return destinationCode;
	}
	public void setDestinationCode(String destinationCode) {
		this.destinationCode = destinationCode;
	}
	public String getCategoryCode() {
		return categoryCode;
	}
	public void setCategoryCode(String categoryCode) {
		this.categoryCode = categoryCode;
	}
	public String getCategoryGroupCode() {
		return categoryGroupCode;
	}
	public void setCategoryGroupCode(String categoryGroupCode) {
		this.categoryGroupCode = categoryGroupCode;
	}
	public String getChainCode() {
		return chainCode;
	}
	public void setChainCode(String chainCode) {
		this.chainCode = chainCode;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getDescription() {
		return description;
	}
	public void setDescription(String description) {
		this.description = description;
	}
	public String getZoneCode() {
		return zoneCode;
	}
	public void setZoneCode(String zoneCode) {
		this.zoneCode = zoneCode;
	}
	public Coordinates getCoordinates() {
		if(coordinates == null) {
			coordinates = new Coordinates();
		}
		return coordinates;
	}
	public void setCoordinates(Coordinates coordinates) {
		this.coordinates = coordinates;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getLicense() {
		return license;
	}
	public void setLicense(String license) {
		this.license = license;
	}
	public Phones getPhones() {
		if(phones == null) {
			phones = new Phones();
		}
		return phones;
	}
	public void setPhones(Phones phones) {
		this.phones = phones;
	}
	public Rooms getRooms() {
		if(rooms == null) {
			rooms = new Rooms();
		}
		return rooms;
	}
	public void setRooms(Rooms rooms) {
		this.rooms = rooms;
	}
	public Images getImages() {
		if(images == null) {
			images = new Images();
		}
		return images;
	}
	public void setImages(Images images) {
		this.images = images;
	}
	@Override
	public String toString() {
		return "Hotel [code=" + code + ", countryCode=" + countryCode + ", stateCode=" + stateCode
				+ ", destinationCode=" + destinationCode + ", categoryCode=" + categoryCode + ", categoryGroupCode="
				+ categoryGroupCode + ", chainCode=" + chainCode + ", name=" + name + ", description=" + description
				+ ", zoneCode=" + zoneCode + ", coordinates=" + coordinates + ", address=" + address + ", city=" + city
				+ ", license=" + license + ", phones=" + phones + ", rooms=" + rooms + ", images=" + images + "]";
	}
	
}
