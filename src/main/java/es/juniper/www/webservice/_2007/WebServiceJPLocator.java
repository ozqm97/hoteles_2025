/**
 * WebServiceJPLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class WebServiceJPLocator extends org.apache.axis.client.Service implements es.juniper.www.webservice._2007.WebServiceJP {

    public WebServiceJPLocator() {
    }


    public WebServiceJPLocator(org.apache.axis.EngineConfiguration config) {
        super(config);
    }

    public WebServiceJPLocator(java.lang.String wsdlLoc, javax.xml.namespace.QName sName) throws javax.xml.rpc.ServiceException {
        super(wsdlLoc, sName);
    }

    // Use to get a proxy class for AvailTransactions
    private java.lang.String AvailTransactions_address = "https://xml-uat.bookingengine.es/webservice/jp/operations/availtransactions.asmx";

    public java.lang.String getAvailTransactionsAddress() {
        return AvailTransactions_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String AvailTransactionsWSDDServiceName = "AvailTransactions";

    public java.lang.String getAvailTransactionsWSDDServiceName() {
        return AvailTransactionsWSDDServiceName;
    }

    public void setAvailTransactionsWSDDServiceName(java.lang.String name) {
        AvailTransactionsWSDDServiceName = name;
    }

    public es.juniper.www.webservice._2007.AvailTransactions getAvailTransactions() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(AvailTransactions_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getAvailTransactions(endpoint);
    }

    public es.juniper.www.webservice._2007.AvailTransactions getAvailTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            es.juniper.www.webservice._2007.AvailTransactionsStub _stub = new es.juniper.www.webservice._2007.AvailTransactionsStub(portAddress, this);
            _stub.setPortName(getAvailTransactionsWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setAvailTransactionsEndpointAddress(java.lang.String address) {
        AvailTransactions_address = address;
    }


    // Use to get a proxy class for CheckTransactions
    private java.lang.String CheckTransactions_address = "https://xml-uat.bookingengine.es/webservice/jp/operations/checktransactions.asmx";

    public java.lang.String getCheckTransactionsAddress() {
        return CheckTransactions_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String CheckTransactionsWSDDServiceName = "CheckTransactions";

    public java.lang.String getCheckTransactionsWSDDServiceName() {
        return CheckTransactionsWSDDServiceName;
    }

    public void setCheckTransactionsWSDDServiceName(java.lang.String name) {
        CheckTransactionsWSDDServiceName = name;
    }

    public es.juniper.www.webservice._2007.CheckTransactions getCheckTransactions() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(CheckTransactions_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getCheckTransactions(endpoint);
    }

    public es.juniper.www.webservice._2007.CheckTransactions getCheckTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            es.juniper.www.webservice._2007.CheckTransactionsStub _stub = new es.juniper.www.webservice._2007.CheckTransactionsStub(portAddress, this);
            _stub.setPortName(getCheckTransactionsWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setCheckTransactionsEndpointAddress(java.lang.String address) {
        CheckTransactions_address = address;
    }


    // Use to get a proxy class for InventoryTransactions
    private java.lang.String InventoryTransactions_address = "https://xml-uat.bookingengine.es/webservice/jp/operations/inventorytransactions.asmx";

    public java.lang.String getInventoryTransactionsAddress() {
        return InventoryTransactions_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String InventoryTransactionsWSDDServiceName = "InventoryTransactions";

    public java.lang.String getInventoryTransactionsWSDDServiceName() {
        return InventoryTransactionsWSDDServiceName;
    }

    public void setInventoryTransactionsWSDDServiceName(java.lang.String name) {
        InventoryTransactionsWSDDServiceName = name;
    }

    public es.juniper.www.webservice._2007.InventoryTransactions getInventoryTransactions() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(InventoryTransactions_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getInventoryTransactions(endpoint);
    }

    public es.juniper.www.webservice._2007.InventoryTransactions getInventoryTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            es.juniper.www.webservice._2007.InventoryTransactionsStub _stub = new es.juniper.www.webservice._2007.InventoryTransactionsStub(portAddress, this);
            _stub.setPortName(getInventoryTransactionsWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setInventoryTransactionsEndpointAddress(java.lang.String address) {
        InventoryTransactions_address = address;
    }


    // Use to get a proxy class for StaticDataTransactions
    private java.lang.String StaticDataTransactions_address = "https://xml-uat.bookingengine.es/webservice/jp/operations/staticdatatransactions.asmx";

    public java.lang.String getStaticDataTransactionsAddress() {
        return StaticDataTransactions_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String StaticDataTransactionsWSDDServiceName = "StaticDataTransactions";

    public java.lang.String getStaticDataTransactionsWSDDServiceName() {
        return StaticDataTransactionsWSDDServiceName;
    }

    public void setStaticDataTransactionsWSDDServiceName(java.lang.String name) {
        StaticDataTransactionsWSDDServiceName = name;
    }

    public es.juniper.www.webservice._2007.StaticDataTransactions getStaticDataTransactions() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(StaticDataTransactions_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getStaticDataTransactions(endpoint);
    }

    public es.juniper.www.webservice._2007.StaticDataTransactions getStaticDataTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            es.juniper.www.webservice._2007.StaticDataTransactionsStub _stub = new es.juniper.www.webservice._2007.StaticDataTransactionsStub(portAddress, this);
            _stub.setPortName(getStaticDataTransactionsWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setStaticDataTransactionsEndpointAddress(java.lang.String address) {
        StaticDataTransactions_address = address;
    }


    // Use to get a proxy class for BookTransactions
    private java.lang.String BookTransactions_address = "https://xml-uat.bookingengine.es/webservice/jp/operations/booktransactions.asmx";

    public java.lang.String getBookTransactionsAddress() {
        return BookTransactions_address;
    }

    // The WSDD service name defaults to the port name.
    private java.lang.String BookTransactionsWSDDServiceName = "BookTransactions";

    public java.lang.String getBookTransactionsWSDDServiceName() {
        return BookTransactionsWSDDServiceName;
    }

    public void setBookTransactionsWSDDServiceName(java.lang.String name) {
        BookTransactionsWSDDServiceName = name;
    }

    public es.juniper.www.webservice._2007.BookTransactions getBookTransactions() throws javax.xml.rpc.ServiceException {
       java.net.URL endpoint;
        try {
            endpoint = new java.net.URL(BookTransactions_address);
        }
        catch (java.net.MalformedURLException e) {
            throw new javax.xml.rpc.ServiceException(e);
        }
        return getBookTransactions(endpoint);
    }

    public es.juniper.www.webservice._2007.BookTransactions getBookTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException {
        try {
            es.juniper.www.webservice._2007.BookTransactionsStub _stub = new es.juniper.www.webservice._2007.BookTransactionsStub(portAddress, this);
            _stub.setPortName(getBookTransactionsWSDDServiceName());
            return _stub;
        }
        catch (org.apache.axis.AxisFault e) {
            return null;
        }
    }

    public void setBookTransactionsEndpointAddress(java.lang.String address) {
        BookTransactions_address = address;
    }

    /**
     * For the given interface, get the stub implementation.
     * If this service has no port for the given interface,
     * then ServiceException is thrown.
     */
    public java.rmi.Remote getPort(Class serviceEndpointInterface) throws javax.xml.rpc.ServiceException {
        try {
            if (es.juniper.www.webservice._2007.AvailTransactions.class.isAssignableFrom(serviceEndpointInterface)) {
                es.juniper.www.webservice._2007.AvailTransactionsStub _stub = new es.juniper.www.webservice._2007.AvailTransactionsStub(new java.net.URL(AvailTransactions_address), this);
                _stub.setPortName(getAvailTransactionsWSDDServiceName());
                return _stub;
            }
            if (es.juniper.www.webservice._2007.CheckTransactions.class.isAssignableFrom(serviceEndpointInterface)) {
                es.juniper.www.webservice._2007.CheckTransactionsStub _stub = new es.juniper.www.webservice._2007.CheckTransactionsStub(new java.net.URL(CheckTransactions_address), this);
                _stub.setPortName(getCheckTransactionsWSDDServiceName());
                return _stub;
            }
            if (es.juniper.www.webservice._2007.InventoryTransactions.class.isAssignableFrom(serviceEndpointInterface)) {
                es.juniper.www.webservice._2007.InventoryTransactionsStub _stub = new es.juniper.www.webservice._2007.InventoryTransactionsStub(new java.net.URL(InventoryTransactions_address), this);
                _stub.setPortName(getInventoryTransactionsWSDDServiceName());
                return _stub;
            }
            if (es.juniper.www.webservice._2007.StaticDataTransactions.class.isAssignableFrom(serviceEndpointInterface)) {
                es.juniper.www.webservice._2007.StaticDataTransactionsStub _stub = new es.juniper.www.webservice._2007.StaticDataTransactionsStub(new java.net.URL(StaticDataTransactions_address), this);
                _stub.setPortName(getStaticDataTransactionsWSDDServiceName());
                return _stub;
            }
            if (es.juniper.www.webservice._2007.BookTransactions.class.isAssignableFrom(serviceEndpointInterface)) {
                es.juniper.www.webservice._2007.BookTransactionsStub _stub = new es.juniper.www.webservice._2007.BookTransactionsStub(new java.net.URL(BookTransactions_address), this);
                _stub.setPortName(getBookTransactionsWSDDServiceName());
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
        if ("AvailTransactions".equals(inputPortName)) {
            return getAvailTransactions();
        }
        else if ("CheckTransactions".equals(inputPortName)) {
            return getCheckTransactions();
        }
        else if ("InventoryTransactions".equals(inputPortName)) {
            return getInventoryTransactions();
        }
        else if ("StaticDataTransactions".equals(inputPortName)) {
            return getStaticDataTransactions();
        }
        else if ("BookTransactions".equals(inputPortName)) {
            return getBookTransactions();
        }
        else  {
            java.rmi.Remote _stub = getPort(serviceEndpointInterface);
            ((org.apache.axis.client.Stub) _stub).setPortName(portName);
            return _stub;
        }
    }

    public javax.xml.namespace.QName getServiceName() {
        return new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "WebServiceJP");
    }

    private java.util.HashSet ports = null;

    public java.util.Iterator getPorts() {
        if (ports == null) {
            ports = new java.util.HashSet();
            ports.add(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AvailTransactions"));
            ports.add(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckTransactions"));
            ports.add(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InventoryTransactions"));
            ports.add(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StaticDataTransactions"));
            ports.add(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookTransactions"));
        }
        return ports.iterator();
    }

    /**
    * Set the endpoint address for the specified port name.
    */
    public void setEndpointAddress(java.lang.String portName, java.lang.String address) throws javax.xml.rpc.ServiceException {
        
if ("AvailTransactions".equals(portName)) {
            setAvailTransactionsEndpointAddress(address);
        }
        else 
if ("CheckTransactions".equals(portName)) {
            setCheckTransactionsEndpointAddress(address);
        }
        else 
if ("InventoryTransactions".equals(portName)) {
            setInventoryTransactionsEndpointAddress(address);
        }
        else 
if ("StaticDataTransactions".equals(portName)) {
            setStaticDataTransactionsEndpointAddress(address);
        }
        else 
if ("BookTransactions".equals(portName)) {
            setBookTransactionsEndpointAddress(address);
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
