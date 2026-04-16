/**
 * Payment.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Payment  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.CreditCardDetail creditCard;

    private float interestRate;

    private org.tempuri.PaymentMeans mean;

    private int months;

    private int order;

    public Payment() {
    }

    public Payment(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.CreditCardDetail creditCard,
           float interestRate,
           org.tempuri.PaymentMeans mean,
           int months,
           int order) {
        super(
            id,
            name,
            description);
        this.creditCard = creditCard;
        this.interestRate = interestRate;
        this.mean = mean;
        this.months = months;
        this.order = order;
    }


    /**
     * Gets the creditCard value for this Payment.
     * 
     * @return creditCard
     */
    public org.tempuri.CreditCardDetail getCreditCard() {
        return creditCard;
    }


    /**
     * Sets the creditCard value for this Payment.
     * 
     * @param creditCard
     */
    public void setCreditCard(org.tempuri.CreditCardDetail creditCard) {
        this.creditCard = creditCard;
    }


    /**
     * Gets the interestRate value for this Payment.
     * 
     * @return interestRate
     */
    public float getInterestRate() {
        return interestRate;
    }


    /**
     * Sets the interestRate value for this Payment.
     * 
     * @param interestRate
     */
    public void setInterestRate(float interestRate) {
        this.interestRate = interestRate;
    }


    /**
     * Gets the mean value for this Payment.
     * 
     * @return mean
     */
    public org.tempuri.PaymentMeans getMean() {
        return mean;
    }


    /**
     * Sets the mean value for this Payment.
     * 
     * @param mean
     */
    public void setMean(org.tempuri.PaymentMeans mean) {
        this.mean = mean;
    }


    /**
     * Gets the months value for this Payment.
     * 
     * @return months
     */
    public int getMonths() {
        return months;
    }


    /**
     * Sets the months value for this Payment.
     * 
     * @param months
     */
    public void setMonths(int months) {
        this.months = months;
    }


    /**
     * Gets the order value for this Payment.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this Payment.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Payment)) return false;
        Payment other = (Payment) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.creditCard==null && other.getCreditCard()==null) || 
             (this.creditCard!=null &&
              this.creditCard.equals(other.getCreditCard()))) &&
            this.interestRate == other.getInterestRate() &&
            ((this.mean==null && other.getMean()==null) || 
             (this.mean!=null &&
              this.mean.equals(other.getMean()))) &&
            this.months == other.getMonths() &&
            this.order == other.getOrder();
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
        if (getCreditCard() != null) {
            _hashCode += getCreditCard().hashCode();
        }
        _hashCode += new Float(getInterestRate()).hashCode();
        if (getMean() != null) {
            _hashCode += getMean().hashCode();
        }
        _hashCode += getMonths();
        _hashCode += getOrder();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Payment.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Payment"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creditCard");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CreditCard"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CreditCardDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("interestRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "InterestRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mean");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Mean"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentMeans"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("months");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Months"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("order");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Order"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
