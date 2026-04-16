/**
 * GetAirportsRoutesResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetAirportsRoutesResponse  implements java.io.Serializable {
    private byte[] getAirportsRoutesResult;

    public GetAirportsRoutesResponse() {
    }

    public GetAirportsRoutesResponse(
           byte[] getAirportsRoutesResult) {
           this.getAirportsRoutesResult = getAirportsRoutesResult;
    }


    /**
     * Gets the getAirportsRoutesResult value for this GetAirportsRoutesResponse.
     * 
     * @return getAirportsRoutesResult
     */
    public byte[] getGetAirportsRoutesResult() {
        return getAirportsRoutesResult;
    }


    /**
     * Sets the getAirportsRoutesResult value for this GetAirportsRoutesResponse.
     * 
     * @param getAirportsRoutesResult
     */
    public void setGetAirportsRoutesResult(byte[] getAirportsRoutesResult) {
        this.getAirportsRoutesResult = getAirportsRoutesResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetAirportsRoutesResponse)) return false;
        GetAirportsRoutesResponse other = (GetAirportsRoutesResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getAirportsRoutesResult==null && other.getGetAirportsRoutesResult()==null) || 
             (this.getAirportsRoutesResult!=null &&
              java.util.Arrays.equals(this.getAirportsRoutesResult, other.getGetAirportsRoutesResult())));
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
        if (getGetAirportsRoutesResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getGetAirportsRoutesResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getGetAirportsRoutesResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetAirportsRoutesResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetAirportsRoutesResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getAirportsRoutesResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetAirportsRoutesResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "base64Binary"));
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
