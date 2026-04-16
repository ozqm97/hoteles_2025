/**
 * QuoteHotels.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class QuoteHotels  implements java.io.Serializable {
    private java.lang.String quoteId;

    private org.tempuri.HotelAF[] hotels;

    private org.tempuri.ListResponseFilters filters;

    private org.tempuri.Error error;

    private java.lang.String frameworkRequest;

    public QuoteHotels() {
    }

    public QuoteHotels(
           java.lang.String quoteId,
           org.tempuri.HotelAF[] hotels,
           org.tempuri.ListResponseFilters filters,
           org.tempuri.Error error,
           java.lang.String frameworkRequest) {
           this.quoteId = quoteId;
           this.hotels = hotels;
           this.filters = filters;
           this.error = error;
           this.frameworkRequest = frameworkRequest;
    }


    /**
     * Gets the quoteId value for this QuoteHotels.
     * 
     * @return quoteId
     */
    public java.lang.String getQuoteId() {
        return quoteId;
    }


    /**
     * Sets the quoteId value for this QuoteHotels.
     * 
     * @param quoteId
     */
    public void setQuoteId(java.lang.String quoteId) {
        this.quoteId = quoteId;
    }


    /**
     * Gets the hotels value for this QuoteHotels.
     * 
     * @return hotels
     */
    public org.tempuri.HotelAF[] getHotels() {
        return hotels;
    }


    /**
     * Sets the hotels value for this QuoteHotels.
     * 
     * @param hotels
     */
    public void setHotels(org.tempuri.HotelAF[] hotels) {
        this.hotels = hotels;
    }


    /**
     * Gets the filters value for this QuoteHotels.
     * 
     * @return filters
     */
    public org.tempuri.ListResponseFilters getFilters() {
        return filters;
    }


    /**
     * Sets the filters value for this QuoteHotels.
     * 
     * @param filters
     */
    public void setFilters(org.tempuri.ListResponseFilters filters) {
        this.filters = filters;
    }


    /**
     * Gets the error value for this QuoteHotels.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this QuoteHotels.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }


    /**
     * Gets the frameworkRequest value for this QuoteHotels.
     * 
     * @return frameworkRequest
     */
    public java.lang.String getFrameworkRequest() {
        return frameworkRequest;
    }


    /**
     * Sets the frameworkRequest value for this QuoteHotels.
     * 
     * @param frameworkRequest
     */
    public void setFrameworkRequest(java.lang.String frameworkRequest) {
        this.frameworkRequest = frameworkRequest;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof QuoteHotels)) return false;
        QuoteHotels other = (QuoteHotels) obj;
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
            ((this.hotels==null && other.getHotels()==null) || 
             (this.hotels!=null &&
              java.util.Arrays.equals(this.hotels, other.getHotels()))) &&
            ((this.filters==null && other.getFilters()==null) || 
             (this.filters!=null &&
              this.filters.equals(other.getFilters()))) &&
            ((this.error==null && other.getError()==null) || 
             (this.error!=null &&
              this.error.equals(other.getError()))) &&
            ((this.frameworkRequest==null && other.getFrameworkRequest()==null) || 
             (this.frameworkRequest!=null &&
              this.frameworkRequest.equals(other.getFrameworkRequest())));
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
        if (getFrameworkRequest() != null) {
            _hashCode += getFrameworkRequest().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(QuoteHotels.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteHotels"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("quoteId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "QuoteId"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("frameworkRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "FrameworkRequest"));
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
