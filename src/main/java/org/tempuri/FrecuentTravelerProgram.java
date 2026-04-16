/**
 * FrecuentTravelerProgram.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class FrecuentTravelerProgram  extends org.tempuri.TravelerProgramMembership  implements java.io.Serializable {
    private org.tempuri.Airline airline;

    public FrecuentTravelerProgram() {
    }

    public FrecuentTravelerProgram(
           java.lang.String number,
           org.tempuri.TravelerProgram travelerProgram,
           org.tempuri.Airline airline) {
        super(
            number,
            travelerProgram);
        this.airline = airline;
    }


    /**
     * Gets the airline value for this FrecuentTravelerProgram.
     * 
     * @return airline
     */
    public org.tempuri.Airline getAirline() {
        return airline;
    }


    /**
     * Sets the airline value for this FrecuentTravelerProgram.
     * 
     * @param airline
     */
    public void setAirline(org.tempuri.Airline airline) {
        this.airline = airline;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof FrecuentTravelerProgram)) return false;
        FrecuentTravelerProgram other = (FrecuentTravelerProgram) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.airline==null && other.getAirline()==null) || 
             (this.airline!=null &&
              this.airline.equals(other.getAirline())));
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
        if (getAirline() != null) {
            _hashCode += getAirline().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(FrecuentTravelerProgram.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "FrecuentTravelerProgram"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airline");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Airline"));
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
