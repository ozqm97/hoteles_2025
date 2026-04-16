/**
 * FlightInterfaceInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FlightInterfaceInfo  extends org.tempuri.InterfaceInfo  implements java.io.Serializable {
    private org.tempuri.Pseudocode pseudoCode;

    private int timeout;

    private org.tempuri.FlightInterfaces type;

    public FlightInterfaceInfo() {
    }

    public FlightInterfaceInfo(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.HotelInterfaceType interfaceType,
           org.tempuri.Pseudocode pseudoCode,
           int timeout,
           org.tempuri.FlightInterfaces type) {
        super(
            id,
            name,
            description,
            interfaceType);
        this.pseudoCode = pseudoCode;
        this.timeout = timeout;
        this.type = type;
    }


    /**
     * Gets the pseudoCode value for this FlightInterfaceInfo.
     * 
     * @return pseudoCode
     */
    public org.tempuri.Pseudocode getPseudoCode() {
        return pseudoCode;
    }


    /**
     * Sets the pseudoCode value for this FlightInterfaceInfo.
     * 
     * @param pseudoCode
     */
    public void setPseudoCode(org.tempuri.Pseudocode pseudoCode) {
        this.pseudoCode = pseudoCode;
    }


    /**
     * Gets the timeout value for this FlightInterfaceInfo.
     * 
     * @return timeout
     */
    public int getTimeout() {
        return timeout;
    }


    /**
     * Sets the timeout value for this FlightInterfaceInfo.
     * 
     * @param timeout
     */
    public void setTimeout(int timeout) {
        this.timeout = timeout;
    }


    /**
     * Gets the type value for this FlightInterfaceInfo.
     * 
     * @return type
     */
    public org.tempuri.FlightInterfaces getType() {
        return type;
    }


    /**
     * Sets the type value for this FlightInterfaceInfo.
     * 
     * @param type
     */
    public void setType(org.tempuri.FlightInterfaces type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FlightInterfaceInfo)) return false;
        FlightInterfaceInfo other = (FlightInterfaceInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.pseudoCode==null && other.getPseudoCode()==null) || 
             (this.pseudoCode!=null &&
              this.pseudoCode.equals(other.getPseudoCode()))) &&
            this.timeout == other.getTimeout() &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getPseudoCode() != null) {
            _hashCode += getPseudoCode().hashCode();
        }
        _hashCode += getTimeout();
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FlightInterfaceInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightInterfaceInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pseudoCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PseudoCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Pseudocode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("timeout");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Timeout"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("type");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Type"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FlightInterfaces"));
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
