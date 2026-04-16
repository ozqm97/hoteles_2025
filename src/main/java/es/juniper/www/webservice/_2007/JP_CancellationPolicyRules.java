/**
 * JP_CancellationPolicyRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CancellationPolicyRules  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FirstDayCostCancellation firstDayCostCancellation;

    private java.lang.String description;

    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Rule[] policyRules;

    private java.lang.String currencyCode;  // attribute

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRulesType type;  // attribute

    public JP_CancellationPolicyRules() {
    }

    public JP_CancellationPolicyRules(
           es.juniper.www.webservice._2007.JP_FirstDayCostCancellation firstDayCostCancellation,
           java.lang.String description,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Rule[] policyRules,
           java.lang.String currencyCode,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRulesType type) {
           this.firstDayCostCancellation = firstDayCostCancellation;
           this.description = description;
           this.name = name;
           this.policyRules = policyRules;
           this.currencyCode = currencyCode;
           this.type = type;
    }


    /**
     * Gets the firstDayCostCancellation value for this JP_CancellationPolicyRules.
     * 
     * @return firstDayCostCancellation
     */
    public es.juniper.www.webservice._2007.JP_FirstDayCostCancellation getFirstDayCostCancellation() {
        return firstDayCostCancellation;
    }


    /**
     * Sets the firstDayCostCancellation value for this JP_CancellationPolicyRules.
     * 
     * @param firstDayCostCancellation
     */
    public void setFirstDayCostCancellation(es.juniper.www.webservice._2007.JP_FirstDayCostCancellation firstDayCostCancellation) {
        this.firstDayCostCancellation = firstDayCostCancellation;
    }


    /**
     * Gets the description value for this JP_CancellationPolicyRules.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_CancellationPolicyRules.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the name value for this JP_CancellationPolicyRules.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CancellationPolicyRules.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the policyRules value for this JP_CancellationPolicyRules.
     * 
     * @return policyRules
     */
    public es.juniper.www.webservice._2007.JP_Rule[] getPolicyRules() {
        return policyRules;
    }


    /**
     * Sets the policyRules value for this JP_CancellationPolicyRules.
     * 
     * @param policyRules
     */
    public void setPolicyRules(es.juniper.www.webservice._2007.JP_Rule[] policyRules) {
        this.policyRules = policyRules;
    }


    /**
     * Gets the currencyCode value for this JP_CancellationPolicyRules.
     * 
     * @return currencyCode
     */
    public java.lang.String getCurrencyCode() {
        return currencyCode;
    }


    /**
     * Sets the currencyCode value for this JP_CancellationPolicyRules.
     * 
     * @param currencyCode
     */
    public void setCurrencyCode(java.lang.String currencyCode) {
        this.currencyCode = currencyCode;
    }


    /**
     * Gets the type value for this JP_CancellationPolicyRules.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRulesType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_CancellationPolicyRules.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_CancellationPolicyRulesType type) {
        this.type = type;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CancellationPolicyRules)) return false;
        JP_CancellationPolicyRules other = (JP_CancellationPolicyRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.firstDayCostCancellation==null && other.getFirstDayCostCancellation()==null) || 
             (this.firstDayCostCancellation!=null &&
              this.firstDayCostCancellation.equals(other.getFirstDayCostCancellation()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.policyRules==null && other.getPolicyRules()==null) || 
             (this.policyRules!=null &&
              java.util.Arrays.equals(this.policyRules, other.getPolicyRules()))) &&
            ((this.currencyCode==null && other.getCurrencyCode()==null) || 
             (this.currencyCode!=null &&
              this.currencyCode.equals(other.getCurrencyCode()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType())));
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
        if (getFirstDayCostCancellation() != null) {
            _hashCode += getFirstDayCostCancellation().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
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
        if (getCurrencyCode() != null) {
            _hashCode += getCurrencyCode().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CancellationPolicyRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currencyCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CurrencyCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_CancellationPolicyRules>Type"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("firstDayCostCancellation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FirstDayCostCancellation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FirstDayCostCancellation"));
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
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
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
