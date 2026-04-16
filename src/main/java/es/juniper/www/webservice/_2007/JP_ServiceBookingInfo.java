/**
 * JP_ServiceBookingInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceBookingInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo;

    private es.juniper.www.webservice._2007.JP_SupplementInfo[] supplementsInfo;

    private java.lang.String groundHandlingComments;

    private es.juniper.www.webservice._2007.JP_HotelService hotelService;

    private es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin;

    private es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination;

    private es.juniper.www.webservice._2007.JP_Language language;

    private java.lang.String voucherInfo;

    private java.lang.String ICode;  // attribute

    public JP_ServiceBookingInfo() {
    }

    public JP_ServiceBookingInfo(
           es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo,
           es.juniper.www.webservice._2007.JP_SupplementInfo[] supplementsInfo,
           java.lang.String groundHandlingComments,
           es.juniper.www.webservice._2007.JP_HotelService hotelService,
           es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin,
           es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination,
           es.juniper.www.webservice._2007.JP_Language language,
           java.lang.String voucherInfo,
           java.lang.String ICode) {
           this.meetingPointInfo = meetingPointInfo;
           this.supplementsInfo = supplementsInfo;
           this.groundHandlingComments = groundHandlingComments;
           this.hotelService = hotelService;
           this.flightInfoOrigin = flightInfoOrigin;
           this.flightInfoDestination = flightInfoDestination;
           this.language = language;
           this.voucherInfo = voucherInfo;
           this.ICode = ICode;
    }


    /**
     * Gets the meetingPointInfo value for this JP_ServiceBookingInfo.
     * 
     * @return meetingPointInfo
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointInfo getMeetingPointInfo() {
        return meetingPointInfo;
    }


    /**
     * Sets the meetingPointInfo value for this JP_ServiceBookingInfo.
     * 
     * @param meetingPointInfo
     */
    public void setMeetingPointInfo(es.juniper.www.webservice._2007.JP_MeetingPointInfo meetingPointInfo) {
        this.meetingPointInfo = meetingPointInfo;
    }


    /**
     * Gets the supplementsInfo value for this JP_ServiceBookingInfo.
     * 
     * @return supplementsInfo
     */
    public es.juniper.www.webservice._2007.JP_SupplementInfo[] getSupplementsInfo() {
        return supplementsInfo;
    }


    /**
     * Sets the supplementsInfo value for this JP_ServiceBookingInfo.
     * 
     * @param supplementsInfo
     */
    public void setSupplementsInfo(es.juniper.www.webservice._2007.JP_SupplementInfo[] supplementsInfo) {
        this.supplementsInfo = supplementsInfo;
    }


    /**
     * Gets the groundHandlingComments value for this JP_ServiceBookingInfo.
     * 
     * @return groundHandlingComments
     */
    public java.lang.String getGroundHandlingComments() {
        return groundHandlingComments;
    }


    /**
     * Sets the groundHandlingComments value for this JP_ServiceBookingInfo.
     * 
     * @param groundHandlingComments
     */
    public void setGroundHandlingComments(java.lang.String groundHandlingComments) {
        this.groundHandlingComments = groundHandlingComments;
    }


    /**
     * Gets the hotelService value for this JP_ServiceBookingInfo.
     * 
     * @return hotelService
     */
    public es.juniper.www.webservice._2007.JP_HotelService getHotelService() {
        return hotelService;
    }


    /**
     * Sets the hotelService value for this JP_ServiceBookingInfo.
     * 
     * @param hotelService
     */
    public void setHotelService(es.juniper.www.webservice._2007.JP_HotelService hotelService) {
        this.hotelService = hotelService;
    }


    /**
     * Gets the flightInfoOrigin value for this JP_ServiceBookingInfo.
     * 
     * @return flightInfoOrigin
     */
    public es.juniper.www.webservice._2007.JP_FlightInfoService getFlightInfoOrigin() {
        return flightInfoOrigin;
    }


    /**
     * Sets the flightInfoOrigin value for this JP_ServiceBookingInfo.
     * 
     * @param flightInfoOrigin
     */
    public void setFlightInfoOrigin(es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoOrigin) {
        this.flightInfoOrigin = flightInfoOrigin;
    }


    /**
     * Gets the flightInfoDestination value for this JP_ServiceBookingInfo.
     * 
     * @return flightInfoDestination
     */
    public es.juniper.www.webservice._2007.JP_FlightInfoService getFlightInfoDestination() {
        return flightInfoDestination;
    }


    /**
     * Sets the flightInfoDestination value for this JP_ServiceBookingInfo.
     * 
     * @param flightInfoDestination
     */
    public void setFlightInfoDestination(es.juniper.www.webservice._2007.JP_FlightInfoService flightInfoDestination) {
        this.flightInfoDestination = flightInfoDestination;
    }


    /**
     * Gets the language value for this JP_ServiceBookingInfo.
     * 
     * @return language
     */
    public es.juniper.www.webservice._2007.JP_Language getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_ServiceBookingInfo.
     * 
     * @param language
     */
    public void setLanguage(es.juniper.www.webservice._2007.JP_Language language) {
        this.language = language;
    }


    /**
     * Gets the voucherInfo value for this JP_ServiceBookingInfo.
     * 
     * @return voucherInfo
     */
    public java.lang.String getVoucherInfo() {
        return voucherInfo;
    }


    /**
     * Sets the voucherInfo value for this JP_ServiceBookingInfo.
     * 
     * @param voucherInfo
     */
    public void setVoucherInfo(java.lang.String voucherInfo) {
        this.voucherInfo = voucherInfo;
    }


    /**
     * Gets the ICode value for this JP_ServiceBookingInfo.
     * 
     * @return ICode
     */
    public java.lang.String getICode() {
        return ICode;
    }


    /**
     * Sets the ICode value for this JP_ServiceBookingInfo.
     * 
     * @param ICode
     */
    public void setICode(java.lang.String ICode) {
        this.ICode = ICode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceBookingInfo)) return false;
        JP_ServiceBookingInfo other = (JP_ServiceBookingInfo) obj;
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
            ((this.supplementsInfo==null && other.getSupplementsInfo()==null) || 
             (this.supplementsInfo!=null &&
              java.util.Arrays.equals(this.supplementsInfo, other.getSupplementsInfo()))) &&
            ((this.groundHandlingComments==null && other.getGroundHandlingComments()==null) || 
             (this.groundHandlingComments!=null &&
              this.groundHandlingComments.equals(other.getGroundHandlingComments()))) &&
            ((this.hotelService==null && other.getHotelService()==null) || 
             (this.hotelService!=null &&
              this.hotelService.equals(other.getHotelService()))) &&
            ((this.flightInfoOrigin==null && other.getFlightInfoOrigin()==null) || 
             (this.flightInfoOrigin!=null &&
              this.flightInfoOrigin.equals(other.getFlightInfoOrigin()))) &&
            ((this.flightInfoDestination==null && other.getFlightInfoDestination()==null) || 
             (this.flightInfoDestination!=null &&
              this.flightInfoDestination.equals(other.getFlightInfoDestination()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage()))) &&
            ((this.voucherInfo==null && other.getVoucherInfo()==null) || 
             (this.voucherInfo!=null &&
              this.voucherInfo.equals(other.getVoucherInfo()))) &&
            ((this.ICode==null && other.getICode()==null) || 
             (this.ICode!=null &&
              this.ICode.equals(other.getICode())));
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
        if (getSupplementsInfo() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSupplementsInfo());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSupplementsInfo(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getGroundHandlingComments() != null) {
            _hashCode += getGroundHandlingComments().hashCode();
        }
        if (getHotelService() != null) {
            _hashCode += getHotelService().hashCode();
        }
        if (getFlightInfoOrigin() != null) {
            _hashCode += getFlightInfoOrigin().hashCode();
        }
        if (getFlightInfoDestination() != null) {
            _hashCode += getFlightInfoDestination().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        if (getVoucherInfo() != null) {
            _hashCode += getVoucherInfo().hashCode();
        }
        if (getICode() != null) {
            _hashCode += getICode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceBookingInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ICode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ICode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPointInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplementsInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementsInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SupplementInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementInfo"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("groundHandlingComments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "GroundHandlingComments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
        elemField.setFieldName("language");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Language"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Language"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("voucherInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VoucherInfo"));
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
