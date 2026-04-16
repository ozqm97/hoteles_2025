/**
 * CancellationPolicy.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CancellationPolicy  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private float amount;

    private int daysToApplyCancellation;

    private java.lang.String paymentLimitDay;

    private java.lang.String language;

    private int nightsPenalty;

    private org.tempuri.NoShow noShow;

    private boolean isNonRefundable;

    private java.lang.String desciptionPolicy;

    private int idPolicyInterface;

    public CancellationPolicy() {
    }

    public CancellationPolicy(
           int id,
           java.lang.String name,
           java.lang.String description,
           float amount,
           int daysToApplyCancellation,
           java.lang.String paymentLimitDay,
           java.lang.String language,
           int nightsPenalty,
           org.tempuri.NoShow noShow,
           boolean isNonRefundable,
           java.lang.String desciptionPolicy,
           int idPolicyInterface) {
        super(
            id,
            name,
            description);
        this.amount = amount;
        this.daysToApplyCancellation = daysToApplyCancellation;
        this.paymentLimitDay = paymentLimitDay;
        this.language = language;
        this.nightsPenalty = nightsPenalty;
        this.noShow = noShow;
        this.isNonRefundable = isNonRefundable;
        this.desciptionPolicy = desciptionPolicy;
        this.idPolicyInterface = idPolicyInterface;
    }


    /**
     * Gets the amount value for this CancellationPolicy.
     * 
     * @return amount
     */
    public float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this CancellationPolicy.
     * 
     * @param amount
     */
    public void setAmount(float amount) {
        this.amount = amount;
    }


    /**
     * Gets the daysToApplyCancellation value for this CancellationPolicy.
     * 
     * @return daysToApplyCancellation
     */
    public int getDaysToApplyCancellation() {
        return daysToApplyCancellation;
    }


    /**
     * Sets the daysToApplyCancellation value for this CancellationPolicy.
     * 
     * @param daysToApplyCancellation
     */
    public void setDaysToApplyCancellation(int daysToApplyCancellation) {
        this.daysToApplyCancellation = daysToApplyCancellation;
    }


    /**
     * Gets the paymentLimitDay value for this CancellationPolicy.
     * 
     * @return paymentLimitDay
     */
    public java.lang.String getPaymentLimitDay() {
        return paymentLimitDay;
    }


    /**
     * Sets the paymentLimitDay value for this CancellationPolicy.
     * 
     * @param paymentLimitDay
     */
    public void setPaymentLimitDay(java.lang.String paymentLimitDay) {
        this.paymentLimitDay = paymentLimitDay;
    }


    /**
     * Gets the language value for this CancellationPolicy.
     * 
     * @return language
     */
    public java.lang.String getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this CancellationPolicy.
     * 
     * @param language
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }


    /**
     * Gets the nightsPenalty value for this CancellationPolicy.
     * 
     * @return nightsPenalty
     */
    public int getNightsPenalty() {
        return nightsPenalty;
    }


    /**
     * Sets the nightsPenalty value for this CancellationPolicy.
     * 
     * @param nightsPenalty
     */
    public void setNightsPenalty(int nightsPenalty) {
        this.nightsPenalty = nightsPenalty;
    }


    /**
     * Gets the noShow value for this CancellationPolicy.
     * 
     * @return noShow
     */
    public org.tempuri.NoShow getNoShow() {
        return noShow;
    }


    /**
     * Sets the noShow value for this CancellationPolicy.
     * 
     * @param noShow
     */
    public void setNoShow(org.tempuri.NoShow noShow) {
        this.noShow = noShow;
    }


    /**
     * Gets the isNonRefundable value for this CancellationPolicy.
     * 
     * @return isNonRefundable
     */
    public boolean isIsNonRefundable() {
        return isNonRefundable;
    }


    /**
     * Sets the isNonRefundable value for this CancellationPolicy.
     * 
     * @param isNonRefundable
     */
    public void setIsNonRefundable(boolean isNonRefundable) {
        this.isNonRefundable = isNonRefundable;
    }


    /**
     * Gets the desciptionPolicy value for this CancellationPolicy.
     * 
     * @return desciptionPolicy
     */
    public java.lang.String getDesciptionPolicy() {
        return desciptionPolicy;
    }


    /**
     * Sets the desciptionPolicy value for this CancellationPolicy.
     * 
     * @param desciptionPolicy
     */
    public void setDesciptionPolicy(java.lang.String desciptionPolicy) {
        this.desciptionPolicy = desciptionPolicy;
    }


    /**
     * Gets the idPolicyInterface value for this CancellationPolicy.
     * 
     * @return idPolicyInterface
     */
    public int getIdPolicyInterface() {
        return idPolicyInterface;
    }


    /**
     * Sets the idPolicyInterface value for this CancellationPolicy.
     * 
     * @param idPolicyInterface
     */
    public void setIdPolicyInterface(int idPolicyInterface) {
        this.idPolicyInterface = idPolicyInterface;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CancellationPolicy)) return false;
        CancellationPolicy other = (CancellationPolicy) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.amount == other.getAmount() &&
            this.daysToApplyCancellation == other.getDaysToApplyCancellation() &&
            ((this.paymentLimitDay==null && other.getPaymentLimitDay()==null) || 
             (this.paymentLimitDay!=null &&
              this.paymentLimitDay.equals(other.getPaymentLimitDay()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage()))) &&
            this.nightsPenalty == other.getNightsPenalty() &&
            ((this.noShow==null && other.getNoShow()==null) || 
             (this.noShow!=null &&
              this.noShow.equals(other.getNoShow()))) &&
            this.isNonRefundable == other.isIsNonRefundable() &&
            ((this.desciptionPolicy==null && other.getDesciptionPolicy()==null) || 
             (this.desciptionPolicy!=null &&
              this.desciptionPolicy.equals(other.getDesciptionPolicy()))) &&
            this.idPolicyInterface == other.getIdPolicyInterface();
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
        _hashCode += new Float(getAmount()).hashCode();
        _hashCode += getDaysToApplyCancellation();
        if (getPaymentLimitDay() != null) {
            _hashCode += getPaymentLimitDay().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        _hashCode += getNightsPenalty();
        if (getNoShow() != null) {
            _hashCode += getNoShow().hashCode();
        }
        _hashCode += (isIsNonRefundable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getDesciptionPolicy() != null) {
            _hashCode += getDesciptionPolicy().hashCode();
        }
        _hashCode += getIdPolicyInterface();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CancellationPolicy.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicy"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("daysToApplyCancellation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DaysToApplyCancellation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paymentLimitDay");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentLimitDay"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("language");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Language"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nightsPenalty");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NightsPenalty"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("noShow");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NoShow"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NoShow"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isNonRefundable");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "IsNonRefundable"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("desciptionPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DesciptionPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("idPolicyInterface");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "IdPolicyInterface"));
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
