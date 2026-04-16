/**
 * MealPlan.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class MealPlan  extends org.tempuri.RateDetail  implements java.io.Serializable {
    private java.lang.String marketId;

    private int contract;

    private java.lang.String currency;

    private org.tempuri.NightlyRate[] nightsDetail;

    private org.tempuri.Promotion[] promotions;

    private org.tempuri.RateDetail[] rateDetails;

    public MealPlan() {
    }

    public MealPlan(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.AgencyRate agencyPublic,
           org.tempuri.Available available,
           float averageGrossNormal,
           float averageGrossTotal,
           float averageNormal,
           float averageTotal,
           org.tempuri.CancellationPolicy cancellationPolicy,
           float dutyAmount,
           float grossNormal,
           float grossTotal,
           float normal,
           java.lang.String paxCount,
           java.lang.String rateKey,
           int roomsCount,
           float total,
           java.lang.Float amount,
           java.lang.Float assurance,
           java.lang.String assurancePolicy,
           org.tempuri.ProviderRate providerRate,
           java.lang.String marketId,
           int contract,
           java.lang.String currency,
           org.tempuri.NightlyRate[] nightsDetail,
           org.tempuri.Promotion[] promotions,
           org.tempuri.RateDetail[] rateDetails) {
        super(
            id,
            name,
            description,
            agencyPublic,
            available,
            averageGrossNormal,
            averageGrossTotal,
            averageNormal,
            averageTotal,
            cancellationPolicy,
            dutyAmount,
            grossNormal,
            grossTotal,
            normal,
            paxCount,
            rateKey,
            roomsCount,
            total,
            amount,
            assurance,
            assurancePolicy,
            providerRate);
        this.marketId = marketId;
        this.contract = contract;
        this.currency = currency;
        this.nightsDetail = nightsDetail;
        this.promotions = promotions;
        this.rateDetails = rateDetails;
    }


    /**
     * Gets the marketId value for this MealPlan.
     * 
     * @return marketId
     */
    public java.lang.String getMarketId() {
        return marketId;
    }


    /**
     * Sets the marketId value for this MealPlan.
     * 
     * @param marketId
     */
    public void setMarketId(java.lang.String marketId) {
        this.marketId = marketId;
    }


    /**
     * Gets the contract value for this MealPlan.
     * 
     * @return contract
     */
    public int getContract() {
        return contract;
    }


    /**
     * Sets the contract value for this MealPlan.
     * 
     * @param contract
     */
    public void setContract(int contract) {
        this.contract = contract;
    }


    /**
     * Gets the currency value for this MealPlan.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this MealPlan.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the nightsDetail value for this MealPlan.
     * 
     * @return nightsDetail
     */
    public org.tempuri.NightlyRate[] getNightsDetail() {
        return nightsDetail;
    }


    /**
     * Sets the nightsDetail value for this MealPlan.
     * 
     * @param nightsDetail
     */
    public void setNightsDetail(org.tempuri.NightlyRate[] nightsDetail) {
        this.nightsDetail = nightsDetail;
    }


    /**
     * Gets the promotions value for this MealPlan.
     * 
     * @return promotions
     */
    public org.tempuri.Promotion[] getPromotions() {
        return promotions;
    }


    /**
     * Sets the promotions value for this MealPlan.
     * 
     * @param promotions
     */
    public void setPromotions(org.tempuri.Promotion[] promotions) {
        this.promotions = promotions;
    }


    /**
     * Gets the rateDetails value for this MealPlan.
     * 
     * @return rateDetails
     */
    public org.tempuri.RateDetail[] getRateDetails() {
        return rateDetails;
    }


    /**
     * Sets the rateDetails value for this MealPlan.
     * 
     * @param rateDetails
     */
    public void setRateDetails(org.tempuri.RateDetail[] rateDetails) {
        this.rateDetails = rateDetails;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof MealPlan)) return false;
        MealPlan other = (MealPlan) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.marketId==null && other.getMarketId()==null) || 
             (this.marketId!=null &&
              this.marketId.equals(other.getMarketId()))) &&
            this.contract == other.getContract() &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            ((this.nightsDetail==null && other.getNightsDetail()==null) || 
             (this.nightsDetail!=null &&
              java.util.Arrays.equals(this.nightsDetail, other.getNightsDetail()))) &&
            ((this.promotions==null && other.getPromotions()==null) || 
             (this.promotions!=null &&
              java.util.Arrays.equals(this.promotions, other.getPromotions()))) &&
            ((this.rateDetails==null && other.getRateDetails()==null) || 
             (this.rateDetails!=null &&
              java.util.Arrays.equals(this.rateDetails, other.getRateDetails())));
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
        if (getMarketId() != null) {
            _hashCode += getMarketId().hashCode();
        }
        _hashCode += getContract();
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        if (getNightsDetail() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNightsDetail());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNightsDetail(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPromotions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPromotions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPromotions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRateDetails() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRateDetails());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRateDetails(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(MealPlan.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlan"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("marketId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MarketId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contract");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Contract"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("currency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nightsDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NightsDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NightlyRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "NightlyRate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promotions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Promotions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Promotion"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Promotion"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rateDetails");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetails"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetail"));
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
