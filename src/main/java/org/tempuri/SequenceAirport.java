/**
 * SequenceAirport.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class SequenceAirport  implements java.io.Serializable {
    private java.lang.String[] arrivals;

    private java.lang.String[] departures;

    private int sequence;

    public SequenceAirport() {
    }

    public SequenceAirport(
           java.lang.String[] arrivals,
           java.lang.String[] departures,
           int sequence) {
           this.arrivals = arrivals;
           this.departures = departures;
           this.sequence = sequence;
    }


    /**
     * Gets the arrivals value for this SequenceAirport.
     * 
     * @return arrivals
     */
    public java.lang.String[] getArrivals() {
        return arrivals;
    }


    /**
     * Sets the arrivals value for this SequenceAirport.
     * 
     * @param arrivals
     */
    public void setArrivals(java.lang.String[] arrivals) {
        this.arrivals = arrivals;
    }

    public java.lang.String getArrivals(int i) {
        return this.arrivals[i];
    }

    public void setArrivals(int i, java.lang.String _value) {
        this.arrivals[i] = _value;
    }


    /**
     * Gets the departures value for this SequenceAirport.
     * 
     * @return departures
     */
    public java.lang.String[] getDepartures() {
        return departures;
    }


    /**
     * Sets the departures value for this SequenceAirport.
     * 
     * @param departures
     */
    public void setDepartures(java.lang.String[] departures) {
        this.departures = departures;
    }

    public java.lang.String getDepartures(int i) {
        return this.departures[i];
    }

    public void setDepartures(int i, java.lang.String _value) {
        this.departures[i] = _value;
    }


    /**
     * Gets the sequence value for this SequenceAirport.
     * 
     * @return sequence
     */
    public int getSequence() {
        return sequence;
    }


    /**
     * Sets the sequence value for this SequenceAirport.
     * 
     * @param sequence
     */
    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof SequenceAirport)) return false;
        SequenceAirport other = (SequenceAirport) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.arrivals==null && other.getArrivals()==null) || 
             (this.arrivals!=null &&
              java.util.Arrays.equals(this.arrivals, other.getArrivals()))) &&
            ((this.departures==null && other.getDepartures()==null) || 
             (this.departures!=null &&
              java.util.Arrays.equals(this.departures, other.getDepartures()))) &&
            this.sequence == other.getSequence();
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
        if (getArrivals() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getArrivals());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getArrivals(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDepartures() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDepartures());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDepartures(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getSequence();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(SequenceAirport.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceAirport"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("arrivals");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Arrivals"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departures");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Departures"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sequence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Sequence"));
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
