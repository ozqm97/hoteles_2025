package com.as.gds.web.service.creditmanagement;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

/**
 * This object contains factory methods for each Java content interface and Java
 * element interface generated in the com.as.gds.web.service.creditmanagement
 * package.
 * <p>
 * An ObjectFactory allows you to programatically construct new instances of the
 * Java representation for XML content. The Java representation of XML content
 * can consist of schema derived interfaces and classes representing the binding
 * of schema type definitions, element declarations and model groups. Factory
 * methods for each of these are provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

	private final static QName _AddCreditRequestType_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"AddCreditRequestType");
	private final static QName _InvalidUuidException_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"InvalidUuidException");
	private final static QName _ViewCreditRequestType_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"ViewCreditRequestType");
	private final static QName _ViewCreditResponseType_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"ViewCreditResponseType");
	private final static QName _NotEnoughCreditException_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"NotEnoughCreditException");
	private final static QName _AddCreditResponse_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"addCreditResponse");
	private final static QName _AddCreditResponseType_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"AddCreditResponseType");
	private final static QName _AddCredit_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/", "addCredit");
	private final static QName _ViewCreditResponse_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/",
			"viewCreditResponse");
	private final static QName _ViewCredit_QNAME = new QName(
			"http://creditmanagement.service.web.gds.as.com/", "viewCredit");

	/**
	 * Create a new ObjectFactory that can be used to create new instances of
	 * schema derived classes for package:
	 * com.as.gds.web.service.creditmanagement
	 * 
	 */
	public ObjectFactory() {
	}

	/**
	 * Create an instance of {@link AddCreditRequestType }
	 * 
	 */
	public AddCreditRequestType createAddCreditRequestType() {
		return new AddCreditRequestType();
	}

	/**
	 * Create an instance of {@link AddCreditResponse }
	 * 
	 */
	public AddCreditResponse createAddCreditResponse() {
		return new AddCreditResponse();
	}

	/**
	 * Create an instance of {@link NotEnoughCreditException }
	 * 
	 */
	public NotEnoughCreditException createNotEnoughCreditException() {
		return new NotEnoughCreditException();
	}

	/**
	 * Create an instance of {@link ViewCredit }
	 * 
	 */
	public ViewCredit createViewCredit() {
		return new ViewCredit();
	}

	/**
	 * Create an instance of {@link ViewCreditResponseType }
	 * 
	 */
	public ViewCreditResponseType createViewCreditResponseType() {
		return new ViewCreditResponseType();
	}

	/**
	 * Create an instance of {@link ViewCreditResponse }
	 * 
	 */
	public ViewCreditResponse createViewCreditResponse() {
		return new ViewCreditResponse();
	}

	/**
	 * Create an instance of {@link ViewCreditRequestType }
	 * 
	 */
	public ViewCreditRequestType createViewCreditRequestType() {
		return new ViewCreditRequestType();
	}

	/**
	 * Create an instance of {@link AddCreditResponseType }
	 * 
	 */
	public AddCreditResponseType createAddCreditResponseType() {
		return new AddCreditResponseType();
	}

	/**
	 * Create an instance of {@link InvalidUuidException }
	 * 
	 */
	public InvalidUuidException createInvalidUuidException() {
		return new InvalidUuidException();
	}

	/**
	 * Create an instance of {@link AddCredit }
	 * 
	 */
	public AddCredit createAddCredit() {
		return new AddCredit();
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link AddCreditRequestType }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "AddCreditRequestType")
	public JAXBElement<AddCreditRequestType> createAddCreditRequestType(
			AddCreditRequestType value) {
		return new JAXBElement<AddCreditRequestType>(
				_AddCreditRequestType_QNAME, AddCreditRequestType.class, null,
				value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link InvalidUuidException }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "InvalidUuidException")
	public JAXBElement<InvalidUuidException> createInvalidUuidException(
			InvalidUuidException value) {
		return new JAXBElement<InvalidUuidException>(
				_InvalidUuidException_QNAME, InvalidUuidException.class, null,
				value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link ViewCreditRequestType }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "ViewCreditRequestType")
	public JAXBElement<ViewCreditRequestType> createViewCreditRequestType(
			ViewCreditRequestType value) {
		return new JAXBElement<ViewCreditRequestType>(
				_ViewCreditRequestType_QNAME, ViewCreditRequestType.class,
				null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link ViewCreditResponseType }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "ViewCreditResponseType")
	public JAXBElement<ViewCreditResponseType> createViewCreditResponseType(
			ViewCreditResponseType value) {
		return new JAXBElement<ViewCreditResponseType>(
				_ViewCreditResponseType_QNAME, ViewCreditResponseType.class,
				null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link NotEnoughCreditException }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "NotEnoughCreditException")
	public JAXBElement<NotEnoughCreditException> createNotEnoughCreditException(
			NotEnoughCreditException value) {
		return new JAXBElement<NotEnoughCreditException>(
				_NotEnoughCreditException_QNAME,
				NotEnoughCreditException.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link AddCreditResponse }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "addCreditResponse")
	public JAXBElement<AddCreditResponse> createAddCreditResponse(
			AddCreditResponse value) {
		return new JAXBElement<AddCreditResponse>(_AddCreditResponse_QNAME,
				AddCreditResponse.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link AddCreditResponseType }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "AddCreditResponseType")
	public JAXBElement<AddCreditResponseType> createAddCreditResponseType(
			AddCreditResponseType value) {
		return new JAXBElement<AddCreditResponseType>(
				_AddCreditResponseType_QNAME, AddCreditResponseType.class,
				null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link AddCredit }
	 * {@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "addCredit")
	public JAXBElement<AddCredit> createAddCredit(AddCredit value) {
		return new JAXBElement<AddCredit>(_AddCredit_QNAME, AddCredit.class,
				null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link ViewCreditResponse }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "viewCreditResponse")
	public JAXBElement<ViewCreditResponse> createViewCreditResponse(
			ViewCreditResponse value) {
		return new JAXBElement<ViewCreditResponse>(_ViewCreditResponse_QNAME,
				ViewCreditResponse.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link ViewCredit }
	 * {@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://creditmanagement.service.web.gds.as.com/", name = "viewCredit")
	public JAXBElement<ViewCredit> createViewCredit(ViewCredit value) {
		return new JAXBElement<ViewCredit>(_ViewCredit_QNAME, ViewCredit.class,
				null, value);
	}

}
