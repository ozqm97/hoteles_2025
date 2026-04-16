/**
 * JP_AgencyStaticData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_AgencyStaticData  implements java.io.Serializable {
    private int code;

    private java.lang.String name;

    private java.lang.String email;

    private es.juniper.www.webservice._2007.JP_PhoneNumber phoneNumber;

    private java.lang.String operationCurrency;

    private es.juniper.www.webservice._2007.JP_AgencyGroup agencyGroup;

    private int type;

    public JP_AgencyStaticData() {
    }

    public JP_AgencyStaticData(
           int code,
           java.lang.String name,
           java.lang.String email,
           es.juniper.www.webservice._2007.JP_PhoneNumber phoneNumber,
           java.lang.String operationCurrency,
           es.juniper.www.webservice._2007.JP_AgencyGroup agencyGroup,
           int type) {
           this.code = code;
           this.name = name;
           this.email = email;
           this.phoneNumber = phoneNumber;
           this.operationCurrency = operationCurrency;
           this.agencyGroup = agencyGroup;
           this.type = type;
    }


    /**
     * Gets the code value for this JP_AgencyStaticData.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_AgencyStaticData.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }


    /**
     * Gets the name value for this JP_AgencyStaticData.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_AgencyStaticData.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the email value for this JP_AgencyStaticData.
     * 
     * @return email
     */
    public java.lang.String getEmail() {
        return email;
    }


    /**
     * Sets the email value for this JP_AgencyStaticData.
     * 
     * @param email
     */
    public void setEmail(java.lang.String email) {
        this.email = email;
    }


    /**
     * Gets the phoneNumber value for this JP_AgencyStaticData.
     * 
     * @return phoneNumber
     */
    public es.juniper.www.webservice._2007.JP_PhoneNumber getPhoneNumber() {
        return phoneNumber;
    }


    /**
     * Sets the phoneNumber value for this JP_AgencyStaticData.
     * 
     * @param phoneNumber
     */
    public void setPhoneNumber(es.juniper.www.webservice._2007.JP_PhoneNumber phoneNumber) {
        this.phoneNumber = phoneNumber;
    }


    /**
     * Gets the operationCurrency value for this JP_AgencyStaticData.
     * 
     * @return operationCurrency
     */
    public java.lang.String getOperationCurrency() {
        return operationCurrency;
    }


    /**
     * Sets the operationCurrency value for this JP_AgencyStaticData.
     * 
     * @param operationCurrency
     */
    public void setOperationCurrency(java.lang.String operationCurrency) {
        this.operationCurrency = operationCurrency;
    }


    /**
     * Gets the agencyGroup value for this JP_AgencyStaticData.
     * 
     * @return agencyGroup
     */
    public es.juniper.www.webservice._2007.JP_AgencyGroup getAgencyGroup() {
        return agencyGroup;
    }


    /**
     * Sets the agencyGroup value for this JP_AgencyStaticData.
     * 
     * @param agencyGroup
     */
    public void setAgencyGroup(es.juniper.www.webservice._2007.JP_AgencyGroup agencyGroup) {
        this.agencyGroup = agencyGroup;
    }


    /**
     * Gets the type value for this JP_AgencyStaticData.
     * 
     * @return type
     */
    public int getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_AgencyStaticData.
     * 
     * @param type
     */
    public void setType(int type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_AgencyStaticData)) return false;
        JP_AgencyStaticData other = (JP_AgencyStaticData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.code == other.getCode() &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.email==null && other.getEmail()==null) || 
             (this.email!=null &&
              this.email.equals(other.getEmail()))) &&
            ((this.phoneNumber==null && other.getPhoneNumber()==null) || 
             (this.phoneNumber!=null &&
              this.phoneNumber.equals(other.getPhoneNumber()))) &&
            ((this.operationCurrency==null && other.getOperationCurrency()==null) || 
             (this.operationCurrency!=null &&
              this.operationCurrency.equals(other.getOperationCurrency()))) &&
            ((this.agencyGroup==null && other.getAgencyGroup()==null) || 
             (this.agencyGroup!=null &&
              this.agencyGroup.equals(other.getAgencyGroup()))) &&
            this.type == other.getType();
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
        _hashCode += getCode();
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getEmail() != null) {
            _hashCode += getEmail().hashCode();
        }
        if (getPhoneNumber() != null) {
            _hashCode += getPhoneNumber().hashCode();
        }
        if (getOperationCurrency() != null) {
            _hashCode += getOperationCurrency().hashCode();
        }
        if (getAgencyGroup() != null) {
            _hashCode += getAgencyGroup().hashCode();
        }
        _hashCode += getType();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_AgencyStaticData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyStaticData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("code");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Code"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("email");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Email"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("phoneNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PhoneNumber"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operationCurrency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OperationCurrency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agencyGroup");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgencyGroup"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AgencyGroup"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("type");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Type"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
