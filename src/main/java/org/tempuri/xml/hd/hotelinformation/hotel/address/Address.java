package org.tempuri.xml.hd.hotelinformation.hotel.address;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "city", "country", "geoLocation", "street", "zipCode" })
public class Address {

	private City city;
	private Country country;
	private GeoLocation geoLocation;
	private String street;
	private String zipCode;

	@XmlElement(name = "City")
	public City getCity() {
		return city;
	}

	public void setCity(City city) {
		this.city = city;
	}

	@XmlElement(name = "Country")
	public Country getCountry() {
		return country;
	}

	public void setCountry(Country country) {
		this.country = country;
	}

	@XmlElement(name = "GeoLocation")
	public GeoLocation getGeoLocation() {
		return geoLocation;
	}

	public void setGeoLocation(GeoLocation geoLocation) {
		this.geoLocation = geoLocation;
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

	@Override
	public String toString() {
		return "Address [city=" + city + ", country=" + country + ", geoLocation=" + geoLocation + ", street=" + street
				+ ", zipCode=" + zipCode + "]";
	}
	
	

}
