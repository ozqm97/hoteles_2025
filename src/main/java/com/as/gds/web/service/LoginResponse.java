package com.as.gds.web.service;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlSchemaType;
import javax.xml.bind.annotation.XmlType;
import javax.xml.datatype.XMLGregorianCalendar;

/**
 * <p>
 * Java class for LoginResponse complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="LoginResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="Uuid" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         &lt;element name="Expirity" type="{http://www.w3.org/2001/XMLSchema}dateTime"/>
 *         &lt;element name="User" type="{http://service.web.gds.as.com/}User"/>
 *         &lt;element name="Agency" type="{http://service.web.gds.as.com/}Agency"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LoginResponse", propOrder = { "uuid", "expirity", "user",
		"agency" })
public class LoginResponse {

	@XmlElement(name = "Uuid", required = true)
	protected String uuid;
	@XmlElement(name = "Expirity", required = true)
	@XmlSchemaType(name = "dateTime")
	protected XMLGregorianCalendar expirity;
	@XmlElement(name = "User", required = true)
	protected User user;
	@XmlElement(name = "Agency", required = true)
	protected Agency agency;

	/**
	 * Gets the value of the uuid property.
	 * 
	 * @return possible object is {@link String }
	 * 
	 */
	public String getUuid() {
		return uuid;
	}

	/**
	 * Sets the value of the uuid property.
	 * 
	 * @param value
	 *            allowed object is {@link String }
	 * 
	 */
	public void setUuid(String value) {
		this.uuid = value;
	}

	/**
	 * Gets the value of the expirity property.
	 * 
	 * @return possible object is {@link XMLGregorianCalendar }
	 * 
	 */
	public XMLGregorianCalendar getExpirity() {
		return expirity;
	}

	/**
	 * Sets the value of the expirity property.
	 * 
	 * @param value
	 *            allowed object is {@link XMLGregorianCalendar }
	 * 
	 */
	public void setExpirity(XMLGregorianCalendar value) {
		this.expirity = value;
	}

	/**
	 * Gets the value of the user property.
	 * 
	 * @return possible object is {@link User }
	 * 
	 */
	public User getUser() {
		return user;
	}

	/**
	 * Sets the value of the user property.
	 * 
	 * @param value
	 *            allowed object is {@link User }
	 * 
	 */
	public void setUser(User value) {
		this.user = value;
	}

	/**
	 * Gets the value of the agency property.
	 * 
	 * @return possible object is {@link Agency }
	 * 
	 */
	public Agency getAgency() {
		return agency;
	}

	/**
	 * Sets the value of the agency property.
	 * 
	 * @param value
	 *            allowed object is {@link Agency }
	 * 
	 */
	public void setAgency(Agency value) {
		this.agency = value;
	}

}
