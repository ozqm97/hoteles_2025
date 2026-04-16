package org.tempuri.xml.hd.book.request;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlTransient;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "Request")
@XmlType(propOrder = { "affiliateId", "language", "currency", "bookingReference", "firstName", "lastName",
		"emailAddress", "clientCountry", "country", "address", "city", "state", "zip", "total", "phone", "hotel", "payments" })
public class RequestBook {
	private String affiliateId;
	private String language;
	private String currency;
	private String bookingReference;
	private String firstName;
	private String lastName;
	private String emailAddress;
	private String clientCountry;
	private String country;
	private String address;
	private String city;
	private String state;
	private String zip;
	private String total;
	private List<Phone> phone;
	private List<Hotel> hotel;
	private List<AgencyCreditPayment> payments;
	
	@XmlElement(name = "affiliateid")
	public String getAffiliateId() {
		return affiliateId;
	}
	public void setAffiliateId(String affiliateId) {
		this.affiliateId = affiliateId;
	}
	
	@XmlElement(name = "language")
	public String getLanguage() {
		return language;
	}
	public void setLanguage(String language) {
		this.language = language;
	}
	@XmlElement(name = "currency")
	public String getCurrency() {
		return currency;
	}
	public void setCurrency(String currency) {
		this.currency = currency;
	}
	
	@XmlElement(name = "bookingreference")
	public String getBookingReference() {
		return bookingReference;
	}
	public void setBookingReference(String bookingReference) {
		this.bookingReference = bookingReference;
	}
	
	@XmlElement(name = "firstname")
	public String getFirstName() {
		return firstName;
	}
	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}
	
	@XmlElement(name = "lastname")
	public String getLastName() {
		return lastName;
	}
	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
	
	@XmlElement(name = "emailaddress")
	public String getEmailAddress() {
		return emailAddress;
	}
	public void setEmailAddress(String emailAddress) {
		this.emailAddress = emailAddress;
	}
	
	@XmlElement(name = "clientcountry")
	public String getClientCountry() {
		return clientCountry;
	}
	public void setClientCountry(String clientCountry) {
		this.clientCountry = clientCountry;
	}
	
	@XmlElement(name = "country")
	public String getCountry() {
		return country;
	}
	public void setCountry(String country) {
		this.country = country;
	}
	
	@XmlElement(name = "address")
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	
	@XmlElement(name = "city")
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	
	@XmlElement(name = "state")
	public String getState() {
		return state;
	}
	public void setState(String state) {
		this.state = state;
	}
	
	@XmlElement(name = "zip")
	public String getZip() {
		return zip;
	}
	public void setZip(String zip) {
		this.zip = zip;
	}
	
	@XmlElement(name = "total")
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	
	@XmlElementWrapper(name = "phones")
	@XmlElement(name = "phone")
	public List<Phone> getPhone() {
		return phone;
	}
	public void setPhone(List<Phone> phone) {
		this.phone = phone;
	}
	
	@XmlElementWrapper(name = "hotels")
	@XmlElement(name = "hotel")
	public List<Hotel> getHotel() {
		return hotel;
	}
	public void setHotel(List<Hotel> hotel) {
		this.hotel = hotel;
	}
	
	@XmlElementWrapper(name = "payments")
	@XmlElement(name = "agencycreditpayment")
	public List<AgencyCreditPayment> getPayments() {
		return payments;
	}
	public void setPayments(List<AgencyCreditPayment> payments) {
		this.payments = payments;
	}
	
	@Override
	public String toString() {
		return "RequestBook [affiliateId=" + affiliateId + ", language=" + language + ", currency=" + currency
				+ ", bookingReference=" + bookingReference + ", firstName=" + firstName + ", lastName=" + lastName
				+ ", emailAddress=" + emailAddress + ", clientCountry=" + clientCountry + ", country=" + country
				+ ", address=" + address + ", city=" + city + ", state=" + state + ", zip=" + zip + ", total=" + total
				+ ", phone=" + phone + ", hotel=" + hotel + ", payments=" + payments + "]";
	}
	
	

}
