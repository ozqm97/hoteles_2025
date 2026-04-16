/**
 * JP_FlightLocator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightLocator  implements java.io.Serializable {
    private java.lang.String reservationLocator;

    private es.juniper.www.webservice._2007.JP_TicketCommission commission;

    public JP_FlightLocator() {
    }

    public JP_FlightLocator(
           java.lang.String reservationLocator,
           es.juniper.www.webservice._2007.JP_TicketCommission commission) {
           this.reservationLocator = reservationLocator;
           this.commission = commission;
    }


    /**
     * Gets the reservationLocator value for this JP_FlightLocator.
     * 
     * @return reservationLocator
     */
    public java.lang.String getReservationLocator() {
        return reservationLocator;
    }


    /**
     * Sets the reservationLocator value for this JP_FlightLocator.
     * 
     * @param reservationLocator
     */
    public void setReservationLocator(java.lang.String reservationLocator) {
        this.reservationLocator = reservationLocator;
    }


    /**
     * Gets the commission value for this JP_FlightLocator.
     * 
     * @return commission
     */
    public es.juniper.www.webservice._2007.JP_TicketCommission getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this JP_FlightLocator.
     * 
     * @param commission
     */
    public void setCommission(es.juniper.www.webservice._2007.JP_TicketCommission commission) {
        this.commission = commission;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightLocator)) return false;
        JP_FlightLocator other = (JP_FlightLocator) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.reservationLocator==null && other.getReservationLocator()==null) || 
             (this.reservationLocator!=null &&
              this.reservationLocator.equals(other.getReservationLocator()))) &&
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission())));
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
        if (getReservationLocator() != null) {
            _hashCode += getReservationLocator().hashCode();
        }
        if (getCommission() != null) {
            _hashCode += getCommission().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightLocator.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightLocator"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reservationLocator");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReservationLocator"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Commission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TicketCommission"));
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
