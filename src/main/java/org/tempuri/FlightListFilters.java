/**
 * FlightListFilters.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FlightListFilters  implements java.io.Serializable {
    private org.tempuri.Airline[] airlines;

    private org.tempuri.Airport[] airports;

    private org.tempuri.Range fees;

    private org.tempuri.PaymentRelationship[] payments;

    private org.tempuri.Range prices;

    private org.tempuri.SequenceAirport[] sequenceAirports;

    private org.tempuri.SequenceStops[] sequenceStops;

    private org.tempuri.TopRateAirline[] topRatesAirline;

    public FlightListFilters() {
    }

    public FlightListFilters(
           org.tempuri.Airline[] airlines,
           org.tempuri.Airport[] airports,
           org.tempuri.Range fees,
           org.tempuri.PaymentRelationship[] payments,
           org.tempuri.Range prices,
           org.tempuri.SequenceAirport[] sequenceAirports,
           org.tempuri.SequenceStops[] sequenceStops,
           org.tempuri.TopRateAirline[] topRatesAirline) {
           this.airlines = airlines;
           this.airports = airports;
           this.fees = fees;
           this.payments = payments;
           this.prices = prices;
           this.sequenceAirports = sequenceAirports;
           this.sequenceStops = sequenceStops;
           this.topRatesAirline = topRatesAirline;
    }


    /**
     * Gets the airlines value for this FlightListFilters.
     * 
     * @return airlines
     */
    public org.tempuri.Airline[] getAirlines() {
        return airlines;
    }


    /**
     * Sets the airlines value for this FlightListFilters.
     * 
     * @param airlines
     */
    public void setAirlines(org.tempuri.Airline[] airlines) {
        this.airlines = airlines;
    }


    /**
     * Gets the airports value for this FlightListFilters.
     * 
     * @return airports
     */
    public org.tempuri.Airport[] getAirports() {
        return airports;
    }


    /**
     * Sets the airports value for this FlightListFilters.
     * 
     * @param airports
     */
    public void setAirports(org.tempuri.Airport[] airports) {
        this.airports = airports;
    }


    /**
     * Gets the fees value for this FlightListFilters.
     * 
     * @return fees
     */
    public org.tempuri.Range getFees() {
        return fees;
    }


    /**
     * Sets the fees value for this FlightListFilters.
     * 
     * @param fees
     */
    public void setFees(org.tempuri.Range fees) {
        this.fees = fees;
    }


    /**
     * Gets the payments value for this FlightListFilters.
     * 
     * @return payments
     */
    public org.tempuri.PaymentRelationship[] getPayments() {
        return payments;
    }


    /**
     * Sets the payments value for this FlightListFilters.
     * 
     * @param payments
     */
    public void setPayments(org.tempuri.PaymentRelationship[] payments) {
        this.payments = payments;
    }


    /**
     * Gets the prices value for this FlightListFilters.
     * 
     * @return prices
     */
    public org.tempuri.Range getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this FlightListFilters.
     * 
     * @param prices
     */
    public void setPrices(org.tempuri.Range prices) {
        this.prices = prices;
    }


    /**
     * Gets the sequenceAirports value for this FlightListFilters.
     * 
     * @return sequenceAirports
     */
    public org.tempuri.SequenceAirport[] getSequenceAirports() {
        return sequenceAirports;
    }


    /**
     * Sets the sequenceAirports value for this FlightListFilters.
     * 
     * @param sequenceAirports
     */
    public void setSequenceAirports(org.tempuri.SequenceAirport[] sequenceAirports) {
        this.sequenceAirports = sequenceAirports;
    }


    /**
     * Gets the sequenceStops value for this FlightListFilters.
     * 
     * @return sequenceStops
     */
    public org.tempuri.SequenceStops[] getSequenceStops() {
        return sequenceStops;
    }


    /**
     * Sets the sequenceStops value for this FlightListFilters.
     * 
     * @param sequenceStops
     */
    public void setSequenceStops(org.tempuri.SequenceStops[] sequenceStops) {
        this.sequenceStops = sequenceStops;
    }


    /**
     * Gets the topRatesAirline value for this FlightListFilters.
     * 
     * @return topRatesAirline
     */
    public org.tempuri.TopRateAirline[] getTopRatesAirline() {
        return topRatesAirline;
    }


    /**
     * Sets the topRatesAirline value for this FlightListFilters.
     * 
     * @param topRatesAirline
     */
    public void setTopRatesAirline(org.tempuri.TopRateAirline[] topRatesAirline) {
        this.topRatesAirline = topRatesAirline;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightListFilters)) return false;
        FlightListFilters other = (FlightListFilters) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.airlines==null && other.getAirlines()==null) || 
             (this.airlines!=null &&
              java.util.Arrays.equals(this.airlines, other.getAirlines()))) &&
            ((this.airports==null && other.getAirports()==null) || 
             (this.airports!=null &&
              java.util.Arrays.equals(this.airports, other.getAirports()))) &&
            ((this.fees==null && other.getFees()==null) || 
             (this.fees!=null &&
              this.fees.equals(other.getFees()))) &&
            ((this.payments==null && other.getPayments()==null) || 
             (this.payments!=null &&
              java.util.Arrays.equals(this.payments, other.getPayments()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              this.prices.equals(other.getPrices()))) &&
            ((this.sequenceAirports==null && other.getSequenceAirports()==null) || 
             (this.sequenceAirports!=null &&
              java.util.Arrays.equals(this.sequenceAirports, other.getSequenceAirports()))) &&
            ((this.sequenceStops==null && other.getSequenceStops()==null) || 
             (this.sequenceStops!=null &&
              java.util.Arrays.equals(this.sequenceStops, other.getSequenceStops()))) &&
            ((this.topRatesAirline==null && other.getTopRatesAirline()==null) || 
             (this.topRatesAirline!=null &&
              java.util.Arrays.equals(this.topRatesAirline, other.getTopRatesAirline())));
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
        if (getAirlines() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAirlines());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAirlines(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAirports() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAirports());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAirports(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFees() != null) {
            _hashCode += getFees().hashCode();
        }
        if (getPayments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPayments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPayments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPrices() != null) {
            _hashCode += getPrices().hashCode();
        }
        if (getSequenceAirports() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSequenceAirports());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSequenceAirports(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSequenceStops() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSequenceStops());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSequenceStops(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTopRatesAirline() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTopRatesAirline());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTopRatesAirline(), i);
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
        new org.apache.axis.description.TypeDesc(FlightListFilters.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightListFilters"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airlines");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airlines"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airports");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airports"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Airport"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Airport"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fees");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Fees"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("payments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Payments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentRelationship"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "PaymentRelationship"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sequenceAirports");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceAirports"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceAirport"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceAirport"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sequenceStops");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceStops"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceStops"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "SequenceStops"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("topRatesAirline");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TopRatesAirline"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TopRateAirline"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "TopRateAirline"));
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
