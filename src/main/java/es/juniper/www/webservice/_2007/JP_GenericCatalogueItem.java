/**
 * JP_GenericCatalogueItem.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_GenericCatalogueItem  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_GenericCatalogueItemContent[] itemContentList;

    private java.lang.String code;  // attribute

    public JP_GenericCatalogueItem() {
    }

    public JP_GenericCatalogueItem(
           es.juniper.www.webservice._2007.JP_GenericCatalogueItemContent[] itemContentList,
           java.lang.String code) {
           this.itemContentList = itemContentList;
           this.code = code;
    }


    /**
     * Gets the itemContentList value for this JP_GenericCatalogueItem.
     * 
     * @return itemContentList
     */
    public es.juniper.www.webservice._2007.JP_GenericCatalogueItemContent[] getItemContentList() {
        return itemContentList;
    }


    /**
     * Sets the itemContentList value for this JP_GenericCatalogueItem.
     * 
     * @param itemContentList
     */
    public void setItemContentList(es.juniper.www.webservice._2007.JP_GenericCatalogueItemContent[] itemContentList) {
        this.itemContentList = itemContentList;
    }


    /**
     * Gets the code value for this JP_GenericCatalogueItem.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_GenericCatalogueItem.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_GenericCatalogueItem)) return false;
        JP_GenericCatalogueItem other = (JP_GenericCatalogueItem) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.itemContentList==null && other.getItemContentList()==null) || 
             (this.itemContentList!=null &&
              java.util.Arrays.equals(this.itemContentList, other.getItemContentList()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode())));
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
        if (getItemContentList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getItemContentList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getItemContentList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_GenericCatalogueItem.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueItem"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itemContentList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ItemContentList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_GenericCatalogueItemContent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ItemContent"));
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
