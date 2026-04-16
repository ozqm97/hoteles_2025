/**
 * JP_PriceInformationService.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PriceInformationService  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo;

    private es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions;

    public JP_PriceInformationService() {
    }

    public JP_PriceInformationService(
           es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo,
           es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions) {
           this.serviceInfo = serviceInfo;
           this.serviceOptions = serviceOptions;
    }


    /**
     * Gets the serviceInfo value for this JP_PriceInformationService.
     * 
     * @return serviceInfo
     */
    public es.juniper.www.webservice._2007.JP_ServiceInfo getServiceInfo() {
        return serviceInfo;
    }


    /**
     * Sets the serviceInfo value for this JP_PriceInformationService.
     * 
     * @param serviceInfo
     */
    public void setServiceInfo(es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }


    /**
     * Gets the serviceOptions value for this JP_PriceInformationService.
     * 
     * @return serviceOptions
     */
    public es.juniper.www.webservice._2007.JP_ServiceOption[] getServiceOptions() {
        return serviceOptions;
    }


    /**
     * Sets the serviceOptions value for this JP_PriceInformationService.
     * 
     * @param serviceOptions
     */
    public void setServiceOptions(es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions) {
        this.serviceOptions = serviceOptions;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PriceInformationService)) return false;
        JP_PriceInformationService other = (JP_PriceInformationService) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.serviceInfo==null && other.getServiceInfo()==null) || 
             (this.serviceInfo!=null &&
              this.serviceInfo.equals(other.getServiceInfo()))) &&
            ((this.serviceOptions==null && other.getServiceOptions()==null) || 
             (this.serviceOptions!=null &&
              java.util.Arrays.equals(this.serviceOptions, other.getServiceOptions())));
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
        if (getServiceInfo() != null) {
            _hashCode += getServiceInfo().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PriceInformationService.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceInformationService"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOption"));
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
