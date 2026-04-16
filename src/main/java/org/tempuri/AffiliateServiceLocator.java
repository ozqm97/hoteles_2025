/**
 * AffiliateServiceLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AffiliateServiceLocator extends org.apache.axis.client.Service implements org.tempuri.AffiliateService {

    public AffiliateServiceLocator() {
    }


    public AffiliateServiceLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public AffiliateServiceLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for BasicHttpBinding_IAffiliateService
    private java.lang.String BasicHttpBinding_IAffiliateService_address = "http://testxml.e-tsw.com/AffiliateService/AffiliateService.svc/ws";

    public java.lang.String getBasicHttpBinding_IAffiliateServiceAddress() {
        return BasicHttpBinding_IAffiliateService_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String BasicHttpBinding_IAffiliateServiceWSDDServiceName = "BasicHttpBinding_IAffiliateService";

    public java.lang.String getBasicHttpBinding_IAffiliateServiceWSDDServiceName() {
        return BasicHttpBinding_IAffiliateServiceWSDDServiceName;
    }

    public void setBasicHttpBinding_IAffiliateServiceWSDDServiceName(java.lang.String name) {
        BasicHttpBinding_IAffiliateServiceWSDDServiceName = name;
    }

    public org.tempuri.IAffiliateService getBasicHttpBinding_IAffiliateService() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(BasicHttpBinding_IAffiliateService_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getBasicHttpBinding_IAffiliateService(endpoint);
    }

    public org.tempuri.IAffiliateService getBasicHttpBinding_IAffiliateService(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            org.tempuri.BasicHttpBinding_IAffiliateServiceStub _stub = new org.tempuri.BasicHttpBinding_IAffiliateServiceStub(portAddress, this);
            _stub.setPortName(getBasicHttpBinding_IAffiliateServiceWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setBasicHttpBinding_IAffiliateServiceEndpointAddress(java.lang.String address) {
        BasicHttpBinding_IAffiliateService_address = address;
    }


    // Use to get a proxy class for BasicHttpBinding_IAffiliateServiceSSL
    private java.lang.String BasicHttpBinding_IAffiliateServiceSSL_address = "https://affiliate.e-tsw.com/AffiliateService/AffiliateService.svc/ws";

    public java.lang.String getBasicHttpBinding_IAffiliateServiceSSLAddress() {
        return BasicHttpBinding_IAffiliateServiceSSL_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String BasicHttpBinding_IAffiliateServiceSSLWSDDServiceName = "BasicHttpBinding_IAffiliateServiceSSL";

    public java.lang.String getBasicHttpBinding_IAffiliateServiceSSLWSDDServiceName() {
        return BasicHttpBinding_IAffiliateServiceSSLWSDDServiceName;
    }

    public void setBasicHttpBinding_IAffiliateServiceSSLWSDDServiceName(java.lang.String name) {
        BasicHttpBinding_IAffiliateServiceSSLWSDDServiceName = name;
    }

    public org.tempuri.IAffiliateServiceSSL getBasicHttpBinding_IAffiliateServiceSSL() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(BasicHttpBinding_IAffiliateServiceSSL_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getBasicHttpBinding_IAffiliateServiceSSL(endpoint);
    }

    public org.tempuri.IAffiliateServiceSSL getBasicHttpBinding_IAffiliateServiceSSL(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            org.tempuri.BasicHttpBinding_IAffiliateServiceSSLStub _stub = new org.tempuri.BasicHttpBinding_IAffiliateServiceSSLStub(portAddress, this);
            _stub.setPortName(getBasicHttpBinding_IAffiliateServiceSSLWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setBasicHttpBinding_IAffiliateServiceSSLEndpointAddress(java.lang.String address) {
        BasicHttpBinding_IAffiliateServiceSSL_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (org.tempuri.IAffiliateService.class.isAssignableFrom(serviceEndpointInterface)) {
                org.tempuri.BasicHttpBinding_IAffiliateServiceStub _stub = new org.tempuri.BasicHttpBinding_IAffiliateServiceStub(new java.net.URL(BasicHttpBinding_IAffiliateService_address), this);
                _stub.setPortName(getBasicHttpBinding_IAffiliateServiceWSDDServiceName());
                return _stub;
            }
            if (org.tempuri.IAffiliateServiceSSL.class.isAssignableFrom(serviceEndpointInterface)) {
                org.tempuri.BasicHttpBinding_IAffiliateServiceSSLStub _stub = new org.tempuri.BasicHttpBinding_IAffiliateServiceSSLStub(new java.net.URL(BasicHttpBinding_IAffiliateServiceSSL_address), this);
                _stub.setPortName(getBasicHttpBinding_IAffiliateServiceSSLWSDDServiceName());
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
        if ("BasicHttpBinding_IAffiliateService".equals(inputPortName)) {
            return getBasicHttpBinding_IAffiliateService();
        }
        else if ("BasicHttpBinding_IAffiliateServiceSSL".equals(inputPortName)) {
            return getBasicHttpBinding_IAffiliateServiceSSL();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://tempuri.org/", "AffiliateService");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://tempuri.org/", "BasicHttpBinding_IAffiliateService"));
            ports.add(new javax.xml.namespace.QName("http://tempuri.org/", "BasicHttpBinding_IAffiliateServiceSSL"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("BasicHttpBinding_IAffiliateService".equals(portName)) {
            setBasicHttpBinding_IAffiliateServiceEndpointAddress(address);
        }
        else 
if ("BasicHttpBinding_IAffiliateServiceSSL".equals(portName)) {
            setBasicHttpBinding_IAffiliateServiceSSLEndpointAddress(address);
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
