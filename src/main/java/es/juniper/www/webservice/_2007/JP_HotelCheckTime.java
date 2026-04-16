/**
 * JP_HotelCheckTime.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelCheckTime  implements java.io.Serializable {
    private java.lang.String checkIn;  // attribute

    private java.lang.String checkOut;  // attribute

    public JP_HotelCheckTime() {
    }

    public JP_HotelCheckTime(
           java.lang.String checkIn,
           java.lang.String checkOut) {
           this.checkIn = checkIn;
           this.checkOut = checkOut;
    }


    /**
     * Gets the checkIn value for this JP_HotelCheckTime.
     * 
     * @return checkIn
     */
    public java.lang.String getCheckIn() {
        return checkIn;
    }


    /**
     * Sets the checkIn value for this JP_HotelCheckTime.
     * 
     * @param checkIn
     */
    public void setCheckIn(java.lang.String checkIn) {
        this.checkIn = checkIn;
    }


    /**
     * Gets the checkOut value for this JP_HotelCheckTime.
     * 
     * @return checkOut
     */
    public java.lang.String getCheckOut() {
        return checkOut;
    }


    /**
     * Sets the checkOut value for this JP_HotelCheckTime.
     * 
     * @param checkOut
     */
    public void setCheckOut(java.lang.String checkOut) {
        this.checkOut = checkOut;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelCheckTime)) return false;
        JP_HotelCheckTime other = (JP_HotelCheckTime) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.checkIn==null && other.getCheckIn()==null) || 
             (this.checkIn!=null &&
              this.checkIn.equals(other.getCheckIn()))) &&
            ((this.checkOut==null && other.getCheckOut()==null) || 
             (this.checkOut!=null &&
              this.checkOut.equals(other.getCheckOut())));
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
        if (getCheckIn() != null) {
            _hashCode += getCheckIn().hashCode();
        }
        if (getCheckOut() != null) {
            _hashCode += getCheckOut().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelCheckTime.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCheckTime"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("checkIn");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CheckIn"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("checkOut");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CheckOut"));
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
