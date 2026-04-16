/**
 * JP_FlightBookingRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightBookingRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_BookingCode bookingCode;

    private es.juniper.www.webservice._2007.JP_FlightRequiredFields flightRequiredFields;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost;

    private es.juniper.www.webservice._2007.JP_AdditionalPolicy[][] additionalPolicies;

    private es.juniper.www.webservice._2007.JP_FlightPriceInformation priceInformation;

    private es.juniper.www.webservice._2007.JP_OptionalElements optionalElements;

    private es.juniper.www.webservice._2007.JP_FareGroup fareGroup;

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private java.lang.String source;  // attribute

    private java.lang.String direction;  // attribute

    private boolean lowCost;  // attribute

    private java.lang.String additionalnformation;  // attribute

    public JP_FlightBookingRules() {
    }

    public JP_FlightBookingRules(
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           es.juniper.www.webservice._2007.JP_FlightRequiredFields flightRequiredFields,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_AdditionalPolicy[][] additionalPolicies,
           es.juniper.www.webservice._2007.JP_FlightPriceInformation priceInformation,
           es.juniper.www.webservice._2007.JP_OptionalElements optionalElements,
           es.juniper.www.webservice._2007.JP_FareGroup fareGroup,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           java.lang.String source,
           java.lang.String direction,
           boolean lowCost,
           java.lang.String additionalnformation) {
           this.bookingCode = bookingCode;
           this.flightRequiredFields = flightRequiredFields;
           this.cancellationPolicy = cancellationPolicy;
           this.cancellationPolicyCost = cancellationPolicyCost;
           this.additionalPolicies = additionalPolicies;
           this.priceInformation = priceInformation;
           this.optionalElements = optionalElements;
           this.fareGroup = fareGroup;
           this.status = status;
           this.source = source;
           this.direction = direction;
           this.lowCost = lowCost;
           this.additionalnformation = additionalnformation;
    }


    /**
     * Gets the bookingCode value for this JP_FlightBookingRules.
     * 
     * @return bookingCode
     */
    public es.juniper.www.webservice._2007.JP_BookingCode getBookingCode() {
        return bookingCode;
    }


    /**
     * Sets the bookingCode value for this JP_FlightBookingRules.
     * 
     * @param bookingCode
     */
    public void setBookingCode(es.juniper.www.webservice._2007.JP_BookingCode bookingCode) {
        this.bookingCode = bookingCode;
    }


    /**
     * Gets the flightRequiredFields value for this JP_FlightBookingRules.
     * 
     * @return flightRequiredFields
     */
    public es.juniper.www.webservice._2007.JP_FlightRequiredFields getFlightRequiredFields() {
        return flightRequiredFields;
    }


    /**
     * Sets the flightRequiredFields value for this JP_FlightBookingRules.
     * 
     * @param flightRequiredFields
     */
    public void setFlightRequiredFields(es.juniper.www.webservice._2007.JP_FlightRequiredFields flightRequiredFields) {
        this.flightRequiredFields = flightRequiredFields;
    }


    /**
     * Gets the cancellationPolicy value for this JP_FlightBookingRules.
     * 
     * @return cancellationPolicy
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this JP_FlightBookingRules.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the cancellationPolicyCost value for this JP_FlightBookingRules.
     * 
     * @return cancellationPolicyCost
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicyCost() {
        return cancellationPolicyCost;
    }


    /**
     * Sets the cancellationPolicyCost value for this JP_FlightBookingRules.
     * 
     * @param cancellationPolicyCost
     */
    public void setCancellationPolicyCost(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost) {
        this.cancellationPolicyCost = cancellationPolicyCost;
    }


    /**
     * Gets the additionalPolicies value for this JP_FlightBookingRules.
     * 
     * @return additionalPolicies
     */
    public es.juniper.www.webservice._2007.JP_AdditionalPolicy[][] getAdditionalPolicies() {
        return additionalPolicies;
    }


    /**
     * Sets the additionalPolicies value for this JP_FlightBookingRules.
     * 
     * @param additionalPolicies
     */
    public void setAdditionalPolicies(es.juniper.www.webservice._2007.JP_AdditionalPolicy[][] additionalPolicies) {
        this.additionalPolicies = additionalPolicies;
    }


    /**
     * Gets the priceInformation value for this JP_FlightBookingRules.
     * 
     * @return priceInformation
     */
    public es.juniper.www.webservice._2007.JP_FlightPriceInformation getPriceInformation() {
        return priceInformation;
    }


    /**
     * Sets the priceInformation value for this JP_FlightBookingRules.
     * 
     * @param priceInformation
     */
    public void setPriceInformation(es.juniper.www.webservice._2007.JP_FlightPriceInformation priceInformation) {
        this.priceInformation = priceInformation;
    }


    /**
     * Gets the optionalElements value for this JP_FlightBookingRules.
     * 
     * @return optionalElements
     */
    public es.juniper.www.webservice._2007.JP_OptionalElements getOptionalElements() {
        return optionalElements;
    }


    /**
     * Sets the optionalElements value for this JP_FlightBookingRules.
     * 
     * @param optionalElements
     */
    public void setOptionalElements(es.juniper.www.webservice._2007.JP_OptionalElements optionalElements) {
        this.optionalElements = optionalElements;
    }


    /**
     * Gets the fareGroup value for this JP_FlightBookingRules.
     * 
     * @return fareGroup
     */
    public es.juniper.www.webservice._2007.JP_FareGroup getFareGroup() {
        return fareGroup;
    }


    /**
     * Sets the fareGroup value for this JP_FlightBookingRules.
     * 
     * @param fareGroup
     */
    public void setFareGroup(es.juniper.www.webservice._2007.JP_FareGroup fareGroup) {
        this.fareGroup = fareGroup;
    }


    /**
     * Gets the status value for this JP_FlightBookingRules.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_FlightBookingRules.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the source value for this JP_FlightBookingRules.
     * 
     * @return source
     */
    public java.lang.String getSource() {
        return source;
    }


    /**
     * Sets the source value for this JP_FlightBookingRules.
     * 
     * @param source
     */
    public void setSource(java.lang.String source) {
        this.source = source;
    }


    /**
     * Gets the direction value for this JP_FlightBookingRules.
     * 
     * @return direction
     */
    public java.lang.String getDirection() {
        return direction;
    }


    /**
     * Sets the direction value for this JP_FlightBookingRules.
     * 
     * @param direction
     */
    public void setDirection(java.lang.String direction) {
        this.direction = direction;
    }


    /**
     * Gets the lowCost value for this JP_FlightBookingRules.
     * 
     * @return lowCost
     */
    public boolean isLowCost() {
        return lowCost;
    }


    /**
     * Sets the lowCost value for this JP_FlightBookingRules.
     * 
     * @param lowCost
     */
    public void setLowCost(boolean lowCost) {
        this.lowCost = lowCost;
    }


    /**
     * Gets the additionalnformation value for this JP_FlightBookingRules.
     * 
     * @return additionalnformation
     */
    public java.lang.String getAdditionalnformation() {
        return additionalnformation;
    }


    /**
     * Sets the additionalnformation value for this JP_FlightBookingRules.
     * 
     * @param additionalnformation
     */
    public void setAdditionalnformation(java.lang.String additionalnformation) {
        this.additionalnformation = additionalnformation;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightBookingRules)) return false;
        JP_FlightBookingRules other = (JP_FlightBookingRules) obj;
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
            ((this.flightRequiredFields==null && other.getFlightRequiredFields()==null) || 
             (this.flightRequiredFields!=null &&
              this.flightRequiredFields.equals(other.getFlightRequiredFields()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.cancellationPolicyCost==null && other.getCancellationPolicyCost()==null) || 
             (this.cancellationPolicyCost!=null &&
              this.cancellationPolicyCost.equals(other.getCancellationPolicyCost()))) &&
            ((this.additionalPolicies==null && other.getAdditionalPolicies()==null) || 
             (this.additionalPolicies!=null &&
              java.util.Arrays.equals(this.additionalPolicies, other.getAdditionalPolicies()))) &&
            ((this.priceInformation==null && other.getPriceInformation()==null) || 
             (this.priceInformation!=null &&
              this.priceInformation.equals(other.getPriceInformation()))) &&
            ((this.optionalElements==null && other.getOptionalElements()==null) || 
             (this.optionalElements!=null &&
              this.optionalElements.equals(other.getOptionalElements()))) &&
            ((this.fareGroup==null && other.getFareGroup()==null) || 
             (this.fareGroup!=null &&
              this.fareGroup.equals(other.getFareGroup()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.source==null && other.getSource()==null) || 
             (this.source!=null &&
              this.source.equals(other.getSource()))) &&
            ((this.direction==null && other.getDirection()==null) || 
             (this.direction!=null &&
              this.direction.equals(other.getDirection()))) &&
            this.lowCost == other.isLowCost() &&
            ((this.additionalnformation==null && other.getAdditionalnformation()==null) || 
             (this.additionalnformation!=null &&
              this.additionalnformation.equals(other.getAdditionalnformation())));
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
        if (getFlightRequiredFields() != null) {
            _hashCode += getFlightRequiredFields().hashCode();
        }
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        if (getCancellationPolicyCost() != null) {
            _hashCode += getCancellationPolicyCost().hashCode();
        }
        if (getAdditionalPolicies() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdditionalPolicies());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdditionalPolicies(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPriceInformation() != null) {
            _hashCode += getPriceInformation().hashCode();
        }
        if (getOptionalElements() != null) {
            _hashCode += getOptionalElements().hashCode();
        }
        if (getFareGroup() != null) {
            _hashCode += getFareGroup().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getSource() != null) {
            _hashCode += getSource().hashCode();
        }
        if (getDirection() != null) {
            _hashCode += getDirection().hashCode();
        }
        _hashCode += (isLowCost() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getAdditionalnformation() != null) {
            _hashCode += getAdditionalnformation().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightBookingRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("source");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Source"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("direction");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Direction"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("lowCost");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LowCost"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("additionalnformation");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Additionalnformation"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingCode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightRequiredFields");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightRequiredFields"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRequiredFields"));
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
        elemField.setFieldName("additionalPolicies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalPolicies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalPoliciesGroup"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalPoliciesGroup"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("priceInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PriceInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightPriceInformation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fareGroup");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroup"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroup"));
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
