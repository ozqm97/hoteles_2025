package org.tempuri.xml.hd;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "description", "data" })
public class Error {

	private String id;
	private String description;
	private String data;

	@XmlElement(name = "Id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@XmlElement(name = "Description")
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@XmlElement(name = "Data")
	public String getData() {
		return data;
	}

	public void setData(String data) {
		this.data = data;
	}

}
