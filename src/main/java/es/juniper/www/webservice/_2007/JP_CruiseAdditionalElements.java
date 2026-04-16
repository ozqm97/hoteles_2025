/**
 * JP_CruiseAdditionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseAdditionalElements  implements java.io.Serializable {
    private java.lang.String[] fees;

    private es.juniper.www.webservice._2007.JP_CruiseComponent[] components;

    private es.juniper.www.webservice._2007.JP_CruisePromotion[] promotions;

    private es.juniper.www.webservice._2007.JP_CruiseSupplement[] cruiseSupplements;

    public JP_CruiseAdditionalElements() {
    }

    public JP_CruiseAdditionalElements(
           java.lang.String[] fees,
           es.juniper.www.webservice._2007.JP_CruiseComponent[] components,
           es.juniper.www.webservice._2007.JP_CruisePromotion[] promotions,
           es.juniper.www.webservice._2007.JP_CruiseSupplement[] cruiseSupplements) {
           this.fees = fees;
           this.components = components;
           this.promotions = promotions;
           this.cruiseSupplements = cruiseSupplements;
    }


    /**
     * Gets the fees value for this JP_CruiseAdditionalElements.
     * 
     * @return fees
     */
    public java.lang.String[] getFees() {
        return fees;
    }


    /**
     * Sets the fees value for this JP_CruiseAdditionalElements.
     * 
     * @param fees
     */
    public void setFees(java.lang.String[] fees) {
        this.fees = fees;
    }


    /**
     * Gets the components value for this JP_CruiseAdditionalElements.
     * 
     * @return components
     */
    public es.juniper.www.webservice._2007.JP_CruiseComponent[] getComponents() {
        return components;
    }


    /**
     * Sets the components value for this JP_CruiseAdditionalElements.
     * 
     * @param components
     */
    public void setComponents(es.juniper.www.webservice._2007.JP_CruiseComponent[] components) {
        this.components = components;
    }


    /**
     * Gets the promotions value for this JP_CruiseAdditionalElements.
     * 
     * @return promotions
     */
    public es.juniper.www.webservice._2007.JP_CruisePromotion[] getPromotions() {
        return promotions;
    }


    /**
     * Sets the promotions value for this JP_CruiseAdditionalElements.
     * 
     * @param promotions
     */
    public void setPromotions(es.juniper.www.webservice._2007.JP_CruisePromotion[] promotions) {
        this.promotions = promotions;
    }


    /**
     * Gets the cruiseSupplements value for this JP_CruiseAdditionalElements.
     * 
     * @return cruiseSupplements
     */
    public es.juniper.www.webservice._2007.JP_CruiseSupplement[] getCruiseSupplements() {
        return cruiseSupplements;
    }


    /**
     * Sets the cruiseSupplements value for this JP_CruiseAdditionalElements.
     * 
     * @param cruiseSupplements
     */
    public void setCruiseSupplements(es.juniper.www.webservice._2007.JP_CruiseSupplement[] cruiseSupplements) {
        this.cruiseSupplements = cruiseSupplements;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseAdditionalElements)) return false;
        JP_CruiseAdditionalElements other = (JP_CruiseAdditionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.fees==null && other.getFees()==null) || 
             (this.fees!=null &&
              java.util.Arrays.equals(this.fees, other.getFees()))) &&
            ((this.components==null && other.getComponents()==null) || 
             (this.components!=null &&
              java.util.Arrays.equals(this.components, other.getComponents()))) &&
            ((this.promotions==null && other.getPromotions()==null) || 
             (this.promotions!=null &&
              java.util.Arrays.equals(this.promotions, other.getPromotions()))) &&
            ((this.cruiseSupplements==null && other.getCruiseSupplements()==null) || 
             (this.cruiseSupplements!=null &&
              java.util.Arrays.equals(this.cruiseSupplements, other.getCruiseSupplements())));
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
        if (getFees() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFees());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFees(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getComponents() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getComponents());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getComponents(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPromotions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPromotions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPromotions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCruiseSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCruiseSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCruiseSupplements(), i);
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
        new org.apache.axis.description.TypeDesc(JP_CruiseAdditionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseAdditionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fees");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fees"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Fee"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("components");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Components"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseComponent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Component"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promotions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Promotions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePromotion"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Promotion"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSupplement"));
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
