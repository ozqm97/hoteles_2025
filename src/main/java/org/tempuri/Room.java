/**
 * Room.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class Room  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private org.tempuri.MealPlan[] mealPlans;

    private java.lang.String isHighMarkup;

    private int capacityAdults;

    private int capacityKids;

    private int capacityExtras;

    private int capacityTotal;

    private float capacityChildAgeFrom;

    private float capacityChildAgeTo;

    private float capacityJuniorAgeFrom;

    private float capacityJuniorAgeTo;

    private java.lang.String roomView;

    private java.lang.String bedding;

    private java.lang.String imageURL;

    public Room() {
    }

    public Room(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           org.tempuri.MealPlan[] mealPlans,
           java.lang.String isHighMarkup,
           int capacityAdults,
           int capacityKids,
           int capacityExtras,
           int capacityTotal,
           float capacityChildAgeFrom,
           float capacityChildAgeTo,
           float capacityJuniorAgeFrom,
           float capacityJuniorAgeTo,
           java.lang.String roomView,
           java.lang.String bedding,
           java.lang.String imageURL) {
        super(
            id,
            name,
            description);
        this.mealPlans = mealPlans;
        this.isHighMarkup = isHighMarkup;
        this.capacityAdults = capacityAdults;
        this.capacityKids = capacityKids;
        this.capacityExtras = capacityExtras;
        this.capacityTotal = capacityTotal;
        this.capacityChildAgeFrom = capacityChildAgeFrom;
        this.capacityChildAgeTo = capacityChildAgeTo;
        this.capacityJuniorAgeFrom = capacityJuniorAgeFrom;
        this.capacityJuniorAgeTo = capacityJuniorAgeTo;
        this.roomView = roomView;
        this.bedding = bedding;
        this.imageURL = imageURL;
    }


    /**
     * Gets the mealPlans value for this Room.
     * 
     * @return mealPlans
     */
    public org.tempuri.MealPlan[] getMealPlans() {
        return mealPlans;
    }


    /**
     * Sets the mealPlans value for this Room.
     * 
     * @param mealPlans
     */
    public void setMealPlans(org.tempuri.MealPlan[] mealPlans) {
        this.mealPlans = mealPlans;
    }


    /**
     * Gets the isHighMarkup value for this Room.
     * 
     * @return isHighMarkup
     */
    public java.lang.String getIsHighMarkup() {
        return isHighMarkup;
    }


    /**
     * Sets the isHighMarkup value for this Room.
     * 
     * @param isHighMarkup
     */
    public void setIsHighMarkup(java.lang.String isHighMarkup) {
        this.isHighMarkup = isHighMarkup;
    }


    /**
     * Gets the capacityAdults value for this Room.
     * 
     * @return capacityAdults
     */
    public int getCapacityAdults() {
        return capacityAdults;
    }


    /**
     * Sets the capacityAdults value for this Room.
     * 
     * @param capacityAdults
     */
    public void setCapacityAdults(int capacityAdults) {
        this.capacityAdults = capacityAdults;
    }


    /**
     * Gets the capacityKids value for this Room.
     * 
     * @return capacityKids
     */
    public int getCapacityKids() {
        return capacityKids;
    }


    /**
     * Sets the capacityKids value for this Room.
     * 
     * @param capacityKids
     */
    public void setCapacityKids(int capacityKids) {
        this.capacityKids = capacityKids;
    }


    /**
     * Gets the capacityExtras value for this Room.
     * 
     * @return capacityExtras
     */
    public int getCapacityExtras() {
        return capacityExtras;
    }


    /**
     * Sets the capacityExtras value for this Room.
     * 
     * @param capacityExtras
     */
    public void setCapacityExtras(int capacityExtras) {
        this.capacityExtras = capacityExtras;
    }


    /**
     * Gets the capacityTotal value for this Room.
     * 
     * @return capacityTotal
     */
    public int getCapacityTotal() {
        return capacityTotal;
    }


    /**
     * Sets the capacityTotal value for this Room.
     * 
     * @param capacityTotal
     */
    public void setCapacityTotal(int capacityTotal) {
        this.capacityTotal = capacityTotal;
    }


    /**
     * Gets the capacityChildAgeFrom value for this Room.
     * 
     * @return capacityChildAgeFrom
     */
    public float getCapacityChildAgeFrom() {
        return capacityChildAgeFrom;
    }


    /**
     * Sets the capacityChildAgeFrom value for this Room.
     * 
     * @param capacityChildAgeFrom
     */
    public void setCapacityChildAgeFrom(float capacityChildAgeFrom) {
        this.capacityChildAgeFrom = capacityChildAgeFrom;
    }


    /**
     * Gets the capacityChildAgeTo value for this Room.
     * 
     * @return capacityChildAgeTo
     */
    public float getCapacityChildAgeTo() {
        return capacityChildAgeTo;
    }


    /**
     * Sets the capacityChildAgeTo value for this Room.
     * 
     * @param capacityChildAgeTo
     */
    public void setCapacityChildAgeTo(float capacityChildAgeTo) {
        this.capacityChildAgeTo = capacityChildAgeTo;
    }


    /**
     * Gets the capacityJuniorAgeFrom value for this Room.
     * 
     * @return capacityJuniorAgeFrom
     */
    public float getCapacityJuniorAgeFrom() {
        return capacityJuniorAgeFrom;
    }


    /**
     * Sets the capacityJuniorAgeFrom value for this Room.
     * 
     * @param capacityJuniorAgeFrom
     */
    public void setCapacityJuniorAgeFrom(float capacityJuniorAgeFrom) {
        this.capacityJuniorAgeFrom = capacityJuniorAgeFrom;
    }


    /**
     * Gets the capacityJuniorAgeTo value for this Room.
     * 
     * @return capacityJuniorAgeTo
     */
    public float getCapacityJuniorAgeTo() {
        return capacityJuniorAgeTo;
    }


    /**
     * Sets the capacityJuniorAgeTo value for this Room.
     * 
     * @param capacityJuniorAgeTo
     */
    public void setCapacityJuniorAgeTo(float capacityJuniorAgeTo) {
        this.capacityJuniorAgeTo = capacityJuniorAgeTo;
    }


    /**
     * Gets the roomView value for this Room.
     * 
     * @return roomView
     */
    public java.lang.String getRoomView() {
        return roomView;
    }


    /**
     * Sets the roomView value for this Room.
     * 
     * @param roomView
     */
    public void setRoomView(java.lang.String roomView) {
        this.roomView = roomView;
    }


    /**
     * Gets the bedding value for this Room.
     * 
     * @return bedding
     */
    public java.lang.String getBedding() {
        return bedding;
    }


    /**
     * Sets the bedding value for this Room.
     * 
     * @param bedding
     */
    public void setBedding(java.lang.String bedding) {
        this.bedding = bedding;
    }


    /**
     * Gets the imageURL value for this Room.
     * 
     * @return imageURL
     */
    public java.lang.String getImageURL() {
        return imageURL;
    }


    /**
     * Sets the imageURL value for this Room.
     * 
     * @param imageURL
     */
    public void setImageURL(java.lang.String imageURL) {
        this.imageURL = imageURL;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof Room)) return false;
        Room other = (Room) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.mealPlans==null && other.getMealPlans()==null) || 
             (this.mealPlans!=null &&
              java.util.Arrays.equals(this.mealPlans, other.getMealPlans()))) &&
            ((this.isHighMarkup==null && other.getIsHighMarkup()==null) || 
             (this.isHighMarkup!=null &&
              this.isHighMarkup.equals(other.getIsHighMarkup()))) &&
            this.capacityAdults == other.getCapacityAdults() &&
            this.capacityKids == other.getCapacityKids() &&
            this.capacityExtras == other.getCapacityExtras() &&
            this.capacityTotal == other.getCapacityTotal() &&
            this.capacityChildAgeFrom == other.getCapacityChildAgeFrom() &&
            this.capacityChildAgeTo == other.getCapacityChildAgeTo() &&
            this.capacityJuniorAgeFrom == other.getCapacityJuniorAgeFrom() &&
            this.capacityJuniorAgeTo == other.getCapacityJuniorAgeTo() &&
            ((this.roomView==null && other.getRoomView()==null) || 
             (this.roomView!=null &&
              this.roomView.equals(other.getRoomView()))) &&
            ((this.bedding==null && other.getBedding()==null) || 
             (this.bedding!=null &&
              this.bedding.equals(other.getBedding()))) &&
            ((this.imageURL==null && other.getImageURL()==null) || 
             (this.imageURL!=null &&
              this.imageURL.equals(other.getImageURL())));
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
        if (getMealPlans() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMealPlans());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMealPlans(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getIsHighMarkup() != null) {
            _hashCode += getIsHighMarkup().hashCode();
        }
        _hashCode += getCapacityAdults();
        _hashCode += getCapacityKids();
        _hashCode += getCapacityExtras();
        _hashCode += getCapacityTotal();
        _hashCode += new Float(getCapacityChildAgeFrom()).hashCode();
        _hashCode += new Float(getCapacityChildAgeTo()).hashCode();
        _hashCode += new Float(getCapacityJuniorAgeFrom()).hashCode();
        _hashCode += new Float(getCapacityJuniorAgeTo()).hashCode();
        if (getRoomView() != null) {
            _hashCode += getRoomView().hashCode();
        }
        if (getBedding() != null) {
            _hashCode += getBedding().hashCode();
        }
        if (getImageURL() != null) {
            _hashCode += getImageURL().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(Room.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Room"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mealPlans");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlans"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlan"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlan"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("isHighMarkup");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "IsHighMarkup"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityAdults");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityAdults"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityKids");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityKids"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityExtras");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityExtras"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityTotal");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityTotal"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityChildAgeFrom");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityChildAgeFrom"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityChildAgeTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityChildAgeTo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityJuniorAgeFrom");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityJuniorAgeFrom"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("capacityJuniorAgeTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "CapacityJuniorAgeTo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("roomView");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "RoomView"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bedding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Bedding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("imageURL");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ImageURL"));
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
