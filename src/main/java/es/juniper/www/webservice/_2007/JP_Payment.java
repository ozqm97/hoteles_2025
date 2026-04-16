/**
 * JP_Payment.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Payment  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PaymentPrice price;

    private es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard;

    private java.lang.Integer installments;

    private java.lang.Integer alternateReceiptCode;

    private java.lang.String externalPaymentReference;

    private es.juniper.www.webservice._2007.JP_PaymentAction action;

    private java.lang.String paymentType;  // attribute

    public JP_Payment() {
    }

    public JP_Payment(
           es.juniper.www.webservice._2007.JP_PaymentPrice price,
           es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard,
           java.lang.Integer installments,
           java.lang.Integer alternateReceiptCode,
           java.lang.String externalPaymentReference,
           es.juniper.www.webservice._2007.JP_PaymentAction action,
           java.lang.String paymentType) {
           this.price = price;
           this.creditCard = creditCard;
           this.installments = installments;
           this.alternateReceiptCode = alternateReceiptCode;
           this.externalPaymentReference = externalPaymentReference;
           this.action = action;
           this.paymentType = paymentType;
    }


    /**
     * Gets the price value for this JP_Payment.
     * 
     * @return price
     */
    public es.juniper.www.webservice._2007.JP_PaymentPrice getPrice() {
        return price;
    }


    /**
     * Sets the price value for this JP_Payment.
     * 
     * @param price
     */
    public void setPrice(es.juniper.www.webservice._2007.JP_PaymentPrice price) {
        this.price = price;
    }


    /**
     * Gets the creditCard value for this JP_Payment.
     * 
     * @return creditCard
     */
    public es.juniper.www.webservice._2007.JP_CreditCardInfo getCreditCard() {
        return creditCard;
    }


    /**
     * Sets the creditCard value for this JP_Payment.
     * 
     * @param creditCard
     */
    public void setCreditCard(es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard) {
        this.creditCard = creditCard;
    }


    /**
     * Gets the installments value for this JP_Payment.
     * 
     * @return installments
     */
    public java.lang.Integer getInstallments() {
        return installments;
    }


    /**
     * Sets the installments value for this JP_Payment.
     * 
     * @param installments
     */
    public void setInstallments(java.lang.Integer installments) {
        this.installments = installments;
    }


    /**
     * Gets the alternateReceiptCode value for this JP_Payment.
     * 
     * @return alternateReceiptCode
     */
    public java.lang.Integer getAlternateReceiptCode() {
        return alternateReceiptCode;
    }


    /**
     * Sets the alternateReceiptCode value for this JP_Payment.
     * 
     * @param alternateReceiptCode
     */
    public void setAlternateReceiptCode(java.lang.Integer alternateReceiptCode) {
        this.alternateReceiptCode = alternateReceiptCode;
    }


    /**
     * Gets the externalPaymentReference value for this JP_Payment.
     * 
     * @return externalPaymentReference
     */
    public java.lang.String getExternalPaymentReference() {
        return externalPaymentReference;
    }


    /**
     * Sets the externalPaymentReference value for this JP_Payment.
     * 
     * @param externalPaymentReference
     */
    public void setExternalPaymentReference(java.lang.String externalPaymentReference) {
        this.externalPaymentReference = externalPaymentReference;
    }


    /**
     * Gets the action value for this JP_Payment.
     * 
     * @return action
     */
    public es.juniper.www.webservice._2007.JP_PaymentAction getAction() {
        return action;
    }


    /**
     * Sets the action value for this JP_Payment.
     * 
     * @param action
     */
    public void setAction(es.juniper.www.webservice._2007.JP_PaymentAction action) {
        this.action = action;
    }


    /**
     * Gets the paymentType value for this JP_Payment.
     * 
     * @return paymentType
     */
    public java.lang.String getPaymentType() {
        return paymentType;
    }


    /**
     * Sets the paymentType value for this JP_Payment.
     * 
     * @param paymentType
     */
    public void setPaymentType(java.lang.String paymentType) {
        this.paymentType = paymentType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Payment)) return false;
        JP_Payment other = (JP_Payment) obj;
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
            ((this.creditCard==null && other.getCreditCard()==null) || 
             (this.creditCard!=null &&
              this.creditCard.equals(other.getCreditCard()))) &&
            ((this.installments==null && other.getInstallments()==null) || 
             (this.installments!=null &&
              this.installments.equals(other.getInstallments()))) &&
            ((this.alternateReceiptCode==null && other.getAlternateReceiptCode()==null) || 
             (this.alternateReceiptCode!=null &&
              this.alternateReceiptCode.equals(other.getAlternateReceiptCode()))) &&
            ((this.externalPaymentReference==null && other.getExternalPaymentReference()==null) || 
             (this.externalPaymentReference!=null &&
              this.externalPaymentReference.equals(other.getExternalPaymentReference()))) &&
            ((this.action==null && other.getAction()==null) || 
             (this.action!=null &&
              this.action.equals(other.getAction()))) &&
            ((this.paymentType==null && other.getPaymentType()==null) || 
             (this.paymentType!=null &&
              this.paymentType.equals(other.getPaymentType())));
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
        if (getCreditCard() != null) {
            _hashCode += getCreditCard().hashCode();
        }
        if (getInstallments() != null) {
            _hashCode += getInstallments().hashCode();
        }
        if (getAlternateReceiptCode() != null) {
            _hashCode += getAlternateReceiptCode().hashCode();
        }
        if (getExternalPaymentReference() != null) {
            _hashCode += getExternalPaymentReference().hashCode();
        }
        if (getAction() != null) {
            _hashCode += getAction().hashCode();
        }
        if (getPaymentType() != null) {
            _hashCode += getPaymentType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Payment.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Payment"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creditCard");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CreditCard"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CreditCardInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("installments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Installments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("alternateReceiptCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AlternateReceiptCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalPaymentReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalPaymentReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("action");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Action"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Payment>Action"));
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
