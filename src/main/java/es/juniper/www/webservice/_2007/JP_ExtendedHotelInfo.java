/**
 * JP_ExtendedHotelInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ExtendedHotelInfo  extends es.juniper.www.webservice._2007.JP_HotelSimpleInfo  implements java.io.Serializable {
    private java.lang.String address;

    private java.lang.String areaID;

    private java.lang.String cityName;

    private java.lang.String countryName;

    private java.lang.String zipCode;

    private java.lang.String latitude;

    private java.lang.String longitude;

    private es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory;

    private es.juniper.www.webservice._2007.JP_JPCodeSynonym[] JPCodeSynonyms;

    public JP_ExtendedHotelInfo() {
    }

    public JP_ExtendedHotelInfo(
           java.lang.String code,
           java.lang.String JPCode,
           java.lang.String supplierCode,
           java.lang.String giataCode,
           boolean hasSynonyms,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Zone zone,
           java.lang.String address,
           java.lang.String areaID,
           java.lang.String cityName,
           java.lang.String countryName,
           java.lang.String zipCode,
           java.lang.String latitude,
           java.lang.String longitude,
           es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory,
           es.juniper.www.webservice._2007.JP_JPCodeSynonym[] JPCodeSynonyms) {
        super(
            code,
            JPCode,
            supplierCode,
            giataCode,
            hasSynonyms,
            name,
            zone);
        this.address = address;
        this.areaID = areaID;
        this.cityName = cityName;
        this.countryName = countryName;
        this.zipCode = zipCode;
        this.latitude = latitude;
        this.longitude = longitude;
        this.hotelCategory = hotelCategory;
        this.JPCodeSynonyms = JPCodeSynonyms;
    }


    /**
     * Gets the address value for this JP_ExtendedHotelInfo.
     * 
     * @return address
     */
    public java.lang.String getAddress() {
        return address;
    }


    /**
     * Sets the address value for this JP_ExtendedHotelInfo.
     * 
     * @param address
     */
    public void setAddress(java.lang.String address) {
        this.address = address;
    }


    /**
     * Gets the areaID value for this JP_ExtendedHotelInfo.
     * 
     * @return areaID
     */
    public java.lang.String getAreaID() {
        return areaID;
    }


    /**
     * Sets the areaID value for this JP_ExtendedHotelInfo.
     * 
     * @param areaID
     */
    public void setAreaID(java.lang.String areaID) {
        this.areaID = areaID;
    }


    /**
     * Gets the cityName value for this JP_ExtendedHotelInfo.
     * 
     * @return cityName
     */
    public java.lang.String getCityName() {
        return cityName;
    }


    /**
     * Sets the cityName value for this JP_ExtendedHotelInfo.
     * 
     * @param cityName
     */
    public void setCityName(java.lang.String cityName) {
        this.cityName = cityName;
    }


    /**
     * Gets the countryName value for this JP_ExtendedHotelInfo.
     * 
     * @return countryName
     */
    public java.lang.String getCountryName() {
        return countryName;
    }


    /**
     * Sets the countryName value for this JP_ExtendedHotelInfo.
     * 
     * @param countryName
     */
    public void setCountryName(java.lang.String countryName) {
        this.countryName = countryName;
    }


    /**
     * Gets the zipCode value for this JP_ExtendedHotelInfo.
     * 
     * @return zipCode
     */
    public java.lang.String getZipCode() {
        return zipCode;
    }


    /**
     * Sets the zipCode value for this JP_ExtendedHotelInfo.
     * 
     * @param zipCode
     */
    public void setZipCode(java.lang.String zipCode) {
        this.zipCode = zipCode;
    }


    /**
     * Gets the latitude value for this JP_ExtendedHotelInfo.
     * 
     * @return latitude
     */
    public java.lang.String getLatitude() {
        return latitude;
    }


    /**
     * Sets the latitude value for this JP_ExtendedHotelInfo.
     * 
     * @param latitude
     */
    public void setLatitude(java.lang.String latitude) {
        this.latitude = latitude;
    }


    /**
     * Gets the longitude value for this JP_ExtendedHotelInfo.
     * 
     * @return longitude
     */
    public java.lang.String getLongitude() {
        return longitude;
    }


    /**
     * Sets the longitude value for this JP_ExtendedHotelInfo.
     * 
     * @param longitude
     */
    public void setLongitude(java.lang.String longitude) {
        this.longitude = longitude;
    }


    /**
     * Gets the hotelCategory value for this JP_ExtendedHotelInfo.
     * 
     * @return hotelCategory
     */
    public es.juniper.www.webservice._2007.JP_HotelCategory getHotelCategory() {
        return hotelCategory;
    }


    /**
     * Sets the hotelCategory value for this JP_ExtendedHotelInfo.
     * 
     * @param hotelCategory
     */
    public void setHotelCategory(es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory) {
        this.hotelCategory = hotelCategory;
    }


    /**
     * Gets the JPCodeSynonyms value for this JP_ExtendedHotelInfo.
     * 
     * @return JPCodeSynonyms
     */
    public es.juniper.www.webservice._2007.JP_JPCodeSynonym[] getJPCodeSynonyms() {
        return JPCodeSynonyms;
    }


    /**
     * Sets the JPCodeSynonyms value for this JP_ExtendedHotelInfo.
     * 
     * @param JPCodeSynonyms
     */
    public void setJPCodeSynonyms(es.juniper.www.webservice._2007.JP_JPCodeSynonym[] JPCodeSynonyms) {
        this.JPCodeSynonyms = JPCodeSynonyms;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ExtendedHotelInfo)) return false;
        JP_ExtendedHotelInfo other = (JP_ExtendedHotelInfo) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.areaID==null && other.getAreaID()==null) || 
             (this.areaID!=null &&
              this.areaID.equals(other.getAreaID()))) &&
            ((this.cityName==null && other.getCityName()==null) || 
             (this.cityName!=null &&
              this.cityName.equals(other.getCityName()))) &&
            ((this.countryName==null && other.getCountryName()==null) || 
             (this.countryName!=null &&
              this.countryName.equals(other.getCountryName()))) &&
            ((this.zipCode==null && other.getZipCode()==null) || 
             (this.zipCode!=null &&
              this.zipCode.equals(other.getZipCode()))) &&
            ((this.latitude==null && other.getLatitude()==null) || 
             (this.latitude!=null &&
              this.latitude.equals(other.getLatitude()))) &&
            ((this.longitude==null && other.getLongitude()==null) || 
             (this.longitude!=null &&
              this.longitude.equals(other.getLongitude()))) &&
            ((this.hotelCategory==null && other.getHotelCategory()==null) || 
             (this.hotelCategory!=null &&
              this.hotelCategory.equals(other.getHotelCategory()))) &&
            ((this.JPCodeSynonyms==null && other.getJPCodeSynonyms()==null) || 
             (this.JPCodeSynonyms!=null &&
              java.util.Arrays.equals(this.JPCodeSynonyms, other.getJPCodeSynonyms())));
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
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getAreaID() != null) {
            _hashCode += getAreaID().hashCode();
        }
        if (getCityName() != null) {
            _hashCode += getCityName().hashCode();
        }
        if (getCountryName() != null) {
            _hashCode += getCountryName().hashCode();
        }
        if (getZipCode() != null) {
            _hashCode += getZipCode().hashCode();
        }
        if (getLatitude() != null) {
            _hashCode += getLatitude().hashCode();
        }
        if (getLongitude() != null) {
            _hashCode += getLongitude().hashCode();
        }
        if (getHotelCategory() != null) {
            _hashCode += getHotelCategory().hashCode();
        }
        if (getJPCodeSynonyms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getJPCodeSynonyms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getJPCodeSynonyms(), i);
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
        new org.apache.axis.description.TypeDesc(JP_ExtendedHotelInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ExtendedHotelInfo"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("areaID");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AreaID"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CityName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zipCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ZipCode"));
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
        elemField.setFieldName("hotelCategory");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCategory"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("JPCodeSynonyms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPCodeSynonyms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_JPCodeSynonym"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPCodeSynonym"));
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
