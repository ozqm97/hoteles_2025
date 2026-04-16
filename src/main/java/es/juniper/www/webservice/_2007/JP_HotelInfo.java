/**
 * JP_HotelInfo.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelInfo  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String description;

    private java.lang.String[] images;

    private es.juniper.www.webservice._2007.JP_HotelChain hotelChain;

    private es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory;

    private es.juniper.www.webservice._2007.JP_HotelType hotelType;

    private es.juniper.www.webservice._2007.JP_PropertyType propertyType;

    private es.juniper.www.webservice._2007.JP_LabelType label;

    private java.lang.String address;

    private java.lang.String latitude;

    private java.lang.String longitude;

    private java.lang.String deepLink;

    private es.juniper.www.webservice._2007.JP_ContentProvider[] contentProviders;

    private es.juniper.www.webservice._2007.JP_HotelTimeInformation timeInformation;

    public JP_HotelInfo() {
    }

    public JP_HotelInfo(
           java.lang.String name,
           java.lang.String description,
           java.lang.String[] images,
           es.juniper.www.webservice._2007.JP_HotelChain hotelChain,
           es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory,
           es.juniper.www.webservice._2007.JP_HotelType hotelType,
           es.juniper.www.webservice._2007.JP_PropertyType propertyType,
           es.juniper.www.webservice._2007.JP_LabelType label,
           java.lang.String address,
           java.lang.String latitude,
           java.lang.String longitude,
           java.lang.String deepLink,
           es.juniper.www.webservice._2007.JP_ContentProvider[] contentProviders,
           es.juniper.www.webservice._2007.JP_HotelTimeInformation timeInformation) {
           this.name = name;
           this.description = description;
           this.images = images;
           this.hotelChain = hotelChain;
           this.hotelCategory = hotelCategory;
           this.hotelType = hotelType;
           this.propertyType = propertyType;
           this.label = label;
           this.address = address;
           this.latitude = latitude;
           this.longitude = longitude;
           this.deepLink = deepLink;
           this.contentProviders = contentProviders;
           this.timeInformation = timeInformation;
    }


    /**
     * Gets the name value for this JP_HotelInfo.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_HotelInfo.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the description value for this JP_HotelInfo.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_HotelInfo.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the images value for this JP_HotelInfo.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_HotelInfo.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the hotelChain value for this JP_HotelInfo.
     * 
     * @return hotelChain
     */
    public es.juniper.www.webservice._2007.JP_HotelChain getHotelChain() {
        return hotelChain;
    }


    /**
     * Sets the hotelChain value for this JP_HotelInfo.
     * 
     * @param hotelChain
     */
    public void setHotelChain(es.juniper.www.webservice._2007.JP_HotelChain hotelChain) {
        this.hotelChain = hotelChain;
    }


    /**
     * Gets the hotelCategory value for this JP_HotelInfo.
     * 
     * @return hotelCategory
     */
    public es.juniper.www.webservice._2007.JP_HotelCategory getHotelCategory() {
        return hotelCategory;
    }


    /**
     * Sets the hotelCategory value for this JP_HotelInfo.
     * 
     * @param hotelCategory
     */
    public void setHotelCategory(es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory) {
        this.hotelCategory = hotelCategory;
    }


    /**
     * Gets the hotelType value for this JP_HotelInfo.
     * 
     * @return hotelType
     */
    public es.juniper.www.webservice._2007.JP_HotelType getHotelType() {
        return hotelType;
    }


    /**
     * Sets the hotelType value for this JP_HotelInfo.
     * 
     * @param hotelType
     */
    public void setHotelType(es.juniper.www.webservice._2007.JP_HotelType hotelType) {
        this.hotelType = hotelType;
    }


    /**
     * Gets the propertyType value for this JP_HotelInfo.
     * 
     * @return propertyType
     */
    public es.juniper.www.webservice._2007.JP_PropertyType getPropertyType() {
        return propertyType;
    }


    /**
     * Sets the propertyType value for this JP_HotelInfo.
     * 
     * @param propertyType
     */
    public void setPropertyType(es.juniper.www.webservice._2007.JP_PropertyType propertyType) {
        this.propertyType = propertyType;
    }


    /**
     * Gets the label value for this JP_HotelInfo.
     * 
     * @return label
     */
    public es.juniper.www.webservice._2007.JP_LabelType getLabel() {
        return label;
    }


    /**
     * Sets the label value for this JP_HotelInfo.
     * 
     * @param label
     */
    public void setLabel(es.juniper.www.webservice._2007.JP_LabelType label) {
        this.label = label;
    }


    /**
     * Gets the address value for this JP_HotelInfo.
     * 
     * @return address
     */
    public java.lang.String getAddress() {
        return address;
    }


    /**
     * Sets the address value for this JP_HotelInfo.
     * 
     * @param address
     */
    public void setAddress(java.lang.String address) {
        this.address = address;
    }


    /**
     * Gets the latitude value for this JP_HotelInfo.
     * 
     * @return latitude
     */
    public java.lang.String getLatitude() {
        return latitude;
    }


    /**
     * Sets the latitude value for this JP_HotelInfo.
     * 
     * @param latitude
     */
    public void setLatitude(java.lang.String latitude) {
        this.latitude = latitude;
    }


    /**
     * Gets the longitude value for this JP_HotelInfo.
     * 
     * @return longitude
     */
    public java.lang.String getLongitude() {
        return longitude;
    }


    /**
     * Sets the longitude value for this JP_HotelInfo.
     * 
     * @param longitude
     */
    public void setLongitude(java.lang.String longitude) {
        this.longitude = longitude;
    }


    /**
     * Gets the deepLink value for this JP_HotelInfo.
     * 
     * @return deepLink
     */
    public java.lang.String getDeepLink() {
        return deepLink;
    }


    /**
     * Sets the deepLink value for this JP_HotelInfo.
     * 
     * @param deepLink
     */
    public void setDeepLink(java.lang.String deepLink) {
        this.deepLink = deepLink;
    }


    /**
     * Gets the contentProviders value for this JP_HotelInfo.
     * 
     * @return contentProviders
     */
    public es.juniper.www.webservice._2007.JP_ContentProvider[] getContentProviders() {
        return contentProviders;
    }


    /**
     * Sets the contentProviders value for this JP_HotelInfo.
     * 
     * @param contentProviders
     */
    public void setContentProviders(es.juniper.www.webservice._2007.JP_ContentProvider[] contentProviders) {
        this.contentProviders = contentProviders;
    }


    /**
     * Gets the timeInformation value for this JP_HotelInfo.
     * 
     * @return timeInformation
     */
    public es.juniper.www.webservice._2007.JP_HotelTimeInformation getTimeInformation() {
        return timeInformation;
    }


    /**
     * Sets the timeInformation value for this JP_HotelInfo.
     * 
     * @param timeInformation
     */
    public void setTimeInformation(es.juniper.www.webservice._2007.JP_HotelTimeInformation timeInformation) {
        this.timeInformation = timeInformation;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelInfo)) return false;
        JP_HotelInfo other = (JP_HotelInfo) obj;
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
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.hotelChain==null && other.getHotelChain()==null) || 
             (this.hotelChain!=null &&
              this.hotelChain.equals(other.getHotelChain()))) &&
            ((this.hotelCategory==null && other.getHotelCategory()==null) || 
             (this.hotelCategory!=null &&
              this.hotelCategory.equals(other.getHotelCategory()))) &&
            ((this.hotelType==null && other.getHotelType()==null) || 
             (this.hotelType!=null &&
              this.hotelType.equals(other.getHotelType()))) &&
            ((this.propertyType==null && other.getPropertyType()==null) || 
             (this.propertyType!=null &&
              this.propertyType.equals(other.getPropertyType()))) &&
            ((this.label==null && other.getLabel()==null) || 
             (this.label!=null &&
              this.label.equals(other.getLabel()))) &&
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.latitude==null && other.getLatitude()==null) || 
             (this.latitude!=null &&
              this.latitude.equals(other.getLatitude()))) &&
            ((this.longitude==null && other.getLongitude()==null) || 
             (this.longitude!=null &&
              this.longitude.equals(other.getLongitude()))) &&
            ((this.deepLink==null && other.getDeepLink()==null) || 
             (this.deepLink!=null &&
              this.deepLink.equals(other.getDeepLink()))) &&
            ((this.contentProviders==null && other.getContentProviders()==null) || 
             (this.contentProviders!=null &&
              java.util.Arrays.equals(this.contentProviders, other.getContentProviders()))) &&
            ((this.timeInformation==null && other.getTimeInformation()==null) || 
             (this.timeInformation!=null &&
              this.timeInformation.equals(other.getTimeInformation())));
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
        if (getHotelChain() != null) {
            _hashCode += getHotelChain().hashCode();
        }
        if (getHotelCategory() != null) {
            _hashCode += getHotelCategory().hashCode();
        }
        if (getHotelType() != null) {
            _hashCode += getHotelType().hashCode();
        }
        if (getPropertyType() != null) {
            _hashCode += getPropertyType().hashCode();
        }
        if (getLabel() != null) {
            _hashCode += getLabel().hashCode();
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
        if (getDeepLink() != null) {
            _hashCode += getDeepLink().hashCode();
        }
        if (getContentProviders() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getContentProviders());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getContentProviders(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTimeInformation() != null) {
            _hashCode += getTimeInformation().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelInfo.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInfo"));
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
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelChain");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelChain"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelChain"));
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
        elemField.setFieldName("hotelType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("propertyType");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PropertyType"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PropertyType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("label");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Label"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_LabelType"));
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
        elemField.setFieldName("deepLink");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DeepLink"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contentProviders");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentProviders"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContentProvider"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContentProvider"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("timeInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TimeInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelTimeInformation"));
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
