/**
 * JP_ServiceContract.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceContract  extends es.juniper.www.webservice._2007.JP_Contract  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Supplier supplier;

    private int provCode;  // attribute

    private int code;  // attribute

    private boolean allowZeroCost;  // attribute

    private es.juniper.www.webservice._2007.JP_ServiceContractApplicationType applicationType;  // attribute

    public JP_ServiceContract() {
    }

    public JP_ServiceContract(
           java.lang.String type,
           int provCode,
           int code,
           boolean allowZeroCost,
           es.juniper.www.webservice._2007.JP_ServiceContractApplicationType applicationType,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Supplier supplier) {
        super(
            type);
        this.provCode = provCode;
        this.code = code;
        this.allowZeroCost = allowZeroCost;
        this.applicationType = applicationType;
        this.name = name;
        this.supplier = supplier;
    }


    /**
     * Gets the name value for this JP_ServiceContract.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_ServiceContract.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the supplier value for this JP_ServiceContract.
     * 
     * @return supplier
     */
    public es.juniper.www.webservice._2007.JP_Supplier getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_ServiceContract.
     * 
     * @param supplier
     */
    public void setSupplier(es.juniper.www.webservice._2007.JP_Supplier supplier) {
        this.supplier = supplier;
    }


    /**
     * Gets the provCode value for this JP_ServiceContract.
     * 
     * @return provCode
     */
    public int getProvCode() {
        return provCode;
    }


    /**
     * Sets the provCode value for this JP_ServiceContract.
     * 
     * @param provCode
     */
    public void setProvCode(int provCode) {
        this.provCode = provCode;
    }


    /**
     * Gets the code value for this JP_ServiceContract.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ServiceContract.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }


    /**
     * Gets the allowZeroCost value for this JP_ServiceContract.
     * 
     * @return allowZeroCost
     */
    public boolean isAllowZeroCost() {
        return allowZeroCost;
    }


    /**
     * Sets the allowZeroCost value for this JP_ServiceContract.
     * 
     * @param allowZeroCost
     */
    public void setAllowZeroCost(boolean allowZeroCost) {
        this.allowZeroCost = allowZeroCost;
    }


    /**
     * Gets the applicationType value for this JP_ServiceContract.
     * 
     * @return applicationType
     */
    public es.juniper.www.webservice._2007.JP_ServiceContractApplicationType getApplicationType() {
        return applicationType;
    }


    /**
     * Sets the applicationType value for this JP_ServiceContract.
     * 
     * @param applicationType
     */
    public void setApplicationType(es.juniper.www.webservice._2007.JP_ServiceContractApplicationType applicationType) {
        this.applicationType = applicationType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceContract)) return false;
        JP_ServiceContract other = (JP_ServiceContract) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier()))) &&
            this.provCode == other.getProvCode() &&
            this.code == other.getCode() &&
            this.allowZeroCost == other.isAllowZeroCost() &&
            ((this.applicationType==null && other.getApplicationType()==null) || 
             (this.applicationType!=null &&
              this.applicationType.equals(other.getApplicationType())));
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        _hashCode += getProvCode();
        _hashCode += getCode();
        _hashCode += (isAllowZeroCost() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getApplicationType() != null) {
            _hashCode += getApplicationType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceContract.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContract"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("provCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProvCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("allowZeroCost");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AllowZeroCost"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applicationType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplicationType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_ServiceContract>ApplicationType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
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
