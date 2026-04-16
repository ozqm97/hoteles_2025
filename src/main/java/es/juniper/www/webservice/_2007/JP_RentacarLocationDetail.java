/**
 * JP_RentacarLocationDetail.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarLocationDetail  implements java.io.Serializable {
    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Zone zone;

    private java.lang.String address;

    private java.lang.String latitude;

    private java.lang.String longitude;

    private es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers;

    private es.juniper.www.webservice._2007.JP_OperationSchedule operationSchedule;

    private es.juniper.www.webservice._2007.JP_Supplier supplier;

    private java.lang.String code;  // attribute

    private java.lang.String group;  // attribute

    private es.juniper.www.webservice._2007.JP_RentacarLocationDetailLocationType locationType;  // attribute

    public JP_RentacarLocationDetail() {
    }

    public JP_RentacarLocationDetail(
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Zone zone,
           java.lang.String address,
           java.lang.String latitude,
           java.lang.String longitude,
           es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers,
           es.juniper.www.webservice._2007.JP_OperationSchedule operationSchedule,
           es.juniper.www.webservice._2007.JP_Supplier supplier,
           java.lang.String code,
           java.lang.String group,
           es.juniper.www.webservice._2007.JP_RentacarLocationDetailLocationType locationType) {
           this.name = name;
           this.zone = zone;
           this.address = address;
           this.latitude = latitude;
           this.longitude = longitude;
           this.phoneNumbers = phoneNumbers;
           this.operationSchedule = operationSchedule;
           this.supplier = supplier;
           this.code = code;
           this.group = group;
           this.locationType = locationType;
    }


    /**
     * Gets the name value for this JP_RentacarLocationDetail.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_RentacarLocationDetail.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the zone value for this JP_RentacarLocationDetail.
     * 
     * @return zone
     */
    public es.juniper.www.webservice._2007.JP_Zone getZone() {
        return zone;
    }


    /**
     * Sets the zone value for this JP_RentacarLocationDetail.
     * 
     * @param zone
     */
    public void setZone(es.juniper.www.webservice._2007.JP_Zone zone) {
        this.zone = zone;
    }


    /**
     * Gets the address value for this JP_RentacarLocationDetail.
     * 
     * @return address
     */
    public java.lang.String getAddress() {
        return address;
    }


    /**
     * Sets the address value for this JP_RentacarLocationDetail.
     * 
     * @param address
     */
    public void setAddress(java.lang.String address) {
        this.address = address;
    }


    /**
     * Gets the latitude value for this JP_RentacarLocationDetail.
     * 
     * @return latitude
     */
    public java.lang.String getLatitude() {
        return latitude;
    }


    /**
     * Sets the latitude value for this JP_RentacarLocationDetail.
     * 
     * @param latitude
     */
    public void setLatitude(java.lang.String latitude) {
        this.latitude = latitude;
    }


    /**
     * Gets the longitude value for this JP_RentacarLocationDetail.
     * 
     * @return longitude
     */
    public java.lang.String getLongitude() {
        return longitude;
    }


    /**
     * Sets the longitude value for this JP_RentacarLocationDetail.
     * 
     * @param longitude
     */
    public void setLongitude(java.lang.String longitude) {
        this.longitude = longitude;
    }


    /**
     * Gets the phoneNumbers value for this JP_RentacarLocationDetail.
     * 
     * @return phoneNumbers
     */
    public es.juniper.www.webservice._2007.JP_PhoneNumber[] getPhoneNumbers() {
        return phoneNumbers;
    }


    /**
     * Sets the phoneNumbers value for this JP_RentacarLocationDetail.
     * 
     * @param phoneNumbers
     */
    public void setPhoneNumbers(es.juniper.www.webservice._2007.JP_PhoneNumber[] phoneNumbers) {
        this.phoneNumbers = phoneNumbers;
    }


    /**
     * Gets the operationSchedule value for this JP_RentacarLocationDetail.
     * 
     * @return operationSchedule
     */
    public es.juniper.www.webservice._2007.JP_OperationSchedule getOperationSchedule() {
        return operationSchedule;
    }


    /**
     * Sets the operationSchedule value for this JP_RentacarLocationDetail.
     * 
     * @param operationSchedule
     */
    public void setOperationSchedule(es.juniper.www.webservice._2007.JP_OperationSchedule operationSchedule) {
        this.operationSchedule = operationSchedule;
    }


    /**
     * Gets the supplier value for this JP_RentacarLocationDetail.
     * 
     * @return supplier
     */
    public es.juniper.www.webservice._2007.JP_Supplier getSupplier() {
        return supplier;
    }


    /**
     * Sets the supplier value for this JP_RentacarLocationDetail.
     * 
     * @param supplier
     */
    public void setSupplier(es.juniper.www.webservice._2007.JP_Supplier supplier) {
        this.supplier = supplier;
    }


    /**
     * Gets the code value for this JP_RentacarLocationDetail.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_RentacarLocationDetail.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the group value for this JP_RentacarLocationDetail.
     * 
     * @return group
     */
    public java.lang.String getGroup() {
        return group;
    }


    /**
     * Sets the group value for this JP_RentacarLocationDetail.
     * 
     * @param group
     */
    public void setGroup(java.lang.String group) {
        this.group = group;
    }


    /**
     * Gets the locationType value for this JP_RentacarLocationDetail.
     * 
     * @return locationType
     */
    public es.juniper.www.webservice._2007.JP_RentacarLocationDetailLocationType getLocationType() {
        return locationType;
    }


    /**
     * Sets the locationType value for this JP_RentacarLocationDetail.
     * 
     * @param locationType
     */
    public void setLocationType(es.juniper.www.webservice._2007.JP_RentacarLocationDetailLocationType locationType) {
        this.locationType = locationType;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarLocationDetail)) return false;
        JP_RentacarLocationDetail other = (JP_RentacarLocationDetail) obj;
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
            ((this.zone==null && other.getZone()==null) || 
             (this.zone!=null &&
              this.zone.equals(other.getZone()))) &&
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.latitude==null && other.getLatitude()==null) || 
             (this.latitude!=null &&
              this.latitude.equals(other.getLatitude()))) &&
            ((this.longitude==null && other.getLongitude()==null) || 
             (this.longitude!=null &&
              this.longitude.equals(other.getLongitude()))) &&
            ((this.phoneNumbers==null && other.getPhoneNumbers()==null) || 
             (this.phoneNumbers!=null &&
              java.util.Arrays.equals(this.phoneNumbers, other.getPhoneNumbers()))) &&
            ((this.operationSchedule==null && other.getOperationSchedule()==null) || 
             (this.operationSchedule!=null &&
              this.operationSchedule.equals(other.getOperationSchedule()))) &&
            ((this.supplier==null && other.getSupplier()==null) || 
             (this.supplier!=null &&
              this.supplier.equals(other.getSupplier()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.group==null && other.getGroup()==null) || 
             (this.group!=null &&
              this.group.equals(other.getGroup()))) &&
            ((this.locationType==null && other.getLocationType()==null) || 
             (this.locationType!=null &&
              this.locationType.equals(other.getLocationType())));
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
        if (getZone() != null) {
            _hashCode += getZone().hashCode();
        }
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getLatitude() != null) {
            _hashCode += getLatitude().hashCode();
        }
        if (getLongitude() != null) {
            _hashCode += getLongitude().hashCode();
        }
        if (getPhoneNumbers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPhoneNumbers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPhoneNumbers(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOperationSchedule() != null) {
            _hashCode += getOperationSchedule().hashCode();
        }
        if (getSupplier() != null) {
            _hashCode += getSupplier().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getGroup() != null) {
            _hashCode += getGroup().hashCode();
        }
        if (getLocationType() != null) {
            _hashCode += getLocationType().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarLocationDetail.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarLocationDetail"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("group");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Group"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("locationType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LocationType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">JP_RentacarLocationDetail>LocationType"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zone");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("latitude");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Latitude"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("longitude");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Longitude"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("phoneNumbers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumbers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PhoneNumber"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PhoneNumber"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operationSchedule");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OperationSchedule"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OperationSchedule"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("supplier");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Supplier"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Supplier"));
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
