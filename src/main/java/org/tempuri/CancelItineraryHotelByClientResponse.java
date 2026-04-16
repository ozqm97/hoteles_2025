/**
 * CancelItineraryHotelByClientResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CancelItineraryHotelByClientResponse  implements java.io.Serializable {
    private org.tempuri.AggregateCancelResponse cancelItineraryHotelByClientResult;

    public CancelItineraryHotelByClientResponse() {
    }

    public CancelItineraryHotelByClientResponse(
           org.tempuri.AggregateCancelResponse cancelItineraryHotelByClientResult) {
           this.cancelItineraryHotelByClientResult = cancelItineraryHotelByClientResult;
    }


    /**
     * Gets the cancelItineraryHotelByClientResult value for this CancelItineraryHotelByClientResponse.
     * 
     * @return cancelItineraryHotelByClientResult
     */
    public org.tempuri.AggregateCancelResponse getCancelItineraryHotelByClientResult() {
        return cancelItineraryHotelByClientResult;
    }


    /**
     * Sets the cancelItineraryHotelByClientResult value for this CancelItineraryHotelByClientResponse.
     * 
     * @param cancelItineraryHotelByClientResult
     */
    public void setCancelItineraryHotelByClientResult(org.tempuri.AggregateCancelResponse cancelItineraryHotelByClientResult) {
        this.cancelItineraryHotelByClientResult = cancelItineraryHotelByClientResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CancelItineraryHotelByClientResponse)) return false;
        CancelItineraryHotelByClientResponse other = (CancelItineraryHotelByClientResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.cancelItineraryHotelByClientResult==null && other.getCancelItineraryHotelByClientResult()==null) || 
             (this.cancelItineraryHotelByClientResult!=null &&
              this.cancelItineraryHotelByClientResult.equals(other.getCancelItineraryHotelByClientResult())));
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
        if (getCancelItineraryHotelByClientResult() != null) {
            _hashCode += getCancelItineraryHotelByClientResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CancelItineraryHotelByClientResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", ">CancelItineraryHotelByClientResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancelItineraryHotelByClientResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancelItineraryHotelByClientResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AggregateCancelResponse"));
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
