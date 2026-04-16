/**
 * JP_SearchPreSegmentsCruise.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchPreSegmentsCruise  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchPreSegmentCruise searchSegmentCruise;

    private es.juniper.www.webservice._2007.JP_CruiseSupplier[] cruiseSuppliers;

    public JP_SearchPreSegmentsCruise() {
    }

    public JP_SearchPreSegmentsCruise(
           es.juniper.www.webservice._2007.JP_SearchPreSegmentCruise searchSegmentCruise,
           es.juniper.www.webservice._2007.JP_CruiseSupplier[] cruiseSuppliers) {
           this.searchSegmentCruise = searchSegmentCruise;
           this.cruiseSuppliers = cruiseSuppliers;
    }


    /**
     * Gets the searchSegmentCruise value for this JP_SearchPreSegmentsCruise.
     * 
     * @return searchSegmentCruise
     */
    public es.juniper.www.webservice._2007.JP_SearchPreSegmentCruise getSearchSegmentCruise() {
        return searchSegmentCruise;
    }


    /**
     * Sets the searchSegmentCruise value for this JP_SearchPreSegmentsCruise.
     * 
     * @param searchSegmentCruise
     */
    public void setSearchSegmentCruise(es.juniper.www.webservice._2007.JP_SearchPreSegmentCruise searchSegmentCruise) {
        this.searchSegmentCruise = searchSegmentCruise;
    }


    /**
     * Gets the cruiseSuppliers value for this JP_SearchPreSegmentsCruise.
     * 
     * @return cruiseSuppliers
     */
    public es.juniper.www.webservice._2007.JP_CruiseSupplier[] getCruiseSuppliers() {
        return cruiseSuppliers;
    }


    /**
     * Sets the cruiseSuppliers value for this JP_SearchPreSegmentsCruise.
     * 
     * @param cruiseSuppliers
     */
    public void setCruiseSuppliers(es.juniper.www.webservice._2007.JP_CruiseSupplier[] cruiseSuppliers) {
        this.cruiseSuppliers = cruiseSuppliers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchPreSegmentsCruise)) return false;
        JP_SearchPreSegmentsCruise other = (JP_SearchPreSegmentsCruise) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentCruise==null && other.getSearchSegmentCruise()==null) || 
             (this.searchSegmentCruise!=null &&
              this.searchSegmentCruise.equals(other.getSearchSegmentCruise()))) &&
            ((this.cruiseSuppliers==null && other.getCruiseSuppliers()==null) || 
             (this.cruiseSuppliers!=null &&
              java.util.Arrays.equals(this.cruiseSuppliers, other.getCruiseSuppliers())));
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
        if (getSearchSegmentCruise() != null) {
            _hashCode += getSearchSegmentCruise().hashCode();
        }
        if (getCruiseSuppliers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCruiseSuppliers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCruiseSuppliers(), i);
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
        new org.apache.axis.description.TypeDesc(JP_SearchPreSegmentsCruise.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchPreSegmentsCruise"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentCruise");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentCruise"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchPreSegmentCruise"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseSuppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSuppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseSupplier"));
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
