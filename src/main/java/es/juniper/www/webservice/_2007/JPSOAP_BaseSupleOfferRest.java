/**
 * JPSOAP_BaseSupleOfferRest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public abstract class JPSOAP_BaseSupleOfferRest  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JPSOAP_Ages ages;

    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes;

    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards;

    private es.juniper.www.webservice._2007.JP_Country[] countryOfResidence;

    private int code;  // attribute

    private boolean active;  // attribute

    private boolean onRequest;  // attribute

    private int categoryCode;  // attribute

    private int specialTypeCode;  // attribute

    private boolean specialTax;  // attribute

    public JPSOAP_BaseSupleOfferRest() {
    }
    
    public JPSOAP_BaseSupleOfferRest(
    		 int code,
             boolean active,
             boolean onRequest,
             int categoryCode,
             int specialTypeCode,
             boolean specialTax,
           java.lang.String name,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards,
           es.juniper.www.webservice._2007.JP_Country[] countryOfResidence
          ) {
           this.name = name;
           this.ages = ages;
           this.roomTypes = roomTypes;
           this.boards = boards;
           this.countryOfResidence = countryOfResidence;
           this.code = code;
           this.active = active;
           this.onRequest = onRequest;
           this.categoryCode = categoryCode;
           this.specialTypeCode = specialTypeCode;
           this.specialTax = specialTax;
    }


    /**
     * Gets the name value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the ages value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return ages
     */
    public es.juniper.www.webservice._2007.JPSOAP_Ages getAges() {
        return ages;
    }


    /**
     * Sets the ages value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param ages
     */
    public void setAges(es.juniper.www.webservice._2007.JPSOAP_Ages ages) {
        this.ages = ages;
    }


    /**
     * Gets the roomTypes value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return roomTypes
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getRoomTypes() {
        return roomTypes;
    }


    /**
     * Sets the roomTypes value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param roomTypes
     */
    public void setRoomTypes(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes) {
        this.roomTypes = roomTypes;
    }


    /**
     * Gets the boards value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return boards
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getBoards() {
        return boards;
    }


    /**
     * Sets the boards value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param boards
     */
    public void setBoards(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards) {
        this.boards = boards;
    }


    /**
     * Gets the countryOfResidence value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return countryOfResidence
     */
    public es.juniper.www.webservice._2007.JP_Country[] getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(es.juniper.www.webservice._2007.JP_Country[] countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the code value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return code
     */
    public int getCode() {
        return code;
    }


    /**
     * Sets the code value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param code
     */
    public void setCode(int code) {
        this.code = code;
    }


    /**
     * Gets the active value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return active
     */
    public boolean isActive() {
        return active;
    }


    /**
     * Sets the active value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param active
     */
    public void setActive(boolean active) {
        this.active = active;
    }


    /**
     * Gets the onRequest value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return onRequest
     */
    public boolean isOnRequest() {
        return onRequest;
    }


    /**
     * Sets the onRequest value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param onRequest
     */
    public void setOnRequest(boolean onRequest) {
        this.onRequest = onRequest;
    }


    /**
     * Gets the categoryCode value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return categoryCode
     */
    public int getCategoryCode() {
        return categoryCode;
    }


    /**
     * Sets the categoryCode value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param categoryCode
     */
    public void setCategoryCode(int categoryCode) {
        this.categoryCode = categoryCode;
    }


    /**
     * Gets the specialTypeCode value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return specialTypeCode
     */
    public int getSpecialTypeCode() {
        return specialTypeCode;
    }


    /**
     * Sets the specialTypeCode value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param specialTypeCode
     */
    public void setSpecialTypeCode(int specialTypeCode) {
        this.specialTypeCode = specialTypeCode;
    }


    /**
     * Gets the specialTax value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @return specialTax
     */
    public boolean isSpecialTax() {
        return specialTax;
    }


    /**
     * Sets the specialTax value for this JPSOAP_BaseSupleOfferRest.
     * 
     * @param specialTax
     */
    public void setSpecialTax(boolean specialTax) {
        this.specialTax = specialTax;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_BaseSupleOfferRest)) return false;
        JPSOAP_BaseSupleOfferRest other = (JPSOAP_BaseSupleOfferRest) obj;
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
            ((this.ages==null && other.getAges()==null) || 
             (this.ages!=null &&
              this.ages.equals(other.getAges()))) &&
            ((this.roomTypes==null && other.getRoomTypes()==null) || 
             (this.roomTypes!=null &&
              java.util.Arrays.equals(this.roomTypes, other.getRoomTypes()))) &&
            ((this.boards==null && other.getBoards()==null) || 
             (this.boards!=null &&
              java.util.Arrays.equals(this.boards, other.getBoards()))) &&
            ((this.countryOfResidence==null && other.getCountryOfResidence()==null) || 
             (this.countryOfResidence!=null &&
              java.util.Arrays.equals(this.countryOfResidence, other.getCountryOfResidence()))) &&
            this.code == other.getCode() &&
            this.active == other.isActive() &&
            this.onRequest == other.isOnRequest() &&
            this.categoryCode == other.getCategoryCode() &&
            this.specialTypeCode == other.getSpecialTypeCode() &&
            this.specialTax == other.isSpecialTax();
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
        if (getAges() != null) {
            _hashCode += getAges().hashCode();
        }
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
        if (getBoards() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBoards());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBoards(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCountryOfResidence() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCountryOfResidence());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCountryOfResidence(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getCode();
        _hashCode += (isActive() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isOnRequest() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getCategoryCode();
        _hashCode += getSpecialTypeCode();
        _hashCode += (isSpecialTax() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_BaseSupleOfferRest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_BaseSupleOfferRest"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("active");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Active"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("onRequest");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OnRequest"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("categoryCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CategoryCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("specialTypeCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SpecialTypeCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("specialTax");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SpecialTax"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Ages"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("boards");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Boards"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IntCodeAttr"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Country"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Country"));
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
