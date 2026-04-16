/**
 * GetQuoteHotelsRobotResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteHotelsRobotResponse  implements java.io.Serializable {
    private org.tempuri.QuoteHotels getQuoteHotelsRobotResult;

    public GetQuoteHotelsRobotResponse() {
    }

    public GetQuoteHotelsRobotResponse(
           org.tempuri.QuoteHotels getQuoteHotelsRobotResult) {
           this.getQuoteHotelsRobotResult = getQuoteHotelsRobotResult;
    }


    /**
     * Gets the getQuoteHotelsRobotResult value for this GetQuoteHotelsRobotResponse.
     * 
     * @return getQuoteHotelsRobotResult
     */
    public org.tempuri.QuoteHotels getGetQuoteHotelsRobotResult() {
        return getQuoteHotelsRobotResult;
    }


    /**
     * Sets the getQuoteHotelsRobotResult value for this GetQuoteHotelsRobotResponse.
     * 
     * @param getQuoteHotelsRobotResult
     */
    public void setGetQuoteHotelsRobotResult(org.tempuri.QuoteHotels getQuoteHotelsRobotResult) {
        this.getQuoteHotelsRobotResult = getQuoteHotelsRobotResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteHotelsRobotResponse)) return false;
        GetQuoteHotelsRobotResponse other = (GetQuoteHotelsRobotResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuoteHotelsRobotResult==null && other.getGetQuoteHotelsRobotResult()==null) || 
             (this.getQuoteHotelsRobotResult!=null &&
              this.getQuoteHotelsRobotResult.equals(other.getGetQuoteHotelsRobotResult())));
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
        if (getGetQuoteHotelsRobotResult() != null) {
            _hashCode += getGetQuoteHotelsRobotResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteHotelsRobotResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteHotelsRobotResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuoteHotelsRobotResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuoteHotelsRobotResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteHotels"));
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
