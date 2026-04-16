/**
 * JP_PaymentInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PaymentInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PaymentPrice price;

    private java.lang.String orderCode;  // attribute

    private java.lang.String paymentCode;  // attribute

    private java.lang.String acceptanceCode;  // attribute

    private int ECI;  // attribute

    private java.lang.String paymentMethod;  // attribute

    private java.lang.String brandCard;  // attribute

    public JP_PaymentInfo() {
    }

    public JP_PaymentInfo(
           es.juniper.www.webservice._2007.JP_PaymentPrice price,
           java.lang.String orderCode,
           java.lang.String paymentCode,
           java.lang.String acceptanceCode,
           int ECI,
           java.lang.String paymentMethod,
           java.lang.String brandCard) {
           this.price = price;
           this.orderCode = orderCode;
           this.paymentCode = paymentCode;
           this.acceptanceCode = acceptanceCode;
           this.ECI = ECI;
           this.paymentMethod = paymentMethod;
           this.brandCard = brandCard;
    }


    /**
     * Gets the price value for this JP_PaymentInfo.
     * 
     * @return price
     */
    public es.juniper.www.webservice._2007.JP_PaymentPrice getPrice() {
        return price;
    }


    /**
     * Sets the price value for this JP_PaymentInfo.
     * 
     * @param price
     */
    public void setPrice(es.juniper.www.webservice._2007.JP_PaymentPrice price) {
        this.price = price;
    }


    /**
     * Gets the orderCode value for this JP_PaymentInfo.
     * 
     * @return orderCode
     */
    public java.lang.String getOrderCode() {
        return orderCode;
    }


    /**
     * Sets the orderCode value for this JP_PaymentInfo.
     * 
     * @param orderCode
     */
    public void setOrderCode(java.lang.String orderCode) {
        this.orderCode = orderCode;
    }


    /**
     * Gets the paymentCode value for this JP_PaymentInfo.
     * 
     * @return paymentCode
     */
    public java.lang.String getPaymentCode() {
        return paymentCode;
    }


    /**
     * Sets the paymentCode value for this JP_PaymentInfo.
     * 
     * @param paymentCode
     */
    public void setPaymentCode(java.lang.String paymentCode) {
        this.paymentCode = paymentCode;
    }


    /**
     * Gets the acceptanceCode value for this JP_PaymentInfo.
     * 
     * @return acceptanceCode
     */
    public java.lang.String getAcceptanceCode() {
        return acceptanceCode;
    }


    /**
     * Sets the acceptanceCode value for this JP_PaymentInfo.
     * 
     * @param acceptanceCode
     */
    public void setAcceptanceCode(java.lang.String acceptanceCode) {
        this.acceptanceCode = acceptanceCode;
    }


    /**
     * Gets the ECI value for this JP_PaymentInfo.
     * 
     * @return ECI
     */
    public int getECI() {
        return ECI;
    }


    /**
     * Sets the ECI value for this JP_PaymentInfo.
     * 
     * @param ECI
     */
    public void setECI(int ECI) {
        this.ECI = ECI;
    }


    /**
     * Gets the paymentMethod value for this JP_PaymentInfo.
     * 
     * @return paymentMethod
     */
    public java.lang.String getPaymentMethod() {
        return paymentMethod;
    }


    /**
     * Sets the paymentMethod value for this JP_PaymentInfo.
     * 
     * @param paymentMethod
     */
    public void setPaymentMethod(java.lang.String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }


    /**
     * Gets the brandCard value for this JP_PaymentInfo.
     * 
     * @return brandCard
     */
    public java.lang.String getBrandCard() {
        return brandCard;
    }


    /**
     * Sets the brandCard value for this JP_PaymentInfo.
     * 
     * @param brandCard
     */
    public void setBrandCard(java.lang.String brandCard) {
        this.brandCard = brandCard;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PaymentInfo)) return false;
        JP_PaymentInfo other = (JP_PaymentInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice()))) &&
            ((this.orderCode==null && other.getOrderCode()==null) || 
             (this.orderCode!=null &&
              this.orderCode.equals(other.getOrderCode()))) &&
            ((this.paymentCode==null && other.getPaymentCode()==null) || 
             (this.paymentCode!=null &&
              this.paymentCode.equals(other.getPaymentCode()))) &&
            ((this.acceptanceCode==null && other.getAcceptanceCode()==null) || 
             (this.acceptanceCode!=null &&
              this.acceptanceCode.equals(other.getAcceptanceCode()))) &&
            this.ECI == other.getECI() &&
            ((this.paymentMethod==null && other.getPaymentMethod()==null) || 
             (this.paymentMethod!=null &&
              this.paymentMethod.equals(other.getPaymentMethod()))) &&
            ((this.brandCard==null && other.getBrandCard()==null) || 
             (this.brandCard!=null &&
              this.brandCard.equals(other.getBrandCard())));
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
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        if (getOrderCode() != null) {
            _hashCode += getOrderCode().hashCode();
        }
        if (getPaymentCode() != null) {
            _hashCode += getPaymentCode().hashCode();
        }
        if (getAcceptanceCode() != null) {
            _hashCode += getAcceptanceCode().hashCode();
        }
        _hashCode += getECI();
        if (getPaymentMethod() != null) {
            _hashCode += getPaymentMethod().hashCode();
        }
        if (getBrandCard() != null) {
            _hashCode += getBrandCard().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PaymentInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("orderCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OrderCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("acceptanceCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AcceptanceCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ECI");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ECI"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentMethod");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentMethod"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("brandCard");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BrandCard"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentPrice"));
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
