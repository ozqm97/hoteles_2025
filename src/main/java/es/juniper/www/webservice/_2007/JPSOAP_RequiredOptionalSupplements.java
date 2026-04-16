/**
 * JPSOAP_RequiredOptionalSupplements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_RequiredOptionalSupplements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] supplementCategories;

    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] supplements;

    public JPSOAP_RequiredOptionalSupplements() {
    }

    public JPSOAP_RequiredOptionalSupplements(
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] supplementCategories,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] supplements) {
           this.supplementCategories = supplementCategories;
           this.supplements = supplements;
    }


    /**
     * Gets the supplementCategories value for this JPSOAP_RequiredOptionalSupplements.
     * 
     * @return supplementCategories
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getSupplementCategories() {
        return supplementCategories;
    }


    /**
     * Sets the supplementCategories value for this JPSOAP_RequiredOptionalSupplements.
     * 
     * @param supplementCategories
     */
    public void setSupplementCategories(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] supplementCategories) {
        this.supplementCategories = supplementCategories;
    }


    /**
     * Gets the supplements value for this JPSOAP_RequiredOptionalSupplements.
     * 
     * @return supplements
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getSupplements() {
        return supplements;
    }


    /**
     * Sets the supplements value for this JPSOAP_RequiredOptionalSupplements.
     * 
     * @param supplements
     */
    public void setSupplements(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] supplements) {
        this.supplements = supplements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_RequiredOptionalSupplements)) return false;
        JPSOAP_RequiredOptionalSupplements other = (JPSOAP_RequiredOptionalSupplements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.supplementCategories==null && other.getSupplementCategories()==null) || 
             (this.supplementCategories!=null &&
              java.util.Arrays.equals(this.supplementCategories, other.getSupplementCategories()))) &&
            ((this.supplements==null && other.getSupplements()==null) || 
             (this.supplements!=null &&
              java.util.Arrays.equals(this.supplements, other.getSupplements())));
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
        if (getSupplementCategories() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSupplementCategories());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSupplementCategories(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSupplements(), i);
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
        new org.apache.axis.description.TypeDesc(JPSOAP_RequiredOptionalSupplements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RequiredOptionalSupplements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplementCategories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementCategories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SupplementCategory"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplements"));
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
