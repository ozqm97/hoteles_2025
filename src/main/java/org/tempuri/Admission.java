/**
 * Admission.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Admission  implements java.io.Serializable {
    private java.lang.String itinerary;

    private java.lang.String available;

    private java.lang.String availableDays;

    private java.lang.String departureName;

    private java.lang.String departureId;

    private org.tempuri.DailyRate[] dailyRates;

    public Admission() {
    }

    public Admission(
           java.lang.String itinerary,
           java.lang.String available,
           java.lang.String availableDays,
           java.lang.String departureName,
           java.lang.String departureId,
           org.tempuri.DailyRate[] dailyRates) {
           this.itinerary = itinerary;
           this.available = available;
           this.availableDays = availableDays;
           this.departureName = departureName;
           this.departureId = departureId;
           this.dailyRates = dailyRates;
    }


    /**
     * Gets the itinerary value for this Admission.
     * 
     * @return itinerary
     */
    public java.lang.String getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this Admission.
     * 
     * @param itinerary
     */
    public void setItinerary(java.lang.String itinerary) {
        this.itinerary = itinerary;
    }


    /**
     * Gets the available value for this Admission.
     * 
     * @return available
     */
    public java.lang.String getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this Admission.
     * 
     * @param available
     */
    public void setAvailable(java.lang.String available) {
        this.available = available;
    }


    /**
     * Gets the availableDays value for this Admission.
     * 
     * @return availableDays
     */
    public java.lang.String getAvailableDays() {
        return availableDays;
    }


    /**
     * Sets the availableDays value for this Admission.
     * 
     * @param availableDays
     */
    public void setAvailableDays(java.lang.String availableDays) {
        this.availableDays = availableDays;
    }


    /**
     * Gets the departureName value for this Admission.
     * 
     * @return departureName
     */
    public java.lang.String getDepartureName() {
        return departureName;
    }


    /**
     * Sets the departureName value for this Admission.
     * 
     * @param departureName
     */
    public void setDepartureName(java.lang.String departureName) {
        this.departureName = departureName;
    }


    /**
     * Gets the departureId value for this Admission.
     * 
     * @return departureId
     */
    public java.lang.String getDepartureId() {
        return departureId;
    }


    /**
     * Sets the departureId value for this Admission.
     * 
     * @param departureId
     */
    public void setDepartureId(java.lang.String departureId) {
        this.departureId = departureId;
    }


    /**
     * Gets the dailyRates value for this Admission.
     * 
     * @return dailyRates
     */
    public org.tempuri.DailyRate[] getDailyRates() {
        return dailyRates;
    }


    /**
     * Sets the dailyRates value for this Admission.
     * 
     * @param dailyRates
     */
    public void setDailyRates(org.tempuri.DailyRate[] dailyRates) {
        this.dailyRates = dailyRates;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Admission)) return false;
        Admission other = (Admission) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.itinerary==null && other.getItinerary()==null) || 
             (this.itinerary!=null &&
              this.itinerary.equals(other.getItinerary()))) &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            ((this.availableDays==null && other.getAvailableDays()==null) || 
             (this.availableDays!=null &&
              this.availableDays.equals(other.getAvailableDays()))) &&
            ((this.departureName==null && other.getDepartureName()==null) || 
             (this.departureName!=null &&
              this.departureName.equals(other.getDepartureName()))) &&
            ((this.departureId==null && other.getDepartureId()==null) || 
             (this.departureId!=null &&
              this.departureId.equals(other.getDepartureId()))) &&
            ((this.dailyRates==null && other.getDailyRates()==null) || 
             (this.dailyRates!=null &&
              java.util.Arrays.equals(this.dailyRates, other.getDailyRates())));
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
        if (getItinerary() != null) {
            _hashCode += getItinerary().hashCode();
        }
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        if (getAvailableDays() != null) {
            _hashCode += getAvailableDays().hashCode();
        }
        if (getDepartureName() != null) {
            _hashCode += getDepartureName().hashCode();
        }
        if (getDepartureId() != null) {
            _hashCode += getDepartureId().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Admission.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Admission"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("availableDays");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AvailableDays"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departureName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DepartureName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departureId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DepartureId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dailyRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DailyRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DailyRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "DailyRate"));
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
