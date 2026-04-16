/**
 * JP_SearchSegmentsPackages.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsPackages  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentPackages searchSegmentPackages;

    public JP_SearchSegmentsPackages() {
    }

    public JP_SearchSegmentsPackages(
           es.juniper.www.webservice._2007.JP_SearchSegmentPackages searchSegmentPackages) {
           this.searchSegmentPackages = searchSegmentPackages;
    }


    /**
     * Gets the searchSegmentPackages value for this JP_SearchSegmentsPackages.
     * 
     * @return searchSegmentPackages
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentPackages getSearchSegmentPackages() {
        return searchSegmentPackages;
    }


    /**
     * Sets the searchSegmentPackages value for this JP_SearchSegmentsPackages.
     * 
     * @param searchSegmentPackages
     */
    public void setSearchSegmentPackages(es.juniper.www.webservice._2007.JP_SearchSegmentPackages searchSegmentPackages) {
        this.searchSegmentPackages = searchSegmentPackages;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsPackages)) return false;
        JP_SearchSegmentsPackages other = (JP_SearchSegmentsPackages) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentPackages==null && other.getSearchSegmentPackages()==null) || 
             (this.searchSegmentPackages!=null &&
              this.searchSegmentPackages.equals(other.getSearchSegmentPackages())));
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
        if (getSearchSegmentPackages() != null) {
            _hashCode += getSearchSegmentPackages().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsPackages.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsPackages"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentPackages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentPackages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentPackages"));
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
