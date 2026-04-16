/**
 * JPSOAP_ApplicationRulesSupplement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_ApplicationRulesSupplement  extends es.juniper.www.webservice._2007.JPSOAP_ApplicationRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] alternateWithSupplements;

    private es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason calculationBySeason;  // attribute

    public JPSOAP_ApplicationRulesSupplement() {
    }

    public JPSOAP_ApplicationRulesSupplement(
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
           es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason calculationBySeason,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] alternateWithSupplements) {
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
        this.calculationBySeason = calculationBySeason;
        this.alternateWithSupplements = alternateWithSupplements;
    }


    /**
     * Gets the alternateWithSupplements value for this JPSOAP_ApplicationRulesSupplement.
     * 
     * @return alternateWithSupplements
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getAlternateWithSupplements() {
        return alternateWithSupplements;
    }


    /**
     * Sets the alternateWithSupplements value for this JPSOAP_ApplicationRulesSupplement.
     * 
     * @param alternateWithSupplements
     */
    public void setAlternateWithSupplements(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] alternateWithSupplements) {
        this.alternateWithSupplements = alternateWithSupplements;
    }


    /**
     * Gets the calculationBySeason value for this JPSOAP_ApplicationRulesSupplement.
     * 
     * @return calculationBySeason
     */
    public es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason getCalculationBySeason() {
        return calculationBySeason;
    }


    /**
     * Sets the calculationBySeason value for this JPSOAP_ApplicationRulesSupplement.
     * 
     * @param calculationBySeason
     */
    public void setCalculationBySeason(es.juniper.www.webservice._2007.JPSOAP_CalculationBySeason calculationBySeason) {
        this.calculationBySeason = calculationBySeason;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_ApplicationRulesSupplement)) return false;
        JPSOAP_ApplicationRulesSupplement other = (JPSOAP_ApplicationRulesSupplement) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.alternateWithSupplements==null && other.getAlternateWithSupplements()==null) || 
             (this.alternateWithSupplements!=null &&
              java.util.Arrays.equals(this.alternateWithSupplements, other.getAlternateWithSupplements()))) &&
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
        if (getAlternateWithSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAlternateWithSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAlternateWithSupplements(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCalculationBySeason() != null) {
            _hashCode += getCalculationBySeason().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_ApplicationRulesSupplement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRulesSupplement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("calculationBySeason");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CalculationBySeason"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CalculationBySeason"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("alternateWithSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AlternateWithSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplement"));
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
