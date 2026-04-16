/**
 * JP_CruiseSupplement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseSupplement  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_CruiseExtendedRelPax[] relPaxes;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private int units;  // attribute

    private es.juniper.www.webservice._2007.SuplementsType type;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    public JP_CruiseSupplement() {
    }

    public JP_CruiseSupplement(
           java.lang.String name,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_CruiseExtendedRelPax[] relPaxes,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           int units,
           es.juniper.www.webservice._2007.SuplementsType type,
           java.lang.String ratePlanCode) {
           this.name = name;
           this.description = description;
           this.relPaxes = relPaxes;
           this.prices = prices;
           this.units = units;
           this.type = type;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the name value for this JP_CruiseSupplement.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CruiseSupplement.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_CruiseSupplement.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_CruiseSupplement.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the relPaxes value for this JP_CruiseSupplement.
     * 
     * @return relPaxes
     */
    public es.juniper.www.webservice._2007.JP_CruiseExtendedRelPax[] getRelPaxes() {
        return relPaxes;
    }


    /**
     * Sets the relPaxes value for this JP_CruiseSupplement.
     * 
     * @param relPaxes
     */
    public void setRelPaxes(es.juniper.www.webservice._2007.JP_CruiseExtendedRelPax[] relPaxes) {
        this.relPaxes = relPaxes;
    }


    /**
     * Gets the prices value for this JP_CruiseSupplement.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_CruiseSupplement.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the units value for this JP_CruiseSupplement.
     * 
     * @return units
     */
    public int getUnits() {
        return units;
    }


    /**
     * Sets the units value for this JP_CruiseSupplement.
     * 
     * @param units
     */
    public void setUnits(int units) {
        this.units = units;
    }


    /**
     * Gets the type value for this JP_CruiseSupplement.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.SuplementsType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_CruiseSupplement.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.SuplementsType type) {
        this.type = type;
    }


    /**
     * Gets the ratePlanCode value for this JP_CruiseSupplement.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_CruiseSupplement.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseSupplement)) return false;
        JP_CruiseSupplement other = (JP_CruiseSupplement) obj;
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
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.relPaxes==null && other.getRelPaxes()==null) || 
             (this.relPaxes!=null &&
              java.util.Arrays.equals(this.relPaxes, other.getRelPaxes()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            this.units == other.getUnits() &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode())));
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
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getRelPaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getUnits();
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseSupplement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseSupplement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("units");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Units"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SuplementsType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseExtendedRelPax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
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
