/**
 * JPSOAP_BookingInAdvance.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_BookingInAdvance  implements java.io.Serializable {
    private int minDays;  // attribute

    private int maxDays;  // attribute

    public JPSOAP_BookingInAdvance() {
    }

    public JPSOAP_BookingInAdvance(
           int minDays,
           int maxDays) {
           this.minDays = minDays;
           this.maxDays = maxDays;
    }


    /**
     * Gets the minDays value for this JPSOAP_BookingInAdvance.
     * 
     * @return minDays
     */
    public int getMinDays() {
        return minDays;
    }


    /**
     * Sets the minDays value for this JPSOAP_BookingInAdvance.
     * 
     * @param minDays
     */
    public void setMinDays(int minDays) {
        this.minDays = minDays;
    }


    /**
     * Gets the maxDays value for this JPSOAP_BookingInAdvance.
     * 
     * @return maxDays
     */
    public int getMaxDays() {
        return maxDays;
    }


    /**
     * Sets the maxDays value for this JPSOAP_BookingInAdvance.
     * 
     * @param maxDays
     */
    public void setMaxDays(int maxDays) {
        this.maxDays = maxDays;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_BookingInAdvance)) return false;
        JPSOAP_BookingInAdvance other = (JPSOAP_BookingInAdvance) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.minDays == other.getMinDays() &&
            this.maxDays == other.getMaxDays();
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
        _hashCode += getMinDays();
        _hashCode += getMaxDays();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_BookingInAdvance.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_BookingInAdvance"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minDays");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinDays"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxDays");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxDays"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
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
