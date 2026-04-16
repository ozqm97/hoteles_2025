/**
 * ActivitieListFilters.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ActivitieListFilters  implements java.io.Serializable {
    private org.tempuri.Category[] categories;

    private org.tempuri.BaseDestination[] destinations;

    private org.tempuri.Range duration;

    private org.tempuri.Range grossRates;

    private org.tempuri.Range rates;

    private org.tempuri.Range reviews;

    public ActivitieListFilters() {
    }

    public ActivitieListFilters(
           org.tempuri.Category[] categories,
           org.tempuri.BaseDestination[] destinations,
           org.tempuri.Range duration,
           org.tempuri.Range grossRates,
           org.tempuri.Range rates,
           org.tempuri.Range reviews) {
           this.categories = categories;
           this.destinations = destinations;
           this.duration = duration;
           this.grossRates = grossRates;
           this.rates = rates;
           this.reviews = reviews;
    }


    /**
     * Gets the categories value for this ActivitieListFilters.
     * 
     * @return categories
     */
    public org.tempuri.Category[] getCategories() {
        return categories;
    }


    /**
     * Sets the categories value for this ActivitieListFilters.
     * 
     * @param categories
     */
    public void setCategories(org.tempuri.Category[] categories) {
        this.categories = categories;
    }


    /**
     * Gets the destinations value for this ActivitieListFilters.
     * 
     * @return destinations
     */
    public org.tempuri.BaseDestination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this ActivitieListFilters.
     * 
     * @param destinations
     */
    public void setDestinations(org.tempuri.BaseDestination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the duration value for this ActivitieListFilters.
     * 
     * @return duration
     */
    public org.tempuri.Range getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this ActivitieListFilters.
     * 
     * @param duration
     */
    public void setDuration(org.tempuri.Range duration) {
        this.duration = duration;
    }


    /**
     * Gets the grossRates value for this ActivitieListFilters.
     * 
     * @return grossRates
     */
    public org.tempuri.Range getGrossRates() {
        return grossRates;
    }


    /**
     * Sets the grossRates value for this ActivitieListFilters.
     * 
     * @param grossRates
     */
    public void setGrossRates(org.tempuri.Range grossRates) {
        this.grossRates = grossRates;
    }


    /**
     * Gets the rates value for this ActivitieListFilters.
     * 
     * @return rates
     */
    public org.tempuri.Range getRates() {
        return rates;
    }


    /**
     * Sets the rates value for this ActivitieListFilters.
     * 
     * @param rates
     */
    public void setRates(org.tempuri.Range rates) {
        this.rates = rates;
    }


    /**
     * Gets the reviews value for this ActivitieListFilters.
     * 
     * @return reviews
     */
    public org.tempuri.Range getReviews() {
        return reviews;
    }


    /**
     * Sets the reviews value for this ActivitieListFilters.
     * 
     * @param reviews
     */
    public void setReviews(org.tempuri.Range reviews) {
        this.reviews = reviews;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ActivitieListFilters)) return false;
        ActivitieListFilters other = (ActivitieListFilters) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.categories==null && other.getCategories()==null) || 
             (this.categories!=null &&
              java.util.Arrays.equals(this.categories, other.getCategories()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.duration==null && other.getDuration()==null) || 
             (this.duration!=null &&
              this.duration.equals(other.getDuration()))) &&
            ((this.grossRates==null && other.getGrossRates()==null) || 
             (this.grossRates!=null &&
              this.grossRates.equals(other.getGrossRates()))) &&
            ((this.rates==null && other.getRates()==null) || 
             (this.rates!=null &&
              this.rates.equals(other.getRates()))) &&
            ((this.reviews==null && other.getReviews()==null) || 
             (this.reviews!=null &&
              this.reviews.equals(other.getReviews())));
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
        if (getCategories() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCategories());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCategories(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDuration() != null) {
            _hashCode += getDuration().hashCode();
        }
        if (getGrossRates() != null) {
            _hashCode += getGrossRates().hashCode();
        }
        if (getRates() != null) {
            _hashCode += getRates().hashCode();
        }
        if (getReviews() != null) {
            _hashCode += getReviews().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ActivitieListFilters.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ActivitieListFilters"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Categories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseDestination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duration");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duration"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Rates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reviews");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Reviews"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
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
