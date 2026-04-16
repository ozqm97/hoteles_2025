/**
 * JP_HotelRoom.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelRoom  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_RoomCategory roomCategory;

    private es.juniper.www.webservice._2007.JP_RoomOccupancy roomOccupancy;

    private es.juniper.www.webservice._2007.JP_Rate rate;

    private es.juniper.www.webservice._2007.JP_ImageLong[] images;

    private es.juniper.www.webservice._2007.JP_HotelRoomSize size;

    private es.juniper.www.webservice._2007.JP_HotelRoomContract[] contracts;

    private int units;  // attribute

    private java.lang.String source;  // attribute

    private int availRooms;  // attribute

    private java.lang.String code;  // attribute

    private java.lang.String JRCode;  // attribute

    public JP_HotelRoom() {
    }

    public JP_HotelRoom(
           java.lang.String name,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_RoomCategory roomCategory,
           es.juniper.www.webservice._2007.JP_RoomOccupancy roomOccupancy,
           es.juniper.www.webservice._2007.JP_Rate rate,
           es.juniper.www.webservice._2007.JP_ImageLong[] images,
           es.juniper.www.webservice._2007.JP_HotelRoomSize size,
           es.juniper.www.webservice._2007.JP_HotelRoomContract[] contracts,
           int units,
           java.lang.String source,
           int availRooms,
           java.lang.String code,
           java.lang.String JRCode) {
           this.name = name;
           this.description = description;
           this.roomCategory = roomCategory;
           this.roomOccupancy = roomOccupancy;
           this.rate = rate;
           this.images = images;
           this.size = size;
           this.contracts = contracts;
           this.units = units;
           this.source = source;
           this.availRooms = availRooms;
           this.code = code;
           this.JRCode = JRCode;
    }


    /**
     * Gets the name value for this JP_HotelRoom.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_HotelRoom.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_HotelRoom.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_HotelRoom.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the roomCategory value for this JP_HotelRoom.
     * 
     * @return roomCategory
     */
    public es.juniper.www.webservice._2007.JP_RoomCategory getRoomCategory() {
        return roomCategory;
    }


    /**
     * Sets the roomCategory value for this JP_HotelRoom.
     * 
     * @param roomCategory
     */
    public void setRoomCategory(es.juniper.www.webservice._2007.JP_RoomCategory roomCategory) {
        this.roomCategory = roomCategory;
    }


    /**
     * Gets the roomOccupancy value for this JP_HotelRoom.
     * 
     * @return roomOccupancy
     */
    public es.juniper.www.webservice._2007.JP_RoomOccupancy getRoomOccupancy() {
        return roomOccupancy;
    }


    /**
     * Sets the roomOccupancy value for this JP_HotelRoom.
     * 
     * @param roomOccupancy
     */
    public void setRoomOccupancy(es.juniper.www.webservice._2007.JP_RoomOccupancy roomOccupancy) {
        this.roomOccupancy = roomOccupancy;
    }


    /**
     * Gets the rate value for this JP_HotelRoom.
     * 
     * @return rate
     */
    public es.juniper.www.webservice._2007.JP_Rate getRate() {
        return rate;
    }


    /**
     * Sets the rate value for this JP_HotelRoom.
     * 
     * @param rate
     */
    public void setRate(es.juniper.www.webservice._2007.JP_Rate rate) {
        this.rate = rate;
    }


    /**
     * Gets the images value for this JP_HotelRoom.
     * 
     * @return images
     */
    public es.juniper.www.webservice._2007.JP_ImageLong[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_HotelRoom.
     * 
     * @param images
     */
    public void setImages(es.juniper.www.webservice._2007.JP_ImageLong[] images) {
        this.images = images;
    }


    /**
     * Gets the size value for this JP_HotelRoom.
     * 
     * @return size
     */
    public es.juniper.www.webservice._2007.JP_HotelRoomSize getSize() {
        return size;
    }


    /**
     * Sets the size value for this JP_HotelRoom.
     * 
     * @param size
     */
    public void setSize(es.juniper.www.webservice._2007.JP_HotelRoomSize size) {
        this.size = size;
    }


    /**
     * Gets the contracts value for this JP_HotelRoom.
     * 
     * @return contracts
     */
    public es.juniper.www.webservice._2007.JP_HotelRoomContract[] getContracts() {
        return contracts;
    }


    /**
     * Sets the contracts value for this JP_HotelRoom.
     * 
     * @param contracts
     */
    public void setContracts(es.juniper.www.webservice._2007.JP_HotelRoomContract[] contracts) {
        this.contracts = contracts;
    }


    /**
     * Gets the units value for this JP_HotelRoom.
     * 
     * @return units
     */
    public int getUnits() {
        return units;
    }


    /**
     * Sets the units value for this JP_HotelRoom.
     * 
     * @param units
     */
    public void setUnits(int units) {
        this.units = units;
    }


    /**
     * Gets the source value for this JP_HotelRoom.
     * 
     * @return source
     */
    public java.lang.String getSource() {
        return source;
    }


    /**
     * Sets the source value for this JP_HotelRoom.
     * 
     * @param source
     */
    public void setSource(java.lang.String source) {
        this.source = source;
    }


    /**
     * Gets the availRooms value for this JP_HotelRoom.
     * 
     * @return availRooms
     */
    public int getAvailRooms() {
        return availRooms;
    }


    /**
     * Sets the availRooms value for this JP_HotelRoom.
     * 
     * @param availRooms
     */
    public void setAvailRooms(int availRooms) {
        this.availRooms = availRooms;
    }


    /**
     * Gets the code value for this JP_HotelRoom.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_HotelRoom.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the JRCode value for this JP_HotelRoom.
     * 
     * @return JRCode
     */
    public java.lang.String getJRCode() {
        return JRCode;
    }


    /**
     * Sets the JRCode value for this JP_HotelRoom.
     * 
     * @param JRCode
     */
    public void setJRCode(java.lang.String JRCode) {
        this.JRCode = JRCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelRoom)) return false;
        JP_HotelRoom other = (JP_HotelRoom) obj;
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
            ((this.roomCategory==null && other.getRoomCategory()==null) || 
             (this.roomCategory!=null &&
              this.roomCategory.equals(other.getRoomCategory()))) &&
            ((this.roomOccupancy==null && other.getRoomOccupancy()==null) || 
             (this.roomOccupancy!=null &&
              this.roomOccupancy.equals(other.getRoomOccupancy()))) &&
            ((this.rate==null && other.getRate()==null) || 
             (this.rate!=null &&
              this.rate.equals(other.getRate()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.size==null && other.getSize()==null) || 
             (this.size!=null &&
              this.size.equals(other.getSize()))) &&
            ((this.contracts==null && other.getContracts()==null) || 
             (this.contracts!=null &&
              java.util.Arrays.equals(this.contracts, other.getContracts()))) &&
            this.units == other.getUnits() &&
            ((this.source==null && other.getSource()==null) || 
             (this.source!=null &&
              this.source.equals(other.getSource()))) &&
            this.availRooms == other.getAvailRooms() &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.JRCode==null && other.getJRCode()==null) || 
             (this.JRCode!=null &&
              this.JRCode.equals(other.getJRCode())));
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
        if (getRoomCategory() != null) {
            _hashCode += getRoomCategory().hashCode();
        }
        if (getRoomOccupancy() != null) {
            _hashCode += getRoomOccupancy().hashCode();
        }
        if (getRate() != null) {
            _hashCode += getRate().hashCode();
        }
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
        if (getSize() != null) {
            _hashCode += getSize().hashCode();
        }
        if (getContracts() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getContracts());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getContracts(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getUnits();
        if (getSource() != null) {
            _hashCode += getSource().hashCode();
        }
        _hashCode += getAvailRooms();
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getJRCode() != null) {
            _hashCode += getJRCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelRoom.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoom"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("units");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Units"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("source");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Source"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("availRooms");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AvailRooms"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JRCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JRCode"));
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
        elemField.setFieldName("description");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomCategory");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomCategory"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomOccupancy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomOccupancy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomOccupancy"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Rate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ImageLong"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("size");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Size"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomSize"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contracts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contracts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoomContract"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Contract"));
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
