/**
 * AgencyCommissionConfiguration.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AgencyCommissionConfiguration  implements java.io.Serializable {
    private float advertisementPercent;  // attribute

    private float commissionPercent;  // attribute

    private float paymentMethodCommissionPercent;  // attribute

    private boolean withCreditCard;  // attribute

    public AgencyCommissionConfiguration() {
    }

    public AgencyCommissionConfiguration(
           float advertisementPercent,
           float commissionPercent,
           float paymentMethodCommissionPercent,
           boolean withCreditCard) {
           this.advertisementPercent = advertisementPercent;
           this.commissionPercent = commissionPercent;
           this.paymentMethodCommissionPercent = paymentMethodCommissionPercent;
           this.withCreditCard = withCreditCard;
    }


    /**
     * Gets the advertisementPercent value for this AgencyCommissionConfiguration.
     * 
     * @return advertisementPercent
     */
    public float getAdvertisementPercent() {
        return advertisementPercent;
    }


    /**
     * Sets the advertisementPercent value for this AgencyCommissionConfiguration.
     * 
     * @param advertisementPercent
     */
    public void setAdvertisementPercent(float advertisementPercent) {
        this.advertisementPercent = advertisementPercent;
    }


    /**
     * Gets the commissionPercent value for this AgencyCommissionConfiguration.
     * 
     * @return commissionPercent
     */
    public float getCommissionPercent() {
        return commissionPercent;
    }


    /**
     * Sets the commissionPercent value for this AgencyCommissionConfiguration.
     * 
     * @param commissionPercent
     */
    public void setCommissionPercent(float commissionPercent) {
        this.commissionPercent = commissionPercent;
    }


    /**
     * Gets the paymentMethodCommissionPercent value for this AgencyCommissionConfiguration.
     * 
     * @return paymentMethodCommissionPercent
     */
    public float getPaymentMethodCommissionPercent() {
        return paymentMethodCommissionPercent;
    }


    /**
     * Sets the paymentMethodCommissionPercent value for this AgencyCommissionConfiguration.
     * 
     * @param paymentMethodCommissionPercent
     */
    public void setPaymentMethodCommissionPercent(float paymentMethodCommissionPercent) {
        this.paymentMethodCommissionPercent = paymentMethodCommissionPercent;
    }


    /**
     * Gets the withCreditCard value for this AgencyCommissionConfiguration.
     * 
     * @return withCreditCard
     */
    public boolean isWithCreditCard() {
        return withCreditCard;
    }


    /**
     * Sets the withCreditCard value for this AgencyCommissionConfiguration.
     * 
     * @param withCreditCard
     */
    public void setWithCreditCard(boolean withCreditCard) {
        this.withCreditCard = withCreditCard;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AgencyCommissionConfiguration)) return false;
        AgencyCommissionConfiguration other = (AgencyCommissionConfiguration) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.advertisementPercent == other.getAdvertisementPercent() &&
            this.commissionPercent == other.getCommissionPercent() &&
            this.paymentMethodCommissionPercent == other.getPaymentMethodCommissionPercent() &&
            this.withCreditCard == other.isWithCreditCard();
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
        _hashCode += new Float(getAdvertisementPercent()).hashCode();
        _hashCode += new Float(getCommissionPercent()).hashCode();
        _hashCode += new Float(getPaymentMethodCommissionPercent()).hashCode();
        _hashCode += (isWithCreditCard() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AgencyCommissionConfiguration.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyCommissionConfiguration"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("advertisementPercent");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AdvertisementPercent"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("commissionPercent");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CommissionPercent"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentMethodCommissionPercent");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentMethodCommissionPercent"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("withCreditCard");
        attrField.setXmlName(new javax.xml.namespace.QName("", "WithCreditCard"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
