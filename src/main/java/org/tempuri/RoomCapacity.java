/**
 * RoomCapacity.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class RoomCapacity  implements java.io.Serializable {
    private org.tempuri.Range childAge;

    private org.tempuri.Range juniorAge;

    private int adults;  // attribute

    private int children;  // attribute

    private int extras;  // attribute

    private int total;  // attribute

    public RoomCapacity() {
    }

    public RoomCapacity(
           org.tempuri.Range childAge,
           org.tempuri.Range juniorAge,
           int adults,
           int children,
           int extras,
           int total) {
           this.childAge = childAge;
           this.juniorAge = juniorAge;
           this.adults = adults;
           this.children = children;
           this.extras = extras;
           this.total = total;
    }


    /**
     * Gets the childAge value for this RoomCapacity.
     * 
     * @return childAge
     */
    public org.tempuri.Range getChildAge() {
        return childAge;
    }


    /**
     * Sets the childAge value for this RoomCapacity.
     * 
     * @param childAge
     */
    public void setChildAge(org.tempuri.Range childAge) {
        this.childAge = childAge;
    }


    /**
     * Gets the juniorAge value for this RoomCapacity.
     * 
     * @return juniorAge
     */
    public org.tempuri.Range getJuniorAge() {
        return juniorAge;
    }


    /**
     * Sets the juniorAge value for this RoomCapacity.
     * 
     * @param juniorAge
     */
    public void setJuniorAge(org.tempuri.Range juniorAge) {
        this.juniorAge = juniorAge;
    }


    /**
     * Gets the adults value for this RoomCapacity.
     * 
     * @return adults
     */
    public int getAdults() {
        return adults;
    }


    /**
     * Sets the adults value for this RoomCapacity.
     * 
     * @param adults
     */
    public void setAdults(int adults) {
        this.adults = adults;
    }


    /**
     * Gets the children value for this RoomCapacity.
     * 
     * @return children
     */
    public int getChildren() {
        return children;
    }


    /**
     * Sets the children value for this RoomCapacity.
     * 
     * @param children
     */
    public void setChildren(int children) {
        this.children = children;
    }


    /**
     * Gets the extras value for this RoomCapacity.
     * 
     * @return extras
     */
    public int getExtras() {
        return extras;
    }


    /**
     * Sets the extras value for this RoomCapacity.
     * 
     * @param extras
     */
    public void setExtras(int extras) {
        this.extras = extras;
    }


    /**
     * Gets the total value for this RoomCapacity.
     * 
     * @return total
     */
    public int getTotal() {
        return total;
    }


    /**
     * Sets the total value for this RoomCapacity.
     * 
     * @param total
     */
    public void setTotal(int total) {
        this.total = total;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RoomCapacity)) return false;
        RoomCapacity other = (RoomCapacity) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.childAge==null && other.getChildAge()==null) || 
             (this.childAge!=null &&
              this.childAge.equals(other.getChildAge()))) &&
            ((this.juniorAge==null && other.getJuniorAge()==null) || 
             (this.juniorAge!=null &&
              this.juniorAge.equals(other.getJuniorAge()))) &&
            this.adults == other.getAdults() &&
            this.children == other.getChildren() &&
            this.extras == other.getExtras() &&
            this.total == other.getTotal();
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
        if (getChildAge() != null) {
            _hashCode += getChildAge().hashCode();
        }
        if (getJuniorAge() != null) {
            _hashCode += getJuniorAge().hashCode();
        }
        _hashCode += getAdults();
        _hashCode += getChildren();
        _hashCode += getExtras();
        _hashCode += getTotal();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RoomCapacity.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RoomCapacity"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("adults");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Adults"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("children");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Children"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("extras");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Extras"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("total");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Total"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childAge");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildAge"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("juniorAge");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "JuniorAge"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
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
