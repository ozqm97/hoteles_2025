/**
 * JP_Supplier.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Supplier  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String code;  // attribute

    private java.lang.String intCode;  // attribute

    private java.lang.String phoneNumber1;  // attribute

    private java.lang.String phoneNumber2;  // attribute

    public JP_Supplier() {
    }

    public JP_Supplier(
           java.lang.String name,
           java.lang.String code,
           java.lang.String intCode,
           java.lang.String phoneNumber1,
           java.lang.String phoneNumber2) {
           this.name = name;
           this.code = code;
           this.intCode = intCode;
           this.phoneNumber1 = phoneNumber1;
           this.phoneNumber2 = phoneNumber2;
    }


    /**
     * Gets the name value for this JP_Supplier.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_Supplier.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the code value for this JP_Supplier.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_Supplier.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the intCode value for this JP_Supplier.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_Supplier.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }


    /**
     * Gets the phoneNumber1 value for this JP_Supplier.
     * 
     * @return phoneNumber1
     */
    public java.lang.String getPhoneNumber1() {
        return phoneNumber1;
    }


    /**
     * Sets the phoneNumber1 value for this JP_Supplier.
     * 
     * @param phoneNumber1
     */
    public void setPhoneNumber1(java.lang.String phoneNumber1) {
        this.phoneNumber1 = phoneNumber1;
    }


    /**
     * Gets the phoneNumber2 value for this JP_Supplier.
     * 
     * @return phoneNumber2
     */
    public java.lang.String getPhoneNumber2() {
        return phoneNumber2;
    }


    /**
     * Sets the phoneNumber2 value for this JP_Supplier.
     * 
     * @param phoneNumber2
     */
    public void setPhoneNumber2(java.lang.String phoneNumber2) {
        this.phoneNumber2 = phoneNumber2;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Supplier)) return false;
        JP_Supplier other = (JP_Supplier) obj;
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
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.intCode==null && other.getIntCode()==null) || 
             (this.intCode!=null &&
              this.intCode.equals(other.getIntCode()))) &&
            ((this.phoneNumber1==null && other.getPhoneNumber1()==null) || 
             (this.phoneNumber1!=null &&
              this.phoneNumber1.equals(other.getPhoneNumber1()))) &&
            ((this.phoneNumber2==null && other.getPhoneNumber2()==null) || 
             (this.phoneNumber2!=null &&
              this.phoneNumber2.equals(other.getPhoneNumber2())));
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
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getIntCode() != null) {
            _hashCode += getIntCode().hashCode();
        }
        if (getPhoneNumber1() != null) {
            _hashCode += getPhoneNumber1().hashCode();
        }
        if (getPhoneNumber2() != null) {
            _hashCode += getPhoneNumber2().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Supplier.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("phoneNumber1");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PhoneNumber1"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("phoneNumber2");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PhoneNumber2"));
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
