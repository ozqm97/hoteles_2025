/**
 * ItineraryActivity.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryActivity  extends org.tempuri.Activity  implements java.io.Serializable {
    private java.util.Calendar date;

    private java.lang.String hotel;

    private org.tempuri.ActivityService service;

    public ItineraryActivity() {
    }

    public ItineraryActivity(
           int id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Address address,
           boolean adultOnly,
           org.tempuri.Available available,
           org.tempuri.Range capacity,
           org.tempuri.Category[] categories,
           org.tempuri.Range childAges,
           org.tempuri.AgencyCommissionConfiguration commission,
           org.tempuri.BaseDestination destination,
           org.tempuri.Duration duration,
           org.tempuri.Gallery gallery,
           org.tempuri.MinRate grossMinRates,
           org.tempuri.Image image,
           org.tempuri.MinRate minRates,
           org.tempuri.Operator operator,
           int order,
           java.lang.String path,
           org.tempuri.InterestPoint[] pointsOfInterest,
           org.tempuri.RateService[] rateServices,
           org.tempuri.ReviewT[] reviews,
           org.tempuri.ServiceReview[] serviceReviews,
           org.tempuri.ServiceRate[] services,
           java.lang.String shortName,
           org.tempuri.Theme[] themes,
           java.util.Calendar date,
           java.lang.String hotel,
           org.tempuri.ActivityService service) {
        super(
            id,
            name,
            description,
            address,
            adultOnly,
            available,
            capacity,
            categories,
            childAges,
            commission,
            destination,
            duration,
            gallery,
            grossMinRates,
            image,
            minRates,
            operator,
            order,
            path,
            pointsOfInterest,
            rateServices,
            reviews,
            serviceReviews,
            services,
            shortName,
            themes);
        this.date = date;
        this.hotel = hotel;
        this.service = service;
    }


    /**
     * Gets the date value for this ItineraryActivity.
     * 
     * @return date
     */
    public java.util.Calendar getDate() {
        return date;
    }


    /**
     * Sets the date value for this ItineraryActivity.
     * 
     * @param date
     */
    public void setDate(java.util.Calendar date) {
        this.date = date;
    }


    /**
     * Gets the hotel value for this ItineraryActivity.
     * 
     * @return hotel
     */
    public java.lang.String getHotel() {
        return hotel;
    }


    /**
     * Sets the hotel value for this ItineraryActivity.
     * 
     * @param hotel
     */
    public void setHotel(java.lang.String hotel) {
        this.hotel = hotel;
    }


    /**
     * Gets the service value for this ItineraryActivity.
     * 
     * @return service
     */
    public org.tempuri.ActivityService getService() {
        return service;
    }


    /**
     * Sets the service value for this ItineraryActivity.
     * 
     * @param service
     */
    public void setService(org.tempuri.ActivityService service) {
        this.service = service;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryActivity)) return false;
        ItineraryActivity other = (ItineraryActivity) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.date==null && other.getDate()==null) || 
             (this.date!=null &&
              this.date.equals(other.getDate()))) &&
            ((this.hotel==null && other.getHotel()==null) || 
             (this.hotel!=null &&
              this.hotel.equals(other.getHotel()))) &&
            ((this.service==null && other.getService()==null) || 
             (this.service!=null &&
              this.service.equals(other.getService())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getDate() != null) {
            _hashCode += getDate().hashCode();
        }
        if (getHotel() != null) {
            _hashCode += getHotel().hashCode();
        }
        if (getService() != null) {
            _hashCode += getService().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryActivity.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryActivity"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("date");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Date"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Hotel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("service");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ActivityService"));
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
