/**
 * JP_VisaBookingInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_VisaBookingInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PriceRange priceRange;

    private es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin;

    private es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination;

    private es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo;

    private es.juniper.www.webservice._2007.JP_Language language;

    public JP_VisaBookingInfo() {
    }

    public JP_VisaBookingInfo(
           es.juniper.www.webservice._2007.JP_PriceRange priceRange,
           es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin,
           es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination,
           es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo,
           es.juniper.www.webservice._2007.JP_Language language) {
           this.priceRange = priceRange;
           this.flightInfoOrigin = flightInfoOrigin;
           this.flightInfoDestination = flightInfoDestination;
           this.meetingPointInfo = meetingPointInfo;
           this.language = language;
    }


    /**
     * Gets the priceRange value for this JP_VisaBookingInfo.
     * 
     * @return priceRange
     */
    public es.juniper.www.webservice._2007.JP_PriceRange getPriceRange() {
        return priceRange;
    }


    /**
     * Sets the priceRange value for this JP_VisaBookingInfo.
     * 
     * @param priceRange
     */
    public void setPriceRange(es.juniper.www.webservice._2007.JP_PriceRange priceRange) {
        this.priceRange = priceRange;
    }


    /**
     * Gets the flightInfoOrigin value for this JP_VisaBookingInfo.
     * 
     * @return flightInfoOrigin
     */
    public es.juniper.www.webservice._2007.JP_FlightInfoService getFlightInfoOrigin() {
        return flightInfoOrigin;
    }


    /**
     * Sets the flightInfoOrigin value for this JP_VisaBookingInfo.
     * 
     * @param flightInfoOrigin
     */
    public void setFlightInfoOrigin(es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin) {
        this.flightInfoOrigin = flightInfoOrigin;
    }


    /**
     * Gets the flightInfoDestination value for this JP_VisaBookingInfo.
     * 
     * @return flightInfoDestination
     */
    public es.juniper.www.webservice._2007.JP_FlightInfoService getFlightInfoDestination() {
        return flightInfoDestination;
    }


    /**
     * Sets the flightInfoDestination value for this JP_VisaBookingInfo.
     * 
     * @param flightInfoDestination
     */
    public void setFlightInfoDestination(es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination) {
        this.flightInfoDestination = flightInfoDestination;
    }


    /**
     * Gets the meetingPointInfo value for this JP_VisaBookingInfo.
     * 
     * @return meetingPointInfo
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointInfo getMeetingPointInfo() {
        return meetingPointInfo;
    }


    /**
     * Sets the meetingPointInfo value for this JP_VisaBookingInfo.
     * 
     * @param meetingPointInfo
     */
    public void setMeetingPointInfo(es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo) {
        this.meetingPointInfo = meetingPointInfo;
    }


    /**
     * Gets the language value for this JP_VisaBookingInfo.
     * 
     * @return language
     */
    public es.juniper.www.webservice._2007.JP_Language getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_VisaBookingInfo.
     * 
     * @param language
     */
    public void setLanguage(es.juniper.www.webservice._2007.JP_Language language) {
        this.language = language;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_VisaBookingInfo)) return false;
        JP_VisaBookingInfo other = (JP_VisaBookingInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.priceRange==null && other.getPriceRange()==null) || 
             (this.priceRange!=null &&
              this.priceRange.equals(other.getPriceRange()))) &&
            ((this.flightInfoOrigin==null && other.getFlightInfoOrigin()==null) || 
             (this.flightInfoOrigin!=null &&
              this.flightInfoOrigin.equals(other.getFlightInfoOrigin()))) &&
            ((this.flightInfoDestination==null && other.getFlightInfoDestination()==null) || 
             (this.flightInfoDestination!=null &&
              this.flightInfoDestination.equals(other.getFlightInfoDestination()))) &&
            ((this.meetingPointInfo==null && other.getMeetingPointInfo()==null) || 
             (this.meetingPointInfo!=null &&
              this.meetingPointInfo.equals(other.getMeetingPointInfo()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage())));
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
        if (getPriceRange() != null) {
            _hashCode += getPriceRange().hashCode();
        }
        if (getFlightInfoOrigin() != null) {
            _hashCode += getFlightInfoOrigin().hashCode();
        }
        if (getFlightInfoDestination() != null) {
            _hashCode += getFlightInfoDestination().hashCode();
        }
        if (getMeetingPointInfo() != null) {
            _hashCode += getMeetingPointInfo().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_VisaBookingInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaBookingInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("priceRange");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PriceRange"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceRange"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightInfoOrigin");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightInfoOrigin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightInfoService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightInfoDestination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightInfoDestination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightInfoService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPointInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("language");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Language"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Language"));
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
