package org.tempuri.xml.hd.hotelraterules.hotelrate.room.mealplan;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

@XmlType(propOrder = { "age", "email", "id", "telephones" })
public class Contact {
	private int age;
	private String email;
	private int id;
	private String telephones;

	@XmlAttribute(name = "Age")
	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	@XmlAttribute(name = "Email")
	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@XmlAttribute(name = "Id")
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	@XmlElement(name = "Telephones")
	public String getTelephones() {
		return telephones;
	}

	public void setTelephones(String telephones) {
		this.telephones = telephones;
	}

	@Override
	public String toString() {
		return "Contract [telephones=" + telephones + "]";
	}
}
