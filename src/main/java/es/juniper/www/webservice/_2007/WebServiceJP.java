/**
 * WebServiceJP.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public interface WebServiceJP extends javax.xml.rpc.Service {
    public java.lang.String getAvailTransactionsAddress();

    public es.juniper.www.webservice._2007.AvailTransactions getAvailTransactions() throws javax.xml.rpc.ServiceException;

    public es.juniper.www.webservice._2007.AvailTransactions getAvailTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getCheckTransactionsAddress();

    public es.juniper.www.webservice._2007.CheckTransactions getCheckTransactions() throws javax.xml.rpc.ServiceException;

    public es.juniper.www.webservice._2007.CheckTransactions getCheckTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getInventoryTransactionsAddress();

    public es.juniper.www.webservice._2007.InventoryTransactions getInventoryTransactions() throws javax.xml.rpc.ServiceException;

    public es.juniper.www.webservice._2007.InventoryTransactions getInventoryTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getStaticDataTransactionsAddress();

    public es.juniper.www.webservice._2007.StaticDataTransactions getStaticDataTransactions() throws javax.xml.rpc.ServiceException;

    public es.juniper.www.webservice._2007.StaticDataTransactions getStaticDataTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
    public java.lang.String getBookTransactionsAddress();

    public es.juniper.www.webservice._2007.BookTransactions getBookTransactions() throws javax.xml.rpc.ServiceException;

    public es.juniper.www.webservice._2007.BookTransactions getBookTransactions(java.net.URL portAddress) throws javax.xml.rpc.ServiceException;
}
