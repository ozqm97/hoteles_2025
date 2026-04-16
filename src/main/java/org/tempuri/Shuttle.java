/**
 * Shuttle.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Shuttle  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private boolean isPrivate;

    private float capacityFrom;

    private float capacityTo;

    private java.lang.String status;

    private java.lang.String rateKey;

    private java.lang.String cityId;

    private java.lang.String cityName;

    private float adultRate;

    private float childRate;

    private float totalRate;

    private float grossAdult;

    private float grossChild;

    private float grossTotal;

    private java.lang.Float netRateTotal;

    private float dutyAmount;

    private org.tempuri.CancellationPolicy cancellationPolicy;

    private org.tempuri.AgencyRate agencyPublic;

    private org.tempuri.AgencyCommissionConfiguration commission;

    private float dutyPercent;

    private java.lang.String starDate;

    private java.lang.String endDate;

    private org.tempuri.BaseDestination destination;

    public Shuttle() {
    }

    public Shuttle(
           int id,
           java.lang.String name,
           java.lang.String description,
           boolean isPrivate,
           float capacityFrom,
           float capacityTo,
           java.lang.String status,
           java.lang.String rateKey,
           java.lang.String cityId,
           java.lang.String cityName,
           float adultRate,
           float childRate,
           float totalRate,
           float grossAdult,
           float grossChild,
           float grossTotal,
           java.lang.Float netRateTotal,
           float dutyAmount,
           org.tempuri.CancellationPolicy cancellationPolicy,
           org.tempuri.AgencyRate agencyPublic,
           org.tempuri.AgencyCommissionConfiguration commission,
           float dutyPercent,
           java.lang.String starDate,
           java.lang.String endDate,
           org.tempuri.BaseDestination destination) {
        super(
            id,
            name,
            description);
        this.isPrivate = isPrivate;
        this.capacityFrom = capacityFrom;
        this.capacityTo = capacityTo;
        this.status = status;
        this.rateKey = rateKey;
        this.cityId = cityId;
        this.cityName = cityName;
        this.adultRate = adultRate;
        this.childRate = childRate;
        this.totalRate = totalRate;
        this.grossAdult = grossAdult;
        this.grossChild = grossChild;
        this.grossTotal = grossTotal;
        this.netRateTotal = netRateTotal;
        this.dutyAmount = dutyAmount;
        this.cancellationPolicy = cancellationPolicy;
        this.agencyPublic = agencyPublic;
        this.commission = commission;
        this.dutyPercent = dutyPercent;
        this.starDate = starDate;
        this.endDate = endDate;
        this.destination = destination;
    }


    /**
     * Gets the isPrivate value for this Shuttle.
     * 
     * @return isPrivate
     */
    public boolean isIsPrivate() {
        return isPrivate;
    }


    /**
     * Sets the isPrivate value for this Shuttle.
     * 
     * @param isPrivate
     */
    public void setIsPrivate(boolean isPrivate) {
        this.isPrivate = isPrivate;
    }


    /**
     * Gets the capacityFrom value for this Shuttle.
     * 
     * @return capacityFrom
     */
    public float getCapacityFrom() {
        return capacityFrom;
    }


    /**
     * Sets the capacityFrom value for this Shuttle.
     * 
     * @param capacityFrom
     */
    public void setCapacityFrom(float capacityFrom) {
        this.capacityFrom = capacityFrom;
    }


    /**
     * Gets the capacityTo value for this Shuttle.
     * 
     * @return capacityTo
     */
    public float getCapacityTo() {
        return capacityTo;
    }


    /**
     * Sets the capacityTo value for this Shuttle.
     * 
     * @param capacityTo
     */
    public void setCapacityTo(float capacityTo) {
        this.capacityTo = capacityTo;
    }


    /**
     * Gets the status value for this Shuttle.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this Shuttle.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }


    /**
     * Gets the rateKey value for this Shuttle.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this Shuttle.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the cityId value for this Shuttle.
     * 
     * @return cityId
     */
    public java.lang.String getCityId() {
        return cityId;
    }


    /**
     * Sets the cityId value for this Shuttle.
     * 
     * @param cityId
     */
    public void setCityId(java.lang.String cityId) {
        this.cityId = cityId;
    }


    /**
     * Gets the cityName value for this Shuttle.
     * 
     * @return cityName
     */
    public java.lang.String getCityName() {
        return cityName;
    }


    /**
     * Sets the cityName value for this Shuttle.
     * 
     * @param cityName
     */
    public void setCityName(java.lang.String cityName) {
        this.cityName = cityName;
    }


    /**
     * Gets the adultRate value for this Shuttle.
     * 
     * @return adultRate
     */
    public float getAdultRate() {
        return adultRate;
    }


    /**
     * Sets the adultRate value for this Shuttle.
     * 
     * @param adultRate
     */
    public void setAdultRate(float adultRate) {
        this.adultRate = adultRate;
    }


    /**
     * Gets the childRate value for this Shuttle.
     * 
     * @return childRate
     */
    public float getChildRate() {
        return childRate;
    }


    /**
     * Sets the childRate value for this Shuttle.
     * 
     * @param childRate
     */
    public void setChildRate(float childRate) {
        this.childRate = childRate;
    }


    /**
     * Gets the totalRate value for this Shuttle.
     * 
     * @return totalRate
     */
    public float getTotalRate() {
        return totalRate;
    }


    /**
     * Sets the totalRate value for this Shuttle.
     * 
     * @param totalRate
     */
    public void setTotalRate(float totalRate) {
        this.totalRate = totalRate;
    }


    /**
     * Gets the grossAdult value for this Shuttle.
     * 
     * @return grossAdult
     */
    public float getGrossAdult() {
        return grossAdult;
    }


    /**
     * Sets the grossAdult value for this Shuttle.
     * 
     * @param grossAdult
     */
    public void setGrossAdult(float grossAdult) {
        this.grossAdult = grossAdult;
    }


    /**
     * Gets the grossChild value for this Shuttle.
     * 
     * @return grossChild
     */
    public float getGrossChild() {
        return grossChild;
    }


    /**
     * Sets the grossChild value for this Shuttle.
     * 
     * @param grossChild
     */
    public void setGrossChild(float grossChild) {
        this.grossChild = grossChild;
    }


    /**
     * Gets the grossTotal value for this Shuttle.
     * 
     * @return grossTotal
     */
    public float getGrossTotal() {
        return grossTotal;
    }


    /**
     * Sets the grossTotal value for this Shuttle.
     * 
     * @param grossTotal
     */
    public void setGrossTotal(float grossTotal) {
        this.grossTotal = grossTotal;
    }


    /**
     * Gets the netRateTotal value for this Shuttle.
     * 
     * @return netRateTotal
     */
    public java.lang.Float getNetRateTotal() {
        return netRateTotal;
    }


    /**
     * Sets the netRateTotal value for this Shuttle.
     * 
     * @param netRateTotal
     */
    public void setNetRateTotal(java.lang.Float netRateTotal) {
        this.netRateTotal = netRateTotal;
    }


    /**
     * Gets the dutyAmount value for this Shuttle.
     * 
     * @return dutyAmount
     */
    public float getDutyAmount() {
        return dutyAmount;
    }


    /**
     * Sets the dutyAmount value for this Shuttle.
     * 
     * @param dutyAmount
     */
    public void setDutyAmount(float dutyAmount) {
        this.dutyAmount = dutyAmount;
    }


    /**
     * Gets the cancellationPolicy value for this Shuttle.
     * 
     * @return cancellationPolicy
     */
    public org.tempuri.CancellationPolicy getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this Shuttle.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(org.tempuri.CancellationPolicy cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the agencyPublic value for this Shuttle.
     * 
     * @return agencyPublic
     */
    public org.tempuri.AgencyRate getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this Shuttle.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(org.tempuri.AgencyRate agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the commission value for this Shuttle.
     * 
     * @return commission
     */
    public org.tempuri.AgencyCommissionConfiguration getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this Shuttle.
     * 
     * @param commission
     */
    public void setCommission(org.tempuri.AgencyCommissionConfiguration commission) {
        this.commission = commission;
    }


    /**
     * Gets the dutyPercent value for this Shuttle.
     * 
     * @return dutyPercent
     */
    public float getDutyPercent() {
        return dutyPercent;
    }


    /**
     * Sets the dutyPercent value for this Shuttle.
     * 
     * @param dutyPercent
     */
    public void setDutyPercent(float dutyPercent) {
        this.dutyPercent = dutyPercent;
    }


    /**
     * Gets the starDate value for this Shuttle.
     * 
     * @return starDate
     */
    public java.lang.String getStarDate() {
        return starDate;
    }


    /**
     * Sets the starDate value for this Shuttle.
     * 
     * @param starDate
     */
    public void setStarDate(java.lang.String starDate) {
        this.starDate = starDate;
    }


    /**
     * Gets the endDate value for this Shuttle.
     * 
     * @return endDate
     */
    public java.lang.String getEndDate() {
        return endDate;
    }


    /**
     * Sets the endDate value for this Shuttle.
     * 
     * @param endDate
     */
    public void setEndDate(java.lang.String endDate) {
        this.endDate = endDate;
    }


    /**
     * Gets the destination value for this Shuttle.
     * 
     * @return destination
     */
    public org.tempuri.BaseDestination getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this Shuttle.
     * 
     * @param destination
     */
    public void setDestination(org.tempuri.BaseDestination destination) {
        this.destination = destination;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Shuttle)) return false;
        Shuttle other = (Shuttle) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.isPrivate == other.isIsPrivate() &&
            this.capacityFrom == other.getCapacityFrom() &&
            this.capacityTo == other.getCapacityTo() &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey()))) &&
            ((this.cityId==null && other.getCityId()==null) || 
             (this.cityId!=null &&
              this.cityId.equals(other.getCityId()))) &&
            ((this.cityName==null && other.getCityName()==null) || 
             (this.cityName!=null &&
              this.cityName.equals(other.getCityName()))) &&
            this.adultRate == other.getAdultRate() &&
            this.childRate == other.getChildRate() &&
            this.totalRate == other.getTotalRate() &&
            this.grossAdult == other.getGrossAdult() &&
            this.grossChild == other.getGrossChild() &&
            this.grossTotal == other.getGrossTotal() &&
            ((this.netRateTotal==null && other.getNetRateTotal()==null) || 
             (this.netRateTotal!=null &&
              this.netRateTotal.equals(other.getNetRateTotal()))) &&
            this.dutyAmount == other.getDutyAmount() &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.agencyPublic==null && other.getAgencyPublic()==null) || 
             (this.agencyPublic!=null &&
              this.agencyPublic.equals(other.getAgencyPublic()))) &&
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission()))) &&
            this.dutyPercent == other.getDutyPercent() &&
            ((this.starDate==null && other.getStarDate()==null) || 
             (this.starDate!=null &&
              this.starDate.equals(other.getStarDate()))) &&
            ((this.endDate==null && other.getEndDate()==null) || 
             (this.endDate!=null &&
              this.endDate.equals(other.getEndDate()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination())));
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
        _hashCode += (isIsPrivate() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += new Float(getCapacityFrom()).hashCode();
        _hashCode += new Float(getCapacityTo()).hashCode();
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        if (getCityId() != null) {
            _hashCode += getCityId().hashCode();
        }
        if (getCityName() != null) {
            _hashCode += getCityName().hashCode();
        }
        _hashCode += new Float(getAdultRate()).hashCode();
        _hashCode += new Float(getChildRate()).hashCode();
        _hashCode += new Float(getTotalRate()).hashCode();
        _hashCode += new Float(getGrossAdult()).hashCode();
        _hashCode += new Float(getGrossChild()).hashCode();
        _hashCode += new Float(getGrossTotal()).hashCode();
        if (getNetRateTotal() != null) {
            _hashCode += getNetRateTotal().hashCode();
        }
        _hashCode += new Float(getDutyAmount()).hashCode();
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        if (getAgencyPublic() != null) {
            _hashCode += getAgencyPublic().hashCode();
        }
        if (getCommission() != null) {
            _hashCode += getCommission().hashCode();
        }
        _hashCode += new Float(getDutyPercent()).hashCode();
        if (getStarDate() != null) {
            _hashCode += getStarDate().hashCode();
        }
        if (getEndDate() != null) {
            _hashCode += getEndDate().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Shuttle.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Shuttle"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isPrivate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "IsPrivate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityFrom");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityFrom"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityTo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Status"));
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
        elemField.setFieldName("cityId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CityId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CityName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdultRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TotalRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossAdult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossAdult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossChild");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossChild"));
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
        elemField.setFieldName("netRateTotal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NetRateTotal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setMinOccurs(0);
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dutyAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DutyAmount"));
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
        elemField.setFieldName("agencyPublic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPublic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Commission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyCommissionConfiguration"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dutyPercent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DutyPercent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("starDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "StarDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("endDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "EndDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseDestination"));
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
