/**
 * AirportReference.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AirportReference  implements java.io.Serializable {
    private float distanceTo;

    private int minutesTo;

    public AirportReference() {
    }

    public AirportReference(
           float distanceTo,
           int minutesTo) {
           this.distanceTo = distanceTo;
           this.minutesTo = minutesTo;
    }


    /**
     * Gets the distanceTo value for this AirportReference.
     * 
     * @return distanceTo
     */
    public float getDistanceTo() {
        return distanceTo;
    }


    /**
     * Sets the distanceTo value for this AirportReference.
     * 
     * @param distanceTo
     */
    public void setDistanceTo(float distanceTo) {
        this.distanceTo = distanceTo;
    }


    /**
     * Gets the minutesTo value for this AirportReference.
     * 
     * @return minutesTo
     */
    public int getMinutesTo() {
        return minutesTo;
    }


    /**
     * Sets the minutesTo value for this AirportReference.
     * 
     * @param minutesTo
     */
    public void setMinutesTo(int minutesTo) {
        this.minutesTo = minutesTo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AirportReference)) return false;
        AirportReference other = (AirportReference) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.distanceTo == other.getDistanceTo() &&
            this.minutesTo == other.getMinutesTo();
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
        _hashCode += new Float(getDistanceTo()).hashCode();
        _hashCode += getMinutesTo();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AirportReference.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AirportReference"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("distanceTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DistanceTo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minutesTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinutesTo"));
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
