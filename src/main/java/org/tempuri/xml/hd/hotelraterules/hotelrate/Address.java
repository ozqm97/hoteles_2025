package org.tempuri.xml.hd.hotelraterules.hotelrate;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "city", "country", "geoLocation", "neighborhood", "state", "street", "zipCode" })
public class Address {

	private City city;
	private Country country;
	private GeoLocation geoLocation;
	private String neighborhood;
	private State state;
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

	@XmlElement(name = "Neighborhood")
	public String getNeighborhood() {
		return neighborhood;
	}

	public void setNeighborhood(String neighborhood) {
		this.neighborhood = neighborhood;
	}

	@XmlElement(name = "State")
	public State getState() {
		return state;
	}

	public void setState(State state) {
		this.state = state;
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
		return "Address [city=" + city + ", country=" + country + ", geoLocation=" + geoLocation + ", neighborhood="
				+ neighborhood + ", state=" + state + ", street=" + street + ", zipCode=" + zipCode + "]";
	}

}
