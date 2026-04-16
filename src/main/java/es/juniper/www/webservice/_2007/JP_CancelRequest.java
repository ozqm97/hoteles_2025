/**
 * JP_CancelRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CancelRequest  implements java.io.Serializable {
    private java.lang.String reservationLocator;  // attribute

    private Integer itemId;  // attribute

    private boolean onlyCancellationFees;  // attribute

    public JP_CancelRequest() {
    }

    public JP_CancelRequest(
           java.lang.String reservationLocator,
           int itemId,
           boolean onlyCancellationFees) {
           this.reservationLocator = reservationLocator;
           this.itemId = itemId;
           this.onlyCancellationFees = onlyCancellationFees;
    }


    /**
     * Gets the reservationLocator value for this JP_CancelRequest.
     * 
     * @return reservationLocator
     */
    public java.lang.String getReservationLocator() {
        return reservationLocator;
    }


    /**
     * Sets the reservationLocator value for this JP_CancelRequest.
     * 
     * @param reservationLocator
     */
    public void setReservationLocator(java.lang.String reservationLocator) {
        this.reservationLocator = reservationLocator;
    }


    /**
     * Gets the itemId value for this JP_CancelRequest.
     * 
     * @return itemId
     */
    public Integer getItemId() {
        return itemId;
    }


    /**
     * Sets the itemId value for this JP_CancelRequest.
     * 
     * @param itemId
     */
    public void setItemId(Integer itemId) {
        this.itemId = itemId;
    }


    /**
     * Gets the onlyCancellationFees value for this JP_CancelRequest.
     * 
     * @return onlyCancellationFees
     */
    public boolean isOnlyCancellationFees() {
        return onlyCancellationFees;
    }


    /**
     * Sets the onlyCancellationFees value for this JP_CancelRequest.
     * 
     * @param onlyCancellationFees
     */
    public void setOnlyCancellationFees(boolean onlyCancellationFees) {
        this.onlyCancellationFees = onlyCancellationFees;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CancelRequest)) return false;
        JP_CancelRequest other = (JP_CancelRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.reservationLocator==null && other.getReservationLocator()==null) || 
             (this.reservationLocator!=null &&
              this.reservationLocator.equals(other.getReservationLocator()))) &&
            this.itemId == other.getItemId() &&
            this.onlyCancellationFees == other.isOnlyCancellationFees();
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
        if (getReservationLocator() != null) {
            _hashCode += getReservationLocator().hashCode();
        }
        _hashCode += getItemId();
        _hashCode += (isOnlyCancellationFees() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CancelRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancelRequest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("reservationLocator");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ReservationLocator"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("itemId");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ItemId"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("onlyCancellationFees");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OnlyCancellationFees"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
