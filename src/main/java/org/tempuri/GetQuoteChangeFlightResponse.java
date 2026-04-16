/**
 * GetQuoteChangeFlightResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteChangeFlightResponse  implements java.io.Serializable {
    private org.tempuri.QuoteFlights getQuoteChangeFlightResult;

    public GetQuoteChangeFlightResponse() {
    }

    public GetQuoteChangeFlightResponse(
           org.tempuri.QuoteFlights getQuoteChangeFlightResult) {
           this.getQuoteChangeFlightResult = getQuoteChangeFlightResult;
    }


    /**
     * Gets the getQuoteChangeFlightResult value for this GetQuoteChangeFlightResponse.
     * 
     * @return getQuoteChangeFlightResult
     */
    public org.tempuri.QuoteFlights getGetQuoteChangeFlightResult() {
        return getQuoteChangeFlightResult;
    }


    /**
     * Sets the getQuoteChangeFlightResult value for this GetQuoteChangeFlightResponse.
     * 
     * @param getQuoteChangeFlightResult
     */
    public void setGetQuoteChangeFlightResult(org.tempuri.QuoteFlights getQuoteChangeFlightResult) {
        this.getQuoteChangeFlightResult = getQuoteChangeFlightResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteChangeFlightResponse)) return false;
        GetQuoteChangeFlightResponse other = (GetQuoteChangeFlightResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuoteChangeFlightResult==null && other.getGetQuoteChangeFlightResult()==null) || 
             (this.getQuoteChangeFlightResult!=null &&
              this.getQuoteChangeFlightResult.equals(other.getGetQuoteChangeFlightResult())));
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
        if (getGetQuoteChangeFlightResult() != null) {
            _hashCode += getGetQuoteChangeFlightResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteChangeFlightResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteChangeFlightResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuoteChangeFlightResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuoteChangeFlightResult"));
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
