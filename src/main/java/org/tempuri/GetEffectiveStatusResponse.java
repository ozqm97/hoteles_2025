/**
 * GetEffectiveStatusResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetEffectiveStatusResponse  implements java.io.Serializable {
    private org.tempuri.EffectivesStatus getEffectiveStatusResult;

    public GetEffectiveStatusResponse() {
    }

    public GetEffectiveStatusResponse(
           org.tempuri.EffectivesStatus getEffectiveStatusResult) {
           this.getEffectiveStatusResult = getEffectiveStatusResult;
    }


    /**
     * Gets the getEffectiveStatusResult value for this GetEffectiveStatusResponse.
     * 
     * @return getEffectiveStatusResult
     */
    public org.tempuri.EffectivesStatus getGetEffectiveStatusResult() {
        return getEffectiveStatusResult;
    }


    /**
     * Sets the getEffectiveStatusResult value for this GetEffectiveStatusResponse.
     * 
     * @param getEffectiveStatusResult
     */
    public void setGetEffectiveStatusResult(org.tempuri.EffectivesStatus getEffectiveStatusResult) {
        this.getEffectiveStatusResult = getEffectiveStatusResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetEffectiveStatusResponse)) return false;
        GetEffectiveStatusResponse other = (GetEffectiveStatusResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getEffectiveStatusResult==null && other.getGetEffectiveStatusResult()==null) || 
             (this.getEffectiveStatusResult!=null &&
              this.getEffectiveStatusResult.equals(other.getGetEffectiveStatusResult())));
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
        if (getGetEffectiveStatusResult() != null) {
            _hashCode += getGetEffectiveStatusResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetEffectiveStatusResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetEffectiveStatusResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getEffectiveStatusResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetEffectiveStatusResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "EffectivesStatus"));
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
