/**
 * MealPlanMin.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class MealPlanMin  implements java.io.Serializable {
    private java.lang.String id;

    private java.lang.String marketId;

    private int contract;

    private org.tempuri.NightlyRateMin[] nightsDetail;

    private org.tempuri.PromotionMin[] promotions;

    private org.tempuri.RateDetailMin[] rateDetails;

    public MealPlanMin() {
    }

    public MealPlanMin(
           java.lang.String id,
           java.lang.String marketId,
           int contract,
           org.tempuri.NightlyRateMin[] nightsDetail,
           org.tempuri.PromotionMin[] promotions,
           org.tempuri.RateDetailMin[] rateDetails) {
           this.id = id;
           this.marketId = marketId;
           this.contract = contract;
           this.nightsDetail = nightsDetail;
           this.promotions = promotions;
           this.rateDetails = rateDetails;
    }


    /**
     * Gets the id value for this MealPlanMin.
     * 
     * @return id
     */
    public java.lang.String getId() {
        return id;
    }


    /**
     * Sets the id value for this MealPlanMin.
     * 
     * @param id
     */
    public void setId(java.lang.String id) {
        this.id = id;
    }


    /**
     * Gets the marketId value for this MealPlanMin.
     * 
     * @return marketId
     */
    public java.lang.String getMarketId() {
        return marketId;
    }


    /**
     * Sets the marketId value for this MealPlanMin.
     * 
     * @param marketId
     */
    public void setMarketId(java.lang.String marketId) {
        this.marketId = marketId;
    }


    /**
     * Gets the contract value for this MealPlanMin.
     * 
     * @return contract
     */
    public int getContract() {
        return contract;
    }


    /**
     * Sets the contract value for this MealPlanMin.
     * 
     * @param contract
     */
    public void setContract(int contract) {
        this.contract = contract;
    }


    /**
     * Gets the nightsDetail value for this MealPlanMin.
     * 
     * @return nightsDetail
     */
    public org.tempuri.NightlyRateMin[] getNightsDetail() {
        return nightsDetail;
    }


    /**
     * Sets the nightsDetail value for this MealPlanMin.
     * 
     * @param nightsDetail
     */
    public void setNightsDetail(org.tempuri.NightlyRateMin[] nightsDetail) {
        this.nightsDetail = nightsDetail;
    }


    /**
     * Gets the promotions value for this MealPlanMin.
     * 
     * @return promotions
     */
    public org.tempuri.PromotionMin[] getPromotions() {
        return promotions;
    }


    /**
     * Sets the promotions value for this MealPlanMin.
     * 
     * @param promotions
     */
    public void setPromotions(org.tempuri.PromotionMin[] promotions) {
        this.promotions = promotions;
    }


    /**
     * Gets the rateDetails value for this MealPlanMin.
     * 
     * @return rateDetails
     */
    public org.tempuri.RateDetailMin[] getRateDetails() {
        return rateDetails;
    }


    /**
     * Sets the rateDetails value for this MealPlanMin.
     * 
     * @param rateDetails
     */
    public void setRateDetails(org.tempuri.RateDetailMin[] rateDetails) {
        this.rateDetails = rateDetails;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof MealPlanMin)) return false;
        MealPlanMin other = (MealPlanMin) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.marketId==null && other.getMarketId()==null) || 
             (this.marketId!=null &&
              this.marketId.equals(other.getMarketId()))) &&
            this.contract == other.getContract() &&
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
        int _hashCode = 1;
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getMarketId() != null) {
            _hashCode += getMarketId().hashCode();
        }
        _hashCode += getContract();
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
        new org.apache.axis.description.TypeDesc(MealPlanMin.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlanMin"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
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
        elemField.setFieldName("nightsDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NightsDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NightlyRateMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "NightlyRateMin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promotions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Promotions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PromotionMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "PromotionMin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rateDetails");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetails"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetailMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "RateDetailMin"));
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
