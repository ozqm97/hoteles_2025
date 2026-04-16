/**
 * JP_ServiceContent.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceContent  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ServiceContentInfo serviceContentInfo;

    private es.juniper.www.webservice._2007.JP_Zone[] serviceZones;

    private es.juniper.www.webservice._2007.JP_ServiceContentOption[] serviceOptions;

    private es.juniper.www.webservice._2007.JP_ServiceType serviceType;

    private java.lang.String code;  // attribute

    public JP_ServiceContent() {
    }

    public JP_ServiceContent(
           es.juniper.www.webservice._2007.JP_ServiceContentInfo serviceContentInfo,
           es.juniper.www.webservice._2007.JP_Zone[] serviceZones,
           es.juniper.www.webservice._2007.JP_ServiceContentOption[] serviceOptions,
           es.juniper.www.webservice._2007.JP_ServiceType serviceType,
           java.lang.String code) {
           this.serviceContentInfo = serviceContentInfo;
           this.serviceZones = serviceZones;
           this.serviceOptions = serviceOptions;
           this.serviceType = serviceType;
           this.code = code;
    }


    /**
     * Gets the serviceContentInfo value for this JP_ServiceContent.
     * 
     * @return serviceContentInfo
     */
    public es.juniper.www.webservice._2007.JP_ServiceContentInfo getServiceContentInfo() {
        return serviceContentInfo;
    }


    /**
     * Sets the serviceContentInfo value for this JP_ServiceContent.
     * 
     * @param serviceContentInfo
     */
    public void setServiceContentInfo(es.juniper.www.webservice._2007.JP_ServiceContentInfo serviceContentInfo) {
        this.serviceContentInfo = serviceContentInfo;
    }


    /**
     * Gets the serviceZones value for this JP_ServiceContent.
     * 
     * @return serviceZones
     */
    public es.juniper.www.webservice._2007.JP_Zone[] getServiceZones() {
        return serviceZones;
    }


    /**
     * Sets the serviceZones value for this JP_ServiceContent.
     * 
     * @param serviceZones
     */
    public void setServiceZones(es.juniper.www.webservice._2007.JP_Zone[] serviceZones) {
        this.serviceZones = serviceZones;
    }


    /**
     * Gets the serviceOptions value for this JP_ServiceContent.
     * 
     * @return serviceOptions
     */
    public es.juniper.www.webservice._2007.JP_ServiceContentOption[] getServiceOptions() {
        return serviceOptions;
    }


    /**
     * Sets the serviceOptions value for this JP_ServiceContent.
     * 
     * @param serviceOptions
     */
    public void setServiceOptions(es.juniper.www.webservice._2007.JP_ServiceContentOption[] serviceOptions) {
        this.serviceOptions = serviceOptions;
    }


    /**
     * Gets the serviceType value for this JP_ServiceContent.
     * 
     * @return serviceType
     */
    public es.juniper.www.webservice._2007.JP_ServiceType getServiceType() {
        return serviceType;
    }


    /**
     * Sets the serviceType value for this JP_ServiceContent.
     * 
     * @param serviceType
     */
    public void setServiceType(es.juniper.www.webservice._2007.JP_ServiceType serviceType) {
        this.serviceType = serviceType;
    }


    /**
     * Gets the code value for this JP_ServiceContent.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceContent.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceContent)) return false;
        JP_ServiceContent other = (JP_ServiceContent) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.serviceContentInfo==null && other.getServiceContentInfo()==null) || 
             (this.serviceContentInfo!=null &&
              this.serviceContentInfo.equals(other.getServiceContentInfo()))) &&
            ((this.serviceZones==null && other.getServiceZones()==null) || 
             (this.serviceZones!=null &&
              java.util.Arrays.equals(this.serviceZones, other.getServiceZones()))) &&
            ((this.serviceOptions==null && other.getServiceOptions()==null) || 
             (this.serviceOptions!=null &&
              java.util.Arrays.equals(this.serviceOptions, other.getServiceOptions()))) &&
            ((this.serviceType==null && other.getServiceType()==null) || 
             (this.serviceType!=null &&
              this.serviceType.equals(other.getServiceType()))) &&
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
        if (getServiceContentInfo() != null) {
            _hashCode += getServiceContentInfo().hashCode();
        }
        if (getServiceZones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceZones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceZones(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceType() != null) {
            _hashCode += getServiceType().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceContent.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContent"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceContentInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceContentInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceZones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceZones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOption"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceType"));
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
