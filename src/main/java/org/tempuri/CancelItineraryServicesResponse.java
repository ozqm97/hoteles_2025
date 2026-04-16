/**
 * CancelItineraryServicesResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CancelItineraryServicesResponse  implements java.io.Serializable {
    private org.tempuri.CancelItineraryServicesResponseCancelItineraryServicesResult cancelItineraryServicesResult;

    public CancelItineraryServicesResponse() {
    }

    public CancelItineraryServicesResponse(
           org.tempuri.CancelItineraryServicesResponseCancelItineraryServicesResult cancelItineraryServicesResult) {
           this.cancelItineraryServicesResult = cancelItineraryServicesResult;
    }


    /**
     * Gets the cancelItineraryServicesResult value for this CancelItineraryServicesResponse.
     * 
     * @return cancelItineraryServicesResult
     */
    public org.tempuri.CancelItineraryServicesResponseCancelItineraryServicesResult getCancelItineraryServicesResult() {
        return cancelItineraryServicesResult;
    }


    /**
     * Sets the cancelItineraryServicesResult value for this CancelItineraryServicesResponse.
     * 
     * @param cancelItineraryServicesResult
     */
    public void setCancelItineraryServicesResult(org.tempuri.CancelItineraryServicesResponseCancelItineraryServicesResult cancelItineraryServicesResult) {
        this.cancelItineraryServicesResult = cancelItineraryServicesResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CancelItineraryServicesResponse)) return false;
        CancelItineraryServicesResponse other = (CancelItineraryServicesResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cancelItineraryServicesResult==null && other.getCancelItineraryServicesResult()==null) || 
             (this.cancelItineraryServicesResult!=null &&
              this.cancelItineraryServicesResult.equals(other.getCancelItineraryServicesResult())));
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
        if (getCancelItineraryServicesResult() != null) {
            _hashCode += getCancelItineraryServicesResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CancelItineraryServicesResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">CancelItineraryServicesResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancelItineraryServicesResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancelItineraryServicesResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>CancelItineraryServicesResponse>CancelItineraryServicesResult"));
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
