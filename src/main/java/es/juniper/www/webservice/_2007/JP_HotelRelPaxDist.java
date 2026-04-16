/**
 * JP_HotelRelPaxDist.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelRelPaxDist  extends es.juniper.www.webservice._2007.JP_RelPaxDist  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_RoomCategory[] roomCategories;

    private es.juniper.www.webservice._2007.JP_HotelRoomCode[] rooms;

    public JP_HotelRelPaxDist() {
    }

    public JP_HotelRelPaxDist(
           es.juniper.www.webservice._2007.JP_RelPax[] relPaxes,
           es.juniper.www.webservice._2007.JP_RoomCategory[] roomCategories,
           es.juniper.www.webservice._2007.JP_HotelRoomCode[] rooms) {
        super(
            relPaxes);
        this.roomCategories = roomCategories;
        this.rooms = rooms;
    }


    /**
     * Gets the roomCategories value for this JP_HotelRelPaxDist.
     * 
     * @return roomCategories
     */
    public es.juniper.www.webservice._2007.JP_RoomCategory[] getRoomCategories() {
        return roomCategories;
    }


    /**
     * Sets the roomCategories value for this JP_HotelRelPaxDist.
     * 
     * @param roomCategories
     */
    public void setRoomCategories(es.juniper.www.webservice._2007.JP_RoomCategory[] roomCategories) {
        this.roomCategories = roomCategories;
    }


    /**
     * Gets the rooms value for this JP_HotelRelPaxDist.
     * 
     * @return rooms
     */
    public es.juniper.www.webservice._2007.JP_HotelRoomCode[] getRooms() {
        return rooms;
    }


    /**
     * Sets the rooms value for this JP_HotelRelPaxDist.
     * 
     * @param rooms
     */
    public void setRooms(es.juniper.www.webservice._2007.JP_HotelRoomCode[] rooms) {
        this.rooms = rooms;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelRelPaxDist)) return false;
        JP_HotelRelPaxDist other = (JP_HotelRelPaxDist) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.roomCategories==null && other.getRoomCategories()==null) || 
             (this.roomCategories!=null &&
              java.util.Arrays.equals(this.roomCategories, other.getRoomCategories()))) &&
            ((this.rooms==null && other.getRooms()==null) || 
             (this.rooms!=null &&
              java.util.Arrays.equals(this.rooms, other.getRooms())));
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
        if (getRoomCategories() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRoomCategories());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRoomCategories(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRooms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRooms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRooms(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelRelPaxDist.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRelPaxDist"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomCategories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomCategories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomCategory"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomCode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Room"));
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
