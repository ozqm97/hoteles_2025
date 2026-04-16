/**
 * ServiceT.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ServiceT  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private int minimumPax;

    private java.lang.String schedules;

    private boolean transport;

    private org.tempuri.Admission[] admissions;

    public ServiceT() {
    }

    public ServiceT(
           int id,
           java.lang.String name,
           java.lang.String description,
           int minimumPax,
           java.lang.String schedules,
           boolean transport,
           org.tempuri.Admission[] admissions) {
        super(
            id,
            name,
            description);
        this.minimumPax = minimumPax;
        this.schedules = schedules;
        this.transport = transport;
        this.admissions = admissions;
    }


    /**
     * Gets the minimumPax value for this ServiceT.
     * 
     * @return minimumPax
     */
    public int getMinimumPax() {
        return minimumPax;
    }


    /**
     * Sets the minimumPax value for this ServiceT.
     * 
     * @param minimumPax
     */
    public void setMinimumPax(int minimumPax) {
        this.minimumPax = minimumPax;
    }


    /**
     * Gets the schedules value for this ServiceT.
     * 
     * @return schedules
     */
    public java.lang.String getSchedules() {
        return schedules;
    }


    /**
     * Sets the schedules value for this ServiceT.
     * 
     * @param schedules
     */
    public void setSchedules(java.lang.String schedules) {
        this.schedules = schedules;
    }


    /**
     * Gets the transport value for this ServiceT.
     * 
     * @return transport
     */
    public boolean isTransport() {
        return transport;
    }


    /**
     * Sets the transport value for this ServiceT.
     * 
     * @param transport
     */
    public void setTransport(boolean transport) {
        this.transport = transport;
    }


    /**
     * Gets the admissions value for this ServiceT.
     * 
     * @return admissions
     */
    public org.tempuri.Admission[] getAdmissions() {
        return admissions;
    }


    /**
     * Sets the admissions value for this ServiceT.
     * 
     * @param admissions
     */
    public void setAdmissions(org.tempuri.Admission[] admissions) {
        this.admissions = admissions;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ServiceT)) return false;
        ServiceT other = (ServiceT) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.minimumPax == other.getMinimumPax() &&
            ((this.schedules==null && other.getSchedules()==null) || 
             (this.schedules!=null &&
              this.schedules.equals(other.getSchedules()))) &&
            this.transport == other.isTransport() &&
            ((this.admissions==null && other.getAdmissions()==null) || 
             (this.admissions!=null &&
              java.util.Arrays.equals(this.admissions, other.getAdmissions())));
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
        _hashCode += getMinimumPax();
        if (getSchedules() != null) {
            _hashCode += getSchedules().hashCode();
        }
        _hashCode += (isTransport() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getAdmissions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdmissions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdmissions(), i);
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
        new org.apache.axis.description.TypeDesc(ServiceT.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceT"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minimumPax");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinimumPax"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("schedules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Schedules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transport");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Transport"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("admissions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Admissions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Admission"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Admission"));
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
