/**
 * RateDistance.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class RateDistance  implements java.io.Serializable {
    private int distance;

    private org.tempuri.DistanceUnit distanceUnit;

    private boolean unlimited;

    public RateDistance() {
    }

    public RateDistance(
           int distance,
           org.tempuri.DistanceUnit distanceUnit,
           boolean unlimited) {
           this.distance = distance;
           this.distanceUnit = distanceUnit;
           this.unlimited = unlimited;
    }


    /**
     * Gets the distance value for this RateDistance.
     * 
     * @return distance
     */
    public int getDistance() {
        return distance;
    }


    /**
     * Sets the distance value for this RateDistance.
     * 
     * @param distance
     */
    public void setDistance(int distance) {
        this.distance = distance;
    }


    /**
     * Gets the distanceUnit value for this RateDistance.
     * 
     * @return distanceUnit
     */
    public org.tempuri.DistanceUnit getDistanceUnit() {
        return distanceUnit;
    }


    /**
     * Sets the distanceUnit value for this RateDistance.
     * 
     * @param distanceUnit
     */
    public void setDistanceUnit(org.tempuri.DistanceUnit distanceUnit) {
        this.distanceUnit = distanceUnit;
    }


    /**
     * Gets the unlimited value for this RateDistance.
     * 
     * @return unlimited
     */
    public boolean isUnlimited() {
        return unlimited;
    }


    /**
     * Sets the unlimited value for this RateDistance.
     * 
     * @param unlimited
     */
    public void setUnlimited(boolean unlimited) {
        this.unlimited = unlimited;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RateDistance)) return false;
        RateDistance other = (RateDistance) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.distance == other.getDistance() &&
            ((this.distanceUnit==null && other.getDistanceUnit()==null) || 
             (this.distanceUnit!=null &&
              this.distanceUnit.equals(other.getDistanceUnit()))) &&
            this.unlimited == other.isUnlimited();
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
        _hashCode += getDistance();
        if (getDistanceUnit() != null) {
            _hashCode += getDistanceUnit().hashCode();
        }
        _hashCode += (isUnlimited() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RateDistance.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateDistance"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("distance");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Distance"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("distanceUnit");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DistanceUnit"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DistanceUnit"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("unlimited");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Unlimited"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
