/**
 * GetQuotePackagesCacheResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuotePackagesCacheResponse  implements java.io.Serializable {
    private org.tempuri.QuotePackages getQuotePackagesCacheResult;

    public GetQuotePackagesCacheResponse() {
    }

    public GetQuotePackagesCacheResponse(
           org.tempuri.QuotePackages getQuotePackagesCacheResult) {
           this.getQuotePackagesCacheResult = getQuotePackagesCacheResult;
    }


    /**
     * Gets the getQuotePackagesCacheResult value for this GetQuotePackagesCacheResponse.
     * 
     * @return getQuotePackagesCacheResult
     */
    public org.tempuri.QuotePackages getGetQuotePackagesCacheResult() {
        return getQuotePackagesCacheResult;
    }


    /**
     * Sets the getQuotePackagesCacheResult value for this GetQuotePackagesCacheResponse.
     * 
     * @param getQuotePackagesCacheResult
     */
    public void setGetQuotePackagesCacheResult(org.tempuri.QuotePackages getQuotePackagesCacheResult) {
        this.getQuotePackagesCacheResult = getQuotePackagesCacheResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuotePackagesCacheResponse)) return false;
        GetQuotePackagesCacheResponse other = (GetQuotePackagesCacheResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuotePackagesCacheResult==null && other.getGetQuotePackagesCacheResult()==null) || 
             (this.getQuotePackagesCacheResult!=null &&
              this.getQuotePackagesCacheResult.equals(other.getGetQuotePackagesCacheResult())));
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
        if (getGetQuotePackagesCacheResult() != null) {
            _hashCode += getGetQuotePackagesCacheResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuotePackagesCacheResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuotePackagesCacheResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuotePackagesCacheResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuotePackagesCacheResult"));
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
