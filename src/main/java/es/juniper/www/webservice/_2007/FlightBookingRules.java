/**
 * FlightBookingRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class FlightBookingRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FlightBookingRulesRQ flightBookingRulesRQ;

    public FlightBookingRules() {
    }

    public FlightBookingRules(
           es.juniper.www.webservice._2007.JP_FlightBookingRulesRQ flightBookingRulesRQ) {
           this.flightBookingRulesRQ = flightBookingRulesRQ;
    }


    /**
     * Gets the flightBookingRulesRQ value for this FlightBookingRules.
     * 
     * @return flightBookingRulesRQ
     */
    public es.juniper.www.webservice._2007.JP_FlightBookingRulesRQ getFlightBookingRulesRQ() {
        return flightBookingRulesRQ;
    }


    /**
     * Sets the flightBookingRulesRQ value for this FlightBookingRules.
     * 
     * @param flightBookingRulesRQ
     */
    public void setFlightBookingRulesRQ(es.juniper.www.webservice._2007.JP_FlightBookingRulesRQ flightBookingRulesRQ) {
        this.flightBookingRulesRQ = flightBookingRulesRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightBookingRules)) return false;
        FlightBookingRules other = (FlightBookingRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.flightBookingRulesRQ==null && other.getFlightBookingRulesRQ()==null) || 
             (this.flightBookingRulesRQ!=null &&
              this.flightBookingRulesRQ.equals(other.getFlightBookingRulesRQ())));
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
        if (getFlightBookingRulesRQ() != null) {
            _hashCode += getFlightBookingRulesRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FlightBookingRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightBookingRules"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightBookingRulesRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightBookingRulesRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesRQ"));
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
