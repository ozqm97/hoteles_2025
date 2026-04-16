/**
 * Rate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Rate  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private float daily;

    private float dutyAmount;

    private float grossDaily;

    private float grossTotal;

    private org.tempuri.AgencyRate agencyPublic;

    private java.lang.String rateKey;

    private org.tempuri.TaxList taxes;

    private float total;

    public Rate() {
    }

    public Rate(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           float daily,
           float dutyAmount,
           float grossDaily,
           float grossTotal,
           org.tempuri.AgencyRate agencyPublic,
           java.lang.String rateKey,
           org.tempuri.TaxList taxes,
           float total) {
        super(
            id,
            name,
            description);
        this.daily = daily;
        this.dutyAmount = dutyAmount;
        this.grossDaily = grossDaily;
        this.grossTotal = grossTotal;
        this.agencyPublic = agencyPublic;
        this.rateKey = rateKey;
        this.taxes = taxes;
        this.total = total;
    }


    /**
     * Gets the daily value for this Rate.
     * 
     * @return daily
     */
    public float getDaily() {
        return daily;
    }


    /**
     * Sets the daily value for this Rate.
     * 
     * @param daily
     */
    public void setDaily(float daily) {
        this.daily = daily;
    }


    /**
     * Gets the dutyAmount value for this Rate.
     * 
     * @return dutyAmount
     */
    public float getDutyAmount() {
        return dutyAmount;
    }


    /**
     * Sets the dutyAmount value for this Rate.
     * 
     * @param dutyAmount
     */
    public void setDutyAmount(float dutyAmount) {
        this.dutyAmount = dutyAmount;
    }


    /**
     * Gets the grossDaily value for this Rate.
     * 
     * @return grossDaily
     */
    public float getGrossDaily() {
        return grossDaily;
    }


    /**
     * Sets the grossDaily value for this Rate.
     * 
     * @param grossDaily
     */
    public void setGrossDaily(float grossDaily) {
        this.grossDaily = grossDaily;
    }


    /**
     * Gets the grossTotal value for this Rate.
     * 
     * @return grossTotal
     */
    public float getGrossTotal() {
        return grossTotal;
    }


    /**
     * Sets the grossTotal value for this Rate.
     * 
     * @param grossTotal
     */
    public void setGrossTotal(float grossTotal) {
        this.grossTotal = grossTotal;
    }


    /**
     * Gets the agencyPublic value for this Rate.
     * 
     * @return agencyPublic
     */
    public org.tempuri.AgencyRate getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this Rate.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(org.tempuri.AgencyRate agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the rateKey value for this Rate.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this Rate.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the taxes value for this Rate.
     * 
     * @return taxes
     */
    public org.tempuri.TaxList getTaxes() {
        return taxes;
    }


    /**
     * Sets the taxes value for this Rate.
     * 
     * @param taxes
     */
    public void setTaxes(org.tempuri.TaxList taxes) {
        this.taxes = taxes;
    }


    /**
     * Gets the total value for this Rate.
     * 
     * @return total
     */
    public float getTotal() {
        return total;
    }


    /**
     * Sets the total value for this Rate.
     * 
     * @param total
     */
    public void setTotal(float total) {
        this.total = total;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Rate)) return false;
        Rate other = (Rate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.daily == other.getDaily() &&
            this.dutyAmount == other.getDutyAmount() &&
            this.grossDaily == other.getGrossDaily() &&
            this.grossTotal == other.getGrossTotal() &&
            ((this.agencyPublic==null && other.getAgencyPublic()==null) || 
             (this.agencyPublic!=null &&
              this.agencyPublic.equals(other.getAgencyPublic()))) &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey()))) &&
            ((this.taxes==null && other.getTaxes()==null) || 
             (this.taxes!=null &&
              this.taxes.equals(other.getTaxes()))) &&
            this.total == other.getTotal();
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
        _hashCode += new Float(getDaily()).hashCode();
        _hashCode += new Float(getDutyAmount()).hashCode();
        _hashCode += new Float(getGrossDaily()).hashCode();
        _hashCode += new Float(getGrossTotal()).hashCode();
        if (getAgencyPublic() != null) {
            _hashCode += getAgencyPublic().hashCode();
        }
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        if (getTaxes() != null) {
            _hashCode += getTaxes().hashCode();
        }
        _hashCode += new Float(getTotal()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Rate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Rate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("daily");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Daily"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dutyAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DutyAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossDaily");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossDaily"));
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
        elemField.setFieldName("agencyPublic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPublic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyRate"));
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
        elemField.setFieldName("taxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Taxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("total");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Total"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
