/**
 * FlightMarkup.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FlightMarkup  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private java.lang.String currency;

    private float amount;  // attribute

    private org.tempuri.DealType dealType;  // attribute

    private float percentage;  // attribute

    private java.lang.String promotionCode;  // attribute

    public FlightMarkup() {
    }

    public FlightMarkup(
           int id,
           java.lang.String name,
           java.lang.String description,
           float amount,
           org.tempuri.DealType dealType,
           float percentage,
           java.lang.String promotionCode,
           java.lang.String currency) {
        super(
            id,
            name,
            description);
        this.amount = amount;
        this.dealType = dealType;
        this.percentage = percentage;
        this.promotionCode = promotionCode;
        this.currency = currency;
    }


    /**
     * Gets the currency value for this FlightMarkup.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this FlightMarkup.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the amount value for this FlightMarkup.
     * 
     * @return amount
     */
    public float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this FlightMarkup.
     * 
     * @param amount
     */
    public void setAmount(float amount) {
        this.amount = amount;
    }


    /**
     * Gets the dealType value for this FlightMarkup.
     * 
     * @return dealType
     */
    public org.tempuri.DealType getDealType() {
        return dealType;
    }


    /**
     * Sets the dealType value for this FlightMarkup.
     * 
     * @param dealType
     */
    public void setDealType(org.tempuri.DealType dealType) {
        this.dealType = dealType;
    }


    /**
     * Gets the percentage value for this FlightMarkup.
     * 
     * @return percentage
     */
    public float getPercentage() {
        return percentage;
    }


    /**
     * Sets the percentage value for this FlightMarkup.
     * 
     * @param percentage
     */
    public void setPercentage(float percentage) {
        this.percentage = percentage;
    }


    /**
     * Gets the promotionCode value for this FlightMarkup.
     * 
     * @return promotionCode
     */
    public java.lang.String getPromotionCode() {
        return promotionCode;
    }


    /**
     * Sets the promotionCode value for this FlightMarkup.
     * 
     * @param promotionCode
     */
    public void setPromotionCode(java.lang.String promotionCode) {
        this.promotionCode = promotionCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightMarkup)) return false;
        FlightMarkup other = (FlightMarkup) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            this.amount == other.getAmount() &&
            ((this.dealType==null && other.getDealType()==null) || 
             (this.dealType!=null &&
              this.dealType.equals(other.getDealType()))) &&
            this.percentage == other.getPercentage() &&
            ((this.promotionCode==null && other.getPromotionCode()==null) || 
             (this.promotionCode!=null &&
              this.promotionCode.equals(other.getPromotionCode())));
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
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        _hashCode += new Float(getAmount()).hashCode();
        if (getDealType() != null) {
            _hashCode += getDealType().hashCode();
        }
        _hashCode += new Float(getPercentage()).hashCode();
        if (getPromotionCode() != null) {
            _hashCode += getPromotionCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FlightMarkup.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightMarkup"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("amount");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Amount"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dealType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DealType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DealType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("percentage");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Percentage"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("promotionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PromotionCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("currency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
