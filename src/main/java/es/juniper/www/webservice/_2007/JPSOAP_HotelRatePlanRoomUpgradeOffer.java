/**
 * JPSOAP_HotelRatePlanRoomUpgradeOffer.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanRoomUpgradeOffer  implements java.io.Serializable {
    private int roomTypeCodePay;  // attribute

    private int roomTypeCodeGet;  // attribute

    public JPSOAP_HotelRatePlanRoomUpgradeOffer() {
    }

    public JPSOAP_HotelRatePlanRoomUpgradeOffer(
           int roomTypeCodePay,
           int roomTypeCodeGet) {
           this.roomTypeCodePay = roomTypeCodePay;
           this.roomTypeCodeGet = roomTypeCodeGet;
    }


    /**
     * Gets the roomTypeCodePay value for this JPSOAP_HotelRatePlanRoomUpgradeOffer.
     * 
     * @return roomTypeCodePay
     */
    public int getRoomTypeCodePay() {
        return roomTypeCodePay;
    }


    /**
     * Sets the roomTypeCodePay value for this JPSOAP_HotelRatePlanRoomUpgradeOffer.
     * 
     * @param roomTypeCodePay
     */
    public void setRoomTypeCodePay(int roomTypeCodePay) {
        this.roomTypeCodePay = roomTypeCodePay;
    }


    /**
     * Gets the roomTypeCodeGet value for this JPSOAP_HotelRatePlanRoomUpgradeOffer.
     * 
     * @return roomTypeCodeGet
     */
    public int getRoomTypeCodeGet() {
        return roomTypeCodeGet;
    }


    /**
     * Sets the roomTypeCodeGet value for this JPSOAP_HotelRatePlanRoomUpgradeOffer.
     * 
     * @param roomTypeCodeGet
     */
    public void setRoomTypeCodeGet(int roomTypeCodeGet) {
        this.roomTypeCodeGet = roomTypeCodeGet;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanRoomUpgradeOffer)) return false;
        JPSOAP_HotelRatePlanRoomUpgradeOffer other = (JPSOAP_HotelRatePlanRoomUpgradeOffer) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.roomTypeCodePay == other.getRoomTypeCodePay() &&
            this.roomTypeCodeGet == other.getRoomTypeCodeGet();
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
        _hashCode += getRoomTypeCodePay();
        _hashCode += getRoomTypeCodeGet();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanRoomUpgradeOffer.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanRoomUpgradeOffer"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomTypeCodePay");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomTypeCodePay"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomTypeCodeGet");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomTypeCodeGet"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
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
