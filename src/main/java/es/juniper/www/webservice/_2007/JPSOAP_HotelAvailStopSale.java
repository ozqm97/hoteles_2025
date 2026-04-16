/**
 * JPSOAP_HotelAvailStopSale.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelAvailStopSale  implements java.io.Serializable {
    private int roomTypeCode;  // attribute

    private java.util.Date from;  // attribute

    private java.util.Date to;  // attribute

    private boolean onRequest;  // attribute

    private boolean applyToCheckInDate;  // attribute

    private java.util.Date lastUpdated;  // attribute

    public JPSOAP_HotelAvailStopSale() {
    }

    public JPSOAP_HotelAvailStopSale(
           int roomTypeCode,
           java.util.Date from,
           java.util.Date to,
           boolean onRequest,
           boolean applyToCheckInDate,
           java.util.Date lastUpdated) {
           this.roomTypeCode = roomTypeCode;
           this.from = from;
           this.to = to;
           this.onRequest = onRequest;
           this.applyToCheckInDate = applyToCheckInDate;
           this.lastUpdated = lastUpdated;
    }


    /**
     * Gets the roomTypeCode value for this JPSOAP_HotelAvailStopSale.
     * 
     * @return roomTypeCode
     */
    public int getRoomTypeCode() {
        return roomTypeCode;
    }


    /**
     * Sets the roomTypeCode value for this JPSOAP_HotelAvailStopSale.
     * 
     * @param roomTypeCode
     */
    public void setRoomTypeCode(int roomTypeCode) {
        this.roomTypeCode = roomTypeCode;
    }


    /**
     * Gets the from value for this JPSOAP_HotelAvailStopSale.
     * 
     * @return from
     */
    public java.util.Date getFrom() {
        return from;
    }


    /**
     * Sets the from value for this JPSOAP_HotelAvailStopSale.
     * 
     * @param from
     */
    public void setFrom(java.util.Date from) {
        this.from = from;
    }


    /**
     * Gets the to value for this JPSOAP_HotelAvailStopSale.
     * 
     * @return to
     */
    public java.util.Date getTo() {
        return to;
    }


    /**
     * Sets the to value for this JPSOAP_HotelAvailStopSale.
     * 
     * @param to
     */
    public void setTo(java.util.Date to) {
        this.to = to;
    }


    /**
     * Gets the onRequest value for this JPSOAP_HotelAvailStopSale.
     * 
     * @return onRequest
     */
    public boolean isOnRequest() {
        return onRequest;
    }


    /**
     * Sets the onRequest value for this JPSOAP_HotelAvailStopSale.
     * 
     * @param onRequest
     */
    public void setOnRequest(boolean onRequest) {
        this.onRequest = onRequest;
    }


    /**
     * Gets the applyToCheckInDate value for this JPSOAP_HotelAvailStopSale.
     * 
     * @return applyToCheckInDate
     */
    public boolean isApplyToCheckInDate() {
        return applyToCheckInDate;
    }


    /**
     * Sets the applyToCheckInDate value for this JPSOAP_HotelAvailStopSale.
     * 
     * @param applyToCheckInDate
     */
    public void setApplyToCheckInDate(boolean applyToCheckInDate) {
        this.applyToCheckInDate = applyToCheckInDate;
    }


    /**
     * Gets the lastUpdated value for this JPSOAP_HotelAvailStopSale.
     * 
     * @return lastUpdated
     */
    public java.util.Date getLastUpdated() {
        return lastUpdated;
    }


    /**
     * Sets the lastUpdated value for this JPSOAP_HotelAvailStopSale.
     * 
     * @param lastUpdated
     */
    public void setLastUpdated(java.util.Date lastUpdated) {
        this.lastUpdated = lastUpdated;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelAvailStopSale)) return false;
        JPSOAP_HotelAvailStopSale other = (JPSOAP_HotelAvailStopSale) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.roomTypeCode == other.getRoomTypeCode() &&
            ((this.from==null && other.getFrom()==null) || 
             (this.from!=null &&
              this.from.equals(other.getFrom()))) &&
            ((this.to==null && other.getTo()==null) || 
             (this.to!=null &&
              this.to.equals(other.getTo()))) &&
            this.onRequest == other.isOnRequest() &&
            this.applyToCheckInDate == other.isApplyToCheckInDate() &&
            ((this.lastUpdated==null && other.getLastUpdated()==null) || 
             (this.lastUpdated!=null &&
              this.lastUpdated.equals(other.getLastUpdated())));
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
        _hashCode += getRoomTypeCode();
        if (getFrom() != null) {
            _hashCode += getFrom().hashCode();
        }
        if (getTo() != null) {
            _hashCode += getTo().hashCode();
        }
        _hashCode += (isOnRequest() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isApplyToCheckInDate() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getLastUpdated() != null) {
            _hashCode += getLastUpdated().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelAvailStopSale.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelAvailStopSale"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomTypeCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomTypeCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("from");
        attrField.setXmlName(new javax.xml.namespace.QName("", "From"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("to");
        attrField.setXmlName(new javax.xml.namespace.QName("", "To"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("onRequest");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OnRequest"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("applyToCheckInDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ApplyToCheckInDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("lastUpdated");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LastUpdated"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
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
