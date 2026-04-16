/**
 * GetHotelInformationResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetHotelInformationResponse  implements java.io.Serializable {
    private org.tempuri.HotelInformation getHotelInformationResult;

    public GetHotelInformationResponse() {
    }

    public GetHotelInformationResponse(
           org.tempuri.HotelInformation getHotelInformationResult) {
           this.getHotelInformationResult = getHotelInformationResult;
    }


    /**
     * Gets the getHotelInformationResult value for this GetHotelInformationResponse.
     * 
     * @return getHotelInformationResult
     */
    public org.tempuri.HotelInformation getGetHotelInformationResult() {
        return getHotelInformationResult;
    }


    /**
     * Sets the getHotelInformationResult value for this GetHotelInformationResponse.
     * 
     * @param getHotelInformationResult
     */
    public void setGetHotelInformationResult(org.tempuri.HotelInformation getHotelInformationResult) {
        this.getHotelInformationResult = getHotelInformationResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetHotelInformationResponse)) return false;
        GetHotelInformationResponse other = (GetHotelInformationResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getHotelInformationResult==null && other.getGetHotelInformationResult()==null) || 
             (this.getHotelInformationResult!=null &&
              this.getHotelInformationResult.equals(other.getGetHotelInformationResult())));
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
        if (getGetHotelInformationResult() != null) {
            _hashCode += getGetHotelInformationResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetHotelInformationResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetHotelInformationResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getHotelInformationResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetHotelInformationResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelInformation"));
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
