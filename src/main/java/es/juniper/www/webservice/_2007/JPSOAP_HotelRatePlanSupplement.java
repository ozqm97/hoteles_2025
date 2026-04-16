/**
 * JPSOAP_HotelRatePlanSupplement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanSupplement  extends es.juniper.www.webservice._2007.JPSOAP_BaseSupleOfferRest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesSupplement applicationRules;

    private es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] prices;

    private es.juniper.www.webservice._2007.JPSOAP_PickUpPoint[] pickUpPoints;

    private es.juniper.www.webservice._2007.JPSOAP_SupplementType type;  // attribute

    private int baseBoardCode;  // attribute

    private int baseRoomTypeCode;  // attribute

    private boolean mandatory;  // attribute

    private boolean packaged;  // attribute

    private java.lang.String rateCode;  // attribute

    private boolean directPayment;  // attribute

    private int duration;  // attribute

    public JPSOAP_HotelRatePlanSupplement() {
    }

    public JPSOAP_HotelRatePlanSupplement(
           int code,
           boolean active,
           boolean onRequest,
           int categoryCode,
           int specialTypeCode,
           boolean specialTax,
           java.lang.String name,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards,
           es.juniper.www.webservice._2007.JP_Country[] countryOfResidence,
           es.juniper.www.webservice._2007.JPSOAP_SupplementType type,
           int baseBoardCode,
           int baseRoomTypeCode,
           boolean mandatory,
           boolean packaged,
           java.lang.String rateCode,
           boolean directPayment,
           int duration,
           es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesSupplement applicationRules,
           es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] prices,
           es.juniper.www.webservice._2007.JPSOAP_PickUpPoint[] pickUpPoints) {
        super(
            code,
            active,
            onRequest,
            categoryCode,
            specialTypeCode,
            specialTax,
            name,
            ages,
            roomTypes,
            boards,
            countryOfResidence);
        this.type = type;
        this.baseBoardCode = baseBoardCode;
        this.baseRoomTypeCode = baseRoomTypeCode;
        this.mandatory = mandatory;
        this.packaged = packaged;
        this.rateCode = rateCode;
        this.directPayment = directPayment;
        this.duration = duration;
        this.applicationRules = applicationRules;
        this.prices = prices;
        this.pickUpPoints = pickUpPoints;
    }


    /**
     * Gets the applicationRules value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return applicationRules
     */
    public es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesSupplement getApplicationRules() {
        return applicationRules;
    }


    /**
     * Sets the applicationRules value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param applicationRules
     */
    public void setApplicationRules(es.juniper.www.webservice._2007.JPSOAP_ApplicationRulesSupplement applicationRules) {
        this.applicationRules = applicationRules;
    }


    /**
     * Gets the prices value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JPSOAP_SuppleOfferPrice[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the pickUpPoints value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return pickUpPoints
     */
    public es.juniper.www.webservice._2007.JPSOAP_PickUpPoint[] getPickUpPoints() {
        return pickUpPoints;
    }


    /**
     * Sets the pickUpPoints value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param pickUpPoints
     */
    public void setPickUpPoints(es.juniper.www.webservice._2007.JPSOAP_PickUpPoint[] pickUpPoints) {
        this.pickUpPoints = pickUpPoints;
    }


    /**
     * Gets the type value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JPSOAP_SupplementType getType() {
        return type;
    }


    /**
     * Sets the type value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JPSOAP_SupplementType type) {
        this.type = type;
    }


    /**
     * Gets the baseBoardCode value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return baseBoardCode
     */
    public int getBaseBoardCode() {
        return baseBoardCode;
    }


    /**
     * Sets the baseBoardCode value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param baseBoardCode
     */
    public void setBaseBoardCode(int baseBoardCode) {
        this.baseBoardCode = baseBoardCode;
    }


    /**
     * Gets the baseRoomTypeCode value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return baseRoomTypeCode
     */
    public int getBaseRoomTypeCode() {
        return baseRoomTypeCode;
    }


    /**
     * Sets the baseRoomTypeCode value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param baseRoomTypeCode
     */
    public void setBaseRoomTypeCode(int baseRoomTypeCode) {
        this.baseRoomTypeCode = baseRoomTypeCode;
    }


    /**
     * Gets the mandatory value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return mandatory
     */
    public boolean isMandatory() {
        return mandatory;
    }


    /**
     * Sets the mandatory value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param mandatory
     */
    public void setMandatory(boolean mandatory) {
        this.mandatory = mandatory;
    }


    /**
     * Gets the packaged value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return packaged
     */
    public boolean isPackaged() {
        return packaged;
    }


    /**
     * Sets the packaged value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param packaged
     */
    public void setPackaged(boolean packaged) {
        this.packaged = packaged;
    }


    /**
     * Gets the rateCode value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return rateCode
     */
    public java.lang.String getRateCode() {
        return rateCode;
    }


    /**
     * Sets the rateCode value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param rateCode
     */
    public void setRateCode(java.lang.String rateCode) {
        this.rateCode = rateCode;
    }


    /**
     * Gets the directPayment value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return directPayment
     */
    public boolean isDirectPayment() {
        return directPayment;
    }


    /**
     * Sets the directPayment value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param directPayment
     */
    public void setDirectPayment(boolean directPayment) {
        this.directPayment = directPayment;
    }


    /**
     * Gets the duration value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @return duration
     */
    public int getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this JPSOAP_HotelRatePlanSupplement.
     * 
     * @param duration
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanSupplement)) return false;
        JPSOAP_HotelRatePlanSupplement other = (JPSOAP_HotelRatePlanSupplement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.applicationRules==null && other.getApplicationRules()==null) || 
             (this.applicationRules!=null &&
              this.applicationRules.equals(other.getApplicationRules()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.pickUpPoints==null && other.getPickUpPoints()==null) || 
             (this.pickUpPoints!=null &&
              java.util.Arrays.equals(this.pickUpPoints, other.getPickUpPoints()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.baseBoardCode == other.getBaseBoardCode() &&
            this.baseRoomTypeCode == other.getBaseRoomTypeCode() &&
            this.mandatory == other.isMandatory() &&
            this.packaged == other.isPackaged() &&
            ((this.rateCode==null && other.getRateCode()==null) || 
             (this.rateCode!=null &&
              this.rateCode.equals(other.getRateCode()))) &&
            this.directPayment == other.isDirectPayment() &&
            this.duration == other.getDuration();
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
        if (getApplicationRules() != null) {
            _hashCode += getApplicationRules().hashCode();
        }
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPickUpPoints() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPickUpPoints());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPickUpPoints(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += getBaseBoardCode();
        _hashCode += getBaseRoomTypeCode();
        _hashCode += (isMandatory() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isPackaged() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getRateCode() != null) {
            _hashCode += getRateCode().hashCode();
        }
        _hashCode += (isDirectPayment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getDuration();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanSupplement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanSupplement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SupplementType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("baseBoardCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BaseBoardCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("baseRoomTypeCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BaseRoomTypeCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("mandatory");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Mandatory"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("packaged");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Packaged"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("rateCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RateCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("directPayment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DirectPayment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("duration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Duration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("applicationRules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ApplicationRules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRulesSupplement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SuppleOfferPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pickUpPoints");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PickUpPoints"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PickUpPoint"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PickUpPoint"));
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
