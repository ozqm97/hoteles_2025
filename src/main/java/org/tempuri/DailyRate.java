/**
 * DailyRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class DailyRate  implements java.io.Serializable {
    private float adult;

    private float child;

    private float grossAdult;

    private float grossChild;

    private float dutyPercent;

    private float dutyAmount;

    private java.util.Calendar date;

    private java.lang.String rateKey;

    private java.lang.String available;

    private float total;

    private float grossTotal;

    private java.lang.Float netRateTotal;

    private float tax;

    private org.tempuri.AgencyRate agencyPublic;

    private org.tempuri.CancellationPolicy cancellationPolicy;

    public DailyRate() {
    }

    public DailyRate(
           float adult,
           float child,
           float grossAdult,
           float grossChild,
           float dutyPercent,
           float dutyAmount,
           java.util.Calendar date,
           java.lang.String rateKey,
           java.lang.String available,
           float total,
           float grossTotal,
           java.lang.Float netRateTotal,
           float tax,
           org.tempuri.AgencyRate agencyPublic,
           org.tempuri.CancellationPolicy cancellationPolicy) {
           this.adult = adult;
           this.child = child;
           this.grossAdult = grossAdult;
           this.grossChild = grossChild;
           this.dutyPercent = dutyPercent;
           this.dutyAmount = dutyAmount;
           this.date = date;
           this.rateKey = rateKey;
           this.available = available;
           this.total = total;
           this.grossTotal = grossTotal;
           this.netRateTotal = netRateTotal;
           this.tax = tax;
           this.agencyPublic = agencyPublic;
           this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the adult value for this DailyRate.
     * 
     * @return adult
     */
    public float getAdult() {
        return adult;
    }


    /**
     * Sets the adult value for this DailyRate.
     * 
     * @param adult
     */
    public void setAdult(float adult) {
        this.adult = adult;
    }


    /**
     * Gets the child value for this DailyRate.
     * 
     * @return child
     */
    public float getChild() {
        return child;
    }


    /**
     * Sets the child value for this DailyRate.
     * 
     * @param child
     */
    public void setChild(float child) {
        this.child = child;
    }


    /**
     * Gets the grossAdult value for this DailyRate.
     * 
     * @return grossAdult
     */
    public float getGrossAdult() {
        return grossAdult;
    }


    /**
     * Sets the grossAdult value for this DailyRate.
     * 
     * @param grossAdult
     */
    public void setGrossAdult(float grossAdult) {
        this.grossAdult = grossAdult;
    }


    /**
     * Gets the grossChild value for this DailyRate.
     * 
     * @return grossChild
     */
    public float getGrossChild() {
        return grossChild;
    }


    /**
     * Sets the grossChild value for this DailyRate.
     * 
     * @param grossChild
     */
    public void setGrossChild(float grossChild) {
        this.grossChild = grossChild;
    }


    /**
     * Gets the dutyPercent value for this DailyRate.
     * 
     * @return dutyPercent
     */
    public float getDutyPercent() {
        return dutyPercent;
    }


    /**
     * Sets the dutyPercent value for this DailyRate.
     * 
     * @param dutyPercent
     */
    public void setDutyPercent(float dutyPercent) {
        this.dutyPercent = dutyPercent;
    }


    /**
     * Gets the dutyAmount value for this DailyRate.
     * 
     * @return dutyAmount
     */
    public float getDutyAmount() {
        return dutyAmount;
    }


    /**
     * Sets the dutyAmount value for this DailyRate.
     * 
     * @param dutyAmount
     */
    public void setDutyAmount(float dutyAmount) {
        this.dutyAmount = dutyAmount;
    }


    /**
     * Gets the date value for this DailyRate.
     * 
     * @return date
     */
    public java.util.Calendar getDate() {
        return date;
    }


    /**
     * Sets the date value for this DailyRate.
     * 
     * @param date
     */
    public void setDate(java.util.Calendar date) {
        this.date = date;
    }


    /**
     * Gets the rateKey value for this DailyRate.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this DailyRate.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the available value for this DailyRate.
     * 
     * @return available
     */
    public java.lang.String getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this DailyRate.
     * 
     * @param available
     */
    public void setAvailable(java.lang.String available) {
        this.available = available;
    }


    /**
     * Gets the total value for this DailyRate.
     * 
     * @return total
     */
    public float getTotal() {
        return total;
    }


    /**
     * Sets the total value for this DailyRate.
     * 
     * @param total
     */
    public void setTotal(float total) {
        this.total = total;
    }


    /**
     * Gets the grossTotal value for this DailyRate.
     * 
     * @return grossTotal
     */
    public float getGrossTotal() {
        return grossTotal;
    }


    /**
     * Sets the grossTotal value for this DailyRate.
     * 
     * @param grossTotal
     */
    public void setGrossTotal(float grossTotal) {
        this.grossTotal = grossTotal;
    }


    /**
     * Gets the netRateTotal value for this DailyRate.
     * 
     * @return netRateTotal
     */
    public java.lang.Float getNetRateTotal() {
        return netRateTotal;
    }


    /**
     * Sets the netRateTotal value for this DailyRate.
     * 
     * @param netRateTotal
     */
    public void setNetRateTotal(java.lang.Float netRateTotal) {
        this.netRateTotal = netRateTotal;
    }


    /**
     * Gets the tax value for this DailyRate.
     * 
     * @return tax
     */
    public float getTax() {
        return tax;
    }


    /**
     * Sets the tax value for this DailyRate.
     * 
     * @param tax
     */
    public void setTax(float tax) {
        this.tax = tax;
    }


    /**
     * Gets the agencyPublic value for this DailyRate.
     * 
     * @return agencyPublic
     */
    public org.tempuri.AgencyRate getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this DailyRate.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(org.tempuri.AgencyRate agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the cancellationPolicy value for this DailyRate.
     * 
     * @return cancellationPolicy
     */
    public org.tempuri.CancellationPolicy getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this DailyRate.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(org.tempuri.CancellationPolicy cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DailyRate)) return false;
        DailyRate other = (DailyRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.adult == other.getAdult() &&
            this.child == other.getChild() &&
            this.grossAdult == other.getGrossAdult() &&
            this.grossChild == other.getGrossChild() &&
            this.dutyPercent == other.getDutyPercent() &&
            this.dutyAmount == other.getDutyAmount() &&
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate()))) &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey()))) &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            this.total == other.getTotal() &&
            this.grossTotal == other.getGrossTotal() &&
            ((this.netRateTotal==null && other.getNetRateTotal()==null) || 
             (this.netRateTotal!=null &&
              this.netRateTotal.equals(other.getNetRateTotal()))) &&
            this.tax == other.getTax() &&
            ((this.agencyPublic==null && other.getAgencyPublic()==null) || 
             (this.agencyPublic!=null &&
              this.agencyPublic.equals(other.getAgencyPublic()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy())));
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
        _hashCode += new Float(getChild()).hashCode();
        _hashCode += new Float(getGrossAdult()).hashCode();
        _hashCode += new Float(getGrossChild()).hashCode();
        _hashCode += new Float(getDutyPercent()).hashCode();
        _hashCode += new Float(getDutyAmount()).hashCode();
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        _hashCode += new Float(getTotal()).hashCode();
        _hashCode += new Float(getGrossTotal()).hashCode();
        if (getNetRateTotal() != null) {
            _hashCode += getNetRateTotal().hashCode();
        }
        _hashCode += new Float(getTax()).hashCode();
        if (getAgencyPublic() != null) {
            _hashCode += getAgencyPublic().hashCode();
        }
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(DailyRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DailyRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Adult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("child");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Child"));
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
        elemField.setFieldName("dutyPercent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DutyPercent"));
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
        elemField.setFieldName("date");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Date"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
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
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("total");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Total"));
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
        elemField.setFieldName("tax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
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
        elemField.setFieldName("cancellationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicy"));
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
