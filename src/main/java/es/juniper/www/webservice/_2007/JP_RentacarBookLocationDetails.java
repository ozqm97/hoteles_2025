/**
 * JP_RentacarBookLocationDetails.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarBookLocationDetails  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarLocationDetail rentacarLocationDetailPickUp;

    private es.juniper.www.webservice._2007.JP_RentacarLocationDetail rentacarLocationDetailDropOff;

    public JP_RentacarBookLocationDetails() {
    }

    public JP_RentacarBookLocationDetails(
           es.juniper.www.webservice._2007.JP_RentacarLocationDetail rentacarLocationDetailPickUp,
           es.juniper.www.webservice._2007.JP_RentacarLocationDetail rentacarLocationDetailDropOff) {
           this.rentacarLocationDetailPickUp = rentacarLocationDetailPickUp;
           this.rentacarLocationDetailDropOff = rentacarLocationDetailDropOff;
    }


    /**
     * Gets the rentacarLocationDetailPickUp value for this JP_RentacarBookLocationDetails.
     * 
     * @return rentacarLocationDetailPickUp
     */
    public es.juniper.www.webservice._2007.JP_RentacarLocationDetail getRentacarLocationDetailPickUp() {
        return rentacarLocationDetailPickUp;
    }


    /**
     * Sets the rentacarLocationDetailPickUp value for this JP_RentacarBookLocationDetails.
     * 
     * @param rentacarLocationDetailPickUp
     */
    public void setRentacarLocationDetailPickUp(es.juniper.www.webservice._2007.JP_RentacarLocationDetail rentacarLocationDetailPickUp) {
        this.rentacarLocationDetailPickUp = rentacarLocationDetailPickUp;
    }


    /**
     * Gets the rentacarLocationDetailDropOff value for this JP_RentacarBookLocationDetails.
     * 
     * @return rentacarLocationDetailDropOff
     */
    public es.juniper.www.webservice._2007.JP_RentacarLocationDetail getRentacarLocationDetailDropOff() {
        return rentacarLocationDetailDropOff;
    }


    /**
     * Sets the rentacarLocationDetailDropOff value for this JP_RentacarBookLocationDetails.
     * 
     * @param rentacarLocationDetailDropOff
     */
    public void setRentacarLocationDetailDropOff(es.juniper.www.webservice._2007.JP_RentacarLocationDetail rentacarLocationDetailDropOff) {
        this.rentacarLocationDetailDropOff = rentacarLocationDetailDropOff;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarBookLocationDetails)) return false;
        JP_RentacarBookLocationDetails other = (JP_RentacarBookLocationDetails) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarLocationDetailPickUp==null && other.getRentacarLocationDetailPickUp()==null) || 
             (this.rentacarLocationDetailPickUp!=null &&
              this.rentacarLocationDetailPickUp.equals(other.getRentacarLocationDetailPickUp()))) &&
            ((this.rentacarLocationDetailDropOff==null && other.getRentacarLocationDetailDropOff()==null) || 
             (this.rentacarLocationDetailDropOff!=null &&
              this.rentacarLocationDetailDropOff.equals(other.getRentacarLocationDetailDropOff())));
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
        if (getRentacarLocationDetailPickUp() != null) {
            _hashCode += getRentacarLocationDetailPickUp().hashCode();
        }
        if (getRentacarLocationDetailDropOff() != null) {
            _hashCode += getRentacarLocationDetailDropOff().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarBookLocationDetails.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookLocationDetails"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarLocationDetailPickUp");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationDetailPickUp"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarLocationDetailDropOff");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarLocationDetailDropOff"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationDetail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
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
