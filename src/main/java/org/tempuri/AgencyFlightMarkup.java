/**
 * AgencyFlightMarkup.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AgencyFlightMarkup  implements java.io.Serializable {
    private float charterAmount;

    private boolean charterApply;

    private float charterPercent;

    private float markupAmount;

    private float markupPercent;

    public AgencyFlightMarkup() {
    }

    public AgencyFlightMarkup(
           float charterAmount,
           boolean charterApply,
           float charterPercent,
           float markupAmount,
           float markupPercent) {
           this.charterAmount = charterAmount;
           this.charterApply = charterApply;
           this.charterPercent = charterPercent;
           this.markupAmount = markupAmount;
           this.markupPercent = markupPercent;
    }


    /**
     * Gets the charterAmount value for this AgencyFlightMarkup.
     * 
     * @return charterAmount
     */
    public float getCharterAmount() {
        return charterAmount;
    }


    /**
     * Sets the charterAmount value for this AgencyFlightMarkup.
     * 
     * @param charterAmount
     */
    public void setCharterAmount(float charterAmount) {
        this.charterAmount = charterAmount;
    }


    /**
     * Gets the charterApply value for this AgencyFlightMarkup.
     * 
     * @return charterApply
     */
    public boolean isCharterApply() {
        return charterApply;
    }


    /**
     * Sets the charterApply value for this AgencyFlightMarkup.
     * 
     * @param charterApply
     */
    public void setCharterApply(boolean charterApply) {
        this.charterApply = charterApply;
    }


    /**
     * Gets the charterPercent value for this AgencyFlightMarkup.
     * 
     * @return charterPercent
     */
    public float getCharterPercent() {
        return charterPercent;
    }


    /**
     * Sets the charterPercent value for this AgencyFlightMarkup.
     * 
     * @param charterPercent
     */
    public void setCharterPercent(float charterPercent) {
        this.charterPercent = charterPercent;
    }


    /**
     * Gets the markupAmount value for this AgencyFlightMarkup.
     * 
     * @return markupAmount
     */
    public float getMarkupAmount() {
        return markupAmount;
    }


    /**
     * Sets the markupAmount value for this AgencyFlightMarkup.
     * 
     * @param markupAmount
     */
    public void setMarkupAmount(float markupAmount) {
        this.markupAmount = markupAmount;
    }


    /**
     * Gets the markupPercent value for this AgencyFlightMarkup.
     * 
     * @return markupPercent
     */
    public float getMarkupPercent() {
        return markupPercent;
    }


    /**
     * Sets the markupPercent value for this AgencyFlightMarkup.
     * 
     * @param markupPercent
     */
    public void setMarkupPercent(float markupPercent) {
        this.markupPercent = markupPercent;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AgencyFlightMarkup)) return false;
        AgencyFlightMarkup other = (AgencyFlightMarkup) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.charterAmount == other.getCharterAmount() &&
            this.charterApply == other.isCharterApply() &&
            this.charterPercent == other.getCharterPercent() &&
            this.markupAmount == other.getMarkupAmount() &&
            this.markupPercent == other.getMarkupPercent();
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
        _hashCode += new Float(getCharterAmount()).hashCode();
        _hashCode += (isCharterApply() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += new Float(getCharterPercent()).hashCode();
        _hashCode += new Float(getMarkupAmount()).hashCode();
        _hashCode += new Float(getMarkupPercent()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AgencyFlightMarkup.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyFlightMarkup"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("charterAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CharterAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("charterApply");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CharterApply"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("charterPercent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CharterPercent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("markupAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MarkupAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("markupPercent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MarkupPercent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
