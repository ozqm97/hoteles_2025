/**
 * JPSOAP_HotelRatePlanRestriction.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanRestriction  extends es.juniper.www.webservice._2007.JPSOAP_BaseSupleOfferRest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_ApplicationRules applicationRules;

    private es.juniper.www.webservice._2007.JPSOAP_RestrictionType type;  // attribute

    private boolean packaged;  // attribute

    public JPSOAP_HotelRatePlanRestriction() {
    }

    public JPSOAP_HotelRatePlanRestriction(
           int code,
           boolean active,
           boolean onRequest,
           int categoryCode,
           int specialTypeCode,
           boolean specialTax,
           java.lang.String name,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards,
           es.juniper.www.webservice._2007.JP_Country[] countryOfResidence,
           es.juniper.www.webservice._2007.JPSOAP_RestrictionType type,
           boolean packaged,
           es.juniper.www.webservice._2007.JPSOAP_ApplicationRules applicationRules) {
        super(
            code,
            active,
            onRequest,
            categoryCode,
            specialTypeCode,
            specialTax,
            name,
            ages,
            roomTypes,
            boards,
            countryOfResidence);
        this.type = type;
        this.packaged = packaged;
        this.applicationRules = applicationRules;
    }


    /**
     * Gets the applicationRules value for this JPSOAP_HotelRatePlanRestriction.
     * 
     * @return applicationRules
     */
    public es.juniper.www.webservice._2007.JPSOAP_ApplicationRules getApplicationRules() {
        return applicationRules;
    }


    /**
     * Sets the applicationRules value for this JPSOAP_HotelRatePlanRestriction.
     * 
     * @param applicationRules
     */
    public void setApplicationRules(es.juniper.www.webservice._2007.JPSOAP_ApplicationRules applicationRules) {
        this.applicationRules = applicationRules;
    }


    /**
     * Gets the type value for this JPSOAP_HotelRatePlanRestriction.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JPSOAP_RestrictionType getType() {
        return type;
    }


    /**
     * Sets the type value for this JPSOAP_HotelRatePlanRestriction.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JPSOAP_RestrictionType type) {
        this.type = type;
    }


    /**
     * Gets the packaged value for this JPSOAP_HotelRatePlanRestriction.
     * 
     * @return packaged
     */
    public boolean isPackaged() {
        return packaged;
    }


    /**
     * Sets the packaged value for this JPSOAP_HotelRatePlanRestriction.
     * 
     * @param packaged
     */
    public void setPackaged(boolean packaged) {
        this.packaged = packaged;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanRestriction)) return false;
        JPSOAP_HotelRatePlanRestriction other = (JPSOAP_HotelRatePlanRestriction) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.applicationRules==null && other.getApplicationRules()==null) || 
             (this.applicationRules!=null &&
              this.applicationRules.equals(other.getApplicationRules()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.packaged == other.isPackaged();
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
        if (getApplicationRules() != null) {
            _hashCode += getApplicationRules().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += (isPackaged() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanRestriction.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanRestriction"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RestrictionType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("packaged");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Packaged"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("applicationRules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ApplicationRules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ApplicationRules"));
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
