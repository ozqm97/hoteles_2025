/**
 * GetMealsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class GetMealsResponse  implements java.io.Serializable {
    private org.tempuri.Meals getMealsResult;

    public GetMealsResponse() {
    }

    public GetMealsResponse(
           org.tempuri.Meals getMealsResult) {
           this.getMealsResult = getMealsResult;
    }


    /**
     * Gets the getMealsResult value for this GetMealsResponse.
     * 
     * @return getMealsResult
     */
    public org.tempuri.Meals getGetMealsResult() {
        return getMealsResult;
    }


    /**
     * Sets the getMealsResult value for this GetMealsResponse.
     * 
     * @param getMealsResult
     */
    public void setGetMealsResult(org.tempuri.Meals getMealsResult) {
        this.getMealsResult = getMealsResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof GetMealsResponse)) return false;
        GetMealsResponse other = (GetMealsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.getMealsResult==null && other.getGetMealsResult()==null) || 
             (this.getMealsResult!=null &&
              this.getMealsResult.equals(other.getGetMealsResult())));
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
        if (getGetMealsResult() != null) {
            _hashCode += getGetMealsResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(GetMealsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">GetMealsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("getMealsResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GetMealsResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Meals"));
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
