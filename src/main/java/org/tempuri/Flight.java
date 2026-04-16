/**
 * Flight.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Flight  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.AncillaryDetail[] ancilliariesRates;

    private AvailabilityStatus status;

    private org.tempuri.TypeCabotage cabotage;

    private org.tempuri.DutyList duty;

    private float grossPaxRate;

    private float grossTotalRate;

    private java.lang.String country;

    private java.lang.String currency;

    private float paxRate;

    private java.lang.String rateKey;

    private org.tempuri.Stretch[] streches;

    private org.tempuri.TaxList taxesRate;

    private float totalRate;

    private org.tempuri.AgencyFlightMarkup agency;

    public Flight() {
    }

    public Flight(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.AncillaryDetail[] ancilliariesRates,
           AvailabilityStatus status,
           org.tempuri.TypeCabotage cabotage,
           org.tempuri.DutyList duty,
           float grossPaxRate,
           float grossTotalRate,
           java.lang.String country,
           java.lang.String currency,
           float paxRate,
           java.lang.String rateKey,
           org.tempuri.Stretch[] streches,
           org.tempuri.TaxList taxesRate,
           float totalRate,
           org.tempuri.AgencyFlightMarkup agency) {
        super(
            id,
            name,
            description);
        this.ancilliariesRates = ancilliariesRates;
        this.status = status;
        this.cabotage = cabotage;
        this.duty = duty;
        this.grossPaxRate = grossPaxRate;
        this.grossTotalRate = grossTotalRate;
        this.country = country;
        this.currency = currency;
        this.paxRate = paxRate;
        this.rateKey = rateKey;
        this.streches = streches;
        this.taxesRate = taxesRate;
        this.totalRate = totalRate;
        this.agency = agency;
    }


    /**
     * Gets the ancilliariesRates value for this Flight.
     * 
     * @return ancilliariesRates
     */
    public org.tempuri.AncillaryDetail[] getAncilliariesRates() {
        return ancilliariesRates;
    }


    /**
     * Sets the ancilliariesRates value for this Flight.
     * 
     * @param ancilliariesRates
     */
    public void setAncilliariesRates(org.tempuri.AncillaryDetail[] ancilliariesRates) {
        this.ancilliariesRates = ancilliariesRates;
    }


    /**
     * Gets the status value for this Flight.
     * 
     * @return status
     */
    public AvailabilityStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this Flight.
     * 
     * @param status
     */
    public void setStatus(AvailabilityStatus status) {
        this.status = status;
    }


    /**
     * Gets the cabotage value for this Flight.
     * 
     * @return cabotage
     */
    public org.tempuri.TypeCabotage getCabotage() {
        return cabotage;
    }


    /**
     * Sets the cabotage value for this Flight.
     * 
     * @param cabotage
     */
    public void setCabotage(org.tempuri.TypeCabotage cabotage) {
        this.cabotage = cabotage;
    }


    /**
     * Gets the duty value for this Flight.
     * 
     * @return duty
     */
    public org.tempuri.DutyList getDuty() {
        return duty;
    }


    /**
     * Sets the duty value for this Flight.
     * 
     * @param duty
     */
    public void setDuty(org.tempuri.DutyList duty) {
        this.duty = duty;
    }


    /**
     * Gets the grossPaxRate value for this Flight.
     * 
     * @return grossPaxRate
     */
    public float getGrossPaxRate() {
        return grossPaxRate;
    }


    /**
     * Sets the grossPaxRate value for this Flight.
     * 
     * @param grossPaxRate
     */
    public void setGrossPaxRate(float grossPaxRate) {
        this.grossPaxRate = grossPaxRate;
    }


    /**
     * Gets the grossTotalRate value for this Flight.
     * 
     * @return grossTotalRate
     */
    public float getGrossTotalRate() {
        return grossTotalRate;
    }


    /**
     * Sets the grossTotalRate value for this Flight.
     * 
     * @param grossTotalRate
     */
    public void setGrossTotalRate(float grossTotalRate) {
        this.grossTotalRate = grossTotalRate;
    }


    /**
     * Gets the country value for this Flight.
     * 
     * @return country
     */
    public java.lang.String getCountry() {
        return country;
    }


    /**
     * Sets the country value for this Flight.
     * 
     * @param country
     */
    public void setCountry(java.lang.String country) {
        this.country = country;
    }


    /**
     * Gets the currency value for this Flight.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this Flight.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the paxRate value for this Flight.
     * 
     * @return paxRate
     */
    public float getPaxRate() {
        return paxRate;
    }


    /**
     * Sets the paxRate value for this Flight.
     * 
     * @param paxRate
     */
    public void setPaxRate(float paxRate) {
        this.paxRate = paxRate;
    }


    /**
     * Gets the rateKey value for this Flight.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this Flight.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the streches value for this Flight.
     * 
     * @return streches
     */
    public org.tempuri.Stretch[] getStreches() {
        return streches;
    }


    /**
     * Sets the streches value for this Flight.
     * 
     * @param streches
     */
    public void setStreches(org.tempuri.Stretch[] streches) {
        this.streches = streches;
    }


    /**
     * Gets the taxesRate value for this Flight.
     * 
     * @return taxesRate
     */
    public org.tempuri.TaxList getTaxesRate() {
        return taxesRate;
    }


    /**
     * Sets the taxesRate value for this Flight.
     * 
     * @param taxesRate
     */
    public void setTaxesRate(org.tempuri.TaxList taxesRate) {
        this.taxesRate = taxesRate;
    }


    /**
     * Gets the totalRate value for this Flight.
     * 
     * @return totalRate
     */
    public float getTotalRate() {
        return totalRate;
    }


    /**
     * Sets the totalRate value for this Flight.
     * 
     * @param totalRate
     */
    public void setTotalRate(float totalRate) {
        this.totalRate = totalRate;
    }


    /**
     * Gets the agency value for this Flight.
     * 
     * @return agency
     */
    public org.tempuri.AgencyFlightMarkup getAgency() {
        return agency;
    }


    /**
     * Sets the agency value for this Flight.
     * 
     * @param agency
     */
    public void setAgency(org.tempuri.AgencyFlightMarkup agency) {
        this.agency = agency;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Flight)) return false;
        Flight other = (Flight) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.ancilliariesRates==null && other.getAncilliariesRates()==null) || 
             (this.ancilliariesRates!=null &&
              java.util.Arrays.equals(this.ancilliariesRates, other.getAncilliariesRates()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.cabotage==null && other.getCabotage()==null) || 
             (this.cabotage!=null &&
              this.cabotage.equals(other.getCabotage()))) &&
            ((this.duty==null && other.getDuty()==null) || 
             (this.duty!=null &&
              this.duty.equals(other.getDuty()))) &&
            this.grossPaxRate == other.getGrossPaxRate() &&
            this.grossTotalRate == other.getGrossTotalRate() &&
            ((this.country==null && other.getCountry()==null) || 
             (this.country!=null &&
              this.country.equals(other.getCountry()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            this.paxRate == other.getPaxRate() &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey()))) &&
            ((this.streches==null && other.getStreches()==null) || 
             (this.streches!=null &&
              java.util.Arrays.equals(this.streches, other.getStreches()))) &&
            ((this.taxesRate==null && other.getTaxesRate()==null) || 
             (this.taxesRate!=null &&
              this.taxesRate.equals(other.getTaxesRate()))) &&
            this.totalRate == other.getTotalRate() &&
            ((this.agency==null && other.getAgency()==null) || 
             (this.agency!=null &&
              this.agency.equals(other.getAgency())));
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
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getCabotage() != null) {
            _hashCode += getCabotage().hashCode();
        }
        if (getDuty() != null) {
            _hashCode += getDuty().hashCode();
        }
        _hashCode += new Float(getGrossPaxRate()).hashCode();
        _hashCode += new Float(getGrossTotalRate()).hashCode();
        if (getCountry() != null) {
            _hashCode += getCountry().hashCode();
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        _hashCode += new Float(getPaxRate()).hashCode();
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        if (getStreches() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStreches());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStreches(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTaxesRate() != null) {
            _hashCode += getTaxesRate().hashCode();
        }
        _hashCode += new Float(getTotalRate()).hashCode();
        if (getAgency() != null) {
            _hashCode += getAgency().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Flight.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Flight"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ancilliariesRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AncilliariesRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryDetail"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("", "AvailabilityStatus"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cabotage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cabotage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TypeCabotage"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duty");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duty"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DutyList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossPaxRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossPaxRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossTotalRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossTotalRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
        elemField.setFieldName("paxRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PaxRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
        elemField.setFieldName("streches");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Streches"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Stretch"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Strech"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxesRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxesRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TotalRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Agency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyFlightMarkup"));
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
