/**
 * JP_HotelContent.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelContent  implements java.io.Serializable {
    private java.lang.String hotelName;

    private java.lang.String externalCode;

    private es.juniper.www.webservice._2007.JP_Zone zone;

    private es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory;

    private es.juniper.www.webservice._2007.JP_HotelType hotelType;

    private es.juniper.www.webservice._2007.JP_LabelType label;

    private es.juniper.www.webservice._2007.JP_SegmentHotel segmentHotel;

    private es.juniper.www.webservice._2007.JP_AddressType address;

    private es.juniper.www.webservice._2007.JP_ContactInfo contactInfo;

    private es.juniper.www.webservice._2007.JP_ImageLong[] images;

    private es.juniper.www.webservice._2007.JP_Description[] descriptions;

    private es.juniper.www.webservice._2007.JP_Feature[] features;

    private es.juniper.www.webservice._2007.JP_PointOfInterest[] pointsOfInterest;

    private es.juniper.www.webservice._2007.JP_ContentProvider[] contentProviders;

    private es.juniper.www.webservice._2007.JP_HotelTimeInformation timeInformation;

    private es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms;

    private es.juniper.www.webservice._2007.JP_RoomInfo[] JPRooms;

    private es.juniper.www.webservice._2007.JP_JPCodeSynonym[] JPCodeSynonyms;

    private java.lang.String code;  // attribute

    private java.lang.String JPCode;  // attribute

    private java.lang.String giataCode;  // attribute

    public JP_HotelContent() {
    }

    public JP_HotelContent(
           java.lang.String hotelName,
           java.lang.String externalCode,
           es.juniper.www.webservice._2007.JP_Zone zone,
           es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory,
           es.juniper.www.webservice._2007.JP_HotelType hotelType,
           es.juniper.www.webservice._2007.JP_LabelType label,
           es.juniper.www.webservice._2007.JP_SegmentHotel segmentHotel,
           es.juniper.www.webservice._2007.JP_AddressType address,
           es.juniper.www.webservice._2007.JP_ContactInfo contactInfo,
           es.juniper.www.webservice._2007.JP_ImageLong[] images,
           es.juniper.www.webservice._2007.JP_Description[] descriptions,
           es.juniper.www.webservice._2007.JP_Feature[] features,
           es.juniper.www.webservice._2007.JP_PointOfInterest[] pointsOfInterest,
           es.juniper.www.webservice._2007.JP_ContentProvider[] contentProviders,
           es.juniper.www.webservice._2007.JP_HotelTimeInformation timeInformation,
           es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms,
           es.juniper.www.webservice._2007.JP_RoomInfo[] JPRooms,
           es.juniper.www.webservice._2007.JP_JPCodeSynonym[] JPCodeSynonyms,
           java.lang.String code,
           java.lang.String JPCode,
           java.lang.String giataCode) {
           this.hotelName = hotelName;
           this.externalCode = externalCode;
           this.zone = zone;
           this.hotelCategory = hotelCategory;
           this.hotelType = hotelType;
           this.label = label;
           this.segmentHotel = segmentHotel;
           this.address = address;
           this.contactInfo = contactInfo;
           this.images = images;
           this.descriptions = descriptions;
           this.features = features;
           this.pointsOfInterest = pointsOfInterest;
           this.contentProviders = contentProviders;
           this.timeInformation = timeInformation;
           this.hotelRooms = hotelRooms;
           this.JPRooms = JPRooms;
           this.JPCodeSynonyms = JPCodeSynonyms;
           this.code = code;
           this.JPCode = JPCode;
           this.giataCode = giataCode;
    }


    /**
     * Gets the hotelName value for this JP_HotelContent.
     * 
     * @return hotelName
     */
    public java.lang.String getHotelName() {
        return hotelName;
    }


    /**
     * Sets the hotelName value for this JP_HotelContent.
     * 
     * @param hotelName
     */
    public void setHotelName(java.lang.String hotelName) {
        this.hotelName = hotelName;
    }


    /**
     * Gets the externalCode value for this JP_HotelContent.
     * 
     * @return externalCode
     */
    public java.lang.String getExternalCode() {
        return externalCode;
    }


    /**
     * Sets the externalCode value for this JP_HotelContent.
     * 
     * @param externalCode
     */
    public void setExternalCode(java.lang.String externalCode) {
        this.externalCode = externalCode;
    }


    /**
     * Gets the zone value for this JP_HotelContent.
     * 
     * @return zone
     */
    public es.juniper.www.webservice._2007.JP_Zone getZone() {
        return zone;
    }


    /**
     * Sets the zone value for this JP_HotelContent.
     * 
     * @param zone
     */
    public void setZone(es.juniper.www.webservice._2007.JP_Zone zone) {
        this.zone = zone;
    }


    /**
     * Gets the hotelCategory value for this JP_HotelContent.
     * 
     * @return hotelCategory
     */
    public es.juniper.www.webservice._2007.JP_HotelCategory getHotelCategory() {
        return hotelCategory;
    }


    /**
     * Sets the hotelCategory value for this JP_HotelContent.
     * 
     * @param hotelCategory
     */
    public void setHotelCategory(es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory) {
        this.hotelCategory = hotelCategory;
    }


    /**
     * Gets the hotelType value for this JP_HotelContent.
     * 
     * @return hotelType
     */
    public es.juniper.www.webservice._2007.JP_HotelType getHotelType() {
        return hotelType;
    }


    /**
     * Sets the hotelType value for this JP_HotelContent.
     * 
     * @param hotelType
     */
    public void setHotelType(es.juniper.www.webservice._2007.JP_HotelType hotelType) {
        this.hotelType = hotelType;
    }


    /**
     * Gets the label value for this JP_HotelContent.
     * 
     * @return label
     */
    public es.juniper.www.webservice._2007.JP_LabelType getLabel() {
        return label;
    }


    /**
     * Sets the label value for this JP_HotelContent.
     * 
     * @param label
     */
    public void setLabel(es.juniper.www.webservice._2007.JP_LabelType label) {
        this.label = label;
    }


    /**
     * Gets the segmentHotel value for this JP_HotelContent.
     * 
     * @return segmentHotel
     */
    public es.juniper.www.webservice._2007.JP_SegmentHotel getSegmentHotel() {
        return segmentHotel;
    }


    /**
     * Sets the segmentHotel value for this JP_HotelContent.
     * 
     * @param segmentHotel
     */
    public void setSegmentHotel(es.juniper.www.webservice._2007.JP_SegmentHotel segmentHotel) {
        this.segmentHotel = segmentHotel;
    }


    /**
     * Gets the address value for this JP_HotelContent.
     * 
     * @return address
     */
    public es.juniper.www.webservice._2007.JP_AddressType getAddress() {
        return address;
    }


    /**
     * Sets the address value for this JP_HotelContent.
     * 
     * @param address
     */
    public void setAddress(es.juniper.www.webservice._2007.JP_AddressType address) {
        this.address = address;
    }


    /**
     * Gets the contactInfo value for this JP_HotelContent.
     * 
     * @return contactInfo
     */
    public es.juniper.www.webservice._2007.JP_ContactInfo getContactInfo() {
        return contactInfo;
    }


    /**
     * Sets the contactInfo value for this JP_HotelContent.
     * 
     * @param contactInfo
     */
    public void setContactInfo(es.juniper.www.webservice._2007.JP_ContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }


    /**
     * Gets the images value for this JP_HotelContent.
     * 
     * @return images
     */
    public es.juniper.www.webservice._2007.JP_ImageLong[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_HotelContent.
     * 
     * @param images
     */
    public void setImages(es.juniper.www.webservice._2007.JP_ImageLong[] images) {
        this.images = images;
    }


    /**
     * Gets the descriptions value for this JP_HotelContent.
     * 
     * @return descriptions
     */
    public es.juniper.www.webservice._2007.JP_Description[] getDescriptions() {
        return descriptions;
    }


    /**
     * Sets the descriptions value for this JP_HotelContent.
     * 
     * @param descriptions
     */
    public void setDescriptions(es.juniper.www.webservice._2007.JP_Description[] descriptions) {
        this.descriptions = descriptions;
    }


    /**
     * Gets the features value for this JP_HotelContent.
     * 
     * @return features
     */
    public es.juniper.www.webservice._2007.JP_Feature[] getFeatures() {
        return features;
    }


    /**
     * Sets the features value for this JP_HotelContent.
     * 
     * @param features
     */
    public void setFeatures(es.juniper.www.webservice._2007.JP_Feature[] features) {
        this.features = features;
    }


    /**
     * Gets the pointsOfInterest value for this JP_HotelContent.
     * 
     * @return pointsOfInterest
     */
    public es.juniper.www.webservice._2007.JP_PointOfInterest[] getPointsOfInterest() {
        return pointsOfInterest;
    }


    /**
     * Sets the pointsOfInterest value for this JP_HotelContent.
     * 
     * @param pointsOfInterest
     */
    public void setPointsOfInterest(es.juniper.www.webservice._2007.JP_PointOfInterest[] pointsOfInterest) {
        this.pointsOfInterest = pointsOfInterest;
    }


    /**
     * Gets the contentProviders value for this JP_HotelContent.
     * 
     * @return contentProviders
     */
    public es.juniper.www.webservice._2007.JP_ContentProvider[] getContentProviders() {
        return contentProviders;
    }


    /**
     * Sets the contentProviders value for this JP_HotelContent.
     * 
     * @param contentProviders
     */
    public void setContentProviders(es.juniper.www.webservice._2007.JP_ContentProvider[] contentProviders) {
        this.contentProviders = contentProviders;
    }


    /**
     * Gets the timeInformation value for this JP_HotelContent.
     * 
     * @return timeInformation
     */
    public es.juniper.www.webservice._2007.JP_HotelTimeInformation getTimeInformation() {
        return timeInformation;
    }


    /**
     * Sets the timeInformation value for this JP_HotelContent.
     * 
     * @param timeInformation
     */
    public void setTimeInformation(es.juniper.www.webservice._2007.JP_HotelTimeInformation timeInformation) {
        this.timeInformation = timeInformation;
    }


    /**
     * Gets the hotelRooms value for this JP_HotelContent.
     * 
     * @return hotelRooms
     */
    public es.juniper.www.webservice._2007.JP_HotelRoom[] getHotelRooms() {
        return hotelRooms;
    }


    /**
     * Sets the hotelRooms value for this JP_HotelContent.
     * 
     * @param hotelRooms
     */
    public void setHotelRooms(es.juniper.www.webservice._2007.JP_HotelRoom[] hotelRooms) {
        this.hotelRooms = hotelRooms;
    }


    /**
     * Gets the JPRooms value for this JP_HotelContent.
     * 
     * @return JPRooms
     */
    public es.juniper.www.webservice._2007.JP_RoomInfo[] getJPRooms() {
        return JPRooms;
    }


    /**
     * Sets the JPRooms value for this JP_HotelContent.
     * 
     * @param JPRooms
     */
    public void setJPRooms(es.juniper.www.webservice._2007.JP_RoomInfo[] JPRooms) {
        this.JPRooms = JPRooms;
    }


    /**
     * Gets the JPCodeSynonyms value for this JP_HotelContent.
     * 
     * @return JPCodeSynonyms
     */
    public es.juniper.www.webservice._2007.JP_JPCodeSynonym[] getJPCodeSynonyms() {
        return JPCodeSynonyms;
    }


    /**
     * Sets the JPCodeSynonyms value for this JP_HotelContent.
     * 
     * @param JPCodeSynonyms
     */
    public void setJPCodeSynonyms(es.juniper.www.webservice._2007.JP_JPCodeSynonym[] JPCodeSynonyms) {
        this.JPCodeSynonyms = JPCodeSynonyms;
    }


    /**
     * Gets the code value for this JP_HotelContent.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_HotelContent.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the JPCode value for this JP_HotelContent.
     * 
     * @return JPCode
     */
    public java.lang.String getJPCode() {
        return JPCode;
    }


    /**
     * Sets the JPCode value for this JP_HotelContent.
     * 
     * @param JPCode
     */
    public void setJPCode(java.lang.String JPCode) {
        this.JPCode = JPCode;
    }


    /**
     * Gets the giataCode value for this JP_HotelContent.
     * 
     * @return giataCode
     */
    public java.lang.String getGiataCode() {
        return giataCode;
    }


    /**
     * Sets the giataCode value for this JP_HotelContent.
     * 
     * @param giataCode
     */
    public void setGiataCode(java.lang.String giataCode) {
        this.giataCode = giataCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelContent)) return false;
        JP_HotelContent other = (JP_HotelContent) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelName==null && other.getHotelName()==null) || 
             (this.hotelName!=null &&
              this.hotelName.equals(other.getHotelName()))) &&
            ((this.externalCode==null && other.getExternalCode()==null) || 
             (this.externalCode!=null &&
              this.externalCode.equals(other.getExternalCode()))) &&
            ((this.zone==null && other.getZone()==null) || 
             (this.zone!=null &&
              this.zone.equals(other.getZone()))) &&
            ((this.hotelCategory==null && other.getHotelCategory()==null) || 
             (this.hotelCategory!=null &&
              this.hotelCategory.equals(other.getHotelCategory()))) &&
            ((this.hotelType==null && other.getHotelType()==null) || 
             (this.hotelType!=null &&
              this.hotelType.equals(other.getHotelType()))) &&
            ((this.label==null && other.getLabel()==null) || 
             (this.label!=null &&
              this.label.equals(other.getLabel()))) &&
            ((this.segmentHotel==null && other.getSegmentHotel()==null) || 
             (this.segmentHotel!=null &&
              this.segmentHotel.equals(other.getSegmentHotel()))) &&
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.contactInfo==null && other.getContactInfo()==null) || 
             (this.contactInfo!=null &&
              this.contactInfo.equals(other.getContactInfo()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.descriptions==null && other.getDescriptions()==null) || 
             (this.descriptions!=null &&
              java.util.Arrays.equals(this.descriptions, other.getDescriptions()))) &&
            ((this.features==null && other.getFeatures()==null) || 
             (this.features!=null &&
              java.util.Arrays.equals(this.features, other.getFeatures()))) &&
            ((this.pointsOfInterest==null && other.getPointsOfInterest()==null) || 
             (this.pointsOfInterest!=null &&
              java.util.Arrays.equals(this.pointsOfInterest, other.getPointsOfInterest()))) &&
            ((this.contentProviders==null && other.getContentProviders()==null) || 
             (this.contentProviders!=null &&
              java.util.Arrays.equals(this.contentProviders, other.getContentProviders()))) &&
            ((this.timeInformation==null && other.getTimeInformation()==null) || 
             (this.timeInformation!=null &&
              this.timeInformation.equals(other.getTimeInformation()))) &&
            ((this.hotelRooms==null && other.getHotelRooms()==null) || 
             (this.hotelRooms!=null &&
              java.util.Arrays.equals(this.hotelRooms, other.getHotelRooms()))) &&
            ((this.JPRooms==null && other.getJPRooms()==null) || 
             (this.JPRooms!=null &&
              java.util.Arrays.equals(this.JPRooms, other.getJPRooms()))) &&
            ((this.JPCodeSynonyms==null && other.getJPCodeSynonyms()==null) || 
             (this.JPCodeSynonyms!=null &&
              java.util.Arrays.equals(this.JPCodeSynonyms, other.getJPCodeSynonyms()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.JPCode==null && other.getJPCode()==null) || 
             (this.JPCode!=null &&
              this.JPCode.equals(other.getJPCode()))) &&
            ((this.giataCode==null && other.getGiataCode()==null) || 
             (this.giataCode!=null &&
              this.giataCode.equals(other.getGiataCode())));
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
        if (getHotelName() != null) {
            _hashCode += getHotelName().hashCode();
        }
        if (getExternalCode() != null) {
            _hashCode += getExternalCode().hashCode();
        }
        if (getZone() != null) {
            _hashCode += getZone().hashCode();
        }
        if (getHotelCategory() != null) {
            _hashCode += getHotelCategory().hashCode();
        }
        if (getHotelType() != null) {
            _hashCode += getHotelType().hashCode();
        }
        if (getLabel() != null) {
            _hashCode += getLabel().hashCode();
        }
        if (getSegmentHotel() != null) {
            _hashCode += getSegmentHotel().hashCode();
        }
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getContactInfo() != null) {
            _hashCode += getContactInfo().hashCode();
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
        if (getDescriptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDescriptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDescriptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFeatures() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFeatures());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFeatures(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPointsOfInterest() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPointsOfInterest());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPointsOfInterest(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getHotelRooms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelRooms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelRooms(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getJPRooms() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getJPRooms());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getJPRooms(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getJPCode() != null) {
            _hashCode += getJPCode().hashCode();
        }
        if (getGiataCode() != null) {
            _hashCode += getGiataCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelContent.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelContent"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("giataCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "GiataCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalCode"));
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
        elemField.setFieldName("label");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Label"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_LabelType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("segmentHotel");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SegmentHotel"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SegmentHotel"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AddressType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contactInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContactInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ContactInfo"));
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
        elemField.setFieldName("descriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Descriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Description"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("features");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Features"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Feature"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Feature"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pointsOfInterest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PointsOfInterest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PointOfInterest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PointOfInterest"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelRooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRoom"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRoom"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("JPRooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPRooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RoomInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPRoom"));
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
