/**
 * JP_RentacarSupplier.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarSupplier  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarContract[] rentacarContracts;

    private java.lang.String type;  // attribute

    public JP_RentacarSupplier() {
    }

    public JP_RentacarSupplier(
           es.juniper.www.webservice._2007.JP_RentacarContract[] rentacarContracts,
           java.lang.String type) {
           this.rentacarContracts = rentacarContracts;
           this.type = type;
    }


    /**
     * Gets the rentacarContracts value for this JP_RentacarSupplier.
     * 
     * @return rentacarContracts
     */
    public es.juniper.www.webservice._2007.JP_RentacarContract[] getRentacarContracts() {
        return rentacarContracts;
    }


    /**
     * Sets the rentacarContracts value for this JP_RentacarSupplier.
     * 
     * @param rentacarContracts
     */
    public void setRentacarContracts(es.juniper.www.webservice._2007.JP_RentacarContract[] rentacarContracts) {
        this.rentacarContracts = rentacarContracts;
    }


    /**
     * Gets the type value for this JP_RentacarSupplier.
     * 
     * @return type
     */
    public java.lang.String getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_RentacarSupplier.
     * 
     * @param type
     */
    public void setType(java.lang.String type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarSupplier)) return false;
        JP_RentacarSupplier other = (JP_RentacarSupplier) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarContracts==null && other.getRentacarContracts()==null) || 
             (this.rentacarContracts!=null &&
              java.util.Arrays.equals(this.rentacarContracts, other.getRentacarContracts()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType())));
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
        if (getRentacarContracts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRentacarContracts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRentacarContracts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarSupplier.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarSupplier"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarContracts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarContracts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarContract"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarContract"));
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
