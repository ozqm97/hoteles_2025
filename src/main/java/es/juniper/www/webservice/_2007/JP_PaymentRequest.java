/**
 * JP_PaymentRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PaymentRequest  implements java.io.Serializable {
    private java.lang.String checkPaymentToken;

    private es.juniper.www.webservice._2007.JP_Payment payment;

    private es.juniper.www.webservice._2007.JP_Refund refund;

    private java.lang.String reservationLocator;  // attribute

    public JP_PaymentRequest() {
    }

    public JP_PaymentRequest(
           java.lang.String checkPaymentToken,
           es.juniper.www.webservice._2007.JP_Payment payment,
           es.juniper.www.webservice._2007.JP_Refund refund,
           java.lang.String reservationLocator) {
           this.checkPaymentToken = checkPaymentToken;
           this.payment = payment;
           this.refund = refund;
           this.reservationLocator = reservationLocator;
    }


    /**
     * Gets the checkPaymentToken value for this JP_PaymentRequest.
     * 
     * @return checkPaymentToken
     */
    public java.lang.String getCheckPaymentToken() {
        return checkPaymentToken;
    }


    /**
     * Sets the checkPaymentToken value for this JP_PaymentRequest.
     * 
     * @param checkPaymentToken
     */
    public void setCheckPaymentToken(java.lang.String checkPaymentToken) {
        this.checkPaymentToken = checkPaymentToken;
    }


    /**
     * Gets the payment value for this JP_PaymentRequest.
     * 
     * @return payment
     */
    public es.juniper.www.webservice._2007.JP_Payment getPayment() {
        return payment;
    }


    /**
     * Sets the payment value for this JP_PaymentRequest.
     * 
     * @param payment
     */
    public void setPayment(es.juniper.www.webservice._2007.JP_Payment payment) {
        this.payment = payment;
    }


    /**
     * Gets the refund value for this JP_PaymentRequest.
     * 
     * @return refund
     */
    public es.juniper.www.webservice._2007.JP_Refund getRefund() {
        return refund;
    }


    /**
     * Sets the refund value for this JP_PaymentRequest.
     * 
     * @param refund
     */
    public void setRefund(es.juniper.www.webservice._2007.JP_Refund refund) {
        this.refund = refund;
    }


    /**
     * Gets the reservationLocator value for this JP_PaymentRequest.
     * 
     * @return reservationLocator
     */
    public java.lang.String getReservationLocator() {
        return reservationLocator;
    }


    /**
     * Sets the reservationLocator value for this JP_PaymentRequest.
     * 
     * @param reservationLocator
     */
    public void setReservationLocator(java.lang.String reservationLocator) {
        this.reservationLocator = reservationLocator;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PaymentRequest)) return false;
        JP_PaymentRequest other = (JP_PaymentRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.checkPaymentToken==null && other.getCheckPaymentToken()==null) || 
             (this.checkPaymentToken!=null &&
              this.checkPaymentToken.equals(other.getCheckPaymentToken()))) &&
            ((this.payment==null && other.getPayment()==null) || 
             (this.payment!=null &&
              this.payment.equals(other.getPayment()))) &&
            ((this.refund==null && other.getRefund()==null) || 
             (this.refund!=null &&
              this.refund.equals(other.getRefund()))) &&
            ((this.reservationLocator==null && other.getReservationLocator()==null) || 
             (this.reservationLocator!=null &&
              this.reservationLocator.equals(other.getReservationLocator())));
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
        if (getCheckPaymentToken() != null) {
            _hashCode += getCheckPaymentToken().hashCode();
        }
        if (getPayment() != null) {
            _hashCode += getPayment().hashCode();
        }
        if (getRefund() != null) {
            _hashCode += getRefund().hashCode();
        }
        if (getReservationLocator() != null) {
            _hashCode += getReservationLocator().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PaymentRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PaymentRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("reservationLocator");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ReservationLocator"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkPaymentToken");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckPaymentToken"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("payment");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Payment"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Payment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("refund");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Refund"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Refund"));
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
