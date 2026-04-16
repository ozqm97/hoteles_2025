/**
 * JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement  implements java.io.Serializable {
    private java.lang.String code;  // attribute

    private int firstDay;  // attribute

    public JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement() {
    }

    public JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement(
           java.lang.String code,
           int firstDay) {
           this.code = code;
           this.firstDay = firstDay;
    }


    /**
     * Gets the code value for this JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the firstDay value for this JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.
     * 
     * @return firstDay
     */
    public int getFirstDay() {
        return firstDay;
    }


    /**
     * Sets the firstDay value for this JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.
     * 
     * @param firstDay
     */
    public void setFirstDay(int firstDay) {
        this.firstDay = firstDay;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement)) return false;
        JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement other = (JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            this.firstDay == other.getFirstDay();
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
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        _hashCode += getFirstDay();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_BookingRulesAdvancedOptionsChangeFirstDaySupplement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_BookingRulesAdvancedOptions>ChangeFirstDaySupplement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("firstDay");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FirstDay"));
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
