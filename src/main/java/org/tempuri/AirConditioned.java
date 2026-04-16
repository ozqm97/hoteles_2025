/**
 * AirConditioned.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AirConditioned  implements java.io.Serializable {
    private int with;

    private int withOut;

    public AirConditioned() {
    }

    public AirConditioned(
           int with,
           int withOut) {
           this.with = with;
           this.withOut = withOut;
    }


    /**
     * Gets the with value for this AirConditioned.
     * 
     * @return with
     */
    public int getWith() {
        return with;
    }


    /**
     * Sets the with value for this AirConditioned.
     * 
     * @param with
     */
    public void setWith(int with) {
        this.with = with;
    }


    /**
     * Gets the withOut value for this AirConditioned.
     * 
     * @return withOut
     */
    public int getWithOut() {
        return withOut;
    }


    /**
     * Sets the withOut value for this AirConditioned.
     * 
     * @param withOut
     */
    public void setWithOut(int withOut) {
        this.withOut = withOut;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AirConditioned)) return false;
        AirConditioned other = (AirConditioned) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.with == other.getWith() &&
            this.withOut == other.getWithOut();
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
        _hashCode += getWith();
        _hashCode += getWithOut();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AirConditioned.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AirConditioned"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("with");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "With"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("withOut");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "WithOut"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
