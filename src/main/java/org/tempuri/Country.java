/**
 * Country.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Country  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private java.lang.String ICC;

    private java.lang.String ISO;

    private java.lang.String path;

    private java.lang.String subDivision;

    public Country() {
    }

    public Country(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String ICC,
           java.lang.String ISO,
           java.lang.String path,
           java.lang.String subDivision) {
        super(
            id,
            name,
            description);
        this.ICC = ICC;
        this.ISO = ISO;
        this.path = path;
        this.subDivision = subDivision;
    }


    /**
     * Gets the ICC value for this Country.
     * 
     * @return ICC
     */
    public java.lang.String getICC() {
        return ICC;
    }


    /**
     * Sets the ICC value for this Country.
     * 
     * @param ICC
     */
    public void setICC(java.lang.String ICC) {
        this.ICC = ICC;
    }


    /**
     * Gets the ISO value for this Country.
     * 
     * @return ISO
     */
    public java.lang.String getISO() {
        return ISO;
    }


    /**
     * Sets the ISO value for this Country.
     * 
     * @param ISO
     */
    public void setISO(java.lang.String ISO) {
        this.ISO = ISO;
    }


    /**
     * Gets the path value for this Country.
     * 
     * @return path
     */
    public java.lang.String getPath() {
        return path;
    }


    /**
     * Sets the path value for this Country.
     * 
     * @param path
     */
    public void setPath(java.lang.String path) {
        this.path = path;
    }


    /**
     * Gets the subDivision value for this Country.
     * 
     * @return subDivision
     */
    public java.lang.String getSubDivision() {
        return subDivision;
    }


    /**
     * Sets the subDivision value for this Country.
     * 
     * @param subDivision
     */
    public void setSubDivision(java.lang.String subDivision) {
        this.subDivision = subDivision;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Country)) return false;
        Country other = (Country) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.ICC==null && other.getICC()==null) || 
             (this.ICC!=null &&
              this.ICC.equals(other.getICC()))) &&
            ((this.ISO==null && other.getISO()==null) || 
             (this.ISO!=null &&
              this.ISO.equals(other.getISO()))) &&
            ((this.path==null && other.getPath()==null) || 
             (this.path!=null &&
              this.path.equals(other.getPath()))) &&
            ((this.subDivision==null && other.getSubDivision()==null) || 
             (this.subDivision!=null &&
              this.subDivision.equals(other.getSubDivision())));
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
        if (getICC() != null) {
            _hashCode += getICC().hashCode();
        }
        if (getISO() != null) {
            _hashCode += getISO().hashCode();
        }
        if (getPath() != null) {
            _hashCode += getPath().hashCode();
        }
        if (getSubDivision() != null) {
            _hashCode += getSubDivision().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Country.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Country"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ICC");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ICC"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ISO");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ISO"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("path");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Path"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("subDivision");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SubDivision"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
