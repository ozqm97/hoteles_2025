/**
 * JPSOAP_hotelRatePlanCancellationPolicyRule.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_hotelRatePlanCancellationPolicyRule  implements java.io.Serializable {
    private int from;  // attribute

    private int to;  // attribute

    private int stayLengthFrom;  // attribute

    private int stayLengthTo;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleTypes type;  // attribute

    private double fixedPrice;  // attribute

    private double percentPrice;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleQuotationType applicationTypeNights;  // attribute

    private int nights;  // attribute

    public JPSOAP_hotelRatePlanCancellationPolicyRule() {
    }

    public JPSOAP_hotelRatePlanCancellationPolicyRule(
           int from,
           int to,
           int stayLengthFrom,
           int stayLengthTo,
           es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleTypes type,
           double fixedPrice,
           double percentPrice,
           es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleQuotationType applicationTypeNights,
           int nights) {
           this.from = from;
           this.to = to;
           this.stayLengthFrom = stayLengthFrom;
           this.stayLengthTo = stayLengthTo;
           this.type = type;
           this.fixedPrice = fixedPrice;
           this.percentPrice = percentPrice;
           this.applicationTypeNights = applicationTypeNights;
           this.nights = nights;
    }


    /**
     * Gets the from value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return from
     */
    public int getFrom() {
        return from;
    }


    /**
     * Sets the from value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param from
     */
    public void setFrom(int from) {
        this.from = from;
    }


    /**
     * Gets the to value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return to
     */
    public int getTo() {
        return to;
    }


    /**
     * Sets the to value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param to
     */
    public void setTo(int to) {
        this.to = to;
    }


    /**
     * Gets the stayLengthFrom value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return stayLengthFrom
     */
    public int getStayLengthFrom() {
        return stayLengthFrom;
    }


    /**
     * Sets the stayLengthFrom value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param stayLengthFrom
     */
    public void setStayLengthFrom(int stayLengthFrom) {
        this.stayLengthFrom = stayLengthFrom;
    }


    /**
     * Gets the stayLengthTo value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return stayLengthTo
     */
    public int getStayLengthTo() {
        return stayLengthTo;
    }


    /**
     * Sets the stayLengthTo value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param stayLengthTo
     */
    public void setStayLengthTo(int stayLengthTo) {
        this.stayLengthTo = stayLengthTo;
    }


    /**
     * Gets the type value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleTypes getType() {
        return type;
    }


    /**
     * Sets the type value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleTypes type) {
        this.type = type;
    }


    /**
     * Gets the fixedPrice value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return fixedPrice
     */
    public double getFixedPrice() {
        return fixedPrice;
    }


    /**
     * Sets the fixedPrice value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param fixedPrice
     */
    public void setFixedPrice(double fixedPrice) {
        this.fixedPrice = fixedPrice;
    }


    /**
     * Gets the percentPrice value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return percentPrice
     */
    public double getPercentPrice() {
        return percentPrice;
    }


    /**
     * Sets the percentPrice value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param percentPrice
     */
    public void setPercentPrice(double percentPrice) {
        this.percentPrice = percentPrice;
    }


    /**
     * Gets the applicationTypeNights value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return applicationTypeNights
     */
    public es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleQuotationType getApplicationTypeNights() {
        return applicationTypeNights;
    }


    /**
     * Sets the applicationTypeNights value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param applicationTypeNights
     */
    public void setApplicationTypeNights(es.juniper.www.webservice._2007.JPSOAP_CancellationPolicyRuleQuotationType applicationTypeNights) {
        this.applicationTypeNights = applicationTypeNights;
    }


    /**
     * Gets the nights value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @return nights
     */
    public int getNights() {
        return nights;
    }


    /**
     * Sets the nights value for this JPSOAP_hotelRatePlanCancellationPolicyRule.
     * 
     * @param nights
     */
    public void setNights(int nights) {
        this.nights = nights;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_hotelRatePlanCancellationPolicyRule)) return false;
        JPSOAP_hotelRatePlanCancellationPolicyRule other = (JPSOAP_hotelRatePlanCancellationPolicyRule) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.from == other.getFrom() &&
            this.to == other.getTo() &&
            this.stayLengthFrom == other.getStayLengthFrom() &&
            this.stayLengthTo == other.getStayLengthTo() &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.fixedPrice == other.getFixedPrice() &&
            this.percentPrice == other.getPercentPrice() &&
            ((this.applicationTypeNights==null && other.getApplicationTypeNights()==null) || 
             (this.applicationTypeNights!=null &&
              this.applicationTypeNights.equals(other.getApplicationTypeNights()))) &&
            this.nights == other.getNights();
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
        _hashCode += getFrom();
        _hashCode += getTo();
        _hashCode += getStayLengthFrom();
        _hashCode += getStayLengthTo();
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += new Double(getFixedPrice()).hashCode();
        _hashCode += new Double(getPercentPrice()).hashCode();
        if (getApplicationTypeNights() != null) {
            _hashCode += getApplicationTypeNights().hashCode();
        }
        _hashCode += getNights();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_hotelRatePlanCancellationPolicyRule.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanCancellationPolicyRule"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("from");
        attrField.setXmlName(new javax.xml.namespace.QName("", "From"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("to");
        attrField.setXmlName(new javax.xml.namespace.QName("", "To"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("stayLengthFrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "StayLengthFrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("stayLengthTo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "StayLengthTo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CancellationPolicyRuleTypes"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("fixedPrice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FixedPrice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("percentPrice");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PercentPrice"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applicationTypeNights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplicationTypeNights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_CancellationPolicyRuleQuotationType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Nights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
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
