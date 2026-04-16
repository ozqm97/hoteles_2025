/**
 * JP_Zone.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Zone  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String JPDCode;  // attribute

    private java.lang.String parentJPDCode;  // attribute

    private java.lang.String IATA;  // attribute

    private java.lang.String areaType;  // attribute

    private boolean searchable;  // attribute

    private java.lang.String code;  // attribute

    private java.lang.String parentCode;  // attribute

    public JP_Zone() {
    }
    public JP_Zone(
           
           java.lang.String JPDCode,
           java.lang.String parentJPDCode,
           java.lang.String IATA,
           java.lang.String areaType,
           boolean searchable,
           java.lang.String code,
           java.lang.String parentCode,
           java.lang.String name) {
           this.name = name;
           this.JPDCode = JPDCode;
           this.parentJPDCode = parentJPDCode;
           this.IATA = IATA;
           this.areaType = areaType;
           this.searchable = searchable;
           this.code = code;
           this.parentCode = parentCode;
    }


    /**
     * Gets the name value for this JP_Zone.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_Zone.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the JPDCode value for this JP_Zone.
     * 
     * @return JPDCode
     */
    public java.lang.String getJPDCode() {
        return JPDCode;
    }


    /**
     * Sets the JPDCode value for this JP_Zone.
     * 
     * @param JPDCode
     */
    public void setJPDCode(java.lang.String JPDCode) {
        this.JPDCode = JPDCode;
    }


    /**
     * Gets the parentJPDCode value for this JP_Zone.
     * 
     * @return parentJPDCode
     */
    public java.lang.String getParentJPDCode() {
        return parentJPDCode;
    }


    /**
     * Sets the parentJPDCode value for this JP_Zone.
     * 
     * @param parentJPDCode
     */
    public void setParentJPDCode(java.lang.String parentJPDCode) {
        this.parentJPDCode = parentJPDCode;
    }


    /**
     * Gets the IATA value for this JP_Zone.
     * 
     * @return IATA
     */
    public java.lang.String getIATA() {
        return IATA;
    }


    /**
     * Sets the IATA value for this JP_Zone.
     * 
     * @param IATA
     */
    public void setIATA(java.lang.String IATA) {
        this.IATA = IATA;
    }


    /**
     * Gets the areaType value for this JP_Zone.
     * 
     * @return areaType
     */
    public java.lang.String getAreaType() {
        return areaType;
    }


    /**
     * Sets the areaType value for this JP_Zone.
     * 
     * @param areaType
     */
    public void setAreaType(java.lang.String areaType) {
        this.areaType = areaType;
    }


    /**
     * Gets the searchable value for this JP_Zone.
     * 
     * @return searchable
     */
    public boolean isSearchable() {
        return searchable;
    }


    /**
     * Sets the searchable value for this JP_Zone.
     * 
     * @param searchable
     */
    public void setSearchable(boolean searchable) {
        this.searchable = searchable;
    }


    /**
     * Gets the code value for this JP_Zone.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Zone.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the parentCode value for this JP_Zone.
     * 
     * @return parentCode
     */
    public java.lang.String getParentCode() {
        return parentCode;
    }


    /**
     * Sets the parentCode value for this JP_Zone.
     * 
     * @param parentCode
     */
    public void setParentCode(java.lang.String parentCode) {
        this.parentCode = parentCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Zone)) return false;
        JP_Zone other = (JP_Zone) obj;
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
            ((this.JPDCode==null && other.getJPDCode()==null) || 
             (this.JPDCode!=null &&
              this.JPDCode.equals(other.getJPDCode()))) &&
            ((this.parentJPDCode==null && other.getParentJPDCode()==null) || 
             (this.parentJPDCode!=null &&
              this.parentJPDCode.equals(other.getParentJPDCode()))) &&
            ((this.IATA==null && other.getIATA()==null) || 
             (this.IATA!=null &&
              this.IATA.equals(other.getIATA()))) &&
            ((this.areaType==null && other.getAreaType()==null) || 
             (this.areaType!=null &&
              this.areaType.equals(other.getAreaType()))) &&
            this.searchable == other.isSearchable() &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.parentCode==null && other.getParentCode()==null) || 
             (this.parentCode!=null &&
              this.parentCode.equals(other.getParentCode())));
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
        if (getJPDCode() != null) {
            _hashCode += getJPDCode().hashCode();
        }
        if (getParentJPDCode() != null) {
            _hashCode += getParentJPDCode().hashCode();
        }
        if (getIATA() != null) {
            _hashCode += getIATA().hashCode();
        }
        if (getAreaType() != null) {
            _hashCode += getAreaType().hashCode();
        }
        _hashCode += (isSearchable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getParentCode() != null) {
            _hashCode += getParentCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Zone.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPDCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPDCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("parentJPDCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ParentJPDCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("IATA");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IATA"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("areaType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AreaType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("searchable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Searchable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("parentCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ParentCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
