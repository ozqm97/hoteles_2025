/**
 * JP_RequestInsurancesAvail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RequestInsurancesAvail  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentsInsurance searchSegmentsInsurance;

    private es.juniper.www.webservice._2007.JP_InsuranceRelPaxDist[] relPaxesDist;

    public JP_RequestInsurancesAvail() {
    }

    public JP_RequestInsurancesAvail(
           es.juniper.www.webservice._2007.JP_SearchSegmentsInsurance searchSegmentsInsurance,
           es.juniper.www.webservice._2007.JP_InsuranceRelPaxDist[] relPaxesDist) {
           this.searchSegmentsInsurance = searchSegmentsInsurance;
           this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the searchSegmentsInsurance value for this JP_RequestInsurancesAvail.
     * 
     * @return searchSegmentsInsurance
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentsInsurance getSearchSegmentsInsurance() {
        return searchSegmentsInsurance;
    }


    /**
     * Sets the searchSegmentsInsurance value for this JP_RequestInsurancesAvail.
     * 
     * @param searchSegmentsInsurance
     */
    public void setSearchSegmentsInsurance(es.juniper.www.webservice._2007.JP_SearchSegmentsInsurance searchSegmentsInsurance) {
        this.searchSegmentsInsurance = searchSegmentsInsurance;
    }


    /**
     * Gets the relPaxesDist value for this JP_RequestInsurancesAvail.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_InsuranceRelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_RequestInsurancesAvail.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_InsuranceRelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RequestInsurancesAvail)) return false;
        JP_RequestInsurancesAvail other = (JP_RequestInsurancesAvail) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentsInsurance==null && other.getSearchSegmentsInsurance()==null) || 
             (this.searchSegmentsInsurance!=null &&
              this.searchSegmentsInsurance.equals(other.getSearchSegmentsInsurance()))) &&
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
        if (getSearchSegmentsInsurance() != null) {
            _hashCode += getSearchSegmentsInsurance().hashCode();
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
        new org.apache.axis.description.TypeDesc(JP_RequestInsurancesAvail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RequestInsurancesAvail"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentsInsurance");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentsInsurance"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsInsurance"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceRelPaxDist"));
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
