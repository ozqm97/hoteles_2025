/**
 * ListResponseFilters.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package org.tempuri;

public class ListResponseFilters  implements java.io.Serializable {
    private org.tempuri.Category[] categories;

    private org.tempuri.Chain[] chains;

    private org.tempuri.City[] cities;

    private org.tempuri.BaseDestination[] destinations;

    private org.tempuri.Location[] locations;

    private org.tempuri.Meal[] mealPlans;

    private org.tempuri.Range prices;

    private org.tempuri.Promotion[] promotions;

    private org.tempuri.ReviewFilter[] reviews;

    private org.tempuri.Service[] services;

    private org.tempuri.Theme[] themes;

    public ListResponseFilters() {
    }

    public ListResponseFilters(
           org.tempuri.Category[] categories,
           org.tempuri.Chain[] chains,
           org.tempuri.City[] cities,
           org.tempuri.BaseDestination[] destinations,
           org.tempuri.Location[] locations,
           org.tempuri.Meal[] mealPlans,
           org.tempuri.Range prices,
           org.tempuri.Promotion[] promotions,
           org.tempuri.ReviewFilter[] reviews,
           org.tempuri.Service[] services,
           org.tempuri.Theme[] themes) {
           this.categories = categories;
           this.chains = chains;
           this.cities = cities;
           this.destinations = destinations;
           this.locations = locations;
           this.mealPlans = mealPlans;
           this.prices = prices;
           this.promotions = promotions;
           this.reviews = reviews;
           this.services = services;
           this.themes = themes;
    }


    /**
     * Gets the categories value for this ListResponseFilters.
     * 
     * @return categories
     */
    public org.tempuri.Category[] getCategories() {
        return categories;
    }


    /**
     * Sets the categories value for this ListResponseFilters.
     * 
     * @param categories
     */
    public void setCategories(org.tempuri.Category[] categories) {
        this.categories = categories;
    }


    /**
     * Gets the chains value for this ListResponseFilters.
     * 
     * @return chains
     */
    public org.tempuri.Chain[] getChains() {
        return chains;
    }


    /**
     * Sets the chains value for this ListResponseFilters.
     * 
     * @param chains
     */
    public void setChains(org.tempuri.Chain[] chains) {
        this.chains = chains;
    }


    /**
     * Gets the cities value for this ListResponseFilters.
     * 
     * @return cities
     */
    public org.tempuri.City[] getCities() {
        return cities;
    }


    /**
     * Sets the cities value for this ListResponseFilters.
     * 
     * @param cities
     */
    public void setCities(org.tempuri.City[] cities) {
        this.cities = cities;
    }


    /**
     * Gets the destinations value for this ListResponseFilters.
     * 
     * @return destinations
     */
    public org.tempuri.BaseDestination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this ListResponseFilters.
     * 
     * @param destinations
     */
    public void setDestinations(org.tempuri.BaseDestination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the locations value for this ListResponseFilters.
     * 
     * @return locations
     */
    public org.tempuri.Location[] getLocations() {
        return locations;
    }


    /**
     * Sets the locations value for this ListResponseFilters.
     * 
     * @param locations
     */
    public void setLocations(org.tempuri.Location[] locations) {
        this.locations = locations;
    }


    /**
     * Gets the mealPlans value for this ListResponseFilters.
     * 
     * @return mealPlans
     */
    public org.tempuri.Meal[] getMealPlans() {
        return mealPlans;
    }


    /**
     * Sets the mealPlans value for this ListResponseFilters.
     * 
     * @param mealPlans
     */
    public void setMealPlans(org.tempuri.Meal[] mealPlans) {
        this.mealPlans = mealPlans;
    }


    /**
     * Gets the prices value for this ListResponseFilters.
     * 
     * @return prices
     */
    public org.tempuri.Range getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this ListResponseFilters.
     * 
     * @param prices
     */
    public void setPrices(org.tempuri.Range prices) {
        this.prices = prices;
    }


    /**
     * Gets the promotions value for this ListResponseFilters.
     * 
     * @return promotions
     */
    public org.tempuri.Promotion[] getPromotions() {
        return promotions;
    }


    /**
     * Sets the promotions value for this ListResponseFilters.
     * 
     * @param promotions
     */
    public void setPromotions(org.tempuri.Promotion[] promotions) {
        this.promotions = promotions;
    }


    /**
     * Gets the reviews value for this ListResponseFilters.
     * 
     * @return reviews
     */
    public org.tempuri.ReviewFilter[] getReviews() {
        return reviews;
    }


    /**
     * Sets the reviews value for this ListResponseFilters.
     * 
     * @param reviews
     */
    public void setReviews(org.tempuri.ReviewFilter[] reviews) {
        this.reviews = reviews;
    }

    public org.tempuri.ReviewFilter getReviews(int i) {
        return this.reviews[i];
    }

    public void setReviews(int i, org.tempuri.ReviewFilter _value) {
        this.reviews[i] = _value;
    }


    /**
     * Gets the services value for this ListResponseFilters.
     * 
     * @return services
     */
    public org.tempuri.Service[] getServices() {
        return services;
    }


    /**
     * Sets the services value for this ListResponseFilters.
     * 
     * @param services
     */
    public void setServices(org.tempuri.Service[] services) {
        this.services = services;
    }


    /**
     * Gets the themes value for this ListResponseFilters.
     * 
     * @return themes
     */
    public org.tempuri.Theme[] getThemes() {
        return themes;
    }


    /**
     * Sets the themes value for this ListResponseFilters.
     * 
     * @param themes
     */
    public void setThemes(org.tempuri.Theme[] themes) {
        this.themes = themes;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof ListResponseFilters)) return false;
        ListResponseFilters other = (ListResponseFilters) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.categories==null && other.getCategories()==null) || 
             (this.categories!=null &&
              java.util.Arrays.equals(this.categories, other.getCategories()))) &&
            ((this.chains==null && other.getChains()==null) || 
             (this.chains!=null &&
              java.util.Arrays.equals(this.chains, other.getChains()))) &&
            ((this.cities==null && other.getCities()==null) || 
             (this.cities!=null &&
              java.util.Arrays.equals(this.cities, other.getCities()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.locations==null && other.getLocations()==null) || 
             (this.locations!=null &&
              java.util.Arrays.equals(this.locations, other.getLocations()))) &&
            ((this.mealPlans==null && other.getMealPlans()==null) || 
             (this.mealPlans!=null &&
              java.util.Arrays.equals(this.mealPlans, other.getMealPlans()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              this.prices.equals(other.getPrices()))) &&
            ((this.promotions==null && other.getPromotions()==null) || 
             (this.promotions!=null &&
              java.util.Arrays.equals(this.promotions, other.getPromotions()))) &&
            ((this.reviews==null && other.getReviews()==null) || 
             (this.reviews!=null &&
              java.util.Arrays.equals(this.reviews, other.getReviews()))) &&
            ((this.services==null && other.getServices()==null) || 
             (this.services!=null &&
              java.util.Arrays.equals(this.services, other.getServices()))) &&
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
        int _hashCode = 1;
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
        if (getChains() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getChains());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getChains(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCities() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCities());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCities(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getLocations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getLocations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getLocations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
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
        if (getPrices() != null) {
            _hashCode += getPrices().hashCode();
        }
        if (getPromotions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPromotions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPromotions(), i);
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
        new org.apache.axis.description.TypeDesc(ListResponseFilters.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ListResponseFilters"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("categories");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Categories"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Category"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("chains");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Chains"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Chain"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("cities");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Cities"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "City"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "BaseDestination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Destination"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("locations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Locations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Location"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Location"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("mealPlans");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "MealPlans"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Meal"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Meal"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Range"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("promotions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Promotions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "Promotion"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://tempuri.org/", "Promotion"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reviews");
        elemField.setXmlName(new javax.xml.namespace.QName("http://tempuri.org/", "Reviews"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://tempuri.org/", "ReviewFilter"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
