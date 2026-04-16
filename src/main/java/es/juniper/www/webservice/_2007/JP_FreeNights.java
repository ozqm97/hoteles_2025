/**
 * JP_FreeNights.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FreeNights  implements java.io.Serializable {
    private int nights;  // attribute

    private int free;  // attribute

    public JP_FreeNights() {
    }

    public JP_FreeNights(
           int nights,
           int free) {
           this.nights = nights;
           this.free = free;
    }


    /**
     * Gets the nights value for this JP_FreeNights.
     * 
     * @return nights
     */
    public int getNights() {
        return nights;
    }


    /**
     * Sets the nights value for this JP_FreeNights.
     * 
     * @param nights
     */
    public void setNights(int nights) {
        this.nights = nights;
    }


    /**
     * Gets the free value for this JP_FreeNights.
     * 
     * @return free
     */
    public int getFree() {
        return free;
    }


    /**
     * Sets the free value for this JP_FreeNights.
     * 
     * @param free
     */
    public void setFree(int free) {
        this.free = free;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FreeNights)) return false;
        JP_FreeNights other = (JP_FreeNights) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.nights == other.getNights() &&
            this.free == other.getFree();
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
        _hashCode += getNights();
        _hashCode += getFree();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FreeNights.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FreeNights"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Nights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("free");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Free"));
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
