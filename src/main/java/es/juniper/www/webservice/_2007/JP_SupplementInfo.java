/**
 * JP_SupplementInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SupplementInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo;

    private es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin;

    private es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination;

    private es.juniper.www.webservice._2007.JP_TransferOrigin origin;

    private es.juniper.www.webservice._2007.JP_TransferDestination destination;

    private es.juniper.www.webservice._2007.JP_HotelService hotelService;

    private int code;  // attribute

    public JP_SupplementInfo() {
    }

    public JP_SupplementInfo(
           es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo,
           es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin,
           es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination,
           es.juniper.www.webservice._2007.JP_TransferOrigin origin,
           es.juniper.www.webservice._2007.JP_TransferDestination destination,
           es.juniper.www.webservice._2007.JP_HotelService hotelService,
           int code) {
           this.meetingPointInfo = meetingPointInfo;
           this.flightInfoOrigin = flightInfoOrigin;
           this.flightInfoDestination = flightInfoDestination;
           this.origin = origin;
           this.destination = destination;
           this.hotelService = hotelService;
           this.code = code;
    }


    /**
     * Gets the meetingPointInfo value for this JP_SupplementInfo.
     * 
     * @return meetingPointInfo
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointInfo getMeetingPointInfo() {
        return meetingPointInfo;
    }


    /**
     * Sets the meetingPointInfo value for this JP_SupplementInfo.
     * 
     * @param meetingPointInfo
     */
    public void setMeetingPointInfo(es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo) {
        this.meetingPointInfo = meetingPointInfo;
    }


    /**
     * Gets the flightInfoOrigin value for this JP_SupplementInfo.
     * 
     * @return flightInfoOrigin
     */
    public es.juniper.www.webservice._2007.JP_FlightInfoService getFlightInfoOrigin() {
        return flightInfoOrigin;
    }


    /**
     * Sets the flightInfoOrigin value for this JP_SupplementInfo.
     * 
     * @param flightInfoOrigin
     */
    public void setFlightInfoOrigin(es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin) {
        this.flightInfoOrigin = flightInfoOrigin;
    }


    /**
     * Gets the flightInfoDestination value for this JP_SupplementInfo.
     * 
     * @return flightInfoDestination
     */
    public es.juniper.www.webservice._2007.JP_FlightInfoService getFlightInfoDestination() {
        return flightInfoDestination;
    }


    /**
     * Sets the flightInfoDestination value for this JP_SupplementInfo.
     * 
     * @param flightInfoDestination
     */
    public void setFlightInfoDestination(es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination) {
        this.flightInfoDestination = flightInfoDestination;
    }


    /**
     * Gets the origin value for this JP_SupplementInfo.
     * 
     * @return origin
     */
    public es.juniper.www.webservice._2007.JP_TransferOrigin getOrigin() {
        return origin;
    }


    /**
     * Sets the origin value for this JP_SupplementInfo.
     * 
     * @param origin
     */
    public void setOrigin(es.juniper.www.webservice._2007.JP_TransferOrigin origin) {
        this.origin = origin;
    }


    /**
     * Gets the destination value for this JP_SupplementInfo.
     * 
     * @return destination
     */
    public es.juniper.www.webservice._2007.JP_TransferDestination getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this JP_SupplementInfo.
     * 
     * @param destination
     */
    public void setDestination(es.juniper.www.webservice._2007.JP_TransferDestination destination) {
        this.destination = destination;
    }


    /**
     * Gets the hotelService value for this JP_SupplementInfo.
     * 
     * @return hotelService
     */
    public es.juniper.www.webservice._2007.JP_HotelService getHotelService() {
        return hotelService;
    }


    /**
     * Sets the hotelService value for this JP_SupplementInfo.
     * 
     * @param hotelService
     */
    public void setHotelService(es.juniper.www.webservice._2007.JP_HotelService hotelService) {
        this.hotelService = hotelService;
    }


    /**
     * Gets the code value for this JP_SupplementInfo.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_SupplementInfo.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SupplementInfo)) return false;
        JP_SupplementInfo other = (JP_SupplementInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.meetingPointInfo==null && other.getMeetingPointInfo()==null) || 
             (this.meetingPointInfo!=null &&
              this.meetingPointInfo.equals(other.getMeetingPointInfo()))) &&
            ((this.flightInfoOrigin==null && other.getFlightInfoOrigin()==null) || 
             (this.flightInfoOrigin!=null &&
              this.flightInfoOrigin.equals(other.getFlightInfoOrigin()))) &&
            ((this.flightInfoDestination==null && other.getFlightInfoDestination()==null) || 
             (this.flightInfoDestination!=null &&
              this.flightInfoDestination.equals(other.getFlightInfoDestination()))) &&
            ((this.origin==null && other.getOrigin()==null) || 
             (this.origin!=null &&
              this.origin.equals(other.getOrigin()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.hotelService==null && other.getHotelService()==null) || 
             (this.hotelService!=null &&
              this.hotelService.equals(other.getHotelService()))) &&
            this.code == other.getCode();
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
        if (getMeetingPointInfo() != null) {
            _hashCode += getMeetingPointInfo().hashCode();
        }
        if (getFlightInfoOrigin() != null) {
            _hashCode += getFlightInfoOrigin().hashCode();
        }
        if (getFlightInfoDestination() != null) {
            _hashCode += getFlightInfoDestination().hashCode();
        }
        if (getOrigin() != null) {
            _hashCode += getOrigin().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getHotelService() != null) {
            _hashCode += getHotelService().hashCode();
        }
        _hashCode += getCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SupplementInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPointInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointInfo"));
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
        elemField.setFieldName("origin");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origin"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferOrigin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferDestination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelService");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelService"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelService"));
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
