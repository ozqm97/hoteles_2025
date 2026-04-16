/**
 * GetQuoteCarsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteCarsResponse  implements java.io.Serializable {
    private org.tempuri.QuoteCars getQuoteCarsResult;

    public GetQuoteCarsResponse() {
    }

    public GetQuoteCarsResponse(
           org.tempuri.QuoteCars getQuoteCarsResult) {
           this.getQuoteCarsResult = getQuoteCarsResult;
    }


    /**
     * Gets the getQuoteCarsResult value for this GetQuoteCarsResponse.
     * 
     * @return getQuoteCarsResult
     */
    public org.tempuri.QuoteCars getGetQuoteCarsResult() {
        return getQuoteCarsResult;
    }


    /**
     * Sets the getQuoteCarsResult value for this GetQuoteCarsResponse.
     * 
     * @param getQuoteCarsResult
     */
    public void setGetQuoteCarsResult(org.tempuri.QuoteCars getQuoteCarsResult) {
        this.getQuoteCarsResult = getQuoteCarsResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteCarsResponse)) return false;
        GetQuoteCarsResponse other = (GetQuoteCarsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuoteCarsResult==null && other.getGetQuoteCarsResult()==null) || 
             (this.getQuoteCarsResult!=null &&
              this.getQuoteCarsResult.equals(other.getGetQuoteCarsResult())));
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
        if (getGetQuoteCarsResult() != null) {
            _hashCode += getGetQuoteCarsResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteCarsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteCarsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuoteCarsResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuoteCarsResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteCars"));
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
