/**
 * AgencyPaxRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AgencyPaxRate  implements java.io.Serializable {
    private float agencyAdult;

    private float agencyChild;

    private float agencyGrossAdult;

    private float agencyGrossChild;

    public AgencyPaxRate() {
    }

    public AgencyPaxRate(
           float agencyAdult,
           float agencyChild,
           float agencyGrossAdult,
           float agencyGrossChild) {
           this.agencyAdult = agencyAdult;
           this.agencyChild = agencyChild;
           this.agencyGrossAdult = agencyGrossAdult;
           this.agencyGrossChild = agencyGrossChild;
    }


    /**
     * Gets the agencyAdult value for this AgencyPaxRate.
     * 
     * @return agencyAdult
     */
    public float getAgencyAdult() {
        return agencyAdult;
    }


    /**
     * Sets the agencyAdult value for this AgencyPaxRate.
     * 
     * @param agencyAdult
     */
    public void setAgencyAdult(float agencyAdult) {
        this.agencyAdult = agencyAdult;
    }


    /**
     * Gets the agencyChild value for this AgencyPaxRate.
     * 
     * @return agencyChild
     */
    public float getAgencyChild() {
        return agencyChild;
    }


    /**
     * Sets the agencyChild value for this AgencyPaxRate.
     * 
     * @param agencyChild
     */
    public void setAgencyChild(float agencyChild) {
        this.agencyChild = agencyChild;
    }


    /**
     * Gets the agencyGrossAdult value for this AgencyPaxRate.
     * 
     * @return agencyGrossAdult
     */
    public float getAgencyGrossAdult() {
        return agencyGrossAdult;
    }


    /**
     * Sets the agencyGrossAdult value for this AgencyPaxRate.
     * 
     * @param agencyGrossAdult
     */
    public void setAgencyGrossAdult(float agencyGrossAdult) {
        this.agencyGrossAdult = agencyGrossAdult;
    }


    /**
     * Gets the agencyGrossChild value for this AgencyPaxRate.
     * 
     * @return agencyGrossChild
     */
    public float getAgencyGrossChild() {
        return agencyGrossChild;
    }


    /**
     * Sets the agencyGrossChild value for this AgencyPaxRate.
     * 
     * @param agencyGrossChild
     */
    public void setAgencyGrossChild(float agencyGrossChild) {
        this.agencyGrossChild = agencyGrossChild;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AgencyPaxRate)) return false;
        AgencyPaxRate other = (AgencyPaxRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.agencyAdult == other.getAgencyAdult() &&
            this.agencyChild == other.getAgencyChild() &&
            this.agencyGrossAdult == other.getAgencyGrossAdult() &&
            this.agencyGrossChild == other.getAgencyGrossChild();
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
        _hashCode += new Float(getAgencyAdult()).hashCode();
        _hashCode += new Float(getAgencyChild()).hashCode();
        _hashCode += new Float(getAgencyGrossAdult()).hashCode();
        _hashCode += new Float(getAgencyGrossChild()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AgencyPaxRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPaxRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyAdult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyAdult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyChild");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyChild"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyGrossAdult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyGrossAdult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyGrossChild");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyGrossChild"));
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
