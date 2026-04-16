/**
 * JP_RentacarContract.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarContract  implements java.io.Serializable {
    private java.lang.String code;  // attribute

    private java.lang.String discountCode;  // attribute

    private java.lang.String IATA;  // attribute

    private java.lang.String subSupplier;  // attribute

    public JP_RentacarContract() {
    }

    public JP_RentacarContract(
           java.lang.String code,
           java.lang.String discountCode,
           java.lang.String IATA,
           java.lang.String subSupplier) {
           this.code = code;
           this.discountCode = discountCode;
           this.IATA = IATA;
           this.subSupplier = subSupplier;
    }


    /**
     * Gets the code value for this JP_RentacarContract.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_RentacarContract.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the discountCode value for this JP_RentacarContract.
     * 
     * @return discountCode
     */
    public java.lang.String getDiscountCode() {
        return discountCode;
    }


    /**
     * Sets the discountCode value for this JP_RentacarContract.
     * 
     * @param discountCode
     */
    public void setDiscountCode(java.lang.String discountCode) {
        this.discountCode = discountCode;
    }


    /**
     * Gets the IATA value for this JP_RentacarContract.
     * 
     * @return IATA
     */
    public java.lang.String getIATA() {
        return IATA;
    }


    /**
     * Sets the IATA value for this JP_RentacarContract.
     * 
     * @param IATA
     */
    public void setIATA(java.lang.String IATA) {
        this.IATA = IATA;
    }


    /**
     * Gets the subSupplier value for this JP_RentacarContract.
     * 
     * @return subSupplier
     */
    public java.lang.String getSubSupplier() {
        return subSupplier;
    }


    /**
     * Sets the subSupplier value for this JP_RentacarContract.
     * 
     * @param subSupplier
     */
    public void setSubSupplier(java.lang.String subSupplier) {
        this.subSupplier = subSupplier;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarContract)) return false;
        JP_RentacarContract other = (JP_RentacarContract) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.discountCode==null && other.getDiscountCode()==null) || 
             (this.discountCode!=null &&
              this.discountCode.equals(other.getDiscountCode()))) &&
            ((this.IATA==null && other.getIATA()==null) || 
             (this.IATA!=null &&
              this.IATA.equals(other.getIATA()))) &&
            ((this.subSupplier==null && other.getSubSupplier()==null) || 
             (this.subSupplier!=null &&
              this.subSupplier.equals(other.getSubSupplier())));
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
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getDiscountCode() != null) {
            _hashCode += getDiscountCode().hashCode();
        }
        if (getIATA() != null) {
            _hashCode += getIATA().hashCode();
        }
        if (getSubSupplier() != null) {
            _hashCode += getSubSupplier().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarContract.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarContract"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("discountCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DiscountCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("IATA");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IATA"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("subSupplier");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SubSupplier"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
