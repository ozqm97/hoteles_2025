/**
 * JP_HotelBookingInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelBookingInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_BookingPrice price;

    private es.juniper.www.webservice._2007.JP_AvailStatus status;

    private es.juniper.www.webservice._2007.JP_PackageContracts packageContracts;

    private java.lang.String hotelCode;

    private es.juniper.www.webservice._2007.JP_HotelPreference[] preferences;

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    public JP_HotelBookingInfo() {
    }

    public JP_HotelBookingInfo(
           es.juniper.www.webservice._2007.JP_BookingPrice price,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           es.juniper.www.webservice._2007.JP_PackageContracts packageContracts,
           java.lang.String hotelCode,
           es.juniper.www.webservice._2007.JP_HotelPreference[] preferences,
           java.util.Date start,
           java.util.Date end) {
           this.price = price;
           this.status = status;
           this.packageContracts = packageContracts;
           this.hotelCode = hotelCode;
           this.preferences = preferences;
           this.start = start;
           this.end = end;
    }


    /**
     * Gets the price value for this JP_HotelBookingInfo.
     * 
     * @return price
     */
    public es.juniper.www.webservice._2007.JP_BookingPrice getPrice() {
        return price;
    }


    /**
     * Sets the price value for this JP_HotelBookingInfo.
     * 
     * @param price
     */
    public void setPrice(es.juniper.www.webservice._2007.JP_BookingPrice price) {
        this.price = price;
    }


    /**
     * Gets the status value for this JP_HotelBookingInfo.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_HotelBookingInfo.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the packageContracts value for this JP_HotelBookingInfo.
     * 
     * @return packageContracts
     */
    public es.juniper.www.webservice._2007.JP_PackageContracts getPackageContracts() {
        return packageContracts;
    }


    /**
     * Sets the packageContracts value for this JP_HotelBookingInfo.
     * 
     * @param packageContracts
     */
    public void setPackageContracts(es.juniper.www.webservice._2007.JP_PackageContracts packageContracts) {
        this.packageContracts = packageContracts;
    }


    /**
     * Gets the hotelCode value for this JP_HotelBookingInfo.
     * 
     * @return hotelCode
     */
    public java.lang.String getHotelCode() {
        return hotelCode;
    }


    /**
     * Sets the hotelCode value for this JP_HotelBookingInfo.
     * 
     * @param hotelCode
     */
    public void setHotelCode(java.lang.String hotelCode) {
        this.hotelCode = hotelCode;
    }


    /**
     * Gets the preferences value for this JP_HotelBookingInfo.
     * 
     * @return preferences
     */
    public es.juniper.www.webservice._2007.JP_HotelPreference[] getPreferences() {
        return preferences;
    }


    /**
     * Sets the preferences value for this JP_HotelBookingInfo.
     * 
     * @param preferences
     */
    public void setPreferences(es.juniper.www.webservice._2007.JP_HotelPreference[] preferences) {
        this.preferences = preferences;
    }


    /**
     * Gets the start value for this JP_HotelBookingInfo.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_HotelBookingInfo.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_HotelBookingInfo.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_HotelBookingInfo.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelBookingInfo)) return false;
        JP_HotelBookingInfo other = (JP_HotelBookingInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.packageContracts==null && other.getPackageContracts()==null) || 
             (this.packageContracts!=null &&
              this.packageContracts.equals(other.getPackageContracts()))) &&
            ((this.hotelCode==null && other.getHotelCode()==null) || 
             (this.hotelCode!=null &&
              this.hotelCode.equals(other.getHotelCode()))) &&
            ((this.preferences==null && other.getPreferences()==null) || 
             (this.preferences!=null &&
              java.util.Arrays.equals(this.preferences, other.getPreferences()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd())));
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
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getPackageContracts() != null) {
            _hashCode += getPackageContracts().hashCode();
        }
        if (getHotelCode() != null) {
            _hashCode += getHotelCode().hashCode();
        }
        if (getPreferences() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPreferences());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPreferences(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelBookingInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBookingInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageContracts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageContracts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContracts"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("preferences");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Preferences"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelPreference"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Preference"));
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
