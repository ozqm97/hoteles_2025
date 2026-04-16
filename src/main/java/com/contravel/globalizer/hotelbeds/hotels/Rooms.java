package com.contravel.globalizer.hotelbeds.hotels;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "room" })
public class Rooms {

	@XmlElement(required = true)
	protected List<Room> room;

	public List<Room> getRoom() {
		if (room == null) {
			room = new ArrayList<Room>();
		}
		return room;
	}

	public void setRoom(List<Room> room) {
		this.room = room;
	}

	@Override
	public String toString() {
		return "Rooms [room=" + room + "]";
	}

}
