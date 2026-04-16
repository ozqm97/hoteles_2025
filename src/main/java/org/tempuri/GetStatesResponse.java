/**
 * GetStatesResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetStatesResponse  implements java.io.Serializable {
    private org.tempuri.StatesResponse getStatesResult;

    public GetStatesResponse() {
    }

    public GetStatesResponse(
           org.tempuri.StatesResponse getStatesResult) {
           this.getStatesResult = getStatesResult;
    }


    /**
     * Gets the getStatesResult value for this GetStatesResponse.
     * 
     * @return getStatesResult
     */
    public org.tempuri.StatesResponse getGetStatesResult() {
        return getStatesResult;
    }


    /**
     * Sets the getStatesResult value for this GetStatesResponse.
     * 
     * @param getStatesResult
     */
    public void setGetStatesResult(org.tempuri.StatesResponse getStatesResult) {
        this.getStatesResult = getStatesResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetStatesResponse)) return false;
        GetStatesResponse other = (GetStatesResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getStatesResult==null && other.getGetStatesResult()==null) || 
             (this.getStatesResult!=null &&
              this.getStatesResult.equals(other.getGetStatesResult())));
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
        if (getGetStatesResult() != null) {
            _hashCode += getGetStatesResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetStatesResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetStatesResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getStatesResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetStatesResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "StatesResponse"));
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
