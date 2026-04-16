/**
 * JP_RentacarBookingRulesOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarBookingRulesOption  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo;

    private es.juniper.www.webservice._2007.JP_BookingCode bookingCode;

    private es.juniper.www.webservice._2007.JP_RentcarRequiredFields rentcarRequiredFields;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost;

    private es.juniper.www.webservice._2007.JP_RentacarPriceInformation priceInformation;

    private es.juniper.www.webservice._2007.JP_RentacarOptionalElements optionalElements;

    private java.lang.String pickUpCode;  // attribute

    private java.lang.String dropOffCode;  // attribute

    private java.lang.String acrissCode;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private boolean paymentOffice;  // attribute

    public JP_RentacarBookingRulesOption() {
    }

    public JP_RentacarBookingRulesOption(
           es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo,
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           es.juniper.www.webservice._2007.JP_RentcarRequiredFields rentcarRequiredFields,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_RentacarPriceInformation priceInformation,
           es.juniper.www.webservice._2007.JP_RentacarOptionalElements optionalElements,
           java.lang.String pickUpCode,
           java.lang.String dropOffCode,
           java.lang.String acrissCode,
           java.lang.String ratePlanCode,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           boolean paymentOffice) {
           this.rentacarInfo = rentacarInfo;
           this.bookingCode = bookingCode;
           this.rentcarRequiredFields = rentcarRequiredFields;
           this.cancellationPolicy = cancellationPolicy;
           this.cancellationPolicyCost = cancellationPolicyCost;
           this.priceInformation = priceInformation;
           this.optionalElements = optionalElements;
           this.pickUpCode = pickUpCode;
           this.dropOffCode = dropOffCode;
           this.acrissCode = acrissCode;
           this.ratePlanCode = ratePlanCode;
           this.status = status;
           this.paymentOffice = paymentOffice;
    }


    /**
     * Gets the rentacarInfo value for this JP_RentacarBookingRulesOption.
     * 
     * @return rentacarInfo
     */
    public es.juniper.www.webservice._2007.JP_RentacarInfo getRentacarInfo() {
        return rentacarInfo;
    }


    /**
     * Sets the rentacarInfo value for this JP_RentacarBookingRulesOption.
     * 
     * @param rentacarInfo
     */
    public void setRentacarInfo(es.juniper.www.webservice._2007.JP_RentacarInfo rentacarInfo) {
        this.rentacarInfo = rentacarInfo;
    }


    /**
     * Gets the bookingCode value for this JP_RentacarBookingRulesOption.
     * 
     * @return bookingCode
     */
    public es.juniper.www.webservice._2007.JP_BookingCode getBookingCode() {
        return bookingCode;
    }


    /**
     * Sets the bookingCode value for this JP_RentacarBookingRulesOption.
     * 
     * @param bookingCode
     */
    public void setBookingCode(es.juniper.www.webservice._2007.JP_BookingCode bookingCode) {
        this.bookingCode = bookingCode;
    }


    /**
     * Gets the rentcarRequiredFields value for this JP_RentacarBookingRulesOption.
     * 
     * @return rentcarRequiredFields
     */
    public es.juniper.www.webservice._2007.JP_RentcarRequiredFields getRentcarRequiredFields() {
        return rentcarRequiredFields;
    }


    /**
     * Sets the rentcarRequiredFields value for this JP_RentacarBookingRulesOption.
     * 
     * @param rentcarRequiredFields
     */
    public void setRentcarRequiredFields(es.juniper.www.webservice._2007.JP_RentcarRequiredFields rentcarRequiredFields) {
        this.rentcarRequiredFields = rentcarRequiredFields;
    }


    /**
     * Gets the cancellationPolicy value for this JP_RentacarBookingRulesOption.
     * 
     * @return cancellationPolicy
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this JP_RentacarBookingRulesOption.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the cancellationPolicyCost value for this JP_RentacarBookingRulesOption.
     * 
     * @return cancellationPolicyCost
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicyCost() {
        return cancellationPolicyCost;
    }


    /**
     * Sets the cancellationPolicyCost value for this JP_RentacarBookingRulesOption.
     * 
     * @param cancellationPolicyCost
     */
    public void setCancellationPolicyCost(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost) {
        this.cancellationPolicyCost = cancellationPolicyCost;
    }


    /**
     * Gets the priceInformation value for this JP_RentacarBookingRulesOption.
     * 
     * @return priceInformation
     */
    public es.juniper.www.webservice._2007.JP_RentacarPriceInformation getPriceInformation() {
        return priceInformation;
    }


    /**
     * Sets the priceInformation value for this JP_RentacarBookingRulesOption.
     * 
     * @param priceInformation
     */
    public void setPriceInformation(es.juniper.www.webservice._2007.JP_RentacarPriceInformation priceInformation) {
        this.priceInformation = priceInformation;
    }


    /**
     * Gets the optionalElements value for this JP_RentacarBookingRulesOption.
     * 
     * @return optionalElements
     */
    public es.juniper.www.webservice._2007.JP_RentacarOptionalElements getOptionalElements() {
        return optionalElements;
    }


    /**
     * Sets the optionalElements value for this JP_RentacarBookingRulesOption.
     * 
     * @param optionalElements
     */
    public void setOptionalElements(es.juniper.www.webservice._2007.JP_RentacarOptionalElements optionalElements) {
        this.optionalElements = optionalElements;
    }


    /**
     * Gets the pickUpCode value for this JP_RentacarBookingRulesOption.
     * 
     * @return pickUpCode
     */
    public java.lang.String getPickUpCode() {
        return pickUpCode;
    }


    /**
     * Sets the pickUpCode value for this JP_RentacarBookingRulesOption.
     * 
     * @param pickUpCode
     */
    public void setPickUpCode(java.lang.String pickUpCode) {
        this.pickUpCode = pickUpCode;
    }


    /**
     * Gets the dropOffCode value for this JP_RentacarBookingRulesOption.
     * 
     * @return dropOffCode
     */
    public java.lang.String getDropOffCode() {
        return dropOffCode;
    }


    /**
     * Sets the dropOffCode value for this JP_RentacarBookingRulesOption.
     * 
     * @param dropOffCode
     */
    public void setDropOffCode(java.lang.String dropOffCode) {
        this.dropOffCode = dropOffCode;
    }


    /**
     * Gets the acrissCode value for this JP_RentacarBookingRulesOption.
     * 
     * @return acrissCode
     */
    public java.lang.String getAcrissCode() {
        return acrissCode;
    }


    /**
     * Sets the acrissCode value for this JP_RentacarBookingRulesOption.
     * 
     * @param acrissCode
     */
    public void setAcrissCode(java.lang.String acrissCode) {
        this.acrissCode = acrissCode;
    }


    /**
     * Gets the ratePlanCode value for this JP_RentacarBookingRulesOption.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_RentacarBookingRulesOption.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the status value for this JP_RentacarBookingRulesOption.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_RentacarBookingRulesOption.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the paymentOffice value for this JP_RentacarBookingRulesOption.
     * 
     * @return paymentOffice
     */
    public boolean isPaymentOffice() {
        return paymentOffice;
    }


    /**
     * Sets the paymentOffice value for this JP_RentacarBookingRulesOption.
     * 
     * @param paymentOffice
     */
    public void setPaymentOffice(boolean paymentOffice) {
        this.paymentOffice = paymentOffice;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarBookingRulesOption)) return false;
        JP_RentacarBookingRulesOption other = (JP_RentacarBookingRulesOption) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.rentacarInfo==null && other.getRentacarInfo()==null) || 
             (this.rentacarInfo!=null &&
              this.rentacarInfo.equals(other.getRentacarInfo()))) &&
            ((this.bookingCode==null && other.getBookingCode()==null) || 
             (this.bookingCode!=null &&
              this.bookingCode.equals(other.getBookingCode()))) &&
            ((this.rentcarRequiredFields==null && other.getRentcarRequiredFields()==null) || 
             (this.rentcarRequiredFields!=null &&
              this.rentcarRequiredFields.equals(other.getRentcarRequiredFields()))) &&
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
            ((this.pickUpCode==null && other.getPickUpCode()==null) || 
             (this.pickUpCode!=null &&
              this.pickUpCode.equals(other.getPickUpCode()))) &&
            ((this.dropOffCode==null && other.getDropOffCode()==null) || 
             (this.dropOffCode!=null &&
              this.dropOffCode.equals(other.getDropOffCode()))) &&
            ((this.acrissCode==null && other.getAcrissCode()==null) || 
             (this.acrissCode!=null &&
              this.acrissCode.equals(other.getAcrissCode()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            this.paymentOffice == other.isPaymentOffice();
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
        if (getRentacarInfo() != null) {
            _hashCode += getRentacarInfo().hashCode();
        }
        if (getBookingCode() != null) {
            _hashCode += getBookingCode().hashCode();
        }
        if (getRentcarRequiredFields() != null) {
            _hashCode += getRentcarRequiredFields().hashCode();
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
        if (getPickUpCode() != null) {
            _hashCode += getPickUpCode().hashCode();
        }
        if (getDropOffCode() != null) {
            _hashCode += getDropOffCode().hashCode();
        }
        if (getAcrissCode() != null) {
            _hashCode += getAcrissCode().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        _hashCode += (isPaymentOffice() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarBookingRulesOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesOption"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("pickUpCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PickUpCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dropOffCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DropOffCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("acrissCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AcrissCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paymentOffice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaymentOffice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingCode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentcarRequiredFields");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentcarRequiredFields"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentcarRequiredFields"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarPriceInformation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarOptionalElements"));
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
