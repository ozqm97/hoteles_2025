package org.tempuri.xml.hd.book.reservation.booking;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "affiliate", "bookingId", "type", "online", "bookingState", "paymentState", "productId",
		"serviceId", "productName", "serviceName", "bookingDate", "bookingAmmountUs", "leavingDate", "returnDate",
		"adults", "children", "customerFirstName", "customerLastName", "customerCity", "customerState",
		"customerCountry", "customerPhone", "customerEmail", "currency", "processed", "chageDate", "commissionAmount",
		"taxAmount", "providerConfirmation" })
public class Booking {

	private String affiliate;
	private String bookingId;
	private String type;
	private String online;
	private String bookingState;
	private String paymentState;
	private String productId;
	private String serviceId;
	private String productName;
	private String serviceName;
	private String bookingDate;
	private String bookingAmmountUs;
	private String leavingDate;
	private String returnDate;
	private int adults;
	private int children;
	private String customerFirstName;
	private String customerLastName;
	private String customerCity;
	private String customerState;
	private String customerCountry;
	private String customerPhone;
	private String customerEmail;
	private String currency;
	private String processed;
	private String chageDate;
	private String commissionAmount;
	private String taxAmount;
	private String providerConfirmation;

	@XmlElement(name = "Affiliate")
	public String getAffiliate() {
		return affiliate;
	}

	public void setAffiliate(String affiliate) {
		this.affiliate = affiliate;
	}

	@XmlElement(name = "BookingId")
	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	@XmlElement(name = "Type")
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	@XmlElement(name = "Online")
	public String getOnline() {
		return online;
	}

	public void setOnline(String online) {
		this.online = online;
	}

	@XmlElement(name = "BookingState")
	public String getBookingState() {
		return bookingState;
	}

	public void setBookingState(String bookingState) {
		this.bookingState = bookingState;
	}

	@XmlElement(name = "PaymentState")
	public String getPaymentState() {
		return paymentState;
	}

	public void setPaymentState(String paymentState) {
		this.paymentState = paymentState;
	}

	@XmlElement(name = "ProductId")
	public String getProductId() {
		return productId;
	}

	public void setProductId(String productId) {
		this.productId = productId;
	}

	@XmlElement(name = "ServiceId")
	public String getServiceId() {
		return serviceId;
	}

	public void setServiceId(String serviceId) {
		this.serviceId = serviceId;
	}

	@XmlElement(name = "ProductName")
	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	@XmlElement(name = "ServiceName")
	public String getServiceName() {
		return serviceName;
	}

	public void setServiceName(String serviceName) {
		this.serviceName = serviceName;
	}

	@XmlElement(name = "BookingDate")
	public String getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(String bookingDate) {
		this.bookingDate = bookingDate;
	}

	@XmlElement(name = "BookingAmmountUs")
	public String getBookingAmmountUs() {
		return bookingAmmountUs;
	}

	public void setBookingAmmountUs(String bookingAmmountUs) {
		this.bookingAmmountUs = bookingAmmountUs;
	}

	@XmlElement(name = "LeavingDate")
	public String getLeavingDate() {
		return leavingDate;
	}

	public void setLeavingDate(String leavingDate) {
		this.leavingDate = leavingDate;
	}

	@XmlElement(name = "ReturnDate")
	public String getReturnDate() {
		return returnDate;
	}

	public void setReturnDate(String returnDate) {
		this.returnDate = returnDate;
	}

	@XmlElement(name = "Adults")
	public int getAdults() {
		return adults;
	}

	public void setAdults(int adults) {
		this.adults = adults;
	}

	@XmlElement(name = "Children")
	public int getChildren() {
		return children;
	}

	public void setChildren(int children) {
		this.children = children;
	}

	@XmlElement(name = "CustomerFirstName")
	public String getCustomerFirstName() {
		return customerFirstName;
	}

	public void setCustomerFirstName(String customerFirstName) {
		this.customerFirstName = customerFirstName;
	}

	@XmlElement(name = "CustomerLastName")
	public String getCustomerLastName() {
		return customerLastName;
	}

	public void setCustomerLastName(String customerLastName) {
		this.customerLastName = customerLastName;
	}

	@XmlElement(name = "CustomerCity")
	public String getCustomerCity() {
		return customerCity;
	}

	public void setCustomerCity(String customerCity) {
		this.customerCity = customerCity;
	}

	@XmlElement(name = "CustomerState")
	public String getCustomerState() {
		return customerState;
	}

	public void setCustomerState(String customerState) {
		this.customerState = customerState;
	}

	@XmlElement(name = "CustomerCountry")
	public String getCustomerCountry() {
		return customerCountry;
	}

	public void setCustomerCountry(String customerCountry) {
		this.customerCountry = customerCountry;
	}

	@XmlElement(name = "CustomerPhone")
	public String getCustomerPhone() {
		return customerPhone;
	}

	public void setCustomerPhone(String customerPhone) {
		this.customerPhone = customerPhone;
	}

	@XmlElement(name = "CustomerEmail")
	public String getCustomerEmail() {
		return customerEmail;
	}

	public void setCustomerEmail(String customerEmail) {
		this.customerEmail = customerEmail;
	}

	@XmlElement(name = "Currency")
	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	@XmlElement(name = "Processed")
	public String getProcessed() {
		return processed;
	}

	public void setProcessed(String processed) {
		this.processed = processed;
	}

	@XmlElement(name = "ChangeDate")
	public String getChageDate() {
		return chageDate;
	}

	public void setChageDate(String chageDate) {
		this.chageDate = chageDate;
	}

	@XmlElement(name = "CommissionAmount")
	public String getCommissionAmount() {
		return commissionAmount;
	}

	public void setCommissionAmount(String commissionAmount) {
		this.commissionAmount = commissionAmount;
	}

	@XmlElement(name = "TaxAmount")
	public String getTaxAmount() {
		return taxAmount;
	}

	public void setTaxAmount(String taxAmount) {
		this.taxAmount = taxAmount;
	}

	@XmlElement(name = "ProviderConfirmation")
	public String getProviderConfirmation() {
		return providerConfirmation;
	}

	public void setProviderConfirmation(String providerConfirmation) {
		this.providerConfirmation = providerConfirmation;
	}

	@Override
	public String toString() {
		return "Booking [affiliate=" + affiliate + ", bookingId=" + bookingId + ", type=" + type + ", online=" + online
				+ ", bookingState=" + bookingState + ", paymentState=" + paymentState + ", productId=" + productId
				+ ", serviceId=" + serviceId + ", productName=" + productName + ", serviceName=" + serviceName
				+ ", bookingDate=" + bookingDate + ", bookingAmmountUs=" + bookingAmmountUs + ", leavingDate="
				+ leavingDate + ", returnDate=" + returnDate + ", adults=" + adults + ", children=" + children
				+ ", customerFirstName=" + customerFirstName + ", customerLastName=" + customerLastName
				+ ", customerCity=" + customerCity + ", customerState=" + customerState + ", customerCountry="
				+ customerCountry + ", customerPhone=" + customerPhone + ", customerEmail=" + customerEmail
				+ ", currency=" + currency + ", processed=" + processed + ", chageDate=" + chageDate
				+ ", commissionAmount=" + commissionAmount + ", taxAmount=" + taxAmount + ", providerConfirmation="
				+ providerConfirmation + "]";
	}
	

}
