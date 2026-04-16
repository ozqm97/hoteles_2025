/**
 * AncillaryBooking.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class AncillaryBooking  implements java.io.Serializable {
    private org.tempuri.AncillaryServiceStatus serviceStatus;

    private org.tempuri.AncillaryConfirmation confirmation;

    public AncillaryBooking() {
    }

    public AncillaryBooking(
           org.tempuri.AncillaryServiceStatus serviceStatus,
           org.tempuri.AncillaryConfirmation confirmation) {
           this.serviceStatus = serviceStatus;
           this.confirmation = confirmation;
    }


    /**
     * Gets the serviceStatus value for this AncillaryBooking.
     * 
     * @return serviceStatus
     */
    public org.tempuri.AncillaryServiceStatus getServiceStatus() {
        return serviceStatus;
    }


    /**
     * Sets the serviceStatus value for this AncillaryBooking.
     * 
     * @param serviceStatus
     */
    public void setServiceStatus(org.tempuri.AncillaryServiceStatus serviceStatus) {
        this.serviceStatus = serviceStatus;
    }


    /**
     * Gets the confirmation value for this AncillaryBooking.
     * 
     * @return confirmation
     */
    public org.tempuri.AncillaryConfirmation getConfirmation() {
        return confirmation;
    }


    /**
     * Sets the confirmation value for this AncillaryBooking.
     * 
     * @param confirmation
     */
    public void setConfirmation(org.tempuri.AncillaryConfirmation confirmation) {
        this.confirmation = confirmation;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof AncillaryBooking)) return false;
        AncillaryBooking other = (AncillaryBooking) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.serviceStatus==null && other.getServiceStatus()==null) || 
             (this.serviceStatus!=null &&
              this.serviceStatus.equals(other.getServiceStatus()))) &&
            ((this.confirmation==null && other.getConfirmation()==null) || 
             (this.confirmation!=null &&
              this.confirmation.equals(other.getConfirmation())));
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
        if (getServiceStatus() != null) {
            _hashCode += getServiceStatus().hashCode();
        }
        if (getConfirmation() != null) {
            _hashCode += getConfirmation().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(AncillaryBooking.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryBooking"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceStatus");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceStatus"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryServiceStatus"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("confirmation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Confirmation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AncillaryConfirmation"));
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
