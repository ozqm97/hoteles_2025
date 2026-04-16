/**
 * GetAirlinesResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetAirlinesResponse  implements java.io.Serializable {
    private org.tempuri.AirlinesResponse getAirlinesResult;

    public GetAirlinesResponse() {
    }

    public GetAirlinesResponse(
           org.tempuri.AirlinesResponse getAirlinesResult) {
           this.getAirlinesResult = getAirlinesResult;
    }


    /**
     * Gets the getAirlinesResult value for this GetAirlinesResponse.
     * 
     * @return getAirlinesResult
     */
    public org.tempuri.AirlinesResponse getGetAirlinesResult() {
        return getAirlinesResult;
    }


    /**
     * Sets the getAirlinesResult value for this GetAirlinesResponse.
     * 
     * @param getAirlinesResult
     */
    public void setGetAirlinesResult(org.tempuri.AirlinesResponse getAirlinesResult) {
        this.getAirlinesResult = getAirlinesResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetAirlinesResponse)) return false;
        GetAirlinesResponse other = (GetAirlinesResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getAirlinesResult==null && other.getGetAirlinesResult()==null) || 
             (this.getAirlinesResult!=null &&
              this.getAirlinesResult.equals(other.getGetAirlinesResult())));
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
        if (getGetAirlinesResult() != null) {
            _hashCode += getGetAirlinesResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetAirlinesResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetAirlinesResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getAirlinesResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetAirlinesResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AirlinesResponse"));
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
