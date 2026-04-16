/**
 * JPSOAP_HotelInventoryRoomType.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelInventoryRoomType  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_Occupancy[] occupancies;

    private java.lang.String name;

    private es.juniper.www.webservice._2007.JPSOAP_IdTypeName category;

    private int code;  // attribute

    private int minAge;  // attribute

    private int maxPax;  // attribute

    private int minPax;  // attribute

    private int adultAdditionalFrom;  // attribute

    private int alternativeAllotmentRoomType;  // attribute

    private java.lang.String externalCode;  // attribute

    private boolean pricePerRoom;  // attribute

    private boolean nonRefundable;  // attribute

    private boolean childAsAdult;  // attribute

    public JPSOAP_HotelInventoryRoomType() {
    }

    public JPSOAP_HotelInventoryRoomType(
           es.juniper.www.webservice._2007.JPSOAP_Occupancy[] occupancies,
           java.lang.String name,
           es.juniper.www.webservice._2007.JPSOAP_IdTypeName category,
           int code,
           int minAge,
           int maxPax,
           int minPax,
           int adultAdditionalFrom,
           int alternativeAllotmentRoomType,
           java.lang.String externalCode,
           boolean pricePerRoom,
           boolean nonRefundable,
           boolean childAsAdult) {
           this.occupancies = occupancies;
           this.name = name;
           this.category = category;
           this.code = code;
           this.minAge = minAge;
           this.maxPax = maxPax;
           this.minPax = minPax;
           this.adultAdditionalFrom = adultAdditionalFrom;
           this.alternativeAllotmentRoomType = alternativeAllotmentRoomType;
           this.externalCode = externalCode;
           this.pricePerRoom = pricePerRoom;
           this.nonRefundable = nonRefundable;
           this.childAsAdult = childAsAdult;
    }


    /**
     * Gets the occupancies value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return occupancies
     */
    public es.juniper.www.webservice._2007.JPSOAP_Occupancy[] getOccupancies() {
        return occupancies;
    }


    /**
     * Sets the occupancies value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param occupancies
     */
    public void setOccupancies(es.juniper.www.webservice._2007.JPSOAP_Occupancy[] occupancies) {
        this.occupancies = occupancies;
    }


    /**
     * Gets the name value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the category value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return category
     */
    public es.juniper.www.webservice._2007.JPSOAP_IdTypeName getCategory() {
        return category;
    }


    /**
     * Sets the category value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param category
     */
    public void setCategory(es.juniper.www.webservice._2007.JPSOAP_IdTypeName category) {
        this.category = category;
    }


    /**
     * Gets the code value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }


    /**
     * Gets the minAge value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return minAge
     */
    public int getMinAge() {
        return minAge;
    }


    /**
     * Sets the minAge value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param minAge
     */
    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }


    /**
     * Gets the maxPax value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return maxPax
     */
    public int getMaxPax() {
        return maxPax;
    }


    /**
     * Sets the maxPax value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param maxPax
     */
    public void setMaxPax(int maxPax) {
        this.maxPax = maxPax;
    }


    /**
     * Gets the minPax value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return minPax
     */
    public int getMinPax() {
        return minPax;
    }


    /**
     * Sets the minPax value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param minPax
     */
    public void setMinPax(int minPax) {
        this.minPax = minPax;
    }


    /**
     * Gets the adultAdditionalFrom value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return adultAdditionalFrom
     */
    public int getAdultAdditionalFrom() {
        return adultAdditionalFrom;
    }


    /**
     * Sets the adultAdditionalFrom value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param adultAdditionalFrom
     */
    public void setAdultAdditionalFrom(int adultAdditionalFrom) {
        this.adultAdditionalFrom = adultAdditionalFrom;
    }


    /**
     * Gets the alternativeAllotmentRoomType value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return alternativeAllotmentRoomType
     */
    public int getAlternativeAllotmentRoomType() {
        return alternativeAllotmentRoomType;
    }


    /**
     * Sets the alternativeAllotmentRoomType value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param alternativeAllotmentRoomType
     */
    public void setAlternativeAllotmentRoomType(int alternativeAllotmentRoomType) {
        this.alternativeAllotmentRoomType = alternativeAllotmentRoomType;
    }


    /**
     * Gets the externalCode value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return externalCode
     */
    public java.lang.String getExternalCode() {
        return externalCode;
    }


    /**
     * Sets the externalCode value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param externalCode
     */
    public void setExternalCode(java.lang.String externalCode) {
        this.externalCode = externalCode;
    }


    /**
     * Gets the pricePerRoom value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return pricePerRoom
     */
    public boolean isPricePerRoom() {
        return pricePerRoom;
    }


    /**
     * Sets the pricePerRoom value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param pricePerRoom
     */
    public void setPricePerRoom(boolean pricePerRoom) {
        this.pricePerRoom = pricePerRoom;
    }


    /**
     * Gets the nonRefundable value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return nonRefundable
     */
    public boolean isNonRefundable() {
        return nonRefundable;
    }


    /**
     * Sets the nonRefundable value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param nonRefundable
     */
    public void setNonRefundable(boolean nonRefundable) {
        this.nonRefundable = nonRefundable;
    }


    /**
     * Gets the childAsAdult value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @return childAsAdult
     */
    public boolean isChildAsAdult() {
        return childAsAdult;
    }


    /**
     * Sets the childAsAdult value for this JPSOAP_HotelInventoryRoomType.
     * 
     * @param childAsAdult
     */
    public void setChildAsAdult(boolean childAsAdult) {
        this.childAsAdult = childAsAdult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelInventoryRoomType)) return false;
        JPSOAP_HotelInventoryRoomType other = (JPSOAP_HotelInventoryRoomType) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.occupancies==null && other.getOccupancies()==null) || 
             (this.occupancies!=null &&
              java.util.Arrays.equals(this.occupancies, other.getOccupancies()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            this.code == other.getCode() &&
            this.minAge == other.getMinAge() &&
            this.maxPax == other.getMaxPax() &&
            this.minPax == other.getMinPax() &&
            this.adultAdditionalFrom == other.getAdultAdditionalFrom() &&
            this.alternativeAllotmentRoomType == other.getAlternativeAllotmentRoomType() &&
            ((this.externalCode==null && other.getExternalCode()==null) || 
             (this.externalCode!=null &&
              this.externalCode.equals(other.getExternalCode()))) &&
            this.pricePerRoom == other.isPricePerRoom() &&
            this.nonRefundable == other.isNonRefundable() &&
            this.childAsAdult == other.isChildAsAdult();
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
        if (getOccupancies() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOccupancies());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOccupancies(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
        }
        _hashCode += getCode();
        _hashCode += getMinAge();
        _hashCode += getMaxPax();
        _hashCode += getMinPax();
        _hashCode += getAdultAdditionalFrom();
        _hashCode += getAlternativeAllotmentRoomType();
        if (getExternalCode() != null) {
            _hashCode += getExternalCode().hashCode();
        }
        _hashCode += (isPricePerRoom() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isNonRefundable() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isChildAsAdult() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelInventoryRoomType.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryRoomType"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minAge");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinAge"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxPax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxPax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minPax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinPax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("adultAdditionalFrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AdultAdditionalFrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("alternativeAllotmentRoomType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AlternativeAllotmentRoomType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("externalCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ExternalCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("pricePerRoom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PricePerRoom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("nonRefundable");
        attrField.setXmlName(new javax.xml.namespace.QName("", "NonRefundable"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("childAsAdult");
        attrField.setXmlName(new javax.xml.namespace.QName("", "childAsAdult"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("occupancies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Occupancies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Occupancy"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Occupancy"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("category");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Category"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdTypeName"));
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
