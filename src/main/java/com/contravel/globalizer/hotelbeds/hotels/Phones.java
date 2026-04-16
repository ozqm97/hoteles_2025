package com.contravel.globalizer.hotelbeds.hotels;

import java.util.ArrayList;
import java.util.List;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
	    "phone"
	})
public class Phones {

	@XmlElement(required = true)
	protected List<Phone> phone;

	public List<Phone> getPhone() {
		if(phone == null) {
			phone = new ArrayList<Phone>();
		}
		return phone;
	}

	public void setPhone(List<Phone> phone) {
		this.phone = phone;
	}

	@Override
	public String toString() {
		return "Phones [phone=" + phone + "]";
	}
}
