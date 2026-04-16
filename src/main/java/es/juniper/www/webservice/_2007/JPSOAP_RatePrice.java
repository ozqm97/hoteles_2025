/**
 * JPSOAP_RatePrice.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_RatePrice  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_Price adult;

    private es.juniper.www.webservice._2007.JPSOAP_Price room;

    private es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] adultAdditionals;

    private es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] childrenA;

    private es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] childrenB;

    private int boardCode;  // attribute

    private int roomTypeCode;  // attribute

    public JPSOAP_RatePrice() {
    }

    public JPSOAP_RatePrice(
           es.juniper.www.webservice._2007.JPSOAP_Price adult,
           es.juniper.www.webservice._2007.JPSOAP_Price room,
           es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] adultAdditionals,
           es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] childrenA,
           es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] childrenB,
           int boardCode,
           int roomTypeCode) {
           this.adult = adult;
           this.room = room;
           this.adultAdditionals = adultAdditionals;
           this.childrenA = childrenA;
           this.childrenB = childrenB;
           this.boardCode = boardCode;
           this.roomTypeCode = roomTypeCode;
    }


    /**
     * Gets the adult value for this JPSOAP_RatePrice.
     * 
     * @return adult
     */
    public es.juniper.www.webservice._2007.JPSOAP_Price getAdult() {
        return adult;
    }


    /**
     * Sets the adult value for this JPSOAP_RatePrice.
     * 
     * @param adult
     */
    public void setAdult(es.juniper.www.webservice._2007.JPSOAP_Price adult) {
        this.adult = adult;
    }


    /**
     * Gets the room value for this JPSOAP_RatePrice.
     * 
     * @return room
     */
    public es.juniper.www.webservice._2007.JPSOAP_Price getRoom() {
        return room;
    }


    /**
     * Sets the room value for this JPSOAP_RatePrice.
     * 
     * @param room
     */
    public void setRoom(es.juniper.www.webservice._2007.JPSOAP_Price room) {
        this.room = room;
    }


    /**
     * Gets the adultAdditionals value for this JPSOAP_RatePrice.
     * 
     * @return adultAdditionals
     */
    public es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] getAdultAdditionals() {
        return adultAdditionals;
    }


    /**
     * Sets the adultAdditionals value for this JPSOAP_RatePrice.
     * 
     * @param adultAdditionals
     */
    public void setAdultAdditionals(es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] adultAdditionals) {
        this.adultAdditionals = adultAdditionals;
    }


    /**
     * Gets the childrenA value for this JPSOAP_RatePrice.
     * 
     * @return childrenA
     */
    public es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] getChildrenA() {
        return childrenA;
    }


    /**
     * Sets the childrenA value for this JPSOAP_RatePrice.
     * 
     * @param childrenA
     */
    public void setChildrenA(es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] childrenA) {
        this.childrenA = childrenA;
    }


    /**
     * Gets the childrenB value for this JPSOAP_RatePrice.
     * 
     * @return childrenB
     */
    public es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] getChildrenB() {
        return childrenB;
    }


    /**
     * Sets the childrenB value for this JPSOAP_RatePrice.
     * 
     * @param childrenB
     */
    public void setChildrenB(es.juniper.www.webservice._2007.JPSOAP_OrderedPrice[] childrenB) {
        this.childrenB = childrenB;
    }


    /**
     * Gets the boardCode value for this JPSOAP_RatePrice.
     * 
     * @return boardCode
     */
    public int getBoardCode() {
        return boardCode;
    }


    /**
     * Sets the boardCode value for this JPSOAP_RatePrice.
     * 
     * @param boardCode
     */
    public void setBoardCode(int boardCode) {
        this.boardCode = boardCode;
    }


    /**
     * Gets the roomTypeCode value for this JPSOAP_RatePrice.
     * 
     * @return roomTypeCode
     */
    public int getRoomTypeCode() {
        return roomTypeCode;
    }


    /**
     * Sets the roomTypeCode value for this JPSOAP_RatePrice.
     * 
     * @param roomTypeCode
     */
    public void setRoomTypeCode(int roomTypeCode) {
        this.roomTypeCode = roomTypeCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_RatePrice)) return false;
        JPSOAP_RatePrice other = (JPSOAP_RatePrice) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.adult==null && other.getAdult()==null) || 
             (this.adult!=null &&
              this.adult.equals(other.getAdult()))) &&
            ((this.room==null && other.getRoom()==null) || 
             (this.room!=null &&
              this.room.equals(other.getRoom()))) &&
            ((this.adultAdditionals==null && other.getAdultAdditionals()==null) || 
             (this.adultAdditionals!=null &&
              java.util.Arrays.equals(this.adultAdditionals, other.getAdultAdditionals()))) &&
            ((this.childrenA==null && other.getChildrenA()==null) || 
             (this.childrenA!=null &&
              java.util.Arrays.equals(this.childrenA, other.getChildrenA()))) &&
            ((this.childrenB==null && other.getChildrenB()==null) || 
             (this.childrenB!=null &&
              java.util.Arrays.equals(this.childrenB, other.getChildrenB()))) &&
            this.boardCode == other.getBoardCode() &&
            this.roomTypeCode == other.getRoomTypeCode();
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
        if (getAdult() != null) {
            _hashCode += getAdult().hashCode();
        }
        if (getRoom() != null) {
            _hashCode += getRoom().hashCode();
        }
        if (getAdultAdditionals() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdultAdditionals());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdultAdditionals(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getChildrenA() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChildrenA());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChildrenA(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getChildrenB() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChildrenB());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChildrenB(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getBoardCode();
        _hashCode += getRoomTypeCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_RatePrice.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RatePrice"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("boardCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BoardCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("roomTypeCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RoomTypeCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Adult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("room");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Room"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultAdditionals");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditionals"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditional"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenA"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenB");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenB"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenB"));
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
