/**
 * JP_FlightSegment.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightSegment  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Equipment[] equipments;

    private es.juniper.www.webservice._2007.JP_TechnicalStop[] technicalStops;

    private es.juniper.www.webservice._2007.JP_SeatingMap seatingMap;

    private int order;  // attribute

    private int stops;  // attribute

    private java.lang.String departureAirport;  // attribute

    private java.lang.String arrivalAirport;  // attribute

    private java.util.Calendar departureDate;  // attribute

    private java.util.Calendar arrivalDate;  // attribute

    private java.lang.String operatingAirline;  // attribute

    private java.lang.String marquetingAirline;  // attribute

    private java.lang.String flightNumber;  // attribute

    private org.apache.axis.types.Duration journeyDuration;  // attribute

    private org.apache.axis.types.Duration groundDuration;  // attribute

    private java.lang.String _class;  // attribute

    private java.lang.String meal;  // attribute

    private java.lang.String cabin;  // attribute

    private java.lang.String airplaneType;  // attribute

    private java.lang.String fareBasis;  // attribute

    private java.lang.String vendorLocator;  // attribute

    public JP_FlightSegment() {
    }

    public JP_FlightSegment(
           es.juniper.www.webservice._2007.JP_Equipment[] equipments,
           es.juniper.www.webservice._2007.JP_TechnicalStop[] technicalStops,
           es.juniper.www.webservice._2007.JP_SeatingMap seatingMap,
           int order,
           int stops,
           java.lang.String departureAirport,
           java.lang.String arrivalAirport,
           java.util.Calendar departureDate,
           java.util.Calendar arrivalDate,
           java.lang.String operatingAirline,
           java.lang.String marquetingAirline,
           java.lang.String flightNumber,
           org.apache.axis.types.Duration journeyDuration,
           org.apache.axis.types.Duration groundDuration,
           java.lang.String _class,
           java.lang.String meal,
           java.lang.String cabin,
           java.lang.String airplaneType,
           java.lang.String fareBasis,
           java.lang.String vendorLocator) {
           this.equipments = equipments;
           this.technicalStops = technicalStops;
           this.seatingMap = seatingMap;
           this.order = order;
           this.stops = stops;
           this.departureAirport = departureAirport;
           this.arrivalAirport = arrivalAirport;
           this.departureDate = departureDate;
           this.arrivalDate = arrivalDate;
           this.operatingAirline = operatingAirline;
           this.marquetingAirline = marquetingAirline;
           this.flightNumber = flightNumber;
           this.journeyDuration = journeyDuration;
           this.groundDuration = groundDuration;
           this._class = _class;
           this.meal = meal;
           this.cabin = cabin;
           this.airplaneType = airplaneType;
           this.fareBasis = fareBasis;
           this.vendorLocator = vendorLocator;
    }


    /**
     * Gets the equipments value for this JP_FlightSegment.
     * 
     * @return equipments
     */
    public es.juniper.www.webservice._2007.JP_Equipment[] getEquipments() {
        return equipments;
    }


    /**
     * Sets the equipments value for this JP_FlightSegment.
     * 
     * @param equipments
     */
    public void setEquipments(es.juniper.www.webservice._2007.JP_Equipment[] equipments) {
        this.equipments = equipments;
    }


    /**
     * Gets the technicalStops value for this JP_FlightSegment.
     * 
     * @return technicalStops
     */
    public es.juniper.www.webservice._2007.JP_TechnicalStop[] getTechnicalStops() {
        return technicalStops;
    }


    /**
     * Sets the technicalStops value for this JP_FlightSegment.
     * 
     * @param technicalStops
     */
    public void setTechnicalStops(es.juniper.www.webservice._2007.JP_TechnicalStop[] technicalStops) {
        this.technicalStops = technicalStops;
    }


    /**
     * Gets the seatingMap value for this JP_FlightSegment.
     * 
     * @return seatingMap
     */
    public es.juniper.www.webservice._2007.JP_SeatingMap getSeatingMap() {
        return seatingMap;
    }


    /**
     * Sets the seatingMap value for this JP_FlightSegment.
     * 
     * @param seatingMap
     */
    public void setSeatingMap(es.juniper.www.webservice._2007.JP_SeatingMap seatingMap) {
        this.seatingMap = seatingMap;
    }


    /**
     * Gets the order value for this JP_FlightSegment.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_FlightSegment.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the stops value for this JP_FlightSegment.
     * 
     * @return stops
     */
    public int getStops() {
        return stops;
    }


    /**
     * Sets the stops value for this JP_FlightSegment.
     * 
     * @param stops
     */
    public void setStops(int stops) {
        this.stops = stops;
    }


    /**
     * Gets the departureAirport value for this JP_FlightSegment.
     * 
     * @return departureAirport
     */
    public java.lang.String getDepartureAirport() {
        return departureAirport;
    }


    /**
     * Sets the departureAirport value for this JP_FlightSegment.
     * 
     * @param departureAirport
     */
    public void setDepartureAirport(java.lang.String departureAirport) {
        this.departureAirport = departureAirport;
    }


    /**
     * Gets the arrivalAirport value for this JP_FlightSegment.
     * 
     * @return arrivalAirport
     */
    public java.lang.String getArrivalAirport() {
        return arrivalAirport;
    }


    /**
     * Sets the arrivalAirport value for this JP_FlightSegment.
     * 
     * @param arrivalAirport
     */
    public void setArrivalAirport(java.lang.String arrivalAirport) {
        this.arrivalAirport = arrivalAirport;
    }


    /**
     * Gets the departureDate value for this JP_FlightSegment.
     * 
     * @return departureDate
     */
    public java.util.Calendar getDepartureDate() {
        return departureDate;
    }


    /**
     * Sets the departureDate value for this JP_FlightSegment.
     * 
     * @param departureDate
     */
    public void setDepartureDate(java.util.Calendar departureDate) {
        this.departureDate = departureDate;
    }


    /**
     * Gets the arrivalDate value for this JP_FlightSegment.
     * 
     * @return arrivalDate
     */
    public java.util.Calendar getArrivalDate() {
        return arrivalDate;
    }


    /**
     * Sets the arrivalDate value for this JP_FlightSegment.
     * 
     * @param arrivalDate
     */
    public void setArrivalDate(java.util.Calendar arrivalDate) {
        this.arrivalDate = arrivalDate;
    }


    /**
     * Gets the operatingAirline value for this JP_FlightSegment.
     * 
     * @return operatingAirline
     */
    public java.lang.String getOperatingAirline() {
        return operatingAirline;
    }


    /**
     * Sets the operatingAirline value for this JP_FlightSegment.
     * 
     * @param operatingAirline
     */
    public void setOperatingAirline(java.lang.String operatingAirline) {
        this.operatingAirline = operatingAirline;
    }


    /**
     * Gets the marquetingAirline value for this JP_FlightSegment.
     * 
     * @return marquetingAirline
     */
    public java.lang.String getMarquetingAirline() {
        return marquetingAirline;
    }


    /**
     * Sets the marquetingAirline value for this JP_FlightSegment.
     * 
     * @param marquetingAirline
     */
    public void setMarquetingAirline(java.lang.String marquetingAirline) {
        this.marquetingAirline = marquetingAirline;
    }


    /**
     * Gets the flightNumber value for this JP_FlightSegment.
     * 
     * @return flightNumber
     */
    public java.lang.String getFlightNumber() {
        return flightNumber;
    }


    /**
     * Sets the flightNumber value for this JP_FlightSegment.
     * 
     * @param flightNumber
     */
    public void setFlightNumber(java.lang.String flightNumber) {
        this.flightNumber = flightNumber;
    }


    /**
     * Gets the journeyDuration value for this JP_FlightSegment.
     * 
     * @return journeyDuration
     */
    public org.apache.axis.types.Duration getJourneyDuration() {
        return journeyDuration;
    }


    /**
     * Sets the journeyDuration value for this JP_FlightSegment.
     * 
     * @param journeyDuration
     */
    public void setJourneyDuration(org.apache.axis.types.Duration journeyDuration) {
        this.journeyDuration = journeyDuration;
    }


    /**
     * Gets the groundDuration value for this JP_FlightSegment.
     * 
     * @return groundDuration
     */
    public org.apache.axis.types.Duration getGroundDuration() {
        return groundDuration;
    }


    /**
     * Sets the groundDuration value for this JP_FlightSegment.
     * 
     * @param groundDuration
     */
    public void setGroundDuration(org.apache.axis.types.Duration groundDuration) {
        this.groundDuration = groundDuration;
    }


    /**
     * Gets the _class value for this JP_FlightSegment.
     * 
     * @return _class
     */
    public java.lang.String get_class() {
        return _class;
    }


    /**
     * Sets the _class value for this JP_FlightSegment.
     * 
     * @param _class
     */
    public void set_class(java.lang.String _class) {
        this._class = _class;
    }


    /**
     * Gets the meal value for this JP_FlightSegment.
     * 
     * @return meal
     */
    public java.lang.String getMeal() {
        return meal;
    }


    /**
     * Sets the meal value for this JP_FlightSegment.
     * 
     * @param meal
     */
    public void setMeal(java.lang.String meal) {
        this.meal = meal;
    }


    /**
     * Gets the cabin value for this JP_FlightSegment.
     * 
     * @return cabin
     */
    public java.lang.String getCabin() {
        return cabin;
    }


    /**
     * Sets the cabin value for this JP_FlightSegment.
     * 
     * @param cabin
     */
    public void setCabin(java.lang.String cabin) {
        this.cabin = cabin;
    }


    /**
     * Gets the airplaneType value for this JP_FlightSegment.
     * 
     * @return airplaneType
     */
    public java.lang.String getAirplaneType() {
        return airplaneType;
    }


    /**
     * Sets the airplaneType value for this JP_FlightSegment.
     * 
     * @param airplaneType
     */
    public void setAirplaneType(java.lang.String airplaneType) {
        this.airplaneType = airplaneType;
    }


    /**
     * Gets the fareBasis value for this JP_FlightSegment.
     * 
     * @return fareBasis
     */
    public java.lang.String getFareBasis() {
        return fareBasis;
    }


    /**
     * Sets the fareBasis value for this JP_FlightSegment.
     * 
     * @param fareBasis
     */
    public void setFareBasis(java.lang.String fareBasis) {
        this.fareBasis = fareBasis;
    }


    /**
     * Gets the vendorLocator value for this JP_FlightSegment.
     * 
     * @return vendorLocator
     */
    public java.lang.String getVendorLocator() {
        return vendorLocator;
    }


    /**
     * Sets the vendorLocator value for this JP_FlightSegment.
     * 
     * @param vendorLocator
     */
    public void setVendorLocator(java.lang.String vendorLocator) {
        this.vendorLocator = vendorLocator;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightSegment)) return false;
        JP_FlightSegment other = (JP_FlightSegment) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.equipments==null && other.getEquipments()==null) || 
             (this.equipments!=null &&
              java.util.Arrays.equals(this.equipments, other.getEquipments()))) &&
            ((this.technicalStops==null && other.getTechnicalStops()==null) || 
             (this.technicalStops!=null &&
              java.util.Arrays.equals(this.technicalStops, other.getTechnicalStops()))) &&
            ((this.seatingMap==null && other.getSeatingMap()==null) || 
             (this.seatingMap!=null &&
              this.seatingMap.equals(other.getSeatingMap()))) &&
            this.order == other.getOrder() &&
            this.stops == other.getStops() &&
            ((this.departureAirport==null && other.getDepartureAirport()==null) || 
             (this.departureAirport!=null &&
              this.departureAirport.equals(other.getDepartureAirport()))) &&
            ((this.arrivalAirport==null && other.getArrivalAirport()==null) || 
             (this.arrivalAirport!=null &&
              this.arrivalAirport.equals(other.getArrivalAirport()))) &&
            ((this.departureDate==null && other.getDepartureDate()==null) || 
             (this.departureDate!=null &&
              this.departureDate.equals(other.getDepartureDate()))) &&
            ((this.arrivalDate==null && other.getArrivalDate()==null) || 
             (this.arrivalDate!=null &&
              this.arrivalDate.equals(other.getArrivalDate()))) &&
            ((this.operatingAirline==null && other.getOperatingAirline()==null) || 
             (this.operatingAirline!=null &&
              this.operatingAirline.equals(other.getOperatingAirline()))) &&
            ((this.marquetingAirline==null && other.getMarquetingAirline()==null) || 
             (this.marquetingAirline!=null &&
              this.marquetingAirline.equals(other.getMarquetingAirline()))) &&
            ((this.flightNumber==null && other.getFlightNumber()==null) || 
             (this.flightNumber!=null &&
              this.flightNumber.equals(other.getFlightNumber()))) &&
            ((this.journeyDuration==null && other.getJourneyDuration()==null) || 
             (this.journeyDuration!=null &&
              this.journeyDuration.equals(other.getJourneyDuration()))) &&
            ((this.groundDuration==null && other.getGroundDuration()==null) || 
             (this.groundDuration!=null &&
              this.groundDuration.equals(other.getGroundDuration()))) &&
            ((this._class==null && other.get_class()==null) || 
             (this._class!=null &&
              this._class.equals(other.get_class()))) &&
            ((this.meal==null && other.getMeal()==null) || 
             (this.meal!=null &&
              this.meal.equals(other.getMeal()))) &&
            ((this.cabin==null && other.getCabin()==null) || 
             (this.cabin!=null &&
              this.cabin.equals(other.getCabin()))) &&
            ((this.airplaneType==null && other.getAirplaneType()==null) || 
             (this.airplaneType!=null &&
              this.airplaneType.equals(other.getAirplaneType()))) &&
            ((this.fareBasis==null && other.getFareBasis()==null) || 
             (this.fareBasis!=null &&
              this.fareBasis.equals(other.getFareBasis()))) &&
            ((this.vendorLocator==null && other.getVendorLocator()==null) || 
             (this.vendorLocator!=null &&
              this.vendorLocator.equals(other.getVendorLocator())));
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
        if (getEquipments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getEquipments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getEquipments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getTechnicalStops() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getTechnicalStops());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getTechnicalStops(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSeatingMap() != null) {
            _hashCode += getSeatingMap().hashCode();
        }
        _hashCode += getOrder();
        _hashCode += getStops();
        if (getDepartureAirport() != null) {
            _hashCode += getDepartureAirport().hashCode();
        }
        if (getArrivalAirport() != null) {
            _hashCode += getArrivalAirport().hashCode();
        }
        if (getDepartureDate() != null) {
            _hashCode += getDepartureDate().hashCode();
        }
        if (getArrivalDate() != null) {
            _hashCode += getArrivalDate().hashCode();
        }
        if (getOperatingAirline() != null) {
            _hashCode += getOperatingAirline().hashCode();
        }
        if (getMarquetingAirline() != null) {
            _hashCode += getMarquetingAirline().hashCode();
        }
        if (getFlightNumber() != null) {
            _hashCode += getFlightNumber().hashCode();
        }
        if (getJourneyDuration() != null) {
            _hashCode += getJourneyDuration().hashCode();
        }
        if (getGroundDuration() != null) {
            _hashCode += getGroundDuration().hashCode();
        }
        if (get_class() != null) {
            _hashCode += get_class().hashCode();
        }
        if (getMeal() != null) {
            _hashCode += getMeal().hashCode();
        }
        if (getCabin() != null) {
            _hashCode += getCabin().hashCode();
        }
        if (getAirplaneType() != null) {
            _hashCode += getAirplaneType().hashCode();
        }
        if (getFareBasis() != null) {
            _hashCode += getFareBasis().hashCode();
        }
        if (getVendorLocator() != null) {
            _hashCode += getVendorLocator().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightSegment.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightSegment"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("stops");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Stops"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("departureAirport");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DepartureAirport"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("arrivalAirport");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ArrivalAirport"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("departureDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DepartureDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("arrivalDate");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ArrivalDate"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("operatingAirline");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OperatingAirline"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("marquetingAirline");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MarquetingAirline"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("flightNumber");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FlightNumber"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("journeyDuration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "JourneyDuration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "duration"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("groundDuration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "GroundDuration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "duration"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("_class");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Class"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("meal");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Meal"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cabin");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Cabin"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("airplaneType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AirplaneType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("fareBasis");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FareBasis"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("vendorLocator");
        attrField.setXmlName(new javax.xml.namespace.QName("", "VendorLocator"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("equipments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Equipments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Equipment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Equipment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("technicalStops");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TechnicalStops"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TechnicalStop"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TechnicalStop"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("seatingMap");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SeatingMap"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatingMap"));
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
