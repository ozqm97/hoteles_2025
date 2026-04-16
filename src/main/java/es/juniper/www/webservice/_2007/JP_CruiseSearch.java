/**
 * JP_CruiseSearch.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseSearch  implements java.io.Serializable {
    private boolean married;  // attribute

    private java.lang.String selectionCode;  // attribute

    public JP_CruiseSearch() {
    }

    public JP_CruiseSearch(
           boolean married,
           java.lang.String selectionCode) {
           this.married = married;
           this.selectionCode = selectionCode;
    }


    /**
     * Gets the married value for this JP_CruiseSearch.
     * 
     * @return married
     */
    public boolean isMarried() {
        return married;
    }


    /**
     * Sets the married value for this JP_CruiseSearch.
     * 
     * @param married
     */
    public void setMarried(boolean married) {
        this.married = married;
    }


    /**
     * Gets the selectionCode value for this JP_CruiseSearch.
     * 
     * @return selectionCode
     */
    public java.lang.String getSelectionCode() {
        return selectionCode;
    }


    /**
     * Sets the selectionCode value for this JP_CruiseSearch.
     * 
     * @param selectionCode
     */
    public void setSelectionCode(java.lang.String selectionCode) {
        this.selectionCode = selectionCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseSearch)) return false;
        JP_CruiseSearch other = (JP_CruiseSearch) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.married == other.isMarried() &&
            ((this.selectionCode==null && other.getSelectionCode()==null) || 
             (this.selectionCode!=null &&
              this.selectionCode.equals(other.getSelectionCode())));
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
        _hashCode += (isMarried() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getSelectionCode() != null) {
            _hashCode += getSelectionCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseSearch.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSearch"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("married");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Married"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("selectionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SelectionCode"));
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
