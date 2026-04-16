/**
 * JP_VisaItemStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_VisaItemStaticData  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InternalSupplier[] internalVisaSupplierList;

    private es.juniper.www.webservice._2007.JP_ServiceType[] visaTypeList;

    public JP_VisaItemStaticData() {
    }

    public JP_VisaItemStaticData(
           es.juniper.www.webservice._2007.JP_InternalSupplier[] internalVisaSupplierList,
           es.juniper.www.webservice._2007.JP_ServiceType[] visaTypeList) {
           this.internalVisaSupplierList = internalVisaSupplierList;
           this.visaTypeList = visaTypeList;
    }


    /**
     * Gets the internalVisaSupplierList value for this JP_VisaItemStaticData.
     * 
     * @return internalVisaSupplierList
     */
    public es.juniper.www.webservice._2007.JP_InternalSupplier[] getInternalVisaSupplierList() {
        return internalVisaSupplierList;
    }


    /**
     * Sets the internalVisaSupplierList value for this JP_VisaItemStaticData.
     * 
     * @param internalVisaSupplierList
     */
    public void setInternalVisaSupplierList(es.juniper.www.webservice._2007.JP_InternalSupplier[] internalVisaSupplierList) {
        this.internalVisaSupplierList = internalVisaSupplierList;
    }


    /**
     * Gets the visaTypeList value for this JP_VisaItemStaticData.
     * 
     * @return visaTypeList
     */
    public es.juniper.www.webservice._2007.JP_ServiceType[] getVisaTypeList() {
        return visaTypeList;
    }


    /**
     * Sets the visaTypeList value for this JP_VisaItemStaticData.
     * 
     * @param visaTypeList
     */
    public void setVisaTypeList(es.juniper.www.webservice._2007.JP_ServiceType[] visaTypeList) {
        this.visaTypeList = visaTypeList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_VisaItemStaticData)) return false;
        JP_VisaItemStaticData other = (JP_VisaItemStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.internalVisaSupplierList==null && other.getInternalVisaSupplierList()==null) || 
             (this.internalVisaSupplierList!=null &&
              java.util.Arrays.equals(this.internalVisaSupplierList, other.getInternalVisaSupplierList()))) &&
            ((this.visaTypeList==null && other.getVisaTypeList()==null) || 
             (this.visaTypeList!=null &&
              java.util.Arrays.equals(this.visaTypeList, other.getVisaTypeList())));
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
        if (getInternalVisaSupplierList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInternalVisaSupplierList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInternalVisaSupplierList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getVisaTypeList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getVisaTypeList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getVisaTypeList(), i);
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
        new org.apache.axis.description.TypeDesc(JP_VisaItemStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_VisaItemStaticData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("internalVisaSupplierList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalVisaSupplierList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalVisaSupplier"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("visaTypeList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "VisaTypeList"));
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
