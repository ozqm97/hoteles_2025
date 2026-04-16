package com.contravel.data.hotel.avail;

import java.util.List;

public class ResponseAvail {
	
	private List<HotelAvail> hoteles = null;
	private String xmlRes;
	private String xmlReq;
	
	public List<HotelAvail> getHoteles() {
		return hoteles;
	}
	public void setHoteles(List<HotelAvail> hoteles) {
		this.hoteles = hoteles;
	}
	public String getXmlRes() {
		return xmlRes;
	}
	public void setXmlRes(String xmlRes) {
		this.xmlRes = xmlRes;
	}
	public String getXmlReq() {
		return xmlReq;
	}
	public void setXmlReq(String xmlReq) {
		this.xmlReq = xmlReq;
	}

}
