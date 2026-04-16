/**
 * QuoteTours.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class QuoteTours  implements java.io.Serializable {
    private java.lang.String quoteId;

    private org.tempuri.Tour[] tours;

    private org.tempuri.ActivitieListFilters filters;

    private org.tempuri.Error error;

    public QuoteTours() {
    }

    public QuoteTours(
           java.lang.String quoteId,
           org.tempuri.Tour[] tours,
           org.tempuri.ActivitieListFilters filters,
           org.tempuri.Error error) {
           this.quoteId = quoteId;
           this.tours = tours;
           this.filters = filters;
           this.error = error;
    }


    /**
     * Gets the quoteId value for this QuoteTours.
     * 
     * @return quoteId
     */
    public java.lang.String getQuoteId() {
        return quoteId;
    }


    /**
     * Sets the quoteId value for this QuoteTours.
     * 
     * @param quoteId
     */
    public void setQuoteId(java.lang.String quoteId) {
        this.quoteId = quoteId;
    }


    /**
     * Gets the tours value for this QuoteTours.
     * 
     * @return tours
     */
    public org.tempuri.Tour[] getTours() {
        return tours;
    }


    /**
     * Sets the tours value for this QuoteTours.
     * 
     * @param tours
     */
    public void setTours(org.tempuri.Tour[] tours) {
        this.tours = tours;
    }


    /**
     * Gets the filters value for this QuoteTours.
     * 
     * @return filters
     */
    public org.tempuri.ActivitieListFilters getFilters() {
        return filters;
    }


    /**
     * Sets the filters value for this QuoteTours.
     * 
     * @param filters
     */
    public void setFilters(org.tempuri.ActivitieListFilters filters) {
        this.filters = filters;
    }


    /**
     * Gets the error value for this QuoteTours.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this QuoteTours.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QuoteTours)) return false;
        QuoteTours other = (QuoteTours) obj;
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
            ((this.tours==null && other.getTours()==null) || 
             (this.tours!=null &&
              java.util.Arrays.equals(this.tours, other.getTours()))) &&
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
        if (getTours() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTours());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTours(), i);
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
        new org.apache.axis.description.TypeDesc(QuoteTours.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteTours"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("quoteId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("tours");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Tours"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tour"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Tour"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("filters");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Filters"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ActivitieListFilters"));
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
