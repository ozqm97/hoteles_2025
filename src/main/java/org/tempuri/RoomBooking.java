/**
 * RoomBooking.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class RoomBooking  implements java.io.Serializable {
    private java.lang.String id;

    private java.lang.String mealPlanId;

    private java.lang.String paxId;

    private org.tempuri.CancellationPolicy cancellationPolicy;

    public RoomBooking() {
    }

    public RoomBooking(
           java.lang.String id,
           java.lang.String mealPlanId,
           java.lang.String paxId,
           org.tempuri.CancellationPolicy cancellationPolicy) {
           this.id = id;
           this.mealPlanId = mealPlanId;
           this.paxId = paxId;
           this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the id value for this RoomBooking.
     * 
     * @return id
     */
    public java.lang.String getId() {
        return id;
    }


    /**
     * Sets the id value for this RoomBooking.
     * 
     * @param id
     */
    public void setId(java.lang.String id) {
        this.id = id;
    }


    /**
     * Gets the mealPlanId value for this RoomBooking.
     * 
     * @return mealPlanId
     */
    public java.lang.String getMealPlanId() {
        return mealPlanId;
    }


    /**
     * Sets the mealPlanId value for this RoomBooking.
     * 
     * @param mealPlanId
     */
    public void setMealPlanId(java.lang.String mealPlanId) {
        this.mealPlanId = mealPlanId;
    }


    /**
     * Gets the paxId value for this RoomBooking.
     * 
     * @return paxId
     */
    public java.lang.String getPaxId() {
        return paxId;
    }


    /**
     * Sets the paxId value for this RoomBooking.
     * 
     * @param paxId
     */
    public void setPaxId(java.lang.String paxId) {
        this.paxId = paxId;
    }


    /**
     * Gets the cancellationPolicy value for this RoomBooking.
     * 
     * @return cancellationPolicy
     */
    public org.tempuri.CancellationPolicy getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this RoomBooking.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(org.tempuri.CancellationPolicy cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RoomBooking)) return false;
        RoomBooking other = (RoomBooking) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.id==null && other.getId()==null) || 
             (this.id!=null &&
              this.id.equals(other.getId()))) &&
            ((this.mealPlanId==null && other.getMealPlanId()==null) || 
             (this.mealPlanId!=null &&
              this.mealPlanId.equals(other.getMealPlanId()))) &&
            ((this.paxId==null && other.getPaxId()==null) || 
             (this.paxId!=null &&
              this.paxId.equals(other.getPaxId()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy())));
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
        if (getId() != null) {
            _hashCode += getId().hashCode();
        }
        if (getMealPlanId() != null) {
            _hashCode += getMealPlanId().hashCode();
        }
        if (getPaxId() != null) {
            _hashCode += getPaxId().hashCode();
        }
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RoomBooking.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RoomBooking"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mealPlanId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlanId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("paxId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PaxId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "CancellationPolicy"));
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
