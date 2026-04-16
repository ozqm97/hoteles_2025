/**
 * JPSOAP_HotelInventoryHotel.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_HotelInventoryHotel  implements java.io.Serializable {
    private java.lang.String name;

    private java.lang.String[] hotelCodesEncrypt;

    private es.juniper.www.webservice._2007.JPSOAP_IdTypeName category;

    private es.juniper.www.webservice._2007.JPSOAP_HotelInventoryDescription[] descriptions;

    private es.juniper.www.webservice._2007.JPSOAP_HotelInventoryAddress address;

    private es.juniper.www.webservice._2007.JPSOAP_HotelInventoryContactInfo contactInfo;

    private es.juniper.www.webservice._2007.JPSOAP_HotelInventoryRoomType[] roomTypes;

    private es.juniper.www.webservice._2007.JPSOAP_IdTypeIntName[] boards;

    private es.juniper.www.webservice._2007.JPSOAP_IdName[] directPaymentCardTypes;

    private es.juniper.www.webservice._2007.JPSOAP_Ages ages;

    private es.juniper.www.webservice._2007.JPSOAP_Image[] images;

    private es.juniper.www.webservice._2007.JP_MultiLanguageText[][] specialNotes;

    private java.lang.String hotelCode;  // attribute

    private java.lang.String hotelCodeEncrypt;  // attribute

    private java.lang.String JPCode;  // attribute

    private java.lang.String GIATACode;  // attribute

    private int minAge;  // attribute

    private java.lang.String currency;  // attribute

    private java.lang.String timeZone;  // attribute

    public JPSOAP_HotelInventoryHotel() {
    }

    public JPSOAP_HotelInventoryHotel(
           java.lang.String name,
           java.lang.String[] hotelCodesEncrypt,
           es.juniper.www.webservice._2007.JPSOAP_IdTypeName category,
           es.juniper.www.webservice._2007.JPSOAP_HotelInventoryDescription[] descriptions,
           es.juniper.www.webservice._2007.JPSOAP_HotelInventoryAddress address,
           es.juniper.www.webservice._2007.JPSOAP_HotelInventoryContactInfo contactInfo,
           es.juniper.www.webservice._2007.JPSOAP_HotelInventoryRoomType[] roomTypes,
           es.juniper.www.webservice._2007.JPSOAP_IdTypeIntName[] boards,
           es.juniper.www.webservice._2007.JPSOAP_IdName[] directPaymentCardTypes,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           es.juniper.www.webservice._2007.JPSOAP_Image[] images,
           es.juniper.www.webservice._2007.JP_MultiLanguageText[][] specialNotes,
           java.lang.String hotelCode,
           java.lang.String hotelCodeEncrypt,
           java.lang.String JPCode,
           java.lang.String GIATACode,
           int minAge,
           java.lang.String currency,
           java.lang.String timeZone) {
           this.name = name;
           this.hotelCodesEncrypt = hotelCodesEncrypt;
           this.category = category;
           this.descriptions = descriptions;
           this.address = address;
           this.contactInfo = contactInfo;
           this.roomTypes = roomTypes;
           this.boards = boards;
           this.directPaymentCardTypes = directPaymentCardTypes;
           this.ages = ages;
           this.images = images;
           this.specialNotes = specialNotes;
           this.hotelCode = hotelCode;
           this.hotelCodeEncrypt = hotelCodeEncrypt;
           this.JPCode = JPCode;
           this.GIATACode = GIATACode;
           this.minAge = minAge;
           this.currency = currency;
           this.timeZone = timeZone;
    }


    /**
     * Gets the name value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the hotelCodesEncrypt value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return hotelCodesEncrypt
     */
    public java.lang.String[] getHotelCodesEncrypt() {
        return hotelCodesEncrypt;
    }


    /**
     * Sets the hotelCodesEncrypt value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param hotelCodesEncrypt
     */
    public void setHotelCodesEncrypt(java.lang.String[] hotelCodesEncrypt) {
        this.hotelCodesEncrypt = hotelCodesEncrypt;
    }


    /**
     * Gets the category value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return category
     */
    public es.juniper.www.webservice._2007.JPSOAP_IdTypeName getCategory() {
        return category;
    }


    /**
     * Sets the category value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param category
     */
    public void setCategory(es.juniper.www.webservice._2007.JPSOAP_IdTypeName category) {
        this.category = category;
    }


    /**
     * Gets the descriptions value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return descriptions
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelInventoryDescription[] getDescriptions() {
        return descriptions;
    }


    /**
     * Sets the descriptions value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param descriptions
     */
    public void setDescriptions(es.juniper.www.webservice._2007.JPSOAP_HotelInventoryDescription[] descriptions) {
        this.descriptions = descriptions;
    }


    /**
     * Gets the address value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return address
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelInventoryAddress getAddress() {
        return address;
    }


    /**
     * Sets the address value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param address
     */
    public void setAddress(es.juniper.www.webservice._2007.JPSOAP_HotelInventoryAddress address) {
        this.address = address;
    }


    /**
     * Gets the contactInfo value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return contactInfo
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelInventoryContactInfo getContactInfo() {
        return contactInfo;
    }


    /**
     * Sets the contactInfo value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param contactInfo
     */
    public void setContactInfo(es.juniper.www.webservice._2007.JPSOAP_HotelInventoryContactInfo contactInfo) {
        this.contactInfo = contactInfo;
    }


    /**
     * Gets the roomTypes value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return roomTypes
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelInventoryRoomType[] getRoomTypes() {
        return roomTypes;
    }


    /**
     * Sets the roomTypes value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param roomTypes
     */
    public void setRoomTypes(es.juniper.www.webservice._2007.JPSOAP_HotelInventoryRoomType[] roomTypes) {
        this.roomTypes = roomTypes;
    }


    /**
     * Gets the boards value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return boards
     */
    public es.juniper.www.webservice._2007.JPSOAP_IdTypeIntName[] getBoards() {
        return boards;
    }


    /**
     * Sets the boards value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param boards
     */
    public void setBoards(es.juniper.www.webservice._2007.JPSOAP_IdTypeIntName[] boards) {
        this.boards = boards;
    }


    /**
     * Gets the directPaymentCardTypes value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return directPaymentCardTypes
     */
    public es.juniper.www.webservice._2007.JPSOAP_IdName[] getDirectPaymentCardTypes() {
        return directPaymentCardTypes;
    }


    /**
     * Sets the directPaymentCardTypes value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param directPaymentCardTypes
     */
    public void setDirectPaymentCardTypes(es.juniper.www.webservice._2007.JPSOAP_IdName[] directPaymentCardTypes) {
        this.directPaymentCardTypes = directPaymentCardTypes;
    }


    /**
     * Gets the ages value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return ages
     */
    public es.juniper.www.webservice._2007.JPSOAP_Ages getAges() {
        return ages;
    }


    /**
     * Sets the ages value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param ages
     */
    public void setAges(es.juniper.www.webservice._2007.JPSOAP_Ages ages) {
        this.ages = ages;
    }


    /**
     * Gets the images value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return images
     */
    public es.juniper.www.webservice._2007.JPSOAP_Image[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param images
     */
    public void setImages(es.juniper.www.webservice._2007.JPSOAP_Image[] images) {
        this.images = images;
    }


    /**
     * Gets the specialNotes value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return specialNotes
     */
    public es.juniper.www.webservice._2007.JP_MultiLanguageText[][] getSpecialNotes() {
        return specialNotes;
    }


    /**
     * Sets the specialNotes value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param specialNotes
     */
    public void setSpecialNotes(es.juniper.www.webservice._2007.JP_MultiLanguageText[][] specialNotes) {
        this.specialNotes = specialNotes;
    }


    /**
     * Gets the hotelCode value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return hotelCode
     */
    public java.lang.String getHotelCode() {
        return hotelCode;
    }


    /**
     * Sets the hotelCode value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param hotelCode
     */
    public void setHotelCode(java.lang.String hotelCode) {
        this.hotelCode = hotelCode;
    }


    /**
     * Gets the hotelCodeEncrypt value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return hotelCodeEncrypt
     */
    public java.lang.String getHotelCodeEncrypt() {
        return hotelCodeEncrypt;
    }


    /**
     * Sets the hotelCodeEncrypt value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param hotelCodeEncrypt
     */
    public void setHotelCodeEncrypt(java.lang.String hotelCodeEncrypt) {
        this.hotelCodeEncrypt = hotelCodeEncrypt;
    }


    /**
     * Gets the JPCode value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return JPCode
     */
    public java.lang.String getJPCode() {
        return JPCode;
    }


    /**
     * Sets the JPCode value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param JPCode
     */
    public void setJPCode(java.lang.String JPCode) {
        this.JPCode = JPCode;
    }


    /**
     * Gets the GIATACode value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return GIATACode
     */
    public java.lang.String getGIATACode() {
        return GIATACode;
    }


    /**
     * Sets the GIATACode value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param GIATACode
     */
    public void setGIATACode(java.lang.String GIATACode) {
        this.GIATACode = GIATACode;
    }


    /**
     * Gets the minAge value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return minAge
     */
    public int getMinAge() {
        return minAge;
    }


    /**
     * Sets the minAge value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param minAge
     */
    public void setMinAge(int minAge) {
        this.minAge = minAge;
    }


    /**
     * Gets the currency value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the timeZone value for this JPSOAP_HotelInventoryHotel.
     * 
     * @return timeZone
     */
    public java.lang.String getTimeZone() {
        return timeZone;
    }


    /**
     * Sets the timeZone value for this JPSOAP_HotelInventoryHotel.
     * 
     * @param timeZone
     */
    public void setTimeZone(java.lang.String timeZone) {
        this.timeZone = timeZone;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_HotelInventoryHotel)) return false;
        JPSOAP_HotelInventoryHotel other = (JPSOAP_HotelInventoryHotel) obj;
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
            ((this.hotelCodesEncrypt==null && other.getHotelCodesEncrypt()==null) || 
             (this.hotelCodesEncrypt!=null &&
              java.util.Arrays.equals(this.hotelCodesEncrypt, other.getHotelCodesEncrypt()))) &&
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            ((this.descriptions==null && other.getDescriptions()==null) || 
             (this.descriptions!=null &&
              java.util.Arrays.equals(this.descriptions, other.getDescriptions()))) &&
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.contactInfo==null && other.getContactInfo()==null) || 
             (this.contactInfo!=null &&
              this.contactInfo.equals(other.getContactInfo()))) &&
            ((this.roomTypes==null && other.getRoomTypes()==null) || 
             (this.roomTypes!=null &&
              java.util.Arrays.equals(this.roomTypes, other.getRoomTypes()))) &&
            ((this.boards==null && other.getBoards()==null) || 
             (this.boards!=null &&
              java.util.Arrays.equals(this.boards, other.getBoards()))) &&
            ((this.directPaymentCardTypes==null && other.getDirectPaymentCardTypes()==null) || 
             (this.directPaymentCardTypes!=null &&
              java.util.Arrays.equals(this.directPaymentCardTypes, other.getDirectPaymentCardTypes()))) &&
            ((this.ages==null && other.getAges()==null) || 
             (this.ages!=null &&
              this.ages.equals(other.getAges()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.specialNotes==null && other.getSpecialNotes()==null) || 
             (this.specialNotes!=null &&
              java.util.Arrays.equals(this.specialNotes, other.getSpecialNotes()))) &&
            ((this.hotelCode==null && other.getHotelCode()==null) || 
             (this.hotelCode!=null &&
              this.hotelCode.equals(other.getHotelCode()))) &&
            ((this.hotelCodeEncrypt==null && other.getHotelCodeEncrypt()==null) || 
             (this.hotelCodeEncrypt!=null &&
              this.hotelCodeEncrypt.equals(other.getHotelCodeEncrypt()))) &&
            ((this.JPCode==null && other.getJPCode()==null) || 
             (this.JPCode!=null &&
              this.JPCode.equals(other.getJPCode()))) &&
            ((this.GIATACode==null && other.getGIATACode()==null) || 
             (this.GIATACode!=null &&
              this.GIATACode.equals(other.getGIATACode()))) &&
            this.minAge == other.getMinAge() &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            ((this.timeZone==null && other.getTimeZone()==null) || 
             (this.timeZone!=null &&
              this.timeZone.equals(other.getTimeZone())));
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
        if (getHotelCodesEncrypt() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelCodesEncrypt());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelCodesEncrypt(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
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
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getContactInfo() != null) {
            _hashCode += getContactInfo().hashCode();
        }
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
        if (getDirectPaymentCardTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDirectPaymentCardTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDirectPaymentCardTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAges() != null) {
            _hashCode += getAges().hashCode();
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
        if (getSpecialNotes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSpecialNotes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSpecialNotes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelCode() != null) {
            _hashCode += getHotelCode().hashCode();
        }
        if (getHotelCodeEncrypt() != null) {
            _hashCode += getHotelCodeEncrypt().hashCode();
        }
        if (getJPCode() != null) {
            _hashCode += getJPCode().hashCode();
        }
        if (getGIATACode() != null) {
            _hashCode += getGIATACode().hashCode();
        }
        _hashCode += getMinAge();
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        if (getTimeZone() != null) {
            _hashCode += getTimeZone().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_HotelInventoryHotel.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryHotel"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hotelCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HotelCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hotelCodeEncrypt");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HotelCodeEncrypt"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("JPCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JPCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("GIATACode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "GIATACode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minAge");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinAge"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("currency");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Currency"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("timeZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TimeZone"));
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
        elemField.setFieldName("hotelCodesEncrypt");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCodesEncrypt"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Code"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("category");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Category"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdTypeName"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("descriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Descriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryDescription"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryAddress"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contactInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ContactInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryContactInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryRoomType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RoomType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("boards");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Boards"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdTypeIntName"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Board"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("directPaymentCardTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DirectPaymentCardTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_IdName"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DirectPaymentCardType"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Ages"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Image"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("specialNotes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SpecialNotes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">ArrayOfJPSOAP_HotelInventorySpecialNotesNote>Note"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Note"));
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
