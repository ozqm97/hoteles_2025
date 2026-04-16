/**
 * JP_SearchSegmentFlight.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentFlight  implements java.io.Serializable {
    private java.lang.String countryOfResidence;

    private es.juniper.www.webservice._2007.JP_RouteDispo[] routes;

    private es.juniper.www.webservice._2007.JP_FlightDiscount discount;

    private es.juniper.www.webservice._2007.JP_Airline[] airlines;

    private es.juniper.www.webservice._2007.JP_CabinType cabin;  // attribute

    private java.lang.String _class;  // attribute

    private boolean lowCost;  // attribute

    private int stops;  // attribute

    public JP_SearchSegmentFlight() {
    }

    public JP_SearchSegmentFlight(
           java.lang.String countryOfResidence,
           es.juniper.www.webservice._2007.JP_RouteDispo[] routes,
           es.juniper.www.webservice._2007.JP_FlightDiscount discount,
           es.juniper.www.webservice._2007.JP_Airline[] airlines,
           es.juniper.www.webservice._2007.JP_CabinType cabin,
           java.lang.String _class,
           boolean lowCost,
           int stops) {
           this.countryOfResidence = countryOfResidence;
           this.routes = routes;
           this.discount = discount;
           this.airlines = airlines;
           this.cabin = cabin;
           this._class = _class;
           this.lowCost = lowCost;
           this.stops = stops;
    }


    /**
     * Gets the countryOfResidence value for this JP_SearchSegmentFlight.
     * 
     * @return countryOfResidence
     */
    public java.lang.String getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JP_SearchSegmentFlight.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(java.lang.String countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the routes value for this JP_SearchSegmentFlight.
     * 
     * @return routes
     */
    public es.juniper.www.webservice._2007.JP_RouteDispo[] getRoutes() {
        return routes;
    }


    /**
     * Sets the routes value for this JP_SearchSegmentFlight.
     * 
     * @param routes
     */
    public void setRoutes(es.juniper.www.webservice._2007.JP_RouteDispo[] routes) {
        this.routes = routes;
    }


    /**
     * Gets the discount value for this JP_SearchSegmentFlight.
     * 
     * @return discount
     */
    public es.juniper.www.webservice._2007.JP_FlightDiscount getDiscount() {
        return discount;
    }


    /**
     * Sets the discount value for this JP_SearchSegmentFlight.
     * 
     * @param discount
     */
    public void setDiscount(es.juniper.www.webservice._2007.JP_FlightDiscount discount) {
        this.discount = discount;
    }


    /**
     * Gets the airlines value for this JP_SearchSegmentFlight.
     * 
     * @return airlines
     */
    public es.juniper.www.webservice._2007.JP_Airline[] getAirlines() {
        return airlines;
    }


    /**
     * Sets the airlines value for this JP_SearchSegmentFlight.
     * 
     * @param airlines
     */
    public void setAirlines(es.juniper.www.webservice._2007.JP_Airline[] airlines) {
        this.airlines = airlines;
    }


    /**
     * Gets the cabin value for this JP_SearchSegmentFlight.
     * 
     * @return cabin
     */
    public es.juniper.www.webservice._2007.JP_CabinType getCabin() {
        return cabin;
    }


    /**
     * Sets the cabin value for this JP_SearchSegmentFlight.
     * 
     * @param cabin
     */
    public void setCabin(es.juniper.www.webservice._2007.JP_CabinType cabin) {
        this.cabin = cabin;
    }


    /**
     * Gets the _class value for this JP_SearchSegmentFlight.
     * 
     * @return _class
     */
    public java.lang.String get_class() {
        return _class;
    }


    /**
     * Sets the _class value for this JP_SearchSegmentFlight.
     * 
     * @param _class
     */
    public void set_class(java.lang.String _class) {
        this._class = _class;
    }


    /**
     * Gets the lowCost value for this JP_SearchSegmentFlight.
     * 
     * @return lowCost
     */
    public boolean isLowCost() {
        return lowCost;
    }


    /**
     * Sets the lowCost value for this JP_SearchSegmentFlight.
     * 
     * @param lowCost
     */
    public void setLowCost(boolean lowCost) {
        this.lowCost = lowCost;
    }


    /**
     * Gets the stops value for this JP_SearchSegmentFlight.
     * 
     * @return stops
     */
    public int getStops() {
        return stops;
    }


    /**
     * Sets the stops value for this JP_SearchSegmentFlight.
     * 
     * @param stops
     */
    public void setStops(int stops) {
        this.stops = stops;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentFlight)) return false;
        JP_SearchSegmentFlight other = (JP_SearchSegmentFlight) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.countryOfResidence==null && other.getCountryOfResidence()==null) || 
             (this.countryOfResidence!=null &&
              this.countryOfResidence.equals(other.getCountryOfResidence()))) &&
            ((this.routes==null && other.getRoutes()==null) || 
             (this.routes!=null &&
              java.util.Arrays.equals(this.routes, other.getRoutes()))) &&
            ((this.discount==null && other.getDiscount()==null) || 
             (this.discount!=null &&
              this.discount.equals(other.getDiscount()))) &&
            ((this.airlines==null && other.getAirlines()==null) || 
             (this.airlines!=null &&
              java.util.Arrays.equals(this.airlines, other.getAirlines()))) &&
            ((this.cabin==null && other.getCabin()==null) || 
             (this.cabin!=null &&
              this.cabin.equals(other.getCabin()))) &&
            ((this._class==null && other.get_class()==null) || 
             (this._class!=null &&
              this._class.equals(other.get_class()))) &&
            this.lowCost == other.isLowCost() &&
            this.stops == other.getStops();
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
        if (getCountryOfResidence() != null) {
            _hashCode += getCountryOfResidence().hashCode();
        }
        if (getRoutes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRoutes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRoutes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDiscount() != null) {
            _hashCode += getDiscount().hashCode();
        }
        if (getAirlines() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getAirlines());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getAirlines(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCabin() != null) {
            _hashCode += getCabin().hashCode();
        }
        if (get_class() != null) {
            _hashCode += get_class().hashCode();
        }
        _hashCode += (isLowCost() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getStops();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentFlight.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentFlight"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cabin");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Cabin"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CabinType"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("_class");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Class"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("lowCost");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LowCost"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("stops");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Stops"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("routes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Routes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RouteDispo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Route"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("discount");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Discount"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightDiscount"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("airlines");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Airlines"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Airline"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Airline"));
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
