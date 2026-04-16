/**
 * JP_CruisePreRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruisePreRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchPreSegmentsCruise searchSegmentsCruise;

    public JP_CruisePreRequest() {
    }

    public JP_CruisePreRequest(
           es.juniper.www.webservice._2007.JP_SearchPreSegmentsCruise searchSegmentsCruise) {
           this.searchSegmentsCruise = searchSegmentsCruise;
    }


    /**
     * Gets the searchSegmentsCruise value for this JP_CruisePreRequest.
     * 
     * @return searchSegmentsCruise
     */
    public es.juniper.www.webservice._2007.JP_SearchPreSegmentsCruise getSearchSegmentsCruise() {
        return searchSegmentsCruise;
    }


    /**
     * Sets the searchSegmentsCruise value for this JP_CruisePreRequest.
     * 
     * @param searchSegmentsCruise
     */
    public void setSearchSegmentsCruise(es.juniper.www.webservice._2007.JP_SearchPreSegmentsCruise searchSegmentsCruise) {
        this.searchSegmentsCruise = searchSegmentsCruise;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruisePreRequest)) return false;
        JP_CruisePreRequest other = (JP_CruisePreRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentsCruise==null && other.getSearchSegmentsCruise()==null) || 
             (this.searchSegmentsCruise!=null &&
              this.searchSegmentsCruise.equals(other.getSearchSegmentsCruise())));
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
        if (getSearchSegmentsCruise() != null) {
            _hashCode += getSearchSegmentsCruise().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruisePreRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePreRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsCruise");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsCruise"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchPreSegmentsCruise"));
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
