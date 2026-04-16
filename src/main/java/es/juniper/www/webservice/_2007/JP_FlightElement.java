/**
 * JP_FlightElement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightElement  extends es.juniper.www.webservice._2007.JP_BaseElement  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FlightBookingInfo flightBookingInfo;

    public JP_FlightElement() {
    }

    public JP_FlightElement(
           java.lang.String elementId,
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           java.lang.String externalItemReference,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_CreditCardInfo creditCard,
           es.juniper.www.webservice._2007.JP_FlightBookingInfo flightBookingInfo) {
        super(
            elementId,
            bookingCode,
            externalItemReference,
            relPaxesDist,
            comments,
            creditCard);
        this.flightBookingInfo = flightBookingInfo;
    }


    /**
     * Gets the flightBookingInfo value for this JP_FlightElement.
     * 
     * @return flightBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_FlightBookingInfo getFlightBookingInfo() {
        return flightBookingInfo;
    }


    /**
     * Sets the flightBookingInfo value for this JP_FlightElement.
     * 
     * @param flightBookingInfo
     */
    public void setFlightBookingInfo(es.juniper.www.webservice._2007.JP_FlightBookingInfo flightBookingInfo) {
        this.flightBookingInfo = flightBookingInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightElement)) return false;
        JP_FlightElement other = (JP_FlightElement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.flightBookingInfo==null && other.getFlightBookingInfo()==null) || 
             (this.flightBookingInfo!=null &&
              this.flightBookingInfo.equals(other.getFlightBookingInfo())));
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
        if (getFlightBookingInfo() != null) {
            _hashCode += getFlightBookingInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightElement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightElement"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingInfo"));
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
