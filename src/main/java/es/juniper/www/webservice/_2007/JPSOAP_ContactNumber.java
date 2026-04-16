/**
 * JPSOAP_ContactNumber.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_ContactNumber  extends es.juniper.www.webservice._2007.JPSOAP_Email  implements java.io.Serializable {
    private java.lang.String _int;  // attribute

    private java.lang.String area;  // attribute

    public JPSOAP_ContactNumber() {
    }

    // Simple Types must have a String constructor
    public JPSOAP_ContactNumber(java.lang.String _value) {
        super(_value);
    }


    /**
     * Gets the _int value for this JPSOAP_ContactNumber.
     * 
     * @return _int
     */
    public java.lang.String get_int() {
        return _int;
    }


    /**
     * Sets the _int value for this JPSOAP_ContactNumber.
     * 
     * @param _int
     */
    public void set_int(java.lang.String _int) {
        this._int = _int;
    }


    /**
     * Gets the area value for this JPSOAP_ContactNumber.
     * 
     * @return area
     */
    public java.lang.String getArea() {
        return area;
    }


    /**
     * Sets the area value for this JPSOAP_ContactNumber.
     * 
     * @param area
     */
    public void setArea(java.lang.String area) {
        this.area = area;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_ContactNumber)) return false;
        JPSOAP_ContactNumber other = (JPSOAP_ContactNumber) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this._int==null && other.get_int()==null) || 
             (this._int!=null &&
              this._int.equals(other.get_int()))) &&
            ((this.area==null && other.getArea()==null) || 
             (this.area!=null &&
              this.area.equals(other.getArea())));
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
        if (get_int() != null) {
            _hashCode += get_int().hashCode();
        }
        if (getArea() != null) {
            _hashCode += getArea().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_ContactNumber.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContactNumber"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("_int");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Int"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("area");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Area"));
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
          new  org.apache.axis.encoding.ser.SimpleSerializer(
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
          new  org.apache.axis.encoding.ser.SimpleDeserializer(
            _javaType, _xmlType, typeDesc);
    }

}
