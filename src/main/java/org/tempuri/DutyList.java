/**
 * DutyList.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class DutyList  extends org.tempuri.Tax  implements java.io.Serializable {
    private org.tempuri.Duty[] dutyDetail;

    public DutyList() {
    }

    public DutyList(
           int id,
           java.lang.String name,
           java.lang.String description,
           float amount,
           float percent,
           org.tempuri.Duty[] dutyDetail) {
        super(
            id,
            name,
            description,
            amount,
            percent);
        this.dutyDetail = dutyDetail;
    }


    /**
     * Gets the dutyDetail value for this DutyList.
     * 
     * @return dutyDetail
     */
    public org.tempuri.Duty[] getDutyDetail() {
        return dutyDetail;
    }


    /**
     * Sets the dutyDetail value for this DutyList.
     * 
     * @param dutyDetail
     */
    public void setDutyDetail(org.tempuri.Duty[] dutyDetail) {
        this.dutyDetail = dutyDetail;
    }

    public org.tempuri.Duty getDutyDetail(int i) {
        return this.dutyDetail[i];
    }

    public void setDutyDetail(int i, org.tempuri.Duty _value) {
        this.dutyDetail[i] = _value;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof DutyList)) return false;
        DutyList other = (DutyList) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.dutyDetail==null && other.getDutyDetail()==null) || 
             (this.dutyDetail!=null &&
              java.util.Arrays.equals(this.dutyDetail, other.getDutyDetail())));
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
        if (getDutyDetail() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDutyDetail());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDutyDetail(), i);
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
        new org.apache.axis.description.TypeDesc(DutyList.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DutyList"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dutyDetail");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DutyDetail"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Duty"));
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
