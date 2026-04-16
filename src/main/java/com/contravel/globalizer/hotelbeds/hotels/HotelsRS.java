package com.contravel.globalizer.hotelbeds.hotels;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;


@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "",propOrder = {
		"from",
		"to",
		"total",
		"auditData",
		"hotels"
})
@XmlRootElement(name = "hotelsRS")
public class HotelsRS {
	
	@XmlElement(required = true)
    protected String from;
	@XmlElement(required = true)
    protected String to;
	@XmlElement(required = true)
    protected String total;
	@XmlElement(required = true)
	protected AuditData auditData;
	@XmlElement(required = true)
	protected Hotels hotels;
	public String getFrom() {
		return from;
	}
	public void setFrom(String from) {
		this.from = from;
	}
	public String getTo() {
		return to;
	}
	public void setTo(String to) {
		this.to = to;
	}
	public String getTotal() {
		return total;
	}
	public void setTotal(String total) {
		this.total = total;
	}
	public AuditData getAuditData() {
		return auditData;
	}
	public void setAuditData(AuditData auditData) {
		this.auditData = auditData;
	}
	public Hotels getHotels() {
		return hotels;
	}
	public void setHotels(Hotels hotels) {
		this.hotels = hotels;
	}
	@Override
	public String toString() {
		return "HotelsRS [from=" + from + ", to=" + to + ", total=" + total + ", auditData=" + auditData + ", hotels="
				+ hotels + "]";
	}
  
}

