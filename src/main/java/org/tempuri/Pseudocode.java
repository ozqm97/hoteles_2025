/**
 * Pseudocode.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Pseudocode  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.Country country;

    private java.lang.String cpaid;

    private org.tempuri.Currency currency;

    public Pseudocode() {
    }

    public Pseudocode(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Country country,
           java.lang.String cpaid,
           org.tempuri.Currency currency) {
        super(
            id,
            name,
            description);
        this.country = country;
        this.cpaid = cpaid;
        this.currency = currency;
    }


    /**
     * Gets the country value for this Pseudocode.
     * 
     * @return country
     */
    public org.tempuri.Country getCountry() {
        return country;
    }


    /**
     * Sets the country value for this Pseudocode.
     * 
     * @param country
     */
    public void setCountry(org.tempuri.Country country) {
        this.country = country;
    }


    /**
     * Gets the cpaid value for this Pseudocode.
     * 
     * @return cpaid
     */
    public java.lang.String getCpaid() {
        return cpaid;
    }


    /**
     * Sets the cpaid value for this Pseudocode.
     * 
     * @param cpaid
     */
    public void setCpaid(java.lang.String cpaid) {
        this.cpaid = cpaid;
    }


    /**
     * Gets the currency value for this Pseudocode.
     * 
     * @return currency
     */
    public org.tempuri.Currency getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this Pseudocode.
     * 
     * @param currency
     */
    public void setCurrency(org.tempuri.Currency currency) {
        this.currency = currency;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Pseudocode)) return false;
        Pseudocode other = (Pseudocode) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.country==null && other.getCountry()==null) || 
             (this.country!=null &&
              this.country.equals(other.getCountry()))) &&
            ((this.cpaid==null && other.getCpaid()==null) || 
             (this.cpaid!=null &&
              this.cpaid.equals(other.getCpaid()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency())));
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
        if (getCountry() != null) {
            _hashCode += getCountry().hashCode();
        }
        if (getCpaid() != null) {
            _hashCode += getCpaid().hashCode();
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Pseudocode.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Pseudocode"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cpaid");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cpaid"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("currency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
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
