package org.tempuri.xml.hd.book;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

import org.tempuri.xml.hd.Error;

@XmlRootElement(name = "BookingResponse")
@XmlType(propOrder = { "confirmationid", "airlinepnr", "currency", "total", "statusinternet", "statusbooking",
		"statuspayment", "effective", "operatorname", "operatoremail", "rooms", "error" })
public class Booking {
	private String confirmationid;
	private String airlinepnr;
	private String currency;
	private String total;
	private String statusinternet;
	private String statusbooking;
	private String statuspayment;
	private String effective;
	private String operatorname;
	private String operatoremail;
	private List<Room> rooms;
	private Error error;

	@XmlElement(name = "confirmationid")
	public String getConfirmationid() {
		return confirmationid;
	}

	public void setConfirmationid(String confirmationid) {
		this.confirmationid = confirmationid;
	}

	@XmlElement(name = "airlinepnr")
	public String getAirlinepnr() {
		return airlinepnr;
	}

	public void setAirlinepnr(String airlinepnr) {
		this.airlinepnr = airlinepnr;
	}

	@XmlElement(name = "currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@XmlElement(name = "total")
	public String getTotal() {
		return total;
	}

	public void setTotal(String total) {
		this.total = total;
	}

	@XmlElement(name = "statusinternet")
	public String getStatusinternet() {
		return statusinternet;
	}

	public void setStatusinternet(String statusinternet) {
		this.statusinternet = statusinternet;
	}

	@XmlElement(name = "statusbooking")
	public String getStatusbooking() {
		return statusbooking;
	}

	public void setStatusbooking(String statusbooking) {
		this.statusbooking = statusbooking;
	}

	@XmlElement(name = "statuspayment")
	public String getStatuspayment() {
		return statuspayment;
	}

	public void setStatuspayment(String statuspayment) {
		this.statuspayment = statuspayment;
	}

	@XmlElement(name = "effective")
	public String getEffective() {
		return effective;
	}

	public void setEffective(String effective) {
		this.effective = effective;
	}

	@XmlElement(name = "operatorname")
	public String getOperatorname() {
		return operatorname;
	}

	public void setOperatorname(String operatorname) {
		this.operatorname = operatorname;
	}

	@XmlElement(name = "operatoremail")
	public String getOperatoremail() {
		return operatoremail;
	}

	public void setOperatoremail(String operatoremail) {
		this.operatoremail = operatoremail;
	}

	@XmlElementWrapper(name = "Rooms")
	@XmlElement(name = "Room")
	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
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
		return "Booking [confirmationid=" + confirmationid + ", airlinepnr=" + airlinepnr + ", currency=" + currency
				+ ", total=" + total + ", statusinternet=" + statusinternet + ", statusbooking=" + statusbooking
				+ ", statuspayment=" + statuspayment + ", effective=" + effective + ", operatorname=" + operatorname
				+ ", operatoremail=" + operatoremail + ", rooms=" + rooms + ", error=" + error + "]";
	}

}
