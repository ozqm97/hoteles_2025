/**
 * Flights.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Flights  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.Flight[] flight;

    public Flights() {
    }

    public Flights(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Flight[] flight) {
        super(
            id,
            name,
            description);
        this.flight = flight;
    }


    /**
     * Gets the flight value for this Flights.
     * 
     * @return flight
     */
    public org.tempuri.Flight[] getFlight() {
        return flight;
    }


    /**
     * Sets the flight value for this Flights.
     * 
     * @param flight
     */
    public void setFlight(org.tempuri.Flight[] flight) {
        this.flight = flight;
    }

    public org.tempuri.Flight getFlight(int i) {
        return this.flight[i];
    }

    public void setFlight(int i, org.tempuri.Flight _value) {
        this.flight[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Flights)) return false;
        Flights other = (Flights) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.flight==null && other.getFlight()==null) || 
             (this.flight!=null &&
              java.util.Arrays.equals(this.flight, other.getFlight())));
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
        if (getFlight() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFlight());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFlight(), i);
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
        new org.apache.axis.description.TypeDesc(Flights.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Flights"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flight");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Flight"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Flight"));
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
