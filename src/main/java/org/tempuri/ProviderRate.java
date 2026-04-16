/**
 * ProviderRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ProviderRate  implements java.io.Serializable {
    private float netRate;

    private float markUp;

    private float commission;

    public ProviderRate() {
    }

    public ProviderRate(
           float netRate,
           float markUp,
           float commission) {
           this.netRate = netRate;
           this.markUp = markUp;
           this.commission = commission;
    }


    /**
     * Gets the netRate value for this ProviderRate.
     * 
     * @return netRate
     */
    public float getNetRate() {
        return netRate;
    }


    /**
     * Sets the netRate value for this ProviderRate.
     * 
     * @param netRate
     */
    public void setNetRate(float netRate) {
        this.netRate = netRate;
    }


    /**
     * Gets the markUp value for this ProviderRate.
     * 
     * @return markUp
     */
    public float getMarkUp() {
        return markUp;
    }


    /**
     * Sets the markUp value for this ProviderRate.
     * 
     * @param markUp
     */
    public void setMarkUp(float markUp) {
        this.markUp = markUp;
    }


    /**
     * Gets the commission value for this ProviderRate.
     * 
     * @return commission
     */
    public float getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this ProviderRate.
     * 
     * @param commission
     */
    public void setCommission(float commission) {
        this.commission = commission;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ProviderRate)) return false;
        ProviderRate other = (ProviderRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.netRate == other.getNetRate() &&
            this.markUp == other.getMarkUp() &&
            this.commission == other.getCommission();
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
        _hashCode += new Float(getNetRate()).hashCode();
        _hashCode += new Float(getMarkUp()).hashCode();
        _hashCode += new Float(getCommission()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ProviderRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ProviderRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("netRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NetRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("markUp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MarkUp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Commission"));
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
