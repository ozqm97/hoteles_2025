/**
 * Segment.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Segment  implements java.io.Serializable {
    private java.lang.String airlineId;

    private java.lang.String airplane;

    private org.tempuri.Appointment arrival;

    private org.tempuri.FlightCabins cabin;

    private java.lang.String _class;

    private org.tempuri.Appointment departure;

    private int duration;

    private int elapsedTime;

    private java.lang.String flightNumber;

    private org.tempuri.TaxList taxRate;

    private int totalSeats;

    private org.tempuri.StopAirport[] stopAirports;

    public Segment() {
    }

    public Segment(
           java.lang.String airlineId,
           java.lang.String airplane,
           org.tempuri.Appointment arrival,
           org.tempuri.FlightCabins cabin,
           java.lang.String _class,
           org.tempuri.Appointment departure,
           int duration,
           int elapsedTime,
           java.lang.String flightNumber,
           org.tempuri.TaxList taxRate,
           int totalSeats,
           org.tempuri.StopAirport[] stopAirports) {
           this.airlineId = airlineId;
           this.airplane = airplane;
           this.arrival = arrival;
           this.cabin = cabin;
           this._class = _class;
           this.departure = departure;
           this.duration = duration;
           this.elapsedTime = elapsedTime;
           this.flightNumber = flightNumber;
           this.taxRate = taxRate;
           this.totalSeats = totalSeats;
           this.stopAirports = stopAirports;
    }


    /**
     * Gets the airlineId value for this Segment.
     * 
     * @return airlineId
     */
    public java.lang.String getAirlineId() {
        return airlineId;
    }


    /**
     * Sets the airlineId value for this Segment.
     * 
     * @param airlineId
     */
    public void setAirlineId(java.lang.String airlineId) {
        this.airlineId = airlineId;
    }


    /**
     * Gets the airplane value for this Segment.
     * 
     * @return airplane
     */
    public java.lang.String getAirplane() {
        return airplane;
    }


    /**
     * Sets the airplane value for this Segment.
     * 
     * @param airplane
     */
    public void setAirplane(java.lang.String airplane) {
        this.airplane = airplane;
    }


    /**
     * Gets the arrival value for this Segment.
     * 
     * @return arrival
     */
    public org.tempuri.Appointment getArrival() {
        return arrival;
    }


    /**
     * Sets the arrival value for this Segment.
     * 
     * @param arrival
     */
    public void setArrival(org.tempuri.Appointment arrival) {
        this.arrival = arrival;
    }


    /**
     * Gets the cabin value for this Segment.
     * 
     * @return cabin
     */
    public org.tempuri.FlightCabins getCabin() {
        return cabin;
    }


    /**
     * Sets the cabin value for this Segment.
     * 
     * @param cabin
     */
    public void setCabin(org.tempuri.FlightCabins cabin) {
        this.cabin = cabin;
    }


    /**
     * Gets the _class value for this Segment.
     * 
     * @return _class
     */
    public java.lang.String get_class() {
        return _class;
    }


    /**
     * Sets the _class value for this Segment.
     * 
     * @param _class
     */
    public void set_class(java.lang.String _class) {
        this._class = _class;
    }


    /**
     * Gets the departure value for this Segment.
     * 
     * @return departure
     */
    public org.tempuri.Appointment getDeparture() {
        return departure;
    }


    /**
     * Sets the departure value for this Segment.
     * 
     * @param departure
     */
    public void setDeparture(org.tempuri.Appointment departure) {
        this.departure = departure;
    }


    /**
     * Gets the duration value for this Segment.
     * 
     * @return duration
     */
    public int getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this Segment.
     * 
     * @param duration
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }


    /**
     * Gets the elapsedTime value for this Segment.
     * 
     * @return elapsedTime
     */
    public int getElapsedTime() {
        return elapsedTime;
    }


    /**
     * Sets the elapsedTime value for this Segment.
     * 
     * @param elapsedTime
     */
    public void setElapsedTime(int elapsedTime) {
        this.elapsedTime = elapsedTime;
    }


    /**
     * Gets the flightNumber value for this Segment.
     * 
     * @return flightNumber
     */
    public java.lang.String getFlightNumber() {
        return flightNumber;
    }


    /**
     * Sets the flightNumber value for this Segment.
     * 
     * @param flightNumber
     */
    public void setFlightNumber(java.lang.String flightNumber) {
        this.flightNumber = flightNumber;
    }


    /**
     * Gets the taxRate value for this Segment.
     * 
     * @return taxRate
     */
    public org.tempuri.TaxList getTaxRate() {
        return taxRate;
    }


    /**
     * Sets the taxRate value for this Segment.
     * 
     * @param taxRate
     */
    public void setTaxRate(org.tempuri.TaxList taxRate) {
        this.taxRate = taxRate;
    }


    /**
     * Gets the totalSeats value for this Segment.
     * 
     * @return totalSeats
     */
    public int getTotalSeats() {
        return totalSeats;
    }


    /**
     * Sets the totalSeats value for this Segment.
     * 
     * @param totalSeats
     */
    public void setTotalSeats(int totalSeats) {
        this.totalSeats = totalSeats;
    }


    /**
     * Gets the stopAirports value for this Segment.
     * 
     * @return stopAirports
     */
    public org.tempuri.StopAirport[] getStopAirports() {
        return stopAirports;
    }


    /**
     * Sets the stopAirports value for this Segment.
     * 
     * @param stopAirports
     */
    public void setStopAirports(org.tempuri.StopAirport[] stopAirports) {
        this.stopAirports = stopAirports;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Segment)) return false;
        Segment other = (Segment) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.airlineId==null && other.getAirlineId()==null) || 
             (this.airlineId!=null &&
              this.airlineId.equals(other.getAirlineId()))) &&
            ((this.airplane==null && other.getAirplane()==null) || 
             (this.airplane!=null &&
              this.airplane.equals(other.getAirplane()))) &&
            ((this.arrival==null && other.getArrival()==null) || 
             (this.arrival!=null &&
              this.arrival.equals(other.getArrival()))) &&
            ((this.cabin==null && other.getCabin()==null) || 
             (this.cabin!=null &&
              this.cabin.equals(other.getCabin()))) &&
            ((this._class==null && other.get_class()==null) || 
             (this._class!=null &&
              this._class.equals(other.get_class()))) &&
            ((this.departure==null && other.getDeparture()==null) || 
             (this.departure!=null &&
              this.departure.equals(other.getDeparture()))) &&
            this.duration == other.getDuration() &&
            this.elapsedTime == other.getElapsedTime() &&
            ((this.flightNumber==null && other.getFlightNumber()==null) || 
             (this.flightNumber!=null &&
              this.flightNumber.equals(other.getFlightNumber()))) &&
            ((this.taxRate==null && other.getTaxRate()==null) || 
             (this.taxRate!=null &&
              this.taxRate.equals(other.getTaxRate()))) &&
            this.totalSeats == other.getTotalSeats() &&
            ((this.stopAirports==null && other.getStopAirports()==null) || 
             (this.stopAirports!=null &&
              java.util.Arrays.equals(this.stopAirports, other.getStopAirports())));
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
        if (getAirlineId() != null) {
            _hashCode += getAirlineId().hashCode();
        }
        if (getAirplane() != null) {
            _hashCode += getAirplane().hashCode();
        }
        if (getArrival() != null) {
            _hashCode += getArrival().hashCode();
        }
        if (getCabin() != null) {
            _hashCode += getCabin().hashCode();
        }
        if (get_class() != null) {
            _hashCode += get_class().hashCode();
        }
        if (getDeparture() != null) {
            _hashCode += getDeparture().hashCode();
        }
        _hashCode += getDuration();
        _hashCode += getElapsedTime();
        if (getFlightNumber() != null) {
            _hashCode += getFlightNumber().hashCode();
        }
        if (getTaxRate() != null) {
            _hashCode += getTaxRate().hashCode();
        }
        _hashCode += getTotalSeats();
        if (getStopAirports() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStopAirports());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStopAirports(), i);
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
        new org.apache.axis.description.TypeDesc(Segment.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Segment"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airlineId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AirlineId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airplane");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airplane"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("arrival");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Arrival"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Appointment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cabin");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cabin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightCabins"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("_class");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Class"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departure");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Departure"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Appointment"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "FlightNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalSeats");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TotalSeats"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stopAirports");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "StopAirports"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "StopAirport"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "StopAirport"));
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
