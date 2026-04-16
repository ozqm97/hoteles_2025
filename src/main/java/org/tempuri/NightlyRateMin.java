/**
 * NightlyRateMin.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class NightlyRateMin  implements java.io.Serializable {
    private java.lang.String available;

    private java.util.Calendar date;

    private float grossNormal;

    private float grossTotal;

    private float normal;

    private int promoId;

    private float agencyPublic;

    private float netRate;

    private float total;

    public NightlyRateMin() {
    }

    public NightlyRateMin(
           java.lang.String available,
           java.util.Calendar date,
           float grossNormal,
           float grossTotal,
           float normal,
           int promoId,
           float agencyPublic,
           float netRate,
           float total) {
           this.available = available;
           this.date = date;
           this.grossNormal = grossNormal;
           this.grossTotal = grossTotal;
           this.normal = normal;
           this.promoId = promoId;
           this.agencyPublic = agencyPublic;
           this.netRate = netRate;
           this.total = total;
    }


    /**
     * Gets the available value for this NightlyRateMin.
     * 
     * @return available
     */
    public java.lang.String getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this NightlyRateMin.
     * 
     * @param available
     */
    public void setAvailable(java.lang.String available) {
        this.available = available;
    }


    /**
     * Gets the date value for this NightlyRateMin.
     * 
     * @return date
     */
    public java.util.Calendar getDate() {
        return date;
    }


    /**
     * Sets the date value for this NightlyRateMin.
     * 
     * @param date
     */
    public void setDate(java.util.Calendar date) {
        this.date = date;
    }


    /**
     * Gets the grossNormal value for this NightlyRateMin.
     * 
     * @return grossNormal
     */
    public float getGrossNormal() {
        return grossNormal;
    }


    /**
     * Sets the grossNormal value for this NightlyRateMin.
     * 
     * @param grossNormal
     */
    public void setGrossNormal(float grossNormal) {
        this.grossNormal = grossNormal;
    }


    /**
     * Gets the grossTotal value for this NightlyRateMin.
     * 
     * @return grossTotal
     */
    public float getGrossTotal() {
        return grossTotal;
    }


    /**
     * Sets the grossTotal value for this NightlyRateMin.
     * 
     * @param grossTotal
     */
    public void setGrossTotal(float grossTotal) {
        this.grossTotal = grossTotal;
    }


    /**
     * Gets the normal value for this NightlyRateMin.
     * 
     * @return normal
     */
    public float getNormal() {
        return normal;
    }


    /**
     * Sets the normal value for this NightlyRateMin.
     * 
     * @param normal
     */
    public void setNormal(float normal) {
        this.normal = normal;
    }


    /**
     * Gets the promoId value for this NightlyRateMin.
     * 
     * @return promoId
     */
    public int getPromoId() {
        return promoId;
    }


    /**
     * Sets the promoId value for this NightlyRateMin.
     * 
     * @param promoId
     */
    public void setPromoId(int promoId) {
        this.promoId = promoId;
    }


    /**
     * Gets the agencyPublic value for this NightlyRateMin.
     * 
     * @return agencyPublic
     */
    public float getAgencyPublic() {
        return agencyPublic;
    }


    /**
     * Sets the agencyPublic value for this NightlyRateMin.
     * 
     * @param agencyPublic
     */
    public void setAgencyPublic(float agencyPublic) {
        this.agencyPublic = agencyPublic;
    }


    /**
     * Gets the netRate value for this NightlyRateMin.
     * 
     * @return netRate
     */
    public float getNetRate() {
        return netRate;
    }


    /**
     * Sets the netRate value for this NightlyRateMin.
     * 
     * @param netRate
     */
    public void setNetRate(float netRate) {
        this.netRate = netRate;
    }


    /**
     * Gets the total value for this NightlyRateMin.
     * 
     * @return total
     */
    public float getTotal() {
        return total;
    }


    /**
     * Sets the total value for this NightlyRateMin.
     * 
     * @param total
     */
    public void setTotal(float total) {
        this.total = total;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof NightlyRateMin)) return false;
        NightlyRateMin other = (NightlyRateMin) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate()))) &&
            this.grossNormal == other.getGrossNormal() &&
            this.grossTotal == other.getGrossTotal() &&
            this.normal == other.getNormal() &&
            this.promoId == other.getPromoId() &&
            this.agencyPublic == other.getAgencyPublic() &&
            this.netRate == other.getNetRate() &&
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
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        _hashCode += new Float(getGrossNormal()).hashCode();
        _hashCode += new Float(getGrossTotal()).hashCode();
        _hashCode += new Float(getNormal()).hashCode();
        _hashCode += getPromoId();
        _hashCode += new Float(getAgencyPublic()).hashCode();
        _hashCode += new Float(getNetRate()).hashCode();
        _hashCode += new Float(getTotal()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(NightlyRateMin.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NightlyRateMin"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("date");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Date"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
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
        elemField.setFieldName("promoId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PromoId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyPublic");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyPublic"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("netRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NetRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
