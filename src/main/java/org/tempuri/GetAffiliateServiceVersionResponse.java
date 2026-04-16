/**
 * GetAffiliateServiceVersionResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetAffiliateServiceVersionResponse  implements java.io.Serializable {
    private java.lang.String getAffiliateServiceVersionResult;

    public GetAffiliateServiceVersionResponse() {
    }

    public GetAffiliateServiceVersionResponse(
           java.lang.String getAffiliateServiceVersionResult) {
           this.getAffiliateServiceVersionResult = getAffiliateServiceVersionResult;
    }


    /**
     * Gets the getAffiliateServiceVersionResult value for this GetAffiliateServiceVersionResponse.
     * 
     * @return getAffiliateServiceVersionResult
     */
    public java.lang.String getGetAffiliateServiceVersionResult() {
        return getAffiliateServiceVersionResult;
    }


    /**
     * Sets the getAffiliateServiceVersionResult value for this GetAffiliateServiceVersionResponse.
     * 
     * @param getAffiliateServiceVersionResult
     */
    public void setGetAffiliateServiceVersionResult(java.lang.String getAffiliateServiceVersionResult) {
        this.getAffiliateServiceVersionResult = getAffiliateServiceVersionResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetAffiliateServiceVersionResponse)) return false;
        GetAffiliateServiceVersionResponse other = (GetAffiliateServiceVersionResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getAffiliateServiceVersionResult==null && other.getGetAffiliateServiceVersionResult()==null) || 
             (this.getAffiliateServiceVersionResult!=null &&
              this.getAffiliateServiceVersionResult.equals(other.getGetAffiliateServiceVersionResult())));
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
        if (getGetAffiliateServiceVersionResult() != null) {
            _hashCode += getGetAffiliateServiceVersionResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetAffiliateServiceVersionResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetAffiliateServiceVersionResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getAffiliateServiceVersionResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetAffiliateServiceVersionResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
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
