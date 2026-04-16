/**
 * ActivityServiceCity.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ActivityServiceCity  implements java.io.Serializable {
    private int activity;

    private float adultRate;

    private java.lang.String availabilityStatus;

    private float childRate;

    private org.tempuri.City city;

    private java.lang.String itinerary;

    private org.tempuri.BaseCatalogClassInt service;

    private org.tempuri.Tax[] taxes;

    private float totalRate;

    public ActivityServiceCity() {
    }

    public ActivityServiceCity(
           int activity,
           float adultRate,
           java.lang.String availabilityStatus,
           float childRate,
           org.tempuri.City city,
           java.lang.String itinerary,
           org.tempuri.BaseCatalogClassInt service,
           org.tempuri.Tax[] taxes,
           float totalRate) {
           this.activity = activity;
           this.adultRate = adultRate;
           this.availabilityStatus = availabilityStatus;
           this.childRate = childRate;
           this.city = city;
           this.itinerary = itinerary;
           this.service = service;
           this.taxes = taxes;
           this.totalRate = totalRate;
    }


    /**
     * Gets the activity value for this ActivityServiceCity.
     * 
     * @return activity
     */
    public int getActivity() {
        return activity;
    }


    /**
     * Sets the activity value for this ActivityServiceCity.
     * 
     * @param activity
     */
    public void setActivity(int activity) {
        this.activity = activity;
    }


    /**
     * Gets the adultRate value for this ActivityServiceCity.
     * 
     * @return adultRate
     */
    public float getAdultRate() {
        return adultRate;
    }


    /**
     * Sets the adultRate value for this ActivityServiceCity.
     * 
     * @param adultRate
     */
    public void setAdultRate(float adultRate) {
        this.adultRate = adultRate;
    }


    /**
     * Gets the availabilityStatus value for this ActivityServiceCity.
     * 
     * @return availabilityStatus
     */
    public java.lang.String getAvailabilityStatus() {
        return availabilityStatus;
    }


    /**
     * Sets the availabilityStatus value for this ActivityServiceCity.
     * 
     * @param availabilityStatus
     */
    public void setAvailabilityStatus(java.lang.String availabilityStatus) {
        this.availabilityStatus = availabilityStatus;
    }


    /**
     * Gets the childRate value for this ActivityServiceCity.
     * 
     * @return childRate
     */
    public float getChildRate() {
        return childRate;
    }


    /**
     * Sets the childRate value for this ActivityServiceCity.
     * 
     * @param childRate
     */
    public void setChildRate(float childRate) {
        this.childRate = childRate;
    }


    /**
     * Gets the city value for this ActivityServiceCity.
     * 
     * @return city
     */
    public org.tempuri.City getCity() {
        return city;
    }


    /**
     * Sets the city value for this ActivityServiceCity.
     * 
     * @param city
     */
    public void setCity(org.tempuri.City city) {
        this.city = city;
    }


    /**
     * Gets the itinerary value for this ActivityServiceCity.
     * 
     * @return itinerary
     */
    public java.lang.String getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this ActivityServiceCity.
     * 
     * @param itinerary
     */
    public void setItinerary(java.lang.String itinerary) {
        this.itinerary = itinerary;
    }


    /**
     * Gets the service value for this ActivityServiceCity.
     * 
     * @return service
     */
    public org.tempuri.BaseCatalogClassInt getService() {
        return service;
    }


    /**
     * Sets the service value for this ActivityServiceCity.
     * 
     * @param service
     */
    public void setService(org.tempuri.BaseCatalogClassInt service) {
        this.service = service;
    }


    /**
     * Gets the taxes value for this ActivityServiceCity.
     * 
     * @return taxes
     */
    public org.tempuri.Tax[] getTaxes() {
        return taxes;
    }


    /**
     * Sets the taxes value for this ActivityServiceCity.
     * 
     * @param taxes
     */
    public void setTaxes(org.tempuri.Tax[] taxes) {
        this.taxes = taxes;
    }


    /**
     * Gets the totalRate value for this ActivityServiceCity.
     * 
     * @return totalRate
     */
    public float getTotalRate() {
        return totalRate;
    }


    /**
     * Sets the totalRate value for this ActivityServiceCity.
     * 
     * @param totalRate
     */
    public void setTotalRate(float totalRate) {
        this.totalRate = totalRate;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ActivityServiceCity)) return false;
        ActivityServiceCity other = (ActivityServiceCity) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.activity == other.getActivity() &&
            this.adultRate == other.getAdultRate() &&
            ((this.availabilityStatus==null && other.getAvailabilityStatus()==null) || 
             (this.availabilityStatus!=null &&
              this.availabilityStatus.equals(other.getAvailabilityStatus()))) &&
            this.childRate == other.getChildRate() &&
            ((this.city==null && other.getCity()==null) || 
             (this.city!=null &&
              this.city.equals(other.getCity()))) &&
            ((this.itinerary==null && other.getItinerary()==null) || 
             (this.itinerary!=null &&
              this.itinerary.equals(other.getItinerary()))) &&
            ((this.service==null && other.getService()==null) || 
             (this.service!=null &&
              this.service.equals(other.getService()))) &&
            ((this.taxes==null && other.getTaxes()==null) || 
             (this.taxes!=null &&
              java.util.Arrays.equals(this.taxes, other.getTaxes()))) &&
            this.totalRate == other.getTotalRate();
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
        _hashCode += getActivity();
        _hashCode += new Float(getAdultRate()).hashCode();
        if (getAvailabilityStatus() != null) {
            _hashCode += getAvailabilityStatus().hashCode();
        }
        _hashCode += new Float(getChildRate()).hashCode();
        if (getCity() != null) {
            _hashCode += getCity().hashCode();
        }
        if (getItinerary() != null) {
            _hashCode += getItinerary().hashCode();
        }
        if (getService() != null) {
            _hashCode += getService().hashCode();
        }
        if (getTaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += new Float(getTotalRate()).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ActivityServiceCity.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ActivityServiceCity"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("activity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Activity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdultRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("availabilityStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AvailabilityStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("city");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Itinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("service");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseCatalogClassInt"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Taxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TotalRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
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
