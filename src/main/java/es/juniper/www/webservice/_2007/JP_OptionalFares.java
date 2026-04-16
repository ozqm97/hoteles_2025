/**
 * JP_OptionalFares.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_OptionalFares  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Price[][] fareGroupPrices;

    private es.juniper.www.webservice._2007.JP_FareGroup[] fareGroups;

    public JP_OptionalFares() {
    }

    public JP_OptionalFares(
           es.juniper.www.webservice._2007.JP_Price[][] fareGroupPrices,
           es.juniper.www.webservice._2007.JP_FareGroup[] fareGroups) {
           this.fareGroupPrices = fareGroupPrices;
           this.fareGroups = fareGroups;
    }


    /**
     * Gets the fareGroupPrices value for this JP_OptionalFares.
     * 
     * @return fareGroupPrices
     */
    public es.juniper.www.webservice._2007.JP_Price[][] getFareGroupPrices() {
        return fareGroupPrices;
    }


    /**
     * Sets the fareGroupPrices value for this JP_OptionalFares.
     * 
     * @param fareGroupPrices
     */
    public void setFareGroupPrices(es.juniper.www.webservice._2007.JP_Price[][] fareGroupPrices) {
        this.fareGroupPrices = fareGroupPrices;
    }


    /**
     * Gets the fareGroups value for this JP_OptionalFares.
     * 
     * @return fareGroups
     */
    public es.juniper.www.webservice._2007.JP_FareGroup[] getFareGroups() {
        return fareGroups;
    }


    /**
     * Sets the fareGroups value for this JP_OptionalFares.
     * 
     * @param fareGroups
     */
    public void setFareGroups(es.juniper.www.webservice._2007.JP_FareGroup[] fareGroups) {
        this.fareGroups = fareGroups;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_OptionalFares)) return false;
        JP_OptionalFares other = (JP_OptionalFares) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.fareGroupPrices==null && other.getFareGroupPrices()==null) || 
             (this.fareGroupPrices!=null &&
              java.util.Arrays.equals(this.fareGroupPrices, other.getFareGroupPrices()))) &&
            ((this.fareGroups==null && other.getFareGroups()==null) || 
             (this.fareGroups!=null &&
              java.util.Arrays.equals(this.fareGroups, other.getFareGroups())));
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
        if (getFareGroupPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFareGroupPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFareGroupPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFareGroups() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFareGroups());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFareGroups(), i);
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
        new org.apache.axis.description.TypeDesc(JP_OptionalFares.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalFares"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fareGroupPrices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupPrices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroupPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroupPrice"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fareGroups");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroups"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FareGroup"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FareGroup"));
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
