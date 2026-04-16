/**
 * Billing.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Billing  implements java.io.Serializable {
    private org.tempuri.Address address;

    private org.tempuri.LegalPerson legalPerson;

    private org.tempuri.NaturalPerson naturalPerson;

    public Billing() {
    }

    public Billing(
           org.tempuri.Address address,
           org.tempuri.LegalPerson legalPerson,
           org.tempuri.NaturalPerson naturalPerson) {
           this.address = address;
           this.legalPerson = legalPerson;
           this.naturalPerson = naturalPerson;
    }


    /**
     * Gets the address value for this Billing.
     * 
     * @return address
     */
    public org.tempuri.Address getAddress() {
        return address;
    }


    /**
     * Sets the address value for this Billing.
     * 
     * @param address
     */
    public void setAddress(org.tempuri.Address address) {
        this.address = address;
    }


    /**
     * Gets the legalPerson value for this Billing.
     * 
     * @return legalPerson
     */
    public org.tempuri.LegalPerson getLegalPerson() {
        return legalPerson;
    }


    /**
     * Sets the legalPerson value for this Billing.
     * 
     * @param legalPerson
     */
    public void setLegalPerson(org.tempuri.LegalPerson legalPerson) {
        this.legalPerson = legalPerson;
    }


    /**
     * Gets the naturalPerson value for this Billing.
     * 
     * @return naturalPerson
     */
    public org.tempuri.NaturalPerson getNaturalPerson() {
        return naturalPerson;
    }


    /**
     * Sets the naturalPerson value for this Billing.
     * 
     * @param naturalPerson
     */
    public void setNaturalPerson(org.tempuri.NaturalPerson naturalPerson) {
        this.naturalPerson = naturalPerson;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Billing)) return false;
        Billing other = (Billing) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.legalPerson==null && other.getLegalPerson()==null) || 
             (this.legalPerson!=null &&
              this.legalPerson.equals(other.getLegalPerson()))) &&
            ((this.naturalPerson==null && other.getNaturalPerson()==null) || 
             (this.naturalPerson!=null &&
              this.naturalPerson.equals(other.getNaturalPerson())));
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
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getLegalPerson() != null) {
            _hashCode += getLegalPerson().hashCode();
        }
        if (getNaturalPerson() != null) {
            _hashCode += getNaturalPerson().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Billing.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Billing"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("legalPerson");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "LegalPerson"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "LegalPerson"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("naturalPerson");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "NaturalPerson"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "NaturalPerson"));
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
