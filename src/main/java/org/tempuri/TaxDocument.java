/**
 * TaxDocument.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class TaxDocument  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private java.lang.String country;

    private org.tempuri.IdentificationDocumentType identificationDocumentType;

    public TaxDocument() {
    }

    public TaxDocument(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String country,
           org.tempuri.IdentificationDocumentType identificationDocumentType) {
        super(
            id,
            name,
            description);
        this.country = country;
        this.identificationDocumentType = identificationDocumentType;
    }


    /**
     * Gets the country value for this TaxDocument.
     * 
     * @return country
     */
    public java.lang.String getCountry() {
        return country;
    }


    /**
     * Sets the country value for this TaxDocument.
     * 
     * @param country
     */
    public void setCountry(java.lang.String country) {
        this.country = country;
    }


    /**
     * Gets the identificationDocumentType value for this TaxDocument.
     * 
     * @return identificationDocumentType
     */
    public org.tempuri.IdentificationDocumentType getIdentificationDocumentType() {
        return identificationDocumentType;
    }


    /**
     * Sets the identificationDocumentType value for this TaxDocument.
     * 
     * @param identificationDocumentType
     */
    public void setIdentificationDocumentType(org.tempuri.IdentificationDocumentType identificationDocumentType) {
        this.identificationDocumentType = identificationDocumentType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TaxDocument)) return false;
        TaxDocument other = (TaxDocument) obj;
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
            ((this.identificationDocumentType==null && other.getIdentificationDocumentType()==null) || 
             (this.identificationDocumentType!=null &&
              this.identificationDocumentType.equals(other.getIdentificationDocumentType())));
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
        if (getIdentificationDocumentType() != null) {
            _hashCode += getIdentificationDocumentType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TaxDocument.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxDocument"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("identificationDocumentType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "IdentificationDocumentType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "IdentificationDocumentType"));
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
