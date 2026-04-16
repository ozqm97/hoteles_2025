/**
 * JP_TransferItemStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferItemStaticData  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InternalSupplier[] internalTransferSupplierList;

    private es.juniper.www.webservice._2007.JP_ServiceType[] transferTypeList;

    public JP_TransferItemStaticData() {
    }

    public JP_TransferItemStaticData(
           es.juniper.www.webservice._2007.JP_InternalSupplier[] internalTransferSupplierList,
           es.juniper.www.webservice._2007.JP_ServiceType[] transferTypeList) {
           this.internalTransferSupplierList = internalTransferSupplierList;
           this.transferTypeList = transferTypeList;
    }


    /**
     * Gets the internalTransferSupplierList value for this JP_TransferItemStaticData.
     * 
     * @return internalTransferSupplierList
     */
    public es.juniper.www.webservice._2007.JP_InternalSupplier[] getInternalTransferSupplierList() {
        return internalTransferSupplierList;
    }


    /**
     * Sets the internalTransferSupplierList value for this JP_TransferItemStaticData.
     * 
     * @param internalTransferSupplierList
     */
    public void setInternalTransferSupplierList(es.juniper.www.webservice._2007.JP_InternalSupplier[] internalTransferSupplierList) {
        this.internalTransferSupplierList = internalTransferSupplierList;
    }


    /**
     * Gets the transferTypeList value for this JP_TransferItemStaticData.
     * 
     * @return transferTypeList
     */
    public es.juniper.www.webservice._2007.JP_ServiceType[] getTransferTypeList() {
        return transferTypeList;
    }


    /**
     * Sets the transferTypeList value for this JP_TransferItemStaticData.
     * 
     * @param transferTypeList
     */
    public void setTransferTypeList(es.juniper.www.webservice._2007.JP_ServiceType[] transferTypeList) {
        this.transferTypeList = transferTypeList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferItemStaticData)) return false;
        JP_TransferItemStaticData other = (JP_TransferItemStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.internalTransferSupplierList==null && other.getInternalTransferSupplierList()==null) || 
             (this.internalTransferSupplierList!=null &&
              java.util.Arrays.equals(this.internalTransferSupplierList, other.getInternalTransferSupplierList()))) &&
            ((this.transferTypeList==null && other.getTransferTypeList()==null) || 
             (this.transferTypeList!=null &&
              java.util.Arrays.equals(this.transferTypeList, other.getTransferTypeList())));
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
        if (getInternalTransferSupplierList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInternalTransferSupplierList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInternalTransferSupplierList(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTransferTypeList() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransferTypeList());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransferTypeList(), i);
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
        new org.apache.axis.description.TypeDesc(JP_TransferItemStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferItemStaticData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("internalTransferSupplierList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalTransferSupplierList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InternalSupplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InternalTransferSupplier"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferTypeList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferTypeList"));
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
