/**
 * JP_HotelRoomContract.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelRoomContract  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String brandRating;

    private int[] days;

    private java.lang.String intCode;  // attribute

    private boolean isSalesContract;  // attribute

    private es.juniper.www.webservice._2007.JP_ContractType type;  // attribute

    private java.lang.String externalType;  // attribute

    public JP_HotelRoomContract() {
    }

    public JP_HotelRoomContract(
           java.lang.String name,
           java.lang.String brandRating,
           int[] days,
           java.lang.String intCode,
           boolean isSalesContract,
           es.juniper.www.webservice._2007.JP_ContractType type,
           java.lang.String externalType) {
           this.name = name;
           this.brandRating = brandRating;
           this.days = days;
           this.intCode = intCode;
           this.isSalesContract = isSalesContract;
           this.type = type;
           this.externalType = externalType;
    }


    /**
     * Gets the name value for this JP_HotelRoomContract.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_HotelRoomContract.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the brandRating value for this JP_HotelRoomContract.
     * 
     * @return brandRating
     */
    public java.lang.String getBrandRating() {
        return brandRating;
    }


    /**
     * Sets the brandRating value for this JP_HotelRoomContract.
     * 
     * @param brandRating
     */
    public void setBrandRating(java.lang.String brandRating) {
        this.brandRating = brandRating;
    }


    /**
     * Gets the days value for this JP_HotelRoomContract.
     * 
     * @return days
     */
    public int[] getDays() {
        return days;
    }


    /**
     * Sets the days value for this JP_HotelRoomContract.
     * 
     * @param days
     */
    public void setDays(int[] days) {
        this.days = days;
    }


    /**
     * Gets the intCode value for this JP_HotelRoomContract.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_HotelRoomContract.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }


    /**
     * Gets the isSalesContract value for this JP_HotelRoomContract.
     * 
     * @return isSalesContract
     */
    public boolean isIsSalesContract() {
        return isSalesContract;
    }


    /**
     * Sets the isSalesContract value for this JP_HotelRoomContract.
     * 
     * @param isSalesContract
     */
    public void setIsSalesContract(boolean isSalesContract) {
        this.isSalesContract = isSalesContract;
    }


    /**
     * Gets the type value for this JP_HotelRoomContract.
     * 
     * @return type
     */
    public es.juniper.www.webservice._2007.JP_ContractType getType() {
        return type;
    }


    /**
     * Sets the type value for this JP_HotelRoomContract.
     * 
     * @param type
     */
    public void setType(es.juniper.www.webservice._2007.JP_ContractType type) {
        this.type = type;
    }


    /**
     * Gets the externalType value for this JP_HotelRoomContract.
     * 
     * @return externalType
     */
    public java.lang.String getExternalType() {
        return externalType;
    }


    /**
     * Sets the externalType value for this JP_HotelRoomContract.
     * 
     * @param externalType
     */
    public void setExternalType(java.lang.String externalType) {
        this.externalType = externalType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelRoomContract)) return false;
        JP_HotelRoomContract other = (JP_HotelRoomContract) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.brandRating==null && other.getBrandRating()==null) || 
             (this.brandRating!=null &&
              this.brandRating.equals(other.getBrandRating()))) &&
            ((this.days==null && other.getDays()==null) || 
             (this.days!=null &&
              java.util.Arrays.equals(this.days, other.getDays()))) &&
            ((this.intCode==null && other.getIntCode()==null) || 
             (this.intCode!=null &&
              this.intCode.equals(other.getIntCode()))) &&
            this.isSalesContract == other.isIsSalesContract() &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.externalType==null && other.getExternalType()==null) || 
             (this.externalType!=null &&
              this.externalType.equals(other.getExternalType())));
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
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getBrandRating() != null) {
            _hashCode += getBrandRating().hashCode();
        }
        if (getDays() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDays());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDays(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getIntCode() != null) {
            _hashCode += getIntCode().hashCode();
        }
        _hashCode += (isIsSalesContract() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getExternalType() != null) {
            _hashCode += getExternalType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelRoomContract.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomContract"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("isSalesContract");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IsSalesContract"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("type");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Type"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContractType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("externalType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ExternalType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("brandRating");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BrandRating"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("days");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Days"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Day"));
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
