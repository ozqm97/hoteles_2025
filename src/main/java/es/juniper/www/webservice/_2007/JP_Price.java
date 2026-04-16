/**
 * JP_Price.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Price  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_TotalFixAmounts totalFixAmounts;

    private es.juniper.www.webservice._2007.JP_BreakdownPrice breakdown;

    private es.juniper.www.webservice._2007.JP_PriceType type;  // attribute

    private java.lang.String currency;  // attribute

    public JP_Price() {
    }

    public JP_Price(
           es.juniper.www.webservice._2007.JP_TotalFixAmounts totalFixAmounts,
           es.juniper.www.webservice._2007.JP_BreakdownPrice breakdown,
           es.juniper.www.webservice._2007.JP_PriceType type,
           java.lang.String currency) {
           this.totalFixAmounts = totalFixAmounts;
           this.breakdown = breakdown;
           this.type = type;
           this.currency = currency;
    }


    /**
     * Gets the totalFixAmounts value for this JP_Price.
     * 
     * @return totalFixAmounts
     */
    public es.juniper.www.webservice._2007.JP_TotalFixAmounts getTotalFixAmounts() {
        return totalFixAmounts;
    }


    /**
     * Sets the totalFixAmounts value for this JP_Price.
     * 
     * @param totalFixAmounts
     */
    public void setTotalFixAmounts(es.juniper.www.webservice._2007.JP_TotalFixAmounts totalFixAmounts) {
        this.totalFixAmounts = totalFixAmounts;
    }


    /**
     * Gets the breakdown value for this JP_Price.
     * 
     * @return breakdown
     */
    public es.juniper.www.webservice._2007.JP_BreakdownPrice getBreakdown() {
        return breakdown;
    }


    /**
     * Sets the breakdown value for this JP_Price.
     * 
     * @param breakdown
     */
    public void setBreakdown(es.juniper.www.webservice._2007.JP_BreakdownPrice breakdown) {
        this.breakdown = breakdown;
    }


    /**
     * Gets the type value for this JP_Price.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_PriceType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_Price.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_PriceType type) {
        this.type = type;
    }


    /**
     * Gets the currency value for this JP_Price.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this JP_Price.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Price)) return false;
        JP_Price other = (JP_Price) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.totalFixAmounts==null && other.getTotalFixAmounts()==null) || 
             (this.totalFixAmounts!=null &&
              this.totalFixAmounts.equals(other.getTotalFixAmounts()))) &&
            ((this.breakdown==null && other.getBreakdown()==null) || 
             (this.breakdown!=null &&
              this.breakdown.equals(other.getBreakdown()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency())));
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
        if (getTotalFixAmounts() != null) {
            _hashCode += getTotalFixAmounts().hashCode();
        }
        if (getBreakdown() != null) {
            _hashCode += getBreakdown().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Price.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_Price>Type"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currency");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Currency"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalFixAmounts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TotalFixAmounts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TotalFixAmounts"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("breakdown");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Breakdown"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BreakdownPrice"));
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
