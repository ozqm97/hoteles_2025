/**
 * JP_ServiceItemStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceItemStaticData  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InternalSupplier[] internalServiceSupplierList;

    private es.juniper.www.webservice._2007.JP_ServiceCategory[] serviceCategoryList;

    private es.juniper.www.webservice._2007.JP_ServiceType[] serviceTypeList;

    public JP_ServiceItemStaticData() {
    }

    public JP_ServiceItemStaticData(
           es.juniper.www.webservice._2007.JP_InternalSupplier[] internalServiceSupplierList,
           es.juniper.www.webservice._2007.JP_ServiceCategory[] serviceCategoryList,
           es.juniper.www.webservice._2007.JP_ServiceType[] serviceTypeList) {
           this.internalServiceSupplierList = internalServiceSupplierList;
           this.serviceCategoryList = serviceCategoryList;
           this.serviceTypeList = serviceTypeList;
    }


    /**
     * Gets the internalServiceSupplierList value for this JP_ServiceItemStaticData.
     * 
     * @return internalServiceSupplierList
     */
    public es.juniper.www.webservice._2007.JP_InternalSupplier[] getInternalServiceSupplierList() {
        return internalServiceSupplierList;
    }


    /**
     * Sets the internalServiceSupplierList value for this JP_ServiceItemStaticData.
     * 
     * @param internalServiceSupplierList
     */
    public void setInternalServiceSupplierList(es.juniper.www.webservice._2007.JP_InternalSupplier[] internalServiceSupplierList) {
        this.internalServiceSupplierList = internalServiceSupplierList;
    }


    /**
     * Gets the serviceCategoryList value for this JP_ServiceItemStaticData.
     * 
     * @return serviceCategoryList
     */
    public es.juniper.www.webservice._2007.JP_ServiceCategory[] getServiceCategoryList() {
        return serviceCategoryList;
    }


    /**
     * Sets the serviceCategoryList value for this JP_ServiceItemStaticData.
     * 
     * @param serviceCategoryList
     */
    public void setServiceCategoryList(es.juniper.www.webservice._2007.JP_ServiceCategory[] serviceCategoryList) {
        this.serviceCategoryList = serviceCategoryList;
    }


    /**
     * Gets the serviceTypeList value for this JP_ServiceItemStaticData.
     * 
     * @return serviceTypeList
     */
    public es.juniper.www.webservice._2007.JP_ServiceType[] getServiceTypeList() {
        return serviceTypeList;
    }


    /**
     * Sets the serviceTypeList value for this JP_ServiceItemStaticData.
     * 
     * @param serviceTypeList
     */
    public void setServiceTypeList(es.juniper.www.webservice._2007.JP_ServiceType[] serviceTypeList) {
        this.serviceTypeList = serviceTypeList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceItemStaticData)) return false;
        JP_ServiceItemStaticData other = (JP_ServiceItemStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.internalServiceSupplierList==null && other.getInternalServiceSupplierList()==null) || 
             (this.internalServiceSupplierList!=null &&
              java.util.Arrays.equals(this.internalServiceSupplierList, other.getInternalServiceSupplierList()))) &&
            ((this.serviceCategoryList==null && other.getServiceCategoryList()==null) || 
             (this.serviceCategoryList!=null &&
              java.util.Arrays.equals(this.serviceCategoryList, other.getServiceCategoryList()))) &&
            ((this.serviceTypeList==null && other.getServiceTypeList()==null) || 
             (this.serviceTypeList!=null &&
              java.util.Arrays.equals(this.serviceTypeList, other.getServiceTypeList())));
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
        if (getInternalServiceSupplierList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInternalServiceSupplierList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInternalServiceSupplierList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceCategoryList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceCategoryList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceCategoryList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceTypeList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceTypeList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceTypeList(), i);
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
        new org.apache.axis.description.TypeDesc(JP_ServiceItemStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceItemStaticData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("internalServiceSupplierList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalServiceSupplierList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalServiceSupplier"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceCategoryList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceCategoryList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceCategory"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceTypeList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceTypeList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceType"));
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
