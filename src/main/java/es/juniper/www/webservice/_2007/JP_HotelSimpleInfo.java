/**
 * JP_HotelSimpleInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelSimpleInfo  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Zone zone;

    private java.lang.String code;  // attribute

    private java.lang.String JPCode;  // attribute

    private java.lang.String supplierCode;  // attribute

    private java.lang.String giataCode;  // attribute

    private boolean hasSynonyms;  // attribute

    public JP_HotelSimpleInfo() {
    }
    public JP_HotelSimpleInfo(
           java.lang.String code,
           java.lang.String JPCode,
           java.lang.String supplierCode,
           java.lang.String giataCode,
           boolean hasSynonyms,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Zone zone
           ) {
           this.name = name;
           this.zone = zone;
           this.code = code;
           this.JPCode = JPCode;
           this.supplierCode = supplierCode;
           this.giataCode = giataCode;
           this.hasSynonyms = hasSynonyms;
    }


    /**
     * Gets the name value for this JP_HotelSimpleInfo.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_HotelSimpleInfo.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the zone value for this JP_HotelSimpleInfo.
     * 
     * @return zone
     */
    public es.juniper.www.webservice._2007.JP_Zone getZone() {
        return zone;
    }


    /**
     * Sets the zone value for this JP_HotelSimpleInfo.
     * 
     * @param zone
     */
    public void setZone(es.juniper.www.webservice._2007.JP_Zone zone) {
        this.zone = zone;
    }


    /**
     * Gets the code value for this JP_HotelSimpleInfo.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_HotelSimpleInfo.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the JPCode value for this JP_HotelSimpleInfo.
     * 
     * @return JPCode
     */
    public java.lang.String getJPCode() {
        return JPCode;
    }


    /**
     * Sets the JPCode value for this JP_HotelSimpleInfo.
     * 
     * @param JPCode
     */
    public void setJPCode(java.lang.String JPCode) {
        this.JPCode = JPCode;
    }


    /**
     * Gets the supplierCode value for this JP_HotelSimpleInfo.
     * 
     * @return supplierCode
     */
    public java.lang.String getSupplierCode() {
        return supplierCode;
    }


    /**
     * Sets the supplierCode value for this JP_HotelSimpleInfo.
     * 
     * @param supplierCode
     */
    public void setSupplierCode(java.lang.String supplierCode) {
        this.supplierCode = supplierCode;
    }


    /**
     * Gets the giataCode value for this JP_HotelSimpleInfo.
     * 
     * @return giataCode
     */
    public java.lang.String getGiataCode() {
        return giataCode;
    }


    /**
     * Sets the giataCode value for this JP_HotelSimpleInfo.
     * 
     * @param giataCode
     */
    public void setGiataCode(java.lang.String giataCode) {
        this.giataCode = giataCode;
    }


    /**
     * Gets the hasSynonyms value for this JP_HotelSimpleInfo.
     * 
     * @return hasSynonyms
     */
    public boolean isHasSynonyms() {
        return hasSynonyms;
    }


    /**
     * Sets the hasSynonyms value for this JP_HotelSimpleInfo.
     * 
     * @param hasSynonyms
     */
    public void setHasSynonyms(boolean hasSynonyms) {
        this.hasSynonyms = hasSynonyms;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelSimpleInfo)) return false;
        JP_HotelSimpleInfo other = (JP_HotelSimpleInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.zone==null && other.getZone()==null) || 
             (this.zone!=null &&
              this.zone.equals(other.getZone()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.JPCode==null && other.getJPCode()==null) || 
             (this.JPCode!=null &&
              this.JPCode.equals(other.getJPCode()))) &&
            ((this.supplierCode==null && other.getSupplierCode()==null) || 
             (this.supplierCode!=null &&
              this.supplierCode.equals(other.getSupplierCode()))) &&
            ((this.giataCode==null && other.getGiataCode()==null) || 
             (this.giataCode!=null &&
              this.giataCode.equals(other.getGiataCode()))) &&
            this.hasSynonyms == other.isHasSynonyms();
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getZone() != null) {
            _hashCode += getZone().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getJPCode() != null) {
            _hashCode += getJPCode().hashCode();
        }
        if (getSupplierCode() != null) {
            _hashCode += getSupplierCode().hashCode();
        }
        if (getGiataCode() != null) {
            _hashCode += getGiataCode().hashCode();
        }
        _hashCode += (isHasSynonyms() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelSimpleInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSimpleInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("supplierCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SupplierCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("giataCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "GiataCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hasSynonyms");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HasSynonyms"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zone");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone"));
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
