/**
 * JPSOAP_SuppleOfferPrice.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_SuppleOfferPrice  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes;

    private es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards;

    private es.juniper.www.webservice._2007.JPSOAP_Price percent;

    private es.juniper.www.webservice._2007.JPSOAP_PriceTyped booking;

    private es.juniper.www.webservice._2007.JPSOAP_PriceTyped adult;

    private es.juniper.www.webservice._2007.JPSOAP_PriceTyped room;

    private es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] adultsAdditionals;

    private es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] childrenA;

    private es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] childrenB;

    private es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] infants;

    private java.util.Date from;  // attribute

    private java.util.Date to;  // attribute

    public JPSOAP_SuppleOfferPrice() {
    }

    public JPSOAP_SuppleOfferPrice(
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes,
           es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards,
           es.juniper.www.webservice._2007.JPSOAP_Price percent,
           es.juniper.www.webservice._2007.JPSOAP_PriceTyped booking,
           es.juniper.www.webservice._2007.JPSOAP_PriceTyped adult,
           es.juniper.www.webservice._2007.JPSOAP_PriceTyped room,
           es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] adultsAdditionals,
           es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] childrenA,
           es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] childrenB,
           es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] infants,
           java.util.Date from,
           java.util.Date to) {
           this.roomTypes = roomTypes;
           this.boards = boards;
           this.percent = percent;
           this.booking = booking;
           this.adult = adult;
           this.room = room;
           this.adultsAdditionals = adultsAdditionals;
           this.childrenA = childrenA;
           this.childrenB = childrenB;
           this.infants = infants;
           this.from = from;
           this.to = to;
    }


    /**
     * Gets the roomTypes value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return roomTypes
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getRoomTypes() {
        return roomTypes;
    }


    /**
     * Sets the roomTypes value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param roomTypes
     */
    public void setRoomTypes(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] roomTypes) {
        this.roomTypes = roomTypes;
    }


    /**
     * Gets the boards value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return boards
     */
    public es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] getBoards() {
        return boards;
    }


    /**
     * Sets the boards value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param boards
     */
    public void setBoards(es.juniper.www.webservice._2007.JPSOAP_IntCodeAttr[] boards) {
        this.boards = boards;
    }


    /**
     * Gets the percent value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return percent
     */
    public es.juniper.www.webservice._2007.JPSOAP_Price getPercent() {
        return percent;
    }


    /**
     * Sets the percent value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param percent
     */
    public void setPercent(es.juniper.www.webservice._2007.JPSOAP_Price percent) {
        this.percent = percent;
    }


    /**
     * Gets the booking value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return booking
     */
    public es.juniper.www.webservice._2007.JPSOAP_PriceTyped getBooking() {
        return booking;
    }


    /**
     * Sets the booking value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param booking
     */
    public void setBooking(es.juniper.www.webservice._2007.JPSOAP_PriceTyped booking) {
        this.booking = booking;
    }


    /**
     * Gets the adult value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return adult
     */
    public es.juniper.www.webservice._2007.JPSOAP_PriceTyped getAdult() {
        return adult;
    }


    /**
     * Sets the adult value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param adult
     */
    public void setAdult(es.juniper.www.webservice._2007.JPSOAP_PriceTyped adult) {
        this.adult = adult;
    }


    /**
     * Gets the room value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return room
     */
    public es.juniper.www.webservice._2007.JPSOAP_PriceTyped getRoom() {
        return room;
    }


    /**
     * Sets the room value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param room
     */
    public void setRoom(es.juniper.www.webservice._2007.JPSOAP_PriceTyped room) {
        this.room = room;
    }


    /**
     * Gets the adultsAdditionals value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return adultsAdditionals
     */
    public es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] getAdultsAdditionals() {
        return adultsAdditionals;
    }


    /**
     * Sets the adultsAdditionals value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param adultsAdditionals
     */
    public void setAdultsAdditionals(es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] adultsAdditionals) {
        this.adultsAdditionals = adultsAdditionals;
    }


    /**
     * Gets the childrenA value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return childrenA
     */
    public es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] getChildrenA() {
        return childrenA;
    }


    /**
     * Sets the childrenA value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param childrenA
     */
    public void setChildrenA(es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] childrenA) {
        this.childrenA = childrenA;
    }


    /**
     * Gets the childrenB value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return childrenB
     */
    public es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] getChildrenB() {
        return childrenB;
    }


    /**
     * Sets the childrenB value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param childrenB
     */
    public void setChildrenB(es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] childrenB) {
        this.childrenB = childrenB;
    }


    /**
     * Gets the infants value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return infants
     */
    public es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] getInfants() {
        return infants;
    }


    /**
     * Sets the infants value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param infants
     */
    public void setInfants(es.juniper.www.webservice._2007.JPSOAP_OrderedTypedPrice[] infants) {
        this.infants = infants;
    }


    /**
     * Gets the from value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return from
     */
    public java.util.Date getFrom() {
        return from;
    }


    /**
     * Sets the from value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param from
     */
    public void setFrom(java.util.Date from) {
        this.from = from;
    }


    /**
     * Gets the to value for this JPSOAP_SuppleOfferPrice.
     * 
     * @return to
     */
    public java.util.Date getTo() {
        return to;
    }


    /**
     * Sets the to value for this JPSOAP_SuppleOfferPrice.
     * 
     * @param to
     */
    public void setTo(java.util.Date to) {
        this.to = to;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_SuppleOfferPrice)) return false;
        JPSOAP_SuppleOfferPrice other = (JPSOAP_SuppleOfferPrice) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.roomTypes==null && other.getRoomTypes()==null) || 
             (this.roomTypes!=null &&
              java.util.Arrays.equals(this.roomTypes, other.getRoomTypes()))) &&
            ((this.boards==null && other.getBoards()==null) || 
             (this.boards!=null &&
              java.util.Arrays.equals(this.boards, other.getBoards()))) &&
            ((this.percent==null && other.getPercent()==null) || 
             (this.percent!=null &&
              this.percent.equals(other.getPercent()))) &&
            ((this.booking==null && other.getBooking()==null) || 
             (this.booking!=null &&
              this.booking.equals(other.getBooking()))) &&
            ((this.adult==null && other.getAdult()==null) || 
             (this.adult!=null &&
              this.adult.equals(other.getAdult()))) &&
            ((this.room==null && other.getRoom()==null) || 
             (this.room!=null &&
              this.room.equals(other.getRoom()))) &&
            ((this.adultsAdditionals==null && other.getAdultsAdditionals()==null) || 
             (this.adultsAdditionals!=null &&
              java.util.Arrays.equals(this.adultsAdditionals, other.getAdultsAdditionals()))) &&
            ((this.childrenA==null && other.getChildrenA()==null) || 
             (this.childrenA!=null &&
              java.util.Arrays.equals(this.childrenA, other.getChildrenA()))) &&
            ((this.childrenB==null && other.getChildrenB()==null) || 
             (this.childrenB!=null &&
              java.util.Arrays.equals(this.childrenB, other.getChildrenB()))) &&
            ((this.infants==null && other.getInfants()==null) || 
             (this.infants!=null &&
              java.util.Arrays.equals(this.infants, other.getInfants()))) &&
            ((this.from==null && other.getFrom()==null) || 
             (this.from!=null &&
              this.from.equals(other.getFrom()))) &&
            ((this.to==null && other.getTo()==null) || 
             (this.to!=null &&
              this.to.equals(other.getTo())));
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
        if (getPercent() != null) {
            _hashCode += getPercent().hashCode();
        }
        if (getBooking() != null) {
            _hashCode += getBooking().hashCode();
        }
        if (getAdult() != null) {
            _hashCode += getAdult().hashCode();
        }
        if (getRoom() != null) {
            _hashCode += getRoom().hashCode();
        }
        if (getAdultsAdditionals() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAdultsAdditionals());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAdultsAdditionals(), i);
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
        if (getInfants() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getInfants());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getInfants(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFrom() != null) {
            _hashCode += getFrom().hashCode();
        }
        if (getTo() != null) {
            _hashCode += getTo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_SuppleOfferPrice.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_SuppleOfferPrice"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("from");
        attrField.setXmlName(new javax.xml.namespace.QName("", "From"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("to");
        attrField.setXmlName(new javax.xml.namespace.QName("", "To"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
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
        elemField.setFieldName("percent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Percent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("booking");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Booking"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PriceTyped"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Adult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PriceTyped"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("room");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Room"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_PriceTyped"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultsAdditionals");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultsAdditionals"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdultAdditional"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenA");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenA"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildA"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenB");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildrenB"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ChildB"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("infants");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Infants"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_OrderedTypedPrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Infant"));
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
