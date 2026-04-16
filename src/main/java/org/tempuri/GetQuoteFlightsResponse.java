/**
 * GetQuoteFlightsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteFlightsResponse  implements java.io.Serializable {
    private org.tempuri.QuoteFlights getQuoteFlightsResult;

    public GetQuoteFlightsResponse() {
    }

    public GetQuoteFlightsResponse(
           org.tempuri.QuoteFlights getQuoteFlightsResult) {
           this.getQuoteFlightsResult = getQuoteFlightsResult;
    }


    /**
     * Gets the getQuoteFlightsResult value for this GetQuoteFlightsResponse.
     * 
     * @return getQuoteFlightsResult
     */
    public org.tempuri.QuoteFlights getGetQuoteFlightsResult() {
        return getQuoteFlightsResult;
    }


    /**
     * Sets the getQuoteFlightsResult value for this GetQuoteFlightsResponse.
     * 
     * @param getQuoteFlightsResult
     */
    public void setGetQuoteFlightsResult(org.tempuri.QuoteFlights getQuoteFlightsResult) {
        this.getQuoteFlightsResult = getQuoteFlightsResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteFlightsResponse)) return false;
        GetQuoteFlightsResponse other = (GetQuoteFlightsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuoteFlightsResult==null && other.getGetQuoteFlightsResult()==null) || 
             (this.getQuoteFlightsResult!=null &&
              this.getQuoteFlightsResult.equals(other.getGetQuoteFlightsResult())));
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
        if (getGetQuoteFlightsResult() != null) {
            _hashCode += getGetQuoteFlightsResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteFlightsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteFlightsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuoteFlightsResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuoteFlightsResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteFlights"));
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
