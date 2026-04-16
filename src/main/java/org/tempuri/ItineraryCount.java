/**
 * ItineraryCount.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryCount  implements java.io.Serializable {
    private float activities;  // attribute

    private float adjustments;  // attribute

    private float adults;  // attribute

    private float cars;  // attribute

    private float children;  // attribute

    private float emissions;  // attribute

    private float flights;  // attribute

    private float hotels;  // attribute

    private float insurances;  // attribute

    private float others;  // attribute

    private float payments;  // attribute

    private float shuttles;  // attribute

    public ItineraryCount() {
    }

    public ItineraryCount(
           float activities,
           float adjustments,
           float adults,
           float cars,
           float children,
           float emissions,
           float flights,
           float hotels,
           float insurances,
           float others,
           float payments,
           float shuttles) {
           this.activities = activities;
           this.adjustments = adjustments;
           this.adults = adults;
           this.cars = cars;
           this.children = children;
           this.emissions = emissions;
           this.flights = flights;
           this.hotels = hotels;
           this.insurances = insurances;
           this.others = others;
           this.payments = payments;
           this.shuttles = shuttles;
    }


    /**
     * Gets the activities value for this ItineraryCount.
     * 
     * @return activities
     */
    public float getActivities() {
        return activities;
    }


    /**
     * Sets the activities value for this ItineraryCount.
     * 
     * @param activities
     */
    public void setActivities(float activities) {
        this.activities = activities;
    }


    /**
     * Gets the adjustments value for this ItineraryCount.
     * 
     * @return adjustments
     */
    public float getAdjustments() {
        return adjustments;
    }


    /**
     * Sets the adjustments value for this ItineraryCount.
     * 
     * @param adjustments
     */
    public void setAdjustments(float adjustments) {
        this.adjustments = adjustments;
    }


    /**
     * Gets the adults value for this ItineraryCount.
     * 
     * @return adults
     */
    public float getAdults() {
        return adults;
    }


    /**
     * Sets the adults value for this ItineraryCount.
     * 
     * @param adults
     */
    public void setAdults(float adults) {
        this.adults = adults;
    }


    /**
     * Gets the cars value for this ItineraryCount.
     * 
     * @return cars
     */
    public float getCars() {
        return cars;
    }


    /**
     * Sets the cars value for this ItineraryCount.
     * 
     * @param cars
     */
    public void setCars(float cars) {
        this.cars = cars;
    }


    /**
     * Gets the children value for this ItineraryCount.
     * 
     * @return children
     */
    public float getChildren() {
        return children;
    }


    /**
     * Sets the children value for this ItineraryCount.
     * 
     * @param children
     */
    public void setChildren(float children) {
        this.children = children;
    }


    /**
     * Gets the emissions value for this ItineraryCount.
     * 
     * @return emissions
     */
    public float getEmissions() {
        return emissions;
    }


    /**
     * Sets the emissions value for this ItineraryCount.
     * 
     * @param emissions
     */
    public void setEmissions(float emissions) {
        this.emissions = emissions;
    }


    /**
     * Gets the flights value for this ItineraryCount.
     * 
     * @return flights
     */
    public float getFlights() {
        return flights;
    }


    /**
     * Sets the flights value for this ItineraryCount.
     * 
     * @param flights
     */
    public void setFlights(float flights) {
        this.flights = flights;
    }


    /**
     * Gets the hotels value for this ItineraryCount.
     * 
     * @return hotels
     */
    public float getHotels() {
        return hotels;
    }


    /**
     * Sets the hotels value for this ItineraryCount.
     * 
     * @param hotels
     */
    public void setHotels(float hotels) {
        this.hotels = hotels;
    }


    /**
     * Gets the insurances value for this ItineraryCount.
     * 
     * @return insurances
     */
    public float getInsurances() {
        return insurances;
    }


    /**
     * Sets the insurances value for this ItineraryCount.
     * 
     * @param insurances
     */
    public void setInsurances(float insurances) {
        this.insurances = insurances;
    }


    /**
     * Gets the others value for this ItineraryCount.
     * 
     * @return others
     */
    public float getOthers() {
        return others;
    }


    /**
     * Sets the others value for this ItineraryCount.
     * 
     * @param others
     */
    public void setOthers(float others) {
        this.others = others;
    }


    /**
     * Gets the payments value for this ItineraryCount.
     * 
     * @return payments
     */
    public float getPayments() {
        return payments;
    }


    /**
     * Sets the payments value for this ItineraryCount.
     * 
     * @param payments
     */
    public void setPayments(float payments) {
        this.payments = payments;
    }


    /**
     * Gets the shuttles value for this ItineraryCount.
     * 
     * @return shuttles
     */
    public float getShuttles() {
        return shuttles;
    }


    /**
     * Sets the shuttles value for this ItineraryCount.
     * 
     * @param shuttles
     */
    public void setShuttles(float shuttles) {
        this.shuttles = shuttles;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryCount)) return false;
        ItineraryCount other = (ItineraryCount) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.activities == other.getActivities() &&
            this.adjustments == other.getAdjustments() &&
            this.adults == other.getAdults() &&
            this.cars == other.getCars() &&
            this.children == other.getChildren() &&
            this.emissions == other.getEmissions() &&
            this.flights == other.getFlights() &&
            this.hotels == other.getHotels() &&
            this.insurances == other.getInsurances() &&
            this.others == other.getOthers() &&
            this.payments == other.getPayments() &&
            this.shuttles == other.getShuttles();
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
        _hashCode += new Float(getActivities()).hashCode();
        _hashCode += new Float(getAdjustments()).hashCode();
        _hashCode += new Float(getAdults()).hashCode();
        _hashCode += new Float(getCars()).hashCode();
        _hashCode += new Float(getChildren()).hashCode();
        _hashCode += new Float(getEmissions()).hashCode();
        _hashCode += new Float(getFlights()).hashCode();
        _hashCode += new Float(getHotels()).hashCode();
        _hashCode += new Float(getInsurances()).hashCode();
        _hashCode += new Float(getOthers()).hashCode();
        _hashCode += new Float(getPayments()).hashCode();
        _hashCode += new Float(getShuttles()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryCount.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryCount"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("activities");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Activities"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("adjustments");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Adjustments"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("adults");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Adults"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cars");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Cars"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("children");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Children"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("emissions");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Emissions"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("flights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Flights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hotels");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Hotels"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("insurances");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Insurances"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("others");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Others"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("payments");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Payments"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("shuttles");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Shuttles"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
