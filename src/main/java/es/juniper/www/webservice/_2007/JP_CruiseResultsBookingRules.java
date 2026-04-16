/**
 * JP_CruiseResultsBookingRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseResultsBookingRules  implements java.io.Serializable {
    private java.lang.String sea;

    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Ship ship;

    private es.juniper.www.webservice._2007.JP_CruiseItinerary itinerary;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_CruiseCategory[] categories;

    private es.juniper.www.webservice._2007.JP_BookingCode bookingCode;

    private es.juniper.www.webservice._2007.JP_CruiseRequiredFields cruiseRequiredFields;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy;

    private es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost;

    private es.juniper.www.webservice._2007.JP_CruisePriceInformation priceInformation;

    private es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist;

    private es.juniper.www.webservice._2007.JP_CruiseOptionalElements optionalElements;

    private java.lang.String cruiseCode;  // attribute

    private int zone;  // attribute

    private java.util.Date startDate;  // attribute

    private int daysDuration;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private java.lang.String status;  // attribute

    public JP_CruiseResultsBookingRules() {
    }

    public JP_CruiseResultsBookingRules(
           java.lang.String sea,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Ship ship,
           es.juniper.www.webservice._2007.JP_CruiseItinerary itinerary,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_CruiseCategory[] categories,
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           es.juniper.www.webservice._2007.JP_CruiseRequiredFields cruiseRequiredFields,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy,
           es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost,
           es.juniper.www.webservice._2007.JP_CruisePriceInformation priceInformation,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist,
           es.juniper.www.webservice._2007.JP_CruiseOptionalElements optionalElements,
           java.lang.String cruiseCode,
           int zone,
           java.util.Date startDate,
           int daysDuration,
           java.lang.String ratePlanCode,
           java.lang.String status) {
           this.sea = sea;
           this.name = name;
           this.ship = ship;
           this.itinerary = itinerary;
           this.description = description;
           this.categories = categories;
           this.bookingCode = bookingCode;
           this.cruiseRequiredFields = cruiseRequiredFields;
           this.cancellationPolicy = cancellationPolicy;
           this.cancellationPolicyCost = cancellationPolicyCost;
           this.priceInformation = priceInformation;
           this.relPaxesDist = relPaxesDist;
           this.optionalElements = optionalElements;
           this.cruiseCode = cruiseCode;
           this.zone = zone;
           this.startDate = startDate;
           this.daysDuration = daysDuration;
           this.ratePlanCode = ratePlanCode;
           this.status = status;
    }


    /**
     * Gets the sea value for this JP_CruiseResultsBookingRules.
     * 
     * @return sea
     */
    public java.lang.String getSea() {
        return sea;
    }


    /**
     * Sets the sea value for this JP_CruiseResultsBookingRules.
     * 
     * @param sea
     */
    public void setSea(java.lang.String sea) {
        this.sea = sea;
    }


    /**
     * Gets the name value for this JP_CruiseResultsBookingRules.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CruiseResultsBookingRules.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the ship value for this JP_CruiseResultsBookingRules.
     * 
     * @return ship
     */
    public es.juniper.www.webservice._2007.JP_Ship getShip() {
        return ship;
    }


    /**
     * Sets the ship value for this JP_CruiseResultsBookingRules.
     * 
     * @param ship
     */
    public void setShip(es.juniper.www.webservice._2007.JP_Ship ship) {
        this.ship = ship;
    }


    /**
     * Gets the itinerary value for this JP_CruiseResultsBookingRules.
     * 
     * @return itinerary
     */
    public es.juniper.www.webservice._2007.JP_CruiseItinerary getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this JP_CruiseResultsBookingRules.
     * 
     * @param itinerary
     */
    public void setItinerary(es.juniper.www.webservice._2007.JP_CruiseItinerary itinerary) {
        this.itinerary = itinerary;
    }


    /**
     * Gets the description value for this JP_CruiseResultsBookingRules.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_CruiseResultsBookingRules.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the categories value for this JP_CruiseResultsBookingRules.
     * 
     * @return categories
     */
    public es.juniper.www.webservice._2007.JP_CruiseCategory[] getCategories() {
        return categories;
    }


    /**
     * Sets the categories value for this JP_CruiseResultsBookingRules.
     * 
     * @param categories
     */
    public void setCategories(es.juniper.www.webservice._2007.JP_CruiseCategory[] categories) {
        this.categories = categories;
    }


    /**
     * Gets the bookingCode value for this JP_CruiseResultsBookingRules.
     * 
     * @return bookingCode
     */
    public es.juniper.www.webservice._2007.JP_BookingCode getBookingCode() {
        return bookingCode;
    }


    /**
     * Sets the bookingCode value for this JP_CruiseResultsBookingRules.
     * 
     * @param bookingCode
     */
    public void setBookingCode(es.juniper.www.webservice._2007.JP_BookingCode bookingCode) {
        this.bookingCode = bookingCode;
    }


    /**
     * Gets the cruiseRequiredFields value for this JP_CruiseResultsBookingRules.
     * 
     * @return cruiseRequiredFields
     */
    public es.juniper.www.webservice._2007.JP_CruiseRequiredFields getCruiseRequiredFields() {
        return cruiseRequiredFields;
    }


    /**
     * Sets the cruiseRequiredFields value for this JP_CruiseResultsBookingRules.
     * 
     * @param cruiseRequiredFields
     */
    public void setCruiseRequiredFields(es.juniper.www.webservice._2007.JP_CruiseRequiredFields cruiseRequiredFields) {
        this.cruiseRequiredFields = cruiseRequiredFields;
    }


    /**
     * Gets the cancellationPolicy value for this JP_CruiseResultsBookingRules.
     * 
     * @return cancellationPolicy
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicy() {
        return cancellationPolicy;
    }


    /**
     * Sets the cancellationPolicy value for this JP_CruiseResultsBookingRules.
     * 
     * @param cancellationPolicy
     */
    public void setCancellationPolicy(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicy) {
        this.cancellationPolicy = cancellationPolicy;
    }


    /**
     * Gets the cancellationPolicyCost value for this JP_CruiseResultsBookingRules.
     * 
     * @return cancellationPolicyCost
     */
    public es.juniper.www.webservice._2007.JP_CancellationPolicyRules getCancellationPolicyCost() {
        return cancellationPolicyCost;
    }


    /**
     * Sets the cancellationPolicyCost value for this JP_CruiseResultsBookingRules.
     * 
     * @param cancellationPolicyCost
     */
    public void setCancellationPolicyCost(es.juniper.www.webservice._2007.JP_CancellationPolicyRules cancellationPolicyCost) {
        this.cancellationPolicyCost = cancellationPolicyCost;
    }


    /**
     * Gets the priceInformation value for this JP_CruiseResultsBookingRules.
     * 
     * @return priceInformation
     */
    public es.juniper.www.webservice._2007.JP_CruisePriceInformation getPriceInformation() {
        return priceInformation;
    }


    /**
     * Sets the priceInformation value for this JP_CruiseResultsBookingRules.
     * 
     * @param priceInformation
     */
    public void setPriceInformation(es.juniper.www.webservice._2007.JP_CruisePriceInformation priceInformation) {
        this.priceInformation = priceInformation;
    }


    /**
     * Gets the relPaxesDist value for this JP_CruiseResultsBookingRules.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_CruiseResultsBookingRules.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the optionalElements value for this JP_CruiseResultsBookingRules.
     * 
     * @return optionalElements
     */
    public es.juniper.www.webservice._2007.JP_CruiseOptionalElements getOptionalElements() {
        return optionalElements;
    }


    /**
     * Sets the optionalElements value for this JP_CruiseResultsBookingRules.
     * 
     * @param optionalElements
     */
    public void setOptionalElements(es.juniper.www.webservice._2007.JP_CruiseOptionalElements optionalElements) {
        this.optionalElements = optionalElements;
    }


    /**
     * Gets the cruiseCode value for this JP_CruiseResultsBookingRules.
     * 
     * @return cruiseCode
     */
    public java.lang.String getCruiseCode() {
        return cruiseCode;
    }


    /**
     * Sets the cruiseCode value for this JP_CruiseResultsBookingRules.
     * 
     * @param cruiseCode
     */
    public void setCruiseCode(java.lang.String cruiseCode) {
        this.cruiseCode = cruiseCode;
    }


    /**
     * Gets the zone value for this JP_CruiseResultsBookingRules.
     * 
     * @return zone
     */
    public int getZone() {
        return zone;
    }


    /**
     * Sets the zone value for this JP_CruiseResultsBookingRules.
     * 
     * @param zone
     */
    public void setZone(int zone) {
        this.zone = zone;
    }


    /**
     * Gets the startDate value for this JP_CruiseResultsBookingRules.
     * 
     * @return startDate
     */
    public java.util.Date getStartDate() {
        return startDate;
    }


    /**
     * Sets the startDate value for this JP_CruiseResultsBookingRules.
     * 
     * @param startDate
     */
    public void setStartDate(java.util.Date startDate) {
        this.startDate = startDate;
    }


    /**
     * Gets the daysDuration value for this JP_CruiseResultsBookingRules.
     * 
     * @return daysDuration
     */
    public int getDaysDuration() {
        return daysDuration;
    }


    /**
     * Sets the daysDuration value for this JP_CruiseResultsBookingRules.
     * 
     * @param daysDuration
     */
    public void setDaysDuration(int daysDuration) {
        this.daysDuration = daysDuration;
    }


    /**
     * Gets the ratePlanCode value for this JP_CruiseResultsBookingRules.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_CruiseResultsBookingRules.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the status value for this JP_CruiseResultsBookingRules.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_CruiseResultsBookingRules.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseResultsBookingRules)) return false;
        JP_CruiseResultsBookingRules other = (JP_CruiseResultsBookingRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.sea==null && other.getSea()==null) || 
             (this.sea!=null &&
              this.sea.equals(other.getSea()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName()))) &&
            ((this.ship==null && other.getShip()==null) || 
             (this.ship!=null &&
              this.ship.equals(other.getShip()))) &&
            ((this.itinerary==null && other.getItinerary()==null) || 
             (this.itinerary!=null &&
              this.itinerary.equals(other.getItinerary()))) &&
            ((this.description==null && other.getDescription()==null) || 
             (this.description!=null &&
              this.description.equals(other.getDescription()))) &&
            ((this.categories==null && other.getCategories()==null) || 
             (this.categories!=null &&
              java.util.Arrays.equals(this.categories, other.getCategories()))) &&
            ((this.bookingCode==null && other.getBookingCode()==null) || 
             (this.bookingCode!=null &&
              this.bookingCode.equals(other.getBookingCode()))) &&
            ((this.cruiseRequiredFields==null && other.getCruiseRequiredFields()==null) || 
             (this.cruiseRequiredFields!=null &&
              this.cruiseRequiredFields.equals(other.getCruiseRequiredFields()))) &&
            ((this.cancellationPolicy==null && other.getCancellationPolicy()==null) || 
             (this.cancellationPolicy!=null &&
              this.cancellationPolicy.equals(other.getCancellationPolicy()))) &&
            ((this.cancellationPolicyCost==null && other.getCancellationPolicyCost()==null) || 
             (this.cancellationPolicyCost!=null &&
              this.cancellationPolicyCost.equals(other.getCancellationPolicyCost()))) &&
            ((this.priceInformation==null && other.getPriceInformation()==null) || 
             (this.priceInformation!=null &&
              this.priceInformation.equals(other.getPriceInformation()))) &&
            ((this.relPaxesDist==null && other.getRelPaxesDist()==null) || 
             (this.relPaxesDist!=null &&
              java.util.Arrays.equals(this.relPaxesDist, other.getRelPaxesDist()))) &&
            ((this.optionalElements==null && other.getOptionalElements()==null) || 
             (this.optionalElements!=null &&
              this.optionalElements.equals(other.getOptionalElements()))) &&
            ((this.cruiseCode==null && other.getCruiseCode()==null) || 
             (this.cruiseCode!=null &&
              this.cruiseCode.equals(other.getCruiseCode()))) &&
            this.zone == other.getZone() &&
            ((this.startDate==null && other.getStartDate()==null) || 
             (this.startDate!=null &&
              this.startDate.equals(other.getStartDate()))) &&
            this.daysDuration == other.getDaysDuration() &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus())));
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
        if (getSea() != null) {
            _hashCode += getSea().hashCode();
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        if (getShip() != null) {
            _hashCode += getShip().hashCode();
        }
        if (getItinerary() != null) {
            _hashCode += getItinerary().hashCode();
        }
        if (getDescription() != null) {
            _hashCode += getDescription().hashCode();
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
        if (getBookingCode() != null) {
            _hashCode += getBookingCode().hashCode();
        }
        if (getCruiseRequiredFields() != null) {
            _hashCode += getCruiseRequiredFields().hashCode();
        }
        if (getCancellationPolicy() != null) {
            _hashCode += getCancellationPolicy().hashCode();
        }
        if (getCancellationPolicyCost() != null) {
            _hashCode += getCancellationPolicyCost().hashCode();
        }
        if (getPriceInformation() != null) {
            _hashCode += getPriceInformation().hashCode();
        }
        if (getRelPaxesDist() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRelPaxesDist());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRelPaxesDist(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getOptionalElements() != null) {
            _hashCode += getOptionalElements().hashCode();
        }
        if (getCruiseCode() != null) {
            _hashCode += getCruiseCode().hashCode();
        }
        _hashCode += getZone();
        if (getStartDate() != null) {
            _hashCode += getStartDate().hashCode();
        }
        _hashCode += getDaysDuration();
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseResultsBookingRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseResultsBookingRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cruiseCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CruiseCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("zone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Zone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("startDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "StartDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("daysDuration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DaysDuration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sea");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Sea"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("name");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Name"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ship");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ship"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ship"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itinerary");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Itinerary"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItinerary"));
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
        elemField.setFieldName("categories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Categories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseCategory"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Category"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bookingCode");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "BookingCode"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_BookingCode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cruiseRequiredFields");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CruiseRequiredFields"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseRequiredFields"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicy");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicy"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cancellationPolicyCost");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CancellationPolicyCost"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CancellationPolicyRules"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("priceInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PriceInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruisePriceInformation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("relPaxesDist");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxesDist"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RelPaxDist"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RelPaxDist"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseOptionalElements"));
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
