/**
 * ServiceBooking.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ServiceBooking  implements java.io.Serializable {
    private org.tempuri.AncillaryBooking[] ancillaries;

    public ServiceBooking() {
    }

    public ServiceBooking(
           org.tempuri.AncillaryBooking[] ancillaries) {
           this.ancillaries = ancillaries;
    }


    /**
     * Gets the ancillaries value for this ServiceBooking.
     * 
     * @return ancillaries
     */
    public org.tempuri.AncillaryBooking[] getAncillaries() {
        return ancillaries;
    }


    /**
     * Sets the ancillaries value for this ServiceBooking.
     * 
     * @param ancillaries
     */
    public void setAncillaries(org.tempuri.AncillaryBooking[] ancillaries) {
        this.ancillaries = ancillaries;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ServiceBooking)) return false;
        ServiceBooking other = (ServiceBooking) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.ancillaries==null && other.getAncillaries()==null) || 
             (this.ancillaries!=null &&
              java.util.Arrays.equals(this.ancillaries, other.getAncillaries())));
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
        if (getAncillaries() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAncillaries());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAncillaries(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ServiceBooking.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceBooking"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ancillaries");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Ancillaries"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryBooking"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Ancillary"));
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
