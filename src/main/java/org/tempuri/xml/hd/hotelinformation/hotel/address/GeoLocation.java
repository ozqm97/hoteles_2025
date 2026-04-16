package org.tempuri.xml.hd.hotelinformation.hotel.address;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "distance", "distanceUnit", "latitude", "longitude" })
public class GeoLocation {

	private String distance;
	private String distanceUnit;
	private double latitude;
	private double longitude;

	@XmlElement(name = "Distance")
	public String getDistance() {
		return distance;
	}

	public void setDistance(String distance) {
		this.distance = distance;
	}

	@XmlElement(name = "DistanceUnit")
	public String getDistanceUnit() {
		return distanceUnit;
	}

	public void setDistanceUnit(String distanceUnit) {
		this.distanceUnit = distanceUnit;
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

}
