/**
 * JP_PaymentReservation.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PaymentReservation  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_PaymentInfo paymentInfo;

    private java.lang.String locator;  // attribute

    private es.juniper.www.webservice._2007.JP_ResStatus status;  // attribute

    public JP_PaymentReservation() {
    }

    public JP_PaymentReservation(
           es.juniper.www.webservice._2007.JP_PaymentInfo paymentInfo,
           java.lang.String locator,
           es.juniper.www.webservice._2007.JP_ResStatus status) {
           this.paymentInfo = paymentInfo;
           this.locator = locator;
           this.status = status;
    }


    /**
     * Gets the paymentInfo value for this JP_PaymentReservation.
     * 
     * @return paymentInfo
     */
    public es.juniper.www.webservice._2007.JP_PaymentInfo getPaymentInfo() {
        return paymentInfo;
    }


    /**
     * Sets the paymentInfo value for this JP_PaymentReservation.
     * 
     * @param paymentInfo
     */
    public void setPaymentInfo(es.juniper.www.webservice._2007.JP_PaymentInfo paymentInfo) {
        this.paymentInfo = paymentInfo;
    }


    /**
     * Gets the locator value for this JP_PaymentReservation.
     * 
     * @return locator
     */
    public java.lang.String getLocator() {
        return locator;
    }


    /**
     * Sets the locator value for this JP_PaymentReservation.
     * 
     * @param locator
     */
    public void setLocator(java.lang.String locator) {
        this.locator = locator;
    }


    /**
     * Gets the status value for this JP_PaymentReservation.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_ResStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_PaymentReservation.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_ResStatus status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PaymentReservation)) return false;
        JP_PaymentReservation other = (JP_PaymentReservation) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.paymentInfo==null && other.getPaymentInfo()==null) || 
             (this.paymentInfo!=null &&
              this.paymentInfo.equals(other.getPaymentInfo()))) &&
            ((this.locator==null && other.getLocator()==null) || 
             (this.locator!=null &&
              this.locator.equals(other.getLocator()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus())));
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
        if (getPaymentInfo() != null) {
            _hashCode += getPaymentInfo().hashCode();
        }
        if (getLocator() != null) {
            _hashCode += getLocator().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PaymentReservation.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentReservation"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("locator");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Locator"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ResStatus"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paymentInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PaymentInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentInfo"));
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
