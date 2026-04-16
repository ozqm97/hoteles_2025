package org.tempuri.xml.hd.hotelinformation.hotel;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "id", "name", "extraCharge", "order" })
public class Service {

	private String id;
	private String name;
	private boolean extraCharge;
	private String order;

	
	@XmlElement(name = "Id")
	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	@XmlElement(name = "Name")
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}
	
	@XmlElement(name = "ExtraCharge")
	public boolean getExtraCharge() {
		return extraCharge;
	}

	public void setExtraCharge(boolean extraCharge) {
		this.extraCharge = extraCharge;
	}

	@XmlElement(name = "Order")
	public String getOrder() {
		return order;
	}

	public void setOrder(String order) {
		this.order = order;
	}

}
