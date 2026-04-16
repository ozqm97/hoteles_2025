/**
 * GetBookingsByDateResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetBookingsByDateResponse  implements java.io.Serializable {
    private org.tempuri.Bookings getBookingsByDateResult;

    public GetBookingsByDateResponse() {
    }

    public GetBookingsByDateResponse(
           org.tempuri.Bookings getBookingsByDateResult) {
           this.getBookingsByDateResult = getBookingsByDateResult;
    }


    /**
     * Gets the getBookingsByDateResult value for this GetBookingsByDateResponse.
     * 
     * @return getBookingsByDateResult
     */
    public org.tempuri.Bookings getGetBookingsByDateResult() {
        return getBookingsByDateResult;
    }


    /**
     * Sets the getBookingsByDateResult value for this GetBookingsByDateResponse.
     * 
     * @param getBookingsByDateResult
     */
    public void setGetBookingsByDateResult(org.tempuri.Bookings getBookingsByDateResult) {
        this.getBookingsByDateResult = getBookingsByDateResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetBookingsByDateResponse)) return false;
        GetBookingsByDateResponse other = (GetBookingsByDateResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getBookingsByDateResult==null && other.getGetBookingsByDateResult()==null) || 
             (this.getBookingsByDateResult!=null &&
              this.getBookingsByDateResult.equals(other.getGetBookingsByDateResult())));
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
        if (getGetBookingsByDateResult() != null) {
            _hashCode += getGetBookingsByDateResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetBookingsByDateResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetBookingsByDateResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getBookingsByDateResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetBookingsByDateResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Bookings"));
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
