/**
 * GetBookStatusResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetBookStatusResponse  implements java.io.Serializable {
    private org.tempuri.BookingStatus getBookStatusResult;

    public GetBookStatusResponse() {
    }

    public GetBookStatusResponse(
           org.tempuri.BookingStatus getBookStatusResult) {
           this.getBookStatusResult = getBookStatusResult;
    }


    /**
     * Gets the getBookStatusResult value for this GetBookStatusResponse.
     * 
     * @return getBookStatusResult
     */
    public org.tempuri.BookingStatus getGetBookStatusResult() {
        return getBookStatusResult;
    }


    /**
     * Sets the getBookStatusResult value for this GetBookStatusResponse.
     * 
     * @param getBookStatusResult
     */
    public void setGetBookStatusResult(org.tempuri.BookingStatus getBookStatusResult) {
        this.getBookStatusResult = getBookStatusResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetBookStatusResponse)) return false;
        GetBookStatusResponse other = (GetBookStatusResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getBookStatusResult==null && other.getGetBookStatusResult()==null) || 
             (this.getBookStatusResult!=null &&
              this.getBookStatusResult.equals(other.getGetBookStatusResult())));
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
        if (getGetBookStatusResult() != null) {
            _hashCode += getGetBookStatusResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetBookStatusResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetBookStatusResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getBookStatusResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetBookStatusResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BookingStatus"));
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
