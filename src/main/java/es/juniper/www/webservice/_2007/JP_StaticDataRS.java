/**
 * JP_StaticDataRS.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_StaticDataRS  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ErrorType[] errors;

    private es.juniper.www.webservice._2007.JP_Warnings warnings;

    private es.juniper.www.webservice._2007.JP_Debug[] debugs;

    private es.juniper.www.webservice._2007.JP_CruiseItemStaticData cruiseStaticData;

    private es.juniper.www.webservice._2007.JP_HotelItemStaticData hotelStaticData;

    private es.juniper.www.webservice._2007.JP_Zone[] zoneList;

    private es.juniper.www.webservice._2007.JP_CityComplex[] cityList;

    private es.juniper.www.webservice._2007.JP_FinalCustomerStaticData[] finalCustomerList;

    private es.juniper.www.webservice._2007.JP_CustomerStaticData[] customers;

    private es.juniper.www.webservice._2007.JP_AgencyStaticData[] agencyList;

    private es.juniper.www.webservice._2007.JP_GenericCatalogueItem[] genericDataCatalogue;

    private es.juniper.www.webservice._2007.JP_HotelSimpleInfo[] hotelList;

    private es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] extendedHotelList;

    private es.juniper.www.webservice._2007.JP_PackageList packageList;

    private es.juniper.www.webservice._2007.JP_RentacarLocationSimpleInfo[] rentacarLocationList;

    private es.juniper.www.webservice._2007.JP_PackageSearcherRS packageSearcher;

    private es.juniper.www.webservice._2007.JP_ProductSupplier[] supplierListRS;

    private es.juniper.www.webservice._2007.JP_ServiceItemStaticData serviceStaticData;

    private es.juniper.www.webservice._2007.JP_ServiceSimpleInfo[] servicePortfolio;

    private es.juniper.www.webservice._2007.JP_TransferItemStaticData transferStaticData;

    private es.juniper.www.webservice._2007.JP_VisaItemStaticData visaStaticData;

    private es.juniper.www.webservice._2007.JP_MeetingPointList meetingPointList;

    private es.juniper.www.webservice._2007.JP_MeetingHotelsPointList meetingHotelsPointList;

    private es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] packageCalendarPrice;

    private es.juniper.www.webservice._2007.JP_HotelPortfolio hotelPortfolio;

    private es.juniper.www.webservice._2007.JP_RoomInfo[] roomList;

    private es.juniper.www.webservice._2007.JP_UserPermission[] userPermissions;

    private es.juniper.www.webservice._2007.JP_ZoneInfo[] zoneInfolist;

    private java.lang.String url;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    private java.lang.String intCode;  // attribute

    public JP_StaticDataRS() {
    }

    public JP_StaticDataRS(
           es.juniper.www.webservice._2007.JP_ErrorType[] errors,
           es.juniper.www.webservice._2007.JP_Warnings warnings,
           es.juniper.www.webservice._2007.JP_Debug[] debugs,
           es.juniper.www.webservice._2007.JP_CruiseItemStaticData cruiseStaticData,
           es.juniper.www.webservice._2007.JP_HotelItemStaticData hotelStaticData,
           es.juniper.www.webservice._2007.JP_Zone[] zoneList,
           es.juniper.www.webservice._2007.JP_CityComplex[] cityList,
           es.juniper.www.webservice._2007.JP_FinalCustomerStaticData[] finalCustomerList,
           es.juniper.www.webservice._2007.JP_CustomerStaticData[] customers,
           es.juniper.www.webservice._2007.JP_AgencyStaticData[] agencyList,
           es.juniper.www.webservice._2007.JP_GenericCatalogueItem[] genericDataCatalogue,
           es.juniper.www.webservice._2007.JP_HotelSimpleInfo[] hotelList,
           es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] extendedHotelList,
           es.juniper.www.webservice._2007.JP_PackageList packageList,
           es.juniper.www.webservice._2007.JP_RentacarLocationSimpleInfo[] rentacarLocationList,
           es.juniper.www.webservice._2007.JP_PackageSearcherRS packageSearcher,
           es.juniper.www.webservice._2007.JP_ProductSupplier[] supplierListRS,
           es.juniper.www.webservice._2007.JP_ServiceItemStaticData serviceStaticData,
           es.juniper.www.webservice._2007.JP_ServiceSimpleInfo[] servicePortfolio,
           es.juniper.www.webservice._2007.JP_TransferItemStaticData transferStaticData,
           es.juniper.www.webservice._2007.JP_VisaItemStaticData visaStaticData,
           es.juniper.www.webservice._2007.JP_MeetingPointList meetingPointList,
           es.juniper.www.webservice._2007.JP_MeetingHotelsPointList meetingHotelsPointList,
           es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] packageCalendarPrice,
           es.juniper.www.webservice._2007.JP_HotelPortfolio hotelPortfolio,
           es.juniper.www.webservice._2007.JP_RoomInfo[] roomList,
           es.juniper.www.webservice._2007.JP_UserPermission[] userPermissions,
           es.juniper.www.webservice._2007.JP_ZoneInfo[] zoneInfolist,
           java.lang.String url,
           java.util.Calendar timeStamp,
           java.lang.String intCode) {
           this.errors = errors;
           this.warnings = warnings;
           this.debugs = debugs;
           this.cruiseStaticData = cruiseStaticData;
           this.hotelStaticData = hotelStaticData;
           this.zoneList = zoneList;
           this.cityList = cityList;
           this.finalCustomerList = finalCustomerList;
           this.customers = customers;
           this.agencyList = agencyList;
           this.genericDataCatalogue = genericDataCatalogue;
           this.hotelList = hotelList;
           this.extendedHotelList = extendedHotelList;
           this.packageList = packageList;
           this.rentacarLocationList = rentacarLocationList;
           this.packageSearcher = packageSearcher;
           this.supplierListRS = supplierListRS;
           this.serviceStaticData = serviceStaticData;
           this.servicePortfolio = servicePortfolio;
           this.transferStaticData = transferStaticData;
           this.visaStaticData = visaStaticData;
           this.meetingPointList = meetingPointList;
           this.meetingHotelsPointList = meetingHotelsPointList;
           this.packageCalendarPrice = packageCalendarPrice;
           this.hotelPortfolio = hotelPortfolio;
           this.roomList = roomList;
           this.userPermissions = userPermissions;
           this.zoneInfolist = zoneInfolist;
           this.url = url;
           this.timeStamp = timeStamp;
           this.intCode = intCode;
    }


    /**
     * Gets the errors value for this JP_StaticDataRS.
     * 
     * @return errors
     */
    public es.juniper.www.webservice._2007.JP_ErrorType[] getErrors() {
        return errors;
    }


    /**
     * Sets the errors value for this JP_StaticDataRS.
     * 
     * @param errors
     */
    public void setErrors(es.juniper.www.webservice._2007.JP_ErrorType[] errors) {
        this.errors = errors;
    }


    /**
     * Gets the warnings value for this JP_StaticDataRS.
     * 
     * @return warnings
     */
    public es.juniper.www.webservice._2007.JP_Warnings getWarnings() {
        return warnings;
    }


    /**
     * Sets the warnings value for this JP_StaticDataRS.
     * 
     * @param warnings
     */
    public void setWarnings(es.juniper.www.webservice._2007.JP_Warnings warnings) {
        this.warnings = warnings;
    }


    /**
     * Gets the debugs value for this JP_StaticDataRS.
     * 
     * @return debugs
     */
    public es.juniper.www.webservice._2007.JP_Debug[] getDebugs() {
        return debugs;
    }


    /**
     * Sets the debugs value for this JP_StaticDataRS.
     * 
     * @param debugs
     */
    public void setDebugs(es.juniper.www.webservice._2007.JP_Debug[] debugs) {
        this.debugs = debugs;
    }


    /**
     * Gets the cruiseStaticData value for this JP_StaticDataRS.
     * 
     * @return cruiseStaticData
     */
    public es.juniper.www.webservice._2007.JP_CruiseItemStaticData getCruiseStaticData() {
        return cruiseStaticData;
    }


    /**
     * Sets the cruiseStaticData value for this JP_StaticDataRS.
     * 
     * @param cruiseStaticData
     */
    public void setCruiseStaticData(es.juniper.www.webservice._2007.JP_CruiseItemStaticData cruiseStaticData) {
        this.cruiseStaticData = cruiseStaticData;
    }


    /**
     * Gets the hotelStaticData value for this JP_StaticDataRS.
     * 
     * @return hotelStaticData
     */
    public es.juniper.www.webservice._2007.JP_HotelItemStaticData getHotelStaticData() {
        return hotelStaticData;
    }


    /**
     * Sets the hotelStaticData value for this JP_StaticDataRS.
     * 
     * @param hotelStaticData
     */
    public void setHotelStaticData(es.juniper.www.webservice._2007.JP_HotelItemStaticData hotelStaticData) {
        this.hotelStaticData = hotelStaticData;
    }


    /**
     * Gets the zoneList value for this JP_StaticDataRS.
     * 
     * @return zoneList
     */
    public es.juniper.www.webservice._2007.JP_Zone[] getZoneList() {
        return zoneList;
    }


    /**
     * Sets the zoneList value for this JP_StaticDataRS.
     * 
     * @param zoneList
     */
    public void setZoneList(es.juniper.www.webservice._2007.JP_Zone[] zoneList) {
        this.zoneList = zoneList;
    }


    /**
     * Gets the cityList value for this JP_StaticDataRS.
     * 
     * @return cityList
     */
    public es.juniper.www.webservice._2007.JP_CityComplex[] getCityList() {
        return cityList;
    }


    /**
     * Sets the cityList value for this JP_StaticDataRS.
     * 
     * @param cityList
     */
    public void setCityList(es.juniper.www.webservice._2007.JP_CityComplex[] cityList) {
        this.cityList = cityList;
    }


    /**
     * Gets the finalCustomerList value for this JP_StaticDataRS.
     * 
     * @return finalCustomerList
     */
    public es.juniper.www.webservice._2007.JP_FinalCustomerStaticData[] getFinalCustomerList() {
        return finalCustomerList;
    }


    /**
     * Sets the finalCustomerList value for this JP_StaticDataRS.
     * 
     * @param finalCustomerList
     */
    public void setFinalCustomerList(es.juniper.www.webservice._2007.JP_FinalCustomerStaticData[] finalCustomerList) {
        this.finalCustomerList = finalCustomerList;
    }


    /**
     * Gets the customers value for this JP_StaticDataRS.
     * 
     * @return customers
     */
    public es.juniper.www.webservice._2007.JP_CustomerStaticData[] getCustomers() {
        return customers;
    }


    /**
     * Sets the customers value for this JP_StaticDataRS.
     * 
     * @param customers
     */
    public void setCustomers(es.juniper.www.webservice._2007.JP_CustomerStaticData[] customers) {
        this.customers = customers;
    }


    /**
     * Gets the agencyList value for this JP_StaticDataRS.
     * 
     * @return agencyList
     */
    public es.juniper.www.webservice._2007.JP_AgencyStaticData[] getAgencyList() {
        return agencyList;
    }


    /**
     * Sets the agencyList value for this JP_StaticDataRS.
     * 
     * @param agencyList
     */
    public void setAgencyList(es.juniper.www.webservice._2007.JP_AgencyStaticData[] agencyList) {
        this.agencyList = agencyList;
    }


    /**
     * Gets the genericDataCatalogue value for this JP_StaticDataRS.
     * 
     * @return genericDataCatalogue
     */
    public es.juniper.www.webservice._2007.JP_GenericCatalogueItem[] getGenericDataCatalogue() {
        return genericDataCatalogue;
    }


    /**
     * Sets the genericDataCatalogue value for this JP_StaticDataRS.
     * 
     * @param genericDataCatalogue
     */
    public void setGenericDataCatalogue(es.juniper.www.webservice._2007.JP_GenericCatalogueItem[] genericDataCatalogue) {
        this.genericDataCatalogue = genericDataCatalogue;
    }


    /**
     * Gets the hotelList value for this JP_StaticDataRS.
     * 
     * @return hotelList
     */
    public es.juniper.www.webservice._2007.JP_HotelSimpleInfo[] getHotelList() {
        return hotelList;
    }


    /**
     * Sets the hotelList value for this JP_StaticDataRS.
     * 
     * @param hotelList
     */
    public void setHotelList(es.juniper.www.webservice._2007.JP_HotelSimpleInfo[] hotelList) {
        this.hotelList = hotelList;
    }


    /**
     * Gets the extendedHotelList value for this JP_StaticDataRS.
     * 
     * @return extendedHotelList
     */
    public es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] getExtendedHotelList() {
        return extendedHotelList;
    }


    /**
     * Sets the extendedHotelList value for this JP_StaticDataRS.
     * 
     * @param extendedHotelList
     */
    public void setExtendedHotelList(es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[] extendedHotelList) {
        this.extendedHotelList = extendedHotelList;
    }


    /**
     * Gets the packageList value for this JP_StaticDataRS.
     * 
     * @return packageList
     */
    public es.juniper.www.webservice._2007.JP_PackageList getPackageList() {
        return packageList;
    }


    /**
     * Sets the packageList value for this JP_StaticDataRS.
     * 
     * @param packageList
     */
    public void setPackageList(es.juniper.www.webservice._2007.JP_PackageList packageList) {
        this.packageList = packageList;
    }


    /**
     * Gets the rentacarLocationList value for this JP_StaticDataRS.
     * 
     * @return rentacarLocationList
     */
    public es.juniper.www.webservice._2007.JP_RentacarLocationSimpleInfo[] getRentacarLocationList() {
        return rentacarLocationList;
    }


    /**
     * Sets the rentacarLocationList value for this JP_StaticDataRS.
     * 
     * @param rentacarLocationList
     */
    public void setRentacarLocationList(es.juniper.www.webservice._2007.JP_RentacarLocationSimpleInfo[] rentacarLocationList) {
        this.rentacarLocationList = rentacarLocationList;
    }


    /**
     * Gets the packageSearcher value for this JP_StaticDataRS.
     * 
     * @return packageSearcher
     */
    public es.juniper.www.webservice._2007.JP_PackageSearcherRS getPackageSearcher() {
        return packageSearcher;
    }


    /**
     * Sets the packageSearcher value for this JP_StaticDataRS.
     * 
     * @param packageSearcher
     */
    public void setPackageSearcher(es.juniper.www.webservice._2007.JP_PackageSearcherRS packageSearcher) {
        this.packageSearcher = packageSearcher;
    }


    /**
     * Gets the supplierListRS value for this JP_StaticDataRS.
     * 
     * @return supplierListRS
     */
    public es.juniper.www.webservice._2007.JP_ProductSupplier[] getSupplierListRS() {
        return supplierListRS;
    }


    /**
     * Sets the supplierListRS value for this JP_StaticDataRS.
     * 
     * @param supplierListRS
     */
    public void setSupplierListRS(es.juniper.www.webservice._2007.JP_ProductSupplier[] supplierListRS) {
        this.supplierListRS = supplierListRS;
    }


    /**
     * Gets the serviceStaticData value for this JP_StaticDataRS.
     * 
     * @return serviceStaticData
     */
    public es.juniper.www.webservice._2007.JP_ServiceItemStaticData getServiceStaticData() {
        return serviceStaticData;
    }


    /**
     * Sets the serviceStaticData value for this JP_StaticDataRS.
     * 
     * @param serviceStaticData
     */
    public void setServiceStaticData(es.juniper.www.webservice._2007.JP_ServiceItemStaticData serviceStaticData) {
        this.serviceStaticData = serviceStaticData;
    }


    /**
     * Gets the servicePortfolio value for this JP_StaticDataRS.
     * 
     * @return servicePortfolio
     */
    public es.juniper.www.webservice._2007.JP_ServiceSimpleInfo[] getServicePortfolio() {
        return servicePortfolio;
    }


    /**
     * Sets the servicePortfolio value for this JP_StaticDataRS.
     * 
     * @param servicePortfolio
     */
    public void setServicePortfolio(es.juniper.www.webservice._2007.JP_ServiceSimpleInfo[] servicePortfolio) {
        this.servicePortfolio = servicePortfolio;
    }


    /**
     * Gets the transferStaticData value for this JP_StaticDataRS.
     * 
     * @return transferStaticData
     */
    public es.juniper.www.webservice._2007.JP_TransferItemStaticData getTransferStaticData() {
        return transferStaticData;
    }


    /**
     * Sets the transferStaticData value for this JP_StaticDataRS.
     * 
     * @param transferStaticData
     */
    public void setTransferStaticData(es.juniper.www.webservice._2007.JP_TransferItemStaticData transferStaticData) {
        this.transferStaticData = transferStaticData;
    }


    /**
     * Gets the visaStaticData value for this JP_StaticDataRS.
     * 
     * @return visaStaticData
     */
    public es.juniper.www.webservice._2007.JP_VisaItemStaticData getVisaStaticData() {
        return visaStaticData;
    }


    /**
     * Sets the visaStaticData value for this JP_StaticDataRS.
     * 
     * @param visaStaticData
     */
    public void setVisaStaticData(es.juniper.www.webservice._2007.JP_VisaItemStaticData visaStaticData) {
        this.visaStaticData = visaStaticData;
    }


    /**
     * Gets the meetingPointList value for this JP_StaticDataRS.
     * 
     * @return meetingPointList
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointList getMeetingPointList() {
        return meetingPointList;
    }


    /**
     * Sets the meetingPointList value for this JP_StaticDataRS.
     * 
     * @param meetingPointList
     */
    public void setMeetingPointList(es.juniper.www.webservice._2007.JP_MeetingPointList meetingPointList) {
        this.meetingPointList = meetingPointList;
    }


    /**
     * Gets the meetingHotelsPointList value for this JP_StaticDataRS.
     * 
     * @return meetingHotelsPointList
     */
    public es.juniper.www.webservice._2007.JP_MeetingHotelsPointList getMeetingHotelsPointList() {
        return meetingHotelsPointList;
    }


    /**
     * Sets the meetingHotelsPointList value for this JP_StaticDataRS.
     * 
     * @param meetingHotelsPointList
     */
    public void setMeetingHotelsPointList(es.juniper.www.webservice._2007.JP_MeetingHotelsPointList meetingHotelsPointList) {
        this.meetingHotelsPointList = meetingHotelsPointList;
    }


    /**
     * Gets the packageCalendarPrice value for this JP_StaticDataRS.
     * 
     * @return packageCalendarPrice
     */
    public es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] getPackageCalendarPrice() {
        return packageCalendarPrice;
    }


    /**
     * Sets the packageCalendarPrice value for this JP_StaticDataRS.
     * 
     * @param packageCalendarPrice
     */
    public void setPackageCalendarPrice(es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] packageCalendarPrice) {
        this.packageCalendarPrice = packageCalendarPrice;
    }


    /**
     * Gets the hotelPortfolio value for this JP_StaticDataRS.
     * 
     * @return hotelPortfolio
     */
    public es.juniper.www.webservice._2007.JP_HotelPortfolio getHotelPortfolio() {
        return hotelPortfolio;
    }


    /**
     * Sets the hotelPortfolio value for this JP_StaticDataRS.
     * 
     * @param hotelPortfolio
     */
    public void setHotelPortfolio(es.juniper.www.webservice._2007.JP_HotelPortfolio hotelPortfolio) {
        this.hotelPortfolio = hotelPortfolio;
    }


    /**
     * Gets the roomList value for this JP_StaticDataRS.
     * 
     * @return roomList
     */
    public es.juniper.www.webservice._2007.JP_RoomInfo[] getRoomList() {
        return roomList;
    }


    /**
     * Sets the roomList value for this JP_StaticDataRS.
     * 
     * @param roomList
     */
    public void setRoomList(es.juniper.www.webservice._2007.JP_RoomInfo[] roomList) {
        this.roomList = roomList;
    }


    /**
     * Gets the userPermissions value for this JP_StaticDataRS.
     * 
     * @return userPermissions
     */
    public es.juniper.www.webservice._2007.JP_UserPermission[] getUserPermissions() {
        return userPermissions;
    }


    /**
     * Sets the userPermissions value for this JP_StaticDataRS.
     * 
     * @param userPermissions
     */
    public void setUserPermissions(es.juniper.www.webservice._2007.JP_UserPermission[] userPermissions) {
        this.userPermissions = userPermissions;
    }


    /**
     * Gets the zoneInfolist value for this JP_StaticDataRS.
     * 
     * @return zoneInfolist
     */
    public es.juniper.www.webservice._2007.JP_ZoneInfo[] getZoneInfolist() {
        return zoneInfolist;
    }


    /**
     * Sets the zoneInfolist value for this JP_StaticDataRS.
     * 
     * @param zoneInfolist
     */
    public void setZoneInfolist(es.juniper.www.webservice._2007.JP_ZoneInfo[] zoneInfolist) {
        this.zoneInfolist = zoneInfolist;
    }


    /**
     * Gets the url value for this JP_StaticDataRS.
     * 
     * @return url
     */
    public java.lang.String getUrl() {
        return url;
    }


    /**
     * Sets the url value for this JP_StaticDataRS.
     * 
     * @param url
     */
    public void setUrl(java.lang.String url) {
        this.url = url;
    }


    /**
     * Gets the timeStamp value for this JP_StaticDataRS.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_StaticDataRS.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }


    /**
     * Gets the intCode value for this JP_StaticDataRS.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_StaticDataRS.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_StaticDataRS)) return false;
        JP_StaticDataRS other = (JP_StaticDataRS) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.errors==null && other.getErrors()==null) || 
             (this.errors!=null &&
              java.util.Arrays.equals(this.errors, other.getErrors()))) &&
            ((this.warnings==null && other.getWarnings()==null) || 
             (this.warnings!=null &&
              this.warnings.equals(other.getWarnings()))) &&
            ((this.debugs==null && other.getDebugs()==null) || 
             (this.debugs!=null &&
              java.util.Arrays.equals(this.debugs, other.getDebugs()))) &&
            ((this.cruiseStaticData==null && other.getCruiseStaticData()==null) || 
             (this.cruiseStaticData!=null &&
              this.cruiseStaticData.equals(other.getCruiseStaticData()))) &&
            ((this.hotelStaticData==null && other.getHotelStaticData()==null) || 
             (this.hotelStaticData!=null &&
              this.hotelStaticData.equals(other.getHotelStaticData()))) &&
            ((this.zoneList==null && other.getZoneList()==null) || 
             (this.zoneList!=null &&
              java.util.Arrays.equals(this.zoneList, other.getZoneList()))) &&
            ((this.cityList==null && other.getCityList()==null) || 
             (this.cityList!=null &&
              java.util.Arrays.equals(this.cityList, other.getCityList()))) &&
            ((this.finalCustomerList==null && other.getFinalCustomerList()==null) || 
             (this.finalCustomerList!=null &&
              java.util.Arrays.equals(this.finalCustomerList, other.getFinalCustomerList()))) &&
            ((this.customers==null && other.getCustomers()==null) || 
             (this.customers!=null &&
              java.util.Arrays.equals(this.customers, other.getCustomers()))) &&
            ((this.agencyList==null && other.getAgencyList()==null) || 
             (this.agencyList!=null &&
              java.util.Arrays.equals(this.agencyList, other.getAgencyList()))) &&
            ((this.genericDataCatalogue==null && other.getGenericDataCatalogue()==null) || 
             (this.genericDataCatalogue!=null &&
              java.util.Arrays.equals(this.genericDataCatalogue, other.getGenericDataCatalogue()))) &&
            ((this.hotelList==null && other.getHotelList()==null) || 
             (this.hotelList!=null &&
              java.util.Arrays.equals(this.hotelList, other.getHotelList()))) &&
            ((this.extendedHotelList==null && other.getExtendedHotelList()==null) || 
             (this.extendedHotelList!=null &&
              java.util.Arrays.equals(this.extendedHotelList, other.getExtendedHotelList()))) &&
            ((this.packageList==null && other.getPackageList()==null) || 
             (this.packageList!=null &&
              this.packageList.equals(other.getPackageList()))) &&
            ((this.rentacarLocationList==null && other.getRentacarLocationList()==null) || 
             (this.rentacarLocationList!=null &&
              java.util.Arrays.equals(this.rentacarLocationList, other.getRentacarLocationList()))) &&
            ((this.packageSearcher==null && other.getPackageSearcher()==null) || 
             (this.packageSearcher!=null &&
              this.packageSearcher.equals(other.getPackageSearcher()))) &&
            ((this.supplierListRS==null && other.getSupplierListRS()==null) || 
             (this.supplierListRS!=null &&
              java.util.Arrays.equals(this.supplierListRS, other.getSupplierListRS()))) &&
            ((this.serviceStaticData==null && other.getServiceStaticData()==null) || 
             (this.serviceStaticData!=null &&
              this.serviceStaticData.equals(other.getServiceStaticData()))) &&
            ((this.servicePortfolio==null && other.getServicePortfolio()==null) || 
             (this.servicePortfolio!=null &&
              java.util.Arrays.equals(this.servicePortfolio, other.getServicePortfolio()))) &&
            ((this.transferStaticData==null && other.getTransferStaticData()==null) || 
             (this.transferStaticData!=null &&
              this.transferStaticData.equals(other.getTransferStaticData()))) &&
            ((this.visaStaticData==null && other.getVisaStaticData()==null) || 
             (this.visaStaticData!=null &&
              this.visaStaticData.equals(other.getVisaStaticData()))) &&
            ((this.meetingPointList==null && other.getMeetingPointList()==null) || 
             (this.meetingPointList!=null &&
              this.meetingPointList.equals(other.getMeetingPointList()))) &&
            ((this.meetingHotelsPointList==null && other.getMeetingHotelsPointList()==null) || 
             (this.meetingHotelsPointList!=null &&
              this.meetingHotelsPointList.equals(other.getMeetingHotelsPointList()))) &&
            ((this.packageCalendarPrice==null && other.getPackageCalendarPrice()==null) || 
             (this.packageCalendarPrice!=null &&
              java.util.Arrays.equals(this.packageCalendarPrice, other.getPackageCalendarPrice()))) &&
            ((this.hotelPortfolio==null && other.getHotelPortfolio()==null) || 
             (this.hotelPortfolio!=null &&
              this.hotelPortfolio.equals(other.getHotelPortfolio()))) &&
            ((this.roomList==null && other.getRoomList()==null) || 
             (this.roomList!=null &&
              java.util.Arrays.equals(this.roomList, other.getRoomList()))) &&
            ((this.userPermissions==null && other.getUserPermissions()==null) || 
             (this.userPermissions!=null &&
              java.util.Arrays.equals(this.userPermissions, other.getUserPermissions()))) &&
            ((this.zoneInfolist==null && other.getZoneInfolist()==null) || 
             (this.zoneInfolist!=null &&
              java.util.Arrays.equals(this.zoneInfolist, other.getZoneInfolist()))) &&
            ((this.url==null && other.getUrl()==null) || 
             (this.url!=null &&
              this.url.equals(other.getUrl()))) &&
            ((this.timeStamp==null && other.getTimeStamp()==null) || 
             (this.timeStamp!=null &&
              this.timeStamp.equals(other.getTimeStamp()))) &&
            ((this.intCode==null && other.getIntCode()==null) || 
             (this.intCode!=null &&
              this.intCode.equals(other.getIntCode())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = 1;
        if (getErrors() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getErrors());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getErrors(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getWarnings() != null) {
            _hashCode += getWarnings().hashCode();
        }
        if (getDebugs() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDebugs());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDebugs(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCruiseStaticData() != null) {
            _hashCode += getCruiseStaticData().hashCode();
        }
        if (getHotelStaticData() != null) {
            _hashCode += getHotelStaticData().hashCode();
        }
        if (getZoneList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getZoneList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getZoneList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCityList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCityList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCityList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFinalCustomerList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFinalCustomerList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFinalCustomerList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCustomers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCustomers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCustomers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAgencyList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAgencyList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAgencyList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getGenericDataCatalogue() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getGenericDataCatalogue());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getGenericDataCatalogue(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getExtendedHotelList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getExtendedHotelList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getExtendedHotelList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPackageList() != null) {
            _hashCode += getPackageList().hashCode();
        }
        if (getRentacarLocationList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacarLocationList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacarLocationList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPackageSearcher() != null) {
            _hashCode += getPackageSearcher().hashCode();
        }
        if (getSupplierListRS() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSupplierListRS());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSupplierListRS(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceStaticData() != null) {
            _hashCode += getServiceStaticData().hashCode();
        }
        if (getServicePortfolio() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServicePortfolio());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServicePortfolio(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTransferStaticData() != null) {
            _hashCode += getTransferStaticData().hashCode();
        }
        if (getVisaStaticData() != null) {
            _hashCode += getVisaStaticData().hashCode();
        }
        if (getMeetingPointList() != null) {
            _hashCode += getMeetingPointList().hashCode();
        }
        if (getMeetingHotelsPointList() != null) {
            _hashCode += getMeetingHotelsPointList().hashCode();
        }
        if (getPackageCalendarPrice() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPackageCalendarPrice());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPackageCalendarPrice(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelPortfolio() != null) {
            _hashCode += getHotelPortfolio().hashCode();
        }
        if (getRoomList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRoomList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRoomList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getUserPermissions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getUserPermissions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getUserPermissions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getZoneInfolist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getZoneInfolist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getZoneInfolist(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getUrl() != null) {
            _hashCode += getUrl().hashCode();
        }
        if (getTimeStamp() != null) {
            _hashCode += getTimeStamp().hashCode();
        }
        if (getIntCode() != null) {
            _hashCode += getIntCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_StaticDataRS.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("url");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Url"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("timeStamp");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TimeStamp"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errors");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Errors"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ErrorType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Error"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warnings");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Warnings"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Warnings"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("debugs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Debugs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Debug"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Debug"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseStaticData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseStaticData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItemStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelStaticData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelStaticData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelItemStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zoneList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CityList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CityComplex"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "City"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("finalCustomerList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomer"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("customers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Customers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Customer"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyData"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("genericDataCatalogue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GenericDataCatalogue"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueItem"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CatalogueItem"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSimpleInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extendedHotelList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExtendedHotelList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedHotelInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarLocationList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationSimpleInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocation"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageSearcher");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSearcher"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageSearcherRS"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplierListRS");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplierListRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductSupplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceStaticData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceStaticData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceItemStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicePortfolio");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServicePortfolio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceSimpleInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Service"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferStaticData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferStaticData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferItemStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaStaticData");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaStaticData"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaItemStaticData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPointList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingHotelsPointList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingHotelsPointList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingHotelsPointList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageCalendarPrice");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPrice"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceItems"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPriceItems"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelPortfolio");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelPortfolio"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPortfolio"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Room"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("userPermissions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UserPermissions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_UserPermission"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UserPermissionsList"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zoneInfolist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneInfolist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneInfo"));
        typeDesc.addFieldDesc(elemField);
    }

    /**
     * Return type metadata object
     */
    public static org.apache.axis.description.TypeDesc getTypeDesc() {
        return typeDesc;
    }

    /**
     * Get Custom Serializer
     */
    public static org.apache.axis.encoding.Serializer getSerializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanSerializer(
            _javaType, _xmlType, typeDesc);
    }

    /**
     * Get Custom Deserializer
     */
    public static org.apache.axis.encoding.Deserializer getDeserializer(
           java.lang.String mechType, 
           java.lang.Class _javaType,  
           javax.xml.namespace.QName _xmlType) {
        return 
          new  org.apache.axis.encoding.ser.BeanDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
