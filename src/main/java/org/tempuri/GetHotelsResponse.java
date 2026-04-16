/**
 * GetHotelsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetHotelsResponse  implements java.io.Serializable {
    private org.tempuri.HotelsList getHotelsResult;

    public GetHotelsResponse() {
    }

    public GetHotelsResponse(
           org.tempuri.HotelsList getHotelsResult) {
           this.getHotelsResult = getHotelsResult;
    }


    /**
     * Gets the getHotelsResult value for this GetHotelsResponse.
     * 
     * @return getHotelsResult
     */
    public org.tempuri.HotelsList getGetHotelsResult() {
        return getHotelsResult;
    }


    /**
     * Sets the getHotelsResult value for this GetHotelsResponse.
     * 
     * @param getHotelsResult
     */
    public void setGetHotelsResult(org.tempuri.HotelsList getHotelsResult) {
        this.getHotelsResult = getHotelsResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetHotelsResponse)) return false;
        GetHotelsResponse other = (GetHotelsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getHotelsResult==null && other.getGetHotelsResult()==null) || 
             (this.getHotelsResult!=null &&
              this.getHotelsResult.equals(other.getGetHotelsResult())));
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
        if (getGetHotelsResult() != null) {
            _hashCode += getGetHotelsResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetHotelsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetHotelsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getHotelsResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetHotelsResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelsList"));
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
