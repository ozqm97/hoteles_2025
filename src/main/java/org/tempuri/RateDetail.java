/**
 * RateDetail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class RateDetail  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.AgencyRate agencyPublic;

    private org.tempuri.Available available;

    private double averageGrossNormal;

    private double averageGrossTotal;

    private double averageNormal;

    private double averageTotal;

    private org.tempuri.CancellationPolicy cancellationPolicy;

    private double dutyAmount;

    private double grossNormal;

    private double grossTotal;

    private double normal;

    private java.lang.String paxCount;

    private java.lang.String rateKey;

    private int roomsCount;

    private double total;
    private java.lang.Float amount;

    private java.lang.Float assurance;

    private java.lang.String assurancePolicy;

    private org.tempuri.ProviderRate providerRate;

    public RateDetail() {
    }

    public RateDetail(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.AgencyRate agencyPublic,
           org.tempuri.Available available,
           double averageGrossNormal,
           double averageGrossTotal,
           double averageNormal,
           double averageTotal,
           org.tempuri.CancellationPolicy cancellationPolicy,
           double dutyAmount,
           double grossNormal,
           double grossTotal,
           double normal,
           java.lang.String paxCount,
           java.lang.String rateKey,
           int roomsCount,
           double total,
           java.lang.Float amount,
           java.lang.Float assurance,
           java.lang.String assurancePolicy,
           org.tempuri.ProviderRate providerRate) {
        super(
            id,
            name,
            description);
        this.agencyPublic = agencyPublic;
        this.available = available;
        this.averageGrossNormal = averageGrossNormal;
        this.averageGrossTotal = averageGrossTotal;
        this.averageNormal = averageNormal;
        this.averageTotal = averageTotal;
        this.cancellationPolicy = cancellationPolicy;
        this.dutyAmount = dutyAmount;
        this.grossNormal = grossNormal;
        this.grossTotal = grossTotal;
        this.normal = normal;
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
     * Gets the agencyPublic value for this RateDetail.
     * 
     * @return agencyPublic
     */
    public org.tempuri.AgencyRate getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this RateDetail.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(org.tempuri.AgencyRate agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the available value for this RateDetail.
     * 
     * @return available
     */
    public org.tempuri.Available getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this RateDetail.
     * 
     * @param available
     */
    public void setAvailable(org.tempuri.Available available) {
        this.available = available;
    }


    /**
     * Gets the averageGrossNormal value for this RateDetail.
     * 
     * @return averageGrossNormal
     */
    public double getAverageGrossNormal() {
        return averageGrossNormal;
    }


    /**
     * Sets the averageGrossNormal value for this RateDetail.
     * 
     * @param averageGrossNormal
     */
    public void setAverageGrossNormal(double averageGrossNormal) {
        this.averageGrossNormal = averageGrossNormal;
    }


    /**
     * Gets the averageGrossTotal value for this RateDetail.
     * 
     * @return averageGrossTotal
     */
    public double getAverageGrossTotal() {
        return averageGrossTotal;
    }


    /**
     * Sets the averageGrossTotal value for this RateDetail.
     * 
     * @param averageGrossTotal
     */
    public void setAverageGrossTotal(double averageGrossTotal) {
        this.averageGrossTotal = averageGrossTotal;
    }


    /**
     * Gets the averageNormal value for this RateDetail.
     * 
     * @return averageNormal
     */
    public double getAverageNormal() {
        return averageNormal;
    }


    /**
     * Sets the averageNormal value for this RateDetail.
     * 
     * @param averageNormal
     */
    public void setAverageNormal(double averageNormal) {
        this.averageNormal = averageNormal;
    }


    /**
     * Gets the averageTotal value for this RateDetail.
     * 
     * @return averageTotal
     */
    public double getAverageTotal() {
        return averageTotal;
    }


    /**
     * Sets the averageTotal value for this RateDetail.
     * 
     * @param averageTotal
     */
    public void setAverageTotal(double averageTotal) {
        this.averageTotal = averageTotal;
    }


    /**
     * Gets the cancellationPolicy value for this RateDetail.
     * 
     * @return cancellationPolicy
     */
    public org.tempuri.CancellationPolicy getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this RateDetail.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(org.tempuri.CancellationPolicy cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the dutyAmount value for this RateDetail.
     * 
     * @return dutyAmount
     */
    public double getDutyAmount() {
        return dutyAmount;
    }


    /**
     * Sets the dutyAmount value for this RateDetail.
     * 
     * @param dutyAmount
     */
    public void setDutyAmount(double dutyAmount) {
        this.dutyAmount = dutyAmount;
    }


    /**
     * Gets the grossNormal value for this RateDetail.
     * 
     * @return grossNormal
     */
    public double getGrossNormal() {
        return grossNormal;
    }


    /**
     * Sets the grossNormal value for this RateDetail.
     * 
     * @param grossNormal
     */
    public void setGrossNormal(double grossNormal) {
        this.grossNormal = grossNormal;
    }


    /**
     * Gets the grossTotal value for this RateDetail.
     * 
     * @return grossTotal
     */
    public double getGrossTotal() {
        return grossTotal;
    }


    /**
     * Sets the grossTotal value for this RateDetail.
     * 
     * @param grossTotal
     */
    public void setGrossTotal(double grossTotal) {
        this.grossTotal = grossTotal;
    }


    /**
     * Gets the normal value for this RateDetail.
     * 
     * @return normal
     */
    public double getNormal() {
        return normal;
    }


    /**
     * Sets the normal value for this RateDetail.
     * 
     * @param normal
     */
    public void setNormal(double normal) {
        this.normal = normal;
    }


    /**
     * Gets the paxCount value for this RateDetail.
     * 
     * @return paxCount
     */
    public java.lang.String getPaxCount() {
        return paxCount;
    }


    /**
     * Sets the paxCount value for this RateDetail.
     * 
     * @param paxCount
     */
    public void setPaxCount(java.lang.String paxCount) {
        this.paxCount = paxCount;
    }


    /**
     * Gets the rateKey value for this RateDetail.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this RateDetail.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the roomsCount value for this RateDetail.
     * 
     * @return roomsCount
     */
    public int getRoomsCount() {
        return roomsCount;
    }


    /**
     * Sets the roomsCount value for this RateDetail.
     * 
     * @param roomsCount
     */
    public void setRoomsCount(int roomsCount) {
        this.roomsCount = roomsCount;
    }


    /**
     * Gets the total value for this RateDetail.
     * 
     * @return total
     */
    public double getTotal() {
        return total;
    }


    /**
     * Sets the total value for this RateDetail.
     * 
     * @param total
     */
    public void setTotal(double total) {
        this.total = total;
    }


    /**
     * Gets the amount value for this RateDetail.
     * 
     * @return amount
     */
    public java.lang.Float getAmount() {
        return amount;
    }


    /**
     * Sets the amount value for this RateDetail.
     * 
     * @param amount
     */
    public void setAmount(java.lang.Float amount) {
        this.amount = amount;
    }


    /**
     * Gets the assurance value for this RateDetail.
     * 
     * @return assurance
     */
    public java.lang.Float getAssurance() {
        return assurance;
    }


    /**
     * Sets the assurance value for this RateDetail.
     * 
     * @param assurance
     */
    public void setAssurance(java.lang.Float assurance) {
        this.assurance = assurance;
    }


    /**
     * Gets the assurancePolicy value for this RateDetail.
     * 
     * @return assurancePolicy
     */
    public java.lang.String getAssurancePolicy() {
        return assurancePolicy;
    }


    /**
     * Sets the assurancePolicy value for this RateDetail.
     * 
     * @param assurancePolicy
     */
    public void setAssurancePolicy(java.lang.String assurancePolicy) {
        this.assurancePolicy = assurancePolicy;
    }


    /**
     * Gets the providerRate value for this RateDetail.
     * 
     * @return providerRate
     */
    public org.tempuri.ProviderRate getProviderRate() {
        return providerRate;
    }


    /**
     * Sets the providerRate value for this RateDetail.
     * 
     * @param providerRate
     */
    public void setProviderRate(org.tempuri.ProviderRate providerRate) {
        this.providerRate = providerRate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RateDetail)) return false;
        RateDetail other = (RateDetail) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.agencyPublic==null && other.getAgencyPublic()==null) || 
             (this.agencyPublic!=null &&
              this.agencyPublic.equals(other.getAgencyPublic()))) &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            this.averageGrossNormal == other.getAverageGrossNormal() &&
            this.averageGrossTotal == other.getAverageGrossTotal() &&
            this.averageNormal == other.getAverageNormal() &&
            this.averageTotal == other.getAverageTotal() &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            this.dutyAmount == other.getDutyAmount() &&
            this.grossNormal == other.getGrossNormal() &&
            this.grossTotal == other.getGrossTotal() &&
            this.normal == other.getNormal() &&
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
        int _hashCode = super.hashCode();
        if (getAgencyPublic() != null) {
            _hashCode += getAgencyPublic().hashCode();
        }
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        _hashCode += new Double(getAverageGrossNormal()).hashCode();
        _hashCode += new Double(getAverageGrossTotal()).hashCode();
        _hashCode += new Double(getAverageNormal()).hashCode();
        _hashCode += new Double(getAverageTotal()).hashCode();
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        _hashCode += new Double(getDutyAmount()).hashCode();
        _hashCode += new Double(getGrossNormal()).hashCode();
        _hashCode += new Double(getGrossTotal()).hashCode();
        _hashCode += new Double(getNormal()).hashCode();
        if (getPaxCount() != null) {
            _hashCode += getPaxCount().hashCode();
        }
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        _hashCode += getRoomsCount();
        _hashCode += new Double(getTotal()).hashCode();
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
        new org.apache.axis.description.TypeDesc(RateDetail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetail"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyPublic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPublic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("averageGrossNormal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AverageGrossNormal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("averageGrossTotal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AverageGrossTotal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("averageNormal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AverageNormal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("averageTotal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AverageTotal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
        elemField.setFieldName("dutyAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DutyAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossNormal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossNormal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossTotal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossTotal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("normal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Normal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ProviderRate"));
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
