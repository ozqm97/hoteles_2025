/**
 * JP_ItemHotelInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ItemHotelInfo  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory;

    private java.lang.String address;

    private java.lang.String code;  // attribute

    private java.lang.String JPCode;  // attribute

    private java.lang.String JPDCode;  // attribute

    private int destinationZone;  // attribute

    public JP_ItemHotelInfo() {
    }

    public JP_ItemHotelInfo(
           java.lang.String name,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory,
           java.lang.String address,
           java.lang.String code,
           java.lang.String JPCode,
           java.lang.String JPDCode,
           int destinationZone) {
           this.name = name;
           this.description = description;
           this.hotelCategory = hotelCategory;
           this.address = address;
           this.code = code;
           this.JPCode = JPCode;
           this.JPDCode = JPDCode;
           this.destinationZone = destinationZone;
    }


    /**
     * Gets the name value for this JP_ItemHotelInfo.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_ItemHotelInfo.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_ItemHotelInfo.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_ItemHotelInfo.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the hotelCategory value for this JP_ItemHotelInfo.
     * 
     * @return hotelCategory
     */
    public es.juniper.www.webservice._2007.JP_HotelCategory getHotelCategory() {
        return hotelCategory;
    }


    /**
     * Sets the hotelCategory value for this JP_ItemHotelInfo.
     * 
     * @param hotelCategory
     */
    public void setHotelCategory(es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory) {
        this.hotelCategory = hotelCategory;
    }


    /**
     * Gets the address value for this JP_ItemHotelInfo.
     * 
     * @return address
     */
    public java.lang.String getAddress() {
        return address;
    }


    /**
     * Sets the address value for this JP_ItemHotelInfo.
     * 
     * @param address
     */
    public void setAddress(java.lang.String address) {
        this.address = address;
    }


    /**
     * Gets the code value for this JP_ItemHotelInfo.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_ItemHotelInfo.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the JPCode value for this JP_ItemHotelInfo.
     * 
     * @return JPCode
     */
    public java.lang.String getJPCode() {
        return JPCode;
    }


    /**
     * Sets the JPCode value for this JP_ItemHotelInfo.
     * 
     * @param JPCode
     */
    public void setJPCode(java.lang.String JPCode) {
        this.JPCode = JPCode;
    }


    /**
     * Gets the JPDCode value for this JP_ItemHotelInfo.
     * 
     * @return JPDCode
     */
    public java.lang.String getJPDCode() {
        return JPDCode;
    }


    /**
     * Sets the JPDCode value for this JP_ItemHotelInfo.
     * 
     * @param JPDCode
     */
    public void setJPDCode(java.lang.String JPDCode) {
        this.JPDCode = JPDCode;
    }


    /**
     * Gets the destinationZone value for this JP_ItemHotelInfo.
     * 
     * @return destinationZone
     */
    public int getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_ItemHotelInfo.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(int destinationZone) {
        this.destinationZone = destinationZone;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ItemHotelInfo)) return false;
        JP_ItemHotelInfo other = (JP_ItemHotelInfo) obj;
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
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.hotelCategory==null && other.getHotelCategory()==null) || 
             (this.hotelCategory!=null &&
              this.hotelCategory.equals(other.getHotelCategory()))) &&
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.JPCode==null && other.getJPCode()==null) || 
             (this.JPCode!=null &&
              this.JPCode.equals(other.getJPCode()))) &&
            ((this.JPDCode==null && other.getJPDCode()==null) || 
             (this.JPDCode!=null &&
              this.JPDCode.equals(other.getJPDCode()))) &&
            this.destinationZone == other.getDestinationZone();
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
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
        }
        if (getHotelCategory() != null) {
            _hashCode += getHotelCategory().hashCode();
        }
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getJPCode() != null) {
            _hashCode += getJPCode().hashCode();
        }
        if (getJPDCode() != null) {
            _hashCode += getJPDCode().hashCode();
        }
        _hashCode += getDestinationZone();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ItemHotelInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ItemHotelInfo"));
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
        attrField.setFieldName("JPDCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPDCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCategory");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCategory"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Address"));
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
