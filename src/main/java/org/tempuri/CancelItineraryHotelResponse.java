/**
 * CancelItineraryHotelResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CancelItineraryHotelResponse  implements java.io.Serializable {
    private org.tempuri.CancelItineraryHotelResponseCancelItineraryHotelResult cancelItineraryHotelResult;

    public CancelItineraryHotelResponse() {
    }

    public CancelItineraryHotelResponse(
           org.tempuri.CancelItineraryHotelResponseCancelItineraryHotelResult cancelItineraryHotelResult) {
           this.cancelItineraryHotelResult = cancelItineraryHotelResult;
    }


    /**
     * Gets the cancelItineraryHotelResult value for this CancelItineraryHotelResponse.
     * 
     * @return cancelItineraryHotelResult
     */
    public org.tempuri.CancelItineraryHotelResponseCancelItineraryHotelResult getCancelItineraryHotelResult() {
        return cancelItineraryHotelResult;
    }


    /**
     * Sets the cancelItineraryHotelResult value for this CancelItineraryHotelResponse.
     * 
     * @param cancelItineraryHotelResult
     */
    public void setCancelItineraryHotelResult(org.tempuri.CancelItineraryHotelResponseCancelItineraryHotelResult cancelItineraryHotelResult) {
        this.cancelItineraryHotelResult = cancelItineraryHotelResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CancelItineraryHotelResponse)) return false;
        CancelItineraryHotelResponse other = (CancelItineraryHotelResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cancelItineraryHotelResult==null && other.getCancelItineraryHotelResult()==null) || 
             (this.cancelItineraryHotelResult!=null &&
              this.cancelItineraryHotelResult.equals(other.getCancelItineraryHotelResult())));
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
        if (getCancelItineraryHotelResult() != null) {
            _hashCode += getCancelItineraryHotelResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CancelItineraryHotelResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">CancelItineraryHotelResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancelItineraryHotelResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancelItineraryHotelResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">>CancelItineraryHotelResponse>CancelItineraryHotelResult"));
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
