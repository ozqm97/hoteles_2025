/**
 * QuoteFlights.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class QuoteFlights  implements java.io.Serializable {
    private org.tempuri.AgencyCommissionConfiguration commission;

    private java.lang.String quoteId;

    private org.tempuri.Flights flights;

    private org.tempuri.FlightListFilters filters;

    private org.tempuri.Error error;

    public QuoteFlights() {
    }

    public QuoteFlights(
           org.tempuri.AgencyCommissionConfiguration commission,
           java.lang.String quoteId,
           org.tempuri.Flights flights,
           org.tempuri.FlightListFilters filters,
           org.tempuri.Error error) {
           this.commission = commission;
           this.quoteId = quoteId;
           this.flights = flights;
           this.filters = filters;
           this.error = error;
    }


    /**
     * Gets the commission value for this QuoteFlights.
     * 
     * @return commission
     */
    public org.tempuri.AgencyCommissionConfiguration getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this QuoteFlights.
     * 
     * @param commission
     */
    public void setCommission(org.tempuri.AgencyCommissionConfiguration commission) {
        this.commission = commission;
    }


    /**
     * Gets the quoteId value for this QuoteFlights.
     * 
     * @return quoteId
     */
    public java.lang.String getQuoteId() {
        return quoteId;
    }


    /**
     * Sets the quoteId value for this QuoteFlights.
     * 
     * @param quoteId
     */
    public void setQuoteId(java.lang.String quoteId) {
        this.quoteId = quoteId;
    }


    /**
     * Gets the flights value for this QuoteFlights.
     * 
     * @return flights
     */
    public org.tempuri.Flights getFlights() {
        return flights;
    }


    /**
     * Sets the flights value for this QuoteFlights.
     * 
     * @param flights
     */
    public void setFlights(org.tempuri.Flights flights) {
        this.flights = flights;
    }


    /**
     * Gets the filters value for this QuoteFlights.
     * 
     * @return filters
     */
    public org.tempuri.FlightListFilters getFilters() {
        return filters;
    }


    /**
     * Sets the filters value for this QuoteFlights.
     * 
     * @param filters
     */
    public void setFilters(org.tempuri.FlightListFilters filters) {
        this.filters = filters;
    }


    /**
     * Gets the error value for this QuoteFlights.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this QuoteFlights.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QuoteFlights)) return false;
        QuoteFlights other = (QuoteFlights) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission()))) &&
            ((this.quoteId==null && other.getQuoteId()==null) || 
             (this.quoteId!=null &&
              this.quoteId.equals(other.getQuoteId()))) &&
            ((this.flights==null && other.getFlights()==null) || 
             (this.flights!=null &&
              this.flights.equals(other.getFlights()))) &&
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
        if (getCommission() != null) {
            _hashCode += getCommission().hashCode();
        }
        if (getQuoteId() != null) {
            _hashCode += getQuoteId().hashCode();
        }
        if (getFlights() != null) {
            _hashCode += getFlights().hashCode();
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
        new org.apache.axis.description.TypeDesc(QuoteFlights.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteFlights"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Commission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyCommissionConfiguration"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("quoteId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteId"));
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
        elemField.setFieldName("filters");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Filters"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightListFilters"));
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
