/**
 * JP_BreakdownPrice.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_BreakdownPrice  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ConceptBreakdown[] concepts;

    private es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] taxes;

    private es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] commissions;

    private es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] discounts;

    public JP_BreakdownPrice() {
    }

    public JP_BreakdownPrice(
           es.juniper.www.webservice._2007.JP_ConceptBreakdown[] concepts,
           es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] taxes,
           es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] commissions,
           es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] discounts) {
           this.concepts = concepts;
           this.taxes = taxes;
           this.commissions = commissions;
           this.discounts = discounts;
    }


    /**
     * Gets the concepts value for this JP_BreakdownPrice.
     * 
     * @return concepts
     */
    public es.juniper.www.webservice._2007.JP_ConceptBreakdown[] getConcepts() {
        return concepts;
    }


    /**
     * Sets the concepts value for this JP_BreakdownPrice.
     * 
     * @param concepts
     */
    public void setConcepts(es.juniper.www.webservice._2007.JP_ConceptBreakdown[] concepts) {
        this.concepts = concepts;
    }


    /**
     * Gets the taxes value for this JP_BreakdownPrice.
     * 
     * @return taxes
     */
    public es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] getTaxes() {
        return taxes;
    }


    /**
     * Sets the taxes value for this JP_BreakdownPrice.
     * 
     * @param taxes
     */
    public void setTaxes(es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] taxes) {
        this.taxes = taxes;
    }


    /**
     * Gets the commissions value for this JP_BreakdownPrice.
     * 
     * @return commissions
     */
    public es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] getCommissions() {
        return commissions;
    }


    /**
     * Sets the commissions value for this JP_BreakdownPrice.
     * 
     * @param commissions
     */
    public void setCommissions(es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] commissions) {
        this.commissions = commissions;
    }


    /**
     * Gets the discounts value for this JP_BreakdownPrice.
     * 
     * @return discounts
     */
    public es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] getDiscounts() {
        return discounts;
    }


    /**
     * Sets the discounts value for this JP_BreakdownPrice.
     * 
     * @param discounts
     */
    public void setDiscounts(es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] discounts) {
        this.discounts = discounts;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_BreakdownPrice)) return false;
        JP_BreakdownPrice other = (JP_BreakdownPrice) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.concepts==null && other.getConcepts()==null) || 
             (this.concepts!=null &&
              java.util.Arrays.equals(this.concepts, other.getConcepts()))) &&
            ((this.taxes==null && other.getTaxes()==null) || 
             (this.taxes!=null &&
              java.util.Arrays.equals(this.taxes, other.getTaxes()))) &&
            ((this.commissions==null && other.getCommissions()==null) || 
             (this.commissions!=null &&
              java.util.Arrays.equals(this.commissions, other.getCommissions()))) &&
            ((this.discounts==null && other.getDiscounts()==null) || 
             (this.discounts!=null &&
              java.util.Arrays.equals(this.discounts, other.getDiscounts())));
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
        if (getConcepts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getConcepts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getConcepts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCommissions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCommissions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCommissions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDiscounts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDiscounts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDiscounts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_BreakdownPrice.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BreakdownPrice"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("concepts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Concepts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ConceptBreakdown"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Concept"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Taxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Tax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commissions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Commissions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Commission"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("discounts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Discounts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Discount"));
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
