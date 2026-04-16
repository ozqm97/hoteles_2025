/**
 * PaymentRelationship.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class PaymentRelationship  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.BaseCatalogClassInt classifier;

    private org.tempuri.CreditCardDetail creditCard;

    private org.tempuri.Image image;

    private float interest;

    private org.tempuri.PaymentMeans mean;

    private org.tempuri.MerchantType merchant;

    private int months;

    private int order;

    private org.tempuri.BaseCatalogClassInt subClassifier;

    public PaymentRelationship() {
    }

    public PaymentRelationship(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.BaseCatalogClassInt classifier,
           org.tempuri.CreditCardDetail creditCard,
           org.tempuri.Image image,
           float interest,
           org.tempuri.PaymentMeans mean,
           org.tempuri.MerchantType merchant,
           int months,
           int order,
           org.tempuri.BaseCatalogClassInt subClassifier) {
        super(
            id,
            name,
            description);
        this.classifier = classifier;
        this.creditCard = creditCard;
        this.image = image;
        this.interest = interest;
        this.mean = mean;
        this.merchant = merchant;
        this.months = months;
        this.order = order;
        this.subClassifier = subClassifier;
    }


    /**
     * Gets the classifier value for this PaymentRelationship.
     * 
     * @return classifier
     */
    public org.tempuri.BaseCatalogClassInt getClassifier() {
        return classifier;
    }


    /**
     * Sets the classifier value for this PaymentRelationship.
     * 
     * @param classifier
     */
    public void setClassifier(org.tempuri.BaseCatalogClassInt classifier) {
        this.classifier = classifier;
    }


    /**
     * Gets the creditCard value for this PaymentRelationship.
     * 
     * @return creditCard
     */
    public org.tempuri.CreditCardDetail getCreditCard() {
        return creditCard;
    }


    /**
     * Sets the creditCard value for this PaymentRelationship.
     * 
     * @param creditCard
     */
    public void setCreditCard(org.tempuri.CreditCardDetail creditCard) {
        this.creditCard = creditCard;
    }


    /**
     * Gets the image value for this PaymentRelationship.
     * 
     * @return image
     */
    public org.tempuri.Image getImage() {
        return image;
    }


    /**
     * Sets the image value for this PaymentRelationship.
     * 
     * @param image
     */
    public void setImage(org.tempuri.Image image) {
        this.image = image;
    }


    /**
     * Gets the interest value for this PaymentRelationship.
     * 
     * @return interest
     */
    public float getInterest() {
        return interest;
    }


    /**
     * Sets the interest value for this PaymentRelationship.
     * 
     * @param interest
     */
    public void setInterest(float interest) {
        this.interest = interest;
    }


    /**
     * Gets the mean value for this PaymentRelationship.
     * 
     * @return mean
     */
    public org.tempuri.PaymentMeans getMean() {
        return mean;
    }


    /**
     * Sets the mean value for this PaymentRelationship.
     * 
     * @param mean
     */
    public void setMean(org.tempuri.PaymentMeans mean) {
        this.mean = mean;
    }


    /**
     * Gets the merchant value for this PaymentRelationship.
     * 
     * @return merchant
     */
    public org.tempuri.MerchantType getMerchant() {
        return merchant;
    }


    /**
     * Sets the merchant value for this PaymentRelationship.
     * 
     * @param merchant
     */
    public void setMerchant(org.tempuri.MerchantType merchant) {
        this.merchant = merchant;
    }


    /**
     * Gets the months value for this PaymentRelationship.
     * 
     * @return months
     */
    public int getMonths() {
        return months;
    }


    /**
     * Sets the months value for this PaymentRelationship.
     * 
     * @param months
     */
    public void setMonths(int months) {
        this.months = months;
    }


    /**
     * Gets the order value for this PaymentRelationship.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this PaymentRelationship.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the subClassifier value for this PaymentRelationship.
     * 
     * @return subClassifier
     */
    public org.tempuri.BaseCatalogClassInt getSubClassifier() {
        return subClassifier;
    }


    /**
     * Sets the subClassifier value for this PaymentRelationship.
     * 
     * @param subClassifier
     */
    public void setSubClassifier(org.tempuri.BaseCatalogClassInt subClassifier) {
        this.subClassifier = subClassifier;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof PaymentRelationship)) return false;
        PaymentRelationship other = (PaymentRelationship) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.classifier==null && other.getClassifier()==null) || 
             (this.classifier!=null &&
              this.classifier.equals(other.getClassifier()))) &&
            ((this.creditCard==null && other.getCreditCard()==null) || 
             (this.creditCard!=null &&
              this.creditCard.equals(other.getCreditCard()))) &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            this.interest == other.getInterest() &&
            ((this.mean==null && other.getMean()==null) || 
             (this.mean!=null &&
              this.mean.equals(other.getMean()))) &&
            ((this.merchant==null && other.getMerchant()==null) || 
             (this.merchant!=null &&
              this.merchant.equals(other.getMerchant()))) &&
            this.months == other.getMonths() &&
            this.order == other.getOrder() &&
            ((this.subClassifier==null && other.getSubClassifier()==null) || 
             (this.subClassifier!=null &&
              this.subClassifier.equals(other.getSubClassifier())));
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
        if (getClassifier() != null) {
            _hashCode += getClassifier().hashCode();
        }
        if (getCreditCard() != null) {
            _hashCode += getCreditCard().hashCode();
        }
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        _hashCode += new Float(getInterest()).hashCode();
        if (getMean() != null) {
            _hashCode += getMean().hashCode();
        }
        if (getMerchant() != null) {
            _hashCode += getMerchant().hashCode();
        }
        _hashCode += getMonths();
        _hashCode += getOrder();
        if (getSubClassifier() != null) {
            _hashCode += getSubClassifier().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(PaymentRelationship.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentRelationship"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("classifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Classifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseCatalogClassInt"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("creditCard");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CreditCard"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CreditCardDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("image");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("interest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Interest"));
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
        elemField.setFieldName("merchant");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Merchant"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "MerchantType"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subClassifier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SubClassifier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseCatalogClassInt"));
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
