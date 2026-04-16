/**
 * QuoteShuttles.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class QuoteShuttles  implements java.io.Serializable {
    private java.lang.String quoteId;

    private org.tempuri.Hotel hotel;

    private org.tempuri.Operators[] operators;

    private org.tempuri.ShuttleListFilters filters;

    private org.tempuri.Error error;

    public QuoteShuttles() {
    }

    public QuoteShuttles(
           java.lang.String quoteId,
           org.tempuri.Hotel hotel,
           org.tempuri.Operators[] operators,
           org.tempuri.ShuttleListFilters filters,
           org.tempuri.Error error) {
           this.quoteId = quoteId;
           this.hotel = hotel;
           this.operators = operators;
           this.filters = filters;
           this.error = error;
    }


    /**
     * Gets the quoteId value for this QuoteShuttles.
     * 
     * @return quoteId
     */
    public java.lang.String getQuoteId() {
        return quoteId;
    }


    /**
     * Sets the quoteId value for this QuoteShuttles.
     * 
     * @param quoteId
     */
    public void setQuoteId(java.lang.String quoteId) {
        this.quoteId = quoteId;
    }


    /**
     * Gets the hotel value for this QuoteShuttles.
     * 
     * @return hotel
     */
    public org.tempuri.Hotel getHotel() {
        return hotel;
    }


    /**
     * Sets the hotel value for this QuoteShuttles.
     * 
     * @param hotel
     */
    public void setHotel(org.tempuri.Hotel hotel) {
        this.hotel = hotel;
    }


    /**
     * Gets the operators value for this QuoteShuttles.
     * 
     * @return operators
     */
    public org.tempuri.Operators[] getOperators() {
        return operators;
    }


    /**
     * Sets the operators value for this QuoteShuttles.
     * 
     * @param operators
     */
    public void setOperators(org.tempuri.Operators[] operators) {
        this.operators = operators;
    }


    /**
     * Gets the filters value for this QuoteShuttles.
     * 
     * @return filters
     */
    public org.tempuri.ShuttleListFilters getFilters() {
        return filters;
    }


    /**
     * Sets the filters value for this QuoteShuttles.
     * 
     * @param filters
     */
    public void setFilters(org.tempuri.ShuttleListFilters filters) {
        this.filters = filters;
    }


    /**
     * Gets the error value for this QuoteShuttles.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this QuoteShuttles.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QuoteShuttles)) return false;
        QuoteShuttles other = (QuoteShuttles) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.quoteId==null && other.getQuoteId()==null) || 
             (this.quoteId!=null &&
              this.quoteId.equals(other.getQuoteId()))) &&
            ((this.hotel==null && other.getHotel()==null) || 
             (this.hotel!=null &&
              this.hotel.equals(other.getHotel()))) &&
            ((this.operators==null && other.getOperators()==null) || 
             (this.operators!=null &&
              java.util.Arrays.equals(this.operators, other.getOperators()))) &&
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
        if (getQuoteId() != null) {
            _hashCode += getQuoteId().hashCode();
        }
        if (getHotel() != null) {
            _hashCode += getHotel().hashCode();
        }
        if (getOperators() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOperators());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOperators(), i);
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
        new org.apache.axis.description.TypeDesc(QuoteShuttles.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteShuttles"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("quoteId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Hotel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Hotel"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operators");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Operators"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Operators"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Operator"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("filters");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Filters"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ShuttleListFilters"));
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
