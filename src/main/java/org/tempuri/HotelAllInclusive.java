/**
 * HotelAllInclusive.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class HotelAllInclusive  implements java.io.Serializable {
    private java.lang.String mealsDescription;

    private java.lang.String beverageDescription;

    private java.lang.String activitiesDescription;

    private java.lang.String entertainmentDescription;

    private java.lang.String servicesDescription;

    private boolean taxes;

    private java.lang.String limitations;

    public HotelAllInclusive() {
    }

    public HotelAllInclusive(
           java.lang.String mealsDescription,
           java.lang.String beverageDescription,
           java.lang.String activitiesDescription,
           java.lang.String entertainmentDescription,
           java.lang.String servicesDescription,
           boolean taxes,
           java.lang.String limitations) {
           this.mealsDescription = mealsDescription;
           this.beverageDescription = beverageDescription;
           this.activitiesDescription = activitiesDescription;
           this.entertainmentDescription = entertainmentDescription;
           this.servicesDescription = servicesDescription;
           this.taxes = taxes;
           this.limitations = limitations;
    }


    /**
     * Gets the mealsDescription value for this HotelAllInclusive.
     * 
     * @return mealsDescription
     */
    public java.lang.String getMealsDescription() {
        return mealsDescription;
    }


    /**
     * Sets the mealsDescription value for this HotelAllInclusive.
     * 
     * @param mealsDescription
     */
    public void setMealsDescription(java.lang.String mealsDescription) {
        this.mealsDescription = mealsDescription;
    }


    /**
     * Gets the beverageDescription value for this HotelAllInclusive.
     * 
     * @return beverageDescription
     */
    public java.lang.String getBeverageDescription() {
        return beverageDescription;
    }


    /**
     * Sets the beverageDescription value for this HotelAllInclusive.
     * 
     * @param beverageDescription
     */
    public void setBeverageDescription(java.lang.String beverageDescription) {
        this.beverageDescription = beverageDescription;
    }


    /**
     * Gets the activitiesDescription value for this HotelAllInclusive.
     * 
     * @return activitiesDescription
     */
    public java.lang.String getActivitiesDescription() {
        return activitiesDescription;
    }


    /**
     * Sets the activitiesDescription value for this HotelAllInclusive.
     * 
     * @param activitiesDescription
     */
    public void setActivitiesDescription(java.lang.String activitiesDescription) {
        this.activitiesDescription = activitiesDescription;
    }


    /**
     * Gets the entertainmentDescription value for this HotelAllInclusive.
     * 
     * @return entertainmentDescription
     */
    public java.lang.String getEntertainmentDescription() {
        return entertainmentDescription;
    }


    /**
     * Sets the entertainmentDescription value for this HotelAllInclusive.
     * 
     * @param entertainmentDescription
     */
    public void setEntertainmentDescription(java.lang.String entertainmentDescription) {
        this.entertainmentDescription = entertainmentDescription;
    }


    /**
     * Gets the servicesDescription value for this HotelAllInclusive.
     * 
     * @return servicesDescription
     */
    public java.lang.String getServicesDescription() {
        return servicesDescription;
    }


    /**
     * Sets the servicesDescription value for this HotelAllInclusive.
     * 
     * @param servicesDescription
     */
    public void setServicesDescription(java.lang.String servicesDescription) {
        this.servicesDescription = servicesDescription;
    }


    /**
     * Gets the taxes value for this HotelAllInclusive.
     * 
     * @return taxes
     */
    public boolean isTaxes() {
        return taxes;
    }


    /**
     * Sets the taxes value for this HotelAllInclusive.
     * 
     * @param taxes
     */
    public void setTaxes(boolean taxes) {
        this.taxes = taxes;
    }


    /**
     * Gets the limitations value for this HotelAllInclusive.
     * 
     * @return limitations
     */
    public java.lang.String getLimitations() {
        return limitations;
    }


    /**
     * Sets the limitations value for this HotelAllInclusive.
     * 
     * @param limitations
     */
    public void setLimitations(java.lang.String limitations) {
        this.limitations = limitations;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelAllInclusive)) return false;
        HotelAllInclusive other = (HotelAllInclusive) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.mealsDescription==null && other.getMealsDescription()==null) || 
             (this.mealsDescription!=null &&
              this.mealsDescription.equals(other.getMealsDescription()))) &&
            ((this.beverageDescription==null && other.getBeverageDescription()==null) || 
             (this.beverageDescription!=null &&
              this.beverageDescription.equals(other.getBeverageDescription()))) &&
            ((this.activitiesDescription==null && other.getActivitiesDescription()==null) || 
             (this.activitiesDescription!=null &&
              this.activitiesDescription.equals(other.getActivitiesDescription()))) &&
            ((this.entertainmentDescription==null && other.getEntertainmentDescription()==null) || 
             (this.entertainmentDescription!=null &&
              this.entertainmentDescription.equals(other.getEntertainmentDescription()))) &&
            ((this.servicesDescription==null && other.getServicesDescription()==null) || 
             (this.servicesDescription!=null &&
              this.servicesDescription.equals(other.getServicesDescription()))) &&
            this.taxes == other.isTaxes() &&
            ((this.limitations==null && other.getLimitations()==null) || 
             (this.limitations!=null &&
              this.limitations.equals(other.getLimitations())));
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
        if (getMealsDescription() != null) {
            _hashCode += getMealsDescription().hashCode();
        }
        if (getBeverageDescription() != null) {
            _hashCode += getBeverageDescription().hashCode();
        }
        if (getActivitiesDescription() != null) {
            _hashCode += getActivitiesDescription().hashCode();
        }
        if (getEntertainmentDescription() != null) {
            _hashCode += getEntertainmentDescription().hashCode();
        }
        if (getServicesDescription() != null) {
            _hashCode += getServicesDescription().hashCode();
        }
        _hashCode += (isTaxes() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getLimitations() != null) {
            _hashCode += getLimitations().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelAllInclusive.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "HotelAllInclusive"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mealsDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MealsDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("beverageDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "BeverageDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("activitiesDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ActivitiesDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("entertainmentDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "EntertainmentDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("servicesDescription");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "ServicesDescription"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("taxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Taxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("limitations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Limitations"));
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
