/**
 * EffectivesStatus.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class EffectivesStatus  implements java.io.Serializable {
    private org.tempuri.BaseEffectiveStatus[] effectives;

    private org.tempuri.Error error;

    public EffectivesStatus() {
    }

    public EffectivesStatus(
           org.tempuri.BaseEffectiveStatus[] effectives,
           org.tempuri.Error error) {
           this.effectives = effectives;
           this.error = error;
    }


    /**
     * Gets the effectives value for this EffectivesStatus.
     * 
     * @return effectives
     */
    public org.tempuri.BaseEffectiveStatus[] getEffectives() {
        return effectives;
    }


    /**
     * Sets the effectives value for this EffectivesStatus.
     * 
     * @param effectives
     */
    public void setEffectives(org.tempuri.BaseEffectiveStatus[] effectives) {
        this.effectives = effectives;
    }


    /**
     * Gets the error value for this EffectivesStatus.
     * 
     * @return error
     */
    public org.tempuri.Error getError() {
        return error;
    }


    /**
     * Sets the error value for this EffectivesStatus.
     * 
     * @param error
     */
    public void setError(org.tempuri.Error error) {
        this.error = error;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof EffectivesStatus)) return false;
        EffectivesStatus other = (EffectivesStatus) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.effectives==null && other.getEffectives()==null) || 
             (this.effectives!=null &&
              java.util.Arrays.equals(this.effectives, other.getEffectives()))) &&
            ((this.error==null && other.getError()==null) || 
             (this.error!=null &&
              this.error.equals(other.getError())));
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
        if (getEffectives() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEffectives());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEffectives(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getError() != null) {
            _hashCode += getError().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(EffectivesStatus.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "EffectivesStatus"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("effectives");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Effectives"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseEffectiveStatus"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Effective"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("error");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Error"));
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
