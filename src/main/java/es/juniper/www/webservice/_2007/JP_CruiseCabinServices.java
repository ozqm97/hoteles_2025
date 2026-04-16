/**
 * JP_CruiseCabinServices.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseCabinServices  implements java.io.Serializable {
    private boolean dryer;  // attribute

    private boolean phone;  // attribute

    private boolean cabinasistan;  // attribute

    private boolean internet;  // attribute

    private boolean safe;  // attribute

    private boolean contiguous;  // attribute

    public JP_CruiseCabinServices() {
    }

    public JP_CruiseCabinServices(
           boolean dryer,
           boolean phone,
           boolean cabinasistan,
           boolean internet,
           boolean safe,
           boolean contiguous) {
           this.dryer = dryer;
           this.phone = phone;
           this.cabinasistan = cabinasistan;
           this.internet = internet;
           this.safe = safe;
           this.contiguous = contiguous;
    }


    /**
     * Gets the dryer value for this JP_CruiseCabinServices.
     * 
     * @return dryer
     */
    public boolean isDryer() {
        return dryer;
    }


    /**
     * Sets the dryer value for this JP_CruiseCabinServices.
     * 
     * @param dryer
     */
    public void setDryer(boolean dryer) {
        this.dryer = dryer;
    }


    /**
     * Gets the phone value for this JP_CruiseCabinServices.
     * 
     * @return phone
     */
    public boolean isPhone() {
        return phone;
    }


    /**
     * Sets the phone value for this JP_CruiseCabinServices.
     * 
     * @param phone
     */
    public void setPhone(boolean phone) {
        this.phone = phone;
    }


    /**
     * Gets the cabinasistan value for this JP_CruiseCabinServices.
     * 
     * @return cabinasistan
     */
    public boolean isCabinasistan() {
        return cabinasistan;
    }


    /**
     * Sets the cabinasistan value for this JP_CruiseCabinServices.
     * 
     * @param cabinasistan
     */
    public void setCabinasistan(boolean cabinasistan) {
        this.cabinasistan = cabinasistan;
    }


    /**
     * Gets the internet value for this JP_CruiseCabinServices.
     * 
     * @return internet
     */
    public boolean isInternet() {
        return internet;
    }


    /**
     * Sets the internet value for this JP_CruiseCabinServices.
     * 
     * @param internet
     */
    public void setInternet(boolean internet) {
        this.internet = internet;
    }


    /**
     * Gets the safe value for this JP_CruiseCabinServices.
     * 
     * @return safe
     */
    public boolean isSafe() {
        return safe;
    }


    /**
     * Sets the safe value for this JP_CruiseCabinServices.
     * 
     * @param safe
     */
    public void setSafe(boolean safe) {
        this.safe = safe;
    }


    /**
     * Gets the contiguous value for this JP_CruiseCabinServices.
     * 
     * @return contiguous
     */
    public boolean isContiguous() {
        return contiguous;
    }


    /**
     * Sets the contiguous value for this JP_CruiseCabinServices.
     * 
     * @param contiguous
     */
    public void setContiguous(boolean contiguous) {
        this.contiguous = contiguous;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseCabinServices)) return false;
        JP_CruiseCabinServices other = (JP_CruiseCabinServices) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.dryer == other.isDryer() &&
            this.phone == other.isPhone() &&
            this.cabinasistan == other.isCabinasistan() &&
            this.internet == other.isInternet() &&
            this.safe == other.isSafe() &&
            this.contiguous == other.isContiguous();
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
        _hashCode += (isDryer() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isPhone() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isCabinasistan() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isInternet() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isSafe() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isContiguous() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseCabinServices.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCabinServices"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dryer");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Dryer"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("phone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Phone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cabinasistan");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Cabinasistan"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("internet");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Internet"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("safe");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Safe"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("contiguous");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Contiguous"));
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
