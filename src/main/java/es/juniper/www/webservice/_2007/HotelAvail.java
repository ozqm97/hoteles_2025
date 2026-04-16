/**
 * HotelAvail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class HotelAvail  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelAvail hotelAvailRQ;

    public HotelAvail() {
    }

    public HotelAvail(
           es.juniper.www.webservice._2007.JP_HotelAvail hotelAvailRQ) {
           this.hotelAvailRQ = hotelAvailRQ;
    }


    /**
     * Gets the hotelAvailRQ value for this HotelAvail.
     * 
     * @return hotelAvailRQ
     */
    public es.juniper.www.webservice._2007.JP_HotelAvail getHotelAvailRQ() {
        return hotelAvailRQ;
    }


    /**
     * Sets the hotelAvailRQ value for this HotelAvail.
     * 
     * @param hotelAvailRQ
     */
    public void setHotelAvailRQ(es.juniper.www.webservice._2007.JP_HotelAvail hotelAvailRQ) {
        this.hotelAvailRQ = hotelAvailRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelAvail)) return false;
        HotelAvail other = (HotelAvail) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelAvailRQ==null && other.getHotelAvailRQ()==null) || 
             (this.hotelAvailRQ!=null &&
              this.hotelAvailRQ.equals(other.getHotelAvailRQ())));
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
        if (getHotelAvailRQ() != null) {
            _hashCode += getHotelAvailRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelAvail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelAvail"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelAvailRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelAvailRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAvail"));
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
