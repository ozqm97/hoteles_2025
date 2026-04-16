package com.as.gds.web.service.creditmanagement;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for addCreditResponse complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="addCreditResponse">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="return" type="{http://creditmanagement.service.web.gds.as.com/}AddCreditResponseType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "addCreditResponse", propOrder = { "_return" })
public class AddCreditResponse {

	@XmlElement(name = "return")
	protected AddCreditResponseType _return;

	/**
	 * Gets the value of the return property.
	 * 
	 * @return possible object is {@link AddCreditResponseType }
	 * 
	 */
	public AddCreditResponseType getReturn() {
		return _return;
	}

	/**
	 * Sets the value of the return property.
	 * 
	 * @param value
	 *            allowed object is {@link AddCreditResponseType }
	 * 
	 */
	public void setReturn(AddCreditResponseType value) {
		this._return = value;
	}

}
