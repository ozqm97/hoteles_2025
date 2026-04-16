/**
 * LegalPerson.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class LegalPerson  implements java.io.Serializable {
    private org.tempuri.Document document;

    private org.tempuri.BaseCatalogClassInt taxCondition;

    private java.lang.String businessName;  // attribute

    public LegalPerson() {
    }

    public LegalPerson(
           org.tempuri.Document document,
           org.tempuri.BaseCatalogClassInt taxCondition,
           java.lang.String businessName) {
           this.document = document;
           this.taxCondition = taxCondition;
           this.businessName = businessName;
    }


    /**
     * Gets the document value for this LegalPerson.
     * 
     * @return document
     */
    public org.tempuri.Document getDocument() {
        return document;
    }


    /**
     * Sets the document value for this LegalPerson.
     * 
     * @param document
     */
    public void setDocument(org.tempuri.Document document) {
        this.document = document;
    }


    /**
     * Gets the taxCondition value for this LegalPerson.
     * 
     * @return taxCondition
     */
    public org.tempuri.BaseCatalogClassInt getTaxCondition() {
        return taxCondition;
    }


    /**
     * Sets the taxCondition value for this LegalPerson.
     * 
     * @param taxCondition
     */
    public void setTaxCondition(org.tempuri.BaseCatalogClassInt taxCondition) {
        this.taxCondition = taxCondition;
    }


    /**
     * Gets the businessName value for this LegalPerson.
     * 
     * @return businessName
     */
    public java.lang.String getBusinessName() {
        return businessName;
    }


    /**
     * Sets the businessName value for this LegalPerson.
     * 
     * @param businessName
     */
    public void setBusinessName(java.lang.String businessName) {
        this.businessName = businessName;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof LegalPerson)) return false;
        LegalPerson other = (LegalPerson) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.document==null && other.getDocument()==null) || 
             (this.document!=null &&
              this.document.equals(other.getDocument()))) &&
            ((this.taxCondition==null && other.getTaxCondition()==null) || 
             (this.taxCondition!=null &&
              this.taxCondition.equals(other.getTaxCondition()))) &&
            ((this.businessName==null && other.getBusinessName()==null) || 
             (this.businessName!=null &&
              this.businessName.equals(other.getBusinessName())));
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
        if (getDocument() != null) {
            _hashCode += getDocument().hashCode();
        }
        if (getTaxCondition() != null) {
            _hashCode += getTaxCondition().hashCode();
        }
        if (getBusinessName() != null) {
            _hashCode += getBusinessName().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(LegalPerson.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "LegalPerson"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("businessName");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BusinessName"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("document");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Document"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Document"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxCondition");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxCondition"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseCatalogClassInt"));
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
