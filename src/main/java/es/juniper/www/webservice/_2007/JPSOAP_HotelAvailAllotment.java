/**
 * JPSOAP_HotelAvailAllotment.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelAvailAllotment  extends es.juniper.www.webservice._2007.JPSOAP_Allotment  implements java.io.Serializable {
    private int roomTypeCode;  // attribute

    private boolean isSecurityAllotment;  // attribute

    private boolean isGuaranteedAllotment;  // attribute

    private int minimumAllotment;  // attribute

    public JPSOAP_HotelAvailAllotment() {
    }

    public JPSOAP_HotelAvailAllotment(
           java.util.Date from,
           java.util.Date to,
           int available,
           java.util.Date lastUpdated,
           int roomTypeCode,
           boolean isSecurityAllotment,
           boolean isGuaranteedAllotment,
           int minimumAllotment) {
        super(
            from,
            to,
            available,
            lastUpdated);
        this.roomTypeCode = roomTypeCode;
        this.isSecurityAllotment = isSecurityAllotment;
        this.isGuaranteedAllotment = isGuaranteedAllotment;
        this.minimumAllotment = minimumAllotment;
    }


    /**
     * Gets the roomTypeCode value for this JPSOAP_HotelAvailAllotment.
     * 
     * @return roomTypeCode
     */
    public int getRoomTypeCode() {
        return roomTypeCode;
    }


    /**
     * Sets the roomTypeCode value for this JPSOAP_HotelAvailAllotment.
     * 
     * @param roomTypeCode
     */
    public void setRoomTypeCode(int roomTypeCode) {
        this.roomTypeCode = roomTypeCode;
    }


    /**
     * Gets the isSecurityAllotment value for this JPSOAP_HotelAvailAllotment.
     * 
     * @return isSecurityAllotment
     */
    public boolean isIsSecurityAllotment() {
        return isSecurityAllotment;
    }


    /**
     * Sets the isSecurityAllotment value for this JPSOAP_HotelAvailAllotment.
     * 
     * @param isSecurityAllotment
     */
    public void setIsSecurityAllotment(boolean isSecurityAllotment) {
        this.isSecurityAllotment = isSecurityAllotment;
    }


    /**
     * Gets the isGuaranteedAllotment value for this JPSOAP_HotelAvailAllotment.
     * 
     * @return isGuaranteedAllotment
     */
    public boolean isIsGuaranteedAllotment() {
        return isGuaranteedAllotment;
    }


    /**
     * Sets the isGuaranteedAllotment value for this JPSOAP_HotelAvailAllotment.
     * 
     * @param isGuaranteedAllotment
     */
    public void setIsGuaranteedAllotment(boolean isGuaranteedAllotment) {
        this.isGuaranteedAllotment = isGuaranteedAllotment;
    }


    /**
     * Gets the minimumAllotment value for this JPSOAP_HotelAvailAllotment.
     * 
     * @return minimumAllotment
     */
    public int getMinimumAllotment() {
        return minimumAllotment;
    }


    /**
     * Sets the minimumAllotment value for this JPSOAP_HotelAvailAllotment.
     * 
     * @param minimumAllotment
     */
    public void setMinimumAllotment(int minimumAllotment) {
        this.minimumAllotment = minimumAllotment;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelAvailAllotment)) return false;
        JPSOAP_HotelAvailAllotment other = (JPSOAP_HotelAvailAllotment) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.roomTypeCode == other.getRoomTypeCode() &&
            this.isSecurityAllotment == other.isIsSecurityAllotment() &&
            this.isGuaranteedAllotment == other.isIsGuaranteedAllotment() &&
            this.minimumAllotment == other.getMinimumAllotment();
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
        _hashCode += getRoomTypeCode();
        _hashCode += (isIsSecurityAllotment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIsGuaranteedAllotment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getMinimumAllotment();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelAvailAllotment.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailAllotment"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomTypeCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomTypeCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isSecurityAllotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsSecurityAllotment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isGuaranteedAllotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsGuaranteedAllotment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minimumAllotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinimumAllotment"));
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
