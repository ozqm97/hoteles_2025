/**
 * JP_RentacarLocation.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarLocation  implements java.io.Serializable {
    private java.lang.String pickUpCode;  // attribute

    private java.lang.String dropOffCode;  // attribute

    public JP_RentacarLocation() {
    }

    public JP_RentacarLocation(
           java.lang.String pickUpCode,
           java.lang.String dropOffCode) {
           this.pickUpCode = pickUpCode;
           this.dropOffCode = dropOffCode;
    }


    /**
     * Gets the pickUpCode value for this JP_RentacarLocation.
     * 
     * @return pickUpCode
     */
    public java.lang.String getPickUpCode() {
        return pickUpCode;
    }


    /**
     * Sets the pickUpCode value for this JP_RentacarLocation.
     * 
     * @param pickUpCode
     */
    public void setPickUpCode(java.lang.String pickUpCode) {
        this.pickUpCode = pickUpCode;
    }


    /**
     * Gets the dropOffCode value for this JP_RentacarLocation.
     * 
     * @return dropOffCode
     */
    public java.lang.String getDropOffCode() {
        return dropOffCode;
    }


    /**
     * Sets the dropOffCode value for this JP_RentacarLocation.
     * 
     * @param dropOffCode
     */
    public void setDropOffCode(java.lang.String dropOffCode) {
        this.dropOffCode = dropOffCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarLocation)) return false;
        JP_RentacarLocation other = (JP_RentacarLocation) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.pickUpCode==null && other.getPickUpCode()==null) || 
             (this.pickUpCode!=null &&
              this.pickUpCode.equals(other.getPickUpCode()))) &&
            ((this.dropOffCode==null && other.getDropOffCode()==null) || 
             (this.dropOffCode!=null &&
              this.dropOffCode.equals(other.getDropOffCode())));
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
        if (getPickUpCode() != null) {
            _hashCode += getPickUpCode().hashCode();
        }
        if (getDropOffCode() != null) {
            _hashCode += getDropOffCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarLocation.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocation"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("pickUpCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PickUpCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dropOffCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DropOffCode"));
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
