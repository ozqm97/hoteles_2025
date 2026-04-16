/**
 * Branch.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Branch  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private org.tempuri.Address address;

    private java.lang.String productComppanyID;

    private org.tempuri.Zone zone;

    public Branch() {
    }

    public Branch(
           int id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Address address,
           java.lang.String productComppanyID,
           org.tempuri.Zone zone) {
        super(
            id,
            name,
            description);
        this.address = address;
        this.productComppanyID = productComppanyID;
        this.zone = zone;
    }


    /**
     * Gets the address value for this Branch.
     * 
     * @return address
     */
    public org.tempuri.Address getAddress() {
        return address;
    }


    /**
     * Sets the address value for this Branch.
     * 
     * @param address
     */
    public void setAddress(org.tempuri.Address address) {
        this.address = address;
    }


    /**
     * Gets the productComppanyID value for this Branch.
     * 
     * @return productComppanyID
     */
    public java.lang.String getProductComppanyID() {
        return productComppanyID;
    }


    /**
     * Sets the productComppanyID value for this Branch.
     * 
     * @param productComppanyID
     */
    public void setProductComppanyID(java.lang.String productComppanyID) {
        this.productComppanyID = productComppanyID;
    }


    /**
     * Gets the zone value for this Branch.
     * 
     * @return zone
     */
    public org.tempuri.Zone getZone() {
        return zone;
    }


    /**
     * Sets the zone value for this Branch.
     * 
     * @param zone
     */
    public void setZone(org.tempuri.Zone zone) {
        this.zone = zone;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Branch)) return false;
        Branch other = (Branch) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.productComppanyID==null && other.getProductComppanyID()==null) || 
             (this.productComppanyID!=null &&
              this.productComppanyID.equals(other.getProductComppanyID()))) &&
            ((this.zone==null && other.getZone()==null) || 
             (this.zone!=null &&
              this.zone.equals(other.getZone())));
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
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getProductComppanyID() != null) {
            _hashCode += getProductComppanyID().hashCode();
        }
        if (getZone() != null) {
            _hashCode += getZone().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Branch.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Branch"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productComppanyID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ProductComppanyID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zone");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Zone"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Zone"));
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
