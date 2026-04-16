/**
 * JPSOAP_hotelRatePlanCancellationPolicy.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_hotelRatePlanCancellationPolicy  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervals bookingDate;

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates checkInDates;

    private es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicyRule[] rules;

    private int code;  // attribute

    private int priority;  // attribute

    private boolean onlyEarlyBooking;  // attribute

    private java.lang.String currency;  // attribute

    private boolean nonRefundable;  // attribute

    public JPSOAP_hotelRatePlanCancellationPolicy() {
    }

    public JPSOAP_hotelRatePlanCancellationPolicy(
           java.lang.String name,
           java.lang.String description,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals bookingDate,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates checkInDates,
           es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicyRule[] rules,
           int code,
           int priority,
           boolean onlyEarlyBooking,
           java.lang.String currency,
           boolean nonRefundable) {
           this.name = name;
           this.description = description;
           this.bookingDate = bookingDate;
           this.checkInDates = checkInDates;
           this.rules = rules;
           this.code = code;
           this.priority = priority;
           this.onlyEarlyBooking = onlyEarlyBooking;
           this.currency = currency;
           this.nonRefundable = nonRefundable;
    }


    /**
     * Gets the name value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the bookingDate value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return bookingDate
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervals getBookingDate() {
        return bookingDate;
    }


    /**
     * Sets the bookingDate value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param bookingDate
     */
    public void setBookingDate(es.juniper.www.webservice._2007.JPSOAP_DateIntervals bookingDate) {
        this.bookingDate = bookingDate;
    }


    /**
     * Gets the checkInDates value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return checkInDates
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates getCheckInDates() {
        return checkInDates;
    }


    /**
     * Sets the checkInDates value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param checkInDates
     */
    public void setCheckInDates(es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates checkInDates) {
        this.checkInDates = checkInDates;
    }


    /**
     * Gets the rules value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return rules
     */
    public es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicyRule[] getRules() {
        return rules;
    }


    /**
     * Sets the rules value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param rules
     */
    public void setRules(es.juniper.www.webservice._2007.JPSOAP_hotelRatePlanCancellationPolicyRule[] rules) {
        this.rules = rules;
    }


    /**
     * Gets the code value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }


    /**
     * Gets the priority value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return priority
     */
    public int getPriority() {
        return priority;
    }


    /**
     * Sets the priority value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param priority
     */
    public void setPriority(int priority) {
        this.priority = priority;
    }


    /**
     * Gets the onlyEarlyBooking value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return onlyEarlyBooking
     */
    public boolean isOnlyEarlyBooking() {
        return onlyEarlyBooking;
    }


    /**
     * Sets the onlyEarlyBooking value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param onlyEarlyBooking
     */
    public void setOnlyEarlyBooking(boolean onlyEarlyBooking) {
        this.onlyEarlyBooking = onlyEarlyBooking;
    }


    /**
     * Gets the currency value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the nonRefundable value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @return nonRefundable
     */
    public boolean isNonRefundable() {
        return nonRefundable;
    }


    /**
     * Sets the nonRefundable value for this JPSOAP_hotelRatePlanCancellationPolicy.
     * 
     * @param nonRefundable
     */
    public void setNonRefundable(boolean nonRefundable) {
        this.nonRefundable = nonRefundable;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_hotelRatePlanCancellationPolicy)) return false;
        JPSOAP_hotelRatePlanCancellationPolicy other = (JPSOAP_hotelRatePlanCancellationPolicy) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.bookingDate==null && other.getBookingDate()==null) || 
             (this.bookingDate!=null &&
              this.bookingDate.equals(other.getBookingDate()))) &&
            ((this.checkInDates==null && other.getCheckInDates()==null) || 
             (this.checkInDates!=null &&
              this.checkInDates.equals(other.getCheckInDates()))) &&
            ((this.rules==null && other.getRules()==null) || 
             (this.rules!=null &&
              java.util.Arrays.equals(this.rules, other.getRules()))) &&
            this.code == other.getCode() &&
            this.priority == other.getPriority() &&
            this.onlyEarlyBooking == other.isOnlyEarlyBooking() &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            this.nonRefundable == other.isNonRefundable();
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getBookingDate() != null) {
            _hashCode += getBookingDate().hashCode();
        }
        if (getCheckInDates() != null) {
            _hashCode += getCheckInDates().hashCode();
        }
        if (getRules() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRules());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRules(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getCode();
        _hashCode += getPriority();
        _hashCode += (isOnlyEarlyBooking() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        _hashCode += (isNonRefundable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_hotelRatePlanCancellationPolicy.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicy"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("priority");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Priority"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("onlyEarlyBooking");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OnlyEarlyBooking"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currency");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Currency"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nonRefundable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NonRefundable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingDate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingDate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkInDates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckInDates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsStayDates"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicyRule"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rule"));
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
