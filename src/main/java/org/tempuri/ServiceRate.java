/**
 * ServiceRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ServiceRate  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private int activity;

    private int[] availableDays;

    private org.tempuri.Range capacity;

    private boolean charter;

    private org.tempuri.City[] cities;

    private org.tempuri.ActivityServiceCity[] departures;

    private java.lang.String itinerary;

    private org.tempuri.Range minimumPax;

    private java.lang.String[] schedules;

    private boolean transport;

    public ServiceRate() {
    }

    public ServiceRate(
           int id,
           java.lang.String name,
           java.lang.String description,
           int activity,
           int[] availableDays,
           org.tempuri.Range capacity,
           boolean charter,
           org.tempuri.City[] cities,
           org.tempuri.ActivityServiceCity[] departures,
           java.lang.String itinerary,
           org.tempuri.Range minimumPax,
           java.lang.String[] schedules,
           boolean transport) {
        super(
            id,
            name,
            description);
        this.activity = activity;
        this.availableDays = availableDays;
        this.capacity = capacity;
        this.charter = charter;
        this.cities = cities;
        this.departures = departures;
        this.itinerary = itinerary;
        this.minimumPax = minimumPax;
        this.schedules = schedules;
        this.transport = transport;
    }


    /**
     * Gets the activity value for this ServiceRate.
     * 
     * @return activity
     */
    public int getActivity() {
        return activity;
    }


    /**
     * Sets the activity value for this ServiceRate.
     * 
     * @param activity
     */
    public void setActivity(int activity) {
        this.activity = activity;
    }


    /**
     * Gets the availableDays value for this ServiceRate.
     * 
     * @return availableDays
     */
    public int[] getAvailableDays() {
        return availableDays;
    }


    /**
     * Sets the availableDays value for this ServiceRate.
     * 
     * @param availableDays
     */
    public void setAvailableDays(int[] availableDays) {
        this.availableDays = availableDays;
    }


    /**
     * Gets the capacity value for this ServiceRate.
     * 
     * @return capacity
     */
    public org.tempuri.Range getCapacity() {
        return capacity;
    }


    /**
     * Sets the capacity value for this ServiceRate.
     * 
     * @param capacity
     */
    public void setCapacity(org.tempuri.Range capacity) {
        this.capacity = capacity;
    }


    /**
     * Gets the charter value for this ServiceRate.
     * 
     * @return charter
     */
    public boolean isCharter() {
        return charter;
    }


    /**
     * Sets the charter value for this ServiceRate.
     * 
     * @param charter
     */
    public void setCharter(boolean charter) {
        this.charter = charter;
    }


    /**
     * Gets the cities value for this ServiceRate.
     * 
     * @return cities
     */
    public org.tempuri.City[] getCities() {
        return cities;
    }


    /**
     * Sets the cities value for this ServiceRate.
     * 
     * @param cities
     */
    public void setCities(org.tempuri.City[] cities) {
        this.cities = cities;
    }


    /**
     * Gets the departures value for this ServiceRate.
     * 
     * @return departures
     */
    public org.tempuri.ActivityServiceCity[] getDepartures() {
        return departures;
    }


    /**
     * Sets the departures value for this ServiceRate.
     * 
     * @param departures
     */
    public void setDepartures(org.tempuri.ActivityServiceCity[] departures) {
        this.departures = departures;
    }


    /**
     * Gets the itinerary value for this ServiceRate.
     * 
     * @return itinerary
     */
    public java.lang.String getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this ServiceRate.
     * 
     * @param itinerary
     */
    public void setItinerary(java.lang.String itinerary) {
        this.itinerary = itinerary;
    }


    /**
     * Gets the minimumPax value for this ServiceRate.
     * 
     * @return minimumPax
     */
    public org.tempuri.Range getMinimumPax() {
        return minimumPax;
    }


    /**
     * Sets the minimumPax value for this ServiceRate.
     * 
     * @param minimumPax
     */
    public void setMinimumPax(org.tempuri.Range minimumPax) {
        this.minimumPax = minimumPax;
    }


    /**
     * Gets the schedules value for this ServiceRate.
     * 
     * @return schedules
     */
    public java.lang.String[] getSchedules() {
        return schedules;
    }


    /**
     * Sets the schedules value for this ServiceRate.
     * 
     * @param schedules
     */
    public void setSchedules(java.lang.String[] schedules) {
        this.schedules = schedules;
    }


    /**
     * Gets the transport value for this ServiceRate.
     * 
     * @return transport
     */
    public boolean isTransport() {
        return transport;
    }


    /**
     * Sets the transport value for this ServiceRate.
     * 
     * @param transport
     */
    public void setTransport(boolean transport) {
        this.transport = transport;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ServiceRate)) return false;
        ServiceRate other = (ServiceRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.activity == other.getActivity() &&
            ((this.availableDays==null && other.getAvailableDays()==null) || 
             (this.availableDays!=null &&
              java.util.Arrays.equals(this.availableDays, other.getAvailableDays()))) &&
            ((this.capacity==null && other.getCapacity()==null) || 
             (this.capacity!=null &&
              this.capacity.equals(other.getCapacity()))) &&
            this.charter == other.isCharter() &&
            ((this.cities==null && other.getCities()==null) || 
             (this.cities!=null &&
              java.util.Arrays.equals(this.cities, other.getCities()))) &&
            ((this.departures==null && other.getDepartures()==null) || 
             (this.departures!=null &&
              java.util.Arrays.equals(this.departures, other.getDepartures()))) &&
            ((this.itinerary==null && other.getItinerary()==null) || 
             (this.itinerary!=null &&
              this.itinerary.equals(other.getItinerary()))) &&
            ((this.minimumPax==null && other.getMinimumPax()==null) || 
             (this.minimumPax!=null &&
              this.minimumPax.equals(other.getMinimumPax()))) &&
            ((this.schedules==null && other.getSchedules()==null) || 
             (this.schedules!=null &&
              java.util.Arrays.equals(this.schedules, other.getSchedules()))) &&
            this.transport == other.isTransport();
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
        _hashCode += getActivity();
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
        if (getCapacity() != null) {
            _hashCode += getCapacity().hashCode();
        }
        _hashCode += (isCharter() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getCities() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCities());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCities(), i);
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
        if (getItinerary() != null) {
            _hashCode += getItinerary().hashCode();
        }
        if (getMinimumPax() != null) {
            _hashCode += getMinimumPax().hashCode();
        }
        if (getSchedules() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSchedules());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSchedules(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += (isTransport() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ServiceRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("activity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Activity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("availableDays");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AvailableDays"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "int"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Capacity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("charter");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Charter"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cities");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cities"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("departures");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Departures"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ActivityServiceCity"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "ActivityServiceCity"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minimumPax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinimumPax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("schedules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Schedules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "string"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transport");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Transport"));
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
