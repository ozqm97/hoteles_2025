/**
 * JP_ZoneListRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ZoneListRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ProductType productType;  // attribute

    private boolean showIATA;  // attribute

    private int maxLevel;  // attribute

    public JP_ZoneListRequest() {
    }

    public JP_ZoneListRequest(
           es.juniper.www.webservice._2007.JP_ProductType productType,
           boolean showIATA,
           int maxLevel) {
           this.productType = productType;
           this.showIATA = showIATA;
           this.maxLevel = maxLevel;
    }


    /**
     * Gets the productType value for this JP_ZoneListRequest.
     * 
     * @return productType
     */
    public es.juniper.www.webservice._2007.JP_ProductType getProductType() {
        return productType;
    }


    /**
     * Sets the productType value for this JP_ZoneListRequest.
     * 
     * @param productType
     */
    public void setProductType(es.juniper.www.webservice._2007.JP_ProductType productType) {
        this.productType = productType;
    }


    /**
     * Gets the showIATA value for this JP_ZoneListRequest.
     * 
     * @return showIATA
     */
    public boolean isShowIATA() {
        return showIATA;
    }


    /**
     * Sets the showIATA value for this JP_ZoneListRequest.
     * 
     * @param showIATA
     */
    public void setShowIATA(boolean showIATA) {
        this.showIATA = showIATA;
    }


    /**
     * Gets the maxLevel value for this JP_ZoneListRequest.
     * 
     * @return maxLevel
     */
    public int getMaxLevel() {
        return maxLevel;
    }


    /**
     * Sets the maxLevel value for this JP_ZoneListRequest.
     * 
     * @param maxLevel
     */
    public void setMaxLevel(int maxLevel) {
        this.maxLevel = maxLevel;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ZoneListRequest)) return false;
        JP_ZoneListRequest other = (JP_ZoneListRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.productType==null && other.getProductType()==null) || 
             (this.productType!=null &&
              this.productType.equals(other.getProductType()))) &&
            this.showIATA == other.isShowIATA() &&
            this.maxLevel == other.getMaxLevel();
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
        if (getProductType() != null) {
            _hashCode += getProductType().hashCode();
        }
        _hashCode += (isShowIATA() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getMaxLevel();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ZoneListRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneListRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("productType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProductType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("showIATA");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ShowIATA"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxLevel");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxLevel"));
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
