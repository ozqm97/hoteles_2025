/**
 * JP_ServiceProduct.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceProduct  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo;

    private es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions;

    private es.juniper.www.webservice._2007.JP_ServiceBookingInfo serviceBookingInfo;

    private java.lang.String code;  // attribute

    private java.lang.String ICode;  // attribute

    private boolean searchMore;  // attribute

    private int order;  // attribute

    public JP_ServiceProduct() {
    }

    public JP_ServiceProduct(
           es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo,
           es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions,
           es.juniper.www.webservice._2007.JP_ServiceBookingInfo serviceBookingInfo,
           java.lang.String code,
           java.lang.String ICode,
           boolean searchMore,
           int order) {
           this.serviceInfo = serviceInfo;
           this.serviceOptions = serviceOptions;
           this.serviceBookingInfo = serviceBookingInfo;
           this.code = code;
           this.ICode = ICode;
           this.searchMore = searchMore;
           this.order = order;
    }


    /**
     * Gets the serviceInfo value for this JP_ServiceProduct.
     * 
     * @return serviceInfo
     */
    public es.juniper.www.webservice._2007.JP_ServiceInfo getServiceInfo() {
        return serviceInfo;
    }


    /**
     * Sets the serviceInfo value for this JP_ServiceProduct.
     * 
     * @param serviceInfo
     */
    public void setServiceInfo(es.juniper.www.webservice._2007.JP_ServiceInfo serviceInfo) {
        this.serviceInfo = serviceInfo;
    }


    /**
     * Gets the serviceOptions value for this JP_ServiceProduct.
     * 
     * @return serviceOptions
     */
    public es.juniper.www.webservice._2007.JP_ServiceOption[] getServiceOptions() {
        return serviceOptions;
    }


    /**
     * Sets the serviceOptions value for this JP_ServiceProduct.
     * 
     * @param serviceOptions
     */
    public void setServiceOptions(es.juniper.www.webservice._2007.JP_ServiceOption[] serviceOptions) {
        this.serviceOptions = serviceOptions;
    }


    /**
     * Gets the serviceBookingInfo value for this JP_ServiceProduct.
     * 
     * @return serviceBookingInfo
     */
    public es.juniper.www.webservice._2007.JP_ServiceBookingInfo getServiceBookingInfo() {
        return serviceBookingInfo;
    }


    /**
     * Sets the serviceBookingInfo value for this JP_ServiceProduct.
     * 
     * @param serviceBookingInfo
     */
    public void setServiceBookingInfo(es.juniper.www.webservice._2007.JP_ServiceBookingInfo serviceBookingInfo) {
        this.serviceBookingInfo = serviceBookingInfo;
    }


    /**
     * Gets the code value for this JP_ServiceProduct.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceProduct.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the ICode value for this JP_ServiceProduct.
     * 
     * @return ICode
     */
    public java.lang.String getICode() {
        return ICode;
    }


    /**
     * Sets the ICode value for this JP_ServiceProduct.
     * 
     * @param ICode
     */
    public void setICode(java.lang.String ICode) {
        this.ICode = ICode;
    }


    /**
     * Gets the searchMore value for this JP_ServiceProduct.
     * 
     * @return searchMore
     */
    public boolean isSearchMore() {
        return searchMore;
    }


    /**
     * Sets the searchMore value for this JP_ServiceProduct.
     * 
     * @param searchMore
     */
    public void setSearchMore(boolean searchMore) {
        this.searchMore = searchMore;
    }


    /**
     * Gets the order value for this JP_ServiceProduct.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_ServiceProduct.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceProduct)) return false;
        JP_ServiceProduct other = (JP_ServiceProduct) obj;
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
              java.util.Arrays.equals(this.serviceOptions, other.getServiceOptions()))) &&
            ((this.serviceBookingInfo==null && other.getServiceBookingInfo()==null) || 
             (this.serviceBookingInfo!=null &&
              this.serviceBookingInfo.equals(other.getServiceBookingInfo()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.ICode==null && other.getICode()==null) || 
             (this.ICode!=null &&
              this.ICode.equals(other.getICode()))) &&
            this.searchMore == other.isSearchMore() &&
            this.order == other.getOrder();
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
        if (getServiceBookingInfo() != null) {
            _hashCode += getServiceBookingInfo().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getICode() != null) {
            _hashCode += getICode().hashCode();
        }
        _hashCode += (isSearchMore() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getOrder();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceProduct.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceProduct"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ICode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ICode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("searchMore");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SearchMore"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceBookingInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceBookingInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceBookingInfo"));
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
