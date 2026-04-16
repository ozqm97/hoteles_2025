/**
 * RoomRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class RoomRate  extends org.tempuri.BaseCatalogClass  implements java.io.Serializable {
    private java.lang.String bedding;

    private boolean adultOnly;

    private int adults;

    private int children;

    private float childrenAgeFrom;

    private float childrenAgeTo;

    private int extras;

    private org.tempuri.MealPlan[] mealPlans;

    private org.tempuri.Service[] services;

    private java.lang.String image;

    public RoomRate() {
    }

    public RoomRate(
           java.lang.String id,
           java.lang.String name,
           java.lang.String description,
           java.lang.String bedding,
           boolean adultOnly,
           int adults,
           int children,
           float childrenAgeFrom,
           float childrenAgeTo,
           int extras,
           org.tempuri.MealPlan[] mealPlans,
           org.tempuri.Service[] services,
           java.lang.String image) {
        super(
            id,
            name,
            description);
        this.bedding = bedding;
        this.adultOnly = adultOnly;
        this.adults = adults;
        this.children = children;
        this.childrenAgeFrom = childrenAgeFrom;
        this.childrenAgeTo = childrenAgeTo;
        this.extras = extras;
        this.mealPlans = mealPlans;
        this.services = services;
        this.image = image;
    }


    /**
     * Gets the bedding value for this RoomRate.
     * 
     * @return bedding
     */
    public java.lang.String getBedding() {
        return bedding;
    }


    /**
     * Sets the bedding value for this RoomRate.
     * 
     * @param bedding
     */
    public void setBedding(java.lang.String bedding) {
        this.bedding = bedding;
    }


    /**
     * Gets the adultOnly value for this RoomRate.
     * 
     * @return adultOnly
     */
    public boolean isAdultOnly() {
        return adultOnly;
    }


    /**
     * Sets the adultOnly value for this RoomRate.
     * 
     * @param adultOnly
     */
    public void setAdultOnly(boolean adultOnly) {
        this.adultOnly = adultOnly;
    }


    /**
     * Gets the adults value for this RoomRate.
     * 
     * @return adults
     */
    public int getAdults() {
        return adults;
    }


    /**
     * Sets the adults value for this RoomRate.
     * 
     * @param adults
     */
    public void setAdults(int adults) {
        this.adults = adults;
    }


    /**
     * Gets the children value for this RoomRate.
     * 
     * @return children
     */
    public int getChildren() {
        return children;
    }


    /**
     * Sets the children value for this RoomRate.
     * 
     * @param children
     */
    public void setChildren(int children) {
        this.children = children;
    }


    /**
     * Gets the childrenAgeFrom value for this RoomRate.
     * 
     * @return childrenAgeFrom
     */
    public float getChildrenAgeFrom() {
        return childrenAgeFrom;
    }


    /**
     * Sets the childrenAgeFrom value for this RoomRate.
     * 
     * @param childrenAgeFrom
     */
    public void setChildrenAgeFrom(float childrenAgeFrom) {
        this.childrenAgeFrom = childrenAgeFrom;
    }


    /**
     * Gets the childrenAgeTo value for this RoomRate.
     * 
     * @return childrenAgeTo
     */
    public float getChildrenAgeTo() {
        return childrenAgeTo;
    }


    /**
     * Sets the childrenAgeTo value for this RoomRate.
     * 
     * @param childrenAgeTo
     */
    public void setChildrenAgeTo(float childrenAgeTo) {
        this.childrenAgeTo = childrenAgeTo;
    }


    /**
     * Gets the extras value for this RoomRate.
     * 
     * @return extras
     */
    public int getExtras() {
        return extras;
    }


    /**
     * Sets the extras value for this RoomRate.
     * 
     * @param extras
     */
    public void setExtras(int extras) {
        this.extras = extras;
    }


    /**
     * Gets the mealPlans value for this RoomRate.
     * 
     * @return mealPlans
     */
    public org.tempuri.MealPlan[] getMealPlans() {
        return mealPlans;
    }


    /**
     * Sets the mealPlans value for this RoomRate.
     * 
     * @param mealPlans
     */
    public void setMealPlans(org.tempuri.MealPlan[] mealPlans) {
        this.mealPlans = mealPlans;
    }


    /**
     * Gets the services value for this RoomRate.
     * 
     * @return services
     */
    public org.tempuri.Service[] getServices() {
        return services;
    }


    /**
     * Sets the services value for this RoomRate.
     * 
     * @param services
     */
    public void setServices(org.tempuri.Service[] services) {
        this.services = services;
    }


    /**
     * Gets the image value for this RoomRate.
     * 
     * @return image
     */
    public java.lang.String getImage() {
        return image;
    }


    /**
     * Sets the image value for this RoomRate.
     * 
     * @param image
     */
    public void setImage(java.lang.String image) {
        this.image = image;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof RoomRate)) return false;
        RoomRate other = (RoomRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.bedding==null && other.getBedding()==null) || 
             (this.bedding!=null &&
              this.bedding.equals(other.getBedding()))) &&
            this.adultOnly == other.isAdultOnly() &&
            this.adults == other.getAdults() &&
            this.children == other.getChildren() &&
            this.childrenAgeFrom == other.getChildrenAgeFrom() &&
            this.childrenAgeTo == other.getChildrenAgeTo() &&
            this.extras == other.getExtras() &&
            ((this.mealPlans==null && other.getMealPlans()==null) || 
             (this.mealPlans!=null &&
              java.util.Arrays.equals(this.mealPlans, other.getMealPlans()))) &&
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              java.util.Arrays.equals(this.services, other.getServices()))) &&
            ((this.image==null && other.getImage()==null) || 
             (this.image!=null &&
              this.image.equals(other.getImage())));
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
        if (getBedding() != null) {
            _hashCode += getBedding().hashCode();
        }
        _hashCode += (isAdultOnly() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getAdults();
        _hashCode += getChildren();
        _hashCode += new Float(getChildrenAgeFrom()).hashCode();
        _hashCode += new Float(getChildrenAgeTo()).hashCode();
        _hashCode += getExtras();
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
        if (getImage() != null) {
            _hashCode += getImage().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(RoomRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "RoomRate"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("bedding");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Bedding"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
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
        elemField.setFieldName("adults");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Adults"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("children");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Children"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenAgeFrom");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildrenAgeFrom"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("childrenAgeTo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ChildrenAgeTo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "float"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extras");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Extras"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mealPlans");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlans"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlan"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlan"));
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
        elemField.setFieldName("image");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Image"));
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
