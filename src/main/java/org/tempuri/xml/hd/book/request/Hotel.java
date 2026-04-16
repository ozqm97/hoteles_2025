package org.tempuri.xml.hd.book.request;

import java.util.List;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlElementWrapper;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "hotelid", "roomtype", "mealplan", "datearrival", "datedeparture", "marketid", "contractid",
		"rooms" })
public class Hotel {

	private String hotelid;
	private String roomtype;
	private String mealplan;
	private String datearrival;
	private String datedeparture;
	private String marketid;
	private int contractid;
	private List<Room> rooms;

	@XmlElement(name = "hotelid")
	public String getHotelid() {
		return hotelid;
	}

	public void setHotelid(String hotelid) {
		this.hotelid = hotelid;
	}

	@XmlElement(name = "roomtype")
	public String getRoomtype() {
		return roomtype;
	}

	public void setRoomtype(String roomtype) {
		this.roomtype = roomtype;
	}

	@XmlElement(name = "mealplan")
	public String getMealplan() {
		return mealplan;
	}

	public void setMealplan(String mealplan) {
		this.mealplan = mealplan;
	}

	@XmlElement(name = "datearrival")
	public String getDatearrival() {
		return datearrival;
	}

	public void setDatearrival(String datearrival) {
		this.datearrival = datearrival;
	}

	@XmlElement(name = "datedeparture")
	public String getDatedeparture() {
		return datedeparture;
	}

	public void setDatedeparture(String datedeparture) {
		this.datedeparture = datedeparture;
	}

	@XmlElement(name = "marketid")
	public String getMarketid() {
		return marketid;
	}

	public void setMarketid(String marketid) {
		this.marketid = marketid;
	}

	@XmlElement(name = "contractid")
	public int getContractid() {
		return contractid;
	}

	public void setContractid(int contractid) {
		this.contractid = contractid;
	}
	@XmlElementWrapper(name = "rooms")
	@XmlElement(name = "room")
	public List<Room> getRooms() {
		return rooms;
	}

	public void setRooms(List<Room> rooms) {
		this.rooms = rooms;
	}

	@Override
	public String toString() {
		return "RequestHotel [hotelid=" + hotelid + ", roomtype=" + roomtype + ", mealplan=" + mealplan
				+ ", datearrival=" + datearrival + ", datedeparture=" + datedeparture + ", marketid=" + marketid
				+ ", contractid=" + contractid + ", rooms=" + rooms + "]";
	}

}
