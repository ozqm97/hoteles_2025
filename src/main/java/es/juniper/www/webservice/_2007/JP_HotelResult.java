/**
 * JP_HotelResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo;

    private es.juniper.www.webservice._2007.JP_HotelOption[] hotelOptions;

    private java.lang.String code;  // attribute

    private java.lang.String JPCode;  // attribute

    private java.lang.String originZone;  // attribute

    private java.lang.String JPDCode;  // attribute

    private java.lang.String resultType;  // attribute

    private java.lang.String subType;  // attribute

    private boolean bestDeal;  // attribute

    private java.lang.String destinationZone;  // attribute

    public JP_HotelResult() {
    }

    public JP_HotelResult(
           es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo,
           es.juniper.www.webservice._2007.JP_HotelOption[] hotelOptions,
           java.lang.String code,
           java.lang.String JPCode,
           java.lang.String originZone,
           java.lang.String JPDCode,
           java.lang.String resultType,
           java.lang.String subType,
           boolean bestDeal,
           java.lang.String destinationZone) {
           this.hotelInfo = hotelInfo;
           this.hotelOptions = hotelOptions;
           this.code = code;
           this.JPCode = JPCode;
           this.originZone = originZone;
           this.JPDCode = JPDCode;
           this.resultType = resultType;
           this.subType = subType;
           this.bestDeal = bestDeal;
           this.destinationZone = destinationZone;
    }


    /**
     * Gets the hotelInfo value for this JP_HotelResult.
     * 
     * @return hotelInfo
     */
    public es.juniper.www.webservice._2007.JP_HotelInfo getHotelInfo() {
        return hotelInfo;
    }


    /**
     * Sets the hotelInfo value for this JP_HotelResult.
     * 
     * @param hotelInfo
     */
    public void setHotelInfo(es.juniper.www.webservice._2007.JP_HotelInfo hotelInfo) {
        this.hotelInfo = hotelInfo;
    }


    /**
     * Gets the hotelOptions value for this JP_HotelResult.
     * 
     * @return hotelOptions
     */
    public es.juniper.www.webservice._2007.JP_HotelOption[] getHotelOptions() {
        return hotelOptions;
    }


    /**
     * Sets the hotelOptions value for this JP_HotelResult.
     * 
     * @param hotelOptions
     */
    public void setHotelOptions(es.juniper.www.webservice._2007.JP_HotelOption[] hotelOptions) {
        this.hotelOptions = hotelOptions;
    }


    /**
     * Gets the code value for this JP_HotelResult.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_HotelResult.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the JPCode value for this JP_HotelResult.
     * 
     * @return JPCode
     */
    public java.lang.String getJPCode() {
        return JPCode;
    }


    /**
     * Sets the JPCode value for this JP_HotelResult.
     * 
     * @param JPCode
     */
    public void setJPCode(java.lang.String JPCode) {
        this.JPCode = JPCode;
    }


    /**
     * Gets the originZone value for this JP_HotelResult.
     * 
     * @return originZone
     */
    public java.lang.String getOriginZone() {
        return originZone;
    }


    /**
     * Sets the originZone value for this JP_HotelResult.
     * 
     * @param originZone
     */
    public void setOriginZone(java.lang.String originZone) {
        this.originZone = originZone;
    }


    /**
     * Gets the JPDCode value for this JP_HotelResult.
     * 
     * @return JPDCode
     */
    public java.lang.String getJPDCode() {
        return JPDCode;
    }


    /**
     * Sets the JPDCode value for this JP_HotelResult.
     * 
     * @param JPDCode
     */
    public void setJPDCode(java.lang.String JPDCode) {
        this.JPDCode = JPDCode;
    }


    /**
     * Gets the resultType value for this JP_HotelResult.
     * 
     * @return resultType
     */
    public java.lang.String getResultType() {
        return resultType;
    }


    /**
     * Sets the resultType value for this JP_HotelResult.
     * 
     * @param resultType
     */
    public void setResultType(java.lang.String resultType) {
        this.resultType = resultType;
    }


    /**
     * Gets the subType value for this JP_HotelResult.
     * 
     * @return subType
     */
    public java.lang.String getSubType() {
        return subType;
    }


    /**
     * Sets the subType value for this JP_HotelResult.
     * 
     * @param subType
     */
    public void setSubType(java.lang.String subType) {
        this.subType = subType;
    }


    /**
     * Gets the bestDeal value for this JP_HotelResult.
     * 
     * @return bestDeal
     */
    public boolean isBestDeal() {
        return bestDeal;
    }


    /**
     * Sets the bestDeal value for this JP_HotelResult.
     * 
     * @param bestDeal
     */
    public void setBestDeal(boolean bestDeal) {
        this.bestDeal = bestDeal;
    }


    /**
     * Gets the destinationZone value for this JP_HotelResult.
     * 
     * @return destinationZone
     */
    public java.lang.String getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_HotelResult.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(java.lang.String destinationZone) {
        this.destinationZone = destinationZone;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelResult)) return false;
        JP_HotelResult other = (JP_HotelResult) obj;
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
            ((this.originZone==null && other.getOriginZone()==null) || 
             (this.originZone!=null &&
              this.originZone.equals(other.getOriginZone()))) &&
            ((this.JPDCode==null && other.getJPDCode()==null) || 
             (this.JPDCode!=null &&
              this.JPDCode.equals(other.getJPDCode()))) &&
            ((this.resultType==null && other.getResultType()==null) || 
             (this.resultType!=null &&
              this.resultType.equals(other.getResultType()))) &&
            ((this.subType==null && other.getSubType()==null) || 
             (this.subType!=null &&
              this.subType.equals(other.getSubType()))) &&
            this.bestDeal == other.isBestDeal() &&
            ((this.destinationZone==null && other.getDestinationZone()==null) || 
             (this.destinationZone!=null &&
              this.destinationZone.equals(other.getDestinationZone())));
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
        if (getOriginZone() != null) {
            _hashCode += getOriginZone().hashCode();
        }
        if (getJPDCode() != null) {
            _hashCode += getJPDCode().hashCode();
        }
        if (getResultType() != null) {
            _hashCode += getResultType().hashCode();
        }
        if (getSubType() != null) {
            _hashCode += getSubType().hashCode();
        }
        _hashCode += (isBestDeal() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getDestinationZone() != null) {
            _hashCode += getDestinationZone().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResult"));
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
        attrField.setFieldName("originZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPDCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPDCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("resultType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ResultType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("subType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SubType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bestDeal");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BestDeal"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelOption"));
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
