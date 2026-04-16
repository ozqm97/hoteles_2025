/**
 * JP_OptionalFaresDescriptions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_OptionalFaresDescriptions  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FareGroupType[] fareGroupTypes;

    private es.juniper.www.webservice._2007.JP_FareGroupPriceApplication[] fareGroupPriceApplications;

    public JP_OptionalFaresDescriptions() {
    }

    public JP_OptionalFaresDescriptions(
           es.juniper.www.webservice._2007.JP_FareGroupType[] fareGroupTypes,
           es.juniper.www.webservice._2007.JP_FareGroupPriceApplication[] fareGroupPriceApplications) {
           this.fareGroupTypes = fareGroupTypes;
           this.fareGroupPriceApplications = fareGroupPriceApplications;
    }


    /**
     * Gets the fareGroupTypes value for this JP_OptionalFaresDescriptions.
     * 
     * @return fareGroupTypes
     */
    public es.juniper.www.webservice._2007.JP_FareGroupType[] getFareGroupTypes() {
        return fareGroupTypes;
    }


    /**
     * Sets the fareGroupTypes value for this JP_OptionalFaresDescriptions.
     * 
     * @param fareGroupTypes
     */
    public void setFareGroupTypes(es.juniper.www.webservice._2007.JP_FareGroupType[] fareGroupTypes) {
        this.fareGroupTypes = fareGroupTypes;
    }


    /**
     * Gets the fareGroupPriceApplications value for this JP_OptionalFaresDescriptions.
     * 
     * @return fareGroupPriceApplications
     */
    public es.juniper.www.webservice._2007.JP_FareGroupPriceApplication[] getFareGroupPriceApplications() {
        return fareGroupPriceApplications;
    }


    /**
     * Sets the fareGroupPriceApplications value for this JP_OptionalFaresDescriptions.
     * 
     * @param fareGroupPriceApplications
     */
    public void setFareGroupPriceApplications(es.juniper.www.webservice._2007.JP_FareGroupPriceApplication[] fareGroupPriceApplications) {
        this.fareGroupPriceApplications = fareGroupPriceApplications;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_OptionalFaresDescriptions)) return false;
        JP_OptionalFaresDescriptions other = (JP_OptionalFaresDescriptions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.fareGroupTypes==null && other.getFareGroupTypes()==null) || 
             (this.fareGroupTypes!=null &&
              java.util.Arrays.equals(this.fareGroupTypes, other.getFareGroupTypes()))) &&
            ((this.fareGroupPriceApplications==null && other.getFareGroupPriceApplications()==null) || 
             (this.fareGroupPriceApplications!=null &&
              java.util.Arrays.equals(this.fareGroupPriceApplications, other.getFareGroupPriceApplications())));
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
        if (getFareGroupTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFareGroupTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFareGroupTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFareGroupPriceApplications() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFareGroupPriceApplications());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFareGroupPriceApplications(), i);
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
        new org.apache.axis.description.TypeDesc(JP_OptionalFaresDescriptions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalFaresDescriptions"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fareGroupTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fareGroupPriceApplications");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupPriceApplications"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupPriceApplication"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupPriceApplication"));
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
