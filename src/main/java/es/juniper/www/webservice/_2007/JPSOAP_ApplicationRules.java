/**
 * JPSOAP_ApplicationRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_ApplicationRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates stayDates;

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkInDates;

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkOutDates;

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervals bookingDates;

    private es.juniper.www.webservice._2007.JPSOAP_LengthOfStay[] stayRestrictions;

    private es.juniper.www.webservice._2007.JPSOAP_BookingInAdvance bookingInAdvance;

    private es.juniper.www.webservice._2007.JPSOAP_OccupanciesRules occupancyRules;

    private boolean mustMatchAllStayDates;  // attribute

    private boolean applyAllStayIfMatchAnyDate;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_ApplicationRuleQuotation quotation;  // attribute

    public JPSOAP_ApplicationRules() {
    }

    public JPSOAP_ApplicationRules(
    		boolean mustMatchAllStayDates,
            boolean applyAllStayIfMatchAnyDate,
            es.juniper.www.webservice._2007.JPSOAP_ApplicationRuleQuotation quotation,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates stayDates,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkInDates,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkOutDates,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals bookingDates,
           es.juniper.www.webservice._2007.JPSOAP_LengthOfStay[] stayRestrictions,
           es.juniper.www.webservice._2007.JPSOAP_BookingInAdvance bookingInAdvance,
           es.juniper.www.webservice._2007.JPSOAP_OccupanciesRules occupancyRules
           ) {
           this.stayDates = stayDates;
           this.checkInDates = checkInDates;
           this.checkOutDates = checkOutDates;
           this.bookingDates = bookingDates;
           this.stayRestrictions = stayRestrictions;
           this.bookingInAdvance = bookingInAdvance;
           this.occupancyRules = occupancyRules;
           this.mustMatchAllStayDates = mustMatchAllStayDates;
           this.applyAllStayIfMatchAnyDate = applyAllStayIfMatchAnyDate;
           this.quotation = quotation;
    }


    /**
     * Gets the stayDates value for this JPSOAP_ApplicationRules.
     * 
     * @return stayDates
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates getStayDates() {
        return stayDates;
    }


    /**
     * Sets the stayDates value for this JPSOAP_ApplicationRules.
     * 
     * @param stayDates
     */
    public void setStayDates(es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates stayDates) {
        this.stayDates = stayDates;
    }


    /**
     * Gets the checkInDates value for this JPSOAP_ApplicationRules.
     * 
     * @return checkInDates
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates getCheckInDates() {
        return checkInDates;
    }


    /**
     * Sets the checkInDates value for this JPSOAP_ApplicationRules.
     * 
     * @param checkInDates
     */
    public void setCheckInDates(es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkInDates) {
        this.checkInDates = checkInDates;
    }


    /**
     * Gets the checkOutDates value for this JPSOAP_ApplicationRules.
     * 
     * @return checkOutDates
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates getCheckOutDates() {
        return checkOutDates;
    }


    /**
     * Sets the checkOutDates value for this JPSOAP_ApplicationRules.
     * 
     * @param checkOutDates
     */
    public void setCheckOutDates(es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkOutDates) {
        this.checkOutDates = checkOutDates;
    }


    /**
     * Gets the bookingDates value for this JPSOAP_ApplicationRules.
     * 
     * @return bookingDates
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervals getBookingDates() {
        return bookingDates;
    }


    /**
     * Sets the bookingDates value for this JPSOAP_ApplicationRules.
     * 
     * @param bookingDates
     */
    public void setBookingDates(es.juniper.www.webservice._2007.JPSOAP_DateIntervals bookingDates) {
        this.bookingDates = bookingDates;
    }


    /**
     * Gets the stayRestrictions value for this JPSOAP_ApplicationRules.
     * 
     * @return stayRestrictions
     */
    public es.juniper.www.webservice._2007.JPSOAP_LengthOfStay[] getStayRestrictions() {
        return stayRestrictions;
    }


    /**
     * Sets the stayRestrictions value for this JPSOAP_ApplicationRules.
     * 
     * @param stayRestrictions
     */
    public void setStayRestrictions(es.juniper.www.webservice._2007.JPSOAP_LengthOfStay[] stayRestrictions) {
        this.stayRestrictions = stayRestrictions;
    }


    /**
     * Gets the bookingInAdvance value for this JPSOAP_ApplicationRules.
     * 
     * @return bookingInAdvance
     */
    public es.juniper.www.webservice._2007.JPSOAP_BookingInAdvance getBookingInAdvance() {
        return bookingInAdvance;
    }


    /**
     * Sets the bookingInAdvance value for this JPSOAP_ApplicationRules.
     * 
     * @param bookingInAdvance
     */
    public void setBookingInAdvance(es.juniper.www.webservice._2007.JPSOAP_BookingInAdvance bookingInAdvance) {
        this.bookingInAdvance = bookingInAdvance;
    }


    /**
     * Gets the occupancyRules value for this JPSOAP_ApplicationRules.
     * 
     * @return occupancyRules
     */
    public es.juniper.www.webservice._2007.JPSOAP_OccupanciesRules getOccupancyRules() {
        return occupancyRules;
    }


    /**
     * Sets the occupancyRules value for this JPSOAP_ApplicationRules.
     * 
     * @param occupancyRules
     */
    public void setOccupancyRules(es.juniper.www.webservice._2007.JPSOAP_OccupanciesRules occupancyRules) {
        this.occupancyRules = occupancyRules;
    }


    /**
     * Gets the mustMatchAllStayDates value for this JPSOAP_ApplicationRules.
     * 
     * @return mustMatchAllStayDates
     */
    public boolean isMustMatchAllStayDates() {
        return mustMatchAllStayDates;
    }


    /**
     * Sets the mustMatchAllStayDates value for this JPSOAP_ApplicationRules.
     * 
     * @param mustMatchAllStayDates
     */
    public void setMustMatchAllStayDates(boolean mustMatchAllStayDates) {
        this.mustMatchAllStayDates = mustMatchAllStayDates;
    }


    /**
     * Gets the applyAllStayIfMatchAnyDate value for this JPSOAP_ApplicationRules.
     * 
     * @return applyAllStayIfMatchAnyDate
     */
    public boolean isApplyAllStayIfMatchAnyDate() {
        return applyAllStayIfMatchAnyDate;
    }


    /**
     * Sets the applyAllStayIfMatchAnyDate value for this JPSOAP_ApplicationRules.
     * 
     * @param applyAllStayIfMatchAnyDate
     */
    public void setApplyAllStayIfMatchAnyDate(boolean applyAllStayIfMatchAnyDate) {
        this.applyAllStayIfMatchAnyDate = applyAllStayIfMatchAnyDate;
    }


    /**
     * Gets the quotation value for this JPSOAP_ApplicationRules.
     * 
     * @return quotation
     */
    public es.juniper.www.webservice._2007.JPSOAP_ApplicationRuleQuotation getQuotation() {
        return quotation;
    }


    /**
     * Sets the quotation value for this JPSOAP_ApplicationRules.
     * 
     * @param quotation
     */
    public void setQuotation(es.juniper.www.webservice._2007.JPSOAP_ApplicationRuleQuotation quotation) {
        this.quotation = quotation;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_ApplicationRules)) return false;
        JPSOAP_ApplicationRules other = (JPSOAP_ApplicationRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.stayDates==null && other.getStayDates()==null) || 
             (this.stayDates!=null &&
              this.stayDates.equals(other.getStayDates()))) &&
            ((this.checkInDates==null && other.getCheckInDates()==null) || 
             (this.checkInDates!=null &&
              this.checkInDates.equals(other.getCheckInDates()))) &&
            ((this.checkOutDates==null && other.getCheckOutDates()==null) || 
             (this.checkOutDates!=null &&
              this.checkOutDates.equals(other.getCheckOutDates()))) &&
            ((this.bookingDates==null && other.getBookingDates()==null) || 
             (this.bookingDates!=null &&
              this.bookingDates.equals(other.getBookingDates()))) &&
            ((this.stayRestrictions==null && other.getStayRestrictions()==null) || 
             (this.stayRestrictions!=null &&
              java.util.Arrays.equals(this.stayRestrictions, other.getStayRestrictions()))) &&
            ((this.bookingInAdvance==null && other.getBookingInAdvance()==null) || 
             (this.bookingInAdvance!=null &&
              this.bookingInAdvance.equals(other.getBookingInAdvance()))) &&
            ((this.occupancyRules==null && other.getOccupancyRules()==null) || 
             (this.occupancyRules!=null &&
              this.occupancyRules.equals(other.getOccupancyRules()))) &&
            this.mustMatchAllStayDates == other.isMustMatchAllStayDates() &&
            this.applyAllStayIfMatchAnyDate == other.isApplyAllStayIfMatchAnyDate() &&
            ((this.quotation==null && other.getQuotation()==null) || 
             (this.quotation!=null &&
              this.quotation.equals(other.getQuotation())));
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
        if (getStayDates() != null) {
            _hashCode += getStayDates().hashCode();
        }
        if (getCheckInDates() != null) {
            _hashCode += getCheckInDates().hashCode();
        }
        if (getCheckOutDates() != null) {
            _hashCode += getCheckOutDates().hashCode();
        }
        if (getBookingDates() != null) {
            _hashCode += getBookingDates().hashCode();
        }
        if (getStayRestrictions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStayRestrictions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStayRestrictions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getBookingInAdvance() != null) {
            _hashCode += getBookingInAdvance().hashCode();
        }
        if (getOccupancyRules() != null) {
            _hashCode += getOccupancyRules().hashCode();
        }
        _hashCode += (isMustMatchAllStayDates() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isApplyAllStayIfMatchAnyDate() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getQuotation() != null) {
            _hashCode += getQuotation().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_ApplicationRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("mustMatchAllStayDates");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MustMatchAllStayDates"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applyAllStayIfMatchAnyDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplyAllStayIfMatchAnyDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("quotation");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Quotation"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRuleQuotation"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stayDates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StayDates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsStayDates"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkInDates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckInDates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsCheckInDates"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkOutDates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CheckOutDates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervalsGroupsCheckInDates"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingDates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingDates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stayRestrictions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StayRestrictions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_LengthOfStay"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "LengthOfStay"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingInAdvance");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingInAdvance"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_BookingInAdvance"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("occupancyRules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OccupancyRules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OccupanciesRules"));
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
