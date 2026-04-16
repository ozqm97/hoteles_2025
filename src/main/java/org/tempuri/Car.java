/**
 * Car.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Car  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.Zones zones;

    private org.tempuri.Type type;

    private org.tempuri.Image image;

    private boolean airConditioning;

    private boolean airBags;

    private int doors;

    private int passengers;

    private int suitcases;

    private java.lang.String transmission;

    private org.tempuri.City city;

    private org.tempuri.AgencyCommissionConfiguration commission;

    private org.tempuri.Rate rate;

    private org.tempuri.RateDistance rateDistance;

    private AvailabilityStatus status;

    private int branchId;

    private java.lang.String branchName;

    private org.tempuri.Address branchAddress;

    private java.lang.String branchImage;

    private java.lang.String policies;

    private org.tempuri.Branch dropOff;

    private org.tempuri.Operator operator;

    private java.lang.String cityCodePick;

    private java.lang.String cityCodeDrop;

    private java.lang.String currency;

    private java.lang.String datePick;

    private java.lang.String dateDrop;

    private boolean AC;  // attribute

    private int baggage;  // attribute

    private int paxCapacity;  // attribute

    public Car() {
    }

    public Car(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           boolean AC,
           int baggage,
           int paxCapacity,
           org.tempuri.Zones zones,
           org.tempuri.Type type,
           org.tempuri.Image image,
           boolean airConditioning,
           boolean airBags,
           int doors,
           int passengers,
           int suitcases,
           java.lang.String transmission,
           org.tempuri.City city,
           org.tempuri.AgencyCommissionConfiguration commission,
           org.tempuri.Rate rate,
           org.tempuri.RateDistance rateDistance,
           AvailabilityStatus status,
           int branchId,
           java.lang.String branchName,
           org.tempuri.Address branchAddress,
           java.lang.String branchImage,
           java.lang.String policies,
           org.tempuri.Branch dropOff,
           org.tempuri.Operator operator,
           java.lang.String cityCodePick,
           java.lang.String cityCodeDrop,
           java.lang.String currency,
           java.lang.String datePick,
           java.lang.String dateDrop) {
        super(
            id,
            name,
            description);
        this.AC = AC;
        this.baggage = baggage;
        this.paxCapacity = paxCapacity;
        this.zones = zones;
        this.type = type;
        this.image = image;
        this.airConditioning = airConditioning;
        this.airBags = airBags;
        this.doors = doors;
        this.passengers = passengers;
        this.suitcases = suitcases;
        this.transmission = transmission;
        this.city = city;
        this.commission = commission;
        this.rate = rate;
        this.rateDistance = rateDistance;
        this.status = status;
        this.branchId = branchId;
        this.branchName = branchName;
        this.branchAddress = branchAddress;
        this.branchImage = branchImage;
        this.policies = policies;
        this.dropOff = dropOff;
        this.operator = operator;
        this.cityCodePick = cityCodePick;
        this.cityCodeDrop = cityCodeDrop;
        this.currency = currency;
        this.datePick = datePick;
        this.dateDrop = dateDrop;
    }


    /**
     * Gets the zones value for this Car.
     * 
     * @return zones
     */
    public org.tempuri.Zones getZones() {
        return zones;
    }


    /**
     * Sets the zones value for this Car.
     * 
     * @param zones
     */
    public void setZones(org.tempuri.Zones zones) {
        this.zones = zones;
    }


    /**
     * Gets the type value for this Car.
     * 
     * @return type
     */
    public org.tempuri.Type getType() {
        return type;
    }


    /**
     * Sets the type value for this Car.
     * 
     * @param type
     */
    public void setType(org.tempuri.Type type) {
        this.type = type;
    }


    /**
     * Gets the image value for this Car.
     * 
     * @return image
     */
    public org.tempuri.Image getImage() {
        return image;
    }


    /**
     * Sets the image value for this Car.
     * 
     * @param image
     */
    public void setImage(org.tempuri.Image image) {
        this.image = image;
    }


    /**
     * Gets the airConditioning value for this Car.
     * 
     * @return airConditioning
     */
    public boolean isAirConditioning() {
        return airConditioning;
    }


    /**
     * Sets the airConditioning value for this Car.
     * 
     * @param airConditioning
     */
    public void setAirConditioning(boolean airConditioning) {
        this.airConditioning = airConditioning;
    }


    /**
     * Gets the airBags value for this Car.
     * 
     * @return airBags
     */
    public boolean isAirBags() {
        return airBags;
    }


    /**
     * Sets the airBags value for this Car.
     * 
     * @param airBags
     */
    public void setAirBags(boolean airBags) {
        this.airBags = airBags;
    }


    /**
     * Gets the doors value for this Car.
     * 
     * @return doors
     */
    public int getDoors() {
        return doors;
    }


    /**
     * Sets the doors value for this Car.
     * 
     * @param doors
     */
    public void setDoors(int doors) {
        this.doors = doors;
    }


    /**
     * Gets the passengers value for this Car.
     * 
     * @return passengers
     */
    public int getPassengers() {
        return passengers;
    }


    /**
     * Sets the passengers value for this Car.
     * 
     * @param passengers
     */
    public void setPassengers(int passengers) {
        this.passengers = passengers;
    }


    /**
     * Gets the suitcases value for this Car.
     * 
     * @return suitcases
     */
    public int getSuitcases() {
        return suitcases;
    }


    /**
     * Sets the suitcases value for this Car.
     * 
     * @param suitcases
     */
    public void setSuitcases(int suitcases) {
        this.suitcases = suitcases;
    }


    /**
     * Gets the transmission value for this Car.
     * 
     * @return transmission
     */
    public java.lang.String getTransmission() {
        return transmission;
    }


    /**
     * Sets the transmission value for this Car.
     * 
     * @param transmission
     */
    public void setTransmission(java.lang.String transmission) {
        this.transmission = transmission;
    }


    /**
     * Gets the city value for this Car.
     * 
     * @return city
     */
    public org.tempuri.City getCity() {
        return city;
    }


    /**
     * Sets the city value for this Car.
     * 
     * @param city
     */
    public void setCity(org.tempuri.City city) {
        this.city = city;
    }


    /**
     * Gets the commission value for this Car.
     * 
     * @return commission
     */
    public org.tempuri.AgencyCommissionConfiguration getCommission() {
        return commission;
    }


    /**
     * Sets the commission value for this Car.
     * 
     * @param commission
     */
    public void setCommission(org.tempuri.AgencyCommissionConfiguration commission) {
        this.commission = commission;
    }


    /**
     * Gets the rate value for this Car.
     * 
     * @return rate
     */
    public org.tempuri.Rate getRate() {
        return rate;
    }


    /**
     * Sets the rate value for this Car.
     * 
     * @param rate
     */
    public void setRate(org.tempuri.Rate rate) {
        this.rate = rate;
    }


    /**
     * Gets the rateDistance value for this Car.
     * 
     * @return rateDistance
     */
    public org.tempuri.RateDistance getRateDistance() {
        return rateDistance;
    }


    /**
     * Sets the rateDistance value for this Car.
     * 
     * @param rateDistance
     */
    public void setRateDistance(org.tempuri.RateDistance rateDistance) {
        this.rateDistance = rateDistance;
    }


    /**
     * Gets the status value for this Car.
     * 
     * @return status
     */
    public AvailabilityStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this Car.
     * 
     * @param status
     */
    public void setStatus(AvailabilityStatus status) {
        this.status = status;
    }


    /**
     * Gets the branchId value for this Car.
     * 
     * @return branchId
     */
    public int getBranchId() {
        return branchId;
    }


    /**
     * Sets the branchId value for this Car.
     * 
     * @param branchId
     */
    public void setBranchId(int branchId) {
        this.branchId = branchId;
    }


    /**
     * Gets the branchName value for this Car.
     * 
     * @return branchName
     */
    public java.lang.String getBranchName() {
        return branchName;
    }


    /**
     * Sets the branchName value for this Car.
     * 
     * @param branchName
     */
    public void setBranchName(java.lang.String branchName) {
        this.branchName = branchName;
    }


    /**
     * Gets the branchAddress value for this Car.
     * 
     * @return branchAddress
     */
    public org.tempuri.Address getBranchAddress() {
        return branchAddress;
    }


    /**
     * Sets the branchAddress value for this Car.
     * 
     * @param branchAddress
     */
    public void setBranchAddress(org.tempuri.Address branchAddress) {
        this.branchAddress = branchAddress;
    }


    /**
     * Gets the branchImage value for this Car.
     * 
     * @return branchImage
     */
    public java.lang.String getBranchImage() {
        return branchImage;
    }


    /**
     * Sets the branchImage value for this Car.
     * 
     * @param branchImage
     */
    public void setBranchImage(java.lang.String branchImage) {
        this.branchImage = branchImage;
    }


    /**
     * Gets the policies value for this Car.
     * 
     * @return policies
     */
    public java.lang.String getPolicies() {
        return policies;
    }


    /**
     * Sets the policies value for this Car.
     * 
     * @param policies
     */
    public void setPolicies(java.lang.String policies) {
        this.policies = policies;
    }


    /**
     * Gets the dropOff value for this Car.
     * 
     * @return dropOff
     */
    public org.tempuri.Branch getDropOff() {
        return dropOff;
    }


    /**
     * Sets the dropOff value for this Car.
     * 
     * @param dropOff
     */
    public void setDropOff(org.tempuri.Branch dropOff) {
        this.dropOff = dropOff;
    }


    /**
     * Gets the operator value for this Car.
     * 
     * @return operator
     */
    public org.tempuri.Operator getOperator() {
        return operator;
    }


    /**
     * Sets the operator value for this Car.
     * 
     * @param operator
     */
    public void setOperator(org.tempuri.Operator operator) {
        this.operator = operator;
    }


    /**
     * Gets the cityCodePick value for this Car.
     * 
     * @return cityCodePick
     */
    public java.lang.String getCityCodePick() {
        return cityCodePick;
    }


    /**
     * Sets the cityCodePick value for this Car.
     * 
     * @param cityCodePick
     */
    public void setCityCodePick(java.lang.String cityCodePick) {
        this.cityCodePick = cityCodePick;
    }


    /**
     * Gets the cityCodeDrop value for this Car.
     * 
     * @return cityCodeDrop
     */
    public java.lang.String getCityCodeDrop() {
        return cityCodeDrop;
    }


    /**
     * Sets the cityCodeDrop value for this Car.
     * 
     * @param cityCodeDrop
     */
    public void setCityCodeDrop(java.lang.String cityCodeDrop) {
        this.cityCodeDrop = cityCodeDrop;
    }


    /**
     * Gets the currency value for this Car.
     * 
     * @return currency
     */
    public java.lang.String getCurrency() {
        return currency;
    }


    /**
     * Sets the currency value for this Car.
     * 
     * @param currency
     */
    public void setCurrency(java.lang.String currency) {
        this.currency = currency;
    }


    /**
     * Gets the datePick value for this Car.
     * 
     * @return datePick
     */
    public java.lang.String getDatePick() {
        return datePick;
    }


    /**
     * Sets the datePick value for this Car.
     * 
     * @param datePick
     */
    public void setDatePick(java.lang.String datePick) {
        this.datePick = datePick;
    }


    /**
     * Gets the dateDrop value for this Car.
     * 
     * @return dateDrop
     */
    public java.lang.String getDateDrop() {
        return dateDrop;
    }


    /**
     * Sets the dateDrop value for this Car.
     * 
     * @param dateDrop
     */
    public void setDateDrop(java.lang.String dateDrop) {
        this.dateDrop = dateDrop;
    }


    /**
     * Gets the AC value for this Car.
     * 
     * @return AC
     */
    public boolean isAC() {
        return AC;
    }


    /**
     * Sets the AC value for this Car.
     * 
     * @param AC
     */
    public void setAC(boolean AC) {
        this.AC = AC;
    }


    /**
     * Gets the baggage value for this Car.
     * 
     * @return baggage
     */
    public int getBaggage() {
        return baggage;
    }


    /**
     * Sets the baggage value for this Car.
     * 
     * @param baggage
     */
    public void setBaggage(int baggage) {
        this.baggage = baggage;
    }


    /**
     * Gets the paxCapacity value for this Car.
     * 
     * @return paxCapacity
     */
    public int getPaxCapacity() {
        return paxCapacity;
    }


    /**
     * Sets the paxCapacity value for this Car.
     * 
     * @param paxCapacity
     */
    public void setPaxCapacity(int paxCapacity) {
        this.paxCapacity = paxCapacity;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Car)) return false;
        Car other = (Car) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.zones==null && other.getZones()==null) || 
             (this.zones!=null &&
              this.zones.equals(other.getZones()))) &&
            ((this.type==null && other.getType()==null) || 
             (this.type!=null &&
              this.type.equals(other.getType()))) &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage()))) &&
            this.airConditioning == other.isAirConditioning() &&
            this.airBags == other.isAirBags() &&
            this.doors == other.getDoors() &&
            this.passengers == other.getPassengers() &&
            this.suitcases == other.getSuitcases() &&
            ((this.transmission==null && other.getTransmission()==null) || 
             (this.transmission!=null &&
              this.transmission.equals(other.getTransmission()))) &&
            ((this.city==null && other.getCity()==null) || 
             (this.city!=null &&
              this.city.equals(other.getCity()))) &&
            ((this.commission==null && other.getCommission()==null) || 
             (this.commission!=null &&
              this.commission.equals(other.getCommission()))) &&
            ((this.rate==null && other.getRate()==null) || 
             (this.rate!=null &&
              this.rate.equals(other.getRate()))) &&
            ((this.rateDistance==null && other.getRateDistance()==null) || 
             (this.rateDistance!=null &&
              this.rateDistance.equals(other.getRateDistance()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            this.branchId == other.getBranchId() &&
            ((this.branchName==null && other.getBranchName()==null) || 
             (this.branchName!=null &&
              this.branchName.equals(other.getBranchName()))) &&
            ((this.branchAddress==null && other.getBranchAddress()==null) || 
             (this.branchAddress!=null &&
              this.branchAddress.equals(other.getBranchAddress()))) &&
            ((this.branchImage==null && other.getBranchImage()==null) || 
             (this.branchImage!=null &&
              this.branchImage.equals(other.getBranchImage()))) &&
            ((this.policies==null && other.getPolicies()==null) || 
             (this.policies!=null &&
              this.policies.equals(other.getPolicies()))) &&
            ((this.dropOff==null && other.getDropOff()==null) || 
             (this.dropOff!=null &&
              this.dropOff.equals(other.getDropOff()))) &&
            ((this.operator==null && other.getOperator()==null) || 
             (this.operator!=null &&
              this.operator.equals(other.getOperator()))) &&
            ((this.cityCodePick==null && other.getCityCodePick()==null) || 
             (this.cityCodePick!=null &&
              this.cityCodePick.equals(other.getCityCodePick()))) &&
            ((this.cityCodeDrop==null && other.getCityCodeDrop()==null) || 
             (this.cityCodeDrop!=null &&
              this.cityCodeDrop.equals(other.getCityCodeDrop()))) &&
            ((this.currency==null && other.getCurrency()==null) || 
             (this.currency!=null &&
              this.currency.equals(other.getCurrency()))) &&
            ((this.datePick==null && other.getDatePick()==null) || 
             (this.datePick!=null &&
              this.datePick.equals(other.getDatePick()))) &&
            ((this.dateDrop==null && other.getDateDrop()==null) || 
             (this.dateDrop!=null &&
              this.dateDrop.equals(other.getDateDrop()))) &&
            this.AC == other.isAC() &&
            this.baggage == other.getBaggage() &&
            this.paxCapacity == other.getPaxCapacity();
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
        if (getZones() != null) {
            _hashCode += getZones().hashCode();
        }
        if (getType() != null) {
            _hashCode += getType().hashCode();
        }
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        _hashCode += (isAirConditioning() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isAirBags() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getDoors();
        _hashCode += getPassengers();
        _hashCode += getSuitcases();
        if (getTransmission() != null) {
            _hashCode += getTransmission().hashCode();
        }
        if (getCity() != null) {
            _hashCode += getCity().hashCode();
        }
        if (getCommission() != null) {
            _hashCode += getCommission().hashCode();
        }
        if (getRate() != null) {
            _hashCode += getRate().hashCode();
        }
        if (getRateDistance() != null) {
            _hashCode += getRateDistance().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        _hashCode += getBranchId();
        if (getBranchName() != null) {
            _hashCode += getBranchName().hashCode();
        }
        if (getBranchAddress() != null) {
            _hashCode += getBranchAddress().hashCode();
        }
        if (getBranchImage() != null) {
            _hashCode += getBranchImage().hashCode();
        }
        if (getPolicies() != null) {
            _hashCode += getPolicies().hashCode();
        }
        if (getDropOff() != null) {
            _hashCode += getDropOff().hashCode();
        }
        if (getOperator() != null) {
            _hashCode += getOperator().hashCode();
        }
        if (getCityCodePick() != null) {
            _hashCode += getCityCodePick().hashCode();
        }
        if (getCityCodeDrop() != null) {
            _hashCode += getCityCodeDrop().hashCode();
        }
        if (getCurrency() != null) {
            _hashCode += getCurrency().hashCode();
        }
        if (getDatePick() != null) {
            _hashCode += getDatePick().hashCode();
        }
        if (getDateDrop() != null) {
            _hashCode += getDateDrop().hashCode();
        }
        _hashCode += (isAC() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getBaggage();
        _hashCode += getPaxCapacity();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Car.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Car"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("AC");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AC"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("baggage");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Baggage"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("paxCapacity");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PaxCapacity"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Zones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Zones"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("type");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Type"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Type"));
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
        elemField.setFieldName("airConditioning");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AirConditioning"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airBags");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "AirBags"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("doors");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Doors"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("passengers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Passengers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("suitcases");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Suitcases"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("transmission");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Transmission"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("city");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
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
        elemField.setFieldName("rate");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Rate"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Rate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rateDistance");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "RateDistance"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RateDistance"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("status");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Status"));
        elemField.setXmlType(new javax.xml.namespace.QName("", "AvailabilityStatus"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("branchId");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BranchId"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("branchName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BranchName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("branchAddress");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BranchAddress"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("branchImage");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BranchImage"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("policies");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Policies"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dropOff");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DropOff"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Branch"));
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
        elemField.setFieldName("cityCodePick");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CityCodePick"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cityCodeDrop");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CityCodeDrop"));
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
        elemField.setFieldName("datePick");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DatePick"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dateDrop");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "DateDrop"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
