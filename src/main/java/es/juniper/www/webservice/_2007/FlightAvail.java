/**
 * FlightAvail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class FlightAvail  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FlightAvail flightAvailRQ;

    public FlightAvail() {
    }

    public FlightAvail(
           es.juniper.www.webservice._2007.JP_FlightAvail flightAvailRQ) {
           this.flightAvailRQ = flightAvailRQ;
    }


    /**
     * Gets the flightAvailRQ value for this FlightAvail.
     * 
     * @return flightAvailRQ
     */
    public es.juniper.www.webservice._2007.JP_FlightAvail getFlightAvailRQ() {
        return flightAvailRQ;
    }


    /**
     * Sets the flightAvailRQ value for this FlightAvail.
     * 
     * @param flightAvailRQ
     */
    public void setFlightAvailRQ(es.juniper.www.webservice._2007.JP_FlightAvail flightAvailRQ) {
        this.flightAvailRQ = flightAvailRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightAvail)) return false;
        FlightAvail other = (FlightAvail) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.flightAvailRQ==null && other.getFlightAvailRQ()==null) || 
             (this.flightAvailRQ!=null &&
              this.flightAvailRQ.equals(other.getFlightAvailRQ())));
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
        if (getFlightAvailRQ() != null) {
            _hashCode += getFlightAvailRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FlightAvail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">FlightAvail"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightAvailRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightAvailRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightAvail"));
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
