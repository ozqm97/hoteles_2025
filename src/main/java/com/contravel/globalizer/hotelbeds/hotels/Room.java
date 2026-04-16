package com.contravel.globalizer.hotelbeds.hotels;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "roomCode" })
public class Room {

    @XmlAttribute
    protected String roomCode;

	public String getRoomCode() {
		return roomCode;
	}

	public void setRoomCode(String roomCode) {
		this.roomCode = roomCode;
	}

	@Override
	public String toString() {
		return "Room [roomCode=" + roomCode + "]";
	}
    
}
