/**
 * Gallery.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Gallery  implements java.io.Serializable {
    private java.lang.String facadePath;

    private org.tempuri.Image[] images;

    public Gallery() {
    }

    public Gallery(
           java.lang.String facadePath,
           org.tempuri.Image[] images) {
           this.facadePath = facadePath;
           this.images = images;
    }


    /**
     * Gets the facadePath value for this Gallery.
     * 
     * @return facadePath
     */
    public java.lang.String getFacadePath() {
        return facadePath;
    }


    /**
     * Sets the facadePath value for this Gallery.
     * 
     * @param facadePath
     */
    public void setFacadePath(java.lang.String facadePath) {
        this.facadePath = facadePath;
    }


    /**
     * Gets the images value for this Gallery.
     * 
     * @return images
     */
    public org.tempuri.Image[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this Gallery.
     * 
     * @param images
     */
    public void setImages(org.tempuri.Image[] images) {
        this.images = images;
    }

    public org.tempuri.Image getImages(int i) {
        return this.images[i];
    }

    public void setImages(int i, org.tempuri.Image _value) {
        this.images[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Gallery)) return false;
        Gallery other = (Gallery) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.facadePath==null && other.getFacadePath()==null) || 
             (this.facadePath!=null &&
              this.facadePath.equals(other.getFacadePath()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages())));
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
        if (getFacadePath() != null) {
            _hashCode += getFacadePath().hashCode();
        }
        if (getImages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImages(), i);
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
        new org.apache.axis.description.TypeDesc(Gallery.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Gallery"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("facadePath");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "FacadePath"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
