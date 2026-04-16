/**
 * Affiliate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Affiliate  extends org.tempuri.BaseCommonClass  implements java.io.Serializable {
    private org.tempuri.Company company;

    private org.tempuri.BaseCatalogClass group;

    public Affiliate() {
    }

    public Affiliate(
           java.lang.String description,
           java.lang.String id,
           java.lang.String name,
           org.tempuri.Company company,
           org.tempuri.BaseCatalogClass group) {
        super(
            description,
            id,
            name);
        this.company = company;
        this.group = group;
    }


    /**
     * Gets the company value for this Affiliate.
     * 
     * @return company
     */
    public org.tempuri.Company getCompany() {
        return company;
    }


    /**
     * Sets the company value for this Affiliate.
     * 
     * @param company
     */
    public void setCompany(org.tempuri.Company company) {
        this.company = company;
    }


    /**
     * Gets the group value for this Affiliate.
     * 
     * @return group
     */
    public org.tempuri.BaseCatalogClass getGroup() {
        return group;
    }


    /**
     * Sets the group value for this Affiliate.
     * 
     * @param group
     */
    public void setGroup(org.tempuri.BaseCatalogClass group) {
        this.group = group;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Affiliate)) return false;
        Affiliate other = (Affiliate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.company==null && other.getCompany()==null) || 
             (this.company!=null &&
              this.company.equals(other.getCompany()))) &&
            ((this.group==null && other.getGroup()==null) || 
             (this.group!=null &&
              this.group.equals(other.getGroup())));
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
        if (getCompany() != null) {
            _hashCode += getCompany().hashCode();
        }
        if (getGroup() != null) {
            _hashCode += getGroup().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Affiliate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Affiliate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("company");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Company"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Company"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("group");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Group"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseCatalogClass"));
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
