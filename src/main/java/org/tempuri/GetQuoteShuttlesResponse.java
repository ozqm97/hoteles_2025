/**
 * GetQuoteShuttlesResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteShuttlesResponse  implements java.io.Serializable {
    private org.tempuri.QuoteShuttles getQuoteShuttlesResult;

    public GetQuoteShuttlesResponse() {
    }

    public GetQuoteShuttlesResponse(
           org.tempuri.QuoteShuttles getQuoteShuttlesResult) {
           this.getQuoteShuttlesResult = getQuoteShuttlesResult;
    }


    /**
     * Gets the getQuoteShuttlesResult value for this GetQuoteShuttlesResponse.
     * 
     * @return getQuoteShuttlesResult
     */
    public org.tempuri.QuoteShuttles getGetQuoteShuttlesResult() {
        return getQuoteShuttlesResult;
    }


    /**
     * Sets the getQuoteShuttlesResult value for this GetQuoteShuttlesResponse.
     * 
     * @param getQuoteShuttlesResult
     */
    public void setGetQuoteShuttlesResult(org.tempuri.QuoteShuttles getQuoteShuttlesResult) {
        this.getQuoteShuttlesResult = getQuoteShuttlesResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteShuttlesResponse)) return false;
        GetQuoteShuttlesResponse other = (GetQuoteShuttlesResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuoteShuttlesResult==null && other.getGetQuoteShuttlesResult()==null) || 
             (this.getQuoteShuttlesResult!=null &&
              this.getQuoteShuttlesResult.equals(other.getGetQuoteShuttlesResult())));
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
        if (getGetQuoteShuttlesResult() != null) {
            _hashCode += getGetQuoteShuttlesResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteShuttlesResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteShuttlesResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuoteShuttlesResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuoteShuttlesResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteShuttles"));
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
