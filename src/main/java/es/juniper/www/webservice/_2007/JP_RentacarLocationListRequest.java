/**
 * JP_RentacarLocationListRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarLocationListRequest  implements java.io.Serializable {
    private java.lang.String[] suppliers;

    private int zoneCode;  // attribute

    private boolean showBasicInfo;  // attribute

    public JP_RentacarLocationListRequest() {
    }

    public JP_RentacarLocationListRequest(
           java.lang.String[] suppliers,
           int zoneCode,
           boolean showBasicInfo) {
           this.suppliers = suppliers;
           this.zoneCode = zoneCode;
           this.showBasicInfo = showBasicInfo;
    }


    /**
     * Gets the suppliers value for this JP_RentacarLocationListRequest.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_RentacarLocationListRequest.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the zoneCode value for this JP_RentacarLocationListRequest.
     * 
     * @return zoneCode
     */
    public int getZoneCode() {
        return zoneCode;
    }


    /**
     * Sets the zoneCode value for this JP_RentacarLocationListRequest.
     * 
     * @param zoneCode
     */
    public void setZoneCode(int zoneCode) {
        this.zoneCode = zoneCode;
    }


    /**
     * Gets the showBasicInfo value for this JP_RentacarLocationListRequest.
     * 
     * @return showBasicInfo
     */
    public boolean isShowBasicInfo() {
        return showBasicInfo;
    }


    /**
     * Sets the showBasicInfo value for this JP_RentacarLocationListRequest.
     * 
     * @param showBasicInfo
     */
    public void setShowBasicInfo(boolean showBasicInfo) {
        this.showBasicInfo = showBasicInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarLocationListRequest)) return false;
        JP_RentacarLocationListRequest other = (JP_RentacarLocationListRequest) obj;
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
            this.zoneCode == other.getZoneCode() &&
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
        _hashCode += getZoneCode();
        _hashCode += (isShowBasicInfo() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarLocationListRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationListRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("zoneCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ZoneCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
