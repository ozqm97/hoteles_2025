/**
 * JPSOAP_ApplicationRulesOffers.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_ApplicationRulesOffers  extends es.juniper.www.webservice._2007.JPSOAP_ApplicationRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] applyWithOffers;

    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] alternateWithOffers;

    private boolean applyAdditionals;  // attribute

    private boolean applyChildren;  // attribute

    private boolean nonRefundable;  // attribute

    private int minAge;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason calculationBySeason;  // attribute

    public JPSOAP_ApplicationRulesOffers() {
    }

    public JPSOAP_ApplicationRulesOffers(
           boolean mustMatchAllStayDates,
           boolean applyAllStayIfMatchAnyDate,
           es.juniper.www.webservice._2007.JPSOAP_ApplicationRuleQuotation quotation,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsStayDates stayDates,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkInDates,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervalsGroupsCheckInDates checkOutDates,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals bookingDates,
           es.juniper.www.webservice._2007.JPSOAP_LengthOfStay[] stayRestrictions,
           es.juniper.www.webservice._2007.JPSOAP_BookingInAdvance bookingInAdvance,
           es.juniper.www.webservice._2007.JPSOAP_OccupanciesRules occupancyRules,
           boolean applyAdditionals,
           boolean applyChildren,
           boolean nonRefundable,
           int minAge,
           es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason calculationBySeason,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] applyWithOffers,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] alternateWithOffers) {
        super(
            mustMatchAllStayDates,
            applyAllStayIfMatchAnyDate,
            quotation,
            stayDates,
            checkInDates,
            checkOutDates,
            bookingDates,
            stayRestrictions,
            bookingInAdvance,
            occupancyRules);
        this.applyAdditionals = applyAdditionals;
        this.applyChildren = applyChildren;
        this.nonRefundable = nonRefundable;
        this.minAge = minAge;
        this.calculationBySeason = calculationBySeason;
        this.applyWithOffers = applyWithOffers;
        this.alternateWithOffers = alternateWithOffers;
    }


    /**
     * Gets the applyWithOffers value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @return applyWithOffers
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getApplyWithOffers() {
        return applyWithOffers;
    }


    /**
     * Sets the applyWithOffers value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @param applyWithOffers
     */
    public void setApplyWithOffers(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] applyWithOffers) {
        this.applyWithOffers = applyWithOffers;
    }


    /**
     * Gets the alternateWithOffers value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @return alternateWithOffers
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getAlternateWithOffers() {
        return alternateWithOffers;
    }


    /**
     * Sets the alternateWithOffers value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @param alternateWithOffers
     */
    public void setAlternateWithOffers(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] alternateWithOffers) {
        this.alternateWithOffers = alternateWithOffers;
    }


    /**
     * Gets the applyAdditionals value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @return applyAdditionals
     */
    public boolean isApplyAdditionals() {
        return applyAdditionals;
    }


    /**
     * Sets the applyAdditionals value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @param applyAdditionals
     */
    public void setApplyAdditionals(boolean applyAdditionals) {
        this.applyAdditionals = applyAdditionals;
    }


    /**
     * Gets the applyChildren value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @return applyChildren
     */
    public boolean isApplyChildren() {
        return applyChildren;
    }


    /**
     * Sets the applyChildren value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @param applyChildren
     */
    public void setApplyChildren(boolean applyChildren) {
        this.applyChildren = applyChildren;
    }


    /**
     * Gets the nonRefundable value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @return nonRefundable
     */
    public boolean isNonRefundable() {
        return nonRefundable;
    }


    /**
     * Sets the nonRefundable value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @param nonRefundable
     */
    public void setNonRefundable(boolean nonRefundable) {
        this.nonRefundable = nonRefundable;
    }


    /**
     * Gets the minAge value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @return minAge
     */
    public int getMinAge() {
        return minAge;
    }


    /**
     * Sets the minAge value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @param minAge
     */
    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }


    /**
     * Gets the calculationBySeason value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @return calculationBySeason
     */
    public es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason getCalculationBySeason() {
        return calculationBySeason;
    }


    /**
     * Sets the calculationBySeason value for this JPSOAP_ApplicationRulesOffers.
     * 
     * @param calculationBySeason
     */
    public void setCalculationBySeason(es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason calculationBySeason) {
        this.calculationBySeason = calculationBySeason;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_ApplicationRulesOffers)) return false;
        JPSOAP_ApplicationRulesOffers other = (JPSOAP_ApplicationRulesOffers) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.applyWithOffers==null && other.getApplyWithOffers()==null) || 
             (this.applyWithOffers!=null &&
              java.util.Arrays.equals(this.applyWithOffers, other.getApplyWithOffers()))) &&
            ((this.alternateWithOffers==null && other.getAlternateWithOffers()==null) || 
             (this.alternateWithOffers!=null &&
              java.util.Arrays.equals(this.alternateWithOffers, other.getAlternateWithOffers()))) &&
            this.applyAdditionals == other.isApplyAdditionals() &&
            this.applyChildren == other.isApplyChildren() &&
            this.nonRefundable == other.isNonRefundable() &&
            this.minAge == other.getMinAge() &&
            ((this.calculationBySeason==null && other.getCalculationBySeason()==null) || 
             (this.calculationBySeason!=null &&
              this.calculationBySeason.equals(other.getCalculationBySeason())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getApplyWithOffers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getApplyWithOffers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getApplyWithOffers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAlternateWithOffers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAlternateWithOffers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAlternateWithOffers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += (isApplyAdditionals() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isApplyChildren() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isNonRefundable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getMinAge();
        if (getCalculationBySeason() != null) {
            _hashCode += getCalculationBySeason().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_ApplicationRulesOffers.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRulesOffers"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applyAdditionals");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplyAdditionals"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applyChildren");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplyChildren"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nonRefundable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NonRefundable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minAge");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinAge"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("calculationBySeason");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CalculationBySeason"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CalculationBySeason"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("applyWithOffers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ApplyWithOffers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Offer"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("alternateWithOffers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AlternateWithOffers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Offer"));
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
