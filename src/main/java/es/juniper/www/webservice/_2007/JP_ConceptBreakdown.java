/**
 * JP_ConceptBreakdown.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ConceptBreakdown  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ItemBreakdown[] items;

    private es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] taxes;

    private es.juniper.www.webservice._2007.JP_ConceptBreakdownType type;  // attribute

    private java.lang.String name;  // attribute

    private java.lang.String code;  // attribute

    private java.lang.String relationalCode;  // attribute

    public JP_ConceptBreakdown() {
    }

    public JP_ConceptBreakdown(
           es.juniper.www.webservice._2007.JP_ItemBreakdown[] items,
           es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] taxes,
           es.juniper.www.webservice._2007.JP_ConceptBreakdownType type,
           java.lang.String name,
           java.lang.String code,
           java.lang.String relationalCode) {
           this.items = items;
           this.taxes = taxes;
           this.type = type;
           this.name = name;
           this.code = code;
           this.relationalCode = relationalCode;
    }


    /**
     * Gets the items value for this JP_ConceptBreakdown.
     * 
     * @return items
     */
    public es.juniper.www.webservice._2007.JP_ItemBreakdown[] getItems() {
        return items;
    }


    /**
     * Sets the items value for this JP_ConceptBreakdown.
     * 
     * @param items
     */
    public void setItems(es.juniper.www.webservice._2007.JP_ItemBreakdown[] items) {
        this.items = items;
    }


    /**
     * Gets the taxes value for this JP_ConceptBreakdown.
     * 
     * @return taxes
     */
    public es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] getTaxes() {
        return taxes;
    }


    /**
     * Sets the taxes value for this JP_ConceptBreakdown.
     * 
     * @param taxes
     */
    public void setTaxes(es.juniper.www.webservice._2007.JP_CommonPriceBreakdown[] taxes) {
        this.taxes = taxes;
    }


    /**
     * Gets the type value for this JP_ConceptBreakdown.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_ConceptBreakdownType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_ConceptBreakdown.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_ConceptBreakdownType type) {
        this.type = type;
    }


    /**
     * Gets the name value for this JP_ConceptBreakdown.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_ConceptBreakdown.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the code value for this JP_ConceptBreakdown.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ConceptBreakdown.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the relationalCode value for this JP_ConceptBreakdown.
     * 
     * @return relationalCode
     */
    public java.lang.String getRelationalCode() {
        return relationalCode;
    }


    /**
     * Sets the relationalCode value for this JP_ConceptBreakdown.
     * 
     * @param relationalCode
     */
    public void setRelationalCode(java.lang.String relationalCode) {
        this.relationalCode = relationalCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ConceptBreakdown)) return false;
        JP_ConceptBreakdown other = (JP_ConceptBreakdown) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.items==null && other.getItems()==null) || 
             (this.items!=null &&
              java.util.Arrays.equals(this.items, other.getItems()))) &&
            ((this.taxes==null && other.getTaxes()==null) || 
             (this.taxes!=null &&
              java.util.Arrays.equals(this.taxes, other.getTaxes()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.relationalCode==null && other.getRelationalCode()==null) || 
             (this.relationalCode!=null &&
              this.relationalCode.equals(other.getRelationalCode())));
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
        if (getItems() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getItems());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getItems(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getRelationalCode() != null) {
            _hashCode += getRelationalCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ConceptBreakdown.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ConceptBreakdown"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_ConceptBreakdown>Type"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("name");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Name"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("relationalCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RelationalCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("items");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Items"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemBreakdown"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Item"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Taxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CommonPriceBreakdown"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Tax"));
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
