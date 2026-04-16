/**
 * AffiliateService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface AffiliateService extends javax.xml.rpc.Service {
    public java.lang.String getBasicHttpBinding_IAffiliateServiceAddress();

    public org.tempuri.IAffiliateService getBasicHttpBinding_IAffiliateService() throws javax.xml.rpc.ServiceException;

    public org.tempuri.IAffiliateService getBasicHttpBinding_IAffiliateService(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getBasicHttpBinding_IAffiliateServiceSSLAddress();

    public org.tempuri.IAffiliateServiceSSL getBasicHttpBinding_IAffiliateServiceSSL() throws javax.xml.rpc.ServiceException;

    public org.tempuri.IAffiliateServiceSSL getBasicHttpBinding_IAffiliateServiceSSL(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
