/**
 * JPSOAP_HotelAvailRelease.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelAvailRelease  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes;

    private es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] dates;

    private int days;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_ReleaseTypes type;  // attribute

    private int value;  // attribute

    private boolean affectsBaseAllotment;  // attribute

    private boolean affectsSecurityAllotment;  // attribute

    private boolean affectsGuaranteedAllotment;  // attribute

    public JPSOAP_HotelAvailRelease() {
    }

    public JPSOAP_HotelAvailRelease(
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes,
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] dates,
           int days,
           es.juniper.www.webservice._2007.JPSOAP_ReleaseTypes type,
           int value,
           boolean affectsBaseAllotment,
           boolean affectsSecurityAllotment,
           boolean affectsGuaranteedAllotment) {
           this.roomTypes = roomTypes;
           this.dates = dates;
           this.days = days;
           this.type = type;
           this.value = value;
           this.affectsBaseAllotment = affectsBaseAllotment;
           this.affectsSecurityAllotment = affectsSecurityAllotment;
           this.affectsGuaranteedAllotment = affectsGuaranteedAllotment;
    }


    /**
     * Gets the roomTypes value for this JPSOAP_HotelAvailRelease.
     * 
     * @return roomTypes
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getRoomTypes() {
        return roomTypes;
    }


    /**
     * Sets the roomTypes value for this JPSOAP_HotelAvailRelease.
     * 
     * @param roomTypes
     */
    public void setRoomTypes(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes) {
        this.roomTypes = roomTypes;
    }


    /**
     * Gets the dates value for this JPSOAP_HotelAvailRelease.
     * 
     * @return dates
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] getDates() {
        return dates;
    }


    /**
     * Sets the dates value for this JPSOAP_HotelAvailRelease.
     * 
     * @param dates
     */
    public void setDates(es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] dates) {
        this.dates = dates;
    }


    /**
     * Gets the days value for this JPSOAP_HotelAvailRelease.
     * 
     * @return days
     */
    public int getDays() {
        return days;
    }


    /**
     * Sets the days value for this JPSOAP_HotelAvailRelease.
     * 
     * @param days
     */
    public void setDays(int days) {
        this.days = days;
    }


    /**
     * Gets the type value for this JPSOAP_HotelAvailRelease.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JPSOAP_ReleaseTypes getType() {
        return type;
    }


    /**
     * Sets the type value for this JPSOAP_HotelAvailRelease.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JPSOAP_ReleaseTypes type) {
        this.type = type;
    }


    /**
     * Gets the value value for this JPSOAP_HotelAvailRelease.
     * 
     * @return value
     */
    public int getValue() {
        return value;
    }


    /**
     * Sets the value value for this JPSOAP_HotelAvailRelease.
     * 
     * @param value
     */
    public void setValue(int value) {
        this.value = value;
    }


    /**
     * Gets the affectsBaseAllotment value for this JPSOAP_HotelAvailRelease.
     * 
     * @return affectsBaseAllotment
     */
    public boolean isAffectsBaseAllotment() {
        return affectsBaseAllotment;
    }


    /**
     * Sets the affectsBaseAllotment value for this JPSOAP_HotelAvailRelease.
     * 
     * @param affectsBaseAllotment
     */
    public void setAffectsBaseAllotment(boolean affectsBaseAllotment) {
        this.affectsBaseAllotment = affectsBaseAllotment;
    }


    /**
     * Gets the affectsSecurityAllotment value for this JPSOAP_HotelAvailRelease.
     * 
     * @return affectsSecurityAllotment
     */
    public boolean isAffectsSecurityAllotment() {
        return affectsSecurityAllotment;
    }


    /**
     * Sets the affectsSecurityAllotment value for this JPSOAP_HotelAvailRelease.
     * 
     * @param affectsSecurityAllotment
     */
    public void setAffectsSecurityAllotment(boolean affectsSecurityAllotment) {
        this.affectsSecurityAllotment = affectsSecurityAllotment;
    }


    /**
     * Gets the affectsGuaranteedAllotment value for this JPSOAP_HotelAvailRelease.
     * 
     * @return affectsGuaranteedAllotment
     */
    public boolean isAffectsGuaranteedAllotment() {
        return affectsGuaranteedAllotment;
    }


    /**
     * Sets the affectsGuaranteedAllotment value for this JPSOAP_HotelAvailRelease.
     * 
     * @param affectsGuaranteedAllotment
     */
    public void setAffectsGuaranteedAllotment(boolean affectsGuaranteedAllotment) {
        this.affectsGuaranteedAllotment = affectsGuaranteedAllotment;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelAvailRelease)) return false;
        JPSOAP_HotelAvailRelease other = (JPSOAP_HotelAvailRelease) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.roomTypes==null && other.getRoomTypes()==null) || 
             (this.roomTypes!=null &&
              java.util.Arrays.equals(this.roomTypes, other.getRoomTypes()))) &&
            ((this.dates==null && other.getDates()==null) || 
             (this.dates!=null &&
              java.util.Arrays.equals(this.dates, other.getDates()))) &&
            this.days == other.getDays() &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            this.value == other.getValue() &&
            this.affectsBaseAllotment == other.isAffectsBaseAllotment() &&
            this.affectsSecurityAllotment == other.isAffectsSecurityAllotment() &&
            this.affectsGuaranteedAllotment == other.isAffectsGuaranteedAllotment();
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
        if (getRoomTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRoomTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRoomTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getDays();
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        _hashCode += getValue();
        _hashCode += (isAffectsBaseAllotment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isAffectsSecurityAllotment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isAffectsGuaranteedAllotment() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelAvailRelease.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailRelease"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("days");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Days"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ReleaseTypes"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("value");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Value"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("affectsBaseAllotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AffectsBaseAllotment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("affectsSecurityAllotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AffectsSecurityAllotment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("affectsGuaranteedAllotment");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AffectsGuaranteedAllotment"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Dates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date"));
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
