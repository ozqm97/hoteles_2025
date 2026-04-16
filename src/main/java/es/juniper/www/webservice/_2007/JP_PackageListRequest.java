/**
 * JP_PackageListRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageListRequest  implements java.io.Serializable {
    private java.lang.String[] suppliers;

    private int originZone;  // attribute

    private int destinationZone;  // attribute

    private boolean masters;  // attribute

    public JP_PackageListRequest() {
    }

    public JP_PackageListRequest(
           java.lang.String[] suppliers,
           int originZone,
           int destinationZone,
           boolean masters) {
           this.suppliers = suppliers;
           this.originZone = originZone;
           this.destinationZone = destinationZone;
           this.masters = masters;
    }


    /**
     * Gets the suppliers value for this JP_PackageListRequest.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_PackageListRequest.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the originZone value for this JP_PackageListRequest.
     * 
     * @return originZone
     */
    public int getOriginZone() {
        return originZone;
    }


    /**
     * Sets the originZone value for this JP_PackageListRequest.
     * 
     * @param originZone
     */
    public void setOriginZone(int originZone) {
        this.originZone = originZone;
    }


    /**
     * Gets the destinationZone value for this JP_PackageListRequest.
     * 
     * @return destinationZone
     */
    public int getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_PackageListRequest.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(int destinationZone) {
        this.destinationZone = destinationZone;
    }


    /**
     * Gets the masters value for this JP_PackageListRequest.
     * 
     * @return masters
     */
    public boolean isMasters() {
        return masters;
    }


    /**
     * Sets the masters value for this JP_PackageListRequest.
     * 
     * @param masters
     */
    public void setMasters(boolean masters) {
        this.masters = masters;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageListRequest)) return false;
        JP_PackageListRequest other = (JP_PackageListRequest) obj;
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
            this.originZone == other.getOriginZone() &&
            this.destinationZone == other.getDestinationZone() &&
            this.masters == other.isMasters();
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
        _hashCode += getOriginZone();
        _hashCode += getDestinationZone();
        _hashCode += (isMasters() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageListRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageListRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("masters");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Masters"));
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
