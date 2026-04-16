/**
 * JP_CruiseChildServices.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseChildServices  implements java.io.Serializable {
    private boolean creche;  // attribute

    private boolean ninzone;  // attribute

    private boolean youthzone;  // attribute

    private boolean ninpool;  // attribute

    private boolean youthprogram;  // attribute

    public JP_CruiseChildServices() {
    }

    public JP_CruiseChildServices(
           boolean creche,
           boolean ninzone,
           boolean youthzone,
           boolean ninpool,
           boolean youthprogram) {
           this.creche = creche;
           this.ninzone = ninzone;
           this.youthzone = youthzone;
           this.ninpool = ninpool;
           this.youthprogram = youthprogram;
    }


    /**
     * Gets the creche value for this JP_CruiseChildServices.
     * 
     * @return creche
     */
    public boolean isCreche() {
        return creche;
    }


    /**
     * Sets the creche value for this JP_CruiseChildServices.
     * 
     * @param creche
     */
    public void setCreche(boolean creche) {
        this.creche = creche;
    }


    /**
     * Gets the ninzone value for this JP_CruiseChildServices.
     * 
     * @return ninzone
     */
    public boolean isNinzone() {
        return ninzone;
    }


    /**
     * Sets the ninzone value for this JP_CruiseChildServices.
     * 
     * @param ninzone
     */
    public void setNinzone(boolean ninzone) {
        this.ninzone = ninzone;
    }


    /**
     * Gets the youthzone value for this JP_CruiseChildServices.
     * 
     * @return youthzone
     */
    public boolean isYouthzone() {
        return youthzone;
    }


    /**
     * Sets the youthzone value for this JP_CruiseChildServices.
     * 
     * @param youthzone
     */
    public void setYouthzone(boolean youthzone) {
        this.youthzone = youthzone;
    }


    /**
     * Gets the ninpool value for this JP_CruiseChildServices.
     * 
     * @return ninpool
     */
    public boolean isNinpool() {
        return ninpool;
    }


    /**
     * Sets the ninpool value for this JP_CruiseChildServices.
     * 
     * @param ninpool
     */
    public void setNinpool(boolean ninpool) {
        this.ninpool = ninpool;
    }


    /**
     * Gets the youthprogram value for this JP_CruiseChildServices.
     * 
     * @return youthprogram
     */
    public boolean isYouthprogram() {
        return youthprogram;
    }


    /**
     * Sets the youthprogram value for this JP_CruiseChildServices.
     * 
     * @param youthprogram
     */
    public void setYouthprogram(boolean youthprogram) {
        this.youthprogram = youthprogram;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseChildServices)) return false;
        JP_CruiseChildServices other = (JP_CruiseChildServices) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.creche == other.isCreche() &&
            this.ninzone == other.isNinzone() &&
            this.youthzone == other.isYouthzone() &&
            this.ninpool == other.isNinpool() &&
            this.youthprogram == other.isYouthprogram();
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
        _hashCode += (isCreche() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isNinzone() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isYouthzone() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isNinpool() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isYouthprogram() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseChildServices.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseChildServices"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("creche");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Creche"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ninzone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Ninzone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("youthzone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Youthzone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ninpool");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Ninpool"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("youthprogram");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Youthprogram"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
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
