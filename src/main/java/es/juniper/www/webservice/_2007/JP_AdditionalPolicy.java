/**
 * JP_AdditionalPolicy.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_AdditionalPolicy  implements java.io.Serializable {
    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_Rule[] policyRules;

    private es.juniper.www.webservice._2007.JP_AdditionalPolicyPolicyType policyType;  // attribute

    private boolean allowed;  // attribute

    private es.juniper.www.webservice._2007.JP_AdditionalPolicyPassengerType passengerType;  // attribute

    public JP_AdditionalPolicy() {
    }

    public JP_AdditionalPolicy(
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_Rule[] policyRules,
           es.juniper.www.webservice._2007.JP_AdditionalPolicyPolicyType policyType,
           boolean allowed,
           es.juniper.www.webservice._2007.JP_AdditionalPolicyPassengerType passengerType) {
           this.description = description;
           this.policyRules = policyRules;
           this.policyType = policyType;
           this.allowed = allowed;
           this.passengerType = passengerType;
    }


    /**
     * Gets the description value for this JP_AdditionalPolicy.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_AdditionalPolicy.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the policyRules value for this JP_AdditionalPolicy.
     * 
     * @return policyRules
     */
    public es.juniper.www.webservice._2007.JP_Rule[] getPolicyRules() {
        return policyRules;
    }


    /**
     * Sets the policyRules value for this JP_AdditionalPolicy.
     * 
     * @param policyRules
     */
    public void setPolicyRules(es.juniper.www.webservice._2007.JP_Rule[] policyRules) {
        this.policyRules = policyRules;
    }


    /**
     * Gets the policyType value for this JP_AdditionalPolicy.
     * 
     * @return policyType
     */
    public es.juniper.www.webservice._2007.JP_AdditionalPolicyPolicyType getPolicyType() {
        return policyType;
    }


    /**
     * Sets the policyType value for this JP_AdditionalPolicy.
     * 
     * @param policyType
     */
    public void setPolicyType(es.juniper.www.webservice._2007.JP_AdditionalPolicyPolicyType policyType) {
        this.policyType = policyType;
    }


    /**
     * Gets the allowed value for this JP_AdditionalPolicy.
     * 
     * @return allowed
     */
    public boolean isAllowed() {
        return allowed;
    }


    /**
     * Sets the allowed value for this JP_AdditionalPolicy.
     * 
     * @param allowed
     */
    public void setAllowed(boolean allowed) {
        this.allowed = allowed;
    }


    /**
     * Gets the passengerType value for this JP_AdditionalPolicy.
     * 
     * @return passengerType
     */
    public es.juniper.www.webservice._2007.JP_AdditionalPolicyPassengerType getPassengerType() {
        return passengerType;
    }


    /**
     * Sets the passengerType value for this JP_AdditionalPolicy.
     * 
     * @param passengerType
     */
    public void setPassengerType(es.juniper.www.webservice._2007.JP_AdditionalPolicyPassengerType passengerType) {
        this.passengerType = passengerType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_AdditionalPolicy)) return false;
        JP_AdditionalPolicy other = (JP_AdditionalPolicy) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.policyRules==null && other.getPolicyRules()==null) || 
             (this.policyRules!=null &&
              java.util.Arrays.equals(this.policyRules, other.getPolicyRules()))) &&
            ((this.policyType==null && other.getPolicyType()==null) || 
             (this.policyType!=null &&
              this.policyType.equals(other.getPolicyType()))) &&
            this.allowed == other.isAllowed() &&
            ((this.passengerType==null && other.getPassengerType()==null) || 
             (this.passengerType!=null &&
              this.passengerType.equals(other.getPassengerType())));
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
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getPolicyRules() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPolicyRules());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPolicyRules(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPolicyType() != null) {
            _hashCode += getPolicyType().hashCode();
        }
        _hashCode += (isAllowed() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getPassengerType() != null) {
            _hashCode += getPassengerType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_AdditionalPolicy.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalPolicy"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("policyType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PolicyType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_AdditionalPolicy>PolicyType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("allowed");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Allowed"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("passengerType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PassengerType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_AdditionalPolicy>PassengerType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("policyRules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PolicyRules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Rule"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rule"));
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
