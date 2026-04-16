package com.as.gds.web.service.creditmanagement;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlType;

/**
 * <p>
 * Java class for viewCredit complex type.
 * 
 * <p>
 * The following schema fragment specifies the expected content contained within
 * this class.
 * 
 * <pre>
 * &lt;complexType name="viewCredit">
 *   &lt;complexContent>
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       &lt;sequence>
 *         &lt;element name="viewCreditRequest" type="{http://creditmanagement.service.web.gds.as.com/}ViewCreditRequestType" minOccurs="0"/>
 *       &lt;/sequence>
 *     &lt;/restriction>
 *   &lt;/complexContent>
 * &lt;/complexType>
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "viewCredit", propOrder = { "viewCreditRequest" })
public class ViewCredit {

	protected ViewCreditRequestType viewCreditRequest;

	/**
	 * Gets the value of the viewCreditRequest property.
	 * 
	 * @return possible object is {@link ViewCreditRequestType }
	 * 
	 */
	public ViewCreditRequestType getViewCreditRequest() {
		return viewCreditRequest;
	}

	/**
	 * Sets the value of the viewCreditRequest property.
	 * 
	 * @param value
	 *            allowed object is {@link ViewCreditRequestType }
	 * 
	 */
	public void setViewCreditRequest(ViewCreditRequestType value) {
		this.viewCreditRequest = value;
	}

}
