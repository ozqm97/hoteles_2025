/**
 * AdmissionRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AdmissionRate  implements java.io.Serializable {
    private org.tempuri.Available available;

    private int[] availableDays;

    private org.tempuri.TDailyRate[] dailyRates;

    private org.tempuri.Departure departure;

    private java.lang.String itinerary;

    public AdmissionRate() {
    }

    public AdmissionRate(
           org.tempuri.Available available,
           int[] availableDays,
           org.tempuri.TDailyRate[] dailyRates,
           org.tempuri.Departure departure,
           java.lang.String itinerary) {
           this.available = available;
           this.availableDays = availableDays;
           this.dailyRates = dailyRates;
           this.departure = departure;
           this.itinerary = itinerary;
    }


    /**
     * Gets the available value for this AdmissionRate.
     * 
     * @return available
     */
    public org.tempuri.Available getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this AdmissionRate.
     * 
     * @param available
     */
    public void setAvailable(org.tempuri.Available available) {
        this.available = available;
    }


    /**
     * Gets the availableDays value for this AdmissionRate.
     * 
     * @return availableDays
     */
    public int[] getAvailableDays() {
        return availableDays;
    }


    /**
     * Sets the availableDays value for this AdmissionRate.
     * 
     * @param availableDays
     */
    public void setAvailableDays(int[] availableDays) {
        this.availableDays = availableDays;
    }


    /**
     * Gets the dailyRates value for this AdmissionRate.
     * 
     * @return dailyRates
     */
    public org.tempuri.TDailyRate[] getDailyRates() {
        return dailyRates;
    }


    /**
     * Sets the dailyRates value for this AdmissionRate.
     * 
     * @param dailyRates
     */
    public void setDailyRates(org.tempuri.TDailyRate[] dailyRates) {
        this.dailyRates = dailyRates;
    }


    /**
     * Gets the departure value for this AdmissionRate.
     * 
     * @return departure
     */
    public org.tempuri.Departure getDeparture() {
        return departure;
    }


    /**
     * Sets the departure value for this AdmissionRate.
     * 
     * @param departure
     */
    public void setDeparture(org.tempuri.Departure departure) {
        this.departure = departure;
    }


    /**
     * Gets the itinerary value for this AdmissionRate.
     * 
     * @return itinerary
     */
    public java.lang.String getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this AdmissionRate.
     * 
     * @param itinerary
     */
    public void setItinerary(java.lang.String itinerary) {
        this.itinerary = itinerary;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AdmissionRate)) return false;
        AdmissionRate other = (AdmissionRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            ((this.availableDays==null && other.getAvailableDays()==null) || 
             (this.availableDays!=null &&
              java.util.Arrays.equals(this.availableDays, other.getAvailableDays()))) &&
            ((this.dailyRates==null && other.getDailyRates()==null) || 
             (this.dailyRates!=null &&
              java.util.Arrays.equals(this.dailyRates, other.getDailyRates()))) &&
            ((this.departure==null && other.getDeparture()==null) || 
             (this.departure!=null &&
              this.departure.equals(other.getDeparture()))) &&
            ((this.itinerary==null && other.getItinerary()==null) || 
             (this.itinerary!=null &&
              this.itinerary.equals(other.getItinerary())));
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
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        if (getAvailableDays() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAvailableDays());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAvailableDays(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDailyRates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDailyRates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDailyRates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDeparture() != null) {
            _hashCode += getDeparture().hashCode();
        }
        if (getItinerary() != null) {
            _hashCode += getItinerary().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AdmissionRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AdmissionRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("availableDays");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AvailableDays"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "AvailableDay"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dailyRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DailyRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TDailyRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "TDailyRate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departure");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Departure"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Departure"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
