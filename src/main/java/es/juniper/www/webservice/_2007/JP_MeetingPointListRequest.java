/**
 * JP_MeetingPointListRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_MeetingPointListRequest  implements java.io.Serializable {
    private int zoneCode;  // attribute

    private es.juniper.www.webservice._2007.JP_ProductType productType;  // attribute

    private java.lang.String supplier;  // attribute

    public JP_MeetingPointListRequest() {
    }

    public JP_MeetingPointListRequest(
           int zoneCode,
           es.juniper.www.webservice._2007.JP_ProductType productType,
           java.lang.String supplier) {
           this.zoneCode = zoneCode;
           this.productType = productType;
           this.supplier = supplier;
    }


    /**
     * Gets the zoneCode value for this JP_MeetingPointListRequest.
     * 
     * @return zoneCode
     */
    public int getZoneCode() {
        return zoneCode;
    }


    /**
     * Sets the zoneCode value for this JP_MeetingPointListRequest.
     * 
     * @param zoneCode
     */
    public void setZoneCode(int zoneCode) {
        this.zoneCode = zoneCode;
    }


    /**
     * Gets the productType value for this JP_MeetingPointListRequest.
     * 
     * @return productType
     */
    public es.juniper.www.webservice._2007.JP_ProductType getProductType() {
        return productType;
    }


    /**
     * Sets the productType value for this JP_MeetingPointListRequest.
     * 
     * @param productType
     */
    public void setProductType(es.juniper.www.webservice._2007.JP_ProductType productType) {
        this.productType = productType;
    }


    /**
     * Gets the supplier value for this JP_MeetingPointListRequest.
     * 
     * @return supplier
     */
    public java.lang.String getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_MeetingPointListRequest.
     * 
     * @param supplier
     */
    public void setSupplier(java.lang.String supplier) {
        this.supplier = supplier;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_MeetingPointListRequest)) return false;
        JP_MeetingPointListRequest other = (JP_MeetingPointListRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.zoneCode == other.getZoneCode() &&
            ((this.productType==null && other.getProductType()==null) || 
             (this.productType!=null &&
              this.productType.equals(other.getProductType()))) &&
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier())));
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
        _hashCode += getZoneCode();
        if (getProductType() != null) {
            _hashCode += getProductType().hashCode();
        }
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_MeetingPointListRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointListRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("zoneCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ZoneCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("productType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProductType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("supplier");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Supplier"));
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
