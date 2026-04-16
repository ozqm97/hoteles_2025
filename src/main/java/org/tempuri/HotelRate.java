/**
 * HotelRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class HotelRate  extends org.tempuri.HotelR  implements java.io.Serializable {
    private boolean adultOnly;

    private java.lang.String destinationPath;

    private org.tempuri.Theme[] themes;

    private org.tempuri.Address address;

    private org.tempuri.AirportReference airportReference;

    private java.lang.String additionalCharges;

    private org.tempuri.Available available;

    private org.tempuri.Service[] services;

    private org.tempuri.BuildType property;

    private org.tempuri.RoomRate[] rooms;

    private java.lang.String category;

    private java.lang.String chainId;

    private org.tempuri.Contact contact;

    private int destinationId;

    private org.tempuri.Location location;

    private org.tempuri.InterestPoint[] pointsOfInterest;

    private org.tempuri.DutyList duties;

    private org.tempuri.Review[] reviews;

    private org.tempuri.HotelImage[] galleries;

    private org.tempuri.Addon[] addons;

    public HotelRate() {
    }

    public HotelRate(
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
           org.tempuri.Chain chain,
           boolean adultOnly,
           java.lang.String destinationPath,
           org.tempuri.Theme[] themes,
           org.tempuri.Address address,
           org.tempuri.AirportReference airportReference,
           java.lang.String additionalCharges,
           org.tempuri.Available available,
           org.tempuri.Service[] services,
           org.tempuri.BuildType property,
           org.tempuri.RoomRate[] rooms,
           java.lang.String category,
           java.lang.String chainId,
           org.tempuri.Contact contact,
           int destinationId,
           org.tempuri.Location location,
           org.tempuri.InterestPoint[] pointsOfInterest,
           org.tempuri.DutyList duties,
           org.tempuri.Review[] reviews,
           org.tempuri.HotelImage[] galleries,
           org.tempuri.Addon[] addons) {
        super(
            id,
            name,
            description,
            hotelPath,
            thumbnailUrl,
            shortDescription,
            activities,
            allInclusive,
            bars,
            checkIn,
            checkOut,
            totalRooms,
            facilities,
            image,
            restaurants,
            clubs,
            chains,
            chain);
        this.adultOnly = adultOnly;
        this.destinationPath = destinationPath;
        this.themes = themes;
        this.address = address;
        this.airportReference = airportReference;
        this.additionalCharges = additionalCharges;
        this.available = available;
        this.services = services;
        this.property = property;
        this.rooms = rooms;
        this.category = category;
        this.chainId = chainId;
        this.contact = contact;
        this.destinationId = destinationId;
        this.location = location;
        this.pointsOfInterest = pointsOfInterest;
        this.duties = duties;
        this.reviews = reviews;
        this.galleries = galleries;
        this.addons = addons;
    }


    /**
     * Gets the adultOnly value for this HotelRate.
     * 
     * @return adultOnly
     */
    public boolean isAdultOnly() {
        return adultOnly;
    }


    /**
     * Sets the adultOnly value for this HotelRate.
     * 
     * @param adultOnly
     */
    public void setAdultOnly(boolean adultOnly) {
        this.adultOnly = adultOnly;
    }


    /**
     * Gets the destinationPath value for this HotelRate.
     * 
     * @return destinationPath
     */
    public java.lang.String getDestinationPath() {
        return destinationPath;
    }


    /**
     * Sets the destinationPath value for this HotelRate.
     * 
     * @param destinationPath
     */
    public void setDestinationPath(java.lang.String destinationPath) {
        this.destinationPath = destinationPath;
    }


    /**
     * Gets the themes value for this HotelRate.
     * 
     * @return themes
     */
    public org.tempuri.Theme[] getThemes() {
        return themes;
    }


    /**
     * Sets the themes value for this HotelRate.
     * 
     * @param themes
     */
    public void setThemes(org.tempuri.Theme[] themes) {
        this.themes = themes;
    }


    /**
     * Gets the address value for this HotelRate.
     * 
     * @return address
     */
    public org.tempuri.Address getAddress() {
        return address;
    }


    /**
     * Sets the address value for this HotelRate.
     * 
     * @param address
     */
    public void setAddress(org.tempuri.Address address) {
        this.address = address;
    }


    /**
     * Gets the airportReference value for this HotelRate.
     * 
     * @return airportReference
     */
    public org.tempuri.AirportReference getAirportReference() {
        return airportReference;
    }


    /**
     * Sets the airportReference value for this HotelRate.
     * 
     * @param airportReference
     */
    public void setAirportReference(org.tempuri.AirportReference airportReference) {
        this.airportReference = airportReference;
    }


    /**
     * Gets the additionalCharges value for this HotelRate.
     * 
     * @return additionalCharges
     */
    public java.lang.String getAdditionalCharges() {
        return additionalCharges;
    }


    /**
     * Sets the additionalCharges value for this HotelRate.
     * 
     * @param additionalCharges
     */
    public void setAdditionalCharges(java.lang.String additionalCharges) {
        this.additionalCharges = additionalCharges;
    }


    /**
     * Gets the available value for this HotelRate.
     * 
     * @return available
     */
    public org.tempuri.Available getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this HotelRate.
     * 
     * @param available
     */
    public void setAvailable(org.tempuri.Available available) {
        this.available = available;
    }


    /**
     * Gets the services value for this HotelRate.
     * 
     * @return services
     */
    public org.tempuri.Service[] getServices() {
        return services;
    }


    /**
     * Sets the services value for this HotelRate.
     * 
     * @param services
     */
    public void setServices(org.tempuri.Service[] services) {
        this.services = services;
    }


    /**
     * Gets the property value for this HotelRate.
     * 
     * @return property
     */
    public org.tempuri.BuildType getProperty() {
        return property;
    }


    /**
     * Sets the property value for this HotelRate.
     * 
     * @param property
     */
    public void setProperty(org.tempuri.BuildType property) {
        this.property = property;
    }


    /**
     * Gets the rooms value for this HotelRate.
     * 
     * @return rooms
     */
    public org.tempuri.RoomRate[] getRooms() {
        return rooms;
    }


    /**
     * Sets the rooms value for this HotelRate.
     * 
     * @param rooms
     */
    public void setRooms(org.tempuri.RoomRate[] rooms) {
        this.rooms = rooms;
    }


    /**
     * Gets the category value for this HotelRate.
     * 
     * @return category
     */
    public java.lang.String getCategory() {
        return category;
    }


    /**
     * Sets the category value for this HotelRate.
     * 
     * @param category
     */
    public void setCategory(java.lang.String category) {
        this.category = category;
    }


    /**
     * Gets the chainId value for this HotelRate.
     * 
     * @return chainId
     */
    public java.lang.String getChainId() {
        return chainId;
    }


    /**
     * Sets the chainId value for this HotelRate.
     * 
     * @param chainId
     */
    public void setChainId(java.lang.String chainId) {
        this.chainId = chainId;
    }


    /**
     * Gets the contact value for this HotelRate.
     * 
     * @return contact
     */
    public org.tempuri.Contact getContact() {
        return contact;
    }


    /**
     * Sets the contact value for this HotelRate.
     * 
     * @param contact
     */
    public void setContact(org.tempuri.Contact contact) {
        this.contact = contact;
    }


    /**
     * Gets the destinationId value for this HotelRate.
     * 
     * @return destinationId
     */
    public int getDestinationId() {
        return destinationId;
    }


    /**
     * Sets the destinationId value for this HotelRate.
     * 
     * @param destinationId
     */
    public void setDestinationId(int destinationId) {
        this.destinationId = destinationId;
    }


    /**
     * Gets the location value for this HotelRate.
     * 
     * @return location
     */
    public org.tempuri.Location getLocation() {
        return location;
    }


    /**
     * Sets the location value for this HotelRate.
     * 
     * @param location
     */
    public void setLocation(org.tempuri.Location location) {
        this.location = location;
    }


    /**
     * Gets the pointsOfInterest value for this HotelRate.
     * 
     * @return pointsOfInterest
     */
    public org.tempuri.InterestPoint[] getPointsOfInterest() {
        return pointsOfInterest;
    }


    /**
     * Sets the pointsOfInterest value for this HotelRate.
     * 
     * @param pointsOfInterest
     */
    public void setPointsOfInterest(org.tempuri.InterestPoint[] pointsOfInterest) {
        this.pointsOfInterest = pointsOfInterest;
    }


    /**
     * Gets the duties value for this HotelRate.
     * 
     * @return duties
     */
    public org.tempuri.DutyList getDuties() {
        return duties;
    }


    /**
     * Sets the duties value for this HotelRate.
     * 
     * @param duties
     */
    public void setDuties(org.tempuri.DutyList duties) {
        this.duties = duties;
    }


    /**
     * Gets the reviews value for this HotelRate.
     * 
     * @return reviews
     */
    public org.tempuri.Review[] getReviews() {
        return reviews;
    }


    /**
     * Sets the reviews value for this HotelRate.
     * 
     * @param reviews
     */
    public void setReviews(org.tempuri.Review[] reviews) {
        this.reviews = reviews;
    }


    /**
     * Gets the galleries value for this HotelRate.
     * 
     * @return galleries
     */
    public org.tempuri.HotelImage[] getGalleries() {
        return galleries;
    }


    /**
     * Sets the galleries value for this HotelRate.
     * 
     * @param galleries
     */
    public void setGalleries(org.tempuri.HotelImage[] galleries) {
        this.galleries = galleries;
    }


    /**
     * Gets the addons value for this HotelRate.
     * 
     * @return addons
     */
    public org.tempuri.Addon[] getAddons() {
        return addons;
    }


    /**
     * Sets the addons value for this HotelRate.
     * 
     * @param addons
     */
    public void setAddons(org.tempuri.Addon[] addons) {
        this.addons = addons;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelRate)) return false;
        HotelRate other = (HotelRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.adultOnly == other.isAdultOnly() &&
            ((this.destinationPath==null && other.getDestinationPath()==null) || 
             (this.destinationPath!=null &&
              this.destinationPath.equals(other.getDestinationPath()))) &&
            ((this.themes==null && other.getThemes()==null) || 
             (this.themes!=null &&
              java.util.Arrays.equals(this.themes, other.getThemes()))) &&
            ((this.address==null && other.getAddress()==null) || 
             (this.address!=null &&
              this.address.equals(other.getAddress()))) &&
            ((this.airportReference==null && other.getAirportReference()==null) || 
             (this.airportReference!=null &&
              this.airportReference.equals(other.getAirportReference()))) &&
            ((this.additionalCharges==null && other.getAdditionalCharges()==null) || 
             (this.additionalCharges!=null &&
              this.additionalCharges.equals(other.getAdditionalCharges()))) &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              java.util.Arrays.equals(this.services, other.getServices()))) &&
            ((this.property==null && other.getProperty()==null) || 
             (this.property!=null &&
              this.property.equals(other.getProperty()))) &&
            ((this.rooms==null && other.getRooms()==null) || 
             (this.rooms!=null &&
              java.util.Arrays.equals(this.rooms, other.getRooms()))) &&
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            ((this.chainId==null && other.getChainId()==null) || 
             (this.chainId!=null &&
              this.chainId.equals(other.getChainId()))) &&
            ((this.contact==null && other.getContact()==null) || 
             (this.contact!=null &&
              this.contact.equals(other.getContact()))) &&
            this.destinationId == other.getDestinationId() &&
            ((this.location==null && other.getLocation()==null) || 
             (this.location!=null &&
              this.location.equals(other.getLocation()))) &&
            ((this.pointsOfInterest==null && other.getPointsOfInterest()==null) || 
             (this.pointsOfInterest!=null &&
              java.util.Arrays.equals(this.pointsOfInterest, other.getPointsOfInterest()))) &&
            ((this.duties==null && other.getDuties()==null) || 
             (this.duties!=null &&
              this.duties.equals(other.getDuties()))) &&
            ((this.reviews==null && other.getReviews()==null) || 
             (this.reviews!=null &&
              java.util.Arrays.equals(this.reviews, other.getReviews()))) &&
            ((this.galleries==null && other.getGalleries()==null) || 
             (this.galleries!=null &&
              java.util.Arrays.equals(this.galleries, other.getGalleries()))) &&
            ((this.addons==null && other.getAddons()==null) || 
             (this.addons!=null &&
              java.util.Arrays.equals(this.addons, other.getAddons())));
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
        _hashCode += (isAdultOnly() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getDestinationPath() != null) {
            _hashCode += getDestinationPath().hashCode();
        }
        if (getThemes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getThemes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getThemes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAddress() != null) {
            _hashCode += getAddress().hashCode();
        }
        if (getAirportReference() != null) {
            _hashCode += getAirportReference().hashCode();
        }
        if (getAdditionalCharges() != null) {
            _hashCode += getAdditionalCharges().hashCode();
        }
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        if (getServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
        }
        if (getChainId() != null) {
            _hashCode += getChainId().hashCode();
        }
        if (getContact() != null) {
            _hashCode += getContact().hashCode();
        }
        _hashCode += getDestinationId();
        if (getLocation() != null) {
            _hashCode += getLocation().hashCode();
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
        if (getDuties() != null) {
            _hashCode += getDuties().hashCode();
        }
        if (getReviews() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getReviews());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getReviews(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getGalleries() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getGalleries());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getGalleries(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAddons() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAddons());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAddons(), i);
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
        new org.apache.axis.description.TypeDesc(HotelRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultOnly");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdultOnly"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinationPath");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DestinationPath"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("themes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Themes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Theme"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Theme"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airportReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AirportReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AirportReference"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalCharges");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdditionalCharges"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("available");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Available"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("services");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Services"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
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
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RoomRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Room"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("category");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chainId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChainId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contact");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Contact"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Contact"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinationId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DestinationId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("location");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Location"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Location"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("pointsOfInterest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PointsOfInterest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "InterestPoint"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "PointOfInterest"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DutyList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reviews");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Reviews"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Review"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Review"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("galleries");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Galleries"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelImage"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("addons");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Addons"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Addon"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Addon"));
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
