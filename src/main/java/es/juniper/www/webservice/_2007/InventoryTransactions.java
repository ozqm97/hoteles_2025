/**
 * InventoryTransactions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public interface InventoryTransactions extends java.rmi.Remote {

    /**
     * Hotel Allotment
     */
    public es.juniper.www.webservice._2007.JP_InventoryRS hotelAllotment(es.juniper.www.webservice._2007.JP_HotelAllotmentRQ hotelAllotmentRQ) throws java.rmi.RemoteException;

    /**
     * Hotel Rates
     */
    public es.juniper.www.webservice._2007.JP_InventoryRS hotelRates(es.juniper.www.webservice._2007.JP_HotelRatesRQ hotelRatesRQ) throws java.rmi.RemoteException;

    /**
     * Hotel Specifications
     */
    public es.juniper.www.webservice._2007.JP_InventoryRS hotelSpecifications(es.juniper.www.webservice._2007.JP_HotelSpecificationsRQ hotelSpecificationsRQ) throws java.rmi.RemoteException;

    /**
     * Hotel List Inventory
     */
    public es.juniper.www.webservice._2007.JP_InventoryRS hotelListInventory(es.juniper.www.webservice._2007.JP_HotelListInventoryRQ hotelListInventoryRQ) throws java.rmi.RemoteException;
}
