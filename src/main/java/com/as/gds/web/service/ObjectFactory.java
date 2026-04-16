package com.as.gds.web.service;

import javax.xml.bind.JAXBElement;
import javax.xml.bind.annotation.XmlElementDecl;
import javax.xml.bind.annotation.XmlRegistry;
import javax.xml.namespace.QName;

/**
 * This object contains factory methods for each Java content interface and Java
 * element interface generated in the com.as.gds.web.service package.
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

	private final static QName _User_QNAME = new QName(
			"http://service.web.gds.as.com/", "User");
	private final static QName _DoLogin_QNAME = new QName(
			"http://service.web.gds.as.com/", "doLogin");
	private final static QName _LoginResponse_QNAME = new QName(
			"http://service.web.gds.as.com/", "LoginResponse");
	private final static QName _DoLoginResponse_QNAME = new QName(
			"http://service.web.gds.as.com/", "doLoginResponse");
	private final static QName _Agency_QNAME = new QName(
			"http://service.web.gds.as.com/", "Agency");
	private final static QName _LoginRequest_QNAME = new QName(
			"http://service.web.gds.as.com/", "LoginRequest");
	private final static QName _LoginServiceException_QNAME = new QName(
			"http://service.web.gds.as.com/", "LoginServiceException");

	/**
	 * Create a new ObjectFactory that can be used to create new instances of
	 * schema derived classes for package: com.as.gds.web.service
	 * 
	 */
	public ObjectFactory() {
	}

	/**
	 * Create an instance of {@link User }
	 * 
	 */
	public User createUser() {
		return new User();
	}

	/**
	 * Create an instance of {@link LoginRequest }
	 * 
	 */
	public LoginRequest createLoginRequest() {
		return new LoginRequest();
	}

	/**
	 * Create an instance of {@link Agency }
	 * 
	 */
	public Agency createAgency() {
		return new Agency();
	}

	/**
	 * Create an instance of {@link LoginResponse }
	 * 
	 */
	public LoginResponse createLoginResponse() {
		return new LoginResponse();
	}

	/**
	 * Create an instance of {@link DoLoginResponse }
	 * 
	 */
	public DoLoginResponse createDoLoginResponse() {
		return new DoLoginResponse();
	}

	/**
	 * Create an instance of {@link LoginServiceException }
	 * 
	 */
	public LoginServiceException createLoginServiceException() {
		return new LoginServiceException();
	}

	/**
	 * Create an instance of {@link DoLogin }
	 * 
	 */
	public DoLogin createDoLogin() {
		return new DoLogin();
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link User }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://service.web.gds.as.com/", name = "User")
	public JAXBElement<User> createUser(User value) {
		return new JAXBElement<User>(_User_QNAME, User.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link DoLogin }{@code
	 * >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://service.web.gds.as.com/", name = "doLogin")
	public JAXBElement<DoLogin> createDoLogin(DoLogin value) {
		return new JAXBElement<DoLogin>(_DoLogin_QNAME, DoLogin.class, null,
				value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link LoginResponse }
	 * {@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://service.web.gds.as.com/", name = "LoginResponse")
	public JAXBElement<LoginResponse> createLoginResponse(LoginResponse value) {
		return new JAXBElement<LoginResponse>(_LoginResponse_QNAME,
				LoginResponse.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link DoLoginResponse }
	 * {@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://service.web.gds.as.com/", name = "doLoginResponse")
	public JAXBElement<DoLoginResponse> createDoLoginResponse(
			DoLoginResponse value) {
		return new JAXBElement<DoLoginResponse>(_DoLoginResponse_QNAME,
				DoLoginResponse.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link Agency }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://service.web.gds.as.com/", name = "Agency")
	public JAXBElement<Agency> createAgency(Agency value) {
		return new JAXBElement<Agency>(_Agency_QNAME, Agency.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}{@link LoginRequest }
	 * {@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://service.web.gds.as.com/", name = "LoginRequest")
	public JAXBElement<LoginRequest> createLoginRequest(LoginRequest value) {
		return new JAXBElement<LoginRequest>(_LoginRequest_QNAME,
				LoginRequest.class, null, value);
	}

	/**
	 * Create an instance of {@link JAXBElement }{@code <}
	 * {@link LoginServiceException }{@code >}
	 * 
	 */
	@XmlElementDecl(namespace = "http://service.web.gds.as.com/", name = "LoginServiceException")
	public JAXBElement<LoginServiceException> createLoginServiceException(
			LoginServiceException value) {
		return new JAXBElement<LoginServiceException>(
				_LoginServiceException_QNAME, LoginServiceException.class,
				null, value);
	}

}
