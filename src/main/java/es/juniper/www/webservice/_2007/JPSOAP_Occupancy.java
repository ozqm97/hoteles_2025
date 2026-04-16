/**
 * JPSOAP_Occupancy.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_Occupancy  implements java.io.Serializable {
    private int minAdult;  // attribute

    private int maxAdult;  // attribute

    private int minChild;  // attribute

    private int maxChild;  // attribute

    public JPSOAP_Occupancy() {
    }

    public JPSOAP_Occupancy(
           int minAdult,
           int maxAdult,
           int minChild,
           int maxChild) {
           this.minAdult = minAdult;
           this.maxAdult = maxAdult;
           this.minChild = minChild;
           this.maxChild = maxChild;
    }


    /**
     * Gets the minAdult value for this JPSOAP_Occupancy.
     * 
     * @return minAdult
     */
    public int getMinAdult() {
        return minAdult;
    }


    /**
     * Sets the minAdult value for this JPSOAP_Occupancy.
     * 
     * @param minAdult
     */
    public void setMinAdult(int minAdult) {
        this.minAdult = minAdult;
    }


    /**
     * Gets the maxAdult value for this JPSOAP_Occupancy.
     * 
     * @return maxAdult
     */
    public int getMaxAdult() {
        return maxAdult;
    }


    /**
     * Sets the maxAdult value for this JPSOAP_Occupancy.
     * 
     * @param maxAdult
     */
    public void setMaxAdult(int maxAdult) {
        this.maxAdult = maxAdult;
    }


    /**
     * Gets the minChild value for this JPSOAP_Occupancy.
     * 
     * @return minChild
     */
    public int getMinChild() {
        return minChild;
    }


    /**
     * Sets the minChild value for this JPSOAP_Occupancy.
     * 
     * @param minChild
     */
    public void setMinChild(int minChild) {
        this.minChild = minChild;
    }


    /**
     * Gets the maxChild value for this JPSOAP_Occupancy.
     * 
     * @return maxChild
     */
    public int getMaxChild() {
        return maxChild;
    }


    /**
     * Sets the maxChild value for this JPSOAP_Occupancy.
     * 
     * @param maxChild
     */
    public void setMaxChild(int maxChild) {
        this.maxChild = maxChild;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_Occupancy)) return false;
        JPSOAP_Occupancy other = (JPSOAP_Occupancy) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.minAdult == other.getMinAdult() &&
            this.maxAdult == other.getMaxAdult() &&
            this.minChild == other.getMinChild() &&
            this.maxChild == other.getMaxChild();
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
        _hashCode += getMinAdult();
        _hashCode += getMaxAdult();
        _hashCode += getMinChild();
        _hashCode += getMaxChild();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_Occupancy.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Occupancy"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minAdult");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinAdult"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxAdult");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxAdult"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minChild");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinChild"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxChild");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxChild"));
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
