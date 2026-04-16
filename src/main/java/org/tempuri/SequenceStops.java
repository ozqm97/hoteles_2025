/**
 * SequenceStops.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class SequenceStops  implements java.io.Serializable {
    private int secuence;

    private int stop;

    public SequenceStops() {
    }

    public SequenceStops(
           int secuence,
           int stop) {
           this.secuence = secuence;
           this.stop = stop;
    }


    /**
     * Gets the secuence value for this SequenceStops.
     * 
     * @return secuence
     */
    public int getSecuence() {
        return secuence;
    }


    /**
     * Sets the secuence value for this SequenceStops.
     * 
     * @param secuence
     */
    public void setSecuence(int secuence) {
        this.secuence = secuence;
    }


    /**
     * Gets the stop value for this SequenceStops.
     * 
     * @return stop
     */
    public int getStop() {
        return stop;
    }


    /**
     * Sets the stop value for this SequenceStops.
     * 
     * @param stop
     */
    public void setStop(int stop) {
        this.stop = stop;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SequenceStops)) return false;
        SequenceStops other = (SequenceStops) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.secuence == other.getSecuence() &&
            this.stop == other.getStop();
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
        _hashCode += getSecuence();
        _hashCode += getStop();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SequenceStops.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceStops"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("secuence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Secuence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stop");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Stop"));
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
