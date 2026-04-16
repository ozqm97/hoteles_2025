/**
 * StaticDataTransactions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public interface StaticDataTransactions extends java.rmi.Remote {

    /**
     * Generic Customer Read
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS customerRead(es.juniper.www.webservice._2007.JP_CustomerRead customerReadRQ) throws java.rmi.RemoteException;

    /**
     * Generic Final Customer List
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS finalCustomerRead(es.juniper.www.webservice._2007.JP_FinalCustomerRead finalCustomerReadRQ) throws java.rmi.RemoteException;

    /**
     * Generic Agency List
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS agencyRead(es.juniper.www.webservice._2007.JP_AgencyRead agencyReadRQ) throws java.rmi.RemoteException;

    /**
     * Generic Supplier List
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS supplierList(es.juniper.www.webservice._2007.JP_SupplierListRQ supplierListRQ) throws java.rmi.RemoteException;

    /**
     * Generic Data Catalogue Request
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS genericDataCatalogue(es.juniper.www.webservice._2007.JP_GenericDataCatalogueRQ genericDataCatalogueRQ) throws java.rmi.RemoteException;

    /**
     * Generic Zone List
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS zoneList(es.juniper.www.webservice._2007.JP_ZoneListRQ zoneListRQ) throws java.rmi.RemoteException;

    /**
     * Generic City List
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS cityList(es.juniper.www.webservice._2007.JP_CityListRQ cityListRQ) throws java.rmi.RemoteException;

    /**
     * Catalogue For Hotels
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS hotelCatalogueData(es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ hotelCatalogueDataRQ) throws java.rmi.RemoteException;

    /**
     * List of Hotels
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS hotelList(es.juniper.www.webservice._2007.JP_HotelListRQ hotelListRQ) throws java.rmi.RemoteException;

    /**
     * Paged Portfolio of Hotels
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS hotelPortfolio(es.juniper.www.webservice._2007.JP_HotelPortfolioRQ hotelPortfolioRQ) throws java.rmi.RemoteException;

    /**
     * List of rooms
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS roomList(es.juniper.www.webservice._2007.JP_RoomListRQ roomListRQ) throws java.rmi.RemoteException;

    /**
     * List of itineraries.
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS cruiseItinerary(es.juniper.www.webservice._2007.JP_CruiseItineraryRQ cruiseItineraryRQ) throws java.rmi.RemoteException;

    /**
     * List of ships.
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS cruiseShip(es.juniper.www.webservice._2007.JP_CruiseShipRQ cruiseShipRQ) throws java.rmi.RemoteException;

    /**
     * List of Cruises Data.
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS cruiseDataList(es.juniper.www.webservice._2007.JP_CruiseDataRQ cruiseDataRQ) throws java.rmi.RemoteException;

    /**
     * List of Packages
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS packageList(es.juniper.www.webservice._2007.JP_PackageListRQ packageListRQ) throws java.rmi.RemoteException;

    /**
     * Package calendar price
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS packageCalendarPrice(es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ packageCalendarPriceRQ) throws java.rmi.RemoteException;

    /**
     * Various of Packages
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS packageSearcher(es.juniper.www.webservice._2007.JP_PackageSearcherRQ packageSearcherRQ) throws java.rmi.RemoteException;

    /**
     * List of rentacar locations
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS rentacarLocationList(es.juniper.www.webservice._2007.JP_RentacarLocationListRQ rentacarLocationListRQ) throws java.rmi.RemoteException;

    /**
     * Catalogue For Services
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS serviceCatalogueData(es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ serviceCatalogueDataRQ) throws java.rmi.RemoteException;

    /**
     * Paged Portfolio of Services
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS servicePortfolio(es.juniper.www.webservice._2007.JP_ServicePortfolioRQ servicePortfolioRQ) throws java.rmi.RemoteException;

    /**
     * Paged Portfolio of Transfers
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS transferPortfolio(es.juniper.www.webservice._2007.JP_TransferPortfolioRQ transferPortfolioRQ) throws java.rmi.RemoteException;

    /**
     * Paged Portfolio of Visas
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS visaPortfolio(es.juniper.www.webservice._2007.JP_VisaPortfolioRQ visaPortfolioRQ) throws java.rmi.RemoteException;

    /**
     * Catalogue For Transfers
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS transferCatalogueData(es.juniper.www.webservice._2007.JP_TransferCatalogueDataRQ transferCatalogueDataRQ) throws java.rmi.RemoteException;

    /**
     * Catalogue For Visas
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS visaCatalogueData(es.juniper.www.webservice._2007.JP_VisaCatalogueDataRQ visaCatalogueDataRQ) throws java.rmi.RemoteException;

    /**
     * Meeting Point List
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS meetingPointList(es.juniper.www.webservice._2007.JP_MeetingPointListRQ meetingPointListRQ) throws java.rmi.RemoteException;

    /**
     * Performs a request to read the search zones list.
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS getZoneInfoList(es.juniper.www.webservice._2007.JP_ZoneInfoRQ zoneInfoRQ) throws java.rmi.RemoteException;

    /**
     * Performs a request to read the user permissions.
     */
    public es.juniper.www.webservice._2007.JP_StaticDataRS getPermissionList(es.juniper.www.webservice._2007.JP_UserPermissionsRQ userPermissionsRQ) throws java.rmi.RemoteException;

    /**
     * Content Of Services
     */
    public es.juniper.www.webservice._2007.JP_ContentRS serviceContent(es.juniper.www.webservice._2007.JP_ServiceContentRQ serviceContentRQ) throws java.rmi.RemoteException;

    /**
     * Content Of Transfers
     */
    public es.juniper.www.webservice._2007.JP_ContentRS transferContent(es.juniper.www.webservice._2007.JP_TransferContentRQ transferContentRQ) throws java.rmi.RemoteException;

    /**
     * Content Of Hotels
     */
    public es.juniper.www.webservice._2007.JP_ContentRS hotelContent(es.juniper.www.webservice._2007.JP_HotelContentRQ hotelContentRQ) throws java.rmi.RemoteException;

    /**
     * Content Of Packages
     */
    public es.juniper.www.webservice._2007.JP_ContentRS packageContent(es.juniper.www.webservice._2007.JP_PackageContentRQ packageContentRQ) throws java.rmi.RemoteException;

    /**
     * Content Of Rentacar Locations
     */
    public es.juniper.www.webservice._2007.JP_ContentRS rentacarLocationContent(es.juniper.www.webservice._2007.JP_RentacarLocationContentRQ rentacarLocationContentRQ) throws java.rmi.RemoteException;
}
