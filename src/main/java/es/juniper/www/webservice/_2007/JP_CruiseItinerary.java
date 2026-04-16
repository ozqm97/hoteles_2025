/**
 * JP_CruiseItinerary.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_CruiseItinerary  implements java.io.Serializable {
    private java.lang.String sea;

    private es.juniper.www.webservice._2007.JP_CruiseStarDay[] starDays;

    private java.lang.String[] images;

    private es.juniper.www.webservice._2007.JP_Ship ship;

    private es.juniper.www.webservice._2007.JP_Day[] route;

    private java.lang.String code;  // attribute

    private java.lang.String cruiseCode;  // attribute

    public JP_CruiseItinerary() {
    }

    public JP_CruiseItinerary(
           java.lang.String sea,
           es.juniper.www.webservice._2007.JP_CruiseStarDay[] starDays,
           java.lang.String[] images,
           es.juniper.www.webservice._2007.JP_Ship ship,
           es.juniper.www.webservice._2007.JP_Day[] route,
           java.lang.String code,
           java.lang.String cruiseCode) {
           this.sea = sea;
           this.starDays = starDays;
           this.images = images;
           this.ship = ship;
           this.route = route;
           this.code = code;
           this.cruiseCode = cruiseCode;
    }


    /**
     * Gets the sea value for this JP_CruiseItinerary.
     * 
     * @return sea
     */
    public java.lang.String getSea() {
        return sea;
    }


    /**
     * Sets the sea value for this JP_CruiseItinerary.
     * 
     * @param sea
     */
    public void setSea(java.lang.String sea) {
        this.sea = sea;
    }


    /**
     * Gets the starDays value for this JP_CruiseItinerary.
     * 
     * @return starDays
     */
    public es.juniper.www.webservice._2007.JP_CruiseStarDay[] getStarDays() {
        return starDays;
    }


    /**
     * Sets the starDays value for this JP_CruiseItinerary.
     * 
     * @param starDays
     */
    public void setStarDays(es.juniper.www.webservice._2007.JP_CruiseStarDay[] starDays) {
        this.starDays = starDays;
    }


    /**
     * Gets the images value for this JP_CruiseItinerary.
     * 
     * @return images
     */
    public java.lang.String[] getImages() {
        return images;
    }


    /**
     * Sets the images value for this JP_CruiseItinerary.
     * 
     * @param images
     */
    public void setImages(java.lang.String[] images) {
        this.images = images;
    }


    /**
     * Gets the ship value for this JP_CruiseItinerary.
     * 
     * @return ship
     */
    public es.juniper.www.webservice._2007.JP_Ship getShip() {
        return ship;
    }


    /**
     * Sets the ship value for this JP_CruiseItinerary.
     * 
     * @param ship
     */
    public void setShip(es.juniper.www.webservice._2007.JP_Ship ship) {
        this.ship = ship;
    }


    /**
     * Gets the route value for this JP_CruiseItinerary.
     * 
     * @return route
     */
    public es.juniper.www.webservice._2007.JP_Day[] getRoute() {
        return route;
    }


    /**
     * Sets the route value for this JP_CruiseItinerary.
     * 
     * @param route
     */
    public void setRoute(es.juniper.www.webservice._2007.JP_Day[] route) {
        this.route = route;
    }


    /**
     * Gets the code value for this JP_CruiseItinerary.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_CruiseItinerary.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the cruiseCode value for this JP_CruiseItinerary.
     * 
     * @return cruiseCode
     */
    public java.lang.String getCruiseCode() {
        return cruiseCode;
    }


    /**
     * Sets the cruiseCode value for this JP_CruiseItinerary.
     * 
     * @param cruiseCode
     */
    public void setCruiseCode(java.lang.String cruiseCode) {
        this.cruiseCode = cruiseCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_CruiseItinerary)) return false;
        JP_CruiseItinerary other = (JP_CruiseItinerary) obj;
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
            ((this.starDays==null && other.getStarDays()==null) || 
             (this.starDays!=null &&
              java.util.Arrays.equals(this.starDays, other.getStarDays()))) &&
            ((this.images==null && other.getImages()==null) || 
             (this.images!=null &&
              java.util.Arrays.equals(this.images, other.getImages()))) &&
            ((this.ship==null && other.getShip()==null) || 
             (this.ship!=null &&
              this.ship.equals(other.getShip()))) &&
            ((this.route==null && other.getRoute()==null) || 
             (this.route!=null &&
              java.util.Arrays.equals(this.route, other.getRoute()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.cruiseCode==null && other.getCruiseCode()==null) || 
             (this.cruiseCode!=null &&
              this.cruiseCode.equals(other.getCruiseCode())));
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
        if (getShip() != null) {
            _hashCode += getShip().hashCode();
        }
        if (getRoute() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRoute());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRoute(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getCruiseCode() != null) {
            _hashCode += getCruiseCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_CruiseItinerary.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseItinerary"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cruiseCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CruiseCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("sea");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Sea"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("starDays");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StarDays"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseStarDay"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StarDay"));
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
        elemField.setFieldName("ship");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ship"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Ship"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("route");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Route"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Day"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Day"));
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
