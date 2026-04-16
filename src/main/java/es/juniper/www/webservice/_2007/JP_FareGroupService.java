/**
 * JP_FareGroupService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FareGroupService  implements java.io.Serializable {
    private int typeCode;  // attribute

    private int priceApplicationCode;  // attribute

    public JP_FareGroupService() {
    }

    public JP_FareGroupService(
           int typeCode,
           int priceApplicationCode) {
           this.typeCode = typeCode;
           this.priceApplicationCode = priceApplicationCode;
    }


    /**
     * Gets the typeCode value for this JP_FareGroupService.
     * 
     * @return typeCode
     */
    public int getTypeCode() {
        return typeCode;
    }


    /**
     * Sets the typeCode value for this JP_FareGroupService.
     * 
     * @param typeCode
     */
    public void setTypeCode(int typeCode) {
        this.typeCode = typeCode;
    }


    /**
     * Gets the priceApplicationCode value for this JP_FareGroupService.
     * 
     * @return priceApplicationCode
     */
    public int getPriceApplicationCode() {
        return priceApplicationCode;
    }


    /**
     * Sets the priceApplicationCode value for this JP_FareGroupService.
     * 
     * @param priceApplicationCode
     */
    public void setPriceApplicationCode(int priceApplicationCode) {
        this.priceApplicationCode = priceApplicationCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FareGroupService)) return false;
        JP_FareGroupService other = (JP_FareGroupService) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.typeCode == other.getTypeCode() &&
            this.priceApplicationCode == other.getPriceApplicationCode();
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
        _hashCode += getTypeCode();
        _hashCode += getPriceApplicationCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FareGroupService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupService"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("typeCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TypeCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("priceApplicationCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PriceApplicationCode"));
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
