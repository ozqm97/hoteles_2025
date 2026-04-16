/**
 * JPSOAP_Ages.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_Ages  implements java.io.Serializable {
    private int infants;  // attribute

    private int childA;  // attribute

    private int childB;  // attribute

    private int infantAsChild;  // attribute

    public JPSOAP_Ages() {
    }

    public JPSOAP_Ages(
           int infants,
           int childA,
           int childB,
           int infantAsChild) {
           this.infants = infants;
           this.childA = childA;
           this.childB = childB;
           this.infantAsChild = infantAsChild;
    }


    /**
     * Gets the infants value for this JPSOAP_Ages.
     * 
     * @return infants
     */
    public int getInfants() {
        return infants;
    }


    /**
     * Sets the infants value for this JPSOAP_Ages.
     * 
     * @param infants
     */
    public void setInfants(int infants) {
        this.infants = infants;
    }


    /**
     * Gets the childA value for this JPSOAP_Ages.
     * 
     * @return childA
     */
    public int getChildA() {
        return childA;
    }


    /**
     * Sets the childA value for this JPSOAP_Ages.
     * 
     * @param childA
     */
    public void setChildA(int childA) {
        this.childA = childA;
    }


    /**
     * Gets the childB value for this JPSOAP_Ages.
     * 
     * @return childB
     */
    public int getChildB() {
        return childB;
    }


    /**
     * Sets the childB value for this JPSOAP_Ages.
     * 
     * @param childB
     */
    public void setChildB(int childB) {
        this.childB = childB;
    }


    /**
     * Gets the infantAsChild value for this JPSOAP_Ages.
     * 
     * @return infantAsChild
     */
    public int getInfantAsChild() {
        return infantAsChild;
    }


    /**
     * Sets the infantAsChild value for this JPSOAP_Ages.
     * 
     * @param infantAsChild
     */
    public void setInfantAsChild(int infantAsChild) {
        this.infantAsChild = infantAsChild;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_Ages)) return false;
        JPSOAP_Ages other = (JPSOAP_Ages) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.infants == other.getInfants() &&
            this.childA == other.getChildA() &&
            this.childB == other.getChildB() &&
            this.infantAsChild == other.getInfantAsChild();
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
        _hashCode += getInfants();
        _hashCode += getChildA();
        _hashCode += getChildB();
        _hashCode += getInfantAsChild();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_Ages.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Ages"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("infants");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Infants"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("childA");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ChildA"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("childB");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ChildB"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("infantAsChild");
        attrField.setXmlName(new javax.xml.namespace.QName("", "InfantAsChild"));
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
