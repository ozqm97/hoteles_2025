/**
 * TravelerProgramMembership.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class TravelerProgramMembership  implements java.io.Serializable {
    private org.tempuri.TravelerProgram travelerProgram;

    private java.lang.String number;  // attribute

    public TravelerProgramMembership() {
    }

    public TravelerProgramMembership(
    		java.lang.String number,
           org.tempuri.TravelerProgram travelerProgram
           ) {
           this.travelerProgram = travelerProgram;
           this.number = number;
    }


    /**
     * Gets the travelerProgram value for this TravelerProgramMembership.
     * 
     * @return travelerProgram
     */
    public org.tempuri.TravelerProgram getTravelerProgram() {
        return travelerProgram;
    }


    /**
     * Sets the travelerProgram value for this TravelerProgramMembership.
     * 
     * @param travelerProgram
     */
    public void setTravelerProgram(org.tempuri.TravelerProgram travelerProgram) {
        this.travelerProgram = travelerProgram;
    }


    /**
     * Gets the number value for this TravelerProgramMembership.
     * 
     * @return number
     */
    public java.lang.String getNumber() {
        return number;
    }


    /**
     * Sets the number value for this TravelerProgramMembership.
     * 
     * @param number
     */
    public void setNumber(java.lang.String number) {
        this.number = number;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TravelerProgramMembership)) return false;
        TravelerProgramMembership other = (TravelerProgramMembership) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.travelerProgram==null && other.getTravelerProgram()==null) || 
             (this.travelerProgram!=null &&
              this.travelerProgram.equals(other.getTravelerProgram()))) &&
            ((this.number==null && other.getNumber()==null) || 
             (this.number!=null &&
              this.number.equals(other.getNumber())));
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
        if (getTravelerProgram() != null) {
            _hashCode += getTravelerProgram().hashCode();
        }
        if (getNumber() != null) {
            _hashCode += getNumber().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(TravelerProgramMembership.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TravelerProgramMembership"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("number");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Number"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("travelerProgram");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TravelerProgram"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TravelerProgram"));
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
