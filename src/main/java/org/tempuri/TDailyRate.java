/**
 * TDailyRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class TDailyRate  implements java.io.Serializable {
    private float adult;

    private org.tempuri.Available available;

    private float child;

    private java.util.Calendar date;

    private org.tempuri.DutyList duties;

    private float exchange;

    private float grossAdult;

    private float grossChild;

    private float grossTotal;

    private org.tempuri.AgencyRate agencyPublic;

    private java.lang.String rateKey;

    private org.tempuri.Tax tax;

    private float total;

    public TDailyRate() {
    }

    public TDailyRate(
           float adult,
           org.tempuri.Available available,
           float child,
           java.util.Calendar date,
           org.tempuri.DutyList duties,
           float exchange,
           float grossAdult,
           float grossChild,
           float grossTotal,
           org.tempuri.AgencyRate agencyPublic,
           java.lang.String rateKey,
           org.tempuri.Tax tax,
           float total) {
           this.adult = adult;
           this.available = available;
           this.child = child;
           this.date = date;
           this.duties = duties;
           this.exchange = exchange;
           this.grossAdult = grossAdult;
           this.grossChild = grossChild;
           this.grossTotal = grossTotal;
           this.agencyPublic = agencyPublic;
           this.rateKey = rateKey;
           this.tax = tax;
           this.total = total;
    }


    /**
     * Gets the adult value for this TDailyRate.
     * 
     * @return adult
     */
    public float getAdult() {
        return adult;
    }


    /**
     * Sets the adult value for this TDailyRate.
     * 
     * @param adult
     */
    public void setAdult(float adult) {
        this.adult = adult;
    }


    /**
     * Gets the available value for this TDailyRate.
     * 
     * @return available
     */
    public org.tempuri.Available getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this TDailyRate.
     * 
     * @param available
     */
    public void setAvailable(org.tempuri.Available available) {
        this.available = available;
    }


    /**
     * Gets the child value for this TDailyRate.
     * 
     * @return child
     */
    public float getChild() {
        return child;
    }


    /**
     * Sets the child value for this TDailyRate.
     * 
     * @param child
     */
    public void setChild(float child) {
        this.child = child;
    }


    /**
     * Gets the date value for this TDailyRate.
     * 
     * @return date
     */
    public java.util.Calendar getDate() {
        return date;
    }


    /**
     * Sets the date value for this TDailyRate.
     * 
     * @param date
     */
    public void setDate(java.util.Calendar date) {
        this.date = date;
    }


    /**
     * Gets the duties value for this TDailyRate.
     * 
     * @return duties
     */
    public org.tempuri.DutyList getDuties() {
        return duties;
    }


    /**
     * Sets the duties value for this TDailyRate.
     * 
     * @param duties
     */
    public void setDuties(org.tempuri.DutyList duties) {
        this.duties = duties;
    }


    /**
     * Gets the exchange value for this TDailyRate.
     * 
     * @return exchange
     */
    public float getExchange() {
        return exchange;
    }


    /**
     * Sets the exchange value for this TDailyRate.
     * 
     * @param exchange
     */
    public void setExchange(float exchange) {
        this.exchange = exchange;
    }


    /**
     * Gets the grossAdult value for this TDailyRate.
     * 
     * @return grossAdult
     */
    public float getGrossAdult() {
        return grossAdult;
    }


    /**
     * Sets the grossAdult value for this TDailyRate.
     * 
     * @param grossAdult
     */
    public void setGrossAdult(float grossAdult) {
        this.grossAdult = grossAdult;
    }


    /**
     * Gets the grossChild value for this TDailyRate.
     * 
     * @return grossChild
     */
    public float getGrossChild() {
        return grossChild;
    }


    /**
     * Sets the grossChild value for this TDailyRate.
     * 
     * @param grossChild
     */
    public void setGrossChild(float grossChild) {
        this.grossChild = grossChild;
    }


    /**
     * Gets the grossTotal value for this TDailyRate.
     * 
     * @return grossTotal
     */
    public float getGrossTotal() {
        return grossTotal;
    }


    /**
     * Sets the grossTotal value for this TDailyRate.
     * 
     * @param grossTotal
     */
    public void setGrossTotal(float grossTotal) {
        this.grossTotal = grossTotal;
    }


    /**
     * Gets the agencyPublic value for this TDailyRate.
     * 
     * @return agencyPublic
     */
    public org.tempuri.AgencyRate getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this TDailyRate.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(org.tempuri.AgencyRate agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the rateKey value for this TDailyRate.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this TDailyRate.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the tax value for this TDailyRate.
     * 
     * @return tax
     */
    public org.tempuri.Tax getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this TDailyRate.
     * 
     * @param tax
     */
    public void setTax(org.tempuri.Tax tax) {
        this.tax = tax;
    }


    /**
     * Gets the total value for this TDailyRate.
     * 
     * @return total
     */
    public float getTotal() {
        return total;
    }


    /**
     * Sets the total value for this TDailyRate.
     * 
     * @param total
     */
    public void setTotal(float total) {
        this.total = total;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TDailyRate)) return false;
        TDailyRate other = (TDailyRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.adult == other.getAdult() &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            this.child == other.getChild() &&
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate()))) &&
            ((this.duties==null && other.getDuties()==null) || 
             (this.duties!=null &&
              this.duties.equals(other.getDuties()))) &&
            this.exchange == other.getExchange() &&
            this.grossAdult == other.getGrossAdult() &&
            this.grossChild == other.getGrossChild() &&
            this.grossTotal == other.getGrossTotal() &&
            ((this.agencyPublic==null && other.getAgencyPublic()==null) || 
             (this.agencyPublic!=null &&
              this.agencyPublic.equals(other.getAgencyPublic()))) &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey()))) &&
            ((this.tax==null && other.getTax()==null) || 
             (this.tax!=null &&
              this.tax.equals(other.getTax()))) &&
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
        int _hashCode = 1;
        _hashCode += new Float(getAdult()).hashCode();
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        _hashCode += new Float(getChild()).hashCode();
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        if (getDuties() != null) {
            _hashCode += getDuties().hashCode();
        }
        _hashCode += new Float(getExchange()).hashCode();
        _hashCode += new Float(getGrossAdult()).hashCode();
        _hashCode += new Float(getGrossChild()).hashCode();
        _hashCode += new Float(getGrossTotal()).hashCode();
        if (getAgencyPublic() != null) {
            _hashCode += getAgencyPublic().hashCode();
        }
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        if (getTax() != null) {
            _hashCode += getTax().hashCode();
        }
        _hashCode += new Float(getTotal()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TDailyRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TDailyRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Adult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
        elemField.setFieldName("child");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Child"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("date");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Date"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DutyList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("exchange");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Exchange"));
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
        elemField.setFieldName("tax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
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
