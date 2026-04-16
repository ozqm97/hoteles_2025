/**
 * JPSOAP_HotelInventoryContactInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelInventoryContactInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] phoneNumbers;

    private es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] faxes;

    private es.juniper.www.webservice._2007.JPSOAP_Email[] emails;

    public JPSOAP_HotelInventoryContactInfo() {
    }

    public JPSOAP_HotelInventoryContactInfo(
           es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] phoneNumbers,
           es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] faxes,
           es.juniper.www.webservice._2007.JPSOAP_Email[] emails) {
           this.phoneNumbers = phoneNumbers;
           this.faxes = faxes;
           this.emails = emails;
    }


    /**
     * Gets the phoneNumbers value for this JPSOAP_HotelInventoryContactInfo.
     * 
     * @return phoneNumbers
     */
    public es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] getPhoneNumbers() {
        return phoneNumbers;
    }


    /**
     * Sets the phoneNumbers value for this JPSOAP_HotelInventoryContactInfo.
     * 
     * @param phoneNumbers
     */
    public void setPhoneNumbers(es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }


    /**
     * Gets the faxes value for this JPSOAP_HotelInventoryContactInfo.
     * 
     * @return faxes
     */
    public es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] getFaxes() {
        return faxes;
    }


    /**
     * Sets the faxes value for this JPSOAP_HotelInventoryContactInfo.
     * 
     * @param faxes
     */
    public void setFaxes(es.juniper.www.webservice._2007.JPSOAP_ContactNumber[] faxes) {
        this.faxes = faxes;
    }


    /**
     * Gets the emails value for this JPSOAP_HotelInventoryContactInfo.
     * 
     * @return emails
     */
    public es.juniper.www.webservice._2007.JPSOAP_Email[] getEmails() {
        return emails;
    }


    /**
     * Sets the emails value for this JPSOAP_HotelInventoryContactInfo.
     * 
     * @param emails
     */
    public void setEmails(es.juniper.www.webservice._2007.JPSOAP_Email[] emails) {
        this.emails = emails;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelInventoryContactInfo)) return false;
        JPSOAP_HotelInventoryContactInfo other = (JPSOAP_HotelInventoryContactInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.phoneNumbers==null && other.getPhoneNumbers()==null) || 
             (this.phoneNumbers!=null &&
              java.util.Arrays.equals(this.phoneNumbers, other.getPhoneNumbers()))) &&
            ((this.faxes==null && other.getFaxes()==null) || 
             (this.faxes!=null &&
              java.util.Arrays.equals(this.faxes, other.getFaxes()))) &&
            ((this.emails==null && other.getEmails()==null) || 
             (this.emails!=null &&
              java.util.Arrays.equals(this.emails, other.getEmails())));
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
        if (getFaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getEmails() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEmails());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEmails(), i);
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
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelInventoryContactInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryContactInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("phoneNumbers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumbers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContactNumber"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumber"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("faxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Faxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContactNumber"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("emails");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Emails"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Email"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Email"));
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
