/**
 * JP_BillingDataAFIP.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_BillingDataAFIP  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_BillingType billingType;  // attribute

    private int billingDocType;  // attribute

    private int fiscalCondition;  // attribute

    public JP_BillingDataAFIP() {
    }

    public JP_BillingDataAFIP(
           es.juniper.www.webservice._2007.JP_BillingType billingType,
           int billingDocType,
           int fiscalCondition) {
           this.billingType = billingType;
           this.billingDocType = billingDocType;
           this.fiscalCondition = fiscalCondition;
    }


    /**
     * Gets the billingType value for this JP_BillingDataAFIP.
     * 
     * @return billingType
     */
    public es.juniper.www.webservice._2007.JP_BillingType getBillingType() {
        return billingType;
    }


    /**
     * Sets the billingType value for this JP_BillingDataAFIP.
     * 
     * @param billingType
     */
    public void setBillingType(es.juniper.www.webservice._2007.JP_BillingType billingType) {
        this.billingType = billingType;
    }


    /**
     * Gets the billingDocType value for this JP_BillingDataAFIP.
     * 
     * @return billingDocType
     */
    public int getBillingDocType() {
        return billingDocType;
    }


    /**
     * Sets the billingDocType value for this JP_BillingDataAFIP.
     * 
     * @param billingDocType
     */
    public void setBillingDocType(int billingDocType) {
        this.billingDocType = billingDocType;
    }


    /**
     * Gets the fiscalCondition value for this JP_BillingDataAFIP.
     * 
     * @return fiscalCondition
     */
    public int getFiscalCondition() {
        return fiscalCondition;
    }


    /**
     * Sets the fiscalCondition value for this JP_BillingDataAFIP.
     * 
     * @param fiscalCondition
     */
    public void setFiscalCondition(int fiscalCondition) {
        this.fiscalCondition = fiscalCondition;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_BillingDataAFIP)) return false;
        JP_BillingDataAFIP other = (JP_BillingDataAFIP) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.billingType==null && other.getBillingType()==null) || 
             (this.billingType!=null &&
              this.billingType.equals(other.getBillingType()))) &&
            this.billingDocType == other.getBillingDocType() &&
            this.fiscalCondition == other.getFiscalCondition();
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
        if (getBillingType() != null) {
            _hashCode += getBillingType().hashCode();
        }
        _hashCode += getBillingDocType();
        _hashCode += getFiscalCondition();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_BillingDataAFIP.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BillingDataAFIP"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("billingType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BillingType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BillingType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("billingDocType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BillingDocType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("fiscalCondition");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FiscalCondition"));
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
