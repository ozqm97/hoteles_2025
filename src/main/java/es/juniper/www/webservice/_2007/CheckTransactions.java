/**
 * CheckTransactions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public interface CheckTransactions extends java.rmi.Remote {

    /**
     * CheckAvail for hotels.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS hotelCheckAvail(es.juniper.www.webservice._2007.JP_HotelCheckAvail hotelCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for rentacar.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS rentacarCheckAvail(es.juniper.www.webservice._2007.JP_RentacarCheckAvailRQ rentacarCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for insurances.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS insuranceCheckAvail(es.juniper.www.webservice._2007.JP_InsuranceCheckAvail insuranceCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for packages.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS packageCheckAvail(es.juniper.www.webservice._2007.JP_PackageCheckAvailRQ packageCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for Flights.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS flightCheckAvail(es.juniper.www.webservice._2007.JP_FlightCheckAvailRQ flightCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for cruises.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS cruiseCheckAvail(es.juniper.www.webservice._2007.JP_CruiseCheckAvail cruiseCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for services and tickets.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS serviceCheckAvail(es.juniper.www.webservice._2007.JP_ServiceCheckAvailRQ serviceCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for transfers.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS transferCheckAvail(es.juniper.www.webservice._2007.JP_TransferCheckAvailRQ transferCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * CheckAvail for visas services.
     */
    public es.juniper.www.webservice._2007.JP_CheckAvailRS visaCheckAvail(es.juniper.www.webservice._2007.JP_VisaCheckAvailRQ visaCheckAvailRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of Hotels
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS hotelBookingRules(es.juniper.www.webservice._2007.JP_HotelBookingRuleRQ hotelBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of Rentacar
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS rentacarBookingRules(es.juniper.www.webservice._2007.JP_RentacarBookingRulesRQ rentacarBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of Flights
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS flightBookingRules(es.juniper.www.webservice._2007.JP_FlightBookingRulesRQ flightBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of Insurances
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS insuranceBookingRules(es.juniper.www.webservice._2007.JP_InsuranceBookingRulesRQ insuranceBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of Packages
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS packageBookingRules(es.juniper.www.webservice._2007.JP_PackageBookingRulesRQ packageBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules of cruises.
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS cruiseBookingRules(es.juniper.www.webservice._2007.JP_CruiseBookingRulesRQ cruiseBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of services
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS serviceBookingRules(es.juniper.www.webservice._2007.JP_ServiceBookingRulesRQ serviceBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of transfers
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS transferBookingRules(es.juniper.www.webservice._2007.JP_TransferBookingRulesRQ transferBookingRulesRQ) throws java.rmi.RemoteException;

    /**
     * BookingRules Of visas
     */
    public es.juniper.www.webservice._2007.JP_BookingRulesRS visaBookingRules(es.juniper.www.webservice._2007.JP_VisaBookingRulesRQ visaBookingRulesRQ) throws java.rmi.RemoteException;
}
