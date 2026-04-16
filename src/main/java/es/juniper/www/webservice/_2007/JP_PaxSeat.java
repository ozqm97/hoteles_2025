/**
 * JP_PaxSeat.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PaxSeat  implements java.io.Serializable {
    private java.lang.String seatSelectionCode;  // attribute

    public JP_PaxSeat() {
    }

    public JP_PaxSeat(
           java.lang.String seatSelectionCode) {
           this.seatSelectionCode = seatSelectionCode;
    }


    /**
     * Gets the seatSelectionCode value for this JP_PaxSeat.
     * 
     * @return seatSelectionCode
     */
    public java.lang.String getSeatSelectionCode() {
        return seatSelectionCode;
    }


    /**
     * Sets the seatSelectionCode value for this JP_PaxSeat.
     * 
     * @param seatSelectionCode
     */
    public void setSeatSelectionCode(java.lang.String seatSelectionCode) {
        this.seatSelectionCode = seatSelectionCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PaxSeat)) return false;
        JP_PaxSeat other = (JP_PaxSeat) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.seatSelectionCode==null && other.getSeatSelectionCode()==null) || 
             (this.seatSelectionCode!=null &&
              this.seatSelectionCode.equals(other.getSeatSelectionCode())));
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
        if (getSeatSelectionCode() != null) {
            _hashCode += getSeatSelectionCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PaxSeat.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaxSeat"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("seatSelectionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SeatSelectionCode"));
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
