/**
 * QuotePackages.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class QuotePackages  implements java.io.Serializable {
    private java.lang.String quoteIdFlight;

    private org.tempuri.Flights flights;

    private java.lang.String quoteIdHotel;

    private org.tempuri.HotelAF[] hotels;

    private org.tempuri.ListResponseFilters filters;

    private org.tempuri.Error error;

    public QuotePackages() {
    }

    public QuotePackages(
           java.lang.String quoteIdFlight,
           org.tempuri.Flights flights,
           java.lang.String quoteIdHotel,
           org.tempuri.HotelAF[] hotels,
           org.tempuri.ListResponseFilters filters,
           org.tempuri.Error error) {
           this.quoteIdFlight = quoteIdFlight;
           this.flights = flights;
           this.quoteIdHotel = quoteIdHotel;
           this.hotels = hotels;
           this.filters = filters;
           this.error = error;
    }


    /**
     * Gets the quoteIdFlight value for this QuotePackages.
     * 
     * @return quoteIdFlight
     */
    public java.lang.String getQuoteIdFlight() {
        return quoteIdFlight;
    }


    /**
     * Sets the quoteIdFlight value for this QuotePackages.
     * 
     * @param quoteIdFlight
     */
    public void setQuoteIdFlight(java.lang.String quoteIdFlight) {
        this.quoteIdFlight = quoteIdFlight;
    }


    /**
     * Gets the flights value for this QuotePackages.
     * 
     * @return flights
     */
    public org.tempuri.Flights getFlights() {
        return flights;
    }


    /**
     * Sets the flights value for this QuotePackages.
     * 
     * @param flights
     */
    public void setFlights(org.tempuri.Flights flights) {
        this.flights = flights;
    }


    /**
     * Gets the quoteIdHotel value for this QuotePackages.
     * 
     * @return quoteIdHotel
     */
    public java.lang.String getQuoteIdHotel() {
        return quoteIdHotel;
    }


    /**
     * Sets the quoteIdHotel value for this QuotePackages.
     * 
     * @param quoteIdHotel
     */
    public void setQuoteIdHotel(java.lang.String quoteIdHotel) {
        this.quoteIdHotel = quoteIdHotel;
    }


    /**
     * Gets the hotels value for this QuotePackages.
     * 
     * @return hotels
     */
    public org.tempuri.HotelAF[] getHotels() {
        return hotels;
    }


    /**
     * Sets the hotels value for this QuotePackages.
     * 
     * @param hotels
     */
    public void setHotels(org.tempuri.HotelAF[] hotels) {
        this.hotels = hotels;
    }


    /**
     * Gets the filters value for this QuotePackages.
     * 
     * @return filters
     */
    public org.tempuri.ListResponseFilters getFilters() {
        return filters;
    }


    /**
     * Sets the filters value for this QuotePackages.
     * 
     * @param filters
     */
    public void setFilters(org.tempuri.ListResponseFilters filters) {
        this.filters = filters;
    }


    /**
     * Gets the error value for this QuotePackages.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this QuotePackages.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QuotePackages)) return false;
        QuotePackages other = (QuotePackages) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.quoteIdFlight==null && other.getQuoteIdFlight()==null) || 
             (this.quoteIdFlight!=null &&
              this.quoteIdFlight.equals(other.getQuoteIdFlight()))) &&
            ((this.flights==null && other.getFlights()==null) || 
             (this.flights!=null &&
              this.flights.equals(other.getFlights()))) &&
            ((this.quoteIdHotel==null && other.getQuoteIdHotel()==null) || 
             (this.quoteIdHotel!=null &&
              this.quoteIdHotel.equals(other.getQuoteIdHotel()))) &&
            ((this.hotels==null && other.getHotels()==null) || 
             (this.hotels!=null &&
              java.util.Arrays.equals(this.hotels, other.getHotels()))) &&
            ((this.filters==null && other.getFilters()==null) || 
             (this.filters!=null &&
              this.filters.equals(other.getFilters()))) &&
            ((this.error==null && other.getError()==null) || 
             (this.error!=null &&
              this.error.equals(other.getError())));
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
        if (getQuoteIdFlight() != null) {
            _hashCode += getQuoteIdFlight().hashCode();
        }
        if (getFlights() != null) {
            _hashCode += getFlights().hashCode();
        }
        if (getQuoteIdHotel() != null) {
            _hashCode += getQuoteIdHotel().hashCode();
        }
        if (getHotels() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotels());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotels(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFilters() != null) {
            _hashCode += getFilters().hashCode();
        }
        if (getError() != null) {
            _hashCode += getError().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(QuotePackages.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuotePackages"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("quoteIdFlight");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteIdFlight"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flights");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Flights"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Flights"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("quoteIdHotel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteIdHotel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotels");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Hotels"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelAF"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Hotel"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("filters");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Filters"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ListResponseFilters"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("error");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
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
