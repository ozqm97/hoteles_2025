/**
 * AncillaryDetail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AncillaryDetail  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private float amount;

    private java.lang.String confirmationCode;

    private float percent;

    private java.lang.String restrictions;

    private org.tempuri.ExtraChargeType serviceType;

    public AncillaryDetail() {
    }

    public AncillaryDetail(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           float amount,
           java.lang.String confirmationCode,
           float percent,
           java.lang.String restrictions,
           org.tempuri.ExtraChargeType serviceType) {
        super(
            id,
            name,
            description);
        this.amount = amount;
        this.confirmationCode = confirmationCode;
        this.percent = percent;
        this.restrictions = restrictions;
        this.serviceType = serviceType;
    }


    /**
     * Gets the amount value for this AncillaryDetail.
     * 
     * @return amount
     */
    public float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this AncillaryDetail.
     * 
     * @param amount
     */
    public void setAmount(float amount) {
        this.amount = amount;
    }


    /**
     * Gets the confirmationCode value for this AncillaryDetail.
     * 
     * @return confirmationCode
     */
    public java.lang.String getConfirmationCode() {
        return confirmationCode;
    }


    /**
     * Sets the confirmationCode value for this AncillaryDetail.
     * 
     * @param confirmationCode
     */
    public void setConfirmationCode(java.lang.String confirmationCode) {
        this.confirmationCode = confirmationCode;
    }


    /**
     * Gets the percent value for this AncillaryDetail.
     * 
     * @return percent
     */
    public float getPercent() {
        return percent;
    }


    /**
     * Sets the percent value for this AncillaryDetail.
     * 
     * @param percent
     */
    public void setPercent(float percent) {
        this.percent = percent;
    }


    /**
     * Gets the restrictions value for this AncillaryDetail.
     * 
     * @return restrictions
     */
    public java.lang.String getRestrictions() {
        return restrictions;
    }


    /**
     * Sets the restrictions value for this AncillaryDetail.
     * 
     * @param restrictions
     */
    public void setRestrictions(java.lang.String restrictions) {
        this.restrictions = restrictions;
    }


    /**
     * Gets the serviceType value for this AncillaryDetail.
     * 
     * @return serviceType
     */
    public org.tempuri.ExtraChargeType getServiceType() {
        return serviceType;
    }


    /**
     * Sets the serviceType value for this AncillaryDetail.
     * 
     * @param serviceType
     */
    public void setServiceType(org.tempuri.ExtraChargeType serviceType) {
        this.serviceType = serviceType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AncillaryDetail)) return false;
        AncillaryDetail other = (AncillaryDetail) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.amount == other.getAmount() &&
            ((this.confirmationCode==null && other.getConfirmationCode()==null) || 
             (this.confirmationCode!=null &&
              this.confirmationCode.equals(other.getConfirmationCode()))) &&
            this.percent == other.getPercent() &&
            ((this.restrictions==null && other.getRestrictions()==null) || 
             (this.restrictions!=null &&
              this.restrictions.equals(other.getRestrictions()))) &&
            ((this.serviceType==null && other.getServiceType()==null) || 
             (this.serviceType!=null &&
              this.serviceType.equals(other.getServiceType())));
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
        if (getConfirmationCode() != null) {
            _hashCode += getConfirmationCode().hashCode();
        }
        _hashCode += new Float(getPercent()).hashCode();
        if (getRestrictions() != null) {
            _hashCode += getRestrictions().hashCode();
        }
        if (getServiceType() != null) {
            _hashCode += getServiceType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AncillaryDetail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryDetail"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("confirmationCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ConfirmationCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("percent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Percent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("restrictions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Restrictions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ExtraChargeType"));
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
