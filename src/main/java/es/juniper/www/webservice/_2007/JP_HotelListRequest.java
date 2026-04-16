/**
 * JP_HotelListRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelListRequest  implements java.io.Serializable {
    private java.lang.String[] suppliers;

    private java.lang.String zoneCode;  // attribute

    private boolean showBasicInfo;  // attribute

    public JP_HotelListRequest() {
    }

    public JP_HotelListRequest(
           java.lang.String[] suppliers,
           java.lang.String zoneCode,
           boolean showBasicInfo) {
           this.suppliers = suppliers;
           this.zoneCode = zoneCode;
           this.showBasicInfo = showBasicInfo;
    }


    /**
     * Gets the suppliers value for this JP_HotelListRequest.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_HotelListRequest.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the zoneCode value for this JP_HotelListRequest.
     * 
     * @return zoneCode
     */
    public java.lang.String getZoneCode() {
        return zoneCode;
    }


    /**
     * Sets the zoneCode value for this JP_HotelListRequest.
     * 
     * @param zoneCode
     */
    public void setZoneCode(java.lang.String zoneCode) {
        this.zoneCode = zoneCode;
    }


    /**
     * Gets the showBasicInfo value for this JP_HotelListRequest.
     * 
     * @return showBasicInfo
     */
    public boolean isShowBasicInfo() {
        return showBasicInfo;
    }


    /**
     * Sets the showBasicInfo value for this JP_HotelListRequest.
     * 
     * @param showBasicInfo
     */
    public void setShowBasicInfo(boolean showBasicInfo) {
        this.showBasicInfo = showBasicInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelListRequest)) return false;
        JP_HotelListRequest other = (JP_HotelListRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.suppliers==null && other.getSuppliers()==null) || 
             (this.suppliers!=null &&
              java.util.Arrays.equals(this.suppliers, other.getSuppliers()))) &&
            ((this.zoneCode==null && other.getZoneCode()==null) || 
             (this.zoneCode!=null &&
              this.zoneCode.equals(other.getZoneCode()))) &&
            this.showBasicInfo == other.isShowBasicInfo();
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
        if (getSuppliers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSuppliers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSuppliers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getZoneCode() != null) {
            _hashCode += getZoneCode().hashCode();
        }
        _hashCode += (isShowBasicInfo() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelListRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelListRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("zoneCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ZoneCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("showBasicInfo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ShowBasicInfo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suppliers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Suppliers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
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
