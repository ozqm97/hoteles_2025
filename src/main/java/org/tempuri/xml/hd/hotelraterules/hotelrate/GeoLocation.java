package org.tempuri.xml.hd.hotelraterules.hotelrate;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "distance", "distanceUnit", "latitud", "longitude" })
public class GeoLocation {
	private String distance;
	private String distanceUnit;
	private Double latitud;
	private Double longitude;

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

	@XmlElement(name = "Latitud")
	public Double getLatitud() {
		return latitud;
	}

	public void setLatitud(Double latitud) {
		this.latitud = latitud;
	}

	@XmlElement(name = "Longitude")
	public Double getLongitude() {
		return longitude;
	}

	public void setLongitude(Double longitude) {
		this.longitude = longitude;
	}

	@Override
	public String toString() {
		return "GeoLocation [distance=" + distance + ", distanceUnit=" + distanceUnit + ", latitud=" + latitud
				+ ", longitude=" + longitude + "]";
	}

}
