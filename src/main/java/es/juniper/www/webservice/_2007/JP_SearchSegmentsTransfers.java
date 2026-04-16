/**
 * JP_SearchSegmentsTransfers.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsTransfers  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentTransfers searchSegmenTransfers;

    public JP_SearchSegmentsTransfers() {
    }

    public JP_SearchSegmentsTransfers(
           es.juniper.www.webservice._2007.JP_SearchSegmentTransfers searchSegmenTransfers) {
           this.searchSegmenTransfers = searchSegmenTransfers;
    }


    /**
     * Gets the searchSegmenTransfers value for this JP_SearchSegmentsTransfers.
     * 
     * @return searchSegmenTransfers
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentTransfers getSearchSegmenTransfers() {
        return searchSegmenTransfers;
    }


    /**
     * Sets the searchSegmenTransfers value for this JP_SearchSegmentsTransfers.
     * 
     * @param searchSegmenTransfers
     */
    public void setSearchSegmenTransfers(es.juniper.www.webservice._2007.JP_SearchSegmentTransfers searchSegmenTransfers) {
        this.searchSegmenTransfers = searchSegmenTransfers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsTransfers)) return false;
        JP_SearchSegmentsTransfers other = (JP_SearchSegmentsTransfers) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmenTransfers==null && other.getSearchSegmenTransfers()==null) || 
             (this.searchSegmenTransfers!=null &&
              this.searchSegmenTransfers.equals(other.getSearchSegmenTransfers())));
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
        if (getSearchSegmenTransfers() != null) {
            _hashCode += getSearchSegmenTransfers().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsTransfers.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsTransfers"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmenTransfers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmenTransfers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentTransfers"));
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
