/**
 * JP_RentcarRequiredFields.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentcarRequiredFields  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarBooking rentacarBooking;

    public JP_RentcarRequiredFields() {
    }

    public JP_RentcarRequiredFields(
           es.juniper.www.webservice._2007.JP_RentacarBooking rentacarBooking) {
           this.rentacarBooking = rentacarBooking;
    }


    /**
     * Gets the rentacarBooking value for this JP_RentcarRequiredFields.
     * 
     * @return rentacarBooking
     */
    public es.juniper.www.webservice._2007.JP_RentacarBooking getRentacarBooking() {
        return rentacarBooking;
    }


    /**
     * Sets the rentacarBooking value for this JP_RentcarRequiredFields.
     * 
     * @param rentacarBooking
     */
    public void setRentacarBooking(es.juniper.www.webservice._2007.JP_RentacarBooking rentacarBooking) {
        this.rentacarBooking = rentacarBooking;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentcarRequiredFields)) return false;
        JP_RentcarRequiredFields other = (JP_RentcarRequiredFields) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarBooking==null && other.getRentacarBooking()==null) || 
             (this.rentacarBooking!=null &&
              this.rentacarBooking.equals(other.getRentacarBooking())));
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
        if (getRentacarBooking() != null) {
            _hashCode += getRentacarBooking().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentcarRequiredFields.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentcarRequiredFields"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarBooking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarBooking"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBooking"));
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
