/**
 * CarOperator.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CarOperator  extends org.tempuri.Operator  implements java.io.Serializable {
    private org.tempuri.Branch[] branch;

    private java.lang.String currency;

    public CarOperator() {
    }

    public CarOperator(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Image image,
           java.lang.String path,
           org.tempuri.CancellationPolicy cancellationPolicy,
           org.tempuri.Branch[] branch,
           java.lang.String currency) {
        super(
            id,
            name,
            description,
            image,
            path,
            cancellationPolicy);
        this.branch = branch;
        this.currency = currency;
    }


    /**
     * Gets the branch value for this CarOperator.
     * 
     * @return branch
     */
    public org.tempuri.Branch[] getBranch() {
        return branch;
    }


    /**
     * Sets the branch value for this CarOperator.
     * 
     * @param branch
     */
    public void setBranch(org.tempuri.Branch[] branch) {
        this.branch = branch;
    }

    public org.tempuri.Branch getBranch(int i) {
        return this.branch[i];
    }

    public void setBranch(int i, org.tempuri.Branch _value) {
        this.branch[i] = _value;
    }


    /**
     * Gets the currency value for this CarOperator.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this CarOperator.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CarOperator)) return false;
        CarOperator other = (CarOperator) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.branch==null && other.getBranch()==null) || 
             (this.branch!=null &&
              java.util.Arrays.equals(this.branch, other.getBranch()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency())));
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
        if (getBranch() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBranch());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBranch(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(CarOperator.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarOperator"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("branch");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Branch"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Branch"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("currency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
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
