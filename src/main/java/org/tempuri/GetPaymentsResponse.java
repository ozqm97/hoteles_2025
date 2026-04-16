/**
 * GetPaymentsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetPaymentsResponse  implements java.io.Serializable {
    private org.tempuri.Payments getPaymentsResult;

    public GetPaymentsResponse() {
    }

    public GetPaymentsResponse(
           org.tempuri.Payments getPaymentsResult) {
           this.getPaymentsResult = getPaymentsResult;
    }


    /**
     * Gets the getPaymentsResult value for this GetPaymentsResponse.
     * 
     * @return getPaymentsResult
     */
    public org.tempuri.Payments getGetPaymentsResult() {
        return getPaymentsResult;
    }


    /**
     * Sets the getPaymentsResult value for this GetPaymentsResponse.
     * 
     * @param getPaymentsResult
     */
    public void setGetPaymentsResult(org.tempuri.Payments getPaymentsResult) {
        this.getPaymentsResult = getPaymentsResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetPaymentsResponse)) return false;
        GetPaymentsResponse other = (GetPaymentsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getPaymentsResult==null && other.getGetPaymentsResult()==null) || 
             (this.getPaymentsResult!=null &&
              this.getPaymentsResult.equals(other.getGetPaymentsResult())));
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
        if (getGetPaymentsResult() != null) {
            _hashCode += getGetPaymentsResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetPaymentsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetPaymentsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getPaymentsResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetPaymentsResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Payments"));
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
