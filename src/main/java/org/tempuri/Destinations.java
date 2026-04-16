/**
 * Destinations.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Destinations  implements java.io.Serializable {
    private org.tempuri.DestinationDetail[] destination;

    private org.tempuri.Error error;

    public Destinations() {
    }

    public Destinations(
           org.tempuri.DestinationDetail[] destination,
           org.tempuri.Error error) {
           this.destination = destination;
           this.error = error;
    }


    /**
     * Gets the destination value for this Destinations.
     * 
     * @return destination
     */
    public org.tempuri.DestinationDetail[] getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this Destinations.
     * 
     * @param destination
     */
    public void setDestination(org.tempuri.DestinationDetail[] destination) {
        this.destination = destination;
    }

    public org.tempuri.DestinationDetail getDestination(int i) {
        return this.destination[i];
    }

    public void setDestination(int i, org.tempuri.DestinationDetail _value) {
        this.destination[i] = _value;
    }


    /**
     * Gets the error value for this Destinations.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this Destinations.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Destinations)) return false;
        Destinations other = (Destinations) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              java.util.Arrays.equals(this.destination, other.getDestination()))) &&
            ((this.error==null && other.getError()==null) || 
             (this.error!=null &&
              this.error.equals(other.getError())));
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
        if (getDestination() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestination());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestination(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getError() != null) {
            _hashCode += getError().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Destinations.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Destinations"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DestinationDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("error");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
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
