/**
 * JP_InsuranceRequiredFields.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_InsuranceRequiredFields  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBooking;

    public JP_InsuranceRequiredFields() {
    }

    public JP_InsuranceRequiredFields(
           es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBooking) {
           this.insuranceBooking = insuranceBooking;
    }


    /**
     * Gets the insuranceBooking value for this JP_InsuranceRequiredFields.
     * 
     * @return insuranceBooking
     */
    public es.juniper.www.webservice._2007.JP_InsuranceBooking getInsuranceBooking() {
        return insuranceBooking;
    }


    /**
     * Sets the insuranceBooking value for this JP_InsuranceRequiredFields.
     * 
     * @param insuranceBooking
     */
    public void setInsuranceBooking(es.juniper.www.webservice._2007.JP_InsuranceBooking insuranceBooking) {
        this.insuranceBooking = insuranceBooking;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_InsuranceRequiredFields)) return false;
        JP_InsuranceRequiredFields other = (JP_InsuranceRequiredFields) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.insuranceBooking==null && other.getInsuranceBooking()==null) || 
             (this.insuranceBooking!=null &&
              this.insuranceBooking.equals(other.getInsuranceBooking())));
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
        if (getInsuranceBooking() != null) {
            _hashCode += getInsuranceBooking().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_InsuranceRequiredFields.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceRequiredFields"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("insuranceBooking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceBooking"));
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
