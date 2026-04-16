/**
 * JP_HotelResultModify.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelResultModify  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo;

    private es.juniper.www.webservice._2007.JP_HotelOptionModify[] hotelOptions;

    private java.lang.String code;  // attribute

    private java.lang.String JPCode;  // attribute

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private java.lang.String destinationZone;  // attribute

    private java.lang.String JPDCode;  // attribute

    public JP_HotelResultModify() {
    }

    public JP_HotelResultModify(
           es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo,
           es.juniper.www.webservice._2007.JP_HotelOptionModify[] hotelOptions,
           java.lang.String code,
           java.lang.String JPCode,
           java.util.Date start,
           java.util.Date end,
           java.lang.String destinationZone,
           java.lang.String JPDCode) {
           this.hotelInfo = hotelInfo;
           this.hotelOptions = hotelOptions;
           this.code = code;
           this.JPCode = JPCode;
           this.start = start;
           this.end = end;
           this.destinationZone = destinationZone;
           this.JPDCode = JPDCode;
    }


    /**
     * Gets the hotelInfo value for this JP_HotelResultModify.
     * 
     * @return hotelInfo
     */
    public es.juniper.www.webservice._2007.JP_HotelInfo getHotelInfo() {
        return hotelInfo;
    }


    /**
     * Sets the hotelInfo value for this JP_HotelResultModify.
     * 
     * @param hotelInfo
     */
    public void setHotelInfo(es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo) {
        this.hotelInfo = hotelInfo;
    }


    /**
     * Gets the hotelOptions value for this JP_HotelResultModify.
     * 
     * @return hotelOptions
     */
    public es.juniper.www.webservice._2007.JP_HotelOptionModify[] getHotelOptions() {
        return hotelOptions;
    }


    /**
     * Sets the hotelOptions value for this JP_HotelResultModify.
     * 
     * @param hotelOptions
     */
    public void setHotelOptions(es.juniper.www.webservice._2007.JP_HotelOptionModify[] hotelOptions) {
        this.hotelOptions = hotelOptions;
    }


    /**
     * Gets the code value for this JP_HotelResultModify.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_HotelResultModify.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the JPCode value for this JP_HotelResultModify.
     * 
     * @return JPCode
     */
    public java.lang.String getJPCode() {
        return JPCode;
    }


    /**
     * Sets the JPCode value for this JP_HotelResultModify.
     * 
     * @param JPCode
     */
    public void setJPCode(java.lang.String JPCode) {
        this.JPCode = JPCode;
    }


    /**
     * Gets the start value for this JP_HotelResultModify.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_HotelResultModify.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_HotelResultModify.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_HotelResultModify.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the destinationZone value for this JP_HotelResultModify.
     * 
     * @return destinationZone
     */
    public java.lang.String getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_HotelResultModify.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(java.lang.String destinationZone) {
        this.destinationZone = destinationZone;
    }


    /**
     * Gets the JPDCode value for this JP_HotelResultModify.
     * 
     * @return JPDCode
     */
    public java.lang.String getJPDCode() {
        return JPDCode;
    }


    /**
     * Sets the JPDCode value for this JP_HotelResultModify.
     * 
     * @param JPDCode
     */
    public void setJPDCode(java.lang.String JPDCode) {
        this.JPDCode = JPDCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelResultModify)) return false;
        JP_HotelResultModify other = (JP_HotelResultModify) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelInfo==null && other.getHotelInfo()==null) || 
             (this.hotelInfo!=null &&
              this.hotelInfo.equals(other.getHotelInfo()))) &&
            ((this.hotelOptions==null && other.getHotelOptions()==null) || 
             (this.hotelOptions!=null &&
              java.util.Arrays.equals(this.hotelOptions, other.getHotelOptions()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.JPCode==null && other.getJPCode()==null) || 
             (this.JPCode!=null &&
              this.JPCode.equals(other.getJPCode()))) &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            ((this.destinationZone==null && other.getDestinationZone()==null) || 
             (this.destinationZone!=null &&
              this.destinationZone.equals(other.getDestinationZone()))) &&
            ((this.JPDCode==null && other.getJPDCode()==null) || 
             (this.JPDCode!=null &&
              this.JPDCode.equals(other.getJPDCode())));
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
        if (getHotelInfo() != null) {
            _hashCode += getHotelInfo().hashCode();
        }
        if (getHotelOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getJPCode() != null) {
            _hashCode += getJPCode().hashCode();
        }
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        if (getDestinationZone() != null) {
            _hashCode += getDestinationZone().hashCode();
        }
        if (getJPDCode() != null) {
            _hashCode += getJPDCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelResultModify.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResultModify"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPDCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPDCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOptionModify"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOption"));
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
