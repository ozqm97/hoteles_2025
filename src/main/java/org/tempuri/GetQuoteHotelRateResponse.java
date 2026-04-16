/**
 * GetQuoteHotelRateResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteHotelRateResponse  implements java.io.Serializable {
    private org.tempuri.QuoteHotelRate getQuoteHotelRateResult;

    public GetQuoteHotelRateResponse() {
    }

    public GetQuoteHotelRateResponse(
           org.tempuri.QuoteHotelRate getQuoteHotelRateResult) {
           this.getQuoteHotelRateResult = getQuoteHotelRateResult;
    }


    /**
     * Gets the getQuoteHotelRateResult value for this GetQuoteHotelRateResponse.
     * 
     * @return getQuoteHotelRateResult
     */
    public org.tempuri.QuoteHotelRate getGetQuoteHotelRateResult() {
        return getQuoteHotelRateResult;
    }


    /**
     * Sets the getQuoteHotelRateResult value for this GetQuoteHotelRateResponse.
     * 
     * @param getQuoteHotelRateResult
     */
    public void setGetQuoteHotelRateResult(org.tempuri.QuoteHotelRate getQuoteHotelRateResult) {
        this.getQuoteHotelRateResult = getQuoteHotelRateResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteHotelRateResponse)) return false;
        GetQuoteHotelRateResponse other = (GetQuoteHotelRateResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuoteHotelRateResult==null && other.getGetQuoteHotelRateResult()==null) || 
             (this.getQuoteHotelRateResult!=null &&
              this.getQuoteHotelRateResult.equals(other.getGetQuoteHotelRateResult())));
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
        if (getGetQuoteHotelRateResult() != null) {
            _hashCode += getGetQuoteHotelRateResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteHotelRateResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteHotelRateResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuoteHotelRateResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuoteHotelRateResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteHotelRate"));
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
