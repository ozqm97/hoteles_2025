/**
 * HotelAFMin.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class HotelAFMin  implements java.io.Serializable {
    private int id;

    private int order;

    private java.lang.String cityId;

    private java.lang.String countryId;

    private org.tempuri.DestinationMin destination;

    private org.tempuri.BuildType property;

    private org.tempuri.RoomMin[] rooms;

    private java.lang.String additionalCharges;

    private org.tempuri.ChainMin chain;

    private org.tempuri.InterfaceInfo interfaceInfo;

    public HotelAFMin() {
    }

    public HotelAFMin(
           int id,
           int order,
           java.lang.String cityId,
           java.lang.String countryId,
           org.tempuri.DestinationMin destination,
           org.tempuri.BuildType property,
           org.tempuri.RoomMin[] rooms,
           java.lang.String additionalCharges,
           org.tempuri.ChainMin chain,
           org.tempuri.InterfaceInfo interfaceInfo) {
           this.id = id;
           this.order = order;
           this.cityId = cityId;
           this.countryId = countryId;
           this.destination = destination;
           this.property = property;
           this.rooms = rooms;
           this.additionalCharges = additionalCharges;
           this.chain = chain;
           this.interfaceInfo = interfaceInfo;
    }


    /**
     * Gets the id value for this HotelAFMin.
     * 
     * @return id
     */
    public int getId() {
        return id;
    }


    /**
     * Sets the id value for this HotelAFMin.
     * 
     * @param id
     */
    public void setId(int id) {
        this.id = id;
    }


    /**
     * Gets the order value for this HotelAFMin.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this HotelAFMin.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the cityId value for this HotelAFMin.
     * 
     * @return cityId
     */
    public java.lang.String getCityId() {
        return cityId;
    }


    /**
     * Sets the cityId value for this HotelAFMin.
     * 
     * @param cityId
     */
    public void setCityId(java.lang.String cityId) {
        this.cityId = cityId;
    }


    /**
     * Gets the countryId value for this HotelAFMin.
     * 
     * @return countryId
     */
    public java.lang.String getCountryId() {
        return countryId;
    }


    /**
     * Sets the countryId value for this HotelAFMin.
     * 
     * @param countryId
     */
    public void setCountryId(java.lang.String countryId) {
        this.countryId = countryId;
    }


    /**
     * Gets the destination value for this HotelAFMin.
     * 
     * @return destination
     */
    public org.tempuri.DestinationMin getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this HotelAFMin.
     * 
     * @param destination
     */
    public void setDestination(org.tempuri.DestinationMin destination) {
        this.destination = destination;
    }


    /**
     * Gets the property value for this HotelAFMin.
     * 
     * @return property
     */
    public org.tempuri.BuildType getProperty() {
        return property;
    }


    /**
     * Sets the property value for this HotelAFMin.
     * 
     * @param property
     */
    public void setProperty(org.tempuri.BuildType property) {
        this.property = property;
    }


    /**
     * Gets the rooms value for this HotelAFMin.
     * 
     * @return rooms
     */
    public org.tempuri.RoomMin[] getRooms() {
        return rooms;
    }


    /**
     * Sets the rooms value for this HotelAFMin.
     * 
     * @param rooms
     */
    public void setRooms(org.tempuri.RoomMin[] rooms) {
        this.rooms = rooms;
    }


    /**
     * Gets the additionalCharges value for this HotelAFMin.
     * 
     * @return additionalCharges
     */
    public java.lang.String getAdditionalCharges() {
        return additionalCharges;
    }


    /**
     * Sets the additionalCharges value for this HotelAFMin.
     * 
     * @param additionalCharges
     */
    public void setAdditionalCharges(java.lang.String additionalCharges) {
        this.additionalCharges = additionalCharges;
    }


    /**
     * Gets the chain value for this HotelAFMin.
     * 
     * @return chain
     */
    public org.tempuri.ChainMin getChain() {
        return chain;
    }


    /**
     * Sets the chain value for this HotelAFMin.
     * 
     * @param chain
     */
    public void setChain(org.tempuri.ChainMin chain) {
        this.chain = chain;
    }


    /**
     * Gets the interfaceInfo value for this HotelAFMin.
     * 
     * @return interfaceInfo
     */
    public org.tempuri.InterfaceInfo getInterfaceInfo() {
        return interfaceInfo;
    }


    /**
     * Sets the interfaceInfo value for this HotelAFMin.
     * 
     * @param interfaceInfo
     */
    public void setInterfaceInfo(org.tempuri.InterfaceInfo interfaceInfo) {
        this.interfaceInfo = interfaceInfo;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelAFMin)) return false;
        HotelAFMin other = (HotelAFMin) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            this.id == other.getId() &&
            this.order == other.getOrder() &&
            ((this.cityId==null && other.getCityId()==null) || 
             (this.cityId!=null &&
              this.cityId.equals(other.getCityId()))) &&
            ((this.countryId==null && other.getCountryId()==null) || 
             (this.countryId!=null &&
              this.countryId.equals(other.getCountryId()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.property==null && other.getProperty()==null) || 
             (this.property!=null &&
              this.property.equals(other.getProperty()))) &&
            ((this.rooms==null && other.getRooms()==null) || 
             (this.rooms!=null &&
              java.util.Arrays.equals(this.rooms, other.getRooms()))) &&
            ((this.additionalCharges==null && other.getAdditionalCharges()==null) || 
             (this.additionalCharges!=null &&
              this.additionalCharges.equals(other.getAdditionalCharges()))) &&
            ((this.chain==null && other.getChain()==null) || 
             (this.chain!=null &&
              this.chain.equals(other.getChain()))) &&
            ((this.interfaceInfo==null && other.getInterfaceInfo()==null) || 
             (this.interfaceInfo!=null &&
              this.interfaceInfo.equals(other.getInterfaceInfo())));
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
        _hashCode += getId();
        _hashCode += getOrder();
        if (getCityId() != null) {
            _hashCode += getCityId().hashCode();
        }
        if (getCountryId() != null) {
            _hashCode += getCountryId().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getProperty() != null) {
            _hashCode += getProperty().hashCode();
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
        if (getAdditionalCharges() != null) {
            _hashCode += getAdditionalCharges().hashCode();
        }
        if (getChain() != null) {
            _hashCode += getChain().hashCode();
        }
        if (getInterfaceInfo() != null) {
            _hashCode += getInterfaceInfo().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelAFMin.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelAFMin"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("id");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Id"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("order");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Order"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CityId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CountryId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DestinationMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("property");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Property"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BuildType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Rooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RoomMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Room"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalCharges");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdditionalCharges"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chain");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ChainMin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("interfaceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "InterfaceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "InterfaceInfo"));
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
