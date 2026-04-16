/**
 * JP_VisaRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_VisaRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentsVisa searchSegmentsVisa;

    private es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist;

    public JP_VisaRequest() {
    }

    public JP_VisaRequest(
           es.juniper.www.webservice._2007.JP_SearchSegmentsVisa searchSegmentsVisa,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
           this.searchSegmentsVisa = searchSegmentsVisa;
           this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the searchSegmentsVisa value for this JP_VisaRequest.
     * 
     * @return searchSegmentsVisa
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsVisa getSearchSegmentsVisa() {
        return searchSegmentsVisa;
    }


    /**
     * Sets the searchSegmentsVisa value for this JP_VisaRequest.
     * 
     * @param searchSegmentsVisa
     */
    public void setSearchSegmentsVisa(es.juniper.www.webservice._2007.JP_SearchSegmentsVisa searchSegmentsVisa) {
        this.searchSegmentsVisa = searchSegmentsVisa;
    }


    /**
     * Gets the relPaxesDist value for this JP_VisaRequest.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_VisaRequest.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_VisaRequest)) return false;
        JP_VisaRequest other = (JP_VisaRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentsVisa==null && other.getSearchSegmentsVisa()==null) || 
             (this.searchSegmentsVisa!=null &&
              this.searchSegmentsVisa.equals(other.getSearchSegmentsVisa()))) &&
            ((this.relPaxesDist==null && other.getRelPaxesDist()==null) || 
             (this.relPaxesDist!=null &&
              java.util.Arrays.equals(this.relPaxesDist, other.getRelPaxesDist())));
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
        if (getSearchSegmentsVisa() != null) {
            _hashCode += getSearchSegmentsVisa().hashCode();
        }
        if (getRelPaxesDist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxesDist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxesDist(), i);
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
        new org.apache.axis.description.TypeDesc(JP_VisaRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsVisa");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsVisa"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsVisa"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist"));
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
