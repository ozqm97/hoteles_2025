package org.tempuri.xml.hd.hotelraterules;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.Error;
import org.tempuri.xml.hd.hotelraterules.hotelrate.HotelRate;


@XmlRootElement(name = "HotelRateRules")
@XmlType(propOrder = {"hotelRate", "error"})
public class HotelRateRules {
	private HotelRate hotelRate;
	private Error error;

    @XmlElement(name = "HotelRate")
	public HotelRate getHotelRate() {
		return hotelRate;
	}

	public void setHotelRate(HotelRate hotelRate) {
		this.hotelRate = hotelRate;
	}

    @XmlElement(name = "Error")
	public Error getError() {
		return error;
	}

	public void setError(Error error) {
		this.error = error;
	}

	@Override
	public String toString() {
		return "HotelRateRules [hotelRate=" + hotelRate + ", error=" + error + "]";
	}

}
