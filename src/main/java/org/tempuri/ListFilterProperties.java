/**
 * ListFilterProperties.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ListFilterProperties  implements java.io.Serializable {
    private org.tempuri.AirConditioned airConditioned;

    private org.tempuri.Transmission transmission;

    public ListFilterProperties() {
    }

    public ListFilterProperties(
           org.tempuri.AirConditioned airConditioned,
           org.tempuri.Transmission transmission) {
           this.airConditioned = airConditioned;
           this.transmission = transmission;
    }


    /**
     * Gets the airConditioned value for this ListFilterProperties.
     * 
     * @return airConditioned
     */
    public org.tempuri.AirConditioned getAirConditioned() {
        return airConditioned;
    }


    /**
     * Sets the airConditioned value for this ListFilterProperties.
     * 
     * @param airConditioned
     */
    public void setAirConditioned(org.tempuri.AirConditioned airConditioned) {
        this.airConditioned = airConditioned;
    }


    /**
     * Gets the transmission value for this ListFilterProperties.
     * 
     * @return transmission
     */
    public org.tempuri.Transmission getTransmission() {
        return transmission;
    }


    /**
     * Sets the transmission value for this ListFilterProperties.
     * 
     * @param transmission
     */
    public void setTransmission(org.tempuri.Transmission transmission) {
        this.transmission = transmission;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListFilterProperties)) return false;
        ListFilterProperties other = (ListFilterProperties) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.airConditioned==null && other.getAirConditioned()==null) || 
             (this.airConditioned!=null &&
              this.airConditioned.equals(other.getAirConditioned()))) &&
            ((this.transmission==null && other.getTransmission()==null) || 
             (this.transmission!=null &&
              this.transmission.equals(other.getTransmission())));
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
        if (getAirConditioned() != null) {
            _hashCode += getAirConditioned().hashCode();
        }
        if (getTransmission() != null) {
            _hashCode += getTransmission().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ListFilterProperties.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ListFilterProperties"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airConditioned");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AirConditioned"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AirConditioned"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transmission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Transmission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Transmission"));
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
