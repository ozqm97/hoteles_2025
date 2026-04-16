/**
 * JPSOAP_HotelRatePlanFreeNightsOffer.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelRatePlanFreeNightsOffer  implements java.io.Serializable {
    private int nights;  // attribute

    private int free;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_FreeNightsOfferQuotation quote;  // attribute

    private boolean applyOnce;  // attribute

    public JPSOAP_HotelRatePlanFreeNightsOffer() {
    }

    public JPSOAP_HotelRatePlanFreeNightsOffer(
           int nights,
           int free,
           es.juniper.www.webservice._2007.JPSOAP_FreeNightsOfferQuotation quote,
           boolean applyOnce) {
           this.nights = nights;
           this.free = free;
           this.quote = quote;
           this.applyOnce = applyOnce;
    }


    /**
     * Gets the nights value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @return nights
     */
    public int getNights() {
        return nights;
    }


    /**
     * Sets the nights value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @param nights
     */
    public void setNights(int nights) {
        this.nights = nights;
    }


    /**
     * Gets the free value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @return free
     */
    public int getFree() {
        return free;
    }


    /**
     * Sets the free value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @param free
     */
    public void setFree(int free) {
        this.free = free;
    }


    /**
     * Gets the quote value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @return quote
     */
    public es.juniper.www.webservice._2007.JPSOAP_FreeNightsOfferQuotation getQuote() {
        return quote;
    }


    /**
     * Sets the quote value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @param quote
     */
    public void setQuote(es.juniper.www.webservice._2007.JPSOAP_FreeNightsOfferQuotation quote) {
        this.quote = quote;
    }


    /**
     * Gets the applyOnce value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @return applyOnce
     */
    public boolean isApplyOnce() {
        return applyOnce;
    }


    /**
     * Sets the applyOnce value for this JPSOAP_HotelRatePlanFreeNightsOffer.
     * 
     * @param applyOnce
     */
    public void setApplyOnce(boolean applyOnce) {
        this.applyOnce = applyOnce;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelRatePlanFreeNightsOffer)) return false;
        JPSOAP_HotelRatePlanFreeNightsOffer other = (JPSOAP_HotelRatePlanFreeNightsOffer) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.nights == other.getNights() &&
            this.free == other.getFree() &&
            ((this.quote==null && other.getQuote()==null) || 
             (this.quote!=null &&
              this.quote.equals(other.getQuote()))) &&
            this.applyOnce == other.isApplyOnce();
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
        _hashCode += getNights();
        _hashCode += getFree();
        if (getQuote() != null) {
            _hashCode += getQuote().hashCode();
        }
        _hashCode += (isApplyOnce() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelRatePlanFreeNightsOffer.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelRatePlanFreeNightsOffer"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Nights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("free");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Free"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("quote");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Quote"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_FreeNightsOfferQuotation"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applyOnce");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplyOnce"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
