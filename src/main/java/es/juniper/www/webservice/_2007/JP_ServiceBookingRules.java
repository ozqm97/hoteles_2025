/**
 * JP_ServiceBookingRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceBookingRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_BookingCode bookingCode;

    private es.juniper.www.webservice._2007.JP_ServiceRequiredFields serviceRequiredFields;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] cancellationPolicies;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost;

    private es.juniper.www.webservice._2007.JP_PriceInformationService priceInformation;

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private int destinationZone;  // attribute

    private java.lang.String code;  // attribute

    public JP_ServiceBookingRules() {
    }

    public JP_ServiceBookingRules(
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           es.juniper.www.webservice._2007.JP_ServiceRequiredFields serviceRequiredFields,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] cancellationPolicies,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_PriceInformationService priceInformation,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           java.util.Date start,
           java.util.Date end,
           int destinationZone,
           java.lang.String code) {
           this.bookingCode = bookingCode;
           this.serviceRequiredFields = serviceRequiredFields;
           this.cancellationPolicies = cancellationPolicies;
           this.cancellationPolicy = cancellationPolicy;
           this.cancellationPolicyCost = cancellationPolicyCost;
           this.priceInformation = priceInformation;
           this.status = status;
           this.start = start;
           this.end = end;
           this.destinationZone = destinationZone;
           this.code = code;
    }


    /**
     * Gets the bookingCode value for this JP_ServiceBookingRules.
     * 
     * @return bookingCode
     */
    public es.juniper.www.webservice._2007.JP_BookingCode getBookingCode() {
        return bookingCode;
    }


    /**
     * Sets the bookingCode value for this JP_ServiceBookingRules.
     * 
     * @param bookingCode
     */
    public void setBookingCode(es.juniper.www.webservice._2007.JP_BookingCode bookingCode) {
        this.bookingCode = bookingCode;
    }


    /**
     * Gets the serviceRequiredFields value for this JP_ServiceBookingRules.
     * 
     * @return serviceRequiredFields
     */
    public es.juniper.www.webservice._2007.JP_ServiceRequiredFields getServiceRequiredFields() {
        return serviceRequiredFields;
    }


    /**
     * Sets the serviceRequiredFields value for this JP_ServiceBookingRules.
     * 
     * @param serviceRequiredFields
     */
    public void setServiceRequiredFields(es.juniper.www.webservice._2007.JP_ServiceRequiredFields serviceRequiredFields) {
        this.serviceRequiredFields = serviceRequiredFields;
    }


    /**
     * Gets the cancellationPolicies value for this JP_ServiceBookingRules.
     * 
     * @return cancellationPolicies
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] getCancellationPolicies() {
        return cancellationPolicies;
    }


    /**
     * Sets the cancellationPolicies value for this JP_ServiceBookingRules.
     * 
     * @param cancellationPolicies
     */
    public void setCancellationPolicies(es.juniper.www.webservice._2007.JP_CancellationPolicyRules[] cancellationPolicies) {
        this.cancellationPolicies = cancellationPolicies;
    }


    /**
     * Gets the cancellationPolicy value for this JP_ServiceBookingRules.
     * 
     * @return cancellationPolicy
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this JP_ServiceBookingRules.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the cancellationPolicyCost value for this JP_ServiceBookingRules.
     * 
     * @return cancellationPolicyCost
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicyCost() {
        return cancellationPolicyCost;
    }


    /**
     * Sets the cancellationPolicyCost value for this JP_ServiceBookingRules.
     * 
     * @param cancellationPolicyCost
     */
    public void setCancellationPolicyCost(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost) {
        this.cancellationPolicyCost = cancellationPolicyCost;
    }


    /**
     * Gets the priceInformation value for this JP_ServiceBookingRules.
     * 
     * @return priceInformation
     */
    public es.juniper.www.webservice._2007.JP_PriceInformationService getPriceInformation() {
        return priceInformation;
    }


    /**
     * Sets the priceInformation value for this JP_ServiceBookingRules.
     * 
     * @param priceInformation
     */
    public void setPriceInformation(es.juniper.www.webservice._2007.JP_PriceInformationService priceInformation) {
        this.priceInformation = priceInformation;
    }


    /**
     * Gets the status value for this JP_ServiceBookingRules.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_ServiceBookingRules.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the start value for this JP_ServiceBookingRules.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_ServiceBookingRules.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_ServiceBookingRules.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_ServiceBookingRules.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the destinationZone value for this JP_ServiceBookingRules.
     * 
     * @return destinationZone
     */
    public int getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_ServiceBookingRules.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(int destinationZone) {
        this.destinationZone = destinationZone;
    }


    /**
     * Gets the code value for this JP_ServiceBookingRules.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceBookingRules.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceBookingRules)) return false;
        JP_ServiceBookingRules other = (JP_ServiceBookingRules) obj;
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
            ((this.serviceRequiredFields==null && other.getServiceRequiredFields()==null) || 
             (this.serviceRequiredFields!=null &&
              this.serviceRequiredFields.equals(other.getServiceRequiredFields()))) &&
            ((this.cancellationPolicies==null && other.getCancellationPolicies()==null) || 
             (this.cancellationPolicies!=null &&
              java.util.Arrays.equals(this.cancellationPolicies, other.getCancellationPolicies()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.cancellationPolicyCost==null && other.getCancellationPolicyCost()==null) || 
             (this.cancellationPolicyCost!=null &&
              this.cancellationPolicyCost.equals(other.getCancellationPolicyCost()))) &&
            ((this.priceInformation==null && other.getPriceInformation()==null) || 
             (this.priceInformation!=null &&
              this.priceInformation.equals(other.getPriceInformation()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            this.destinationZone == other.getDestinationZone() &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode())));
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
        if (getServiceRequiredFields() != null) {
            _hashCode += getServiceRequiredFields().hashCode();
        }
        if (getCancellationPolicies() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCancellationPolicies());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCancellationPolicies(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        _hashCode += getDestinationZone();
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceBookingRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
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
        elemField.setFieldName("serviceRequiredFields");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceRequiredFields"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceRequiredFields"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationService"));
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
