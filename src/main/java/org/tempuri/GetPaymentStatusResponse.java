/**
 * GetPaymentStatusResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetPaymentStatusResponse  implements java.io.Serializable {
    private org.tempuri.PaymentsStatus getPaymentStatusResult;

    public GetPaymentStatusResponse() {
    }

    public GetPaymentStatusResponse(
           org.tempuri.PaymentsStatus getPaymentStatusResult) {
           this.getPaymentStatusResult = getPaymentStatusResult;
    }


    /**
     * Gets the getPaymentStatusResult value for this GetPaymentStatusResponse.
     * 
     * @return getPaymentStatusResult
     */
    public org.tempuri.PaymentsStatus getGetPaymentStatusResult() {
        return getPaymentStatusResult;
    }


    /**
     * Sets the getPaymentStatusResult value for this GetPaymentStatusResponse.
     * 
     * @param getPaymentStatusResult
     */
    public void setGetPaymentStatusResult(org.tempuri.PaymentsStatus getPaymentStatusResult) {
        this.getPaymentStatusResult = getPaymentStatusResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetPaymentStatusResponse)) return false;
        GetPaymentStatusResponse other = (GetPaymentStatusResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getPaymentStatusResult==null && other.getGetPaymentStatusResult()==null) || 
             (this.getPaymentStatusResult!=null &&
              this.getPaymentStatusResult.equals(other.getGetPaymentStatusResult())));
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
        if (getGetPaymentStatusResult() != null) {
            _hashCode += getGetPaymentStatusResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetPaymentStatusResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetPaymentStatusResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getPaymentStatusResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetPaymentStatusResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentsStatus"));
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
