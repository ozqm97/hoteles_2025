/**
 * JP_TransferContent.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferContent  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_TransferContentInfo transferContentInfo;

    private es.juniper.www.webservice._2007.JP_TransferZones transferZones;

    private es.juniper.www.webservice._2007.JP_TransferContentOption[] transferOptions;

    private es.juniper.www.webservice._2007.JP_TransferType transferType;

    private java.lang.String code;  // attribute

    public JP_TransferContent() {
    }

    public JP_TransferContent(
           es.juniper.www.webservice._2007.JP_TransferContentInfo transferContentInfo,
           es.juniper.www.webservice._2007.JP_TransferZones transferZones,
           es.juniper.www.webservice._2007.JP_TransferContentOption[] transferOptions,
           es.juniper.www.webservice._2007.JP_TransferType transferType,
           java.lang.String code) {
           this.transferContentInfo = transferContentInfo;
           this.transferZones = transferZones;
           this.transferOptions = transferOptions;
           this.transferType = transferType;
           this.code = code;
    }


    /**
     * Gets the transferContentInfo value for this JP_TransferContent.
     * 
     * @return transferContentInfo
     */
    public es.juniper.www.webservice._2007.JP_TransferContentInfo getTransferContentInfo() {
        return transferContentInfo;
    }


    /**
     * Sets the transferContentInfo value for this JP_TransferContent.
     * 
     * @param transferContentInfo
     */
    public void setTransferContentInfo(es.juniper.www.webservice._2007.JP_TransferContentInfo transferContentInfo) {
        this.transferContentInfo = transferContentInfo;
    }


    /**
     * Gets the transferZones value for this JP_TransferContent.
     * 
     * @return transferZones
     */
    public es.juniper.www.webservice._2007.JP_TransferZones getTransferZones() {
        return transferZones;
    }


    /**
     * Sets the transferZones value for this JP_TransferContent.
     * 
     * @param transferZones
     */
    public void setTransferZones(es.juniper.www.webservice._2007.JP_TransferZones transferZones) {
        this.transferZones = transferZones;
    }


    /**
     * Gets the transferOptions value for this JP_TransferContent.
     * 
     * @return transferOptions
     */
    public es.juniper.www.webservice._2007.JP_TransferContentOption[] getTransferOptions() {
        return transferOptions;
    }


    /**
     * Sets the transferOptions value for this JP_TransferContent.
     * 
     * @param transferOptions
     */
    public void setTransferOptions(es.juniper.www.webservice._2007.JP_TransferContentOption[] transferOptions) {
        this.transferOptions = transferOptions;
    }


    /**
     * Gets the transferType value for this JP_TransferContent.
     * 
     * @return transferType
     */
    public es.juniper.www.webservice._2007.JP_TransferType getTransferType() {
        return transferType;
    }


    /**
     * Sets the transferType value for this JP_TransferContent.
     * 
     * @param transferType
     */
    public void setTransferType(es.juniper.www.webservice._2007.JP_TransferType transferType) {
        this.transferType = transferType;
    }


    /**
     * Gets the code value for this JP_TransferContent.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_TransferContent.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferContent)) return false;
        JP_TransferContent other = (JP_TransferContent) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.transferContentInfo==null && other.getTransferContentInfo()==null) || 
             (this.transferContentInfo!=null &&
              this.transferContentInfo.equals(other.getTransferContentInfo()))) &&
            ((this.transferZones==null && other.getTransferZones()==null) || 
             (this.transferZones!=null &&
              this.transferZones.equals(other.getTransferZones()))) &&
            ((this.transferOptions==null && other.getTransferOptions()==null) || 
             (this.transferOptions!=null &&
              java.util.Arrays.equals(this.transferOptions, other.getTransferOptions()))) &&
            ((this.transferType==null && other.getTransferType()==null) || 
             (this.transferType!=null &&
              this.transferType.equals(other.getTransferType()))) &&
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
        if (getTransferContentInfo() != null) {
            _hashCode += getTransferContentInfo().hashCode();
        }
        if (getTransferZones() != null) {
            _hashCode += getTransferZones().hashCode();
        }
        if (getTransferOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTransferOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTransferOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTransferType() != null) {
            _hashCode += getTransferType().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_TransferContent.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContent"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferContentInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferContentInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferZones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferZones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferZones"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferOption"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transferType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferType"));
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
