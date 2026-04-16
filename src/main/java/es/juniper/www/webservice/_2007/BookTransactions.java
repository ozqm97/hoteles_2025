/**
 * BookTransactions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public interface BookTransactions extends java.rmi.Remote {

    /**
     * Fields Check payment.
     */
    public es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS checkPaymentRequiredField(es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRQ checkPaymentRequiredFieldsRQ) throws java.rmi.RemoteException;

    /**
     * Check payment
     */
    public es.juniper.www.webservice._2007.JP_CheckPaymentRS checkPayment(es.juniper.www.webservice._2007.JP_CheckPaymentRQ checkPaymentRQ) throws java.rmi.RemoteException;

    /**
     * Credit Card payment.
     */
    public es.juniper.www.webservice._2007.JP_PaymentRS paymentBooking(es.juniper.www.webservice._2007.JP_PaymentRQ paymentRQ) throws java.rmi.RemoteException;

    /**
     * Get stored booking pricing.
     */
    public es.juniper.www.webservice._2007.JP_ShoppingBasketResult shoppingBasketRead(es.juniper.www.webservice._2007.JP_ShoppingBasketRead shoppingBasketReadRQ) throws java.rmi.RemoteException;

    /**
     * Store booking pricing.
     */
    public es.juniper.www.webservice._2007.JP_ShoppingBasketResult shoppingBasketSave(es.juniper.www.webservice._2007.JP_ShoppingBasketSave shoppingBasketSaveRQ) throws java.rmi.RemoteException;

    /**
     * Booking for hotels.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS hotelBooking(es.juniper.www.webservice._2007.JP_HotelBooking hotelBookingRQ) throws java.rmi.RemoteException;

    /**
     * book for rentacar.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS rentacarBooking(es.juniper.www.webservice._2007.JP_RentacarBooking rentacarBookingRQ) throws java.rmi.RemoteException;

    /**
     * Booking for hotels.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS insuranceBooking(es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBookingRQ) throws java.rmi.RemoteException;

    /**
     * Booking for packages.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS packageBooking(es.juniper.www.webservice._2007.JP_PackageBooking packageBookingRQ) throws java.rmi.RemoteException;

    /**
     * Booking for flights.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS flightBooking(es.juniper.www.webservice._2007.JP_FlightBooking flightBookingRQ) throws java.rmi.RemoteException;

    /**
     * Booking for cruises.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS cruiseBooking(es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBookingRQ) throws java.rmi.RemoteException;

    /**
     * Booking for services.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS serviceBooking(es.juniper.www.webservice._2007.JP_ServiceBooking serviceBookingRQ) throws java.rmi.RemoteException;

    /**
     * Booking for transfers.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS transferBooking(es.juniper.www.webservice._2007.JP_TransferBooking transferBookingRQ) throws java.rmi.RemoteException;

    /**
     * Booking for visa.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS visaBooking(es.juniper.www.webservice._2007.JP_VisaBooking visaBookingRQ) throws java.rmi.RemoteException;

    /**
     * Ticketing for flights.
     */
    public es.juniper.www.webservice._2007.JP_FlightTicketingRS flightTicketing(es.juniper.www.webservice._2007.JP_FlightTicketingRQ flightTicketingRQ) throws java.rmi.RemoteException;

    /**
     * cancel process for bookings.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS cancelBooking(es.juniper.www.webservice._2007.JP_CancelRQ cancelRQ) throws java.rmi.RemoteException;

    /**
     * Read process for bookings.
     */
    public es.juniper.www.webservice._2007.JP_BookingRS readBooking(es.juniper.www.webservice._2007.JP_ReadRQ readRQ) throws java.rmi.RemoteException;

    /**
     * Read process for Bookings Agency.
     */
    public es.juniper.www.webservice._2007.JP_BookingListRS bookingList(es.juniper.www.webservice._2007.JP_BookingListRQ bookingListRQ) throws java.rmi.RemoteException;

    /**
     * Save final customer.
     */
    public es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult finalCustomerSave(es.juniper.www.webservice._2007.JP_FinalCustomerSave finalCustomerSaveRQ) throws java.rmi.RemoteException;

    /**
     * Modify for hotels
     */
    public es.juniper.www.webservice._2007.JP_ModifyRS hotelModify(es.juniper.www.webservice._2007.JP_HotelModify hotelModifyRQ) throws java.rmi.RemoteException;

    /**
     * ConfirmModify for hotels
     */
    public es.juniper.www.webservice._2007.JP_BookingRS hotelConfirmModify(es.juniper.www.webservice._2007.JP_HotelConfirmModify hotelConfirmModifyRQ) throws java.rmi.RemoteException;
}
