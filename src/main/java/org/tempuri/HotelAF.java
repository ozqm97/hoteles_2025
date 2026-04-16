/**
 * HotelAF.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class HotelAF  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private java.lang.String cityId;

    private java.lang.String cityName;

    private java.lang.String countryId;

    private java.lang.String countryName;

    private java.lang.String street;

    private java.lang.String zipCode;

    private java.lang.String categoryId;

    private java.lang.String locationId;

    private java.lang.String locationName;

    private java.lang.String image;

    private java.lang.String path;

    private java.lang.String destinationPath;

    private java.lang.String currency;

    private java.lang.String terms;

    private java.lang.String status;

    private double latitude;

    private double longitude;

    private java.lang.String additionalCharges;

    private int order;

    private org.tempuri.Chain chain;

    private org.tempuri.DutyList duties;

    private org.tempuri.BaseDestination destination;

    private org.tempuri.AgencyCommissionConfiguration commission;

    private org.tempuri.Review[] reviews;

    private org.tempuri.Service[] services;

    private org.tempuri.Theme[] themes;

    private org.tempuri.InterfaceInfo interfaceInfo;

    private org.tempuri.BuildType property;

    private boolean isBindingRate;

    private org.tempuri.Room[] rooms;

    public HotelAF() {
    }

    public HotelAF(
           int id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String cityId,
           java.lang.String cityName,
           java.lang.String countryId,
           java.lang.String countryName,
           java.lang.String street,
           java.lang.String zipCode,
           java.lang.String categoryId,
           java.lang.String locationId,
           java.lang.String locationName,
           java.lang.String image,
           java.lang.String path,
           java.lang.String destinationPath,
           java.lang.String currency,
           java.lang.String terms,
           java.lang.String status,
           double latitude,
           double longitude,
           java.lang.String additionalCharges,
           int order,
           org.tempuri.Chain chain,
           org.tempuri.DutyList duties,
           org.tempuri.BaseDestination destination,
           org.tempuri.AgencyCommissionConfiguration commission,
           org.tempuri.Review[] reviews,
           org.tempuri.Service[] services,
           org.tempuri.Theme[] themes,
           org.tempuri.InterfaceInfo interfaceInfo,
           org.tempuri.BuildType property,
           boolean isBindingRate,
           org.tempuri.Room[] rooms) {
        super(
            id,
            name,
            description);
        this.cityId = cityId;
        this.cityName = cityName;
        this.countryId = countryId;
        this.countryName = countryName;
        this.street = street;
        this.zipCode = zipCode;
        this.categoryId = categoryId;
        this.locationId = locationId;
        this.locationName = locationName;
        this.image = image;
        this.path = path;
        this.destinationPath = destinationPath;
        this.currency = currency;
        this.terms = terms;
        this.status = status;
        this.latitude = latitude;
        this.longitude = longitude;
        this.additionalCharges = additionalCharges;
        this.order = order;
        this.chain = chain;
        this.duties = duties;
        this.destination = destination;
        this.commission = commission;
        this.reviews = reviews;
        this.services = services;
        this.themes = themes;
        this.interfaceInfo = interfaceInfo;
        this.property = property;
        this.isBindingRate = isBindingRate;
        this.rooms = rooms;
    }


    /**
     * Gets the cityId value for this HotelAF.
     * 
     * @return cityId
     */
    public java.lang.String getCityId() {
        return cityId;
    }


    /**
     * Sets the cityId value for this HotelAF.
     * 
     * @param cityId
     */
    public void setCityId(java.lang.String cityId) {
        this.cityId = cityId;
    }


    /**
     * Gets the cityName value for this HotelAF.
     * 
     * @return cityName
     */
    public java.lang.String getCityName() {
        return cityName;
    }


    /**
     * Sets the cityName value for this HotelAF.
     * 
     * @param cityName
     */
    public void setCityName(java.lang.String cityName) {
        this.cityName = cityName;
    }


    /**
     * Gets the countryId value for this HotelAF.
     * 
     * @return countryId
     */
    public java.lang.String getCountryId() {
        return countryId;
    }


    /**
     * Sets the countryId value for this HotelAF.
     * 
     * @param countryId
     */
    public void setCountryId(java.lang.String countryId) {
        this.countryId = countryId;
    }


    /**
     * Gets the countryName value for this HotelAF.
     * 
     * @return countryName
     */
    public java.lang.String getCountryName() {
        return countryName;
    }


    /**
     * Sets the countryName value for this HotelAF.
     * 
     * @param countryName
     */
    public void setCountryName(java.lang.String countryName) {
        this.countryName = countryName;
    }


    /**
     * Gets the street value for this HotelAF.
     * 
     * @return street
     */
    public java.lang.String getStreet() {
        return street;
    }


    /**
     * Sets the street value for this HotelAF.
     * 
     * @param street
     */
    public void setStreet(java.lang.String street) {
        this.street = street;
    }


    /**
     * Gets the zipCode value for this HotelAF.
     * 
     * @return zipCode
     */
    public java.lang.String getZipCode() {
        return zipCode;
    }


    /**
     * Sets the zipCode value for this HotelAF.
     * 
     * @param zipCode
     */
    public void setZipCode(java.lang.String zipCode) {
        this.zipCode = zipCode;
    }


    /**
     * Gets the categoryId value for this HotelAF.
     * 
     * @return categoryId
     */
    public java.lang.String getCategoryId() {
        return categoryId;
    }


    /**
     * Sets the categoryId value for this HotelAF.
     * 
     * @param categoryId
     */
    public void setCategoryId(java.lang.String categoryId) {
        this.categoryId = categoryId;
    }


    /**
     * Gets the locationId value for this HotelAF.
     * 
     * @return locationId
     */
    public java.lang.String getLocationId() {
        return locationId;
    }


    /**
     * Sets the locationId value for this HotelAF.
     * 
     * @param locationId
     */
    public void setLocationId(java.lang.String locationId) {
        this.locationId = locationId;
    }


    /**
     * Gets the locationName value for this HotelAF.
     * 
     * @return locationName
     */
    public java.lang.String getLocationName() {
        return locationName;
    }


    /**
     * Sets the locationName value for this HotelAF.
     * 
     * @param locationName
     */
    public void setLocationName(java.lang.String locationName) {
        this.locationName = locationName;
    }


    /**
     * Gets the image value for this HotelAF.
     * 
     * @return image
     */
    public java.lang.String getImage() {
        return image;
    }


    /**
     * Sets the image value for this HotelAF.
     * 
     * @param image
     */
    public void setImage(java.lang.String image) {
        this.image = image;
    }


    /**
     * Gets the path value for this HotelAF.
     * 
     * @return path
     */
    public java.lang.String getPath() {
        return path;
    }


    /**
     * Sets the path value for this HotelAF.
     * 
     * @param path
     */
    public void setPath(java.lang.String path) {
        this.path = path;
    }


    /**
     * Gets the destinationPath value for this HotelAF.
     * 
     * @return destinationPath
     */
    public java.lang.String getDestinationPath() {
        return destinationPath;
    }


    /**
     * Sets the destinationPath value for this HotelAF.
     * 
     * @param destinationPath
     */
    public void setDestinationPath(java.lang.String destinationPath) {
        this.destinationPath = destinationPath;
    }


    /**
     * Gets the currency value for this HotelAF.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this HotelAF.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the terms value for this HotelAF.
     * 
     * @return terms
     */
    public java.lang.String getTerms() {
        return terms;
    }


    /**
     * Sets the terms value for this HotelAF.
     * 
     * @param terms
     */
    public void setTerms(java.lang.String terms) {
        this.terms = terms;
    }


    /**
     * Gets the status value for this HotelAF.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this HotelAF.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }


    /**
     * Gets the latitude value for this HotelAF.
     * 
     * @return latitude
     */
    public double getLatitude() {
        return latitude;
    }


    /**
     * Sets the latitude value for this HotelAF.
     * 
     * @param latitude
     */
    public void setLatitude(double latitude) {
        this.latitude = latitude;
    }


    /**
     * Gets the longitude value for this HotelAF.
     * 
     * @return longitude
     */
    public double getLongitude() {
        return longitude;
    }


    /**
     * Sets the longitude value for this HotelAF.
     * 
     * @param longitude
     */
    public void setLongitude(double longitude) {
        this.longitude = longitude;
    }


    /**
     * Gets the additionalCharges value for this HotelAF.
     * 
     * @return additionalCharges
     */
    public java.lang.String getAdditionalCharges() {
        return additionalCharges;
    }


    /**
     * Sets the additionalCharges value for this HotelAF.
     * 
     * @param additionalCharges
     */
    public void setAdditionalCharges(java.lang.String additionalCharges) {
        this.additionalCharges = additionalCharges;
    }


    /**
     * Gets the order value for this HotelAF.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this HotelAF.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the chain value for this HotelAF.
     * 
     * @return chain
     */
    public org.tempuri.Chain getChain() {
        return chain;
    }


    /**
     * Sets the chain value for this HotelAF.
     * 
     * @param chain
     */
    public void setChain(org.tempuri.Chain chain) {
        this.chain = chain;
    }


    /**
     * Gets the duties value for this HotelAF.
     * 
     * @return duties
     */
    public org.tempuri.DutyList getDuties() {
        return duties;
    }


    /**
     * Sets the duties value for this HotelAF.
     * 
     * @param duties
     */
    public void setDuties(org.tempuri.DutyList duties) {
        this.duties = duties;
    }


    /**
     * Gets the destination value for this HotelAF.
     * 
     * @return destination
     */
    public org.tempuri.BaseDestination getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this HotelAF.
     * 
     * @param destination
     */
    public void setDestination(org.tempuri.BaseDestination destination) {
        this.destination = destination;
    }


    /**
     * Gets the commission value for this HotelAF.
     * 
     * @return commission
     */
    public org.tempuri.AgencyCommissionConfiguration getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this HotelAF.
     * 
     * @param commission
     */
    public void setCommission(org.tempuri.AgencyCommissionConfiguration commission) {
        this.commission = commission;
    }


    /**
     * Gets the reviews value for this HotelAF.
     * 
     * @return reviews
     */
    public org.tempuri.Review[] getReviews() {
        return reviews;
    }


    /**
     * Sets the reviews value for this HotelAF.
     * 
     * @param reviews
     */
    public void setReviews(org.tempuri.Review[] reviews) {
        this.reviews = reviews;
    }


    /**
     * Gets the services value for this HotelAF.
     * 
     * @return services
     */
    public org.tempuri.Service[] getServices() {
        return services;
    }


    /**
     * Sets the services value for this HotelAF.
     * 
     * @param services
     */
    public void setServices(org.tempuri.Service[] services) {
        this.services = services;
    }


    /**
     * Gets the themes value for this HotelAF.
     * 
     * @return themes
     */
    public org.tempuri.Theme[] getThemes() {
        return themes;
    }


    /**
     * Sets the themes value for this HotelAF.
     * 
     * @param themes
     */
    public void setThemes(org.tempuri.Theme[] themes) {
        this.themes = themes;
    }


    /**
     * Gets the interfaceInfo value for this HotelAF.
     * 
     * @return interfaceInfo
     */
    public org.tempuri.InterfaceInfo getInterfaceInfo() {
        return interfaceInfo;
    }


    /**
     * Sets the interfaceInfo value for this HotelAF.
     * 
     * @param interfaceInfo
     */
    public void setInterfaceInfo(org.tempuri.InterfaceInfo interfaceInfo) {
        this.interfaceInfo = interfaceInfo;
    }


    /**
     * Gets the property value for this HotelAF.
     * 
     * @return property
     */
    public org.tempuri.BuildType getProperty() {
        return property;
    }


    /**
     * Sets the property value for this HotelAF.
     * 
     * @param property
     */
    public void setProperty(org.tempuri.BuildType property) {
        this.property = property;
    }


    /**
     * Gets the isBindingRate value for this HotelAF.
     * 
     * @return isBindingRate
     */
    public boolean isIsBindingRate() {
        return isBindingRate;
    }


    /**
     * Sets the isBindingRate value for this HotelAF.
     * 
     * @param isBindingRate
     */
    public void setIsBindingRate(boolean isBindingRate) {
        this.isBindingRate = isBindingRate;
    }


    /**
     * Gets the rooms value for this HotelAF.
     * 
     * @return rooms
     */
    public org.tempuri.Room[] getRooms() {
        return rooms;
    }


    /**
     * Sets the rooms value for this HotelAF.
     * 
     * @param rooms
     */
    public void setRooms(org.tempuri.Room[] rooms) {
        this.rooms = rooms;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelAF)) return false;
        HotelAF other = (HotelAF) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.cityId==null && other.getCityId()==null) || 
             (this.cityId!=null &&
              this.cityId.equals(other.getCityId()))) &&
            ((this.cityName==null && other.getCityName()==null) || 
             (this.cityName!=null &&
              this.cityName.equals(other.getCityName()))) &&
            ((this.countryId==null && other.getCountryId()==null) || 
             (this.countryId!=null &&
              this.countryId.equals(other.getCountryId()))) &&
            ((this.countryName==null && other.getCountryName()==null) || 
             (this.countryName!=null &&
              this.countryName.equals(other.getCountryName()))) &&
            ((this.street==null && other.getStreet()==null) || 
             (this.street!=null &&
              this.street.equals(other.getStreet()))) &&
            ((this.zipCode==null && other.getZipCode()==null) || 
             (this.zipCode!=null &&
              this.zipCode.equals(other.getZipCode()))) &&
            ((this.categoryId==null && other.getCategoryId()==null) || 
             (this.categoryId!=null &&
              this.categoryId.equals(other.getCategoryId()))) &&
            ((this.locationId==null && other.getLocationId()==null) || 
             (this.locationId!=null &&
              this.locationId.equals(other.getLocationId()))) &&
            ((this.locationName==null && other.getLocationName()==null) || 
             (this.locationName!=null &&
              this.locationName.equals(other.getLocationName()))) &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            ((this.path==null && other.getPath()==null) || 
             (this.path!=null &&
              this.path.equals(other.getPath()))) &&
            ((this.destinationPath==null && other.getDestinationPath()==null) || 
             (this.destinationPath!=null &&
              this.destinationPath.equals(other.getDestinationPath()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            ((this.terms==null && other.getTerms()==null) || 
             (this.terms!=null &&
              this.terms.equals(other.getTerms()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            this.latitude == other.getLatitude() &&
            this.longitude == other.getLongitude() &&
            ((this.additionalCharges==null && other.getAdditionalCharges()==null) || 
             (this.additionalCharges!=null &&
              this.additionalCharges.equals(other.getAdditionalCharges()))) &&
            this.order == other.getOrder() &&
            ((this.chain==null && other.getChain()==null) || 
             (this.chain!=null &&
              this.chain.equals(other.getChain()))) &&
            ((this.duties==null && other.getDuties()==null) || 
             (this.duties!=null &&
              this.duties.equals(other.getDuties()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission()))) &&
            ((this.reviews==null && other.getReviews()==null) || 
             (this.reviews!=null &&
              java.util.Arrays.equals(this.reviews, other.getReviews()))) &&
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              java.util.Arrays.equals(this.services, other.getServices()))) &&
            ((this.themes==null && other.getThemes()==null) || 
             (this.themes!=null &&
              java.util.Arrays.equals(this.themes, other.getThemes()))) &&
            ((this.interfaceInfo==null && other.getInterfaceInfo()==null) || 
             (this.interfaceInfo!=null &&
              this.interfaceInfo.equals(other.getInterfaceInfo()))) &&
            ((this.property==null && other.getProperty()==null) || 
             (this.property!=null &&
              this.property.equals(other.getProperty()))) &&
            this.isBindingRate == other.isIsBindingRate() &&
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
        if (getCityId() != null) {
            _hashCode += getCityId().hashCode();
        }
        if (getCityName() != null) {
            _hashCode += getCityName().hashCode();
        }
        if (getCountryId() != null) {
            _hashCode += getCountryId().hashCode();
        }
        if (getCountryName() != null) {
            _hashCode += getCountryName().hashCode();
        }
        if (getStreet() != null) {
            _hashCode += getStreet().hashCode();
        }
        if (getZipCode() != null) {
            _hashCode += getZipCode().hashCode();
        }
        if (getCategoryId() != null) {
            _hashCode += getCategoryId().hashCode();
        }
        if (getLocationId() != null) {
            _hashCode += getLocationId().hashCode();
        }
        if (getLocationName() != null) {
            _hashCode += getLocationName().hashCode();
        }
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        if (getPath() != null) {
            _hashCode += getPath().hashCode();
        }
        if (getDestinationPath() != null) {
            _hashCode += getDestinationPath().hashCode();
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        if (getTerms() != null) {
            _hashCode += getTerms().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        _hashCode += new Double(getLatitude()).hashCode();
        _hashCode += new Double(getLongitude()).hashCode();
        if (getAdditionalCharges() != null) {
            _hashCode += getAdditionalCharges().hashCode();
        }
        _hashCode += getOrder();
        if (getChain() != null) {
            _hashCode += getChain().hashCode();
        }
        if (getDuties() != null) {
            _hashCode += getDuties().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getCommission() != null) {
            _hashCode += getCommission().hashCode();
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
        if (getInterfaceInfo() != null) {
            _hashCode += getInterfaceInfo().hashCode();
        }
        if (getProperty() != null) {
            _hashCode += getProperty().hashCode();
        }
        _hashCode += (isIsBindingRate() ? Boolean.TRUE : Boolean.FALSE).hashCode();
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
        new org.apache.axis.description.TypeDesc(HotelAF.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelAF"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CityId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CityName"));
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
        elemField.setFieldName("countryName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CountryName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("street");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Street"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zipCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ZipCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categoryId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CategoryId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("locationId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "LocationId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("locationName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "LocationName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("image");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("path");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Path"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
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
        elemField.setFieldName("currency");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Currency"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("terms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Terms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("latitude");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Latitude"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("longitude");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Longitude"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalCharges");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdditionalCharges"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setNillable(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("order");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Order"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chain");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duties");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duties"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "DutyList"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseDestination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("commission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Commission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyCommissionConfiguration"));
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
        elemField.setFieldName("services");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Services"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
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
        elemField.setFieldName("interfaceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "InterfaceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "InterfaceInfo"));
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
        elemField.setFieldName("isBindingRate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "IsBindingRate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rooms");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Rooms"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Room"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Room"));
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
