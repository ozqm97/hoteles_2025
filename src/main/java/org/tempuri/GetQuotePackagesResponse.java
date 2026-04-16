/**
 * GetQuotePackagesResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuotePackagesResponse  implements java.io.Serializable {
    private org.tempuri.QuotePackages getQuotePackagesResult;

    public GetQuotePackagesResponse() {
    }

    public GetQuotePackagesResponse(
           org.tempuri.QuotePackages getQuotePackagesResult) {
           this.getQuotePackagesResult = getQuotePackagesResult;
    }


    /**
     * Gets the getQuotePackagesResult value for this GetQuotePackagesResponse.
     * 
     * @return getQuotePackagesResult
     */
    public org.tempuri.QuotePackages getGetQuotePackagesResult() {
        return getQuotePackagesResult;
    }


    /**
     * Sets the getQuotePackagesResult value for this GetQuotePackagesResponse.
     * 
     * @param getQuotePackagesResult
     */
    public void setGetQuotePackagesResult(org.tempuri.QuotePackages getQuotePackagesResult) {
        this.getQuotePackagesResult = getQuotePackagesResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuotePackagesResponse)) return false;
        GetQuotePackagesResponse other = (GetQuotePackagesResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuotePackagesResult==null && other.getGetQuotePackagesResult()==null) || 
             (this.getQuotePackagesResult!=null &&
              this.getQuotePackagesResult.equals(other.getGetQuotePackagesResult())));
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
        if (getGetQuotePackagesResult() != null) {
            _hashCode += getGetQuotePackagesResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuotePackagesResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuotePackagesResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuotePackagesResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuotePackagesResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuotePackages"));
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
