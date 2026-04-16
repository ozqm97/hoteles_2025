/**
 * GetAvailabilityStatusResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetAvailabilityStatusResponse  implements java.io.Serializable {
    private org.tempuri.Availabilities getAvailabilityStatusResult;

    public GetAvailabilityStatusResponse() {
    }

    public GetAvailabilityStatusResponse(
           org.tempuri.Availabilities getAvailabilityStatusResult) {
           this.getAvailabilityStatusResult = getAvailabilityStatusResult;
    }


    /**
     * Gets the getAvailabilityStatusResult value for this GetAvailabilityStatusResponse.
     * 
     * @return getAvailabilityStatusResult
     */
    public org.tempuri.Availabilities getGetAvailabilityStatusResult() {
        return getAvailabilityStatusResult;
    }


    /**
     * Sets the getAvailabilityStatusResult value for this GetAvailabilityStatusResponse.
     * 
     * @param getAvailabilityStatusResult
     */
    public void setGetAvailabilityStatusResult(org.tempuri.Availabilities getAvailabilityStatusResult) {
        this.getAvailabilityStatusResult = getAvailabilityStatusResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetAvailabilityStatusResponse)) return false;
        GetAvailabilityStatusResponse other = (GetAvailabilityStatusResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getAvailabilityStatusResult==null && other.getGetAvailabilityStatusResult()==null) || 
             (this.getAvailabilityStatusResult!=null &&
              this.getAvailabilityStatusResult.equals(other.getGetAvailabilityStatusResult())));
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
        if (getGetAvailabilityStatusResult() != null) {
            _hashCode += getGetAvailabilityStatusResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetAvailabilityStatusResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetAvailabilityStatusResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getAvailabilityStatusResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetAvailabilityStatusResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Availabilities"));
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
