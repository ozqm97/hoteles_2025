package org.tempuri.xml.hd.book.reservation;

import java.util.Date;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlRootElement(name = "GetBookingsByDate")
@XmlType(propOrder = { "asoc", "from", "to", "bookId", "destId", "lang", "byChangeDate" })
public class RequestReservation {

	private String asoc;
	private Date from;
	private Date to;
	private String bookId;
	private String destId;
	private String lang;
	private String byChangeDate;

	@XmlElement(name = "asoc")
	public String getAsoc() {
		return asoc;
	}

	public void setAsoc(String asoc) {
		this.asoc = asoc;
	}

	@XmlElement(name = "from")
	public Date getFrom() {
		return from;
	}

	public void setFrom(Date from) {
		this.from = from;
	}

	@XmlElement(name = "to")
	public Date getTo() {
		return to;
	}

	public void setTo(Date to) {
		this.to = to;
	}

	@XmlElement(name = "bookId")
	public String getBookId() {
		return bookId;
	}

	public void setBookId(String bookId) {
		this.bookId = bookId;
	}

	@XmlElement(name = "destId")
	public String getDestId() {
		return destId;
	}

	public void setDestId(String destId) {
		this.destId = destId;
	}

	@XmlElement(name = "lang")
	public String getLang() {
		return lang;
	}

	public void setLang(String lang) {
		this.lang = lang;
	}

	@XmlElement(name = "byChangeDate")
	public String getByChangeDate() {
		return byChangeDate;
	}

	public void setByChangeDate(String byChangeDate) {
		this.byChangeDate = byChangeDate;
	}

}
