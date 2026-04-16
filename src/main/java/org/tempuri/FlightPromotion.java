/**
 * FlightPromotion.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FlightPromotion  extends org.tempuri.Promotion  implements java.io.Serializable {
    private org.tempuri.Airline airline;

    private org.tempuri.DealType dealType;  // attribute

    private org.tempuri.PromotionTypes promotionCode;  // attribute

    public FlightPromotion() {
    }

    public FlightPromotion(
           int id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String code,
           java.math.BigDecimal rate,
           float saving,
           java.lang.String addValue,
           org.tempuri.IntervalDate bookingWindow,
           org.tempuri.IntervalDate travelWindow,
           java.lang.String promotionTypeId,
           org.tempuri.DealType dealType,
           org.tempuri.PromotionTypes promotionCode,
           org.tempuri.Airline airline) {
        super(
            id,
            name,
            description,
            code,
            rate,
            saving,
            addValue,
            bookingWindow,
            travelWindow,
            promotionTypeId);
        this.dealType = dealType;
        this.promotionCode = promotionCode;
        this.airline = airline;
    }


    /**
     * Gets the airline value for this FlightPromotion.
     * 
     * @return airline
     */
    public org.tempuri.Airline getAirline() {
        return airline;
    }


    /**
     * Sets the airline value for this FlightPromotion.
     * 
     * @param airline
     */
    public void setAirline(org.tempuri.Airline airline) {
        this.airline = airline;
    }


    /**
     * Gets the dealType value for this FlightPromotion.
     * 
     * @return dealType
     */
    public org.tempuri.DealType getDealType() {
        return dealType;
    }


    /**
     * Sets the dealType value for this FlightPromotion.
     * 
     * @param dealType
     */
    public void setDealType(org.tempuri.DealType dealType) {
        this.dealType = dealType;
    }


    /**
     * Gets the promotionCode value for this FlightPromotion.
     * 
     * @return promotionCode
     */
    public org.tempuri.PromotionTypes getPromotionCode() {
        return promotionCode;
    }


    /**
     * Sets the promotionCode value for this FlightPromotion.
     * 
     * @param promotionCode
     */
    public void setPromotionCode(org.tempuri.PromotionTypes promotionCode) {
        this.promotionCode = promotionCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightPromotion)) return false;
        FlightPromotion other = (FlightPromotion) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.airline==null && other.getAirline()==null) || 
             (this.airline!=null &&
              this.airline.equals(other.getAirline()))) &&
            ((this.dealType==null && other.getDealType()==null) || 
             (this.dealType!=null &&
              this.dealType.equals(other.getDealType()))) &&
            ((this.promotionCode==null && other.getPromotionCode()==null) || 
             (this.promotionCode!=null &&
              this.promotionCode.equals(other.getPromotionCode())));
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
        if (getAirline() != null) {
            _hashCode += getAirline().hashCode();
        }
        if (getDealType() != null) {
            _hashCode += getDealType().hashCode();
        }
        if (getPromotionCode() != null) {
            _hashCode += getPromotionCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FlightPromotion.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightPromotion"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dealType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DealType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DealType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("promotionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PromotionCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PromotionTypes"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airline");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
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
