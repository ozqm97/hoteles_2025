/**
 * JP_Compartment.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Compartment  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Seat[] seats;

    private java.lang.String cabin;  // attribute

    public JP_Compartment() {
    }

    public JP_Compartment(
           es.juniper.www.webservice._2007.JP_Seat[] seats,
           java.lang.String cabin) {
           this.seats = seats;
           this.cabin = cabin;
    }


    /**
     * Gets the seats value for this JP_Compartment.
     * 
     * @return seats
     */
    public es.juniper.www.webservice._2007.JP_Seat[] getSeats() {
        return seats;
    }


    /**
     * Sets the seats value for this JP_Compartment.
     * 
     * @param seats
     */
    public void setSeats(es.juniper.www.webservice._2007.JP_Seat[] seats) {
        this.seats = seats;
    }


    /**
     * Gets the cabin value for this JP_Compartment.
     * 
     * @return cabin
     */
    public java.lang.String getCabin() {
        return cabin;
    }


    /**
     * Sets the cabin value for this JP_Compartment.
     * 
     * @param cabin
     */
    public void setCabin(java.lang.String cabin) {
        this.cabin = cabin;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Compartment)) return false;
        JP_Compartment other = (JP_Compartment) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.seats==null && other.getSeats()==null) || 
             (this.seats!=null &&
              java.util.Arrays.equals(this.seats, other.getSeats()))) &&
            ((this.cabin==null && other.getCabin()==null) || 
             (this.cabin!=null &&
              this.cabin.equals(other.getCabin())));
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
        if (getSeats() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSeats());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSeats(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCabin() != null) {
            _hashCode += getCabin().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Compartment.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Compartment"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cabin");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Cabin"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("seats");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Seats"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Seat"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Seat"));
        typeDesc.addFieldDesc(elemField);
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
