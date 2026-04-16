/**
 * TaxList.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class TaxList  extends org.tempuri.Tax  implements java.io.Serializable {
    private org.tempuri.Tax[] taxDetail;

    public TaxList() {
    }

    public TaxList(
           int id,
           java.lang.String name,
           java.lang.String description,
           float amount,
           float percent,
           org.tempuri.Tax[] taxDetail) {
        super(
            id,
            name,
            description,
            amount,
            percent);
        this.taxDetail = taxDetail;
    }


    /**
     * Gets the taxDetail value for this TaxList.
     * 
     * @return taxDetail
     */
    public org.tempuri.Tax[] getTaxDetail() {
        return taxDetail;
    }


    /**
     * Sets the taxDetail value for this TaxList.
     * 
     * @param taxDetail
     */
    public void setTaxDetail(org.tempuri.Tax[] taxDetail) {
        this.taxDetail = taxDetail;
    }

    public org.tempuri.Tax getTaxDetail(int i) {
        return this.taxDetail[i];
    }

    public void setTaxDetail(int i, org.tempuri.Tax _value) {
        this.taxDetail[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof TaxList)) return false;
        TaxList other = (TaxList) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.taxDetail==null && other.getTaxDetail()==null) || 
             (this.taxDetail!=null &&
              java.util.Arrays.equals(this.taxDetail, other.getTaxDetail())));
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
        if (getTaxDetail() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTaxDetail());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTaxDetail(), i);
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
        new org.apache.axis.description.TypeDesc(TaxList.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "TaxList"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TaxDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tax"));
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
