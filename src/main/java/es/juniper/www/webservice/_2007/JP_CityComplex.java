/**
 * JP_CityComplex.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CityComplex  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_ZoneIdName country;

    private es.juniper.www.webservice._2007.JP_ZoneIdName region;

    private java.lang.String id;  // attribute

    private java.lang.String JPDCode;  // attribute

    public JP_CityComplex() {
    }

    public JP_CityComplex(
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_ZoneIdName country,
           es.juniper.www.webservice._2007.JP_ZoneIdName region,
           java.lang.String id,
           java.lang.String JPDCode) {
           this.name = name;
           this.country = country;
           this.region = region;
           this.id = id;
           this.JPDCode = JPDCode;
    }


    /**
     * Gets the name value for this JP_CityComplex.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CityComplex.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the country value for this JP_CityComplex.
     * 
     * @return country
     */
    public es.juniper.www.webservice._2007.JP_ZoneIdName getCountry() {
        return country;
    }


    /**
     * Sets the country value for this JP_CityComplex.
     * 
     * @param country
     */
    public void setCountry(es.juniper.www.webservice._2007.JP_ZoneIdName country) {
        this.country = country;
    }


    /**
     * Gets the region value for this JP_CityComplex.
     * 
     * @return region
     */
    public es.juniper.www.webservice._2007.JP_ZoneIdName getRegion() {
        return region;
    }


    /**
     * Sets the region value for this JP_CityComplex.
     * 
     * @param region
     */
    public void setRegion(es.juniper.www.webservice._2007.JP_ZoneIdName region) {
        this.region = region;
    }


    /**
     * Gets the id value for this JP_CityComplex.
     * 
     * @return id
     */
    public java.lang.String getId() {
        return id;
    }


    /**
     * Sets the id value for this JP_CityComplex.
     * 
     * @param id
     */
    public void setId(java.lang.String id) {
        this.id = id;
    }


    /**
     * Gets the JPDCode value for this JP_CityComplex.
     * 
     * @return JPDCode
     */
    public java.lang.String getJPDCode() {
        return JPDCode;
    }


    /**
     * Sets the JPDCode value for this JP_CityComplex.
     * 
     * @param JPDCode
     */
    public void setJPDCode(java.lang.String JPDCode) {
        this.JPDCode = JPDCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CityComplex)) return false;
        JP_CityComplex other = (JP_CityComplex) obj;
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
            ((this.country==null && other.getCountry()==null) || 
             (this.country!=null &&
              this.country.equals(other.getCountry()))) &&
            ((this.region==null && other.getRegion()==null) || 
             (this.region!=null &&
              this.region.equals(other.getRegion()))) &&
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.JPDCode==null && other.getJPDCode()==null) || 
             (this.JPDCode!=null &&
              this.JPDCode.equals(other.getJPDCode())));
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
        if (getCountry() != null) {
            _hashCode += getCountry().hashCode();
        }
        if (getRegion() != null) {
            _hashCode += getRegion().hashCode();
        }
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getJPDCode() != null) {
            _hashCode += getJPDCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CityComplex.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CityComplex"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("id");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Id"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPDCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPDCode"));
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
        elemField.setFieldName("country");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Country"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneIdName"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("region");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Region"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneIdName"));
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
