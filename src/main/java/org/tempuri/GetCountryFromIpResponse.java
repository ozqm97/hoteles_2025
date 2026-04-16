/**
 * GetCountryFromIpResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetCountryFromIpResponse  implements java.io.Serializable {
    private org.tempuri.CountryFromIP getCountryFromIpResult;

    public GetCountryFromIpResponse() {
    }

    public GetCountryFromIpResponse(
           org.tempuri.CountryFromIP getCountryFromIpResult) {
           this.getCountryFromIpResult = getCountryFromIpResult;
    }


    /**
     * Gets the getCountryFromIpResult value for this GetCountryFromIpResponse.
     * 
     * @return getCountryFromIpResult
     */
    public org.tempuri.CountryFromIP getGetCountryFromIpResult() {
        return getCountryFromIpResult;
    }


    /**
     * Sets the getCountryFromIpResult value for this GetCountryFromIpResponse.
     * 
     * @param getCountryFromIpResult
     */
    public void setGetCountryFromIpResult(org.tempuri.CountryFromIP getCountryFromIpResult) {
        this.getCountryFromIpResult = getCountryFromIpResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetCountryFromIpResponse)) return false;
        GetCountryFromIpResponse other = (GetCountryFromIpResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getCountryFromIpResult==null && other.getGetCountryFromIpResult()==null) || 
             (this.getCountryFromIpResult!=null &&
              this.getCountryFromIpResult.equals(other.getGetCountryFromIpResult())));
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
        if (getGetCountryFromIpResult() != null) {
            _hashCode += getGetCountryFromIpResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetCountryFromIpResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetCountryFromIpResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getCountryFromIpResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetCountryFromIpResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CountryFromIP"));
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
