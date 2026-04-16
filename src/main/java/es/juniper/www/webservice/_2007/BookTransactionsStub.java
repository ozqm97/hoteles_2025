/**
 * BookTransactionsStub.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class BookTransactionsStub extends org.apache.axis.client.Stub implements es.juniper.www.webservice._2007.BookTransactions {
    private java.util.Vector cachedSerClasses = new java.util.Vector();
    private java.util.Vector cachedSerQNames = new java.util.Vector();
    private java.util.Vector cachedSerFactories = new java.util.Vector();
    private java.util.Vector cachedDeserFactories = new java.util.Vector();

    static org.apache.axis.description.OperationDesc [] _operations;

    static {
        _operations = new org.apache.axis.description.OperationDesc[21];
        _initOperationDesc1();
        _initOperationDesc2();
        _initOperationDesc3();
    }

    private static void _initOperationDesc1(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CheckPaymentRequiredField");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentRequiredFieldsRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRequiredFieldsRQ"), es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRequiredFieldsRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentRequiredFieldsRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[0] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CheckPayment");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRQ"), es.juniper.www.webservice._2007.JP_CheckPaymentRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_CheckPaymentRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[1] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("PaymentBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentRQ"), es.juniper.www.webservice._2007.JP_PaymentRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_PaymentRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[2] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ShoppingBasketRead");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasketReadRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketRead"), es.juniper.www.webservice._2007.JP_ShoppingBasketRead.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketResult"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ShoppingBasketResult.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasketReadRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[3] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ShoppingBasketSave");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasketSaveRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketSave"), es.juniper.www.webservice._2007.JP_ShoppingBasketSave.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketResult"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ShoppingBasketResult.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasketSaveRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[4] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("HotelBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBooking"), es.juniper.www.webservice._2007.JP_HotelBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[5] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("RentacarBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBooking"), es.juniper.www.webservice._2007.JP_RentacarBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[6] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("InsuranceBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBooking"), es.juniper.www.webservice._2007.JP_InsuranceBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[7] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("PackageBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBooking"), es.juniper.www.webservice._2007.JP_PackageBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[8] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("FlightBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBooking"), es.juniper.www.webservice._2007.JP_FlightBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[9] = oper;

    }

    private static void _initOperationDesc2(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CruiseBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBooking"), es.juniper.www.webservice._2007.JP_CruiseBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[10] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ServiceBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBooking"), es.juniper.www.webservice._2007.JP_ServiceBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[11] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("TransferBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBooking"), es.juniper.www.webservice._2007.JP_TransferBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[12] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("VisaBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaBookingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBooking"), es.juniper.www.webservice._2007.JP_VisaBooking.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[13] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("FlightTicketing");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightTicketingRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketingRQ"), es.juniper.www.webservice._2007.JP_FlightTicketingRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_FlightTicketingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightTicketingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[14] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("CancelBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancelRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelRQ"), es.juniper.www.webservice._2007.JP_CancelRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[15] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("ReadBooking");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReadRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ReadRQ"), es.juniper.www.webservice._2007.JP_ReadRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[16] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("BookingList");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingListRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingListRQ"), es.juniper.www.webservice._2007.JP_BookingListRQ.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingListRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingListRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingListRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[17] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("FinalCustomerSave");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerSaveRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerSave"), es.juniper.www.webservice._2007.JP_FinalCustomerSave.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerSaveResult"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerSaveRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[18] = oper;

        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("HotelModify");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelModifyRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelModify"), es.juniper.www.webservice._2007.JP_HotelModify.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ModifyRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_ModifyRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ModifyRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[19] = oper;

    }

    private static void _initOperationDesc3(){
        org.apache.axis.description.OperationDesc oper;
        org.apache.axis.description.ParameterDesc param;
        oper = new org.apache.axis.description.OperationDesc();
        oper.setName("HotelConfirmModify");
        param = new org.apache.axis.description.ParameterDesc(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelConfirmModifyRQ"), org.apache.axis.description.ParameterDesc.IN, new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelConfirmModify"), es.juniper.www.webservice._2007.JP_HotelConfirmModify.class, false, false);
        param.setOmittable(true);
        oper.addParameter(param);
        oper.setReturnType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS"));
        oper.setReturnClass(es.juniper.www.webservice._2007.JP_BookingRS.class);
        oper.setReturnQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ConfirmModifyRS"));
        oper.setStyle(org.apache.axis.constants.Style.WRAPPED);
        oper.setUse(org.apache.axis.constants.Use.LITERAL);
        _operations[20] = oper;

    }

    public BookTransactionsStub() throws org.apache.axis.AxisFault {
         this(null);
    }

    public BookTransactionsStub(java.net.URL endpointURL, javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
         this(service);
         super.cachedEndpoint = endpointURL;
    }

    public BookTransactionsStub(javax.xml.rpc.Service service) throws org.apache.axis.AxisFault {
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
        addBindings5();
        addBindings6();
        addBindings7();
        addBindings8();
        addBindings9();
        addBindings10();
        addBindings11();
        addBindings12();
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">AgencyRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.AgencyRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">AgencyReadResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.AgencyReadResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ArrayOfJP_BookingListRSReservation>Reservation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ArrayOfJP_BookingListRSReservationReservation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ArrayOfJPSOAP_HotelInventorySpecialNotesNote>Note");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MultiLanguageText[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MultiLanguageText");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Text");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">BookingList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.BookingList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">BookingListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.BookingListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CancelBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CancelBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CancelBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CancelBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CheckPayment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CheckPayment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CheckPaymentRequiredField");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CheckPaymentRequiredField.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CheckPaymentRequiredFieldResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CheckPaymentRequiredFieldResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CheckPaymentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CheckPaymentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CityList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CityList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CityListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CityListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseDataList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseDataList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseDataListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseDataListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseItinerary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseItineraryResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseItineraryResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruisePreAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruisePreAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruisePreAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruisePreAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseShip");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseShip.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseShipResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CruiseShipResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CustomerRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CustomerRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CustomerReadResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.CustomerReadResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FinalCustomerRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FinalCustomerRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FinalCustomerReadResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FinalCustomerReadResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FinalCustomerSave");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FinalCustomerSave.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FinalCustomerSaveResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FinalCustomerSaveResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightTicketing");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightTicketing.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightTicketingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.FlightTicketingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">GenericDataCatalogue");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.GenericDataCatalogue.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">GenericDataCatalogueResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.GenericDataCatalogueResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">GetPermissionList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.GetPermissionList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">GetPermissionListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.GetPermissionListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">GetZoneInfoList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.GetZoneInfoList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">GetZoneInfoListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.GetZoneInfoListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelAllotment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelAllotment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelAllotmentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelAllotmentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelAvailCalendar");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelAvailCalendar.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelAvailCalendarResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelAvailCalendarResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelCatalogueData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelCatalogueData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelCatalogueDataResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelCatalogueDataResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelConfirmModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelConfirmModify.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelConfirmModifyResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelConfirmModifyResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelContentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelContentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelFutureRates");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelFutureRates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelFutureRatesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelFutureRatesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelListInventory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelListInventory.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelListInventoryResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelListInventoryResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelModify.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelModifyResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelModifyResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelPortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelPortfolio.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelPortfolioResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelPortfolioResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelRates");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelRates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelRatesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelRatesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelSpecifications");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelSpecifications.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelSpecificationsResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.HotelSpecificationsResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.InsuranceCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_AdditionalPoliciesGroup>Type");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalPoliciesGroupType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_AdditionalPolicy>PassengerType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalPolicyPassengerType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_AdditionalPolicy>PolicyType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalPolicyPolicyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>BookingDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListRequestBookingDate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>CancellationBookingDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListRequestCancellationBookingDate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>ModificationBookingDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListRequestModificationBookingDate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingListRequest>StartingBookingDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListRequestStartingBookingDate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingRulesAdvancedOptions>ChangeFirstDaySupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_CancellationPolicyRules>Type");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CancellationPolicyRulesType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_InfoDescription>Type");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InfoDescriptionType.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Payment>Action");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaymentAction.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Rule>ApplicationTypeNights");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RuleApplicationTypeNights.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Rule>Type");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RuleType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_SearchSegmentsHotels>PaymentType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsHotelsPaymentType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_ServiceContract>ApplicationType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceContractApplicationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">MeetingPointList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.MeetingPointList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">MeetingPointListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.MeetingPointListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageCalendarPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageCalendarPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageCalendarPriceResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageCalendarPriceResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageChangeProduct");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageChangeProduct.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageChangeProductResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageChangeProductResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageContentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageContentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageSearcher");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageSearcher.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PackageSearcherResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PackageSearcherResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PaymentBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PaymentBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">PaymentBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.PaymentBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ReadBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ReadBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ReadBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ReadBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarLocationContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarLocationContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarLocationContentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarLocationContentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarLocationList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarLocationList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RentacarLocationListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RentacarLocationListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RoomList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RoomList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">RoomListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.RoomListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceCatalogueData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceCatalogueData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceCatalogueDataResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceCatalogueDataResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServiceContentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServiceContentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServicePortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServicePortfolio.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ServicePortfolioResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ServicePortfolioResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ShoppingBasketRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ShoppingBasketRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ShoppingBasketReadResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ShoppingBasketReadResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ShoppingBasketSave");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ShoppingBasketSave.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ShoppingBasketSaveResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ShoppingBasketSaveResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">SupplierList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.SupplierList.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">SupplierListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.SupplierListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferAvailByHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferAvailByHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferAvailByHotelResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferAvailByHotelResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferCatalogueData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferCatalogueData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferCatalogueDataResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferCatalogueDataResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferContent");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferContent.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferContentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferContentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferPortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferPortfolio.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">TransferPortfolioResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.TransferPortfolioResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaBookingResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaBookingResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaBookingRulesResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaBookingRulesResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaCatalogueData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaCatalogueData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaCatalogueDataResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaCatalogueDataResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaCheckAvailResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaCheckAvailResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaPortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaPortfolio.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">VisaPortfolioResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.VisaPortfolioResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ZoneList");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ZoneList.class;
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ZoneListResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ZoneListResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfArrayOfJP_FlightTicketInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightTicketInfo[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightTicketInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Reservation");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfArrayOfJPSOAP_HotelRatePlanSpecialNoteText");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSpecialNoteText[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelRatePlanSpecialNoteText");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Note");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfInt");
            cachedSerQNames.add(qName);
            cls = int[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TtaCode");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfInt1");
            cachedSerQNames.add(qName);
            cls = int[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Day");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_AdditionalFeature");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalFeature[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalFeature");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalFeature");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_AdditionalPoliciesGroup");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalPolicy[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalPoliciesGroup");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalPoliciesGroup");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_AgencyData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AgencyData[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyData");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyData");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Airline");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Airline[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Airline");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Airline");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Bag");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Bag[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Bag");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Bag");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_BookingListRSReservation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ArrayOfJP_BookingListRSReservationReservation[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ArrayOfJP_BookingListRSReservation>Reservation");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Reservation");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CancellationPolicyRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CancellationPolicyRules[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Car");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Car[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Car");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rentacar");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CarFee");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CarFee[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CarFee");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CarFee");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CarSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CarSupplement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CarSupplement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CarSupplement");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Compartment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Compartment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Compartment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Compartment");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Coverage");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Coverage[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Coverage");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Coverage");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CreditCard");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CreditCard[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCard");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCard");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_CreditCardFee");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CreditCardFee[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardFee");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCardFee");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_DailyHotelContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_DailyHotelContract[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_DailyHotelContract");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DailyContract");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Equipment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Equipment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Equipment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Equipment");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ExtendedRelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedRelPax[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPax");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ExtendedRelPaxBag");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedRelPaxBag[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPaxBag");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ExtendedRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedRelPaxDist[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPaxDist");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ExternalTransactionID");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExternalTransactionID[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExternalTransactionID");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalTransactionID");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FareGroup");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroup[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroup");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroup");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FareGroupPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Price[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupPrice");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FareGroupPriceApplication");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroupPriceApplication[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupPriceApplication");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupPriceApplication");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FareGroupService");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroupService[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupService");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupService");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FareGroupType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroupType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupType");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Flight");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Flight[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Flight");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Flight");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightElement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightLocator");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightLocator[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightLocator");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Reservation");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightRate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightRate[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRate");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightRate");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightRule");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightRule[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRule");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rule");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightSegment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightSegment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSegment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Segment");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightSupplement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSupplement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightSupplement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightSupplier[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSupplier");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightSupplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_FlightTicketInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightTicketInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Flight");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelAdditionalElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAdditionalElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelSupplement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelAdditionalElement1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAdditionalElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOffer");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelDailyContracts");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelDailyContract[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelDailyContracts");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DailyContracts");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelElement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelInventoryCode");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInventoryCode[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventoryCode");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCode");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelInventorySimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInventorySimpleInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventorySimpleInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelOptionBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionBookingRules[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionBookingRules");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelOptionCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionCheckAvail[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionCheckAvail");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelOptionModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionModify[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionModify");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOption");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRelPaxDist[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRelPaxDist");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_HotelResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelResult[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResult");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelResult");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_InfoDescription");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InfoDescription[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InfoDescription");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_InsuranceElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceElement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_InsuranceRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceRelPaxDist[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceRelPaxDist");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ItemHotelRoom");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ItemHotelRoom[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemHotelRoom");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRoom");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageAdditionalElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageAdditionalElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageSupplement");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageHotel[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageHotel");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageInfoAFIPAmount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInfoAFIPAmount");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AFIPAmount");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageInsurance");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageInsurance[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInsurance");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Insurance");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PackageStay");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageStay[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageStay");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Stay");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_PropertyType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PropertyType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PropertyType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PropertyType");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarBookingRulesOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookingRulesOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarCheckAvailOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarCheckAvailOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarContract[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarContract");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarContract");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarElement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarLocation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocation[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocation");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocation");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarLocationDetail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocationDetail[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationDetail");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationDetail");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RentacarSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarSupplier[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarSupplier");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarSupplier");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RequiredField");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequiredField[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequiredField");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Field");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RequiredFieldValue");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequiredFieldValue[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequiredFieldValue");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Value");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Reservation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Reservation[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Reservation");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Reservation");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_RouteDispo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RouteDispo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteDispo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Route");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Rule");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Rule[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Rule");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rule");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Seat");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Seat[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Seat");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Seat");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_SeatEquipment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SeatEquipment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatEquipment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SeatEquipment");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_SeatGroup");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SeatGroup[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatGroup");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SeatGroup");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceElement");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_ServiceProduct");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceProduct[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceProduct");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Service");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_SupplementHotelType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementHotelType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementHotelType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_SupplementRelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementRelPax[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementRelPax");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementRelPax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_SupplementRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementRelPaxDist[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementRelPaxDist");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementRelPaxDist");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_TechnicalStop");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TechnicalStop[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TechnicalStop");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TechnicalStop");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Tour");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Tour[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Tour");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Package");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_Transfer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Transfer[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Transfer");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Transfer");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_TransferElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferElement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_TransferOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOption");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_VisaElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaElement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaElement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaElement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_VisaOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaOption[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaOption");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaOption");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_WarningDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_WarningDate[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDate");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJP_WarningDistribution");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_WarningDistribution[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDistribution");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Distribution");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Allotment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Allotment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Allotment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Allotment");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_ContactNumber");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ContactNumber[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContactNumber");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumber");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_ContactNumber1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ContactNumber[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContactNumber");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_DateIntervals");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_DateIntervals[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Discount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Discount[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Discount");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditional");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Discount1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Discount[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Discount");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildA");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Discount2");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Discount[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Discount");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildB");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Email");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Email[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Email");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Email");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelAvailAllotment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailAllotment[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailAllotment");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Allotment");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelAvailStopSale");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailStopSale[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailStopSale");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StopSale");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelInventoryDescription");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryDescription[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryDescription");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelInventoryRoomType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryRoomType[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryRoomType");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelInventorySpecialNotesNote");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MultiLanguageText[][].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ArrayOfJPSOAP_HotelInventorySpecialNotesNote>Note");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Note");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_hotelRatePlanCancellationPolicy");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicy[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicy");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_hotelRatePlanCancellationPolicyRule");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicyRule[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicyRule");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rule");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelRatePlanOffer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOffer[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanOffer");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Offer");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_hotelRatePlanRate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanRate[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanRate");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rate");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelRatePlanRestriction");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRestriction[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanRestriction");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Restriction");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelRatePlanSpecialNoteText");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSpecialNoteText[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanSpecialNoteText");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Text");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_HotelRatePlanSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSupplement[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanSupplement");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_hotelRatePlanTax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanTax[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanTax");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Tax");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_IdName");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IdName[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdName");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DirectPaymentCardType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_IdTypeIntName");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IdTypeIntName[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdTypeIntName");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Image");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Image[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Image");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_IntCodeAttr");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementCategory");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_IntCodeAttr1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplement");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_IntCodeAttr2");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomType");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_IntCodeAttr3");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_IntCodeAttr4");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Offer");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Occupancy");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Occupancy[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Occupancy");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Occupancy");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Order");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Order[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Order");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditional");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_Order1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Order[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Order");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildA");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_OrderedPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditional");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_OrderedPrice1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenA");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_OrderedPrice2");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenB");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_OrderedTypedPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditional");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_OrderedTypedPrice1");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildA");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_OrderedTypedPrice2");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildB");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_OrderedTypedPrice3");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Infant");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_PickUpPoint");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_PickUpPoint[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PickUpPoint");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PickUpPoint");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfJPSOAP_RatePrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_RatePrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RatePrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RatePrice");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Item");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString10");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Code");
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString3");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString4");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Situation");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString5");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString6");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCode");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString7");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCode");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString8");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PromoCode");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ArrayOfString9");
            cachedSerQNames.add(qName);
            cls = java.lang.String[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DestinationZone");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ComponentsType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.ComponentsType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalFeature");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalFeature.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalPoliciesGroup");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalPolicy[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalPolicy");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalPolicy");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalPolicy");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AdditionalPolicy.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AddressType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AddressType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AgencyData.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Airline");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Airline.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailResponseRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AvailResponseRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_AvailStatus.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Bag");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Bag.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BaggageType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BaggageType.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BaseItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BaseItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BaseModifyElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BaseModifyElement.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingListRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingListRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingListRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingListRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingRulesRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BookingRulesRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BreakdownPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_BreakdownPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CabinType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CabinType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CancellationPolicyRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CancelRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CancelRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Car");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Car.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Card");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Card.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CarFee");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CarFee.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CarSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CarSupplement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckAvailResults");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckAvailResults.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckAvailRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckAvailRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRequiredFieldsResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRequiredFieldsRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRequiredFieldsRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentResponse");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckPaymentResponse.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings5() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckPaymentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CheckPaymentRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CheckPaymentRS.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommissionType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CommissionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Compartment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Compartment.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Coverage");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Coverage.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCard");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CreditCard.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardFee");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CreditCardFee.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseAvail.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseBookingRulesRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseCheckAvailResult.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseItem.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePreAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruisePreAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePreRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruisePreRequest.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseRequest.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseResultsBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseResultsBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisesBookingRulesRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruisesBookingRulesRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSearch");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_CruiseSearch.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_EmergencyContact");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_EmergencyContact.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Equipment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Equipment.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedRelPaxDist.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings6() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExternalInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExternalInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExternalTransactionID");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExternalTransactionID.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroup");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroup.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Price[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupPriceApplication");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroupPriceApplication.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupService");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroupService.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FareGroupType.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerContactAddressData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerContactAddressData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerContactData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerContactData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerContactStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerContactStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerData.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerSave");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerSave.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerSaveResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FinalCustomerStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FirstDayCostCancellation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FirstDayCostCancellation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Flight");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Flight.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightAssignSeats");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightAssignSeats.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBooking.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBookingRulesRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightBookingRulesRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightCheckAvailResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightCheckAvailRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightCheckAvailRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightDiscount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightDiscount.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightLocator");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightLocator.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightOptionRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightOptionRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightPriceInformation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightPriceInformation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightRate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRule");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightRule.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSegment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightSegment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightSupplement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightSupplier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightTicketInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketingRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightTicketingRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightTicketingRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FlightTicketingRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FreeNights");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FreeNights.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FutureRatesResultInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_FutureRatesResultInfo.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GroupDetail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GroupDetail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GroupFee");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_GroupFee.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAdditionalElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAdditionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAllotmentRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAllotmentRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAllotmentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAllotmentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAllotmentRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailContract");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contract");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAvailCalendar");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelAvailCalendar.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelBooking.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingRuleRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelBookingRuleRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingRulesRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelBookingRulesRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCalendarResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCalendarResult.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelChain");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelChain.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCheckAvailResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckTime");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelCheckTime.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelConfirmElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelConfirmElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelConfirmModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelConfirmModify.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelDailyContracts");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelDailyContract[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelDailyContract");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DailyContract");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelFutureRates");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelFutureRates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelFutureRatesResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelFutureRatesResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings7() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelFutureRatesResults");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelFutureRatesResults.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInfoPortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInfoPortfolio.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventoryCode");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInventoryCode.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventorySimpleInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelInventorySimpleInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelItemStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelItemStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelListInventoryRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelListInventoryRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelListInventoryRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelListInventoryRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelModify.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelModifyAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelModifyAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionModify.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelOptionRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPortfolio");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ExtendedHotelInfo[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedHotelInfo");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRatesRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRatesRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRatesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRatesRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRatesRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanContract");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contract");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRelPaxDist.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResultModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelResultModify.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResultsBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelResultsBookingRules.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSpecificationsRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelSpecificationsRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSpecificationsRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_HotelSpecificationsRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InfoDescription");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InfoDescription.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InfoExtra");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InfoExtra.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBookingAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBookingAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBookingRulesRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBookingRulesRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceBookingRulesRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceCheckAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceCheckAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceCheckAvailResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceOptionRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceOptionRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsurancePriceInformation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsurancePriceInformation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceRelPaxDist.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InsuranceResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InternalSupplier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Inventory");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Inventory.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InventoryRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_InventoryRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemBreakdown");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ItemBreakdown.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemHotelInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ItemHotelInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemHotelRoom");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ItemHotelRoom.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Items");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Items.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemStatus");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ItemStatus.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ModificationInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ModificationInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ModifyAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ModifyAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ModifyResults");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ModifyResults.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ModifyRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ModifyRS.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MultiLanguageText");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_MultiLanguageText.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalDescriptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OptionalDescriptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OptionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings8() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalFares");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OptionalFares.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalFaresDescriptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_OptionalFaresDescriptions.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageAdditionalElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAdditionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageAdditionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAvailabilityRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageAvailabilityRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBooking.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingRuleRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBookingRuleRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingRulesAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBookingRulesAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageBookingRulesRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageChangeProductRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageChangeProductRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageChangeProductRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageChangeProductRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCheckAvailRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageCheckAvailRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInfoAFIPAmount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageInfoAFIPAmount.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageInsurance");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageInsurance.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageItem.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageOptionChangeProduct");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageOptionChangeProduct.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageOptionRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageOptionRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageResult.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageStay");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PackageStay.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Payment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Payment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaymentInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaymentPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaymentRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentReservation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaymentReservation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaymentRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentRS");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PaymentRS.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationPackage");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceInformationPackage.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationService");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceInformationService.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationTransfer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceInformationTransfer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationVisa");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PriceInformationVisa.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PropertyType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_PropertyType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ReadRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ReadRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ReadRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ReadRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Refund");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Refund.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxesDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RelPaxDist[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarAdditionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarAdditionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBooking.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookingRulesOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookingRulesRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookingRulesRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookLocationDetails");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarBookLocationDetails.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailAdvancedOptions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarCheckAvailAdvancedOptions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarCheckAvailOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarCheckAvailResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings9() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarCheckAvailRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarLocation.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarOptionalElements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarOptionalElements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarPriceInformation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarPriceInformation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRequestBookingRulesOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarRequestBookingRulesOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRequestCheckAvailOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarRequestCheckAvailOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarResultsBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarRulesResult[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRulesResult");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarResultsBookingRules");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRulesResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarRulesResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarSaleContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarSaleContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarSupplier");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentacarSupplier.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentcarRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RentcarRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Request");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Request.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequestFutureRatesAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequestFutureRatesAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequestHotelsAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequestHotelsAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequestInsurancesAvail");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequestInsurancesAvail.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequiredField");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequiredField.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequiredFieldType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequiredFieldType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequiredFieldValue");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RequiredFieldValue.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Reservation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Reservation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ReservationLocationModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ReservationLocationModify.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ResidentDiscount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ResidentDiscount.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ResStatus");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ResStatus.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Results");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Results.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Route");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Route.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteDispo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RouteDispo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Routes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Route[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Route");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Route");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_RouteType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Rule");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Rule.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchPreSegmentCruise");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchPreSegmentCruise.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchPreSegmentsCruise");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchPreSegmentsCruise.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentBase");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentBase.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentCruise");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentCruise.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentFlight");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentFlight.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentHotels");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentHotels.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentHotelsModify");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentHotelsModify.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentInsurance");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentInsurance.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentItinerary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentPackages");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentPackages.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentRentacar");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentRentacar.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentRentacarRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentRentacarRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsCruise");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsCruise.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentServices");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentServices.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsFlight");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsFlight.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentShip");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentShip.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsHotelFutureRates");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsHotelFutureRates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsHotels");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsHotels.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsInsurance");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsInsurance.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsItinerary");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsItinerary.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsPackages");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsPackages.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsRentacar");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsRentacar.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsRentacarRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsRentacarRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsServices");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsServices.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsShip");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsShip.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsTransfers");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsTransfers.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsTransfersByHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsTransfersByHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsVisa");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentsVisa.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentTransfers");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentTransfers.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentTransfersByHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentTransfersByHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentVisa");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SearchSegmentVisa.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Seat");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Seat.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatEquipment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SeatEquipment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatGroup");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SeatGroup.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatingMap");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SeatingMap.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceAvailabilityRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceAvailabilityRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingRuleRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceBookingRuleRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceBookingRulesRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceCheckAvailResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings10() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCheckAvailRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceCheckAvailRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceItem.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceOptionRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceOptionRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceProduct");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceProduct.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceRuleOptionRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ServiceRuleOptionRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasket");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ShoppingBasket.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketItems");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ShoppingBasketItems.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketRead");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ShoppingBasketRead.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ShoppingBasketResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ShoppingBasketSave");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_ShoppingBasketSave.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementApplicationType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementApplicationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementHotelType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementHotelType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementRelPax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementRelPax.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementRelPaxDist");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementRelPaxDist.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_SupplementType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TechnicalStop");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TechnicalStop.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TicketCommission");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TicketCommission.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Tour");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Tour.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TrainInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TrainInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Transfer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Transfer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferAvailabilityRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferAvailabilityRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferAvailabilityRQByHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferAvailabilityRQByHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingRuleRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferBookingRuleRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferBookingRulesRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferCheckAvailResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferCheckAvailRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferCheckAvailRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferItem.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOptionRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferOptionRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferRequestByHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferRequestByHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferRuleOptionRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_TransferRuleOptionRQ.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VirtualCreditCardInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VirtualCreditCardInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaAvailabilityRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaAvailabilityRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBooking");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaBooking.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaBookingInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingRuleRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaBookingRuleRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaBookingRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingRulesRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaBookingRulesRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings11() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaCatalogueDataRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaCatalogueDataRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaCheckAvailRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaCheckAvailRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaCheckAvailResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaCheckAvailResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaCheckAvailRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaCheckAvailRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaElement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaElement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaItem");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaItem.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaItemStaticData");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaItemStaticData.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaOption");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaOption.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaOptionRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaOptionRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaPortfolioRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaPortfolioRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaRequest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaRequest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaRequiredFields");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaRequiredFields.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaResult");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaResult.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaRuleOptionRQ");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_VisaRuleOptionRQ.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_WarningDate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDetails");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_WarningDetails.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDistribution");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_WarningDistribution.class;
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

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Ages");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Ages.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Allotment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Allotment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRuleQuotation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ApplicationRuleQuotation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ApplicationRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRulesOffers");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesOffers.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRulesSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesSupplement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationTypeOffer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ApplicationTypeOffer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_BaseSupleOfferRest");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_BaseSupleOfferRest.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_BookingInAdvance");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_BookingInAdvance.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CalculationBySeason");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CancellationPolicyRuleQuotationType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleQuotationType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CancellationPolicyRuleTypes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleTypes.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContactNumber");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ContactNumber.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Contract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Contract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractRestrictionApplication");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ContractRestrictionApplication.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractRestrictions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ContractRestrictions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ContractType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CountryOfResidence");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JP_Country[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Country");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Country");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_DateIntervals.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroups");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_DateIntervals[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsCheckInDates");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsStayDates");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Discount");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Discount.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Email");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Email.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_FreeNightsOfferQuotation");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_FreeNightsOfferQuotation.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailAllotment");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailAllotment.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailRelease");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailRelease.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailReleases");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailRelease[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailRelease");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Release");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailStopSale");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelAvailStopSale.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryAddress");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryAddress.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryContactInfo");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryContactInfo.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryContactNumberType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryContactNumberType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryDescription");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryDescription.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryDescriptionType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryDescriptionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryHotel");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryHotel.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryRoomType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelInventoryRoomType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanBoardUpgradeOffer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanBoardUpgradeOffer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicy");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicy.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicyRule");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicyRule.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanContract");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanFreeNightsOffer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreeNightsOffer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanFreePaxesOffer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanFreePaxesOffer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanOffer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOffer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanOfferPaymentConditions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanOfferPaymentConditions.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanRate");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanRate.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanRestriction");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRestriction.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanRoomUpgradeOffer");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanRoomUpgradeOffer.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanSpecialNoteText");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSpecialNoteText.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanSupplement");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanSupplement.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanTax");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanTax.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdName");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IdName.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdTypeIntName");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IdTypeIntName.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdTypeName");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IdTypeName.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Image");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Image.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(org.apache.axis.encoding.ser.BaseSerializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleSerializerFactory.class, cls, qName));
            cachedDeserFactories.add(org.apache.axis.encoding.ser.BaseDeserializerFactory.createFactory(org.apache.axis.encoding.ser.SimpleDeserializerFactory.class, cls, qName));

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_LengthOfStay");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_LengthOfStay.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Occupancies");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Occupancy[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Occupancy");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Occupancy");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OccupanciesRules");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OccupanciesRules.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Occupancy");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Occupancy.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OfferType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OfferType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Order");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Order.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PickUpPoint");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_PickUpPoint.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Price");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_Price.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PricePerTypes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_PricePerTypes.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PriceTyped");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_PriceTyped.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PriceTypes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_PriceTypes.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RateDiscounts");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_RateDiscounts.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

    }
    private void addBindings12() {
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
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RatePrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_RatePrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ReleaseTypes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_ReleaseTypes.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RequiredOptionalSupplements");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_RequiredOptionalSupplements.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RestrictionType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_RestrictionType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_StayRestrictions");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_LengthOfStay[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_LengthOfStay");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "LengthOfStay");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_StayRestrictionsApplication");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_StayRestrictionsApplication.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SupplementType");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_SupplementType.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(enumsf);
            cachedDeserFactories.add(enumdf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SuppleOfferPrice");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice.class;
            cachedSerClasses.add(cls);
            cachedSerFactories.add(beansf);
            cachedDeserFactories.add(beandf);

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SuppleOfferPrices");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[].class;
            cachedSerClasses.add(cls);
            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SuppleOfferPrice");
            qName2 = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price");
            cachedSerFactories.add(new org.apache.axis.encoding.ser.ArraySerializerFactory(qName, qName2));
            cachedDeserFactories.add(new org.apache.axis.encoding.ser.ArrayDeserializerFactory());

            qName = new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_TaxTypes");
            cachedSerQNames.add(qName);
            cls = es.juniper.www.webservice._2007.JPSOAP_TaxTypes.class;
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

    public es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS checkPaymentRequiredField(es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRQ checkPaymentRequiredFieldsRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[0]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CheckPaymentRequiredField");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentRequiredField"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {checkPaymentRequiredFieldsRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_CheckPaymentRequiredFieldsRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_CheckPaymentRS checkPayment(es.juniper.www.webservice._2007.JP_CheckPaymentRQ checkPaymentRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[1]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CheckPayment");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPayment"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {checkPaymentRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_CheckPaymentRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_CheckPaymentRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_CheckPaymentRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_PaymentRS paymentBooking(es.juniper.www.webservice._2007.JP_PaymentRQ paymentRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[2]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/PaymentBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {paymentRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_PaymentRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_PaymentRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_PaymentRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ShoppingBasketResult shoppingBasketRead(es.juniper.www.webservice._2007.JP_ShoppingBasketRead shoppingBasketReadRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[3]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ShoppingBasketRead");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasketRead"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {shoppingBasketReadRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ShoppingBasketResult) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ShoppingBasketResult) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ShoppingBasketResult.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ShoppingBasketResult shoppingBasketSave(es.juniper.www.webservice._2007.JP_ShoppingBasketSave shoppingBasketSaveRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[4]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ShoppingBasketSave");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ShoppingBasketSave"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {shoppingBasketSaveRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ShoppingBasketResult) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ShoppingBasketResult) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ShoppingBasketResult.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS hotelBooking(es.juniper.www.webservice._2007.JP_HotelBooking hotelBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[5]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/HotelBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelBooking"));
        

        setTimeout(300000);
        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {hotelBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS rentacarBooking(es.juniper.www.webservice._2007.JP_RentacarBooking rentacarBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[6]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/RentacarBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {rentacarBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS insuranceBooking(es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[7]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/InsuranceBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {insuranceBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS packageBooking(es.juniper.www.webservice._2007.JP_PackageBooking packageBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[8]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/PackageBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {packageBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS flightBooking(es.juniper.www.webservice._2007.JP_FlightBooking flightBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[9]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/FlightBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {flightBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS cruiseBooking(es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[10]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CruiseBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cruiseBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS serviceBooking(es.juniper.www.webservice._2007.JP_ServiceBooking serviceBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[11]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ServiceBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {serviceBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS transferBooking(es.juniper.www.webservice._2007.JP_TransferBooking transferBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[12]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/TransferBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {transferBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS visaBooking(es.juniper.www.webservice._2007.JP_VisaBooking visaBookingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[13]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/VisaBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {visaBookingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_FlightTicketingRS flightTicketing(es.juniper.www.webservice._2007.JP_FlightTicketingRQ flightTicketingRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[14]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/FlightTicketing");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightTicketing"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {flightTicketingRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_FlightTicketingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_FlightTicketingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_FlightTicketingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS cancelBooking(es.juniper.www.webservice._2007.JP_CancelRQ cancelRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[15]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/CancelBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancelBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {cancelRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS readBooking(es.juniper.www.webservice._2007.JP_ReadRQ readRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[16]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/ReadBooking");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReadBooking"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {readRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingListRS bookingList(es.juniper.www.webservice._2007.JP_BookingListRQ bookingListRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[17]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/BookingList");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingList"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {bookingListRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingListRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingListRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingListRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult finalCustomerSave(es.juniper.www.webservice._2007.JP_FinalCustomerSave finalCustomerSaveRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[18]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/FinalCustomerSave");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomerSave"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {finalCustomerSaveRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_FinalCustomerSaveResult.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_ModifyRS hotelModify(es.juniper.www.webservice._2007.JP_HotelModify hotelModifyRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[19]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/HotelModify");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelModify"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {hotelModifyRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_ModifyRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_ModifyRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_ModifyRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

    public es.juniper.www.webservice._2007.JP_BookingRS hotelConfirmModify(es.juniper.www.webservice._2007.JP_HotelConfirmModify hotelConfirmModifyRQ) throws java.rmi.RemoteException {
        if (super.cachedEndpoint == null) {
            throw new org.apache.axis.NoEndPointException();
        }
        org.apache.axis.client.Call _call = createCall();
        _call.setOperation(_operations[20]);
        _call.setUseSOAPAction(true);
        _call.setSOAPActionURI("http://www.juniper.es/webservice/2007/HotelConfirmModify");
        _call.setEncodingStyle(null);
        _call.setProperty(org.apache.axis.client.Call.SEND_TYPE_ATTR, Boolean.FALSE);
        _call.setProperty(org.apache.axis.AxisEngine.PROP_DOMULTIREFS, Boolean.FALSE);
        _call.setSOAPVersion(org.apache.axis.soap.SOAPConstants.SOAP11_CONSTANTS);
        _call.setOperationName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelConfirmModify"));

        setRequestHeaders(_call);
        setAttachments(_call);
 try {        java.lang.Object _resp = _call.invoke(new java.lang.Object[] {hotelConfirmModifyRQ});

        if (_resp instanceof java.rmi.RemoteException) {
            throw (java.rmi.RemoteException)_resp;
        }
        else {
            extractAttachments(_call);
            try {
                return (es.juniper.www.webservice._2007.JP_BookingRS) _resp;
            } catch (java.lang.Exception _exception) {
                return (es.juniper.www.webservice._2007.JP_BookingRS) org.apache.axis.utils.JavaUtils.convert(_resp, es.juniper.www.webservice._2007.JP_BookingRS.class);
            }
        }
  } catch (org.apache.axis.AxisFault axisFaultException) {
  throw axisFaultException;
}
    }

}
