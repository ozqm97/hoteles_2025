/**
 * JP_ZoneInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ZoneInfo  extends es.juniper.www.webservice._2007.JP_Zone  implements java.io.Serializable {
    private java.lang.String fullName;

    private es.juniper.www.webservice._2007.JP_ZoneNameByLanguage[] nameByLanguages;

    public JP_ZoneInfo() {
    }

    public JP_ZoneInfo(
           java.lang.String JPDCode,
           java.lang.String parentJPDCode,
           java.lang.String IATA,
           java.lang.String areaType,
           boolean searchable,
           java.lang.String code,
           java.lang.String parentCode,
           java.lang.String name,
           java.lang.String fullName,
           es.juniper.www.webservice._2007.JP_ZoneNameByLanguage[] nameByLanguages) {
        super(
            JPDCode,
            parentJPDCode,
            IATA,
            areaType,
            searchable,
            code,
            parentCode,
            name);
        this.fullName = fullName;
        this.nameByLanguages = nameByLanguages;
    }


    /**
     * Gets the fullName value for this JP_ZoneInfo.
     * 
     * @return fullName
     */
    public java.lang.String getFullName() {
        return fullName;
    }


    /**
     * Sets the fullName value for this JP_ZoneInfo.
     * 
     * @param fullName
     */
    public void setFullName(java.lang.String fullName) {
        this.fullName = fullName;
    }


    /**
     * Gets the nameByLanguages value for this JP_ZoneInfo.
     * 
     * @return nameByLanguages
     */
    public es.juniper.www.webservice._2007.JP_ZoneNameByLanguage[] getNameByLanguages() {
        return nameByLanguages;
    }


    /**
     * Sets the nameByLanguages value for this JP_ZoneInfo.
     * 
     * @param nameByLanguages
     */
    public void setNameByLanguages(es.juniper.www.webservice._2007.JP_ZoneNameByLanguage[] nameByLanguages) {
        this.nameByLanguages = nameByLanguages;
    }

    public es.juniper.www.webservice._2007.JP_ZoneNameByLanguage getNameByLanguages(int i) {
        return this.nameByLanguages[i];
    }

    public void setNameByLanguages(int i, es.juniper.www.webservice._2007.JP_ZoneNameByLanguage _value) {
        this.nameByLanguages[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ZoneInfo)) return false;
        JP_ZoneInfo other = (JP_ZoneInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.fullName==null && other.getFullName()==null) || 
             (this.fullName!=null &&
              this.fullName.equals(other.getFullName()))) &&
            ((this.nameByLanguages==null && other.getNameByLanguages()==null) || 
             (this.nameByLanguages!=null &&
              java.util.Arrays.equals(this.nameByLanguages, other.getNameByLanguages())));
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
        if (getFullName() != null) {
            _hashCode += getFullName().hashCode();
        }
        if (getNameByLanguages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getNameByLanguages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getNameByLanguages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ZoneInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fullName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FullName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("nameByLanguages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "NameByLanguages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ZoneNameByLanguage"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
