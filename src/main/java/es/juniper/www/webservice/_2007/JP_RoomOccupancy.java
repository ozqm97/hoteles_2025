/**
 * JP_RoomOccupancy.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RoomOccupancy  implements java.io.Serializable {
    private int occupancy;  // attribute

    private int maxOccupancy;  // attribute

    private int minOccupancy;  // attribute

    private int adults;  // attribute

    private int maxAdults;  // attribute

    private int minAdults;  // attribute

    private int children;  // attribute

    private int maxChildren;  // attribute

    private int minChildren;  // attribute

    public JP_RoomOccupancy() {
    }

    public JP_RoomOccupancy(
           int occupancy,
           int maxOccupancy,
           int minOccupancy,
           int adults,
           int maxAdults,
           int minAdults,
           int children,
           int maxChildren,
           int minChildren) {
           this.occupancy = occupancy;
           this.maxOccupancy = maxOccupancy;
           this.minOccupancy = minOccupancy;
           this.adults = adults;
           this.maxAdults = maxAdults;
           this.minAdults = minAdults;
           this.children = children;
           this.maxChildren = maxChildren;
           this.minChildren = minChildren;
    }


    /**
     * Gets the occupancy value for this JP_RoomOccupancy.
     * 
     * @return occupancy
     */
    public int getOccupancy() {
        return occupancy;
    }


    /**
     * Sets the occupancy value for this JP_RoomOccupancy.
     * 
     * @param occupancy
     */
    public void setOccupancy(int occupancy) {
        this.occupancy = occupancy;
    }


    /**
     * Gets the maxOccupancy value for this JP_RoomOccupancy.
     * 
     * @return maxOccupancy
     */
    public int getMaxOccupancy() {
        return maxOccupancy;
    }


    /**
     * Sets the maxOccupancy value for this JP_RoomOccupancy.
     * 
     * @param maxOccupancy
     */
    public void setMaxOccupancy(int maxOccupancy) {
        this.maxOccupancy = maxOccupancy;
    }


    /**
     * Gets the minOccupancy value for this JP_RoomOccupancy.
     * 
     * @return minOccupancy
     */
    public int getMinOccupancy() {
        return minOccupancy;
    }


    /**
     * Sets the minOccupancy value for this JP_RoomOccupancy.
     * 
     * @param minOccupancy
     */
    public void setMinOccupancy(int minOccupancy) {
        this.minOccupancy = minOccupancy;
    }


    /**
     * Gets the adults value for this JP_RoomOccupancy.
     * 
     * @return adults
     */
    public int getAdults() {
        return adults;
    }


    /**
     * Sets the adults value for this JP_RoomOccupancy.
     * 
     * @param adults
     */
    public void setAdults(int adults) {
        this.adults = adults;
    }


    /**
     * Gets the maxAdults value for this JP_RoomOccupancy.
     * 
     * @return maxAdults
     */
    public int getMaxAdults() {
        return maxAdults;
    }


    /**
     * Sets the maxAdults value for this JP_RoomOccupancy.
     * 
     * @param maxAdults
     */
    public void setMaxAdults(int maxAdults) {
        this.maxAdults = maxAdults;
    }


    /**
     * Gets the minAdults value for this JP_RoomOccupancy.
     * 
     * @return minAdults
     */
    public int getMinAdults() {
        return minAdults;
    }


    /**
     * Sets the minAdults value for this JP_RoomOccupancy.
     * 
     * @param minAdults
     */
    public void setMinAdults(int minAdults) {
        this.minAdults = minAdults;
    }


    /**
     * Gets the children value for this JP_RoomOccupancy.
     * 
     * @return children
     */
    public int getChildren() {
        return children;
    }


    /**
     * Sets the children value for this JP_RoomOccupancy.
     * 
     * @param children
     */
    public void setChildren(int children) {
        this.children = children;
    }


    /**
     * Gets the maxChildren value for this JP_RoomOccupancy.
     * 
     * @return maxChildren
     */
    public int getMaxChildren() {
        return maxChildren;
    }


    /**
     * Sets the maxChildren value for this JP_RoomOccupancy.
     * 
     * @param maxChildren
     */
    public void setMaxChildren(int maxChildren) {
        this.maxChildren = maxChildren;
    }


    /**
     * Gets the minChildren value for this JP_RoomOccupancy.
     * 
     * @return minChildren
     */
    public int getMinChildren() {
        return minChildren;
    }


    /**
     * Sets the minChildren value for this JP_RoomOccupancy.
     * 
     * @param minChildren
     */
    public void setMinChildren(int minChildren) {
        this.minChildren = minChildren;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RoomOccupancy)) return false;
        JP_RoomOccupancy other = (JP_RoomOccupancy) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.occupancy == other.getOccupancy() &&
            this.maxOccupancy == other.getMaxOccupancy() &&
            this.minOccupancy == other.getMinOccupancy() &&
            this.adults == other.getAdults() &&
            this.maxAdults == other.getMaxAdults() &&
            this.minAdults == other.getMinAdults() &&
            this.children == other.getChildren() &&
            this.maxChildren == other.getMaxChildren() &&
            this.minChildren == other.getMinChildren();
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
        _hashCode += getOccupancy();
        _hashCode += getMaxOccupancy();
        _hashCode += getMinOccupancy();
        _hashCode += getAdults();
        _hashCode += getMaxAdults();
        _hashCode += getMinAdults();
        _hashCode += getChildren();
        _hashCode += getMaxChildren();
        _hashCode += getMinChildren();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RoomOccupancy.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomOccupancy"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("occupancy");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Occupancy"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxOccupancy");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxOccupancy"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minOccupancy");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinOccupancy"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("adults");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Adults"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxAdults");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxAdults"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minAdults");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinAdults"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("children");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Children"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxChildren");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxChildren"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minChildren");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinChildren"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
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
