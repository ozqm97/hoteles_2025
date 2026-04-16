/**
 * JP_FinalCustomerContactStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FinalCustomerContactStaticData  implements java.io.Serializable {
    private java.lang.String email;

    private es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers;

    public JP_FinalCustomerContactStaticData() {
    }

    public JP_FinalCustomerContactStaticData(
           java.lang.String email,
           es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers) {
           this.email = email;
           this.phoneNumbers = phoneNumbers;
    }


    /**
     * Gets the email value for this JP_FinalCustomerContactStaticData.
     * 
     * @return email
     */
    public java.lang.String getEmail() {
        return email;
    }


    /**
     * Sets the email value for this JP_FinalCustomerContactStaticData.
     * 
     * @param email
     */
    public void setEmail(java.lang.String email) {
        this.email = email;
    }


    /**
     * Gets the phoneNumbers value for this JP_FinalCustomerContactStaticData.
     * 
     * @return phoneNumbers
     */
    public es.juniper.www.webservice._2007.JP_PhoneNumber[] getPhoneNumbers() {
        return phoneNumbers;
    }


    /**
     * Sets the phoneNumbers value for this JP_FinalCustomerContactStaticData.
     * 
     * @param phoneNumbers
     */
    public void setPhoneNumbers(es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FinalCustomerContactStaticData)) return false;
        JP_FinalCustomerContactStaticData other = (JP_FinalCustomerContactStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.email==null && other.getEmail()==null) || 
             (this.email!=null &&
              this.email.equals(other.getEmail()))) &&
            ((this.phoneNumbers==null && other.getPhoneNumbers()==null) || 
             (this.phoneNumbers!=null &&
              java.util.Arrays.equals(this.phoneNumbers, other.getPhoneNumbers())));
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
        if (getEmail() != null) {
            _hashCode += getEmail().hashCode();
        }
        if (getPhoneNumbers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPhoneNumbers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPhoneNumbers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FinalCustomerContactStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerContactStaticData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("email");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Email"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("phoneNumbers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumbers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PhoneNumber"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumber"));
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
