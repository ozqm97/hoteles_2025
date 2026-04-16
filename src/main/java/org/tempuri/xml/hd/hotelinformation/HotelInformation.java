package org.tempuri.xml.hd.hotelinformation;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;
import org.tempuri.xml.hd.Error;
import org.tempuri.xml.hd.hotelinformation.hotel.Hotel;

@XmlRootElement(name = "HotelInformation")
@XmlType(propOrder = { "hotel", "error" })
public class HotelInformation {
	private Hotel hotel;
	private Error error;

	@XmlElement(name = "Hotel")
	public Hotel getHotel() {
		return hotel;
	}

	public void setHotel(Hotel hotel) {
		this.hotel = hotel;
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
		return "HotelInformation [hotel=" + hotel + "]";
	}

}
