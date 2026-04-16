/**
 * Tour.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Tour  extends org.tempuri.BaseCatalogClassInt  implements java.io.Serializable {
    private boolean adultOnly;

    private java.lang.String image;

    private int destinationId;

    private java.lang.String destinationName;

    private double geoLocationLatitude;

    private double geoLocationLongitude;

    private int duration;

    private java.lang.String categoryId;

    private java.lang.String categoryName;

    private float childAgesFrom;

    private float childAgesTo;

    private double minRatesAdult;

    private double minRatesChild;

    private java.lang.String activityPath;

    private java.lang.String destinationPath;

    private org.tempuri.AgencyCommissionConfiguration commission;

    private org.tempuri.ReviewT[] reviews;

    private org.tempuri.ServiceT[] services;

    public Tour() {
    }

    public Tour(
           int id,
           java.lang.String name,
           java.lang.String description,
           boolean adultOnly,
           java.lang.String image,
           int destinationId,
           java.lang.String destinationName,
           double geoLocationLatitude,
           double geoLocationLongitude,
           int duration,
           java.lang.String categoryId,
           java.lang.String categoryName,
           float childAgesFrom,
           float childAgesTo,
           double minRatesAdult,
           double minRatesChild,
           java.lang.String activityPath,
           java.lang.String destinationPath,
           org.tempuri.AgencyCommissionConfiguration commission,
           org.tempuri.ReviewT[] reviews,
           org.tempuri.ServiceT[] services) {
        super(
            id,
            name,
            description);
        this.adultOnly = adultOnly;
        this.image = image;
        this.destinationId = destinationId;
        this.destinationName = destinationName;
        this.geoLocationLatitude = geoLocationLatitude;
        this.geoLocationLongitude = geoLocationLongitude;
        this.duration = duration;
        this.categoryId = categoryId;
        this.categoryName = categoryName;
        this.childAgesFrom = childAgesFrom;
        this.childAgesTo = childAgesTo;
        this.minRatesAdult = minRatesAdult;
        this.minRatesChild = minRatesChild;
        this.activityPath = activityPath;
        this.destinationPath = destinationPath;
        this.commission = commission;
        this.reviews = reviews;
        this.services = services;
    }


    /**
     * Gets the adultOnly value for this Tour.
     * 
     * @return adultOnly
     */
    public boolean isAdultOnly() {
        return adultOnly;
    }


    /**
     * Sets the adultOnly value for this Tour.
     * 
     * @param adultOnly
     */
    public void setAdultOnly(boolean adultOnly) {
        this.adultOnly = adultOnly;
    }


    /**
     * Gets the image value for this Tour.
     * 
     * @return image
     */
    public java.lang.String getImage() {
        return image;
    }


    /**
     * Sets the image value for this Tour.
     * 
     * @param image
     */
    public void setImage(java.lang.String image) {
        this.image = image;
    }


    /**
     * Gets the destinationId value for this Tour.
     * 
     * @return destinationId
     */
    public int getDestinationId() {
        return destinationId;
    }


    /**
     * Sets the destinationId value for this Tour.
     * 
     * @param destinationId
     */
    public void setDestinationId(int destinationId) {
        this.destinationId = destinationId;
    }


    /**
     * Gets the destinationName value for this Tour.
     * 
     * @return destinationName
     */
    public java.lang.String getDestinationName() {
        return destinationName;
    }


    /**
     * Sets the destinationName value for this Tour.
     * 
     * @param destinationName
     */
    public void setDestinationName(java.lang.String destinationName) {
        this.destinationName = destinationName;
    }


    /**
     * Gets the geoLocationLatitude value for this Tour.
     * 
     * @return geoLocationLatitude
     */
    public double getGeoLocationLatitude() {
        return geoLocationLatitude;
    }


    /**
     * Sets the geoLocationLatitude value for this Tour.
     * 
     * @param geoLocationLatitude
     */
    public void setGeoLocationLatitude(double geoLocationLatitude) {
        this.geoLocationLatitude = geoLocationLatitude;
    }


    /**
     * Gets the geoLocationLongitude value for this Tour.
     * 
     * @return geoLocationLongitude
     */
    public double getGeoLocationLongitude() {
        return geoLocationLongitude;
    }


    /**
     * Sets the geoLocationLongitude value for this Tour.
     * 
     * @param geoLocationLongitude
     */
    public void setGeoLocationLongitude(double geoLocationLongitude) {
        this.geoLocationLongitude = geoLocationLongitude;
    }


    /**
     * Gets the duration value for this Tour.
     * 
     * @return duration
     */
    public int getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this Tour.
     * 
     * @param duration
     */
    public void setDuration(int duration) {
        this.duration = duration;
    }


    /**
     * Gets the categoryId value for this Tour.
     * 
     * @return categoryId
     */
    public java.lang.String getCategoryId() {
        return categoryId;
    }


    /**
     * Sets the categoryId value for this Tour.
     * 
     * @param categoryId
     */
    public void setCategoryId(java.lang.String categoryId) {
        this.categoryId = categoryId;
    }


    /**
     * Gets the categoryName value for this Tour.
     * 
     * @return categoryName
     */
    public java.lang.String getCategoryName() {
        return categoryName;
    }


    /**
     * Sets the categoryName value for this Tour.
     * 
     * @param categoryName
     */
    public void setCategoryName(java.lang.String categoryName) {
        this.categoryName = categoryName;
    }


    /**
     * Gets the childAgesFrom value for this Tour.
     * 
     * @return childAgesFrom
     */
    public float getChildAgesFrom() {
        return childAgesFrom;
    }


    /**
     * Sets the childAgesFrom value for this Tour.
     * 
     * @param childAgesFrom
     */
    public void setChildAgesFrom(float childAgesFrom) {
        this.childAgesFrom = childAgesFrom;
    }


    /**
     * Gets the childAgesTo value for this Tour.
     * 
     * @return childAgesTo
     */
    public float getChildAgesTo() {
        return childAgesTo;
    }


    /**
     * Sets the childAgesTo value for this Tour.
     * 
     * @param childAgesTo
     */
    public void setChildAgesTo(float childAgesTo) {
        this.childAgesTo = childAgesTo;
    }


    /**
     * Gets the minRatesAdult value for this Tour.
     * 
     * @return minRatesAdult
     */
    public double getMinRatesAdult() {
        return minRatesAdult;
    }


    /**
     * Sets the minRatesAdult value for this Tour.
     * 
     * @param minRatesAdult
     */
    public void setMinRatesAdult(double minRatesAdult) {
        this.minRatesAdult = minRatesAdult;
    }


    /**
     * Gets the minRatesChild value for this Tour.
     * 
     * @return minRatesChild
     */
    public double getMinRatesChild() {
        return minRatesChild;
    }


    /**
     * Sets the minRatesChild value for this Tour.
     * 
     * @param minRatesChild
     */
    public void setMinRatesChild(double minRatesChild) {
        this.minRatesChild = minRatesChild;
    }


    /**
     * Gets the activityPath value for this Tour.
     * 
     * @return activityPath
     */
    public java.lang.String getActivityPath() {
        return activityPath;
    }


    /**
     * Sets the activityPath value for this Tour.
     * 
     * @param activityPath
     */
    public void setActivityPath(java.lang.String activityPath) {
        this.activityPath = activityPath;
    }


    /**
     * Gets the destinationPath value for this Tour.
     * 
     * @return destinationPath
     */
    public java.lang.String getDestinationPath() {
        return destinationPath;
    }


    /**
     * Sets the destinationPath value for this Tour.
     * 
     * @param destinationPath
     */
    public void setDestinationPath(java.lang.String destinationPath) {
        this.destinationPath = destinationPath;
    }


    /**
     * Gets the commission value for this Tour.
     * 
     * @return commission
     */
    public org.tempuri.AgencyCommissionConfiguration getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this Tour.
     * 
     * @param commission
     */
    public void setCommission(org.tempuri.AgencyCommissionConfiguration commission) {
        this.commission = commission;
    }


    /**
     * Gets the reviews value for this Tour.
     * 
     * @return reviews
     */
    public org.tempuri.ReviewT[] getReviews() {
        return reviews;
    }


    /**
     * Sets the reviews value for this Tour.
     * 
     * @param reviews
     */
    public void setReviews(org.tempuri.ReviewT[] reviews) {
        this.reviews = reviews;
    }


    /**
     * Gets the services value for this Tour.
     * 
     * @return services
     */
    public org.tempuri.ServiceT[] getServices() {
        return services;
    }


    /**
     * Sets the services value for this Tour.
     * 
     * @param services
     */
    public void setServices(org.tempuri.ServiceT[] services) {
        this.services = services;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Tour)) return false;
        Tour other = (Tour) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            this.adultOnly == other.isAdultOnly() &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            this.destinationId == other.getDestinationId() &&
            ((this.destinationName==null && other.getDestinationName()==null) || 
             (this.destinationName!=null &&
              this.destinationName.equals(other.getDestinationName()))) &&
            this.geoLocationLatitude == other.getGeoLocationLatitude() &&
            this.geoLocationLongitude == other.getGeoLocationLongitude() &&
            this.duration == other.getDuration() &&
            ((this.categoryId==null && other.getCategoryId()==null) || 
             (this.categoryId!=null &&
              this.categoryId.equals(other.getCategoryId()))) &&
            ((this.categoryName==null && other.getCategoryName()==null) || 
             (this.categoryName!=null &&
              this.categoryName.equals(other.getCategoryName()))) &&
            this.childAgesFrom == other.getChildAgesFrom() &&
            this.childAgesTo == other.getChildAgesTo() &&
            this.minRatesAdult == other.getMinRatesAdult() &&
            this.minRatesChild == other.getMinRatesChild() &&
            ((this.activityPath==null && other.getActivityPath()==null) || 
             (this.activityPath!=null &&
              this.activityPath.equals(other.getActivityPath()))) &&
            ((this.destinationPath==null && other.getDestinationPath()==null) || 
             (this.destinationPath!=null &&
              this.destinationPath.equals(other.getDestinationPath()))) &&
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission()))) &&
            ((this.reviews==null && other.getReviews()==null) || 
             (this.reviews!=null &&
              java.util.Arrays.equals(this.reviews, other.getReviews()))) &&
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              java.util.Arrays.equals(this.services, other.getServices())));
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
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        _hashCode += getDestinationId();
        if (getDestinationName() != null) {
            _hashCode += getDestinationName().hashCode();
        }
        _hashCode += new Double(getGeoLocationLatitude()).hashCode();
        _hashCode += new Double(getGeoLocationLongitude()).hashCode();
        _hashCode += getDuration();
        if (getCategoryId() != null) {
            _hashCode += getCategoryId().hashCode();
        }
        if (getCategoryName() != null) {
            _hashCode += getCategoryName().hashCode();
        }
        _hashCode += new Float(getChildAgesFrom()).hashCode();
        _hashCode += new Float(getChildAgesTo()).hashCode();
        _hashCode += new Double(getMinRatesAdult()).hashCode();
        _hashCode += new Double(getMinRatesChild()).hashCode();
        if (getActivityPath() != null) {
            _hashCode += getActivityPath().hashCode();
        }
        if (getDestinationPath() != null) {
            _hashCode += getDestinationPath().hashCode();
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
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Tour.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Tour"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("adultOnly");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AdultOnly"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
        elemField.setFieldName("destinationId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DestinationId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinationName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DestinationName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("geoLocationLatitude");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GeoLocationLatitude"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("geoLocationLongitude");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "GeoLocationLongitude"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("duration");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Duration"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
        elemField.setFieldName("categoryName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CategoryName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childAgesFrom");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildAgesFrom"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childAgesTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildAgesTo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minRatesAdult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinRatesAdult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("minRatesChild");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MinRatesChild"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "double"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("activityPath");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ActivityPath"));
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
        elemField.setFieldName("commission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Commission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "AgencyCommissionConfiguration"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reviews");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Reviews"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ReviewT"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Review"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("services");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Services"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ServiceT"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Service"));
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
