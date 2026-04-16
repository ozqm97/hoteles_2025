/**
 * AirlinesResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AirlinesResponse  implements java.io.Serializable {
    private org.tempuri.Airline[] airlines;

    private org.tempuri.Error error;

    public AirlinesResponse() {
    }

    public AirlinesResponse(
           org.tempuri.Airline[] airlines,
           org.tempuri.Error error) {
           this.airlines = airlines;
           this.error = error;
    }


    /**
     * Gets the airlines value for this AirlinesResponse.
     * 
     * @return airlines
     */
    public org.tempuri.Airline[] getAirlines() {
        return airlines;
    }


    /**
     * Sets the airlines value for this AirlinesResponse.
     * 
     * @param airlines
     */
    public void setAirlines(org.tempuri.Airline[] airlines) {
        this.airlines = airlines;
    }


    /**
     * Gets the error value for this AirlinesResponse.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this AirlinesResponse.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AirlinesResponse)) return false;
        AirlinesResponse other = (AirlinesResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.airlines==null && other.getAirlines()==null) || 
             (this.airlines!=null &&
              java.util.Arrays.equals(this.airlines, other.getAirlines()))) &&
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
        if (getAirlines() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAirlines());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAirlines(), i);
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
        new org.apache.axis.description.TypeDesc(AirlinesResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AirlinesResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airlines");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airlines"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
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
