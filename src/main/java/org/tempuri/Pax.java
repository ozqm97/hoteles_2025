/**
 * Pax.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Pax  implements java.io.Serializable {
    private int adults;

    private int children;

    private int[] childrenAges;

    private java.lang.String id;

    private int infant;

    private int senior;

    public Pax() {
    }

    public Pax(
           int adults,
           int children,
           int[] childrenAges,
           java.lang.String id,
           int infant,
           int senior) {
           this.adults = adults;
           this.children = children;
           this.childrenAges = childrenAges;
           this.id = id;
           this.infant = infant;
           this.senior = senior;
    }


    /**
     * Gets the adults value for this Pax.
     * 
     * @return adults
     */
    public int getAdults() {
        return adults;
    }


    /**
     * Sets the adults value for this Pax.
     * 
     * @param adults
     */
    public void setAdults(int adults) {
        this.adults = adults;
    }


    /**
     * Gets the children value for this Pax.
     * 
     * @return children
     */
    public int getChildren() {
        return children;
    }


    /**
     * Sets the children value for this Pax.
     * 
     * @param children
     */
    public void setChildren(int children) {
        this.children = children;
    }


    /**
     * Gets the childrenAges value for this Pax.
     * 
     * @return childrenAges
     */
    public int[] getChildrenAges() {
        return childrenAges;
    }


    /**
     * Sets the childrenAges value for this Pax.
     * 
     * @param childrenAges
     */
    public void setChildrenAges(int[] childrenAges) {
        this.childrenAges = childrenAges;
    }


    /**
     * Gets the id value for this Pax.
     * 
     * @return id
     */
    public java.lang.String getId() {
        return id;
    }


    /**
     * Sets the id value for this Pax.
     * 
     * @param id
     */
    public void setId(java.lang.String id) {
        this.id = id;
    }


    /**
     * Gets the infant value for this Pax.
     * 
     * @return infant
     */
    public int getInfant() {
        return infant;
    }


    /**
     * Sets the infant value for this Pax.
     * 
     * @param infant
     */
    public void setInfant(int infant) {
        this.infant = infant;
    }


    /**
     * Gets the senior value for this Pax.
     * 
     * @return senior
     */
    public int getSenior() {
        return senior;
    }


    /**
     * Sets the senior value for this Pax.
     * 
     * @param senior
     */
    public void setSenior(int senior) {
        this.senior = senior;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Pax)) return false;
        Pax other = (Pax) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.adults == other.getAdults() &&
            this.children == other.getChildren() &&
            ((this.childrenAges==null && other.getChildrenAges()==null) || 
             (this.childrenAges!=null &&
              java.util.Arrays.equals(this.childrenAges, other.getChildrenAges()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            this.infant == other.getInfant() &&
            this.senior == other.getSenior();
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
        _hashCode += getAdults();
        _hashCode += getChildren();
        if (getChildrenAges() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChildrenAges());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChildrenAges(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        _hashCode += getInfant();
        _hashCode += getSenior();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Pax.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Pax"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adults");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Adults"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("children");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Children"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenAges");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildrenAges"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("", "Age"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("infant");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Infant"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("senior");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Senior"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
