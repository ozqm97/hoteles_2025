/**
 * HotelRateRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class HotelRateRules  implements java.io.Serializable {
    private org.tempuri.HotelRate hotelRate;

    private org.tempuri.Error error;

    private java.lang.String contratRemarks;  // attribute

    private java.lang.String quoteID;  // attribute

    public HotelRateRules() {
    }

    public HotelRateRules(
           org.tempuri.HotelRate hotelRate,
           org.tempuri.Error error,
           java.lang.String contratRemarks,
           java.lang.String quoteID) {
           this.hotelRate = hotelRate;
           this.error = error;
           this.contratRemarks = contratRemarks;
           this.quoteID = quoteID;
    }


    /**
     * Gets the hotelRate value for this HotelRateRules.
     * 
     * @return hotelRate
     */
    public org.tempuri.HotelRate getHotelRate() {
        return hotelRate;
    }


    /**
     * Sets the hotelRate value for this HotelRateRules.
     * 
     * @param hotelRate
     */
    public void setHotelRate(org.tempuri.HotelRate hotelRate) {
        this.hotelRate = hotelRate;
    }


    /**
     * Gets the error value for this HotelRateRules.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this HotelRateRules.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }


    /**
     * Gets the contratRemarks value for this HotelRateRules.
     * 
     * @return contratRemarks
     */
    public java.lang.String getContratRemarks() {
        return contratRemarks;
    }


    /**
     * Sets the contratRemarks value for this HotelRateRules.
     * 
     * @param contratRemarks
     */
    public void setContratRemarks(java.lang.String contratRemarks) {
        this.contratRemarks = contratRemarks;
    }


    /**
     * Gets the quoteID value for this HotelRateRules.
     * 
     * @return quoteID
     */
    public java.lang.String getQuoteID() {
        return quoteID;
    }


    /**
     * Sets the quoteID value for this HotelRateRules.
     * 
     * @param quoteID
     */
    public void setQuoteID(java.lang.String quoteID) {
        this.quoteID = quoteID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelRateRules)) return false;
        HotelRateRules other = (HotelRateRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelRate==null && other.getHotelRate()==null) || 
             (this.hotelRate!=null &&
              this.hotelRate.equals(other.getHotelRate()))) &&
            ((this.error==null && other.getError()==null) || 
             (this.error!=null &&
              this.error.equals(other.getError()))) &&
            ((this.contratRemarks==null && other.getContratRemarks()==null) || 
             (this.contratRemarks!=null &&
              this.contratRemarks.equals(other.getContratRemarks()))) &&
            ((this.quoteID==null && other.getQuoteID()==null) || 
             (this.quoteID!=null &&
              this.quoteID.equals(other.getQuoteID())));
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
        if (getHotelRate() != null) {
            _hashCode += getHotelRate().hashCode();
        }
        if (getError() != null) {
            _hashCode += getError().hashCode();
        }
        if (getContratRemarks() != null) {
            _hashCode += getContratRemarks().hashCode();
        }
        if (getQuoteID() != null) {
            _hashCode += getQuoteID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelRateRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelRateRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("contratRemarks");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ContratRemarks"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("quoteID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "QuoteID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "HotelRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("error");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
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
