/**
 * TopRateAirline.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class TopRateAirline  extends org.tempuri.Airline  implements java.io.Serializable {
    private float minRate;

    private org.tempuri.TopRate[] topRates;

    public TopRateAirline() {
    }

    public TopRateAirline(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           float minRate,
           org.tempuri.TopRate[] topRates) {
        super(
            id,
            name,
            description);
        this.minRate = minRate;
        this.topRates = topRates;
    }


    /**
     * Gets the minRate value for this TopRateAirline.
     * 
     * @return minRate
     */
    public float getMinRate() {
        return minRate;
    }


    /**
     * Sets the minRate value for this TopRateAirline.
     * 
     * @param minRate
     */
    public void setMinRate(float minRate) {
        this.minRate = minRate;
    }


    /**
     * Gets the topRates value for this TopRateAirline.
     * 
     * @return topRates
     */
    public org.tempuri.TopRate[] getTopRates() {
        return topRates;
    }


    /**
     * Sets the topRates value for this TopRateAirline.
     * 
     * @param topRates
     */
    public void setTopRates(org.tempuri.TopRate[] topRates) {
        this.topRates = topRates;
    }

    public org.tempuri.TopRate getTopRates(int i) {
        return this.topRates[i];
    }

    public void setTopRates(int i, org.tempuri.TopRate _value) {
        this.topRates[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TopRateAirline)) return false;
        TopRateAirline other = (TopRateAirline) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.minRate == other.getMinRate() &&
            ((this.topRates==null && other.getTopRates()==null) || 
             (this.topRates!=null &&
              java.util.Arrays.equals(this.topRates, other.getTopRates())));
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
        _hashCode += new Float(getMinRate()).hashCode();
        if (getTopRates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTopRates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTopRates(), i);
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
        new org.apache.axis.description.TypeDesc(TopRateAirline.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TopRateAirline"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("topRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TopRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TopRate"));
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
