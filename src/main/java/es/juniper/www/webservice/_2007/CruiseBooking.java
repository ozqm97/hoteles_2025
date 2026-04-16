/**
 * CruiseBooking.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class CruiseBooking  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBookingRQ;

    public CruiseBooking() {
    }

    public CruiseBooking(
           es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBookingRQ) {
           this.cruiseBookingRQ = cruiseBookingRQ;
    }


    /**
     * Gets the cruiseBookingRQ value for this CruiseBooking.
     * 
     * @return cruiseBookingRQ
     */
    public es.juniper.www.webservice._2007.JP_CruiseBooking getCruiseBookingRQ() {
        return cruiseBookingRQ;
    }


    /**
     * Sets the cruiseBookingRQ value for this CruiseBooking.
     * 
     * @param cruiseBookingRQ
     */
    public void setCruiseBookingRQ(es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBookingRQ) {
        this.cruiseBookingRQ = cruiseBookingRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CruiseBooking)) return false;
        CruiseBooking other = (CruiseBooking) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseBookingRQ==null && other.getCruiseBookingRQ()==null) || 
             (this.cruiseBookingRQ!=null &&
              this.cruiseBookingRQ.equals(other.getCruiseBookingRQ())));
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
        if (getCruiseBookingRQ() != null) {
            _hashCode += getCruiseBookingRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CruiseBooking.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">CruiseBooking"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseBookingRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseBookingRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseBooking"));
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
