/**
 * GetItineraryResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetItineraryResponse  implements java.io.Serializable {
    private org.tempuri.ItineraryResponse getItineraryResult;

    public GetItineraryResponse() {
    }

    public GetItineraryResponse(
           org.tempuri.ItineraryResponse getItineraryResult) {
           this.getItineraryResult = getItineraryResult;
    }


    /**
     * Gets the getItineraryResult value for this GetItineraryResponse.
     * 
     * @return getItineraryResult
     */
    public org.tempuri.ItineraryResponse getGetItineraryResult() {
        return getItineraryResult;
    }


    /**
     * Sets the getItineraryResult value for this GetItineraryResponse.
     * 
     * @param getItineraryResult
     */
    public void setGetItineraryResult(org.tempuri.ItineraryResponse getItineraryResult) {
        this.getItineraryResult = getItineraryResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetItineraryResponse)) return false;
        GetItineraryResponse other = (GetItineraryResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getItineraryResult==null && other.getGetItineraryResult()==null) || 
             (this.getItineraryResult!=null &&
              this.getItineraryResult.equals(other.getGetItineraryResult())));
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
        if (getGetItineraryResult() != null) {
            _hashCode += getGetItineraryResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetItineraryResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetItineraryResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getItineraryResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetItineraryResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryResponse"));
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
