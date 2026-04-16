/**
 * Promotion.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Promotion  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private java.lang.String code;

    private java.math.BigDecimal rate;

    private float saving;

    private java.lang.String addValue;

    private org.tempuri.IntervalDate bookingWindow;

    private org.tempuri.IntervalDate travelWindow;

    private java.lang.String promotionTypeId;

    public Promotion() {
    }

    public Promotion(
           int id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String code,
           java.math.BigDecimal rate,
           float saving,
           java.lang.String addValue,
           org.tempuri.IntervalDate bookingWindow,
           org.tempuri.IntervalDate travelWindow,
           java.lang.String promotionTypeId) {
        super(
            id,
            name,
            description);
        this.code = code;
        this.rate = rate;
        this.saving = saving;
        this.addValue = addValue;
        this.bookingWindow = bookingWindow;
        this.travelWindow = travelWindow;
        this.promotionTypeId = promotionTypeId;
    }


    /**
     * Gets the code value for this Promotion.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this Promotion.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the rate value for this Promotion.
     * 
     * @return rate
     */
    public java.math.BigDecimal getRate() {
        return rate;
    }


    /**
     * Sets the rate value for this Promotion.
     * 
     * @param rate
     */
    public void setRate(java.math.BigDecimal rate) {
        this.rate = rate;
    }


    /**
     * Gets the saving value for this Promotion.
     * 
     * @return saving
     */
    public float getSaving() {
        return saving;
    }


    /**
     * Sets the saving value for this Promotion.
     * 
     * @param saving
     */
    public void setSaving(float saving) {
        this.saving = saving;
    }


    /**
     * Gets the addValue value for this Promotion.
     * 
     * @return addValue
     */
    public java.lang.String getAddValue() {
        return addValue;
    }


    /**
     * Sets the addValue value for this Promotion.
     * 
     * @param addValue
     */
    public void setAddValue(java.lang.String addValue) {
        this.addValue = addValue;
    }


    /**
     * Gets the bookingWindow value for this Promotion.
     * 
     * @return bookingWindow
     */
    public org.tempuri.IntervalDate getBookingWindow() {
        return bookingWindow;
    }


    /**
     * Sets the bookingWindow value for this Promotion.
     * 
     * @param bookingWindow
     */
    public void setBookingWindow(org.tempuri.IntervalDate bookingWindow) {
        this.bookingWindow = bookingWindow;
    }


    /**
     * Gets the travelWindow value for this Promotion.
     * 
     * @return travelWindow
     */
    public org.tempuri.IntervalDate getTravelWindow() {
        return travelWindow;
    }


    /**
     * Sets the travelWindow value for this Promotion.
     * 
     * @param travelWindow
     */
    public void setTravelWindow(org.tempuri.IntervalDate travelWindow) {
        this.travelWindow = travelWindow;
    }


    /**
     * Gets the promotionTypeId value for this Promotion.
     * 
     * @return promotionTypeId
     */
    public java.lang.String getPromotionTypeId() {
        return promotionTypeId;
    }


    /**
     * Sets the promotionTypeId value for this Promotion.
     * 
     * @param promotionTypeId
     */
    public void setPromotionTypeId(java.lang.String promotionTypeId) {
        this.promotionTypeId = promotionTypeId;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Promotion)) return false;
        Promotion other = (Promotion) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.rate==null && other.getRate()==null) || 
             (this.rate!=null &&
              this.rate.equals(other.getRate()))) &&
            this.saving == other.getSaving() &&
            ((this.addValue==null && other.getAddValue()==null) || 
             (this.addValue!=null &&
              this.addValue.equals(other.getAddValue()))) &&
            ((this.bookingWindow==null && other.getBookingWindow()==null) || 
             (this.bookingWindow!=null &&
              this.bookingWindow.equals(other.getBookingWindow()))) &&
            ((this.travelWindow==null && other.getTravelWindow()==null) || 
             (this.travelWindow!=null &&
              this.travelWindow.equals(other.getTravelWindow()))) &&
            ((this.promotionTypeId==null && other.getPromotionTypeId()==null) || 
             (this.promotionTypeId!=null &&
              this.promotionTypeId.equals(other.getPromotionTypeId())));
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
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getRate() != null) {
            _hashCode += getRate().hashCode();
        }
        _hashCode += new Float(getSaving()).hashCode();
        if (getAddValue() != null) {
            _hashCode += getAddValue().hashCode();
        }
        if (getBookingWindow() != null) {
            _hashCode += getBookingWindow().hashCode();
        }
        if (getTravelWindow() != null) {
            _hashCode += getTravelWindow().hashCode();
        }
        if (getPromotionTypeId() != null) {
            _hashCode += getPromotionTypeId().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Promotion.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Promotion"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("code");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Code"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Rate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "decimal"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("saving");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Saving"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addValue");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AddValue"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingWindow");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BookingWindow"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "IntervalDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("travelWindow");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TravelWindow"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "IntervalDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promotionTypeId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PromotionTypeId"));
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
