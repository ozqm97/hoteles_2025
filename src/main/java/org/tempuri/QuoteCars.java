/**
 * QuoteCars.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class QuoteCars  implements java.io.Serializable {
    private java.lang.String quoteId;

    private org.tempuri.Cars cars;

    private org.tempuri.CarListFilters filters;

    private org.tempuri.Error error;

    public QuoteCars() {
    }

    public QuoteCars(
           java.lang.String quoteId,
           org.tempuri.Cars cars,
           org.tempuri.CarListFilters filters,
           org.tempuri.Error error) {
           this.quoteId = quoteId;
           this.cars = cars;
           this.filters = filters;
           this.error = error;
    }


    /**
     * Gets the quoteId value for this QuoteCars.
     * 
     * @return quoteId
     */
    public java.lang.String getQuoteId() {
        return quoteId;
    }


    /**
     * Sets the quoteId value for this QuoteCars.
     * 
     * @param quoteId
     */
    public void setQuoteId(java.lang.String quoteId) {
        this.quoteId = quoteId;
    }


    /**
     * Gets the cars value for this QuoteCars.
     * 
     * @return cars
     */
    public org.tempuri.Cars getCars() {
        return cars;
    }


    /**
     * Sets the cars value for this QuoteCars.
     * 
     * @param cars
     */
    public void setCars(org.tempuri.Cars cars) {
        this.cars = cars;
    }


    /**
     * Gets the filters value for this QuoteCars.
     * 
     * @return filters
     */
    public org.tempuri.CarListFilters getFilters() {
        return filters;
    }


    /**
     * Sets the filters value for this QuoteCars.
     * 
     * @param filters
     */
    public void setFilters(org.tempuri.CarListFilters filters) {
        this.filters = filters;
    }


    /**
     * Gets the error value for this QuoteCars.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this QuoteCars.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QuoteCars)) return false;
        QuoteCars other = (QuoteCars) obj;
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
            ((this.cars==null && other.getCars()==null) || 
             (this.cars!=null &&
              this.cars.equals(other.getCars()))) &&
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
        if (getCars() != null) {
            _hashCode += getCars().hashCode();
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
        new org.apache.axis.description.TypeDesc(QuoteCars.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteCars"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("quoteId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cars");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cars"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Cars"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("filters");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Filters"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarListFilters"));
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
