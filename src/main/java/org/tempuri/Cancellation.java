/**
 * Cancellation.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Cancellation  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private java.lang.String cancellationPolicyDescription;

    private java.lang.String otherReason;

    private int penaltyNights;

    private java.util.Calendar penaltyStartDate;

    private java.lang.String policyId;

    private org.tempuri.NoShow noShow;

    private float amount;

    private java.lang.String desciptionPolicy;

    private int idPolicyInterface;

    public Cancellation() {
    }

    public Cancellation(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String cancellationPolicyDescription,
           java.lang.String otherReason,
           int penaltyNights,
           java.util.Calendar penaltyStartDate,
           java.lang.String policyId,
           org.tempuri.NoShow noShow,
           float amount,
           java.lang.String desciptionPolicy,
           int idPolicyInterface) {
        super(
            id,
            name,
            description);
        this.cancellationPolicyDescription = cancellationPolicyDescription;
        this.otherReason = otherReason;
        this.penaltyNights = penaltyNights;
        this.penaltyStartDate = penaltyStartDate;
        this.policyId = policyId;
        this.noShow = noShow;
        this.amount = amount;
        this.desciptionPolicy = desciptionPolicy;
        this.idPolicyInterface = idPolicyInterface;
    }


    /**
     * Gets the cancellationPolicyDescription value for this Cancellation.
     * 
     * @return cancellationPolicyDescription
     */
    public java.lang.String getCancellationPolicyDescription() {
        return cancellationPolicyDescription;
    }


    /**
     * Sets the cancellationPolicyDescription value for this Cancellation.
     * 
     * @param cancellationPolicyDescription
     */
    public void setCancellationPolicyDescription(java.lang.String cancellationPolicyDescription) {
        this.cancellationPolicyDescription = cancellationPolicyDescription;
    }


    /**
     * Gets the otherReason value for this Cancellation.
     * 
     * @return otherReason
     */
    public java.lang.String getOtherReason() {
        return otherReason;
    }


    /**
     * Sets the otherReason value for this Cancellation.
     * 
     * @param otherReason
     */
    public void setOtherReason(java.lang.String otherReason) {
        this.otherReason = otherReason;
    }


    /**
     * Gets the penaltyNights value for this Cancellation.
     * 
     * @return penaltyNights
     */
    public int getPenaltyNights() {
        return penaltyNights;
    }


    /**
     * Sets the penaltyNights value for this Cancellation.
     * 
     * @param penaltyNights
     */
    public void setPenaltyNights(int penaltyNights) {
        this.penaltyNights = penaltyNights;
    }


    /**
     * Gets the penaltyStartDate value for this Cancellation.
     * 
     * @return penaltyStartDate
     */
    public java.util.Calendar getPenaltyStartDate() {
        return penaltyStartDate;
    }


    /**
     * Sets the penaltyStartDate value for this Cancellation.
     * 
     * @param penaltyStartDate
     */
    public void setPenaltyStartDate(java.util.Calendar penaltyStartDate) {
        this.penaltyStartDate = penaltyStartDate;
    }


    /**
     * Gets the policyId value for this Cancellation.
     * 
     * @return policyId
     */
    public java.lang.String getPolicyId() {
        return policyId;
    }


    /**
     * Sets the policyId value for this Cancellation.
     * 
     * @param policyId
     */
    public void setPolicyId(java.lang.String policyId) {
        this.policyId = policyId;
    }


    /**
     * Gets the noShow value for this Cancellation.
     * 
     * @return noShow
     */
    public org.tempuri.NoShow getNoShow() {
        return noShow;
    }


    /**
     * Sets the noShow value for this Cancellation.
     * 
     * @param noShow
     */
    public void setNoShow(org.tempuri.NoShow noShow) {
        this.noShow = noShow;
    }


    /**
     * Gets the amount value for this Cancellation.
     * 
     * @return amount
     */
    public float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this Cancellation.
     * 
     * @param amount
     */
    public void setAmount(float amount) {
        this.amount = amount;
    }


    /**
     * Gets the desciptionPolicy value for this Cancellation.
     * 
     * @return desciptionPolicy
     */
    public java.lang.String getDesciptionPolicy() {
        return desciptionPolicy;
    }


    /**
     * Sets the desciptionPolicy value for this Cancellation.
     * 
     * @param desciptionPolicy
     */
    public void setDesciptionPolicy(java.lang.String desciptionPolicy) {
        this.desciptionPolicy = desciptionPolicy;
    }


    /**
     * Gets the idPolicyInterface value for this Cancellation.
     * 
     * @return idPolicyInterface
     */
    public int getIdPolicyInterface() {
        return idPolicyInterface;
    }


    /**
     * Sets the idPolicyInterface value for this Cancellation.
     * 
     * @param idPolicyInterface
     */
    public void setIdPolicyInterface(int idPolicyInterface) {
        this.idPolicyInterface = idPolicyInterface;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Cancellation)) return false;
        Cancellation other = (Cancellation) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.cancellationPolicyDescription==null && other.getCancellationPolicyDescription()==null) || 
             (this.cancellationPolicyDescription!=null &&
              this.cancellationPolicyDescription.equals(other.getCancellationPolicyDescription()))) &&
            ((this.otherReason==null && other.getOtherReason()==null) || 
             (this.otherReason!=null &&
              this.otherReason.equals(other.getOtherReason()))) &&
            this.penaltyNights == other.getPenaltyNights() &&
            ((this.penaltyStartDate==null && other.getPenaltyStartDate()==null) || 
             (this.penaltyStartDate!=null &&
              this.penaltyStartDate.equals(other.getPenaltyStartDate()))) &&
            ((this.policyId==null && other.getPolicyId()==null) || 
             (this.policyId!=null &&
              this.policyId.equals(other.getPolicyId()))) &&
            ((this.noShow==null && other.getNoShow()==null) || 
             (this.noShow!=null &&
              this.noShow.equals(other.getNoShow()))) &&
            this.amount == other.getAmount() &&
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
        if (getCancellationPolicyDescription() != null) {
            _hashCode += getCancellationPolicyDescription().hashCode();
        }
        if (getOtherReason() != null) {
            _hashCode += getOtherReason().hashCode();
        }
        _hashCode += getPenaltyNights();
        if (getPenaltyStartDate() != null) {
            _hashCode += getPenaltyStartDate().hashCode();
        }
        if (getPolicyId() != null) {
            _hashCode += getPolicyId().hashCode();
        }
        if (getNoShow() != null) {
            _hashCode += getNoShow().hashCode();
        }
        _hashCode += new Float(getAmount()).hashCode();
        if (getDesciptionPolicy() != null) {
            _hashCode += getDesciptionPolicy().hashCode();
        }
        _hashCode += getIdPolicyInterface();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Cancellation.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Cancellation"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicyDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicyDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("otherReason");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "OtherReason"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("penaltyNights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PenaltyNights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("penaltyStartDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PenaltyStartDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("policyId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PolicyId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
