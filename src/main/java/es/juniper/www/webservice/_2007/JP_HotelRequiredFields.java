/**
 * JP_HotelRequiredFields.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelRequiredFields  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelBooking hotelBooking;

    public JP_HotelRequiredFields() {
    }

    public JP_HotelRequiredFields(
           es.juniper.www.webservice._2007.JP_HotelBooking hotelBooking) {
           this.hotelBooking = hotelBooking;
    }


    /**
     * Gets the hotelBooking value for this JP_HotelRequiredFields.
     * 
     * @return hotelBooking
     */
    public es.juniper.www.webservice._2007.JP_HotelBooking getHotelBooking() {
        return hotelBooking;
    }


    /**
     * Sets the hotelBooking value for this JP_HotelRequiredFields.
     * 
     * @param hotelBooking
     */
    public void setHotelBooking(es.juniper.www.webservice._2007.JP_HotelBooking hotelBooking) {
        this.hotelBooking = hotelBooking;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelRequiredFields)) return false;
        JP_HotelRequiredFields other = (JP_HotelRequiredFields) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelBooking==null && other.getHotelBooking()==null) || 
             (this.hotelBooking!=null &&
              this.hotelBooking.equals(other.getHotelBooking())));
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
        if (getHotelBooking() != null) {
            _hashCode += getHotelBooking().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelRequiredFields.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRequiredFields"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelBooking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelBooking"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelBooking"));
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
