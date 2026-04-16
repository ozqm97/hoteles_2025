/**
 * GetDestinationsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetDestinationsResponse  implements java.io.Serializable {
    private org.tempuri.Destinations getDestinationsResult;

    public GetDestinationsResponse() {
    }

    public GetDestinationsResponse(
           org.tempuri.Destinations getDestinationsResult) {
           this.getDestinationsResult = getDestinationsResult;
    }


    /**
     * Gets the getDestinationsResult value for this GetDestinationsResponse.
     * 
     * @return getDestinationsResult
     */
    public org.tempuri.Destinations getGetDestinationsResult() {
        return getDestinationsResult;
    }


    /**
     * Sets the getDestinationsResult value for this GetDestinationsResponse.
     * 
     * @param getDestinationsResult
     */
    public void setGetDestinationsResult(org.tempuri.Destinations getDestinationsResult) {
        this.getDestinationsResult = getDestinationsResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetDestinationsResponse)) return false;
        GetDestinationsResponse other = (GetDestinationsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getDestinationsResult==null && other.getGetDestinationsResult()==null) || 
             (this.getDestinationsResult!=null &&
              this.getDestinationsResult.equals(other.getGetDestinationsResult())));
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
        if (getGetDestinationsResult() != null) {
            _hashCode += getGetDestinationsResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetDestinationsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetDestinationsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getDestinationsResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetDestinationsResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Destinations"));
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
