/**
 * JP_FlightSupplement.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightSupplement  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_ExtendedRelPax[] relPaxes;

    private es.juniper.www.webservice._2007.JP_Price price;

    private int units;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    public JP_FlightSupplement() {
    }

    public JP_FlightSupplement(
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_ExtendedRelPax[] relPaxes,
           es.juniper.www.webservice._2007.JP_Price price,
           int units,
           java.lang.String ratePlanCode) {
           this.name = name;
           this.relPaxes = relPaxes;
           this.price = price;
           this.units = units;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the name value for this JP_FlightSupplement.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_FlightSupplement.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the relPaxes value for this JP_FlightSupplement.
     * 
     * @return relPaxes
     */
    public es.juniper.www.webservice._2007.JP_ExtendedRelPax[] getRelPaxes() {
        return relPaxes;
    }


    /**
     * Sets the relPaxes value for this JP_FlightSupplement.
     * 
     * @param relPaxes
     */
    public void setRelPaxes(es.juniper.www.webservice._2007.JP_ExtendedRelPax[] relPaxes) {
        this.relPaxes = relPaxes;
    }


    /**
     * Gets the price value for this JP_FlightSupplement.
     * 
     * @return price
     */
    public es.juniper.www.webservice._2007.JP_Price getPrice() {
        return price;
    }


    /**
     * Sets the price value for this JP_FlightSupplement.
     * 
     * @param price
     */
    public void setPrice(es.juniper.www.webservice._2007.JP_Price price) {
        this.price = price;
    }


    /**
     * Gets the units value for this JP_FlightSupplement.
     * 
     * @return units
     */
    public int getUnits() {
        return units;
    }


    /**
     * Sets the units value for this JP_FlightSupplement.
     * 
     * @param units
     */
    public void setUnits(int units) {
        this.units = units;
    }


    /**
     * Gets the ratePlanCode value for this JP_FlightSupplement.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_FlightSupplement.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightSupplement)) return false;
        JP_FlightSupplement other = (JP_FlightSupplement) obj;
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
            ((this.relPaxes==null && other.getRelPaxes()==null) || 
             (this.relPaxes!=null &&
              java.util.Arrays.equals(this.relPaxes, other.getRelPaxes()))) &&
            ((this.price==null && other.getPrice()==null) || 
             (this.price!=null &&
              this.price.equals(other.getPrice()))) &&
            this.units == other.getUnits() &&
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
        if (getPrice() != null) {
            _hashCode += getPrice().hashCode();
        }
        _hashCode += getUnits();
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightSupplement.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSupplement"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("units");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Units"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setFieldName("relPaxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedRelPax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("price");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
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
