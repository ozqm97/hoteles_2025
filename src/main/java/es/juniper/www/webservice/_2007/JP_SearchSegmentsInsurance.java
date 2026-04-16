/**
 * JP_SearchSegmentsInsurance.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsInsurance  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SearchSegmentInsurance searchSegmentInsurance;

    private java.lang.String countryOfResidence;

    private java.lang.String[] suppliers;

    private es.juniper.www.webservice._2007.JP_ProductType[] productTypes;

    public JP_SearchSegmentsInsurance() {
    }

    public JP_SearchSegmentsInsurance(
           es.juniper.www.webservice._2007.JP_SearchSegmentInsurance searchSegmentInsurance,
           java.lang.String countryOfResidence,
           java.lang.String[] suppliers,
           es.juniper.www.webservice._2007.JP_ProductType[] productTypes) {
           this.searchSegmentInsurance = searchSegmentInsurance;
           this.countryOfResidence = countryOfResidence;
           this.suppliers = suppliers;
           this.productTypes = productTypes;
    }


    /**
     * Gets the searchSegmentInsurance value for this JP_SearchSegmentsInsurance.
     * 
     * @return searchSegmentInsurance
     */
    public es.juniper.www.webservice._2007.JP_SearchSegmentInsurance getSearchSegmentInsurance() {
        return searchSegmentInsurance;
    }


    /**
     * Sets the searchSegmentInsurance value for this JP_SearchSegmentsInsurance.
     * 
     * @param searchSegmentInsurance
     */
    public void setSearchSegmentInsurance(es.juniper.www.webservice._2007.JP_SearchSegmentInsurance searchSegmentInsurance) {
        this.searchSegmentInsurance = searchSegmentInsurance;
    }


    /**
     * Gets the countryOfResidence value for this JP_SearchSegmentsInsurance.
     * 
     * @return countryOfResidence
     */
    public java.lang.String getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JP_SearchSegmentsInsurance.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(java.lang.String countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the suppliers value for this JP_SearchSegmentsInsurance.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_SearchSegmentsInsurance.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the productTypes value for this JP_SearchSegmentsInsurance.
     * 
     * @return productTypes
     */
    public es.juniper.www.webservice._2007.JP_ProductType[] getProductTypes() {
        return productTypes;
    }


    /**
     * Sets the productTypes value for this JP_SearchSegmentsInsurance.
     * 
     * @param productTypes
     */
    public void setProductTypes(es.juniper.www.webservice._2007.JP_ProductType[] productTypes) {
        this.productTypes = productTypes;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsInsurance)) return false;
        JP_SearchSegmentsInsurance other = (JP_SearchSegmentsInsurance) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.searchSegmentInsurance==null && other.getSearchSegmentInsurance()==null) || 
             (this.searchSegmentInsurance!=null &&
              this.searchSegmentInsurance.equals(other.getSearchSegmentInsurance()))) &&
            ((this.countryOfResidence==null && other.getCountryOfResidence()==null) || 
             (this.countryOfResidence!=null &&
              this.countryOfResidence.equals(other.getCountryOfResidence()))) &&
            ((this.suppliers==null && other.getSuppliers()==null) || 
             (this.suppliers!=null &&
              java.util.Arrays.equals(this.suppliers, other.getSuppliers()))) &&
            ((this.productTypes==null && other.getProductTypes()==null) || 
             (this.productTypes!=null &&
              java.util.Arrays.equals(this.productTypes, other.getProductTypes())));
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
        if (getSearchSegmentInsurance() != null) {
            _hashCode += getSearchSegmentInsurance().hashCode();
        }
        if (getCountryOfResidence() != null) {
            _hashCode += getCountryOfResidence().hashCode();
        }
        if (getSuppliers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSuppliers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSuppliers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getProductTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getProductTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getProductTypes(), i);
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
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsInsurance.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsInsurance"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("searchSegmentInsurance");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SearchSegmentInsurance"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentInsurance"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Suppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductType"));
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
