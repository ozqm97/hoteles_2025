/**
 * JP_ExternalInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ExternalInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Supplier supplier;

    private java.lang.String externalLocator;

    private java.lang.String externalCancellationLocator;

    private es.juniper.www.webservice._2007.JP_ExternalTransactionID[] externalTransactionIDS;

    public JP_ExternalInfo() {
    }

    public JP_ExternalInfo(
           es.juniper.www.webservice._2007.JP_Supplier supplier,
           java.lang.String externalLocator,
           java.lang.String externalCancellationLocator,
           es.juniper.www.webservice._2007.JP_ExternalTransactionID[] externalTransactionIDS) {
           this.supplier = supplier;
           this.externalLocator = externalLocator;
           this.externalCancellationLocator = externalCancellationLocator;
           this.externalTransactionIDS = externalTransactionIDS;
    }


    /**
     * Gets the supplier value for this JP_ExternalInfo.
     * 
     * @return supplier
     */
    public es.juniper.www.webservice._2007.JP_Supplier getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_ExternalInfo.
     * 
     * @param supplier
     */
    public void setSupplier(es.juniper.www.webservice._2007.JP_Supplier supplier) {
        this.supplier = supplier;
    }


    /**
     * Gets the externalLocator value for this JP_ExternalInfo.
     * 
     * @return externalLocator
     */
    public java.lang.String getExternalLocator() {
        return externalLocator;
    }


    /**
     * Sets the externalLocator value for this JP_ExternalInfo.
     * 
     * @param externalLocator
     */
    public void setExternalLocator(java.lang.String externalLocator) {
        this.externalLocator = externalLocator;
    }


    /**
     * Gets the externalCancellationLocator value for this JP_ExternalInfo.
     * 
     * @return externalCancellationLocator
     */
    public java.lang.String getExternalCancellationLocator() {
        return externalCancellationLocator;
    }


    /**
     * Sets the externalCancellationLocator value for this JP_ExternalInfo.
     * 
     * @param externalCancellationLocator
     */
    public void setExternalCancellationLocator(java.lang.String externalCancellationLocator) {
        this.externalCancellationLocator = externalCancellationLocator;
    }


    /**
     * Gets the externalTransactionIDS value for this JP_ExternalInfo.
     * 
     * @return externalTransactionIDS
     */
    public es.juniper.www.webservice._2007.JP_ExternalTransactionID[] getExternalTransactionIDS() {
        return externalTransactionIDS;
    }


    /**
     * Sets the externalTransactionIDS value for this JP_ExternalInfo.
     * 
     * @param externalTransactionIDS
     */
    public void setExternalTransactionIDS(es.juniper.www.webservice._2007.JP_ExternalTransactionID[] externalTransactionIDS) {
        this.externalTransactionIDS = externalTransactionIDS;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ExternalInfo)) return false;
        JP_ExternalInfo other = (JP_ExternalInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier()))) &&
            ((this.externalLocator==null && other.getExternalLocator()==null) || 
             (this.externalLocator!=null &&
              this.externalLocator.equals(other.getExternalLocator()))) &&
            ((this.externalCancellationLocator==null && other.getExternalCancellationLocator()==null) || 
             (this.externalCancellationLocator!=null &&
              this.externalCancellationLocator.equals(other.getExternalCancellationLocator()))) &&
            ((this.externalTransactionIDS==null && other.getExternalTransactionIDS()==null) || 
             (this.externalTransactionIDS!=null &&
              java.util.Arrays.equals(this.externalTransactionIDS, other.getExternalTransactionIDS())));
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
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        if (getExternalLocator() != null) {
            _hashCode += getExternalLocator().hashCode();
        }
        if (getExternalCancellationLocator() != null) {
            _hashCode += getExternalCancellationLocator().hashCode();
        }
        if (getExternalTransactionIDS() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getExternalTransactionIDS());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getExternalTransactionIDS(), i);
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
        new org.apache.axis.description.TypeDesc(JP_ExternalInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExternalInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalLocator");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalLocator"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalCancellationLocator");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalCancellationLocator"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalTransactionIDS");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalTransactionIDS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExternalTransactionID"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalTransactionID"));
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
