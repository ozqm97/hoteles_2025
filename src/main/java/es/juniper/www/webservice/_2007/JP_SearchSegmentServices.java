/**
 * JP_SearchSegmentServices.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentServices  extends es.juniper.www.webservice._2007.JP_SearchSegmentBase  implements java.io.Serializable {
    private java.lang.String[] suppliers;

    private int type;  // attribute

    private int _class;  // attribute

    private java.lang.String code;  // attribute

    private java.lang.String optionCode;  // attribute

    private int internalSupplier;  // attribute

    public JP_SearchSegmentServices() {
    }

    public JP_SearchSegmentServices(
           java.util.Date start,
           java.util.Date end,
           int originZone,
           java.lang.String JPDCode,
           int destinationZone,
           int type,
           int _class,
           java.lang.String code,
           java.lang.String optionCode,
           int internalSupplier,
           java.lang.String[] suppliers) {
        super(
            start,
            end,
            originZone,
            JPDCode,
            destinationZone);
        this.type = type;
        this._class = _class;
        this.code = code;
        this.optionCode = optionCode;
        this.internalSupplier = internalSupplier;
        this.suppliers = suppliers;
    }


    /**
     * Gets the suppliers value for this JP_SearchSegmentServices.
     * 
     * @return suppliers
     */
    public java.lang.String[] getSuppliers() {
        return suppliers;
    }


    /**
     * Sets the suppliers value for this JP_SearchSegmentServices.
     * 
     * @param suppliers
     */
    public void setSuppliers(java.lang.String[] suppliers) {
        this.suppliers = suppliers;
    }


    /**
     * Gets the type value for this JP_SearchSegmentServices.
     * 
     * @return type
     */
    public int getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_SearchSegmentServices.
     * 
     * @param type
     */
    public void setType(int type) {
        this.type = type;
    }


    /**
     * Gets the _class value for this JP_SearchSegmentServices.
     * 
     * @return _class
     */
    public int get_class() {
        return _class;
    }


    /**
     * Sets the _class value for this JP_SearchSegmentServices.
     * 
     * @param _class
     */
    public void set_class(int _class) {
        this._class = _class;
    }


    /**
     * Gets the code value for this JP_SearchSegmentServices.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_SearchSegmentServices.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the optionCode value for this JP_SearchSegmentServices.
     * 
     * @return optionCode
     */
    public java.lang.String getOptionCode() {
        return optionCode;
    }


    /**
     * Sets the optionCode value for this JP_SearchSegmentServices.
     * 
     * @param optionCode
     */
    public void setOptionCode(java.lang.String optionCode) {
        this.optionCode = optionCode;
    }


    /**
     * Gets the internalSupplier value for this JP_SearchSegmentServices.
     * 
     * @return internalSupplier
     */
    public int getInternalSupplier() {
        return internalSupplier;
    }


    /**
     * Sets the internalSupplier value for this JP_SearchSegmentServices.
     * 
     * @param internalSupplier
     */
    public void setInternalSupplier(int internalSupplier) {
        this.internalSupplier = internalSupplier;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentServices)) return false;
        JP_SearchSegmentServices other = (JP_SearchSegmentServices) obj;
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
            this.type == other.getType() &&
            this._class == other.get_class() &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.optionCode==null && other.getOptionCode()==null) || 
             (this.optionCode!=null &&
              this.optionCode.equals(other.getOptionCode()))) &&
            this.internalSupplier == other.getInternalSupplier();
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
        _hashCode += getType();
        _hashCode += get_class();
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getOptionCode() != null) {
            _hashCode += getOptionCode().hashCode();
        }
        _hashCode += getInternalSupplier();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentServices.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentServices"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("_class");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Class"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("internalSupplier");
        attrField.setXmlName(new javax.xml.namespace.QName("", "InternalSupplier"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
