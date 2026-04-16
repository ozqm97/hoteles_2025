package com.as.gds.web.service.creditmanagement;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for addCredit complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="addCredit">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="addCreditRequest" type="{http://creditmanagement.service.web.gds.as.com/}AddCreditRequestType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addCredit", propOrder = { "addCreditRequest" })
public class AddCredit {

	protected AddCreditRequestType addCreditRequest;

	/**
	 * Gets the value of the addCreditRequest property.
	 * 
	 * @return possible object is {@link AddCreditRequestType }
	 * 
	 */
	public AddCreditRequestType getAddCreditRequest() {
		return addCreditRequest;
	}

	/**
	 * Sets the value of the addCreditRequest property.
	 * 
	 * @param value
	 *            allowed object is {@link AddCreditRequestType }
	 * 
	 */
	public void setAddCreditRequest(AddCreditRequestType value) {
		this.addCreditRequest = value;
	}

}
