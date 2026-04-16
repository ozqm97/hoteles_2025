package org.tempuri.xml.hd.book.reservation;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.Error;
import org.tempuri.xml.hd.book.reservation.booking.Booking;

@XmlRootElement(name = "Bookings")
@XmlType(propOrder = { "booking", "error" })
public class Bookings {

	private List<Booking> booking;
	private Error error;

	@XmlElement(name = "Booking")
	public List<Booking> getBooking() {
		return booking;
	}

	public void setBooking(List<Booking> booking) {
		this.booking = booking;
	}

	@XmlElement(name = "Error")
	public Error getError() {
		return error;
	}

	public void setError(Error error) {
		this.error = error;
	}
	
	

}