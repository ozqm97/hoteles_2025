/**
 * StaticDataTransactionsStub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class StaticDataTransactionsStub extends org.apache.axis.client.Stub implements es.juniper.www.webservice._2007.StaticDataTransactions {
    private java.util.Vector cachedSerClasses = new java.util.Vector();
    private java.util.Vector cachedSerQNames = new java.util.Vector();
    private java.util.Vector cachedSerFactories = new java.util.Vector();
    private java.util.Vector cachedDeserFactories = new java.util.Vector();

    static org.apache.axis.description.OperationDesc [] _operations;

    static {
        _operations = new org.apache.axis.description.OperationDesc[32];
        _initOperationDesc1();
        _initOperationDesc2();
        _initOperationDesc3();
        _initOperationDesc4();
    }

    private static void _initOperationDesc1(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CustomerRead");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CustomerReadRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerRead"), es.juniper.www.webservice._2007.JP_CustomerRead.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CustomerReadRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[0] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("FinalCustomerRead");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerReadRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerRead"), es.juniper.www.webservice._2007.JP_FinalCustomerRead.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerReadRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[1] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("AgencyRead");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyReadRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyRead"), es.juniper.www.webservice._2007.JP_AgencyRead.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyReadRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[2] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("SupplierList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplierListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplierListRQ"), es.juniper.www.webservice._2007.JP_SupplierListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplierListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[3] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("GenericDataCatalogue");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GenericDataCatalogueRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericDataCatalogueRQ"), es.juniper.www.webservice._2007.JP_GenericDataCatalogueRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GenericDataCatalogueRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[4] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ZoneList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneListRQ"), es.juniper.www.webservice._2007.JP_ZoneListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[5] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CityList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CityListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CityListRQ"), es.juniper.www.webservice._2007.JP_CityListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CityListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[6] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("HotelCatalogueData");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCatalogueDataRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCatalogueDataRQ"), es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CatalogueDataRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[7] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("HotelList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelListRQ"), es.juniper.www.webservice._2007.JP_HotelListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[8] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("HotelPortfolio");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelPortfolioRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPortfolioRQ"), es.juniper.www.webservice._2007.JP_HotelPortfolioRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelPortfolioRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[9] = oper;

    }

    private static void _initOperationDesc2(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("RoomList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomListRQ"), es.juniper.www.webservice._2007.JP_RoomListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[10] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CruiseItinerary");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseItineraryRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItineraryRQ"), es.juniper.www.webservice._2007.JP_CruiseItineraryRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseItineraryRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[11] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CruiseShip");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseShipRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseShipRQ"), es.juniper.www.webservice._2007.JP_CruiseShipRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseShipRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[12] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CruiseDataList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseDataRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDataRQ"), es.juniper.www.webservice._2007.JP_CruiseDataRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseDataRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[13] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("PackageList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageListRQ"), es.juniper.www.webservice._2007.JP_PackageListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[14] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("PackageCalendarPrice");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPriceRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceRQ"), es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPriceRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[15] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("PackageSearcher");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSearcherRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageSearcherRQ"), es.juniper.www.webservice._2007.JP_PackageSearcherRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSearcherRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[16] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("RentacarLocationList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationListRQ"), es.juniper.www.webservice._2007.JP_RentacarLocationListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[17] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ServiceCatalogueData");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceCatalogueDataRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCatalogueDataRQ"), es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CatalogueDataRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[18] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ServicePortfolio");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServicePortfolioRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicePortfolioRQ"), es.juniper.www.webservice._2007.JP_ServicePortfolioRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServicePortfolioRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[19] = oper;

    }

    private static void _initOperationDesc3(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("TransferPortfolio");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferPortfolioRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferPortfolioRQ"), es.juniper.www.webservice._2007.JP_TransferPortfolioRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferPortfolioRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[20] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("VisaPortfolio");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaPortfolioRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaPortfolioRQ"), es.juniper.www.webservice._2007.JP_VisaPortfolioRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaPortfolioRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[21] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("TransferCatalogueData");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferCatalogueDataRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferCatalogueDataRQ"), es.juniper.www.webservice._2007.JP_TransferCatalogueDataRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CatalogueDataRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[22] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("VisaCatalogueData");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaCatalogueDataRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaCatalogueDataRQ"), es.juniper.www.webservice._2007.JP_VisaCatalogueDataRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CatalogueDataRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[23] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("MeetingPointList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointListRQ"), es.juniper.www.webservice._2007.JP_MeetingPointListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[24] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("GetZoneInfoList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneInfoRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfoRQ"), es.juniper.www.webservice._2007.JP_ZoneInfoRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneInfoRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[25] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("GetPermissionList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UserPermissionsRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_UserPermissionsRQ"), es.juniper.www.webservice._2007.JP_UserPermissionsRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_StaticDataRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UserPermissionsRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[26] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ServiceContent");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceContentRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentRQ"), es.juniper.www.webservice._2007.JP_ServiceContentRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ContentRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[27] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("TransferContent");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferContentRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentRQ"), es.juniper.www.webservice._2007.JP_TransferContentRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ContentRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[28] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("HotelContent");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelContentRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContentRQ"), es.juniper.www.webservice._2007.JP_HotelContentRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ContentRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[29] = oper;

    }

    private static void _initOperationDesc4(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("PackageContent");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageContentRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContentRQ"), es.juniper.www.webservice._2007.JP_PackageContentRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ContentRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[30] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("RentacarLocationContent");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationContentRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationContentRQ"), es.juniper.www.webservice._2007.JP_RentacarLocationContentRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ContentRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[31] = oper;

    }

    public StaticDataTransactionsStub() throws org.apache.axis.AxisFault {
         this(null);
    }

    public StaticDataTransactionsStub(java.net.URL endpointURL, javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
         this(service);
         super.cachedEndpoint = endpointURL;
    }

    public StaticDataTransactionsStub(javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
        if (service == null) {
            super.service = new org.apache.axis.client.Service();
        } else {
            super.service = service;
        }
        ((org.apache.axis.client.Service)super.service).setTypeMappingVersion("1.2");
        addBindings0();
        addBindings1();
        addBindings2();
        addBindings3();
        addBindings4();
    }

    private void addBindings0() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingRulesAdvancedOptions>ChangeFirstDaySupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_CommonPriceBreakdown>Type");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommonPriceBreakdownType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_ConceptBreakdown>Type");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ConceptBreakdownType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_OperationTime>Day");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OperationTimeDay.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Pax>Gender");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaxGender.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Price>Type");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_RentacarLocationDetail>LocationType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationDetailLocationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_ServiceContract>ApplicationType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContractApplicationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfInt");
            cachedSerQNames.add(qName);
            cls = int[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TtaCode");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_AlternateReceiptField");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AlternateReceiptField[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AlternateReceiptField");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UserField");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_AlternateReceiptType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AlternateReceiptType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AlternateReceiptType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AlternateReceiptType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Board");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Board[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Board");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Card");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Card[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Card");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Card");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CityComplex");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CityComplex[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CityComplex");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "City");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Comment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Comment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Comment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Comment");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CommonPriceBreakdown");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Tax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CommonPriceBreakdown1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Commission");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CommonPriceBreakdown2");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Discount");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ConceptBreakdown");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ConceptBreakdown[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ConceptBreakdown");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Concept");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ContentProvider");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ContentProvider[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentProvider");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentProvider");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseCabin");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCabin[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCabin");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Cabin");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCategory[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCategory");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Category");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseComponent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseComponent[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseComponent");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Component");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseData[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseData");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseData");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseExtendedRelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseExtendedRelPax[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseExtendedRelPax");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseFlight");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseFlight[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseFlight");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Flight");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseFlightRoute");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseFlightRoute[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseFlightRoute");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Route");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseItinerary[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItinerary");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseItinerary");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruisePromotion");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruisePromotion[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePromotion");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Promotion");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseSegment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSegment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSegment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Segment");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseStarDay");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseStarDay[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseStarDay");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StarDay");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseStation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseStation[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseStation");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Station");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSupplement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSupplement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CruiseSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSupplier[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplier");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSupplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CustomerIDElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerIDElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Account");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CustomerIDElement1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerIDElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReferredClient");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CustomerStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerStaticData[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerStaticData");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Customer");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Day");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Day[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Day");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Day");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Debug");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Debug[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Debug");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Debug");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Description");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Description[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Description");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Destination");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Destination[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Destination");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destination");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Email");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Email[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Email");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Email");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ErrorType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ErrorType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ErrorType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Error");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ExtendedHotelInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedHotelInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Fax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Fax[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Fax");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Feature");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Feature[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Feature");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Feature");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FinalCustomerStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerStaticData[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerStaticData");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomer");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_GenericCatalogueItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GenericCatalogueItem[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueItem");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CatalogueItem");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_GenericCatalogueItemContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GenericCatalogueItemContent[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueItemContent");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ItemContent");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCategory[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCategory");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCategory");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelContractType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelContractType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContractType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContractType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelPreference");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelPreference[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPreference");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Preference");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelRoom");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoom[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoom");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRoom");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelRoomCode");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomCode[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomCode");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Room");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelRoomContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomContract[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomContract");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contract");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelRoomContractDayAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomContractDayAvail[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomContractDayAvail");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Day");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelSimpleContent[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSimpleContent");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelSimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelSimpleInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSimpleInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Hour");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Hour[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Hour");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hour");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ImageLong");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ImageLong[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ImageLong");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_InternalSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InternalSupplier[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalServiceSupplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_InternalSupplier1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InternalSupplier[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalTransferSupplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_InternalSupplier2");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InternalSupplier[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalVisaSupplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ItemBreakdown");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ItemBreakdown[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemBreakdown");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Item");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_JPCodeSynonym");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_JPCodeSynonym[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_JPCodeSynonym");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPCodeSynonym");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Language");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Language[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Language");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Language");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_MeetingPoint");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPoint[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPoint");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPoint");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_MeetingPointsZone");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPointsZone[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointsZone");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointZone");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_MultimediaContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MultimediaContent[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MultimediaContent");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MultimediaContent");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_OfferSupplementType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OfferSupplementType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OfferSupplementType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OfferSupplementType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_OperationTime");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OperationTime[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OperationTime");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OperationTime");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Origin");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Origin[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Origin");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origin");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageCalendarPriceItems");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceItems");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPriceItems");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageDailyProductType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ProductType[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageDailyProductType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductTypes");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageDate[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageDate");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageItinerary[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageItinerary");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Itinerary");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackagesCodeList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackagesCodeList[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackagesCodeList");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Package");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageSearcherItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageSearcherItem[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageSearcherItem");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSearcherItem");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageZone");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageZone[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageZone");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageZone");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PaxSeat");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaxSeat[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaxSeat");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaxSeat");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PhoneNumber");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PhoneNumber[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PhoneNumber");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumber");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PointOfInterest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PointOfInterest[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PointOfInterest");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PointOfInterest");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Price");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Price[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PriceFrom");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceFrom[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceFrom");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ProductSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ProductSupplier[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductSupplier");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ProductType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ProductType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RelPax[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPax");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RelPaxDist[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarLocationSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationSimpleContent[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationSimpleContent");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocation");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarLocationSimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationSimpleInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationSimpleInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocation");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RoomCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RoomCategory[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomCategory");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomCategory");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RoomInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RoomInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPRoom");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceAdditionalElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceAdditionalElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAdditionalElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceSupplement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceBookingInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceBookingInfo");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceCategory[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCategory");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceCategory");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceContentOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContentOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContract[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContract");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contract");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceDate[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceDate");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

    }
    private void addBindings1() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceSimpleContent[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceSimpleContent");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Service");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Ship");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Ship[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ship");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ship");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_SpecialSupplementType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SpecialSupplementType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SpecialSupplementType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SpecialSupplementType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_TransferBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferBookingInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferBookingInfo");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_TransferContentOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferContentOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_TransferSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferSimpleContent[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferSimpleContent");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Transfer");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_UserPermission");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_UserPermission[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_UserPermission");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "UserPermissionsList");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Zone");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Zone[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ZoneInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneInfo");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString1");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString2");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fee");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ComponentsType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ComponentsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AddressType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AddressType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyGroup");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AgencyGroup.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AgencyStaticData[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyStaticData");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyData");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AgencyRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AgencyStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Agent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Agent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AlternateReceiptField");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AlternateReceiptField.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AlternateReceiptType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AlternateReceiptType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Attendant");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Attendant.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AvailStatus.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BaseAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BaseAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BaseElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BaseElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BillingDataAFIP");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BillingDataAFIP.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BillingType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BillingType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Board");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Board.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingCode");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingCode.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingListAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BreakdownPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BreakdownPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CancelAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelInformation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CancelInformation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Card");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Card.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_City");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_City.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CityComplex");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CityComplex.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CityListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CityListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Comment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Comment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommentType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommentType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Commissions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Commissions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommonPriceBreakdown.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdownReduced");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommonPriceBreakdownReduced.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ConceptBreakdown");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ConceptBreakdown.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContactInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ContactInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentProvider");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ContentProvider.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ContentRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Contents");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Contents.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Contract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Contract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContractType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ContractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Country");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Country.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CreditCardInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CreditCardType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseAdditionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseAdditionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCabin");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCabin.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCabinServices");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCabinServices.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCategory.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseChildServices");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseChildServices.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseComponent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseComponent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDataRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseDataRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDataRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseDataRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDeck");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseDeck.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDuration");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseDuration.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseExtendedRelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseExtendedRelPax.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseFlight");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseFlight.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseFlightRoute");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseFlightRoute.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItemStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseItemStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseItinerary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItineraryRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseItineraryRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItineraryRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseItineraryRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseOptionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseOptionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePriceInformation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruisePriceInformation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePromotion");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruisePromotion.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSegment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSegment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseServices");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseServices.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseShipRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseShipRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseShipRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseShipRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSportServices");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSportServices.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseStarDay");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseStarDay.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseStation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseStation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSupplement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSupplier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerChannels");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerCodeElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerCodeElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Channel");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerCodeElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerCodeElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings2() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerIDElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_DailyHotelContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_DailyHotelContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Day");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Day.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Debug");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Debug.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Departments");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CustomerIDElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CustomerIDElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Department");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Description");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Description.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Destination");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Destination.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Discount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Discount.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Document");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Document.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_DocumentType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_DocumentType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Email");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Email.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ErrorType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ErrorType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedHotelInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedHotelInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedRelPax.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPaxBag");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedRelPaxBag.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Fax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Fax.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Feature");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Feature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerAddressStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerAddressStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerContactStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerContactStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerRelatedAgency");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerRelatedAgency.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightInfoService");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightInfoService.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GenericCatalogueItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueItemContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GenericCatalogueItemContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GenericCatalogueType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericDataCatalogueRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GenericDataCatalogueRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericDataCatalogueRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GenericDataCatalogueRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GuideType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GuideType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HandlingFees");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HandlingFees.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Harbor");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Harbor.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Holder");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Holder.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCatalogueDataRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCategory.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckTime");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCheckTime.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelContentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContractType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelContractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelDailyContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelDailyContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelDataAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelDataAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInfoPortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInfoPortfolio.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventorySimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInventorySimpleInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelItemStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelItemStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelListRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelListRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelModifyAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelModifyAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelPortfolio.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPortfolioRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelPortfolioRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPreference");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelPreference.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRelPaxDist.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoom");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoom.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomCode");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomCode.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomContractDayAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomContractDayAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomSize");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomSize.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomSizeUnitType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRoomSizeUnitType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelService");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelService.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelSimpleContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelSimpleInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelTimeInformation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelTimeInformation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Hour");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Hour.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ImageLong");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ImageLong.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceRelPaxDist.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InternalSupplier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemBreakdown");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ItemBreakdown.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_JPCodeSynonym");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_JPCodeSynonym.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_LabelType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_LabelType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Language");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Language.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_LargeFamilyDiscount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_LargeFamilyDiscount.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Login");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Login.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Loyalty");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Loyalty.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingHotelPoint");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingHotelPoint.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingHotelsPointList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingHotelsPointList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPoint");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPoint.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPointInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPointList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointListRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPointListRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPointListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointsZone");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MeetingPointsZone.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings3() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ModifyAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ModifyAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MultimediaContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MultimediaContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ocuppancy");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Ocuppancy.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OfferSupplementType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OfferSupplementType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OperationSchedule");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OperationSchedule.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OperationTime");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OperationTime.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Origin");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Origin.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Overview");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Overview.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceItems");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceItem");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPriceItem");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceParameter");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCalendarPriceParameter.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageContentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContracts");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageContracts.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageDailyProductType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ProductType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageDate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageItinerary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageListRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageListRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackagesCodeList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackagesCodeList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageSearcherItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageSearcherItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageSearcherRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageSearcherRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageSearcherRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageSearcherRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageSearcherRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageSearcherRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageZone");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageZone.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Pax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Pax.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Paxes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Pax[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Pax");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Pax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaxSeat");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaxSeat.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PhoneNumber");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PhoneNumber.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PickUp");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PickUp.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PointOfInterest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PointOfInterest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Price.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceFrom");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceFrom.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceRange");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceRange.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ProductSupplier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ProductType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Rate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Rate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RateType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RateType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ReadAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ReadAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelatedServiceInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RelatedServiceInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RelPax.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RelPaxDist.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationContentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationContentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationDetail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationDetail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationListRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationListRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationSimpleContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationSimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationSimpleInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ResidentDiscount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ResidentDiscount.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RestrictedOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RestrictedOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RestrictedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RestrictedOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RestrictedOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RestrictedOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Room");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Room.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RoomCategory.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RoomInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RoomInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Room");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RoomListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomOccupancy");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RoomOccupancy.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RouteType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentItinerary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentShip");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentShip.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsItinerary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsShip");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsShip.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SegmentHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SegmentHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SegmentHotelType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SegmentHotelType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SendMailTo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SendMailTo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Service");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Service.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAdditionalElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceAdditionalElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAdditionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceAdditionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCatalogueDataRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCategory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceCategory.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContentInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContentOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceDate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceItemStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceItemStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicePortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceSimpleInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceSimpleInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Service");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicePortfolioRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServicePortfolioRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicesAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServicesAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicesBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServicesBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicesBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServicesBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicesCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServicesCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings4() {
            java.lang.Class cls;
            javax.xml.namespace.QName qName;
            javax.xml.namespace.QName qName2;
            java.lang.Class beansf = org.apache.axis.encoding.ser.BeanSerializerFactory.class;
            java.lang.Class beandf = org.apache.axis.encoding.ser.BeanDeserializerFactory.class;
            java.lang.Class enumsf = org.apache.axis.encoding.ser.EnumSerializerFactory.class;
            java.lang.Class enumdf = org.apache.axis.encoding.ser.EnumDeserializerFactory.class;
            java.lang.Class arraysf = org.apache.axis.encoding.ser.ArraySerializerFactory.class;
            java.lang.Class arraydf = org.apache.axis.encoding.ser.ArrayDeserializerFactory.class;
            java.lang.Class simplesf = org.apache.axis.encoding.ser.SimpleSerializerFactory.class;
            java.lang.Class simpledf = org.apache.axis.encoding.ser.SimpleDeserializerFactory.class;
            java.lang.Class simplelistsf = org.apache.axis.encoding.ser.SimpleListSerializerFactory.class;
            java.lang.Class simplelistdf = org.apache.axis.encoding.ser.SimpleListDeserializerFactory.class;
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceSimpleContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceSimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceSimpleInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceTaxes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceTaxes.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ship");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Ship.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShipInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ShipInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Shipping");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Shipping.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SpecialSupplementType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SpecialSupplementType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StateProv");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_StateProv.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StaticDataRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_StaticDataRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_StationInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_StationInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementsInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementInfo");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Supplier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplierListRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplierListRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplierListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplierListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Suppliers");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TicketElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TicketElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TotalFixAmounts");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TotalFixAmounts.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TrainInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TrainInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferByHotelElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferByHotelElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferCatalogueDataRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferCatalogueDataRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferContentInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferContentOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferContentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferDestination");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferDestination.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferItemStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferItemStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOrigin");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferOrigin.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferPortfolioRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferPortfolioRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferSimpleContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferSimpleContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferZones");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferZones.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_UserPermission");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_UserPermission.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_UserPermissionsRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_UserPermissionsRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaCatalogueDataRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaCatalogueDataRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaItemStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaItemStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaPortfolioRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaPortfolioRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Warnings");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Warnings.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_WarningType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Zone.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneIdName");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneIdName.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfoRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneInfoRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfoRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneInfoRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfoType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneInfoType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneListRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneListRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneNameByLanguage");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneNameByLanguage.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ZoneType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StationsType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.StationsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SuplementsType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.SuplementsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

    }

    protected org.apache.axis.client.Call createCall() throws java.rmi.RemoteException {
        try {
            org.apache.axis.client.Call _call = super._createCall();
            if (super.maintainSessionSet) {
                _call.setMaintainSession(super.maintainSession);
            }
            if (super.cachedUsername != null) {
                _call.setUsername(super.cachedUsername);
            }
            if (super.cachedPassword != null) {
                _call.setPassword(super.cachedPassword);
            }
            if (super.cachedEndpoint != null) {
                _call.setTargetEndpointAddress(super.cachedEndpoint);
            }
            if (super.cachedTimeout != null) {
                _call.setTimeout(super.cachedTimeout);
            }
            if (super.cachedPortName != null) {
                _call.setPortName(super.cachedPortName);
            }
            java.util.Enumeration keys = super.cachedProperties.keys();
            while (keys.hasMoreElements()) {
                java.lang.String key = (java.lang.String) keys.nextElement();
                _call.setProperty(key, super.cachedProperties.get(key));
            }
            // All the type mapping information is registered
            // when the first call is made.
            // The type mapping information is actually registered in
            // the TypeMappingRegistry of the service, which
            // is the reason why registration is only needed for the first call.
            synchronized (this) {
                if (firstCall()) {
                    // must set encoding style before registering serializers
                    _call.setEncodingStyle(null);
                    for (int i = 0; i < cachedSerFactories.size(); ++i) {
                        java.lang.Class cls = (java.lang.Class) cachedSerClasses.get(i);
                        javax.xml.namespace.QName qName =
                                (javax.xml.namespace.QName) cachedSerQNames.get(i);
                        java.lang.Object x = cachedSerFactories.get(i);
                        if (x instanceof Class) {
                            java.lang.Class sf = (java.lang.Class)
                                 cachedSerFactories.get(i);
                            java.lang.Class df = (java.lang.Class)
                                 cachedDeserFactories.get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                        else if (x instanceof javax.xml.rpc.encoding.SerializerFactory) {
                            org.apache.axis.encoding.SerializerFactory sf = (org.apache.axis.encoding.SerializerFactory)
                                 cachedSerFactories.get(i);
                            org.apache.axis.encoding.DeserializerFactory df = (org.apache.axis.encoding.DeserializerFactory)
                                 cachedDeserFactories.get(i);
                            _call.registerTypeMapping(cls, qName, sf, df, false);
                        }
                    }
                }
            }
            return _call;
        }
        catch (java.lang.Throwable _t) {
            throw new org.apache.axis.AxisFault("Failure trying to get the Call object", _t);
        }
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS customerRead(es.juniper.www.webservice._2007.JP_CustomerRead customerReadRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[0]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CustomerRead");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CustomerRead"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {customerReadRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS finalCustomerRead(es.juniper.www.webservice._2007.JP_FinalCustomerRead finalCustomerReadRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[1]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/FinalCustomerRead");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerRead"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {finalCustomerReadRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS agencyRead(es.juniper.www.webservice._2007.JP_AgencyRead agencyReadRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[2]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/AgencyRead");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyRead"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {agencyReadRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS supplierList(es.juniper.www.webservice._2007.JP_SupplierListRQ supplierListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[3]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/SupplierList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplierList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {supplierListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS genericDataCatalogue(es.juniper.www.webservice._2007.JP_GenericDataCatalogueRQ genericDataCatalogueRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[4]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/GenericDataCatalogue");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GenericDataCatalogue"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {genericDataCatalogueRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS zoneList(es.juniper.www.webservice._2007.JP_ZoneListRQ zoneListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[5]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ZoneList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZoneList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {zoneListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS cityList(es.juniper.www.webservice._2007.JP_CityListRQ cityListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[6]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CityList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CityList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cityListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS hotelCatalogueData(es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ hotelCatalogueDataRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[7]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/HotelCatalogueData");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCatalogueData"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {hotelCatalogueDataRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS hotelList(es.juniper.www.webservice._2007.JP_HotelListRQ hotelListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[8]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/HotelList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {hotelListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS hotelPortfolio(es.juniper.www.webservice._2007.JP_HotelPortfolioRQ hotelPortfolioRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[9]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/HotelPortfolio");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelPortfolio"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {hotelPortfolioRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS roomList(es.juniper.www.webservice._2007.JP_RoomListRQ roomListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[10]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/RoomList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {roomListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS cruiseItinerary(es.juniper.www.webservice._2007.JP_CruiseItineraryRQ cruiseItineraryRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[11]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CruiseItinerary");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseItinerary"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cruiseItineraryRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS cruiseShip(es.juniper.www.webservice._2007.JP_CruiseShipRQ cruiseShipRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[12]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CruiseShip");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseShip"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cruiseShipRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS cruiseDataList(es.juniper.www.webservice._2007.JP_CruiseDataRQ cruiseDataRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[13]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CruiseDataList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseDataList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cruiseDataRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS packageList(es.juniper.www.webservice._2007.JP_PackageListRQ packageListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[14]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/PackageList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {packageListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS packageCalendarPrice(es.juniper.www.webservice._2007.JP_PackageCalendarPriceRQ packageCalendarPriceRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[15]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/PackageCalendarPrice");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPrice"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {packageCalendarPriceRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS packageSearcher(es.juniper.www.webservice._2007.JP_PackageSearcherRQ packageSearcherRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[16]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/PackageSearcher");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSearcher"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {packageSearcherRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS rentacarLocationList(es.juniper.www.webservice._2007.JP_RentacarLocationListRQ rentacarLocationListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[17]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/RentacarLocationList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {rentacarLocationListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS serviceCatalogueData(es.juniper.www.webservice._2007.JP_ServiceCatalogueDataRQ serviceCatalogueDataRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[18]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ServiceCatalogueData");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceCatalogueData"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {serviceCatalogueDataRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS servicePortfolio(es.juniper.www.webservice._2007.JP_ServicePortfolioRQ servicePortfolioRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[19]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ServicePortfolio");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServicePortfolio"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {servicePortfolioRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS transferPortfolio(es.juniper.www.webservice._2007.JP_TransferPortfolioRQ transferPortfolioRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[20]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/TransferPortfolio");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferPortfolio"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {transferPortfolioRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS visaPortfolio(es.juniper.www.webservice._2007.JP_VisaPortfolioRQ visaPortfolioRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[21]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/VisaPortfolio");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaPortfolio"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {visaPortfolioRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS transferCatalogueData(es.juniper.www.webservice._2007.JP_TransferCatalogueDataRQ transferCatalogueDataRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[22]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/TransferCatalogueData");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferCatalogueData"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {transferCatalogueDataRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS visaCatalogueData(es.juniper.www.webservice._2007.JP_VisaCatalogueDataRQ visaCatalogueDataRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[23]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/VisaCatalogueData");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaCatalogueData"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {visaCatalogueDataRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS meetingPointList(es.juniper.www.webservice._2007.JP_MeetingPointListRQ meetingPointListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[24]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/MeetingPointList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {meetingPointListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS getZoneInfoList(es.juniper.www.webservice._2007.JP_ZoneInfoRQ zoneInfoRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[25]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/GetZoneInfoList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GetZoneInfoList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {zoneInfoRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_StaticDataRS getPermissionList(es.juniper.www.webservice._2007.JP_UserPermissionsRQ userPermissionsRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[26]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/GetPermissionList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GetPermissionList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {userPermissionsRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_StaticDataRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_StaticDataRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ContentRS serviceContent(es.juniper.www.webservice._2007.JP_ServiceContentRQ serviceContentRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[27]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ServiceContent");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceContent"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {serviceContentRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ContentRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ContentRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ContentRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ContentRS transferContent(es.juniper.www.webservice._2007.JP_TransferContentRQ transferContentRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[28]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/TransferContent");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferContent"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {transferContentRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ContentRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ContentRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ContentRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ContentRS hotelContent(es.juniper.www.webservice._2007.JP_HotelContentRQ hotelContentRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[29]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/HotelContent");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelContent"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {hotelContentRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ContentRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ContentRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ContentRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ContentRS packageContent(es.juniper.www.webservice._2007.JP_PackageContentRQ packageContentRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[30]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/PackageContent");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageContent"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {packageContentRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ContentRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ContentRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ContentRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ContentRS rentacarLocationContent(es.juniper.www.webservice._2007.JP_RentacarLocationContentRQ rentacarLocationContentRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[31]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/RentacarLocationContent");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationContent"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {rentacarLocationContentRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ContentRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ContentRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ContentRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

}
