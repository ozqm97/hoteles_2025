/**
 * JP_CruiseRequiredFields.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseRequiredFields  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBooking;

    public JP_CruiseRequiredFields() {
    }

    public JP_CruiseRequiredFields(
           es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBooking) {
           this.cruiseBooking = cruiseBooking;
    }


    /**
     * Gets the cruiseBooking value for this JP_CruiseRequiredFields.
     * 
     * @return cruiseBooking
     */
    public es.juniper.www.webservice._2007.JP_CruiseBooking getCruiseBooking() {
        return cruiseBooking;
    }


    /**
     * Sets the cruiseBooking value for this JP_CruiseRequiredFields.
     * 
     * @param cruiseBooking
     */
    public void setCruiseBooking(es.juniper.www.webservice._2007.JP_CruiseBooking cruiseBooking) {
        this.cruiseBooking = cruiseBooking;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseRequiredFields)) return false;
        JP_CruiseRequiredFields other = (JP_CruiseRequiredFields) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cruiseBooking==null && other.getCruiseBooking()==null) || 
             (this.cruiseBooking!=null &&
              this.cruiseBooking.equals(other.getCruiseBooking())));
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
        if (getCruiseBooking() != null) {
            _hashCode += getCruiseBooking().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseRequiredFields.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseRequiredFields"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseBooking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseBooking"));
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
