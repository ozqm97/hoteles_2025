/**
 * IAffiliateService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public interface IAffiliateService extends java.rmi.Remote {

    /**
     * SOAP request to book hotels, flights, activities, shuttles,
     * cars, packages with or without insurance options
     */
    public org.tempuri.BookingResponse book(org.tempuri.BookRequest request) throws java.rmi.RemoteException;

    /**
     * Service used to cancel hotel booking.
     */
    public org.tempuri.CancelItineraryHotelResponseCancelItineraryHotelResult cancelItineraryHotel(java.lang.String a, java.lang.String ip, java.lang.String l, java.lang.String c, long bn, long bc, java.lang.String ch, java.lang.String rc, java.lang.String hash, java.lang.String cu, java.lang.String wc) throws java.rmi.RemoteException;
    
    
 
    /**
     * Service used to cancel hotel booking by client reference.
     */
    public org.tempuri.AggregateCancelResponse cancelItineraryHotelByClient(java.lang.String a, java.lang.String ip, java.lang.String l, java.lang.String c, java.lang.String ch, java.lang.String rc, java.lang.String hash, java.lang.String ar, java.lang.String br, java.lang.String cu) throws java.rmi.RemoteException;

    /**
     * Service used to cancel services.
     */
    public org.tempuri.CancelItineraryServicesResponseCancelItineraryServicesResult cancelItineraryServices(java.lang.String a, java.lang.String ip, java.lang.String l, java.lang.String c, int bn, int bc, java.lang.String ch, java.lang.String rc, java.lang.String hash, java.lang.String cu, java.lang.String wc) throws java.rmi.RemoteException;
    
    /**
     * Service used to clear the cache for a client.
     */
    public void clearCache(java.lang.String a) throws java.rmi.RemoteException;

    /**
     * Service used to clear all the cache for a client.
     */
    public void clearCacheAll() throws java.rmi.RemoteException;

    /**
     * Service used to retrieve Affiliate Service Version.
     */
    public java.lang.String getAffiliateServiceVersion() throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of effective status available
     * in the system.
     */
    public org.tempuri.AirlinesResponse getAirlines(java.lang.String a, java.lang.String l, java.lang.String al, java.lang.String an) throws java.rmi.RemoteException;
    public byte[] getAirportsRoutes(java.lang.String a, java.lang.String l, java.lang.String o, java.lang.String d, java.lang.String s) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the availability status list from
     * the system.
     */
    public org.tempuri.Availabilities getAvailabilityStatus(java.lang.String a, java.lang.String l) throws java.rmi.RemoteException;
    public org.tempuri.Bookings getBookingsByDate(java.lang.String asoc, java.lang.String from, java.lang.String to, java.lang.String lang, java.lang.String bookId, java.lang.String destId, java.lang.String type, java.lang.String sort, java.lang.String byChangeDate, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of status codes from the
     * system.
     */
    public org.tempuri.BookingStatus getBookStatus(java.lang.String a, java.lang.String l) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve a cities list available on the system
     * for a specific destination.
     */
    public org.tempuri.Cities getCities(java.lang.String a, int d, java.lang.String l) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve a countries list available on the
     * system.
     */
    public org.tempuri.Countries getCountries(java.lang.String a) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve a country from ip.
     */
    public org.tempuri.CountryFromIP getCountryFromIp(java.lang.String a, java.lang.String ip) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of destination codes and
     * names form the system. It includes the country of the destination
     * in the response.
     */
    public org.tempuri.Destinations getDestinations(java.lang.String a, java.lang.String ic, java.lang.String l) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of effective status available
     * in the system.
     */
    public org.tempuri.EffectivesStatus getEffectiveStatus(java.lang.String a, java.lang.String l) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve hotel content, pictures, descriptions,
     * facilities and more.
     */
    public org.tempuri.HotelInformation getHotelInformation(java.lang.String a, java.lang.String ip, java.lang.String c, java.lang.String l, java.lang.String h, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service used to quote available hotels on a specified destination
     * or to quote a specific hotel id without specifying the destination.
     */
    public org.tempuri.HotelRateRules getHotelRateRules(java.lang.String a, java.lang.String ip, java.lang.String co, java.lang.String c, java.lang.String d, java.lang.String l, java.lang.String rk, java.lang.String sd, java.lang.String ed, java.lang.String h, java.lang.String ci, java.lang.String mi, java.lang.String it, java.lang.String ri, java.lang.String mp, java.lang.String r1A, java.lang.String r1K, java.lang.String r1K1A, java.lang.String r1K2A, java.lang.String r1K3A, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service to retrieve the hotel codes and names of a specific
     * destination.
     */
    public org.tempuri.HotelsList getHotels(java.lang.String a, java.lang.String d) throws java.rmi.RemoteException;

    /**
     * Service to retrieve the active and inactive hotel codes and
     * names for a specific destination.
     */
    public org.tempuri.Hotels getHotelsComplete(java.lang.String a, java.lang.String d) throws java.rmi.RemoteException;

    /**
     * Get
     */
    public org.tempuri.ItineraryResponse getItinerary(java.lang.String a, java.lang.String c, java.lang.String l, int bn, java.lang.String e, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of meal plans available on
     * the system.
     */
    public org.tempuri.Meals getMeals(java.lang.String a, java.lang.String l) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of payments status available
     * in the system.
     */
    public org.tempuri.Payments getPayments(java.lang.String pr) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of payments status available
     * in the system.
     */
    public org.tempuri.PaymentsStatus getPaymentStatus(java.lang.String a, java.lang.String l) throws java.rmi.RemoteException;

    /**
     * Service used to quote Rental Car availability. The Destination
     * Code is mandatory
     */
    public org.tempuri.QuoteCars getQuoteCars(java.lang.String a, java.lang.String c, java.lang.String sd, java.lang.String ed, java.lang.String p, java.lang.String l, java.lang.String ip, java.lang.String sh, java.lang.String eh, java.lang.String xi, java.lang.String d) throws java.rmi.RemoteException;

    /**
     * Used with GetQuotePackages to change the selected flight of
     * the bundled package.
     */
    public org.tempuri.QuoteFlights getQuoteChangeFlight(java.lang.String a, java.lang.String ip, java.lang.String c, java.lang.String l, java.lang.String h, java.lang.String qi) throws java.rmi.RemoteException;

    /**
     * Service used to quote a round trip or single leg flight. It
     * can quote from IATA airports or multicity codes or e-travelsolutions
     * destination id, the origin is always IATA based codes.
     */
    public org.tempuri.QuoteFlights getQuoteFlights(java.lang.String a, java.lang.String c, java.lang.String sd, java.lang.String ed, java.lang.String at, java.lang.String ki, java.lang.String k1A, java.lang.String k2A, java.lang.String k3A, java.lang.String k4A, java.lang.String k5A, java.lang.String d, java.lang.String dd, java.lang.String da, java.lang.String l, java.lang.String cb, java.lang.String tv, java.lang.String ty, java.lang.String hash, java.lang.String ip) throws java.rmi.RemoteException;

    /**
     * Get Hotel Rates and room codes, for a specific hotel id, typically
     * used to view the rates of a hotel after the customer selects the hotel
     * from a search list.
     */
    public org.tempuri.QuoteHotelRate getQuoteHotelRate(java.lang.String a, java.lang.String ip, java.lang.String co, java.lang.String c, java.lang.String l, java.lang.String h, java.lang.String sd, java.lang.String ed, java.lang.String r, java.lang.String r1A, java.lang.String r1K, java.lang.String r1K1A, java.lang.String r1K2A, java.lang.String r1K3A, java.lang.String r2A, java.lang.String r2K, java.lang.String r2K1A, java.lang.String r2K2A, java.lang.String r2K3A, java.lang.String r3A, java.lang.String r3K, java.lang.String r3K1A, java.lang.String r3K2A, java.lang.String r3K3A, java.lang.String r4A, java.lang.String r4K, java.lang.String r4K1A, java.lang.String r4K2A, java.lang.String r4K3A, java.lang.String r5A, java.lang.String r5K, java.lang.String r5K1A, java.lang.String r5K2A, java.lang.String r5K3A, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service used to quote available hotels on a specified destination
     * or to quote a specific hotel id without specifying the destination.
     */
    public org.tempuri.QuoteHotels getQuoteHotels(java.lang.String a, java.lang.String ip, java.lang.String c, java.lang.String sd, java.lang.String ed, java.lang.String h, java.lang.String rt, java.lang.String mp, java.lang.String r, java.lang.String r1A, java.lang.String r1K, java.lang.String r1K1A, java.lang.String r1K2A, java.lang.String r1K3A, java.lang.String r2A, java.lang.String r2K, java.lang.String r2K1A, java.lang.String r2K2A, java.lang.String r2K3A, java.lang.String r3A, java.lang.String r3K, java.lang.String r3K1A, java.lang.String r3K2A, java.lang.String r3K3A, java.lang.String r4A, java.lang.String r4K, java.lang.String r4K1A, java.lang.String r4K2A, java.lang.String r4K3A, java.lang.String r5A, java.lang.String r5K, java.lang.String r5K1A, java.lang.String r5K2A, java.lang.String r5K3A, java.lang.String d, java.lang.String l, java.lang.String hash, java.lang.String geo, java.lang.String ci, java.lang.String co, java.lang.String order, java.lang.String pt) throws java.rmi.RemoteException;

    /**
     * Service used to quote available hotels on a specified destination
     * or to quote a specific hotel id without specifying the destination.
     */
    public org.tempuri.QuoteHotelsMin getQuoteHotelsMin(java.lang.String a, java.lang.String ip, java.lang.String c, java.lang.String co, java.lang.String sd, java.lang.String ed, java.lang.String h, java.lang.String rt, java.lang.String mp, java.lang.String r, java.lang.String r1A, java.lang.String r1K, java.lang.String r1K1A, java.lang.String r1K2A, java.lang.String r1K3A, java.lang.String r2A, java.lang.String r2K, java.lang.String r2K1A, java.lang.String r2K2A, java.lang.String r2K3A, java.lang.String r3A, java.lang.String r3K, java.lang.String r3K1A, java.lang.String r3K2A, java.lang.String r3K3A, java.lang.String r4A, java.lang.String r4K, java.lang.String r4K1A, java.lang.String r4K2A, java.lang.String r4K3A, java.lang.String r5A, java.lang.String r5K, java.lang.String r5K1A, java.lang.String r5K2A, java.lang.String r5K3A, java.lang.String d, java.lang.String l, java.lang.String hash, java.lang.String geo, java.lang.String ci, java.lang.String snr, java.lang.String order, java.lang.String pt) throws java.rmi.RemoteException;

    /**
     * Service used to quote available hotels on a specified destination
     * or to quote a specific hotel id without specifying the destination.
     */
    public org.tempuri.QuoteHotels getQuoteHotelsRobot(java.lang.String a, java.lang.String c, java.lang.String sd, java.lang.String ed, java.lang.String h, java.lang.String r, java.lang.String r1A, java.lang.String r1K, java.lang.String r1K1A, java.lang.String r1K2A, java.lang.String r1K3A, java.lang.String r2A, java.lang.String r2K, java.lang.String r2K1A, java.lang.String r2K2A, java.lang.String r2K3A, java.lang.String r3A, java.lang.String r3K, java.lang.String r3K1A, java.lang.String r3K2A, java.lang.String r3K3A, java.lang.String r4A, java.lang.String r4K, java.lang.String r4K1A, java.lang.String r4K2A, java.lang.String r4K3A, java.lang.String r5A, java.lang.String r5K, java.lang.String r5K1A, java.lang.String r5K2A, java.lang.String r5K3A, java.lang.String d, java.lang.String l, java.lang.String co) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve available options of insurance services
     * for a specific trip
     */
    public org.tempuri.QuoteInsurances getQuoteInsurancesList(java.lang.String a, java.lang.String ip, java.lang.String c, java.lang.String l, java.lang.String ci, java.lang.String sd, java.lang.String at, java.lang.String ki) throws java.rmi.RemoteException;

    /**
     * Service used to quote a round trip hotel + air bundled package
     * trip. It can quote from IATA airports or multicity codes or etravelsolution
     * destination id, the origin is always IATA based codes. It can also
     * quote a specific hotel id optionally.
     */
    public org.tempuri.QuotePackages getQuotePackages(java.lang.String a, java.lang.String ip, java.lang.String c, java.lang.String sd, java.lang.String ed, java.lang.String h, java.lang.String r, java.lang.String r1A, java.lang.String r1K, java.lang.String r1K1A, java.lang.String r1K2A, java.lang.String r1K3A, java.lang.String r2A, java.lang.String r2K, java.lang.String r2K1A, java.lang.String r2K2A, java.lang.String r2K3A, java.lang.String r3A, java.lang.String r3K, java.lang.String r3K1A, java.lang.String r3K2A, java.lang.String r3K3A, java.lang.String r4A, java.lang.String r4K, java.lang.String r4K1A, java.lang.String r4K2A, java.lang.String r4K3A, java.lang.String r5A, java.lang.String r5K, java.lang.String r5K1A, java.lang.String r5K2A, java.lang.String r5K3A, java.lang.String d, java.lang.String dd, java.lang.String da, java.lang.String l, java.lang.String cb, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve a package list from the memory cache
     * (previously quoted 1 hour limit).
     */
    public org.tempuri.QuotePackages getQuotePackagesCache(java.lang.String a, java.lang.String ip, java.lang.String c, java.lang.String l, java.lang.String qi, java.lang.String rk) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve available transportation from and
     * to a hotel in a specific destination, the hotel (h) code or the shuttle
     * code (xi) is mandatory.
     */
    public org.tempuri.QuoteShuttles getQuoteShuttles(java.lang.String a, java.lang.String c, java.lang.String sd, java.lang.String ed, java.lang.String at, java.lang.String ki, java.lang.String h, java.lang.String l, java.lang.String xi, java.lang.String st, java.lang.String ip, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service used to request a tour/activity quote on a specified
     * destination or request a specific tour id without specifying the destination.
     */
    public org.tempuri.QuoteTours getQuoteTours(java.lang.String a, java.lang.String c, java.lang.String sd, java.lang.String ed, java.lang.String at, java.lang.String ki, java.lang.String d, java.lang.String l, java.lang.String ci, java.lang.String ti, java.lang.String tsi, java.lang.String tci, java.lang.String ip, java.lang.String hash) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the list of effective status available
     * in the system.
     */
    public org.tempuri.StatesResponse getStates(java.lang.String a, java.lang.String l, java.lang.String c) throws java.rmi.RemoteException;

    /**
     * Service used to retrieve the required TAX ID’s required by
     * country, useful only for Brazil and Argentina.
     */
    public org.tempuri.TaxDocuments getTaxDocuments(java.lang.String a, java.lang.String l, java.lang.String ip, boolean nal) throws java.rmi.RemoteException;
    public org.tempuri.Tours getTourInformation(java.lang.String a, java.lang.String c, java.lang.String l, java.lang.String ti, java.lang.String ip) throws java.rmi.RemoteException;
    public org.tempuri.Tours getTourRates(java.lang.String a, java.lang.String l, java.lang.String c, java.lang.String ip, java.lang.String tsi, java.lang.String ti, java.lang.String d, java.lang.String sd, java.lang.String ed, java.lang.String at, java.lang.String ki) throws java.rmi.RemoteException;

    /**
     * Prevention fraud services
     */
    public org.tempuri.AccertifyResponse preventionFraud(org.tempuri.PreventionFraudRequest request) throws java.rmi.RemoteException;
}
