/**
 * JP_CruiseCabin.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseCabin  implements java.io.Serializable {
    private java.lang.String[] images;

    private es.juniper.www.webservice._2007.JP_CruiseDeck deck;

    private java.lang.String code;  // attribute

    private int capacity;  // attribute

    private int beds;  // attribute

    private java.lang.String cabinNumber;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    public JP_CruiseCabin() {
    }

    public JP_CruiseCabin(
           java.lang.String[] images,
           es.juniper.www.webservice._2007.JP_CruiseDeck deck,
           java.lang.String code,
           int capacity,
           int beds,
           java.lang.String cabinNumber,
           java.lang.String ratePlanCode) {
           this.images = images;
           this.deck = deck;
           this.code = code;
           this.capacity = capacity;
           this.beds = beds;
           this.cabinNumber = cabinNumber;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the images value for this JP_CruiseCabin.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_CruiseCabin.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the deck value for this JP_CruiseCabin.
     * 
     * @return deck
     */
    public es.juniper.www.webservice._2007.JP_CruiseDeck getDeck() {
        return deck;
    }


    /**
     * Sets the deck value for this JP_CruiseCabin.
     * 
     * @param deck
     */
    public void setDeck(es.juniper.www.webservice._2007.JP_CruiseDeck deck) {
        this.deck = deck;
    }


    /**
     * Gets the code value for this JP_CruiseCabin.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_CruiseCabin.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the capacity value for this JP_CruiseCabin.
     * 
     * @return capacity
     */
    public int getCapacity() {
        return capacity;
    }


    /**
     * Sets the capacity value for this JP_CruiseCabin.
     * 
     * @param capacity
     */
    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }


    /**
     * Gets the beds value for this JP_CruiseCabin.
     * 
     * @return beds
     */
    public int getBeds() {
        return beds;
    }


    /**
     * Sets the beds value for this JP_CruiseCabin.
     * 
     * @param beds
     */
    public void setBeds(int beds) {
        this.beds = beds;
    }


    /**
     * Gets the cabinNumber value for this JP_CruiseCabin.
     * 
     * @return cabinNumber
     */
    public java.lang.String getCabinNumber() {
        return cabinNumber;
    }


    /**
     * Sets the cabinNumber value for this JP_CruiseCabin.
     * 
     * @param cabinNumber
     */
    public void setCabinNumber(java.lang.String cabinNumber) {
        this.cabinNumber = cabinNumber;
    }


    /**
     * Gets the ratePlanCode value for this JP_CruiseCabin.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_CruiseCabin.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseCabin)) return false;
        JP_CruiseCabin other = (JP_CruiseCabin) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.deck==null && other.getDeck()==null) || 
             (this.deck!=null &&
              this.deck.equals(other.getDeck()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            this.capacity == other.getCapacity() &&
            this.beds == other.getBeds() &&
            ((this.cabinNumber==null && other.getCabinNumber()==null) || 
             (this.cabinNumber!=null &&
              this.cabinNumber.equals(other.getCabinNumber()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode())));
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
        if (getImages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDeck() != null) {
            _hashCode += getDeck().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        _hashCode += getCapacity();
        _hashCode += getBeds();
        if (getCabinNumber() != null) {
            _hashCode += getCabinNumber().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseCabin.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCabin"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("capacity");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Capacity"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("beds");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Beds"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cabinNumber");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CabinNumber"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("deck");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Deck"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDeck"));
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
