/**
 * CarZone.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class CarZone  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private org.tempuri.CarOperator[] operator;

    public CarZone() {
    }

    public CarZone(
           int id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.CarOperator[] operator) {
        super(
            id,
            name,
            description);
        this.operator = operator;
    }


    /**
     * Gets the operator value for this CarZone.
     * 
     * @return operator
     */
    public org.tempuri.CarOperator[] getOperator() {
        return operator;
    }


    /**
     * Sets the operator value for this CarZone.
     * 
     * @param operator
     */
    public void setOperator(org.tempuri.CarOperator[] operator) {
        this.operator = operator;
    }

    public org.tempuri.CarOperator getOperator(int i) {
        return this.operator[i];
    }

    public void setOperator(int i, org.tempuri.CarOperator _value) {
        this.operator[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof CarZone)) return false;
        CarZone other = (CarZone) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.operator==null && other.getOperator()==null) || 
             (this.operator!=null &&
              java.util.Arrays.equals(this.operator, other.getOperator())));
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
        if (getOperator() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOperator());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOperator(), i);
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
        new org.apache.axis.description.TypeDesc(CarZone.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarZone"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operator");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Operator"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CarOperator"));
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
