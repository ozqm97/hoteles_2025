/**
 * HotelR.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class HotelR  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private java.lang.String hotelPath;

    private java.lang.String thumbnailUrl;

    private java.lang.String shortDescription;

    private org.tempuri.Service[] activities;

    private org.tempuri.HotelAllInclusive allInclusive;

    private org.tempuri.Facilities[] bars;

    private java.lang.String checkIn;

    private java.lang.String checkOut;

    private int totalRooms;

    private org.tempuri.Comfort[] facilities;

    private java.lang.String image;

    private org.tempuri.Facilities[] restaurants;

    private org.tempuri.Facilities[] clubs;

    private org.tempuri.Chain[] chains;

    private org.tempuri.Chain chain;

    public HotelR() {
    }

    public HotelR(
           int id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String hotelPath,
           java.lang.String thumbnailUrl,
           java.lang.String shortDescription,
           org.tempuri.Service[] activities,
           org.tempuri.HotelAllInclusive allInclusive,
           org.tempuri.Facilities[] bars,
           java.lang.String checkIn,
           java.lang.String checkOut,
           int totalRooms,
           org.tempuri.Comfort[] facilities,
           java.lang.String image,
           org.tempuri.Facilities[] restaurants,
           org.tempuri.Facilities[] clubs,
           org.tempuri.Chain[] chains,
           org.tempuri.Chain chain) {
        super(
            id,
            name,
            description);
        this.hotelPath = hotelPath;
        this.thumbnailUrl = thumbnailUrl;
        this.shortDescription = shortDescription;
        this.activities = activities;
        this.allInclusive = allInclusive;
        this.bars = bars;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
        this.totalRooms = totalRooms;
        this.facilities = facilities;
        this.image = image;
        this.restaurants = restaurants;
        this.clubs = clubs;
        this.chains = chains;
        this.chain = chain;
    }


    /**
     * Gets the hotelPath value for this HotelR.
     * 
     * @return hotelPath
     */
    public java.lang.String getHotelPath() {
        return hotelPath;
    }


    /**
     * Sets the hotelPath value for this HotelR.
     * 
     * @param hotelPath
     */
    public void setHotelPath(java.lang.String hotelPath) {
        this.hotelPath = hotelPath;
    }


    /**
     * Gets the thumbnailUrl value for this HotelR.
     * 
     * @return thumbnailUrl
     */
    public java.lang.String getThumbnailUrl() {
        return thumbnailUrl;
    }


    /**
     * Sets the thumbnailUrl value for this HotelR.
     * 
     * @param thumbnailUrl
     */
    public void setThumbnailUrl(java.lang.String thumbnailUrl) {
        this.thumbnailUrl = thumbnailUrl;
    }


    /**
     * Gets the shortDescription value for this HotelR.
     * 
     * @return shortDescription
     */
    public java.lang.String getShortDescription() {
        return shortDescription;
    }


    /**
     * Sets the shortDescription value for this HotelR.
     * 
     * @param shortDescription
     */
    public void setShortDescription(java.lang.String shortDescription) {
        this.shortDescription = shortDescription;
    }


    /**
     * Gets the activities value for this HotelR.
     * 
     * @return activities
     */
    public org.tempuri.Service[] getActivities() {
        return activities;
    }


    /**
     * Sets the activities value for this HotelR.
     * 
     * @param activities
     */
    public void setActivities(org.tempuri.Service[] activities) {
        this.activities = activities;
    }


    /**
     * Gets the allInclusive value for this HotelR.
     * 
     * @return allInclusive
     */
    public org.tempuri.HotelAllInclusive getAllInclusive() {
        return allInclusive;
    }


    /**
     * Sets the allInclusive value for this HotelR.
     * 
     * @param allInclusive
     */
    public void setAllInclusive(org.tempuri.HotelAllInclusive allInclusive) {
        this.allInclusive = allInclusive;
    }


    /**
     * Gets the bars value for this HotelR.
     * 
     * @return bars
     */
    public org.tempuri.Facilities[] getBars() {
        return bars;
    }


    /**
     * Sets the bars value for this HotelR.
     * 
     * @param bars
     */
    public void setBars(org.tempuri.Facilities[] bars) {
        this.bars = bars;
    }


    /**
     * Gets the checkIn value for this HotelR.
     * 
     * @return checkIn
     */
    public java.lang.String getCheckIn() {
        return checkIn;
    }


    /**
     * Sets the checkIn value for this HotelR.
     * 
     * @param checkIn
     */
    public void setCheckIn(java.lang.String checkIn) {
        this.checkIn = checkIn;
    }


    /**
     * Gets the checkOut value for this HotelR.
     * 
     * @return checkOut
     */
    public java.lang.String getCheckOut() {
        return checkOut;
    }


    /**
     * Sets the checkOut value for this HotelR.
     * 
     * @param checkOut
     */
    public void setCheckOut(java.lang.String checkOut) {
        this.checkOut = checkOut;
    }


    /**
     * Gets the totalRooms value for this HotelR.
     * 
     * @return totalRooms
     */
    public int getTotalRooms() {
        return totalRooms;
    }


    /**
     * Sets the totalRooms value for this HotelR.
     * 
     * @param totalRooms
     */
    public void setTotalRooms(int totalRooms) {
        this.totalRooms = totalRooms;
    }


    /**
     * Gets the facilities value for this HotelR.
     * 
     * @return facilities
     */
    public org.tempuri.Comfort[] getFacilities() {
        return facilities;
    }


    /**
     * Sets the facilities value for this HotelR.
     * 
     * @param facilities
     */
    public void setFacilities(org.tempuri.Comfort[] facilities) {
        this.facilities = facilities;
    }


    /**
     * Gets the image value for this HotelR.
     * 
     * @return image
     */
    public java.lang.String getImage() {
        return image;
    }


    /**
     * Sets the image value for this HotelR.
     * 
     * @param image
     */
    public void setImage(java.lang.String image) {
        this.image = image;
    }


    /**
     * Gets the restaurants value for this HotelR.
     * 
     * @return restaurants
     */
    public org.tempuri.Facilities[] getRestaurants() {
        return restaurants;
    }


    /**
     * Sets the restaurants value for this HotelR.
     * 
     * @param restaurants
     */
    public void setRestaurants(org.tempuri.Facilities[] restaurants) {
        this.restaurants = restaurants;
    }


    /**
     * Gets the clubs value for this HotelR.
     * 
     * @return clubs
     */
    public org.tempuri.Facilities[] getClubs() {
        return clubs;
    }


    /**
     * Sets the clubs value for this HotelR.
     * 
     * @param clubs
     */
    public void setClubs(org.tempuri.Facilities[] clubs) {
        this.clubs = clubs;
    }


    /**
     * Gets the chains value for this HotelR.
     * 
     * @return chains
     */
    public org.tempuri.Chain[] getChains() {
        return chains;
    }


    /**
     * Sets the chains value for this HotelR.
     * 
     * @param chains
     */
    public void setChains(org.tempuri.Chain[] chains) {
        this.chains = chains;
    }


    /**
     * Gets the chain value for this HotelR.
     * 
     * @return chain
     */
    public org.tempuri.Chain getChain() {
        return chain;
    }


    /**
     * Sets the chain value for this HotelR.
     * 
     * @param chain
     */
    public void setChain(org.tempuri.Chain chain) {
        this.chain = chain;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelR)) return false;
        HotelR other = (HotelR) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.hotelPath==null && other.getHotelPath()==null) || 
             (this.hotelPath!=null &&
              this.hotelPath.equals(other.getHotelPath()))) &&
            ((this.thumbnailUrl==null && other.getThumbnailUrl()==null) || 
             (this.thumbnailUrl!=null &&
              this.thumbnailUrl.equals(other.getThumbnailUrl()))) &&
            ((this.shortDescription==null && other.getShortDescription()==null) || 
             (this.shortDescription!=null &&
              this.shortDescription.equals(other.getShortDescription()))) &&
            ((this.activities==null && other.getActivities()==null) || 
             (this.activities!=null &&
              java.util.Arrays.equals(this.activities, other.getActivities()))) &&
            ((this.allInclusive==null && other.getAllInclusive()==null) || 
             (this.allInclusive!=null &&
              this.allInclusive.equals(other.getAllInclusive()))) &&
            ((this.bars==null && other.getBars()==null) || 
             (this.bars!=null &&
              java.util.Arrays.equals(this.bars, other.getBars()))) &&
            ((this.checkIn==null && other.getCheckIn()==null) || 
             (this.checkIn!=null &&
              this.checkIn.equals(other.getCheckIn()))) &&
            ((this.checkOut==null && other.getCheckOut()==null) || 
             (this.checkOut!=null &&
              this.checkOut.equals(other.getCheckOut()))) &&
            this.totalRooms == other.getTotalRooms() &&
            ((this.facilities==null && other.getFacilities()==null) || 
             (this.facilities!=null &&
              java.util.Arrays.equals(this.facilities, other.getFacilities()))) &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            ((this.restaurants==null && other.getRestaurants()==null) || 
             (this.restaurants!=null &&
              java.util.Arrays.equals(this.restaurants, other.getRestaurants()))) &&
            ((this.clubs==null && other.getClubs()==null) || 
             (this.clubs!=null &&
              java.util.Arrays.equals(this.clubs, other.getClubs()))) &&
            ((this.chains==null && other.getChains()==null) || 
             (this.chains!=null &&
              java.util.Arrays.equals(this.chains, other.getChains()))) &&
            ((this.chain==null && other.getChain()==null) || 
             (this.chain!=null &&
              this.chain.equals(other.getChain())));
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
        if (getHotelPath() != null) {
            _hashCode += getHotelPath().hashCode();
        }
        if (getThumbnailUrl() != null) {
            _hashCode += getThumbnailUrl().hashCode();
        }
        if (getShortDescription() != null) {
            _hashCode += getShortDescription().hashCode();
        }
        if (getActivities() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getActivities());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getActivities(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAllInclusive() != null) {
            _hashCode += getAllInclusive().hashCode();
        }
        if (getBars() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getBars());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getBars(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCheckIn() != null) {
            _hashCode += getCheckIn().hashCode();
        }
        if (getCheckOut() != null) {
            _hashCode += getCheckOut().hashCode();
        }
        _hashCode += getTotalRooms();
        if (getFacilities() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFacilities());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFacilities(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        if (getRestaurants() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRestaurants());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRestaurants(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getClubs() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getClubs());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getClubs(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getChains() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChains());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChains(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getChain() != null) {
            _hashCode += getChain().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelR.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelR"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelPath");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "HotelPath"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("thumbnailUrl");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ThumbnailUrl"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shortDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ShortDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("activities");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Activities"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Activity"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("allInclusive");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AllInclusive"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelAllInclusive"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bars");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Bars"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Facilities"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Bar"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkIn");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CheckIn"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("checkOut");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CheckOut"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("totalRooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "TotalRooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("facilities");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Facilities"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Comfort"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Comfort"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("image");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("restaurants");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Restaurants"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Facilities"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Restaurant"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("clubs");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Clubs"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Facilities"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Facilities"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chains");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Chains"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chain");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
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
