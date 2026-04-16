/**
 * JP_PackageRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentsPackages searchSegmentsPackages;

    private es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist;

    private java.lang.String ratePlanCode;  // attribute

    public JP_PackageRequest() {
    }

    public JP_PackageRequest(
           es.juniper.www.webservice._2007.JP_SearchSegmentsPackages searchSegmentsPackages,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist,
           java.lang.String ratePlanCode) {
           this.searchSegmentsPackages = searchSegmentsPackages;
           this.relPaxesDist = relPaxesDist;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the searchSegmentsPackages value for this JP_PackageRequest.
     * 
     * @return searchSegmentsPackages
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsPackages getSearchSegmentsPackages() {
        return searchSegmentsPackages;
    }


    /**
     * Sets the searchSegmentsPackages value for this JP_PackageRequest.
     * 
     * @param searchSegmentsPackages
     */
    public void setSearchSegmentsPackages(es.juniper.www.webservice._2007.JP_SearchSegmentsPackages searchSegmentsPackages) {
        this.searchSegmentsPackages = searchSegmentsPackages;
    }


    /**
     * Gets the relPaxesDist value for this JP_PackageRequest.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_PackageRequest.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the ratePlanCode value for this JP_PackageRequest.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_PackageRequest.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageRequest)) return false;
        JP_PackageRequest other = (JP_PackageRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentsPackages==null && other.getSearchSegmentsPackages()==null) || 
             (this.searchSegmentsPackages!=null &&
              this.searchSegmentsPackages.equals(other.getSearchSegmentsPackages()))) &&
            ((this.relPaxesDist==null && other.getRelPaxesDist()==null) || 
             (this.relPaxesDist!=null &&
              java.util.Arrays.equals(this.relPaxesDist, other.getRelPaxesDist()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode())));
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
        if (getSearchSegmentsPackages() != null) {
            _hashCode += getSearchSegmentsPackages().hashCode();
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
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsPackages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsPackages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsPackages"));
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
