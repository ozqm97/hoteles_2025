/**
 * JP_SearchSegmentTransfers.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentTransfers  extends es.juniper.www.webservice._2007.JP_SearchSegmentBase  implements java.io.Serializable {
    private java.lang.String[] suppliers;

    private org.apache.axis.types.Time hour;  // attribute

    private org.apache.axis.types.Time hourEnd;  // attribute

    private int type;  // attribute

    private int internalSupplier;  // attribute

    private es.juniper.www.webservice._2007.JP_RouteType route;  // attribute

    private java.lang.String code;  // attribute

    private java.lang.String optionCode;  // attribute

    public JP_SearchSegmentTransfers() {
    }

    public JP_SearchSegmentTransfers(
           java.util.Date start,
           java.util.Date end,
           int originZone,
           java.lang.String JPDCode,
           int destinationZone,
           org.apache.axis.types.Time hour,
           org.apache.axis.types.Time hourEnd,
           int type,
           int internalSupplier,
           es.juniper.www.webservice._2007.JP_RouteType route,
           java.lang.String code,
           java.lang.String optionCode,
           java.lang.String[] suppliers) {
        super(
            start,
            end,
            originZone,
            JPDCode,
            destinationZone);
        this.hour = hour;
        this.hourEnd = hourEnd;
        this.type = type;
        this.internalSupplier = internalSupplier;
        this.route = route;
        this.code = code;
        this.optionCode = optionCode;
        this.suppliers = suppliers;
    }


    /**
     * Gets the suppliers value for this JP_SearchSegmentTransfers.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_SearchSegmentTransfers.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the hour value for this JP_SearchSegmentTransfers.
     * 
     * @return hour
     */
    public org.apache.axis.types.Time getHour() {
        return hour;
    }


    /**
     * Sets the hour value for this JP_SearchSegmentTransfers.
     * 
     * @param hour
     */
    public void setHour(org.apache.axis.types.Time hour) {
        this.hour = hour;
    }


    /**
     * Gets the hourEnd value for this JP_SearchSegmentTransfers.
     * 
     * @return hourEnd
     */
    public org.apache.axis.types.Time getHourEnd() {
        return hourEnd;
    }


    /**
     * Sets the hourEnd value for this JP_SearchSegmentTransfers.
     * 
     * @param hourEnd
     */
    public void setHourEnd(org.apache.axis.types.Time hourEnd) {
        this.hourEnd = hourEnd;
    }


    /**
     * Gets the type value for this JP_SearchSegmentTransfers.
     * 
     * @return type
     */
    public int getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_SearchSegmentTransfers.
     * 
     * @param type
     */
    public void setType(int type) {
        this.type = type;
    }


    /**
     * Gets the internalSupplier value for this JP_SearchSegmentTransfers.
     * 
     * @return internalSupplier
     */
    public int getInternalSupplier() {
        return internalSupplier;
    }


    /**
     * Sets the internalSupplier value for this JP_SearchSegmentTransfers.
     * 
     * @param internalSupplier
     */
    public void setInternalSupplier(int internalSupplier) {
        this.internalSupplier = internalSupplier;
    }


    /**
     * Gets the route value for this JP_SearchSegmentTransfers.
     * 
     * @return route
     */
    public es.juniper.www.webservice._2007.JP_RouteType getRoute() {
        return route;
    }


    /**
     * Sets the route value for this JP_SearchSegmentTransfers.
     * 
     * @param route
     */
    public void setRoute(es.juniper.www.webservice._2007.JP_RouteType route) {
        this.route = route;
    }


    /**
     * Gets the code value for this JP_SearchSegmentTransfers.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_SearchSegmentTransfers.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the optionCode value for this JP_SearchSegmentTransfers.
     * 
     * @return optionCode
     */
    public java.lang.String getOptionCode() {
        return optionCode;
    }


    /**
     * Sets the optionCode value for this JP_SearchSegmentTransfers.
     * 
     * @param optionCode
     */
    public void setOptionCode(java.lang.String optionCode) {
        this.optionCode = optionCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentTransfers)) return false;
        JP_SearchSegmentTransfers other = (JP_SearchSegmentTransfers) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.suppliers==null && other.getSuppliers()==null) || 
             (this.suppliers!=null &&
              java.util.Arrays.equals(this.suppliers, other.getSuppliers()))) &&
            ((this.hour==null && other.getHour()==null) || 
             (this.hour!=null &&
              this.hour.equals(other.getHour()))) &&
            ((this.hourEnd==null && other.getHourEnd()==null) || 
             (this.hourEnd!=null &&
              this.hourEnd.equals(other.getHourEnd()))) &&
            this.type == other.getType() &&
            this.internalSupplier == other.getInternalSupplier() &&
            ((this.route==null && other.getRoute()==null) || 
             (this.route!=null &&
              this.route.equals(other.getRoute()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.optionCode==null && other.getOptionCode()==null) || 
             (this.optionCode!=null &&
              this.optionCode.equals(other.getOptionCode())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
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
        if (getHour() != null) {
            _hashCode += getHour().hashCode();
        }
        if (getHourEnd() != null) {
            _hashCode += getHourEnd().hashCode();
        }
        _hashCode += getType();
        _hashCode += getInternalSupplier();
        if (getRoute() != null) {
            _hashCode += getRoute().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getOptionCode() != null) {
            _hashCode += getOptionCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentTransfers.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentTransfers"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hour");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Hour"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hourEnd");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HourEnd"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("internalSupplier");
        attrField.setXmlName(new javax.xml.namespace.QName("", "InternalSupplier"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("route");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Route"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("optionCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OptionCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
