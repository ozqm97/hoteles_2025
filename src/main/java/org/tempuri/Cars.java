/**
 * Cars.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Cars  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.Car[] car;

    public Cars() {
    }

    public Cars(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Car[] car) {
        super(
            id,
            name,
            description);
        this.car = car;
    }


    /**
     * Gets the car value for this Cars.
     * 
     * @return car
     */
    public org.tempuri.Car[] getCar() {
        return car;
    }


    /**
     * Sets the car value for this Cars.
     * 
     * @param car
     */
    public void setCar(org.tempuri.Car[] car) {
        this.car = car;
    }

    public org.tempuri.Car getCar(int i) {
        return this.car[i];
    }

    public void setCar(int i, org.tempuri.Car _value) {
        this.car[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Cars)) return false;
        Cars other = (Cars) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.car==null && other.getCar()==null) || 
             (this.car!=null &&
              java.util.Arrays.equals(this.car, other.getCar())));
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
        if (getCar() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCar());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCar(), i);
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
        new org.apache.axis.description.TypeDesc(Cars.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Cars"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("car");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Car"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Car"));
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
