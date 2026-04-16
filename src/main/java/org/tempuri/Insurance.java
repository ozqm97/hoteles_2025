/**
 * Insurance.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Insurance  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private java.lang.String type;

    private java.lang.String URL;

    private float grossTotal;

    private java.lang.String rateKey;

    private float total;

    private float taxAmount;

    private float taxPercent;

    public Insurance() {
    }

    public Insurance(
           int id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String type,
           java.lang.String URL,
           float grossTotal,
           java.lang.String rateKey,
           float total,
           float taxAmount,
           float taxPercent) {
        super(
            id,
            name,
            description);
        this.type = type;
        this.URL = URL;
        this.grossTotal = grossTotal;
        this.rateKey = rateKey;
        this.total = total;
        this.taxAmount = taxAmount;
        this.taxPercent = taxPercent;
    }


    /**
     * Gets the type value for this Insurance.
     * 
     * @return type
     */
    public java.lang.String getType() {
        return type;
    }


    /**
     * Sets the type value for this Insurance.
     * 
     * @param type
     */
    public void setType(java.lang.String type) {
        this.type = type;
    }


    /**
     * Gets the URL value for this Insurance.
     * 
     * @return URL
     */
    public java.lang.String getURL() {
        return URL;
    }


    /**
     * Sets the URL value for this Insurance.
     * 
     * @param URL
     */
    public void setURL(java.lang.String URL) {
        this.URL = URL;
    }


    /**
     * Gets the grossTotal value for this Insurance.
     * 
     * @return grossTotal
     */
    public float getGrossTotal() {
        return grossTotal;
    }


    /**
     * Sets the grossTotal value for this Insurance.
     * 
     * @param grossTotal
     */
    public void setGrossTotal(float grossTotal) {
        this.grossTotal = grossTotal;
    }


    /**
     * Gets the rateKey value for this Insurance.
     * 
     * @return rateKey
     */
    public java.lang.String getRateKey() {
        return rateKey;
    }


    /**
     * Sets the rateKey value for this Insurance.
     * 
     * @param rateKey
     */
    public void setRateKey(java.lang.String rateKey) {
        this.rateKey = rateKey;
    }


    /**
     * Gets the total value for this Insurance.
     * 
     * @return total
     */
    public float getTotal() {
        return total;
    }


    /**
     * Sets the total value for this Insurance.
     * 
     * @param total
     */
    public void setTotal(float total) {
        this.total = total;
    }


    /**
     * Gets the taxAmount value for this Insurance.
     * 
     * @return taxAmount
     */
    public float getTaxAmount() {
        return taxAmount;
    }


    /**
     * Sets the taxAmount value for this Insurance.
     * 
     * @param taxAmount
     */
    public void setTaxAmount(float taxAmount) {
        this.taxAmount = taxAmount;
    }


    /**
     * Gets the taxPercent value for this Insurance.
     * 
     * @return taxPercent
     */
    public float getTaxPercent() {
        return taxPercent;
    }


    /**
     * Sets the taxPercent value for this Insurance.
     * 
     * @param taxPercent
     */
    public void setTaxPercent(float taxPercent) {
        this.taxPercent = taxPercent;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Insurance)) return false;
        Insurance other = (Insurance) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.URL==null && other.getURL()==null) || 
             (this.URL!=null &&
              this.URL.equals(other.getURL()))) &&
            this.grossTotal == other.getGrossTotal() &&
            ((this.rateKey==null && other.getRateKey()==null) || 
             (this.rateKey!=null &&
              this.rateKey.equals(other.getRateKey()))) &&
            this.total == other.getTotal() &&
            this.taxAmount == other.getTaxAmount() &&
            this.taxPercent == other.getTaxPercent();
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
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getURL() != null) {
            _hashCode += getURL().hashCode();
        }
        _hashCode += new Float(getGrossTotal()).hashCode();
        if (getRateKey() != null) {
            _hashCode += getRateKey().hashCode();
        }
        _hashCode += new Float(getTotal()).hashCode();
        _hashCode += new Float(getTaxAmount()).hashCode();
        _hashCode += new Float(getTaxPercent()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Insurance.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Insurance"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("type");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Type"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("URL");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "URL"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossTotal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossTotal"));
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
        elemField.setFieldName("total");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Total"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxAmount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxAmount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxPercent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxPercent"));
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
