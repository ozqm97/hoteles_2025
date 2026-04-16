/**
 * ItineraryHotel.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ItineraryHotel  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.Address address;

    private org.tempuri.Category category;

    private org.tempuri.Contract contract;

    private org.tempuri.BaseDestination destination;

    private org.tempuri.Location location;

    private org.tempuri.ItineraryMealPlan mealPlan;

    private org.tempuri.Promotion promotions;

    private org.tempuri.ItineraryRoom room;

    private org.tempuri.BuildType property;

    private org.tempuri.PropertyManager propertyManager;

    private java.lang.String additionalCharges;

    public ItineraryHotel() {
    }

    public ItineraryHotel(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.Address address,
           org.tempuri.Category category,
           org.tempuri.Contract contract,
           org.tempuri.BaseDestination destination,
           org.tempuri.Location location,
           org.tempuri.ItineraryMealPlan mealPlan,
           org.tempuri.Promotion promotions,
           org.tempuri.ItineraryRoom room,
           org.tempuri.BuildType property,
           org.tempuri.PropertyManager propertyManager,
           java.lang.String additionalCharges) {
        super(
            id,
            name,
            description);
        this.address = address;
        this.category = category;
        this.contract = contract;
        this.destination = destination;
        this.location = location;
        this.mealPlan = mealPlan;
        this.promotions = promotions;
        this.room = room;
        this.property = property;
        this.propertyManager = propertyManager;
        this.additionalCharges = additionalCharges;
    }


    /**
     * Gets the address value for this ItineraryHotel.
     * 
     * @return address
     */
    public org.tempuri.Address getAddress() {
        return address;
    }


    /**
     * Sets the address value for this ItineraryHotel.
     * 
     * @param address
     */
    public void setAddress(org.tempuri.Address address) {
        this.address = address;
    }


    /**
     * Gets the category value for this ItineraryHotel.
     * 
     * @return category
     */
    public org.tempuri.Category getCategory() {
        return category;
    }


    /**
     * Sets the category value for this ItineraryHotel.
     * 
     * @param category
     */
    public void setCategory(org.tempuri.Category category) {
        this.category = category;
    }


    /**
     * Gets the contract value for this ItineraryHotel.
     * 
     * @return contract
     */
    public org.tempuri.Contract getContract() {
        return contract;
    }


    /**
     * Sets the contract value for this ItineraryHotel.
     * 
     * @param contract
     */
    public void setContract(org.tempuri.Contract contract) {
        this.contract = contract;
    }


    /**
     * Gets the destination value for this ItineraryHotel.
     * 
     * @return destination
     */
    public org.tempuri.BaseDestination getDestination() {
        return destination;
    }


    /**
     * Sets the destination value for this ItineraryHotel.
     * 
     * @param destination
     */
    public void setDestination(org.tempuri.BaseDestination destination) {
        this.destination = destination;
    }


    /**
     * Gets the location value for this ItineraryHotel.
     * 
     * @return location
     */
    public org.tempuri.Location getLocation() {
        return location;
    }


    /**
     * Sets the location value for this ItineraryHotel.
     * 
     * @param location
     */
    public void setLocation(org.tempuri.Location location) {
        this.location = location;
    }


    /**
     * Gets the mealPlan value for this ItineraryHotel.
     * 
     * @return mealPlan
     */
    public org.tempuri.ItineraryMealPlan getMealPlan() {
        return mealPlan;
    }


    /**
     * Sets the mealPlan value for this ItineraryHotel.
     * 
     * @param mealPlan
     */
    public void setMealPlan(org.tempuri.ItineraryMealPlan mealPlan) {
        this.mealPlan = mealPlan;
    }


    /**
     * Gets the promotions value for this ItineraryHotel.
     * 
     * @return promotions
     */
    public org.tempuri.Promotion getPromotions() {
        return promotions;
    }


    /**
     * Sets the promotions value for this ItineraryHotel.
     * 
     * @param promotions
     */
    public void setPromotions(org.tempuri.Promotion promotions) {
        this.promotions = promotions;
    }


    /**
     * Gets the room value for this ItineraryHotel.
     * 
     * @return room
     */
    public org.tempuri.ItineraryRoom getRoom() {
        return room;
    }


    /**
     * Sets the room value for this ItineraryHotel.
     * 
     * @param room
     */
    public void setRoom(org.tempuri.ItineraryRoom room) {
        this.room = room;
    }


    /**
     * Gets the property value for this ItineraryHotel.
     * 
     * @return property
     */
    public org.tempuri.BuildType getProperty() {
        return property;
    }


    /**
     * Sets the property value for this ItineraryHotel.
     * 
     * @param property
     */
    public void setProperty(org.tempuri.BuildType property) {
        this.property = property;
    }


    /**
     * Gets the propertyManager value for this ItineraryHotel.
     * 
     * @return propertyManager
     */
    public org.tempuri.PropertyManager getPropertyManager() {
        return propertyManager;
    }


    /**
     * Sets the propertyManager value for this ItineraryHotel.
     * 
     * @param propertyManager
     */
    public void setPropertyManager(org.tempuri.PropertyManager propertyManager) {
        this.propertyManager = propertyManager;
    }


    /**
     * Gets the additionalCharges value for this ItineraryHotel.
     * 
     * @return additionalCharges
     */
    public java.lang.String getAdditionalCharges() {
        return additionalCharges;
    }


    /**
     * Sets the additionalCharges value for this ItineraryHotel.
     * 
     * @param additionalCharges
     */
    public void setAdditionalCharges(java.lang.String additionalCharges) {
        this.additionalCharges = additionalCharges;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ItineraryHotel)) return false;
        ItineraryHotel other = (ItineraryHotel) obj;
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
            ((this.category==null && other.getCategory()==null) || 
             (this.category!=null &&
              this.category.equals(other.getCategory()))) &&
            ((this.contract==null && other.getContract()==null) || 
             (this.contract!=null &&
              this.contract.equals(other.getContract()))) &&
            ((this.destination==null && other.getDestination()==null) || 
             (this.destination!=null &&
              this.destination.equals(other.getDestination()))) &&
            ((this.location==null && other.getLocation()==null) || 
             (this.location!=null &&
              this.location.equals(other.getLocation()))) &&
            ((this.mealPlan==null && other.getMealPlan()==null) || 
             (this.mealPlan!=null &&
              this.mealPlan.equals(other.getMealPlan()))) &&
            ((this.promotions==null && other.getPromotions()==null) || 
             (this.promotions!=null &&
              this.promotions.equals(other.getPromotions()))) &&
            ((this.room==null && other.getRoom()==null) || 
             (this.room!=null &&
              this.room.equals(other.getRoom()))) &&
            ((this.property==null && other.getProperty()==null) || 
             (this.property!=null &&
              this.property.equals(other.getProperty()))) &&
            ((this.propertyManager==null && other.getPropertyManager()==null) || 
             (this.propertyManager!=null &&
              this.propertyManager.equals(other.getPropertyManager()))) &&
            ((this.additionalCharges==null && other.getAdditionalCharges()==null) || 
             (this.additionalCharges!=null &&
              this.additionalCharges.equals(other.getAdditionalCharges())));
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
        if (getCategory() != null) {
            _hashCode += getCategory().hashCode();
        }
        if (getContract() != null) {
            _hashCode += getContract().hashCode();
        }
        if (getDestination() != null) {
            _hashCode += getDestination().hashCode();
        }
        if (getLocation() != null) {
            _hashCode += getLocation().hashCode();
        }
        if (getMealPlan() != null) {
            _hashCode += getMealPlan().hashCode();
        }
        if (getPromotions() != null) {
            _hashCode += getPromotions().hashCode();
        }
        if (getRoom() != null) {
            _hashCode += getRoom().hashCode();
        }
        if (getProperty() != null) {
            _hashCode += getProperty().hashCode();
        }
        if (getPropertyManager() != null) {
            _hashCode += getPropertyManager().hashCode();
        }
        if (getAdditionalCharges() != null) {
            _hashCode += getAdditionalCharges().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(ItineraryHotel.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryHotel"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("address");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Address"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("category");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("contract");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Contract"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Contract"));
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
        elemField.setFieldName("location");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Location"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Location"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mealPlan");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlan"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryMealPlan"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promotions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Promotions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Promotion"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("room");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Room"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ItineraryRoom"));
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
        elemField.setFieldName("propertyManager");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "PropertyManager"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "PropertyManager"));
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
