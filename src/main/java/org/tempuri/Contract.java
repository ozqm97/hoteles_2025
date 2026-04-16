/**
 * Contract.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Contract  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private org.tempuri.InterfaceInfo interfaceInfo;

    private org.tempuri.Market market;

    private org.tempuri.ContractNotification notification;

    private org.tempuri.Provider provider;

    private int hotelInterfazCredentialID;  // attribute

    private int allotment;  // attribute

    private int comparisonLevel;  // attribute

    private int contractRule;  // attribute

    private java.lang.String currencyId;  // attribute

    private int importance;  // attribute

    private boolean isMealIncludedWithTax;  // attribute

    private boolean isPackage;  // attribute

    private boolean isRoomOnlyWithTax;  // attribute

    private boolean isTaxIncluded;  // attribute

    private boolean isWholesaler;  // attribute

    private float markup;  // attribute

    private float paxFeesNightly;  // attribute

    private float paxFeesStay;  // attribute

    private float roomFeesNightly;  // attribute

    private float roomFeesStay;  // attribute

    public Contract() {
    }

    public Contract(
           int id,
           java.lang.String name,
           java.lang.String description,
           int hotelInterfazCredentialID,
           int allotment,
           int comparisonLevel,
           int contractRule,
           java.lang.String currencyId,
           int importance,
           boolean isMealIncludedWithTax,
           boolean isPackage,
           boolean isRoomOnlyWithTax,
           boolean isTaxIncluded,
           boolean isWholesaler,
           float markup,
           float paxFeesNightly,
           float paxFeesStay,
           float roomFeesNightly,
           float roomFeesStay,
           org.tempuri.InterfaceInfo interfaceInfo,
           org.tempuri.Market market,
           org.tempuri.ContractNotification notification,
           org.tempuri.Provider provider) {
        super(
            id,
            name,
            description);
        this.hotelInterfazCredentialID = hotelInterfazCredentialID;
        this.allotment = allotment;
        this.comparisonLevel = comparisonLevel;
        this.contractRule = contractRule;
        this.currencyId = currencyId;
        this.importance = importance;
        this.isMealIncludedWithTax = isMealIncludedWithTax;
        this.isPackage = isPackage;
        this.isRoomOnlyWithTax = isRoomOnlyWithTax;
        this.isTaxIncluded = isTaxIncluded;
        this.isWholesaler = isWholesaler;
        this.markup = markup;
        this.paxFeesNightly = paxFeesNightly;
        this.paxFeesStay = paxFeesStay;
        this.roomFeesNightly = roomFeesNightly;
        this.roomFeesStay = roomFeesStay;
        this.interfaceInfo = interfaceInfo;
        this.market = market;
        this.notification = notification;
        this.provider = provider;
    }


    /**
     * Gets the interfaceInfo value for this Contract.
     * 
     * @return interfaceInfo
     */
    public org.tempuri.InterfaceInfo getInterfaceInfo() {
        return interfaceInfo;
    }


    /**
     * Sets the interfaceInfo value for this Contract.
     * 
     * @param interfaceInfo
     */
    public void setInterfaceInfo(org.tempuri.InterfaceInfo interfaceInfo) {
        this.interfaceInfo = interfaceInfo;
    }


    /**
     * Gets the market value for this Contract.
     * 
     * @return market
     */
    public org.tempuri.Market getMarket() {
        return market;
    }


    /**
     * Sets the market value for this Contract.
     * 
     * @param market
     */
    public void setMarket(org.tempuri.Market market) {
        this.market = market;
    }


    /**
     * Gets the notification value for this Contract.
     * 
     * @return notification
     */
    public org.tempuri.ContractNotification getNotification() {
        return notification;
    }


    /**
     * Sets the notification value for this Contract.
     * 
     * @param notification
     */
    public void setNotification(org.tempuri.ContractNotification notification) {
        this.notification = notification;
    }


    /**
     * Gets the provider value for this Contract.
     * 
     * @return provider
     */
    public org.tempuri.Provider getProvider() {
        return provider;
    }


    /**
     * Sets the provider value for this Contract.
     * 
     * @param provider
     */
    public void setProvider(org.tempuri.Provider provider) {
        this.provider = provider;
    }


    /**
     * Gets the hotelInterfazCredentialID value for this Contract.
     * 
     * @return hotelInterfazCredentialID
     */
    public int getHotelInterfazCredentialID() {
        return hotelInterfazCredentialID;
    }


    /**
     * Sets the hotelInterfazCredentialID value for this Contract.
     * 
     * @param hotelInterfazCredentialID
     */
    public void setHotelInterfazCredentialID(int hotelInterfazCredentialID) {
        this.hotelInterfazCredentialID = hotelInterfazCredentialID;
    }


    /**
     * Gets the allotment value for this Contract.
     * 
     * @return allotment
     */
    public int getAllotment() {
        return allotment;
    }


    /**
     * Sets the allotment value for this Contract.
     * 
     * @param allotment
     */
    public void setAllotment(int allotment) {
        this.allotment = allotment;
    }


    /**
     * Gets the comparisonLevel value for this Contract.
     * 
     * @return comparisonLevel
     */
    public int getComparisonLevel() {
        return comparisonLevel;
    }


    /**
     * Sets the comparisonLevel value for this Contract.
     * 
     * @param comparisonLevel
     */
    public void setComparisonLevel(int comparisonLevel) {
        this.comparisonLevel = comparisonLevel;
    }


    /**
     * Gets the contractRule value for this Contract.
     * 
     * @return contractRule
     */
    public int getContractRule() {
        return contractRule;
    }


    /**
     * Sets the contractRule value for this Contract.
     * 
     * @param contractRule
     */
    public void setContractRule(int contractRule) {
        this.contractRule = contractRule;
    }


    /**
     * Gets the currencyId value for this Contract.
     * 
     * @return currencyId
     */
    public java.lang.String getCurrencyId() {
        return currencyId;
    }


    /**
     * Sets the currencyId value for this Contract.
     * 
     * @param currencyId
     */
    public void setCurrencyId(java.lang.String currencyId) {
        this.currencyId = currencyId;
    }


    /**
     * Gets the importance value for this Contract.
     * 
     * @return importance
     */
    public int getImportance() {
        return importance;
    }


    /**
     * Sets the importance value for this Contract.
     * 
     * @param importance
     */
    public void setImportance(int importance) {
        this.importance = importance;
    }


    /**
     * Gets the isMealIncludedWithTax value for this Contract.
     * 
     * @return isMealIncludedWithTax
     */
    public boolean isIsMealIncludedWithTax() {
        return isMealIncludedWithTax;
    }


    /**
     * Sets the isMealIncludedWithTax value for this Contract.
     * 
     * @param isMealIncludedWithTax
     */
    public void setIsMealIncludedWithTax(boolean isMealIncludedWithTax) {
        this.isMealIncludedWithTax = isMealIncludedWithTax;
    }


    /**
     * Gets the isPackage value for this Contract.
     * 
     * @return isPackage
     */
    public boolean isIsPackage() {
        return isPackage;
    }


    /**
     * Sets the isPackage value for this Contract.
     * 
     * @param isPackage
     */
    public void setIsPackage(boolean isPackage) {
        this.isPackage = isPackage;
    }


    /**
     * Gets the isRoomOnlyWithTax value for this Contract.
     * 
     * @return isRoomOnlyWithTax
     */
    public boolean isIsRoomOnlyWithTax() {
        return isRoomOnlyWithTax;
    }


    /**
     * Sets the isRoomOnlyWithTax value for this Contract.
     * 
     * @param isRoomOnlyWithTax
     */
    public void setIsRoomOnlyWithTax(boolean isRoomOnlyWithTax) {
        this.isRoomOnlyWithTax = isRoomOnlyWithTax;
    }


    /**
     * Gets the isTaxIncluded value for this Contract.
     * 
     * @return isTaxIncluded
     */
    public boolean isIsTaxIncluded() {
        return isTaxIncluded;
    }


    /**
     * Sets the isTaxIncluded value for this Contract.
     * 
     * @param isTaxIncluded
     */
    public void setIsTaxIncluded(boolean isTaxIncluded) {
        this.isTaxIncluded = isTaxIncluded;
    }


    /**
     * Gets the isWholesaler value for this Contract.
     * 
     * @return isWholesaler
     */
    public boolean isIsWholesaler() {
        return isWholesaler;
    }


    /**
     * Sets the isWholesaler value for this Contract.
     * 
     * @param isWholesaler
     */
    public void setIsWholesaler(boolean isWholesaler) {
        this.isWholesaler = isWholesaler;
    }


    /**
     * Gets the markup value for this Contract.
     * 
     * @return markup
     */
    public float getMarkup() {
        return markup;
    }


    /**
     * Sets the markup value for this Contract.
     * 
     * @param markup
     */
    public void setMarkup(float markup) {
        this.markup = markup;
    }


    /**
     * Gets the paxFeesNightly value for this Contract.
     * 
     * @return paxFeesNightly
     */
    public float getPaxFeesNightly() {
        return paxFeesNightly;
    }


    /**
     * Sets the paxFeesNightly value for this Contract.
     * 
     * @param paxFeesNightly
     */
    public void setPaxFeesNightly(float paxFeesNightly) {
        this.paxFeesNightly = paxFeesNightly;
    }


    /**
     * Gets the paxFeesStay value for this Contract.
     * 
     * @return paxFeesStay
     */
    public float getPaxFeesStay() {
        return paxFeesStay;
    }


    /**
     * Sets the paxFeesStay value for this Contract.
     * 
     * @param paxFeesStay
     */
    public void setPaxFeesStay(float paxFeesStay) {
        this.paxFeesStay = paxFeesStay;
    }


    /**
     * Gets the roomFeesNightly value for this Contract.
     * 
     * @return roomFeesNightly
     */
    public float getRoomFeesNightly() {
        return roomFeesNightly;
    }


    /**
     * Sets the roomFeesNightly value for this Contract.
     * 
     * @param roomFeesNightly
     */
    public void setRoomFeesNightly(float roomFeesNightly) {
        this.roomFeesNightly = roomFeesNightly;
    }


    /**
     * Gets the roomFeesStay value for this Contract.
     * 
     * @return roomFeesStay
     */
    public float getRoomFeesStay() {
        return roomFeesStay;
    }


    /**
     * Sets the roomFeesStay value for this Contract.
     * 
     * @param roomFeesStay
     */
    public void setRoomFeesStay(float roomFeesStay) {
        this.roomFeesStay = roomFeesStay;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Contract)) return false;
        Contract other = (Contract) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.interfaceInfo==null && other.getInterfaceInfo()==null) || 
             (this.interfaceInfo!=null &&
              this.interfaceInfo.equals(other.getInterfaceInfo()))) &&
            ((this.market==null && other.getMarket()==null) || 
             (this.market!=null &&
              this.market.equals(other.getMarket()))) &&
            ((this.notification==null && other.getNotification()==null) || 
             (this.notification!=null &&
              this.notification.equals(other.getNotification()))) &&
            ((this.provider==null && other.getProvider()==null) || 
             (this.provider!=null &&
              this.provider.equals(other.getProvider()))) &&
            this.hotelInterfazCredentialID == other.getHotelInterfazCredentialID() &&
            this.allotment == other.getAllotment() &&
            this.comparisonLevel == other.getComparisonLevel() &&
            this.contractRule == other.getContractRule() &&
            ((this.currencyId==null && other.getCurrencyId()==null) || 
             (this.currencyId!=null &&
              this.currencyId.equals(other.getCurrencyId()))) &&
            this.importance == other.getImportance() &&
            this.isMealIncludedWithTax == other.isIsMealIncludedWithTax() &&
            this.isPackage == other.isIsPackage() &&
            this.isRoomOnlyWithTax == other.isIsRoomOnlyWithTax() &&
            this.isTaxIncluded == other.isIsTaxIncluded() &&
            this.isWholesaler == other.isIsWholesaler() &&
            this.markup == other.getMarkup() &&
            this.paxFeesNightly == other.getPaxFeesNightly() &&
            this.paxFeesStay == other.getPaxFeesStay() &&
            this.roomFeesNightly == other.getRoomFeesNightly() &&
            this.roomFeesStay == other.getRoomFeesStay();
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getInterfaceInfo() != null) {
            _hashCode += getInterfaceInfo().hashCode();
        }
        if (getMarket() != null) {
            _hashCode += getMarket().hashCode();
        }
        if (getNotification() != null) {
            _hashCode += getNotification().hashCode();
        }
        if (getProvider() != null) {
            _hashCode += getProvider().hashCode();
        }
        _hashCode += getHotelInterfazCredentialID();
        _hashCode += getAllotment();
        _hashCode += getComparisonLevel();
        _hashCode += getContractRule();
        if (getCurrencyId() != null) {
            _hashCode += getCurrencyId().hashCode();
        }
        _hashCode += getImportance();
        _hashCode += (isIsMealIncludedWithTax() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIsPackage() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIsRoomOnlyWithTax() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIsTaxIncluded() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIsWholesaler() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += new Float(getMarkup()).hashCode();
        _hashCode += new Float(getPaxFeesNightly()).hashCode();
        _hashCode += new Float(getPaxFeesStay()).hashCode();
        _hashCode += new Float(getRoomFeesNightly()).hashCode();
        _hashCode += new Float(getRoomFeesStay()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Contract.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Contract"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hotelInterfazCredentialID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HotelInterfazCredentialID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("allotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Allotment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("comparisonLevel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ComparisonLevel"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("contractRule");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ContractRule"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currencyId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CurrencyId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("importance");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Importance"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isMealIncludedWithTax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsMealIncludedWithTax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isPackage");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsPackage"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isRoomOnlyWithTax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsRoomOnlyWithTax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isTaxIncluded");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsTaxIncluded"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isWholesaler");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsWholesaler"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("markup");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Markup"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paxFeesNightly");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaxFeesNightly"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paxFeesStay");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaxFeesStay"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomFeesNightly");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomFeesNightly"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomFeesStay");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomFeesStay"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("interfaceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "InterfaceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "InterfaceInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("market");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Market"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Market"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("notification");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Notification"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ContractNotification"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("provider");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Provider"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Provider"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
