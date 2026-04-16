/**
 * InsuranceBooking.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class InsuranceBooking  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBookingRQ;

    public InsuranceBooking() {
    }

    public InsuranceBooking(
           es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBookingRQ) {
           this.insuranceBookingRQ = insuranceBookingRQ;
    }


    /**
     * Gets the insuranceBookingRQ value for this InsuranceBooking.
     * 
     * @return insuranceBookingRQ
     */
    public es.juniper.www.webservice._2007.JP_InsuranceBooking getInsuranceBookingRQ() {
        return insuranceBookingRQ;
    }


    /**
     * Sets the insuranceBookingRQ value for this InsuranceBooking.
     * 
     * @param insuranceBookingRQ
     */
    public void setInsuranceBookingRQ(es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBookingRQ) {
        this.insuranceBookingRQ = insuranceBookingRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof InsuranceBooking)) return false;
        InsuranceBooking other = (InsuranceBooking) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.insuranceBookingRQ==null && other.getInsuranceBookingRQ()==null) || 
             (this.insuranceBookingRQ!=null &&
              this.insuranceBookingRQ.equals(other.getInsuranceBookingRQ())));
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
        if (getInsuranceBookingRQ() != null) {
            _hashCode += getInsuranceBookingRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(InsuranceBooking.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">InsuranceBooking"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("insuranceBookingRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceBookingRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceBooking"));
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
