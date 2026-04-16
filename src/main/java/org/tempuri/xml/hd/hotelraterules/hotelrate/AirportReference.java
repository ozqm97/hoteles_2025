package org.tempuri.xml.hd.hotelraterules.hotelrate;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = {"distanceTo", "minutesTo"})
public class AirportReference {
	private String distanceTo;
	private String minutesTo;

	@XmlElement(name = "DistanceTo")
	public String getDistanceTo() {
		return distanceTo;
	}

	public void setDistanceTo(String distanceTo) {
		this.distanceTo = distanceTo;
	}

	@XmlElement(name = "MinutesTo")
	public String getMinutesTo() {
		return minutesTo;
	}

	public void setMinutesTo(String minutesTo) {
		this.minutesTo = minutesTo;
	}

	@Override
	public String toString() {
		return "AirportReference [distanceTo=" + distanceTo + ", minutesTo=" + minutesTo + "]";
	}
	
	

}
