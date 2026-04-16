/**
 * JP_ServiceSimpleInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceSimpleInfo  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_ServiceOption[] options;

    private es.juniper.www.webservice._2007.JP_Zone[] zones;

    private es.juniper.www.webservice._2007.JP_Origin[] origins;

    private es.juniper.www.webservice._2007.JP_Destination[] destinations;

    private es.juniper.www.webservice._2007.JP_ServiceType serviceType;

    private es.juniper.www.webservice._2007.JP_ServiceContract[] contracts;

    private java.lang.String code;  // attribute

    private int intCode;  // attribute

    private int productGroup;  // attribute

    private java.lang.String productType;  // attribute

    private java.lang.String productTypeBreakdown;  // attribute

    private int serviceTypeCode;  // attribute

    public JP_ServiceSimpleInfo() {
    }

    public JP_ServiceSimpleInfo(
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_ServiceOption[] options,
           es.juniper.www.webservice._2007.JP_Zone[] zones,
           es.juniper.www.webservice._2007.JP_Origin[] origins,
           es.juniper.www.webservice._2007.JP_Destination[] destinations,
           es.juniper.www.webservice._2007.JP_ServiceType serviceType,
           es.juniper.www.webservice._2007.JP_ServiceContract[] contracts,
           java.lang.String code,
           int intCode,
           int productGroup,
           java.lang.String productType,
           java.lang.String productTypeBreakdown,
           int serviceTypeCode) {
           this.name = name;
           this.options = options;
           this.zones = zones;
           this.origins = origins;
           this.destinations = destinations;
           this.serviceType = serviceType;
           this.contracts = contracts;
           this.code = code;
           this.intCode = intCode;
           this.productGroup = productGroup;
           this.productType = productType;
           this.productTypeBreakdown = productTypeBreakdown;
           this.serviceTypeCode = serviceTypeCode;
    }


    /**
     * Gets the name value for this JP_ServiceSimpleInfo.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_ServiceSimpleInfo.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the options value for this JP_ServiceSimpleInfo.
     * 
     * @return options
     */
    public es.juniper.www.webservice._2007.JP_ServiceOption[] getOptions() {
        return options;
    }


    /**
     * Sets the options value for this JP_ServiceSimpleInfo.
     * 
     * @param options
     */
    public void setOptions(es.juniper.www.webservice._2007.JP_ServiceOption[] options) {
        this.options = options;
    }


    /**
     * Gets the zones value for this JP_ServiceSimpleInfo.
     * 
     * @return zones
     */
    public es.juniper.www.webservice._2007.JP_Zone[] getZones() {
        return zones;
    }


    /**
     * Sets the zones value for this JP_ServiceSimpleInfo.
     * 
     * @param zones
     */
    public void setZones(es.juniper.www.webservice._2007.JP_Zone[] zones) {
        this.zones = zones;
    }


    /**
     * Gets the origins value for this JP_ServiceSimpleInfo.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_Origin[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_ServiceSimpleInfo.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_Origin[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_ServiceSimpleInfo.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_Destination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_ServiceSimpleInfo.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_Destination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the serviceType value for this JP_ServiceSimpleInfo.
     * 
     * @return serviceType
     */
    public es.juniper.www.webservice._2007.JP_ServiceType getServiceType() {
        return serviceType;
    }


    /**
     * Sets the serviceType value for this JP_ServiceSimpleInfo.
     * 
     * @param serviceType
     */
    public void setServiceType(es.juniper.www.webservice._2007.JP_ServiceType serviceType) {
        this.serviceType = serviceType;
    }


    /**
     * Gets the contracts value for this JP_ServiceSimpleInfo.
     * 
     * @return contracts
     */
    public es.juniper.www.webservice._2007.JP_ServiceContract[] getContracts() {
        return contracts;
    }


    /**
     * Sets the contracts value for this JP_ServiceSimpleInfo.
     * 
     * @param contracts
     */
    public void setContracts(es.juniper.www.webservice._2007.JP_ServiceContract[] contracts) {
        this.contracts = contracts;
    }


    /**
     * Gets the code value for this JP_ServiceSimpleInfo.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceSimpleInfo.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the intCode value for this JP_ServiceSimpleInfo.
     * 
     * @return intCode
     */
    public int getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_ServiceSimpleInfo.
     * 
     * @param intCode
     */
    public void setIntCode(int intCode) {
        this.intCode = intCode;
    }


    /**
     * Gets the productGroup value for this JP_ServiceSimpleInfo.
     * 
     * @return productGroup
     */
    public int getProductGroup() {
        return productGroup;
    }


    /**
     * Sets the productGroup value for this JP_ServiceSimpleInfo.
     * 
     * @param productGroup
     */
    public void setProductGroup(int productGroup) {
        this.productGroup = productGroup;
    }


    /**
     * Gets the productType value for this JP_ServiceSimpleInfo.
     * 
     * @return productType
     */
    public java.lang.String getProductType() {
        return productType;
    }


    /**
     * Sets the productType value for this JP_ServiceSimpleInfo.
     * 
     * @param productType
     */
    public void setProductType(java.lang.String productType) {
        this.productType = productType;
    }


    /**
     * Gets the productTypeBreakdown value for this JP_ServiceSimpleInfo.
     * 
     * @return productTypeBreakdown
     */
    public java.lang.String getProductTypeBreakdown() {
        return productTypeBreakdown;
    }


    /**
     * Sets the productTypeBreakdown value for this JP_ServiceSimpleInfo.
     * 
     * @param productTypeBreakdown
     */
    public void setProductTypeBreakdown(java.lang.String productTypeBreakdown) {
        this.productTypeBreakdown = productTypeBreakdown;
    }


    /**
     * Gets the serviceTypeCode value for this JP_ServiceSimpleInfo.
     * 
     * @return serviceTypeCode
     */
    public int getServiceTypeCode() {
        return serviceTypeCode;
    }


    /**
     * Sets the serviceTypeCode value for this JP_ServiceSimpleInfo.
     * 
     * @param serviceTypeCode
     */
    public void setServiceTypeCode(int serviceTypeCode) {
        this.serviceTypeCode = serviceTypeCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceSimpleInfo)) return false;
        JP_ServiceSimpleInfo other = (JP_ServiceSimpleInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.options==null && other.getOptions()==null) || 
             (this.options!=null &&
              java.util.Arrays.equals(this.options, other.getOptions()))) &&
            ((this.zones==null && other.getZones()==null) || 
             (this.zones!=null &&
              java.util.Arrays.equals(this.zones, other.getZones()))) &&
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.serviceType==null && other.getServiceType()==null) || 
             (this.serviceType!=null &&
              this.serviceType.equals(other.getServiceType()))) &&
            ((this.contracts==null && other.getContracts()==null) || 
             (this.contracts!=null &&
              java.util.Arrays.equals(this.contracts, other.getContracts()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            this.intCode == other.getIntCode() &&
            this.productGroup == other.getProductGroup() &&
            ((this.productType==null && other.getProductType()==null) || 
             (this.productType!=null &&
              this.productType.equals(other.getProductType()))) &&
            ((this.productTypeBreakdown==null && other.getProductTypeBreakdown()==null) || 
             (this.productTypeBreakdown!=null &&
              this.productTypeBreakdown.equals(other.getProductTypeBreakdown()))) &&
            this.serviceTypeCode == other.getServiceTypeCode();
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getZones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getZones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getZones(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOrigins() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOrigins());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOrigins(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getServiceType() != null) {
            _hashCode += getServiceType().hashCode();
        }
        if (getContracts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getContracts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getContracts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        _hashCode += getIntCode();
        _hashCode += getProductGroup();
        if (getProductType() != null) {
            _hashCode += getProductType().hashCode();
        }
        if (getProductTypeBreakdown() != null) {
            _hashCode += getProductTypeBreakdown().hashCode();
        }
        _hashCode += getServiceTypeCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceSimpleInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceSimpleInfo"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("productGroup");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProductGroup"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("productType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProductType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("productTypeBreakdown");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProductTypeBreakdown"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("serviceTypeCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ServiceTypeCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("options");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Options"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceOption"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("origins");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origins"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Origin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Destination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destination"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ServiceType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contracts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contracts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContract"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contract"));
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
