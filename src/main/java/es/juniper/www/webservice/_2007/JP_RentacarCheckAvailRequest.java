/**
 * JP_RentacarCheckAvailRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarCheckAvailRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarRequestCheckAvailOption rentacarOption;

    public JP_RentacarCheckAvailRequest() {
    }

    public JP_RentacarCheckAvailRequest(
           es.juniper.www.webservice._2007.JP_RentacarRequestCheckAvailOption rentacarOption) {
           this.rentacarOption = rentacarOption;
    }


    /**
     * Gets the rentacarOption value for this JP_RentacarCheckAvailRequest.
     * 
     * @return rentacarOption
     */
    public es.juniper.www.webservice._2007.JP_RentacarRequestCheckAvailOption getRentacarOption() {
        return rentacarOption;
    }


    /**
     * Sets the rentacarOption value for this JP_RentacarCheckAvailRequest.
     * 
     * @param rentacarOption
     */
    public void setRentacarOption(es.juniper.www.webservice._2007.JP_RentacarRequestCheckAvailOption rentacarOption) {
        this.rentacarOption = rentacarOption;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarCheckAvailRequest)) return false;
        JP_RentacarCheckAvailRequest other = (JP_RentacarCheckAvailRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarOption==null && other.getRentacarOption()==null) || 
             (this.rentacarOption!=null &&
              this.rentacarOption.equals(other.getRentacarOption())));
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
        if (getRentacarOption() != null) {
            _hashCode += getRentacarOption().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarCheckAvailRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarCheckAvailRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarOption");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarOption"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarRequestCheckAvailOption"));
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
