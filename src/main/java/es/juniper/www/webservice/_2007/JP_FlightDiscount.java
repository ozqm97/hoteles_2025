/**
 * JP_FlightDiscount.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightDiscount  implements java.io.Serializable {
    private boolean resident;  // attribute

    private java.lang.String largeFamily;  // attribute

    public JP_FlightDiscount() {
    }

    public JP_FlightDiscount(
           boolean resident,
           java.lang.String largeFamily) {
           this.resident = resident;
           this.largeFamily = largeFamily;
    }


    /**
     * Gets the resident value for this JP_FlightDiscount.
     * 
     * @return resident
     */
    public boolean isResident() {
        return resident;
    }


    /**
     * Sets the resident value for this JP_FlightDiscount.
     * 
     * @param resident
     */
    public void setResident(boolean resident) {
        this.resident = resident;
    }


    /**
     * Gets the largeFamily value for this JP_FlightDiscount.
     * 
     * @return largeFamily
     */
    public java.lang.String getLargeFamily() {
        return largeFamily;
    }


    /**
     * Sets the largeFamily value for this JP_FlightDiscount.
     * 
     * @param largeFamily
     */
    public void setLargeFamily(java.lang.String largeFamily) {
        this.largeFamily = largeFamily;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightDiscount)) return false;
        JP_FlightDiscount other = (JP_FlightDiscount) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.resident == other.isResident() &&
            ((this.largeFamily==null && other.getLargeFamily()==null) || 
             (this.largeFamily!=null &&
              this.largeFamily.equals(other.getLargeFamily())));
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
        _hashCode += (isResident() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getLargeFamily() != null) {
            _hashCode += getLargeFamily().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightDiscount.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightDiscount"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("resident");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Resident"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("largeFamily");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LargeFamily"));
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
