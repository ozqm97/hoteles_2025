/**
 * RateDetailMin.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class RateDetailMin  implements java.io.Serializable {
    private org.tempuri.AgencyRateMin agencyPublic;

    private org.tempuri.AvailableMin available;

    private org.tempuri.CancellationPolicy cancellationPolicy;

    private java.lang.String paxCount;

    private java.lang.String rateKey;

    private int roomsCount;

    private float total;

    private java.lang.Float amount;

    private java.lang.Float assurance;

    private java.lang.String assurancePolicy;

    private org.tempuri.ProviderRateMin providerRate;

    public RateDetailMin() {
    }

    public RateDetailMin(
           org.tempuri.AgencyRateMin agencyPublic,
           org.tempuri.AvailableMin available,
           org.tempuri.CancellationPolicy cancellationPolicy,
           java.lang.String paxCount,
           java.lang.String rateKey,
           int roomsCount,
           float total,
           java.lang.Float amount,
           java.lang.Float assurance,
           java.lang.String assurancePolicy,
           org.tempuri.ProviderRateMin providerRate) {
           this.agencyPublic = agencyPublic;
           this.available = available;
           this.cancellationPolicy = cancellationPolicy;
           this.paxCount = paxCount;
           this.rateKey = rateKey;
           this.roomsCount = roomsCount;
           this.total = total;
           this.amount = amount;
           this.assurance = assurance;
           this.assurancePolicy = assurancePolicy;
           this.providerRate = providerRate;
    }


    /**
     * Gets the agencyPublic value for this RateDetailMin.
     * 
     * @return agencyPublic
     */
    public org.tempuri.AgencyRateMin getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this RateDetailMin.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(org.tempuri.AgencyRateMin agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the available value for this RateDetailMin.
     * 
     * @return available
     */
    public org.tempuri.AvailableMin getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this RateDetailMin.
     * 
     * @param available
     */
    public void setAvailable(org.tempuri.AvailableMin available) {
        this.available = available;
    }


    /**
     * Gets the cancellationPolicy value for this RateDetailMin.
     * 
     * @return cancellationPolicy
     */
    public org.tempuri.CancellationPolicy getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this RateDetailMin.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(org.tempuri.CancellationPolicy cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the paxCount value for this RateDetailMin.
     * 
     * @return paxCount
     */
    public java.lang.String getPaxCount() {
        return paxCount;
    }


    /**
     * Sets the paxCount value for this RateDetailMin.
     * 
     * @param paxCount
     */
    public void setPaxCount(java.lang.String paxCount) {
        this.paxCount = paxCount;
    }


    /**
     * Gets the rateKey value for this RateDetailMin.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this RateDetailMin.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the roomsCount value for this RateDetailMin.
     * 
     * @return roomsCount
     */
    public int getRoomsCount() {
        return roomsCount;
    }


    /**
     * Sets the roomsCount value for this RateDetailMin.
     * 
     * @param roomsCount
     */
    public void setRoomsCount(int roomsCount) {
        this.roomsCount = roomsCount;
    }


    /**
     * Gets the total value for this RateDetailMin.
     * 
     * @return total
     */
    public float getTotal() {
        return total;
    }


    /**
     * Sets the total value for this RateDetailMin.
     * 
     * @param total
     */
    public void setTotal(float total) {
        this.total = total;
    }


    /**
     * Gets the amount value for this RateDetailMin.
     * 
     * @return amount
     */
    public java.lang.Float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this RateDetailMin.
     * 
     * @param amount
     */
    public void setAmount(java.lang.Float amount) {
        this.amount = amount;
    }


    /**
     * Gets the assurance value for this RateDetailMin.
     * 
     * @return assurance
     */
    public java.lang.Float getAssurance() {
        return assurance;
    }


    /**
     * Sets the assurance value for this RateDetailMin.
     * 
     * @param assurance
     */
    public void setAssurance(java.lang.Float assurance) {
        this.assurance = assurance;
    }


    /**
     * Gets the assurancePolicy value for this RateDetailMin.
     * 
     * @return assurancePolicy
     */
    public java.lang.String getAssurancePolicy() {
        return assurancePolicy;
    }


    /**
     * Sets the assurancePolicy value for this RateDetailMin.
     * 
     * @param assurancePolicy
     */
    public void setAssurancePolicy(java.lang.String assurancePolicy) {
        this.assurancePolicy = assurancePolicy;
    }


    /**
     * Gets the providerRate value for this RateDetailMin.
     * 
     * @return providerRate
     */
    public org.tempuri.ProviderRateMin getProviderRate() {
        return providerRate;
    }


    /**
     * Sets the providerRate value for this RateDetailMin.
     * 
     * @param providerRate
     */
    public void setProviderRate(org.tempuri.ProviderRateMin providerRate) {
        this.providerRate = providerRate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RateDetailMin)) return false;
        RateDetailMin other = (RateDetailMin) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.agencyPublic==null && other.getAgencyPublic()==null) || 
             (this.agencyPublic!=null &&
              this.agencyPublic.equals(other.getAgencyPublic()))) &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.paxCount==null && other.getPaxCount()==null) || 
             (this.paxCount!=null &&
              this.paxCount.equals(other.getPaxCount()))) &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey()))) &&
            this.roomsCount == other.getRoomsCount() &&
            this.total == other.getTotal() &&
            ((this.amount==null && other.getAmount()==null) || 
             (this.amount!=null &&
              this.amount.equals(other.getAmount()))) &&
            ((this.assurance==null && other.getAssurance()==null) || 
             (this.assurance!=null &&
              this.assurance.equals(other.getAssurance()))) &&
            ((this.assurancePolicy==null && other.getAssurancePolicy()==null) || 
             (this.assurancePolicy!=null &&
              this.assurancePolicy.equals(other.getAssurancePolicy()))) &&
            ((this.providerRate==null && other.getProviderRate()==null) || 
             (this.providerRate!=null &&
              this.providerRate.equals(other.getProviderRate())));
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
        if (getAgencyPublic() != null) {
            _hashCode += getAgencyPublic().hashCode();
        }
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        if (getPaxCount() != null) {
            _hashCode += getPaxCount().hashCode();
        }
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        _hashCode += getRoomsCount();
        _hashCode += new Float(getTotal()).hashCode();
        if (getAmount() != null) {
            _hashCode += getAmount().hashCode();
        }
        if (getAssurance() != null) {
            _hashCode += getAssurance().hashCode();
        }
        if (getAssurancePolicy() != null) {
            _hashCode += getAssurancePolicy().hashCode();
        }
        if (getProviderRate() != null) {
            _hashCode += getProviderRate().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RateDetailMin.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetailMin"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyPublic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPublic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyRateMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AvailableMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicy"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxCount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PaxCount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rateKey");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "RateKey"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomsCount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "RoomsCount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("total");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Total"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("amount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Amount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assurance");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Assurance"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assurancePolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AssurancePolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("providerRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ProviderRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ProviderRateMin"));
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
