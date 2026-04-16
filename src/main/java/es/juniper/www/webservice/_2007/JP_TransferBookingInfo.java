/**
 * JP_TransferBookingInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferBookingInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_TransferOrigin origin;

    private es.juniper.www.webservice._2007.JP_TransferDestination destination;

    private es.juniper.www.webservice._2007.JP_HotelService hotelService;

    private es.juniper.www.webservice._2007.JP_Language language;

    private java.lang.String ICode;  // attribute

    private es.juniper.www.webservice._2007.JP_RouteType route;  // attribute

    public JP_TransferBookingInfo() {
    }

    public JP_TransferBookingInfo(
           es.juniper.www.webservice._2007.JP_TransferOrigin origin,
           es.juniper.www.webservice._2007.JP_TransferDestination destination,
           es.juniper.www.webservice._2007.JP_HotelService hotelService,
           es.juniper.www.webservice._2007.JP_Language language,
           java.lang.String ICode,
           es.juniper.www.webservice._2007.JP_RouteType route) {
           this.origin = origin;
           this.destination = destination;
           this.hotelService = hotelService;
           this.language = language;
           this.ICode = ICode;
           this.route = route;
    }


    /**
     * Gets the origin value for this JP_TransferBookingInfo.
     * 
     * @return origin
     */
    public es.juniper.www.webservice._2007.JP_TransferOrigin getOrigin() {
        return origin;
    }


    /**
     * Sets the origin value for this JP_TransferBookingInfo.
     * 
     * @param origin
     */
    public void setOrigin(es.juniper.www.webservice._2007.JP_TransferOrigin origin) {
        this.origin = origin;
    }


    /**
     * Gets the destination value for this JP_TransferBookingInfo.
     * 
     * @return destination
     */
    public es.juniper.www.webservice._2007.JP_TransferDestination getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this JP_TransferBookingInfo.
     * 
     * @param destination
     */
    public void setDestination(es.juniper.www.webservice._2007.JP_TransferDestination destination) {
        this.destination = destination;
    }


    /**
     * Gets the hotelService value for this JP_TransferBookingInfo.
     * 
     * @return hotelService
     */
    public es.juniper.www.webservice._2007.JP_HotelService getHotelService() {
        return hotelService;
    }


    /**
     * Sets the hotelService value for this JP_TransferBookingInfo.
     * 
     * @param hotelService
     */
    public void setHotelService(es.juniper.www.webservice._2007.JP_HotelService hotelService) {
        this.hotelService = hotelService;
    }


    /**
     * Gets the language value for this JP_TransferBookingInfo.
     * 
     * @return language
     */
    public es.juniper.www.webservice._2007.JP_Language getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_TransferBookingInfo.
     * 
     * @param language
     */
    public void setLanguage(es.juniper.www.webservice._2007.JP_Language language) {
        this.language = language;
    }


    /**
     * Gets the ICode value for this JP_TransferBookingInfo.
     * 
     * @return ICode
     */
    public java.lang.String getICode() {
        return ICode;
    }


    /**
     * Sets the ICode value for this JP_TransferBookingInfo.
     * 
     * @param ICode
     */
    public void setICode(java.lang.String ICode) {
        this.ICode = ICode;
    }


    /**
     * Gets the route value for this JP_TransferBookingInfo.
     * 
     * @return route
     */
    public es.juniper.www.webservice._2007.JP_RouteType getRoute() {
        return route;
    }


    /**
     * Sets the route value for this JP_TransferBookingInfo.
     * 
     * @param route
     */
    public void setRoute(es.juniper.www.webservice._2007.JP_RouteType route) {
        this.route = route;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferBookingInfo)) return false;
        JP_TransferBookingInfo other = (JP_TransferBookingInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.origin==null && other.getOrigin()==null) || 
             (this.origin!=null &&
              this.origin.equals(other.getOrigin()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.hotelService==null && other.getHotelService()==null) || 
             (this.hotelService!=null &&
              this.hotelService.equals(other.getHotelService()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage()))) &&
            ((this.ICode==null && other.getICode()==null) || 
             (this.ICode!=null &&
              this.ICode.equals(other.getICode()))) &&
            ((this.route==null && other.getRoute()==null) || 
             (this.route!=null &&
              this.route.equals(other.getRoute())));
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
        if (getOrigin() != null) {
            _hashCode += getOrigin().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getHotelService() != null) {
            _hashCode += getHotelService().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        if (getICode() != null) {
            _hashCode += getICode().hashCode();
        }
        if (getRoute() != null) {
            _hashCode += getRoute().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TransferBookingInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBookingInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ICode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ICode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("route");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Route"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
