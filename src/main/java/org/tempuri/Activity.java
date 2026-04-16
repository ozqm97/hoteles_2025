/**
 * Activity.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Activity  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private org.tempuri.Address address;

    private boolean adultOnly;

    private org.tempuri.Available available;

    private org.tempuri.Range capacity;

    private org.tempuri.Category[] categories;

    private org.tempuri.Range childAges;

    private org.tempuri.AgencyCommissionConfiguration commission;

    private org.tempuri.BaseDestination destination;

    private org.tempuri.Duration duration;

    private org.tempuri.Gallery gallery;

    private org.tempuri.MinRate grossMinRates;

    private org.tempuri.Image image;

    private org.tempuri.MinRate minRates;

    private org.tempuri.Operator operator;

    private int order;

    private java.lang.String path;

    private org.tempuri.InterestPoint[] pointsOfInterest;

    private org.tempuri.RateService[] rateServices;

    private org.tempuri.ReviewT[] reviews;

    private org.tempuri.ServiceReview[] serviceReviews;

    private org.tempuri.ServiceRate[] services;

    private java.lang.String shortName;

    private org.tempuri.Theme[] themes;

    public Activity() {
    }

    public Activity(
           int id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Address address,
           boolean adultOnly,
           org.tempuri.Available available,
           org.tempuri.Range capacity,
           org.tempuri.Category[] categories,
           org.tempuri.Range childAges,
           org.tempuri.AgencyCommissionConfiguration commission,
           org.tempuri.BaseDestination destination,
           org.tempuri.Duration duration,
           org.tempuri.Gallery gallery,
           org.tempuri.MinRate grossMinRates,
           org.tempuri.Image image,
           org.tempuri.MinRate minRates,
           org.tempuri.Operator operator,
           int order,
           java.lang.String path,
           org.tempuri.InterestPoint[] pointsOfInterest,
           org.tempuri.RateService[] rateServices,
           org.tempuri.ReviewT[] reviews,
           org.tempuri.ServiceReview[] serviceReviews,
           org.tempuri.ServiceRate[] services,
           java.lang.String shortName,
           org.tempuri.Theme[] themes) {
        super(
            id,
            name,
            description);
        this.address = address;
        this.adultOnly = adultOnly;
        this.available = available;
        this.capacity = capacity;
        this.categories = categories;
        this.childAges = childAges;
        this.commission = commission;
        this.destination = destination;
        this.duration = duration;
        this.gallery = gallery;
        this.grossMinRates = grossMinRates;
        this.image = image;
        this.minRates = minRates;
        this.operator = operator;
        this.order = order;
        this.path = path;
        this.pointsOfInterest = pointsOfInterest;
        this.rateServices = rateServices;
        this.reviews = reviews;
        this.serviceReviews = serviceReviews;
        this.services = services;
        this.shortName = shortName;
        this.themes = themes;
    }


    /**
     * Gets the address value for this Activity.
     * 
     * @return address
     */
    public org.tempuri.Address getAddress() {
        return address;
    }


    /**
     * Sets the address value for this Activity.
     * 
     * @param address
     */
    public void setAddress(org.tempuri.Address address) {
        this.address = address;
    }


    /**
     * Gets the adultOnly value for this Activity.
     * 
     * @return adultOnly
     */
    public boolean isAdultOnly() {
        return adultOnly;
    }


    /**
     * Sets the adultOnly value for this Activity.
     * 
     * @param adultOnly
     */
    public void setAdultOnly(boolean adultOnly) {
        this.adultOnly = adultOnly;
    }


    /**
     * Gets the available value for this Activity.
     * 
     * @return available
     */
    public org.tempuri.Available getAvailable() {
        return available;
    }


    /**
     * Sets the available value for this Activity.
     * 
     * @param available
     */
    public void setAvailable(org.tempuri.Available available) {
        this.available = available;
    }


    /**
     * Gets the capacity value for this Activity.
     * 
     * @return capacity
     */
    public org.tempuri.Range getCapacity() {
        return capacity;
    }


    /**
     * Sets the capacity value for this Activity.
     * 
     * @param capacity
     */
    public void setCapacity(org.tempuri.Range capacity) {
        this.capacity = capacity;
    }


    /**
     * Gets the categories value for this Activity.
     * 
     * @return categories
     */
    public org.tempuri.Category[] getCategories() {
        return categories;
    }


    /**
     * Sets the categories value for this Activity.
     * 
     * @param categories
     */
    public void setCategories(org.tempuri.Category[] categories) {
        this.categories = categories;
    }


    /**
     * Gets the childAges value for this Activity.
     * 
     * @return childAges
     */
    public org.tempuri.Range getChildAges() {
        return childAges;
    }


    /**
     * Sets the childAges value for this Activity.
     * 
     * @param childAges
     */
    public void setChildAges(org.tempuri.Range childAges) {
        this.childAges = childAges;
    }


    /**
     * Gets the commission value for this Activity.
     * 
     * @return commission
     */
    public org.tempuri.AgencyCommissionConfiguration getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this Activity.
     * 
     * @param commission
     */
    public void setCommission(org.tempuri.AgencyCommissionConfiguration commission) {
        this.commission = commission;
    }


    /**
     * Gets the destination value for this Activity.
     * 
     * @return destination
     */
    public org.tempuri.BaseDestination getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this Activity.
     * 
     * @param destination
     */
    public void setDestination(org.tempuri.BaseDestination destination) {
        this.destination = destination;
    }


    /**
     * Gets the duration value for this Activity.
     * 
     * @return duration
     */
    public org.tempuri.Duration getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this Activity.
     * 
     * @param duration
     */
    public void setDuration(org.tempuri.Duration duration) {
        this.duration = duration;
    }


    /**
     * Gets the gallery value for this Activity.
     * 
     * @return gallery
     */
    public org.tempuri.Gallery getGallery() {
        return gallery;
    }


    /**
     * Sets the gallery value for this Activity.
     * 
     * @param gallery
     */
    public void setGallery(org.tempuri.Gallery gallery) {
        this.gallery = gallery;
    }


    /**
     * Gets the grossMinRates value for this Activity.
     * 
     * @return grossMinRates
     */
    public org.tempuri.MinRate getGrossMinRates() {
        return grossMinRates;
    }


    /**
     * Sets the grossMinRates value for this Activity.
     * 
     * @param grossMinRates
     */
    public void setGrossMinRates(org.tempuri.MinRate grossMinRates) {
        this.grossMinRates = grossMinRates;
    }


    /**
     * Gets the image value for this Activity.
     * 
     * @return image
     */
    public org.tempuri.Image getImage() {
        return image;
    }


    /**
     * Sets the image value for this Activity.
     * 
     * @param image
     */
    public void setImage(org.tempuri.Image image) {
        this.image = image;
    }


    /**
     * Gets the minRates value for this Activity.
     * 
     * @return minRates
     */
    public org.tempuri.MinRate getMinRates() {
        return minRates;
    }


    /**
     * Sets the minRates value for this Activity.
     * 
     * @param minRates
     */
    public void setMinRates(org.tempuri.MinRate minRates) {
        this.minRates = minRates;
    }


    /**
     * Gets the operator value for this Activity.
     * 
     * @return operator
     */
    public org.tempuri.Operator getOperator() {
        return operator;
    }


    /**
     * Sets the operator value for this Activity.
     * 
     * @param operator
     */
    public void setOperator(org.tempuri.Operator operator) {
        this.operator = operator;
    }


    /**
     * Gets the order value for this Activity.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this Activity.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the path value for this Activity.
     * 
     * @return path
     */
    public java.lang.String getPath() {
        return path;
    }


    /**
     * Sets the path value for this Activity.
     * 
     * @param path
     */
    public void setPath(java.lang.String path) {
        this.path = path;
    }


    /**
     * Gets the pointsOfInterest value for this Activity.
     * 
     * @return pointsOfInterest
     */
    public org.tempuri.InterestPoint[] getPointsOfInterest() {
        return pointsOfInterest;
    }


    /**
     * Sets the pointsOfInterest value for this Activity.
     * 
     * @param pointsOfInterest
     */
    public void setPointsOfInterest(org.tempuri.InterestPoint[] pointsOfInterest) {
        this.pointsOfInterest = pointsOfInterest;
    }


    /**
     * Gets the rateServices value for this Activity.
     * 
     * @return rateServices
     */
    public org.tempuri.RateService[] getRateServices() {
        return rateServices;
    }


    /**
     * Sets the rateServices value for this Activity.
     * 
     * @param rateServices
     */
    public void setRateServices(org.tempuri.RateService[] rateServices) {
        this.rateServices = rateServices;
    }


    /**
     * Gets the reviews value for this Activity.
     * 
     * @return reviews
     */
    public org.tempuri.ReviewT[] getReviews() {
        return reviews;
    }


    /**
     * Sets the reviews value for this Activity.
     * 
     * @param reviews
     */
    public void setReviews(org.tempuri.ReviewT[] reviews) {
        this.reviews = reviews;
    }


    /**
     * Gets the serviceReviews value for this Activity.
     * 
     * @return serviceReviews
     */
    public org.tempuri.ServiceReview[] getServiceReviews() {
        return serviceReviews;
    }


    /**
     * Sets the serviceReviews value for this Activity.
     * 
     * @param serviceReviews
     */
    public void setServiceReviews(org.tempuri.ServiceReview[] serviceReviews) {
        this.serviceReviews = serviceReviews;
    }


    /**
     * Gets the services value for this Activity.
     * 
     * @return services
     */
    public org.tempuri.ServiceRate[] getServices() {
        return services;
    }


    /**
     * Sets the services value for this Activity.
     * 
     * @param services
     */
    public void setServices(org.tempuri.ServiceRate[] services) {
        this.services = services;
    }


    /**
     * Gets the shortName value for this Activity.
     * 
     * @return shortName
     */
    public java.lang.String getShortName() {
        return shortName;
    }


    /**
     * Sets the shortName value for this Activity.
     * 
     * @param shortName
     */
    public void setShortName(java.lang.String shortName) {
        this.shortName = shortName;
    }


    /**
     * Gets the themes value for this Activity.
     * 
     * @return themes
     */
    public org.tempuri.Theme[] getThemes() {
        return themes;
    }


    /**
     * Sets the themes value for this Activity.
     * 
     * @param themes
     */
    public void setThemes(org.tempuri.Theme[] themes) {
        this.themes = themes;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Activity)) return false;
        Activity other = (Activity) obj;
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
            this.adultOnly == other.isAdultOnly() &&
            ((this.available==null && other.getAvailable()==null) || 
             (this.available!=null &&
              this.available.equals(other.getAvailable()))) &&
            ((this.capacity==null && other.getCapacity()==null) || 
             (this.capacity!=null &&
              this.capacity.equals(other.getCapacity()))) &&
            ((this.categories==null && other.getCategories()==null) || 
             (this.categories!=null &&
              java.util.Arrays.equals(this.categories, other.getCategories()))) &&
            ((this.childAges==null && other.getChildAges()==null) || 
             (this.childAges!=null &&
              this.childAges.equals(other.getChildAges()))) &&
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.duration==null && other.getDuration()==null) || 
             (this.duration!=null &&
              this.duration.equals(other.getDuration()))) &&
            ((this.gallery==null && other.getGallery()==null) || 
             (this.gallery!=null &&
              this.gallery.equals(other.getGallery()))) &&
            ((this.grossMinRates==null && other.getGrossMinRates()==null) || 
             (this.grossMinRates!=null &&
              this.grossMinRates.equals(other.getGrossMinRates()))) &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            ((this.minRates==null && other.getMinRates()==null) || 
             (this.minRates!=null &&
              this.minRates.equals(other.getMinRates()))) &&
            ((this.operator==null && other.getOperator()==null) || 
             (this.operator!=null &&
              this.operator.equals(other.getOperator()))) &&
            this.order == other.getOrder() &&
            ((this.path==null && other.getPath()==null) || 
             (this.path!=null &&
              this.path.equals(other.getPath()))) &&
            ((this.pointsOfInterest==null && other.getPointsOfInterest()==null) || 
             (this.pointsOfInterest!=null &&
              java.util.Arrays.equals(this.pointsOfInterest, other.getPointsOfInterest()))) &&
            ((this.rateServices==null && other.getRateServices()==null) || 
             (this.rateServices!=null &&
              java.util.Arrays.equals(this.rateServices, other.getRateServices()))) &&
            ((this.reviews==null && other.getReviews()==null) || 
             (this.reviews!=null &&
              java.util.Arrays.equals(this.reviews, other.getReviews()))) &&
            ((this.serviceReviews==null && other.getServiceReviews()==null) || 
             (this.serviceReviews!=null &&
              java.util.Arrays.equals(this.serviceReviews, other.getServiceReviews()))) &&
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              java.util.Arrays.equals(this.services, other.getServices()))) &&
            ((this.shortName==null && other.getShortName()==null) || 
             (this.shortName!=null &&
              this.shortName.equals(other.getShortName()))) &&
            ((this.themes==null && other.getThemes()==null) || 
             (this.themes!=null &&
              java.util.Arrays.equals(this.themes, other.getThemes())));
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
        _hashCode += (isAdultOnly() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getAvailable() != null) {
            _hashCode += getAvailable().hashCode();
        }
        if (getCapacity() != null) {
            _hashCode += getCapacity().hashCode();
        }
        if (getCategories() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCategories());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCategories(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getChildAges() != null) {
            _hashCode += getChildAges().hashCode();
        }
        if (getCommission() != null) {
            _hashCode += getCommission().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getDuration() != null) {
            _hashCode += getDuration().hashCode();
        }
        if (getGallery() != null) {
            _hashCode += getGallery().hashCode();
        }
        if (getGrossMinRates() != null) {
            _hashCode += getGrossMinRates().hashCode();
        }
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        if (getMinRates() != null) {
            _hashCode += getMinRates().hashCode();
        }
        if (getOperator() != null) {
            _hashCode += getOperator().hashCode();
        }
        _hashCode += getOrder();
        if (getPath() != null) {
            _hashCode += getPath().hashCode();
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
        if (getRateServices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRateServices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRateServices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        if (getServiceReviews() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getServiceReviews());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getServiceReviews(), i);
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
        if (getShortName() != null) {
            _hashCode += getShortName().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Activity.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Activity"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultOnly");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdultOnly"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
        elemField.setFieldName("capacity");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Capacity"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Categories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childAges");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildAges"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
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
        elemField.setFieldName("destination");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseDestination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duration");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duration"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Duration"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("gallery");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Gallery"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Gallery"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("grossMinRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GrossMinRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "MinRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("image");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "MinRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("operator");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Operator"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Operator"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("order");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Order"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setFieldName("pointsOfInterest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PointsOfInterest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "InterestPoint"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "InterestPoint"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rateServices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "RateServices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateService"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "RateService"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reviews");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Reviews"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ReviewT"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "ReviewT"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("serviceReviews");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceReviews"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceReview"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceReview"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("services");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Services"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceRate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceRate"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("shortName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ShortName"));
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
