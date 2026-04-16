/**
 * JP_HotelOptionBookingRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelOptionBookingRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_BookingCode bookingCode;

    private es.juniper.www.webservice._2007.JP_HotelRequiredFields hotelRequiredFields;

    private java.lang.Object virtualCreditCardPayment;

    private es.juniper.www.webservice._2007.JP_VirtualCreditCardInfo virtualCreditCardInfo;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost;

    private es.juniper.www.webservice._2007.JP_HotelOptionCheckAvail priceInformation;

    private es.juniper.www.webservice._2007.JP_HotelOptionalElements optionalElements;

    private boolean paymentDestination;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    public JP_HotelOptionBookingRules() {
    }

    public JP_HotelOptionBookingRules(
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           es.juniper.www.webservice._2007.JP_HotelRequiredFields hotelRequiredFields,
           java.lang.Object virtualCreditCardPayment,
           es.juniper.www.webservice._2007.JP_VirtualCreditCardInfo virtualCreditCardInfo,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_HotelOptionCheckAvail priceInformation,
           es.juniper.www.webservice._2007.JP_HotelOptionalElements optionalElements,
           boolean paymentDestination,
           es.juniper.www.webservice._2007.JP_AvailStatus status) {
           this.bookingCode = bookingCode;
           this.hotelRequiredFields = hotelRequiredFields;
           this.virtualCreditCardPayment = virtualCreditCardPayment;
           this.virtualCreditCardInfo = virtualCreditCardInfo;
           this.cancellationPolicy = cancellationPolicy;
           this.cancellationPolicyCost = cancellationPolicyCost;
           this.priceInformation = priceInformation;
           this.optionalElements = optionalElements;
           this.paymentDestination = paymentDestination;
           this.status = status;
    }


    /**
     * Gets the bookingCode value for this JP_HotelOptionBookingRules.
     * 
     * @return bookingCode
     */
    public es.juniper.www.webservice._2007.JP_BookingCode getBookingCode() {
        return bookingCode;
    }


    /**
     * Sets the bookingCode value for this JP_HotelOptionBookingRules.
     * 
     * @param bookingCode
     */
    public void setBookingCode(es.juniper.www.webservice._2007.JP_BookingCode bookingCode) {
        this.bookingCode = bookingCode;
    }


    /**
     * Gets the hotelRequiredFields value for this JP_HotelOptionBookingRules.
     * 
     * @return hotelRequiredFields
     */
    public es.juniper.www.webservice._2007.JP_HotelRequiredFields getHotelRequiredFields() {
        return hotelRequiredFields;
    }


    /**
     * Sets the hotelRequiredFields value for this JP_HotelOptionBookingRules.
     * 
     * @param hotelRequiredFields
     */
    public void setHotelRequiredFields(es.juniper.www.webservice._2007.JP_HotelRequiredFields hotelRequiredFields) {
        this.hotelRequiredFields = hotelRequiredFields;
    }


    /**
     * Gets the virtualCreditCardPayment value for this JP_HotelOptionBookingRules.
     * 
     * @return virtualCreditCardPayment
     */
    public java.lang.Object getVirtualCreditCardPayment() {
        return virtualCreditCardPayment;
    }


    /**
     * Sets the virtualCreditCardPayment value for this JP_HotelOptionBookingRules.
     * 
     * @param virtualCreditCardPayment
     */
    public void setVirtualCreditCardPayment(java.lang.Object virtualCreditCardPayment) {
        this.virtualCreditCardPayment = virtualCreditCardPayment;
    }


    /**
     * Gets the virtualCreditCardInfo value for this JP_HotelOptionBookingRules.
     * 
     * @return virtualCreditCardInfo
     */
    public es.juniper.www.webservice._2007.JP_VirtualCreditCardInfo getVirtualCreditCardInfo() {
        return virtualCreditCardInfo;
    }


    /**
     * Sets the virtualCreditCardInfo value for this JP_HotelOptionBookingRules.
     * 
     * @param virtualCreditCardInfo
     */
    public void setVirtualCreditCardInfo(es.juniper.www.webservice._2007.JP_VirtualCreditCardInfo virtualCreditCardInfo) {
        this.virtualCreditCardInfo = virtualCreditCardInfo;
    }


    /**
     * Gets the cancellationPolicy value for this JP_HotelOptionBookingRules.
     * 
     * @return cancellationPolicy
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this JP_HotelOptionBookingRules.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the cancellationPolicyCost value for this JP_HotelOptionBookingRules.
     * 
     * @return cancellationPolicyCost
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicyCost() {
        return cancellationPolicyCost;
    }


    /**
     * Sets the cancellationPolicyCost value for this JP_HotelOptionBookingRules.
     * 
     * @param cancellationPolicyCost
     */
    public void setCancellationPolicyCost(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost) {
        this.cancellationPolicyCost = cancellationPolicyCost;
    }


    /**
     * Gets the priceInformation value for this JP_HotelOptionBookingRules.
     * 
     * @return priceInformation
     */
    public es.juniper.www.webservice._2007.JP_HotelOptionCheckAvail getPriceInformation() {
        return priceInformation;
    }


    /**
     * Sets the priceInformation value for this JP_HotelOptionBookingRules.
     * 
     * @param priceInformation
     */
    public void setPriceInformation(es.juniper.www.webservice._2007.JP_HotelOptionCheckAvail priceInformation) {
        this.priceInformation = priceInformation;
    }


    /**
     * Gets the optionalElements value for this JP_HotelOptionBookingRules.
     * 
     * @return optionalElements
     */
    public es.juniper.www.webservice._2007.JP_HotelOptionalElements getOptionalElements() {
        return optionalElements;
    }


    /**
     * Sets the optionalElements value for this JP_HotelOptionBookingRules.
     * 
     * @param optionalElements
     */
    public void setOptionalElements(es.juniper.www.webservice._2007.JP_HotelOptionalElements optionalElements) {
        this.optionalElements = optionalElements;
    }


    /**
     * Gets the paymentDestination value for this JP_HotelOptionBookingRules.
     * 
     * @return paymentDestination
     */
    public boolean isPaymentDestination() {
        return paymentDestination;
    }


    /**
     * Sets the paymentDestination value for this JP_HotelOptionBookingRules.
     * 
     * @param paymentDestination
     */
    public void setPaymentDestination(boolean paymentDestination) {
        this.paymentDestination = paymentDestination;
    }


    /**
     * Gets the status value for this JP_HotelOptionBookingRules.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_HotelOptionBookingRules.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelOptionBookingRules)) return false;
        JP_HotelOptionBookingRules other = (JP_HotelOptionBookingRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.bookingCode==null && other.getBookingCode()==null) || 
             (this.bookingCode!=null &&
              this.bookingCode.equals(other.getBookingCode()))) &&
            ((this.hotelRequiredFields==null && other.getHotelRequiredFields()==null) || 
             (this.hotelRequiredFields!=null &&
              this.hotelRequiredFields.equals(other.getHotelRequiredFields()))) &&
            ((this.virtualCreditCardPayment==null && other.getVirtualCreditCardPayment()==null) || 
             (this.virtualCreditCardPayment!=null &&
              this.virtualCreditCardPayment.equals(other.getVirtualCreditCardPayment()))) &&
            ((this.virtualCreditCardInfo==null && other.getVirtualCreditCardInfo()==null) || 
             (this.virtualCreditCardInfo!=null &&
              this.virtualCreditCardInfo.equals(other.getVirtualCreditCardInfo()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.cancellationPolicyCost==null && other.getCancellationPolicyCost()==null) || 
             (this.cancellationPolicyCost!=null &&
              this.cancellationPolicyCost.equals(other.getCancellationPolicyCost()))) &&
            ((this.priceInformation==null && other.getPriceInformation()==null) || 
             (this.priceInformation!=null &&
              this.priceInformation.equals(other.getPriceInformation()))) &&
            ((this.optionalElements==null && other.getOptionalElements()==null) || 
             (this.optionalElements!=null &&
              this.optionalElements.equals(other.getOptionalElements()))) &&
            this.paymentDestination == other.isPaymentDestination() &&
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
        if (getBookingCode() != null) {
            _hashCode += getBookingCode().hashCode();
        }
        if (getHotelRequiredFields() != null) {
            _hashCode += getHotelRequiredFields().hashCode();
        }
        if (getVirtualCreditCardPayment() != null) {
            _hashCode += getVirtualCreditCardPayment().hashCode();
        }
        if (getVirtualCreditCardInfo() != null) {
            _hashCode += getVirtualCreditCardInfo().hashCode();
        }
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        if (getCancellationPolicyCost() != null) {
            _hashCode += getCancellationPolicyCost().hashCode();
        }
        if (getPriceInformation() != null) {
            _hashCode += getPriceInformation().hashCode();
        }
        if (getOptionalElements() != null) {
            _hashCode += getOptionalElements().hashCode();
        }
        _hashCode += (isPaymentDestination() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelOptionBookingRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionBookingRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentDestination");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentDestination"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingCode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelRequiredFields");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRequiredFields"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRequiredFields"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("virtualCreditCardPayment");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VirtualCreditCardPayment"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "anyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("virtualCreditCardInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VirtualCreditCardInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VirtualCreditCardInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicyCost");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicyCost"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("priceInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PriceInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionCheckAvail"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionalElements"));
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
