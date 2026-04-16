/**
 * Stretch.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Stretch  implements java.io.Serializable {
    private org.tempuri.Appointment arrival;

    private org.tempuri.Appointment departure;

    private java.lang.String id;

    private org.tempuri.Image image;

    private int layovers;

    private int overnight;

    private org.tempuri.Segment[] segments;

    private java.lang.String duration;

    private java.lang.String airlineId;

    private java.lang.String airlineName;

    public Stretch() {
    }

    public Stretch(
           org.tempuri.Appointment arrival,
           org.tempuri.Appointment departure,
           java.lang.String id,
           org.tempuri.Image image,
           int layovers,
           int overnight,
           org.tempuri.Segment[] segments,
           java.lang.String duration,
           java.lang.String airlineId,
           java.lang.String airlineName) {
           this.arrival = arrival;
           this.departure = departure;
           this.id = id;
           this.image = image;
           this.layovers = layovers;
           this.overnight = overnight;
           this.segments = segments;
           this.duration = duration;
           this.airlineId = airlineId;
           this.airlineName = airlineName;
    }


    /**
     * Gets the arrival value for this Stretch.
     * 
     * @return arrival
     */
    public org.tempuri.Appointment getArrival() {
        return arrival;
    }


    /**
     * Sets the arrival value for this Stretch.
     * 
     * @param arrival
     */
    public void setArrival(org.tempuri.Appointment arrival) {
        this.arrival = arrival;
    }


    /**
     * Gets the departure value for this Stretch.
     * 
     * @return departure
     */
    public org.tempuri.Appointment getDeparture() {
        return departure;
    }


    /**
     * Sets the departure value for this Stretch.
     * 
     * @param departure
     */
    public void setDeparture(org.tempuri.Appointment departure) {
        this.departure = departure;
    }


    /**
     * Gets the id value for this Stretch.
     * 
     * @return id
     */
    public java.lang.String getId() {
        return id;
    }


    /**
     * Sets the id value for this Stretch.
     * 
     * @param id
     */
    public void setId(java.lang.String id) {
        this.id = id;
    }


    /**
     * Gets the image value for this Stretch.
     * 
     * @return image
     */
    public org.tempuri.Image getImage() {
        return image;
    }


    /**
     * Sets the image value for this Stretch.
     * 
     * @param image
     */
    public void setImage(org.tempuri.Image image) {
        this.image = image;
    }


    /**
     * Gets the layovers value for this Stretch.
     * 
     * @return layovers
     */
    public int getLayovers() {
        return layovers;
    }


    /**
     * Sets the layovers value for this Stretch.
     * 
     * @param layovers
     */
    public void setLayovers(int layovers) {
        this.layovers = layovers;
    }


    /**
     * Gets the overnight value for this Stretch.
     * 
     * @return overnight
     */
    public int getOvernight() {
        return overnight;
    }


    /**
     * Sets the overnight value for this Stretch.
     * 
     * @param overnight
     */
    public void setOvernight(int overnight) {
        this.overnight = overnight;
    }


    /**
     * Gets the segments value for this Stretch.
     * 
     * @return segments
     */
    public org.tempuri.Segment[] getSegments() {
        return segments;
    }


    /**
     * Sets the segments value for this Stretch.
     * 
     * @param segments
     */
    public void setSegments(org.tempuri.Segment[] segments) {
        this.segments = segments;
    }


    /**
     * Gets the duration value for this Stretch.
     * 
     * @return duration
     */
    public java.lang.String getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this Stretch.
     * 
     * @param duration
     */
    public void setDuration(java.lang.String duration) {
        this.duration = duration;
    }


    /**
     * Gets the airlineId value for this Stretch.
     * 
     * @return airlineId
     */
    public java.lang.String getAirlineId() {
        return airlineId;
    }


    /**
     * Sets the airlineId value for this Stretch.
     * 
     * @param airlineId
     */
    public void setAirlineId(java.lang.String airlineId) {
        this.airlineId = airlineId;
    }


    /**
     * Gets the airlineName value for this Stretch.
     * 
     * @return airlineName
     */
    public java.lang.String getAirlineName() {
        return airlineName;
    }


    /**
     * Sets the airlineName value for this Stretch.
     * 
     * @param airlineName
     */
    public void setAirlineName(java.lang.String airlineName) {
        this.airlineName = airlineName;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Stretch)) return false;
        Stretch other = (Stretch) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.arrival==null && other.getArrival()==null) || 
             (this.arrival!=null &&
              this.arrival.equals(other.getArrival()))) &&
            ((this.departure==null && other.getDeparture()==null) || 
             (this.departure!=null &&
              this.departure.equals(other.getDeparture()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            this.layovers == other.getLayovers() &&
            this.overnight == other.getOvernight() &&
            ((this.segments==null && other.getSegments()==null) || 
             (this.segments!=null &&
              java.util.Arrays.equals(this.segments, other.getSegments()))) &&
            ((this.duration==null && other.getDuration()==null) || 
             (this.duration!=null &&
              this.duration.equals(other.getDuration()))) &&
            ((this.airlineId==null && other.getAirlineId()==null) || 
             (this.airlineId!=null &&
              this.airlineId.equals(other.getAirlineId()))) &&
            ((this.airlineName==null && other.getAirlineName()==null) || 
             (this.airlineName!=null &&
              this.airlineName.equals(other.getAirlineName())));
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
        if (getArrival() != null) {
            _hashCode += getArrival().hashCode();
        }
        if (getDeparture() != null) {
            _hashCode += getDeparture().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        _hashCode += getLayovers();
        _hashCode += getOvernight();
        if (getSegments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSegments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSegments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDuration() != null) {
            _hashCode += getDuration().hashCode();
        }
        if (getAirlineId() != null) {
            _hashCode += getAirlineId().hashCode();
        }
        if (getAirlineName() != null) {
            _hashCode += getAirlineName().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Stretch.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Stretch"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("arrival");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Arrival"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Appointment"));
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
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("image");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("layovers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Layovers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("overnight");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Overnight"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("segments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Segments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Segment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Segment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duration");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duration"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airlineId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AirlineId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airlineName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AirlineName"));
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
