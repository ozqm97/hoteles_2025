/**
 * GetQuoteToursResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetQuoteToursResponse  implements java.io.Serializable {
    private org.tempuri.QuoteTours getQuoteToursResult;

    public GetQuoteToursResponse() {
    }

    public GetQuoteToursResponse(
           org.tempuri.QuoteTours getQuoteToursResult) {
           this.getQuoteToursResult = getQuoteToursResult;
    }


    /**
     * Gets the getQuoteToursResult value for this GetQuoteToursResponse.
     * 
     * @return getQuoteToursResult
     */
    public org.tempuri.QuoteTours getGetQuoteToursResult() {
        return getQuoteToursResult;
    }


    /**
     * Sets the getQuoteToursResult value for this GetQuoteToursResponse.
     * 
     * @param getQuoteToursResult
     */
    public void setGetQuoteToursResult(org.tempuri.QuoteTours getQuoteToursResult) {
        this.getQuoteToursResult = getQuoteToursResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetQuoteToursResponse)) return false;
        GetQuoteToursResponse other = (GetQuoteToursResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getQuoteToursResult==null && other.getGetQuoteToursResult()==null) || 
             (this.getQuoteToursResult!=null &&
              this.getQuoteToursResult.equals(other.getGetQuoteToursResult())));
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
        if (getGetQuoteToursResult() != null) {
            _hashCode += getGetQuoteToursResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetQuoteToursResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetQuoteToursResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getQuoteToursResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetQuoteToursResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteTours"));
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
