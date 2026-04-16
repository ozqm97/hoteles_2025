/**
 * AvailTransactions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public interface AvailTransactions extends java.rmi.Remote {

    /**
     * Availability for hotels.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS hotelAvail(es.juniper.www.webservice._2007.JP_HotelAvail hotelAvailRQ) throws java.rmi.RemoteException;

    /**
     * Availability for rentacar.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS rentacarAvail(es.juniper.www.webservice._2007.JP_RentacarAvail rentacarAvailRQ) throws java.rmi.RemoteException;

    /**
     * Availability calendar for hotels.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS hotelAvailCalendar(es.juniper.www.webservice._2007.JP_HotelAvailCalendar hotelAvailCalendarRQ) throws java.rmi.RemoteException;

    /**
     * Future rates for hotels.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS hotelFutureRates(es.juniper.www.webservice._2007.JP_HotelFutureRates hotelFutureRatesRQ) throws java.rmi.RemoteException;

    /**
     * Availability for packages.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS packageAvail(es.juniper.www.webservice._2007.JP_PackageAvailabilityRQ packageAvailRQ) throws java.rmi.RemoteException;

    /**
     * Change product for packages.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS packageChangeProduct(es.juniper.www.webservice._2007.JP_PackageChangeProductRQ packageChangeProductRQ) throws java.rmi.RemoteException;

    /**
     * Availability for Flights.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS flightAvail(es.juniper.www.webservice._2007.JP_FlightAvail flightAvailRQ) throws java.rmi.RemoteException;

    /**
     * Pre-Availability for cruises.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS cruisePreAvail(es.juniper.www.webservice._2007.JP_CruisePreAvail cruisePreAvailRQ) throws java.rmi.RemoteException;

    /**
     * Availability for cruises.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS cruiseAvail(es.juniper.www.webservice._2007.JP_CruiseAvail cruiseAvailRQ) throws java.rmi.RemoteException;

    /**
     * Availability for insurances.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS insuranceAvail(es.juniper.www.webservice._2007.JP_InsuranceAvail insuranceAvailRQ) throws java.rmi.RemoteException;

    /**
     * Availability for services.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS serviceAvail(es.juniper.www.webservice._2007.JP_ServiceAvailabilityRQ serviceAvailRQ) throws java.rmi.RemoteException;

    /**
     * Availability for transfers.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS transferAvail(es.juniper.www.webservice._2007.JP_TransferAvailabilityRQ transferAvailRQ) throws java.rmi.RemoteException;

    /**
     * Availability for transfers.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS transferAvailByHotel(es.juniper.www.webservice._2007.JP_TransferAvailabilityRQByHotel transferAvailRQByHotel) throws java.rmi.RemoteException;

    /**
     * Availability for visas.
     */
    public es.juniper.www.webservice._2007.JP_AvailResponseRS visaAvail(es.juniper.www.webservice._2007.JP_VisaAvailabilityRQ visaAvailRQ) throws java.rmi.RemoteException;
}
