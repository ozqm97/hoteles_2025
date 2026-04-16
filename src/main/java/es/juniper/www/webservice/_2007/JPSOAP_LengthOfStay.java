/**
 * JPSOAP_LengthOfStay.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_LengthOfStay  extends es.juniper.www.webservice._2007.JPSOAP_DateIntervals  implements java.io.Serializable {
    private int minNights;  // attribute

    private int maxNights;  // attribute

    public JPSOAP_LengthOfStay() {
    }

    public JPSOAP_LengthOfStay(
           java.util.Date from,
           java.util.Date to,
           int minNights,
           int maxNights) {
        super(
            from,
            to);
        this.minNights = minNights;
        this.maxNights = maxNights;
    }


    /**
     * Gets the minNights value for this JPSOAP_LengthOfStay.
     * 
     * @return minNights
     */
    public int getMinNights() {
        return minNights;
    }


    /**
     * Sets the minNights value for this JPSOAP_LengthOfStay.
     * 
     * @param minNights
     */
    public void setMinNights(int minNights) {
        this.minNights = minNights;
    }


    /**
     * Gets the maxNights value for this JPSOAP_LengthOfStay.
     * 
     * @return maxNights
     */
    public int getMaxNights() {
        return maxNights;
    }


    /**
     * Sets the maxNights value for this JPSOAP_LengthOfStay.
     * 
     * @param maxNights
     */
    public void setMaxNights(int maxNights) {
        this.maxNights = maxNights;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_LengthOfStay)) return false;
        JPSOAP_LengthOfStay other = (JPSOAP_LengthOfStay) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.minNights == other.getMinNights() &&
            this.maxNights == other.getMaxNights();
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        _hashCode += getMinNights();
        _hashCode += getMaxNights();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_LengthOfStay.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_LengthOfStay"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minNights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinNights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxNights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxNights"));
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
