/**
 * LoginService_ServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package com.gi.consolidador.ws.login;

public class LoginService_ServiceLocator extends org.apache.axis.client.Service implements com.gi.consolidador.ws.login.LoginService_Service {

    public LoginService_ServiceLocator() {
    }


    public LoginService_ServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public LoginService_ServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for LoginServicePort
    private java.lang.String LoginServicePort_address = "http://aereo.contravel.grupoiris.net:80/login-ws001/LoginService";

    public java.lang.String getLoginServicePortAddress() {
        return LoginServicePort_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String LoginServicePortWSDDServiceName = "LoginServicePort";

    public java.lang.String getLoginServicePortWSDDServiceName() {
        return LoginServicePortWSDDServiceName;
    }

    public void setLoginServicePortWSDDServiceName(java.lang.String name) {
        LoginServicePortWSDDServiceName = name;
    }

    public com.gi.consolidador.ws.login.LoginService_PortType getLoginServicePort() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(LoginServicePort_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getLoginServicePort(endpoint);
    }

    public com.gi.consolidador.ws.login.LoginService_PortType getLoginServicePort(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            com.gi.consolidador.ws.login.LoginServicePortBindingStub _stub = new com.gi.consolidador.ws.login.LoginServicePortBindingStub(portAddress, this);
            _stub.setPortName(getLoginServicePortWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setLoginServicePortEndpointAddress(java.lang.String address) {
        LoginServicePort_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (com.gi.consolidador.ws.login.LoginService_PortType.class.isAssignableFrom(serviceEndpointInterface)) {
                com.gi.consolidador.ws.login.LoginServicePortBindingStub _stub = new com.gi.consolidador.ws.login.LoginServicePortBindingStub(new java.net.URL(LoginServicePort_address), this);
                _stub.setPortName(getLoginServicePortWSDDServiceName());
                return _stub;
            }
        }
        catch (java.lang.Throwable t) {
            throw new javax.xml.rpc.ServiceException(t);
        }
        throw new javax.xml.rpc.ServiceException("There is no stub implementation for the interface:  " + (serviceEndpointInterface == null ? "null" : serviceEndpointInterface.getName()));
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(javax.xml.namespace.QName portName, Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        if (portName == null) {
            return getPort(serviceEndpointInterface);
        }
        java.lang.String inputPortName = portName.getLocalPart();
        if ("LoginServicePort".equals(inputPortName)) {
            return getLoginServicePort();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://login.ws.consolidador.gi.com", "LoginService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://login.ws.consolidador.gi.com", "LoginServicePort"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("LoginServicePort".equals(portName)) {
            setLoginServicePortEndpointAddress(address);
        }
        else 
{ // Unknown Port Name
            throw new javax.xml.rpc.ServiceException(" Cannot set Endpoint Address for Unknown Port" + portName);
        }
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(javax.xml.namespace.QName portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        setEndpointAddress(portName.getLocalPart(), address);
    }

}
