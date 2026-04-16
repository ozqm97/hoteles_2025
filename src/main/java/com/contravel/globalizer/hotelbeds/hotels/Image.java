package com.contravel.globalizer.hotelbeds.hotels;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "imageTypeCode", "path", "roomCode", "roomType", "characteristicCode", "order", "visualOrder" })
public class Image {
	
	@XmlAttribute
	protected String imageTypeCode;
	@XmlAttribute
	protected String path;
	@XmlAttribute
	protected String roomCode;
	@XmlAttribute
	protected String roomType;
	@XmlAttribute
	protected String characteristicCode;
	@XmlAttribute
	protected Integer order;
	@XmlAttribute
	protected Integer visualOrder;
	
	public String getImageTypeCode() {
		return imageTypeCode;
	}
	public void setImageTypeCode(String imageTypeCode) {
		this.imageTypeCode = imageTypeCode;
	}
	public String getPath() {
		return path;
	}
	public void setPath(String path) {
		this.path = path;
	}
	public String getRoomCode() {
		return roomCode;
	}
	public void setRoomCode(String roomCode) {
		this.roomCode = roomCode;
	}
	public String getRoomType() {
		return roomType;
	}
	public void setRoomType(String roomType) {
		this.roomType = roomType;
	}
	public String getCharacteristicCode() {
		return characteristicCode;
	}
	public void setCharacteristicCode(String characteristicCode) {
		this.characteristicCode = characteristicCode;
	}
	public Integer getOrder() {
		return order;
	}
	public void setOrder(Integer order) {
		this.order = order;
	}
	public Integer getVisualOrder() {
		return visualOrder;
	}
	public void setVisualOrder(Integer visualOrder) {
		this.visualOrder = visualOrder;
	}
	@Override
	public String toString() {
		return "Image [imageTypeCode=" + imageTypeCode + ", path=" + path + ", roomCode=" + roomCode + ", roomType="
				+ roomType + ", characteristicCode=" + characteristicCode + ", order=" + order + ", visualOrder="
				+ visualOrder + "]";
	}
	
}
