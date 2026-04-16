/**
 * Transmission.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Transmission  implements java.io.Serializable {
    private int automatic;

    private int manual;

    public Transmission() {
    }

    public Transmission(
           int automatic,
           int manual) {
           this.automatic = automatic;
           this.manual = manual;
    }


    /**
     * Gets the automatic value for this Transmission.
     * 
     * @return automatic
     */
    public int getAutomatic() {
        return automatic;
    }


    /**
     * Sets the automatic value for this Transmission.
     * 
     * @param automatic
     */
    public void setAutomatic(int automatic) {
        this.automatic = automatic;
    }


    /**
     * Gets the manual value for this Transmission.
     * 
     * @return manual
     */
    public int getManual() {
        return manual;
    }


    /**
     * Sets the manual value for this Transmission.
     * 
     * @param manual
     */
    public void setManual(int manual) {
        this.manual = manual;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Transmission)) return false;
        Transmission other = (Transmission) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.automatic == other.getAutomatic() &&
            this.manual == other.getManual();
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
        _hashCode += getAutomatic();
        _hashCode += getManual();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Transmission.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Transmission"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("automatic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Automatic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("manual");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Manual"));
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
