/**
 * ItineraryOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryOption  implements java.io.Serializable {
    private org.tempuri.AncillaryDetail[] ancilliariesRates;

    private org.tempuri.Available available;

    private org.tempuri.BaggageOption[] baggageOptions;

    private org.tempuri.DutyList duties;

    private org.tempuri.FlightEmission emission;

    private org.tempuri.FlightInterfaceInfo interfaceInfo;

    private org.tempuri.FlightMarkup markUp;

    private org.tempuri.FlightPaxRate[] paxRates;

    private java.lang.String[] id;

    private org.tempuri.FlightPromotion promotionInformation;

    private org.tempuri.Stretch[][] stretchOptions;

    private org.tempuri.TaxList taxesRate;

    private org.tempuri.TypeCabotage cabotage;  // attribute

    private java.lang.String id2;  // attribute

    private java.lang.String rateKey;  // attribute

    public ItineraryOption() {
    }

    public ItineraryOption(
           org.tempuri.AncillaryDetail[] ancilliariesRates,
           org.tempuri.Available available,
           org.tempuri.BaggageOption[] baggageOptions,
           org.tempuri.DutyList duties,
           org.tempuri.FlightEmission emission,
           org.tempuri.FlightInterfaceInfo interfaceInfo,
           org.tempuri.FlightMarkup markUp,
           org.tempuri.FlightPaxRate[] paxRates,
           java.lang.String[] id,
           org.tempuri.FlightPromotion promotionInformation,
           org.tempuri.Stretch[][] stretchOptions,
           org.tempuri.TaxList taxesRate,
           org.tempuri.TypeCabotage cabotage,
           java.lang.String id2,
           java.lang.String rateKey) {
           this.ancilliariesRates = ancilliariesRates;
           this.available = available;
           this.baggageOptions = baggageOptions;
           this.duties = duties;
           this.emission = emission;
           this.interfaceInfo = interfaceInfo;
           this.markUp = markUp;
           this.paxRates = paxRates;
           this.id = id;
           this.promotionInformation = promotionInformation;
           this.stretchOptions = stretchOptions;
           this.taxesRate = taxesRate;
           this.cabotage = cabotage;
           this.id2 = id2;
           this.rateKey = rateKey;
    }


    /**
     * Gets the ancilliariesRates value for this ItineraryOption.
     * 
     * @return ancilliariesRates
     */
    public org.tempuri.AncillaryDetail[] getAncilliariesRates() {
        return ancilliariesRates;
    }


    /**
     * Sets the ancilliariesRates value for this ItineraryOption.
     * 
     * @param ancilliariesRates
     */
    public void setAncilliariesRates(org.tempuri.AncillaryDetail[] ancilliariesRates) {
        this.ancilliariesRates = ancilliariesRates;
    }


    /**
     * Gets the available value for this ItineraryOption.
     * 
     * @return available
     */
    public org.tempuri.Available getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this ItineraryOption.
     * 
     * @param available
     */
    public void setAvailable(org.tempuri.Available available) {
        this.available = available;
    }


    /**
     * Gets the baggageOptions value for this ItineraryOption.
     * 
     * @return baggageOptions
     */
    public org.tempuri.BaggageOption[] getBaggageOptions() {
        return baggageOptions;
    }


    /**
     * Sets the baggageOptions value for this ItineraryOption.
     * 
     * @param baggageOptions
     */
    public void setBaggageOptions(org.tempuri.BaggageOption[] baggageOptions) {
        this.baggageOptions = baggageOptions;
    }


    /**
     * Gets the duties value for this ItineraryOption.
     * 
     * @return duties
     */
    public org.tempuri.DutyList getDuties() {
        return duties;
    }


    /**
     * Sets the duties value for this ItineraryOption.
     * 
     * @param duties
     */
    public void setDuties(org.tempuri.DutyList duties) {
        this.duties = duties;
    }


    /**
     * Gets the emission value for this ItineraryOption.
     * 
     * @return emission
     */
    public org.tempuri.FlightEmission getEmission() {
        return emission;
    }


    /**
     * Sets the emission value for this ItineraryOption.
     * 
     * @param emission
     */
    public void setEmission(org.tempuri.FlightEmission emission) {
        this.emission = emission;
    }


    /**
     * Gets the interfaceInfo value for this ItineraryOption.
     * 
     * @return interfaceInfo
     */
    public org.tempuri.FlightInterfaceInfo getInterfaceInfo() {
        return interfaceInfo;
    }


    /**
     * Sets the interfaceInfo value for this ItineraryOption.
     * 
     * @param interfaceInfo
     */
    public void setInterfaceInfo(org.tempuri.FlightInterfaceInfo interfaceInfo) {
        this.interfaceInfo = interfaceInfo;
    }


    /**
     * Gets the markUp value for this ItineraryOption.
     * 
     * @return markUp
     */
    public org.tempuri.FlightMarkup getMarkUp() {
        return markUp;
    }


    /**
     * Sets the markUp value for this ItineraryOption.
     * 
     * @param markUp
     */
    public void setMarkUp(org.tempuri.FlightMarkup markUp) {
        this.markUp = markUp;
    }


    /**
     * Gets the paxRates value for this ItineraryOption.
     * 
     * @return paxRates
     */
    public org.tempuri.FlightPaxRate[] getPaxRates() {
        return paxRates;
    }


    /**
     * Sets the paxRates value for this ItineraryOption.
     * 
     * @param paxRates
     */
    public void setPaxRates(org.tempuri.FlightPaxRate[] paxRates) {
        this.paxRates = paxRates;
    }


    /**
     * Gets the id value for this ItineraryOption.
     * 
     * @return id
     */
    public java.lang.String[] getId() {
        return id;
    }


    /**
     * Sets the id value for this ItineraryOption.
     * 
     * @param id
     */
    public void setId(java.lang.String[] id) {
        this.id = id;
    }


    /**
     * Gets the promotionInformation value for this ItineraryOption.
     * 
     * @return promotionInformation
     */
    public org.tempuri.FlightPromotion getPromotionInformation() {
        return promotionInformation;
    }


    /**
     * Sets the promotionInformation value for this ItineraryOption.
     * 
     * @param promotionInformation
     */
    public void setPromotionInformation(org.tempuri.FlightPromotion promotionInformation) {
        this.promotionInformation = promotionInformation;
    }


    /**
     * Gets the stretchOptions value for this ItineraryOption.
     * 
     * @return stretchOptions
     */
    public org.tempuri.Stretch[][] getStretchOptions() {
        return stretchOptions;
    }


    /**
     * Sets the stretchOptions value for this ItineraryOption.
     * 
     * @param stretchOptions
     */
    public void setStretchOptions(org.tempuri.Stretch[][] stretchOptions) {
        this.stretchOptions = stretchOptions;
    }


    /**
     * Gets the taxesRate value for this ItineraryOption.
     * 
     * @return taxesRate
     */
    public org.tempuri.TaxList getTaxesRate() {
        return taxesRate;
    }


    /**
     * Sets the taxesRate value for this ItineraryOption.
     * 
     * @param taxesRate
     */
    public void setTaxesRate(org.tempuri.TaxList taxesRate) {
        this.taxesRate = taxesRate;
    }


    /**
     * Gets the cabotage value for this ItineraryOption.
     * 
     * @return cabotage
     */
    public org.tempuri.TypeCabotage getCabotage() {
        return cabotage;
    }


    /**
     * Sets the cabotage value for this ItineraryOption.
     * 
     * @param cabotage
     */
    public void setCabotage(org.tempuri.TypeCabotage cabotage) {
        this.cabotage = cabotage;
    }


    /**
     * Gets the id2 value for this ItineraryOption.
     * 
     * @return id2
     */
    public java.lang.String getId2() {
        return id2;
    }


    /**
     * Sets the id2 value for this ItineraryOption.
     * 
     * @param id2
     */
    public void setId2(java.lang.String id2) {
        this.id2 = id2;
    }


    /**
     * Gets the rateKey value for this ItineraryOption.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this ItineraryOption.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryOption)) return false;
        ItineraryOption other = (ItineraryOption) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.ancilliariesRates==null && other.getAncilliariesRates()==null) || 
             (this.ancilliariesRates!=null &&
              java.util.Arrays.equals(this.ancilliariesRates, other.getAncilliariesRates()))) &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            ((this.baggageOptions==null && other.getBaggageOptions()==null) || 
             (this.baggageOptions!=null &&
              java.util.Arrays.equals(this.baggageOptions, other.getBaggageOptions()))) &&
            ((this.duties==null && other.getDuties()==null) || 
             (this.duties!=null &&
              this.duties.equals(other.getDuties()))) &&
            ((this.emission==null && other.getEmission()==null) || 
             (this.emission!=null &&
              this.emission.equals(other.getEmission()))) &&
            ((this.interfaceInfo==null && other.getInterfaceInfo()==null) || 
             (this.interfaceInfo!=null &&
              this.interfaceInfo.equals(other.getInterfaceInfo()))) &&
            ((this.markUp==null && other.getMarkUp()==null) || 
             (this.markUp!=null &&
              this.markUp.equals(other.getMarkUp()))) &&
            ((this.paxRates==null && other.getPaxRates()==null) || 
             (this.paxRates!=null &&
              java.util.Arrays.equals(this.paxRates, other.getPaxRates()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              java.util.Arrays.equals(this.id, other.getId()))) &&
            ((this.promotionInformation==null && other.getPromotionInformation()==null) || 
             (this.promotionInformation!=null &&
              this.promotionInformation.equals(other.getPromotionInformation()))) &&
            ((this.stretchOptions==null && other.getStretchOptions()==null) || 
             (this.stretchOptions!=null &&
              java.util.Arrays.equals(this.stretchOptions, other.getStretchOptions()))) &&
            ((this.taxesRate==null && other.getTaxesRate()==null) || 
             (this.taxesRate!=null &&
              this.taxesRate.equals(other.getTaxesRate()))) &&
            ((this.cabotage==null && other.getCabotage()==null) || 
             (this.cabotage!=null &&
              this.cabotage.equals(other.getCabotage()))) &&
            ((this.id2==null && other.getId2()==null) || 
             (this.id2!=null &&
              this.id2.equals(other.getId2()))) &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey())));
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
        if (getAncilliariesRates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAncilliariesRates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAncilliariesRates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        if (getBaggageOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBaggageOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBaggageOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDuties() != null) {
            _hashCode += getDuties().hashCode();
        }
        if (getEmission() != null) {
            _hashCode += getEmission().hashCode();
        }
        if (getInterfaceInfo() != null) {
            _hashCode += getInterfaceInfo().hashCode();
        }
        if (getMarkUp() != null) {
            _hashCode += getMarkUp().hashCode();
        }
        if (getPaxRates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPaxRates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPaxRates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getId() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getId());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getId(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPromotionInformation() != null) {
            _hashCode += getPromotionInformation().hashCode();
        }
        if (getStretchOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStretchOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStretchOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTaxesRate() != null) {
            _hashCode += getTaxesRate().hashCode();
        }
        if (getCabotage() != null) {
            _hashCode += getCabotage().hashCode();
        }
        if (getId2() != null) {
            _hashCode += getId2().hashCode();
        }
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryOption"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cabotage");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Cabotage"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TypeCabotage"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("rateKey");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RateKey"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ancilliariesRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AncilliariesRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryDetail"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("baggageOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "baggageOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaggageOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "BaggageOption"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DutyList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("emission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Emission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightEmission"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("interfaceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "InterfaceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightInterfaceInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("markUp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MarkUp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightMarkup"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PaxRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightPaxRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "FlightPaxRate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "string"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promotionInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PromotionInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightPromotion"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stretchOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "StretchOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "StretchOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "StretchOption"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxesRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxesRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxList"));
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
