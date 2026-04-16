/**
 * JP_CruiseResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseResult  implements java.io.Serializable {
    private java.lang.String sea;

    private java.lang.String name;

    private es.juniper.www.webservice._2007.JP_Ship ship;

    private es.juniper.www.webservice._2007.JP_CruiseItinerary itinerary;

    private java.lang.String description;

    private es.juniper.www.webservice._2007.JP_CruiseCategory[] categories;

    private es.juniper.www.webservice._2007.JP_CruiseStarDay[] starDays;

    private es.juniper.www.webservice._2007.JP_BookingCode bookingCode;

    private es.juniper.www.webservice._2007.JP_CruiseRequiredFields cruiseRequiredFields;

    private es.juniper.www.webservice._2007.JP_CruisePriceInformation priceInformation;

    private es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist;

    private es.juniper.www.webservice._2007.JP_CruiseOptionalElements optionalElements;

    private java.lang.String cruiseCode;  // attribute

    private int zone;  // attribute

    private java.util.Date startDate;  // attribute

    private int daysDuration;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private java.lang.String status;  // attribute

    private boolean includeFlight;  // attribute

    public JP_CruiseResult() {
    }

    public JP_CruiseResult(
           java.lang.String sea,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Ship ship,
           es.juniper.www.webservice._2007.JP_CruiseItinerary itinerary,
           java.lang.String description,
           es.juniper.www.webservice._2007.JP_CruiseCategory[] categories,
           es.juniper.www.webservice._2007.JP_CruiseStarDay[] starDays,
           es.juniper.www.webservice._2007.JP_BookingCode bookingCode,
           es.juniper.www.webservice._2007.JP_CruiseRequiredFields cruiseRequiredFields,
           es.juniper.www.webservice._2007.JP_CruisePriceInformation priceInformation,
           es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist,
           es.juniper.www.webservice._2007.JP_CruiseOptionalElements optionalElements,
           java.lang.String cruiseCode,
           int zone,
           java.util.Date startDate,
           int daysDuration,
           java.lang.String ratePlanCode,
           java.lang.String status,
           boolean includeFlight) {
           this.sea = sea;
           this.name = name;
           this.ship = ship;
           this.itinerary = itinerary;
           this.description = description;
           this.categories = categories;
           this.starDays = starDays;
           this.bookingCode = bookingCode;
           this.cruiseRequiredFields = cruiseRequiredFields;
           this.priceInformation = priceInformation;
           this.relPaxesDist = relPaxesDist;
           this.optionalElements = optionalElements;
           this.cruiseCode = cruiseCode;
           this.zone = zone;
           this.startDate = startDate;
           this.daysDuration = daysDuration;
           this.ratePlanCode = ratePlanCode;
           this.status = status;
           this.includeFlight = includeFlight;
    }


    /**
     * Gets the sea value for this JP_CruiseResult.
     * 
     * @return sea
     */
    public java.lang.String getSea() {
        return sea;
    }


    /**
     * Sets the sea value for this JP_CruiseResult.
     * 
     * @param sea
     */
    public void setSea(java.lang.String sea) {
        this.sea = sea;
    }


    /**
     * Gets the name value for this JP_CruiseResult.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_CruiseResult.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }


    /**
     * Gets the ship value for this JP_CruiseResult.
     * 
     * @return ship
     */
    public es.juniper.www.webservice._2007.JP_Ship getShip() {
        return ship;
    }


    /**
     * Sets the ship value for this JP_CruiseResult.
     * 
     * @param ship
     */
    public void setShip(es.juniper.www.webservice._2007.JP_Ship ship) {
        this.ship = ship;
    }


    /**
     * Gets the itinerary value for this JP_CruiseResult.
     * 
     * @return itinerary
     */
    public es.juniper.www.webservice._2007.JP_CruiseItinerary getItinerary() {
        return itinerary;
    }


    /**
     * Sets the itinerary value for this JP_CruiseResult.
     * 
     * @param itinerary
     */
    public void setItinerary(es.juniper.www.webservice._2007.JP_CruiseItinerary itinerary) {
        this.itinerary = itinerary;
    }


    /**
     * Gets the description value for this JP_CruiseResult.
     * 
     * @return description
     */
    public java.lang.String getDescription() {
        return description;
    }


    /**
     * Sets the description value for this JP_CruiseResult.
     * 
     * @param description
     */
    public void setDescription(java.lang.String description) {
        this.description = description;
    }


    /**
     * Gets the categories value for this JP_CruiseResult.
     * 
     * @return categories
     */
    public es.juniper.www.webservice._2007.JP_CruiseCategory[] getCategories() {
        return categories;
    }


    /**
     * Sets the categories value for this JP_CruiseResult.
     * 
     * @param categories
     */
    public void setCategories(es.juniper.www.webservice._2007.JP_CruiseCategory[] categories) {
        this.categories = categories;
    }


    /**
     * Gets the starDays value for this JP_CruiseResult.
     * 
     * @return starDays
     */
    public es.juniper.www.webservice._2007.JP_CruiseStarDay[] getStarDays() {
        return starDays;
    }


    /**
     * Sets the starDays value for this JP_CruiseResult.
     * 
     * @param starDays
     */
    public void setStarDays(es.juniper.www.webservice._2007.JP_CruiseStarDay[] starDays) {
        this.starDays = starDays;
    }

    public es.juniper.www.webservice._2007.JP_CruiseStarDay getStarDays(int i) {
        return this.starDays[i];
    }

    public void setStarDays(int i, es.juniper.www.webservice._2007.JP_CruiseStarDay _value) {
        this.starDays[i] = _value;
    }


    /**
     * Gets the bookingCode value for this JP_CruiseResult.
     * 
     * @return bookingCode
     */
    public es.juniper.www.webservice._2007.JP_BookingCode getBookingCode() {
        return bookingCode;
    }


    /**
     * Sets the bookingCode value for this JP_CruiseResult.
     * 
     * @param bookingCode
     */
    public void setBookingCode(es.juniper.www.webservice._2007.JP_BookingCode bookingCode) {
        this.bookingCode = bookingCode;
    }


    /**
     * Gets the cruiseRequiredFields value for this JP_CruiseResult.
     * 
     * @return cruiseRequiredFields
     */
    public es.juniper.www.webservice._2007.JP_CruiseRequiredFields getCruiseRequiredFields() {
        return cruiseRequiredFields;
    }


    /**
     * Sets the cruiseRequiredFields value for this JP_CruiseResult.
     * 
     * @param cruiseRequiredFields
     */
    public void setCruiseRequiredFields(es.juniper.www.webservice._2007.JP_CruiseRequiredFields cruiseRequiredFields) {
        this.cruiseRequiredFields = cruiseRequiredFields;
    }


    /**
     * Gets the priceInformation value for this JP_CruiseResult.
     * 
     * @return priceInformation
     */
    public es.juniper.www.webservice._2007.JP_CruisePriceInformation getPriceInformation() {
        return priceInformation;
    }


    /**
     * Sets the priceInformation value for this JP_CruiseResult.
     * 
     * @param priceInformation
     */
    public void setPriceInformation(es.juniper.www.webservice._2007.JP_CruisePriceInformation priceInformation) {
        this.priceInformation = priceInformation;
    }


    /**
     * Gets the relPaxesDist value for this JP_CruiseResult.
     * 
     * @return relPaxesDist
     */
    public es.juniper.www.webservice._2007.JP_RelPaxDist[] getRelPaxesDist() {
        return relPaxesDist;
    }


    /**
     * Sets the relPaxesDist value for this JP_CruiseResult.
     * 
     * @param relPaxesDist
     */
    public void setRelPaxesDist(es.juniper.www.webservice._2007.JP_RelPaxDist[] relPaxesDist) {
        this.relPaxesDist = relPaxesDist;
    }


    /**
     * Gets the optionalElements value for this JP_CruiseResult.
     * 
     * @return optionalElements
     */
    public es.juniper.www.webservice._2007.JP_CruiseOptionalElements getOptionalElements() {
        return optionalElements;
    }


    /**
     * Sets the optionalElements value for this JP_CruiseResult.
     * 
     * @param optionalElements
     */
    public void setOptionalElements(es.juniper.www.webservice._2007.JP_CruiseOptionalElements optionalElements) {
        this.optionalElements = optionalElements;
    }


    /**
     * Gets the cruiseCode value for this JP_CruiseResult.
     * 
     * @return cruiseCode
     */
    public java.lang.String getCruiseCode() {
        return cruiseCode;
    }


    /**
     * Sets the cruiseCode value for this JP_CruiseResult.
     * 
     * @param cruiseCode
     */
    public void setCruiseCode(java.lang.String cruiseCode) {
        this.cruiseCode = cruiseCode;
    }


    /**
     * Gets the zone value for this JP_CruiseResult.
     * 
     * @return zone
     */
    public int getZone() {
        return zone;
    }


    /**
     * Sets the zone value for this JP_CruiseResult.
     * 
     * @param zone
     */
    public void setZone(int zone) {
        this.zone = zone;
    }


    /**
     * Gets the startDate value for this JP_CruiseResult.
     * 
     * @return startDate
     */
    public java.util.Date getStartDate() {
        return startDate;
    }


    /**
     * Sets the startDate value for this JP_CruiseResult.
     * 
     * @param startDate
     */
    public void setStartDate(java.util.Date startDate) {
        this.startDate = startDate;
    }


    /**
     * Gets the daysDuration value for this JP_CruiseResult.
     * 
     * @return daysDuration
     */
    public int getDaysDuration() {
        return daysDuration;
    }


    /**
     * Sets the daysDuration value for this JP_CruiseResult.
     * 
     * @param daysDuration
     */
    public void setDaysDuration(int daysDuration) {
        this.daysDuration = daysDuration;
    }


    /**
     * Gets the ratePlanCode value for this JP_CruiseResult.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_CruiseResult.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the status value for this JP_CruiseResult.
     * 
     * @return status
     */
    public java.lang.String getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_CruiseResult.
     * 
     * @param status
     */
    public void setStatus(java.lang.String status) {
        this.status = status;
    }


    /**
     * Gets the includeFlight value for this JP_CruiseResult.
     * 
     * @return includeFlight
     */
    public boolean isIncludeFlight() {
        return includeFlight;
    }


    /**
     * Sets the includeFlight value for this JP_CruiseResult.
     * 
     * @param includeFlight
     */
    public void setIncludeFlight(boolean includeFlight) {
        this.includeFlight = includeFlight;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseResult)) return false;
        JP_CruiseResult other = (JP_CruiseResult) obj;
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
            ((this.starDays==null && other.getStarDays()==null) || 
             (this.starDays!=null &&
              java.util.Arrays.equals(this.starDays, other.getStarDays()))) &&
            ((this.bookingCode==null && other.getBookingCode()==null) || 
             (this.bookingCode!=null &&
              this.bookingCode.equals(other.getBookingCode()))) &&
            ((this.cruiseRequiredFields==null && other.getCruiseRequiredFields()==null) || 
             (this.cruiseRequiredFields!=null &&
              this.cruiseRequiredFields.equals(other.getCruiseRequiredFields()))) &&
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
              this.status.equals(other.getStatus()))) &&
            this.includeFlight == other.isIncludeFlight();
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
        if (getStarDays() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStarDays());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStarDays(), i);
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
        _hashCode += (isIncludeFlight() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseResult"));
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
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("includeFlight");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IncludeFlight"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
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
        elemField.setFieldName("starDays");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StarDays"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseStarDay"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
