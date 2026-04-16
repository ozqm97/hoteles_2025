/**
 * Operators.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Operators  extends org.tempuri.Operator  implements java.io.Serializable {
    private org.tempuri.Gallery gallery;

    private org.tempuri.Shuttle[] shuttles;

    public Operators() {
    }

    public Operators(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Image image,
           java.lang.String path,
           org.tempuri.CancellationPolicy cancellationPolicy,
           org.tempuri.Gallery gallery,
           org.tempuri.Shuttle[] shuttles) {
        super(
            id,
            name,
            description,
            image,
            path,
            cancellationPolicy);
        this.gallery = gallery;
        this.shuttles = shuttles;
    }


    /**
     * Gets the gallery value for this Operators.
     * 
     * @return gallery
     */
    public org.tempuri.Gallery getGallery() {
        return gallery;
    }


    /**
     * Sets the gallery value for this Operators.
     * 
     * @param gallery
     */
    public void setGallery(org.tempuri.Gallery gallery) {
        this.gallery = gallery;
    }


    /**
     * Gets the shuttles value for this Operators.
     * 
     * @return shuttles
     */
    public org.tempuri.Shuttle[] getShuttles() {
        return shuttles;
    }


    /**
     * Sets the shuttles value for this Operators.
     * 
     * @param shuttles
     */
    public void setShuttles(org.tempuri.Shuttle[] shuttles) {
        this.shuttles = shuttles;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Operators)) return false;
        Operators other = (Operators) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.gallery==null && other.getGallery()==null) || 
             (this.gallery!=null &&
              this.gallery.equals(other.getGallery()))) &&
            ((this.shuttles==null && other.getShuttles()==null) || 
             (this.shuttles!=null &&
              java.util.Arrays.equals(this.shuttles, other.getShuttles())));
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
        if (getGallery() != null) {
            _hashCode += getGallery().hashCode();
        }
        if (getShuttles() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getShuttles());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getShuttles(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Operators.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Operators"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("gallery");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Gallery"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Gallery"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shuttles");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Shuttles"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Shuttle"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Shuttle"));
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
