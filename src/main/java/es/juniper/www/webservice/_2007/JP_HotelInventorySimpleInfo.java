/**
 * JP_HotelInventorySimpleInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelInventorySimpleInfo  extends es.juniper.www.webservice._2007.JP_HotelSimpleInfo  implements java.io.Serializable {
    private java.lang.String hotelCodeEncrypt;  // attribute

    public JP_HotelInventorySimpleInfo() {
    }

    public JP_HotelInventorySimpleInfo(
           java.lang.String code,
           java.lang.String JPCode,
           java.lang.String supplierCode,
           java.lang.String giataCode,
           boolean hasSynonyms,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Zone zone,
           java.lang.String hotelCodeEncrypt) {
        super(
            code,
            JPCode,
            supplierCode,
            giataCode,
            hasSynonyms,
            name,
            zone);
        this.hotelCodeEncrypt = hotelCodeEncrypt;
    }


    /**
     * Gets the hotelCodeEncrypt value for this JP_HotelInventorySimpleInfo.
     * 
     * @return hotelCodeEncrypt
     */
    public java.lang.String getHotelCodeEncrypt() {
        return hotelCodeEncrypt;
    }


    /**
     * Sets the hotelCodeEncrypt value for this JP_HotelInventorySimpleInfo.
     * 
     * @param hotelCodeEncrypt
     */
    public void setHotelCodeEncrypt(java.lang.String hotelCodeEncrypt) {
        this.hotelCodeEncrypt = hotelCodeEncrypt;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelInventorySimpleInfo)) return false;
        JP_HotelInventorySimpleInfo other = (JP_HotelInventorySimpleInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.hotelCodeEncrypt==null && other.getHotelCodeEncrypt()==null) || 
             (this.hotelCodeEncrypt!=null &&
              this.hotelCodeEncrypt.equals(other.getHotelCodeEncrypt())));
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
        if (getHotelCodeEncrypt() != null) {
            _hashCode += getHotelCodeEncrypt().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelInventorySimpleInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventorySimpleInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hotelCodeEncrypt");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HotelCodeEncrypt"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
