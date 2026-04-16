/**
 * JP_PackageContent.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_PackageContent  implements java.io.Serializable {
    private java.lang.String packageName;

    private es.juniper.www.webservice._2007.JP_PackageZone[] origins;

    private es.juniper.www.webservice._2007.JP_PackageZone[] destinations;

    private es.juniper.www.webservice._2007.JP_PackageZone[] stayDestinations;

    private es.juniper.www.webservice._2007.JP_PackageDate[] dates;

    private es.juniper.www.webservice._2007.JP_PriceFrom[] prices;

    private java.lang.String[] images;

    private es.juniper.www.webservice._2007.JP_Description[] descriptions;

    private es.juniper.www.webservice._2007.JP_PackageItinerary[] itineraries;

    private es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] packageCalendarPriceItems;

    private es.juniper.www.webservice._2007.JP_ProductType[] productTypes;

    private java.lang.String code;  // attribute

    private org.apache.axis.types.Duration duration;  // attribute

    private boolean master;  // attribute

    public JP_PackageContent() {
    }

    public JP_PackageContent(
           java.lang.String packageName,
           es.juniper.www.webservice._2007.JP_PackageZone[] origins,
           es.juniper.www.webservice._2007.JP_PackageZone[] destinations,
           es.juniper.www.webservice._2007.JP_PackageZone[] stayDestinations,
           es.juniper.www.webservice._2007.JP_PackageDate[] dates,
           es.juniper.www.webservice._2007.JP_PriceFrom[] prices,
           java.lang.String[] images,
           es.juniper.www.webservice._2007.JP_Description[] descriptions,
           es.juniper.www.webservice._2007.JP_PackageItinerary[] itineraries,
           es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] packageCalendarPriceItems,
           es.juniper.www.webservice._2007.JP_ProductType[] productTypes,
           java.lang.String code,
           org.apache.axis.types.Duration duration,
           boolean master) {
           this.packageName = packageName;
           this.origins = origins;
           this.destinations = destinations;
           this.stayDestinations = stayDestinations;
           this.dates = dates;
           this.prices = prices;
           this.images = images;
           this.descriptions = descriptions;
           this.itineraries = itineraries;
           this.packageCalendarPriceItems = packageCalendarPriceItems;
           this.productTypes = productTypes;
           this.code = code;
           this.duration = duration;
           this.master = master;
    }


    /**
     * Gets the packageName value for this JP_PackageContent.
     * 
     * @return packageName
     */
    public java.lang.String getPackageName() {
        return packageName;
    }


    /**
     * Sets the packageName value for this JP_PackageContent.
     * 
     * @param packageName
     */
    public void setPackageName(java.lang.String packageName) {
        this.packageName = packageName;
    }


    /**
     * Gets the origins value for this JP_PackageContent.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_PackageZone[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_PackageContent.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_PackageZone[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_PackageContent.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_PackageZone[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_PackageContent.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_PackageZone[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the stayDestinations value for this JP_PackageContent.
     * 
     * @return stayDestinations
     */
    public es.juniper.www.webservice._2007.JP_PackageZone[] getStayDestinations() {
        return stayDestinations;
    }


    /**
     * Sets the stayDestinations value for this JP_PackageContent.
     * 
     * @param stayDestinations
     */
    public void setStayDestinations(es.juniper.www.webservice._2007.JP_PackageZone[] stayDestinations) {
        this.stayDestinations = stayDestinations;
    }


    /**
     * Gets the dates value for this JP_PackageContent.
     * 
     * @return dates
     */
    public es.juniper.www.webservice._2007.JP_PackageDate[] getDates() {
        return dates;
    }


    /**
     * Sets the dates value for this JP_PackageContent.
     * 
     * @param dates
     */
    public void setDates(es.juniper.www.webservice._2007.JP_PackageDate[] dates) {
        this.dates = dates;
    }


    /**
     * Gets the prices value for this JP_PackageContent.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_PriceFrom[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_PackageContent.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_PriceFrom[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the images value for this JP_PackageContent.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_PackageContent.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the descriptions value for this JP_PackageContent.
     * 
     * @return descriptions
     */
    public es.juniper.www.webservice._2007.JP_Description[] getDescriptions() {
        return descriptions;
    }


    /**
     * Sets the descriptions value for this JP_PackageContent.
     * 
     * @param descriptions
     */
    public void setDescriptions(es.juniper.www.webservice._2007.JP_Description[] descriptions) {
        this.descriptions = descriptions;
    }


    /**
     * Gets the itineraries value for this JP_PackageContent.
     * 
     * @return itineraries
     */
    public es.juniper.www.webservice._2007.JP_PackageItinerary[] getItineraries() {
        return itineraries;
    }


    /**
     * Sets the itineraries value for this JP_PackageContent.
     * 
     * @param itineraries
     */
    public void setItineraries(es.juniper.www.webservice._2007.JP_PackageItinerary[] itineraries) {
        this.itineraries = itineraries;
    }


    /**
     * Gets the packageCalendarPriceItems value for this JP_PackageContent.
     * 
     * @return packageCalendarPriceItems
     */
    public es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] getPackageCalendarPriceItems() {
        return packageCalendarPriceItems;
    }


    /**
     * Sets the packageCalendarPriceItems value for this JP_PackageContent.
     * 
     * @param packageCalendarPriceItems
     */
    public void setPackageCalendarPriceItems(es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[][] packageCalendarPriceItems) {
        this.packageCalendarPriceItems = packageCalendarPriceItems;
    }

    public es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[] getPackageCalendarPriceItems(int i) {
        return this.packageCalendarPriceItems[i];
    }

    public void setPackageCalendarPriceItems(int i, es.juniper.www.webservice._2007.JP_PackageCalendarPriceItem[] _value) {
        this.packageCalendarPriceItems[i] = _value;
    }


    /**
     * Gets the productTypes value for this JP_PackageContent.
     * 
     * @return productTypes
     */
    public es.juniper.www.webservice._2007.JP_ProductType[] getProductTypes() {
        return productTypes;
    }


    /**
     * Sets the productTypes value for this JP_PackageContent.
     * 
     * @param productTypes
     */
    public void setProductTypes(es.juniper.www.webservice._2007.JP_ProductType[] productTypes) {
        this.productTypes = productTypes;
    }


    /**
     * Gets the code value for this JP_PackageContent.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_PackageContent.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the duration value for this JP_PackageContent.
     * 
     * @return duration
     */
    public org.apache.axis.types.Duration getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this JP_PackageContent.
     * 
     * @param duration
     */
    public void setDuration(org.apache.axis.types.Duration duration) {
        this.duration = duration;
    }


    /**
     * Gets the master value for this JP_PackageContent.
     * 
     * @return master
     */
    public boolean isMaster() {
        return master;
    }


    /**
     * Sets the master value for this JP_PackageContent.
     * 
     * @param master
     */
    public void setMaster(boolean master) {
        this.master = master;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_PackageContent)) return false;
        JP_PackageContent other = (JP_PackageContent) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.packageName==null && other.getPackageName()==null) || 
             (this.packageName!=null &&
              this.packageName.equals(other.getPackageName()))) &&
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
            ((this.stayDestinations==null && other.getStayDestinations()==null) || 
             (this.stayDestinations!=null &&
              java.util.Arrays.equals(this.stayDestinations, other.getStayDestinations()))) &&
            ((this.dates==null && other.getDates()==null) || 
             (this.dates!=null &&
              java.util.Arrays.equals(this.dates, other.getDates()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.descriptions==null && other.getDescriptions()==null) || 
             (this.descriptions!=null &&
              java.util.Arrays.equals(this.descriptions, other.getDescriptions()))) &&
            ((this.itineraries==null && other.getItineraries()==null) || 
             (this.itineraries!=null &&
              java.util.Arrays.equals(this.itineraries, other.getItineraries()))) &&
            ((this.packageCalendarPriceItems==null && other.getPackageCalendarPriceItems()==null) || 
             (this.packageCalendarPriceItems!=null &&
              java.util.Arrays.equals(this.packageCalendarPriceItems, other.getPackageCalendarPriceItems()))) &&
            ((this.productTypes==null && other.getProductTypes()==null) || 
             (this.productTypes!=null &&
              java.util.Arrays.equals(this.productTypes, other.getProductTypes()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.duration==null && other.getDuration()==null) || 
             (this.duration!=null &&
              this.duration.equals(other.getDuration()))) &&
            this.master == other.isMaster();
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
        if (getPackageName() != null) {
            _hashCode += getPackageName().hashCode();
        }
        if (getOrigins() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOrigins());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOrigins(), i);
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
        if (getStayDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStayDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStayDestinations(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getImages() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getImages());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getImages(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDescriptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDescriptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDescriptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getItineraries() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getItineraries());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getItineraries(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getPackageCalendarPriceItems() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPackageCalendarPriceItems());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPackageCalendarPriceItems(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getProductTypes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getProductTypes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getProductTypes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getDuration() != null) {
            _hashCode += getDuration().hashCode();
        }
        _hashCode += (isMaster() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_PackageContent.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageContent"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("duration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Duration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "duration"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("master");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Master"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageName");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageName"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("origins");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origins"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageZone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageZone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageZone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageZone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stayDestinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StayDestinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageZone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageZone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("dates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Dates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageDate"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PriceFrom"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("images");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Images"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Image"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("descriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Descriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Description"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("itineraries");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Itineraries"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageItinerary"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Itinerary"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("packageCalendarPriceItems");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PackageCalendarPriceItems"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_PackageCalendarPriceItems"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("productTypes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductTypes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ProductType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ProductType"));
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
