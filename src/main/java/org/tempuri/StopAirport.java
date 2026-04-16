/**
 * StopAirport.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class StopAirport  implements java.io.Serializable {
    private java.lang.String airport;

    private org.tempuri.AppointmentAirport arrival;

    private org.tempuri.AppointmentAirport departure;

    private int duration;

    private int elapsedTime;

    public StopAirport() {
    }

    public StopAirport(
           java.lang.String airport,
           org.tempuri.AppointmentAirport arrival,
           org.tempuri.AppointmentAirport departure,
           int duration,
           int elapsedTime) {
           this.airport = airport;
           this.arrival = arrival;
           this.departure = departure;
           this.duration = duration;
           this.elapsedTime = elapsedTime;
    }


    /**
     * Gets the airport value for this StopAirport.
     * 
     * @return airport
     */
    public java.lang.String getAirport() {
        return airport;
    }


    /**
     * Sets the airport value for this StopAirport.
     * 
     * @param airport
     */
    public void setAirport(java.lang.String airport) {
        this.airport = airport;
    }


    /**
     * Gets the arrival value for this StopAirport.
     * 
     * @return arrival
     */
    public org.tempuri.AppointmentAirport getArrival() {
        return arrival;
    }


    /**
     * Sets the arrival value for this StopAirport.
     * 
     * @param arrival
     */
    public void setArrival(org.tempuri.AppointmentAirport arrival) {
        this.arrival = arrival;
    }


    /**
     * Gets the departure value for this StopAirport.
     * 
     * @return departure
     */
    public org.tempuri.AppointmentAirport getDeparture() {
        return departure;
    }


    /**
     * Sets the departure value for this StopAirport.
     * 
     * @param departure
     */
    public void setDeparture(org.tempuri.AppointmentAirport departure) {
        this.departure = departure;
    }


    /**
     * Gets the duration value for this StopAirport.
     * 
     * @return duration
     */
    public int getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this StopAirport.
     * 
     * @param duration
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }


    /**
     * Gets the elapsedTime value for this StopAirport.
     * 
     * @return elapsedTime
     */
    public int getElapsedTime() {
        return elapsedTime;
    }


    /**
     * Sets the elapsedTime value for this StopAirport.
     * 
     * @param elapsedTime
     */
    public void setElapsedTime(int elapsedTime) {
        this.elapsedTime = elapsedTime;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof StopAirport)) return false;
        StopAirport other = (StopAirport) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.airport==null && other.getAirport()==null) || 
             (this.airport!=null &&
              this.airport.equals(other.getAirport()))) &&
            ((this.arrival==null && other.getArrival()==null) || 
             (this.arrival!=null &&
              this.arrival.equals(other.getArrival()))) &&
            ((this.departure==null && other.getDeparture()==null) || 
             (this.departure!=null &&
              this.departure.equals(other.getDeparture()))) &&
            this.duration == other.getDuration() &&
            this.elapsedTime == other.getElapsedTime();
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
        if (getAirport() != null) {
            _hashCode += getAirport().hashCode();
        }
        if (getArrival() != null) {
            _hashCode += getArrival().hashCode();
        }
        if (getDeparture() != null) {
            _hashCode += getDeparture().hashCode();
        }
        _hashCode += getDuration();
        _hashCode += getElapsedTime();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(StopAirport.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "StopAirport"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airport");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airport"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("arrival");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Arrival"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AppointmentAirport"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departure");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Departure"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AppointmentAirport"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duration");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duration"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("elapsedTime");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ElapsedTime"));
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
