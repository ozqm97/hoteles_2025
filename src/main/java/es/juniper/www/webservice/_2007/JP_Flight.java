/**
 * JP_Flight.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Flight  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Route[] routes;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private es.juniper.www.webservice._2007.JP_AdditionalElements additionalElements;

    private es.juniper.www.webservice._2007.JP_FlightRule[] rules;

    private es.juniper.www.webservice._2007.JP_InfoExtra infoExtra;

    private es.juniper.www.webservice._2007.JP_OptionalFares optionalFares;

    private java.lang.String fareType;  // attribute

    private int availableSeats;  // attribute

    private java.lang.String number;  // attribute

    private java.lang.String direction;  // attribute

    private boolean lowCost;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private java.lang.String ICode;  // attribute

    private boolean searchMore;  // attribute

    private int order;  // attribute

    private java.lang.String source;  // attribute

    private java.lang.String brandedCode;  // attribute

    public JP_Flight() {
    }

    public JP_Flight(
           es.juniper.www.webservice._2007.JP_Route[] routes,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           es.juniper.www.webservice._2007.JP_AdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_FlightRule[] rules,
           es.juniper.www.webservice._2007.JP_InfoExtra infoExtra,
           es.juniper.www.webservice._2007.JP_OptionalFares optionalFares,
           java.lang.String fareType,
           int availableSeats,
           java.lang.String number,
           java.lang.String direction,
           boolean lowCost,
           java.lang.String ratePlanCode,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           java.lang.String ICode,
           boolean searchMore,
           int order,
           java.lang.String source,
           java.lang.String brandedCode) {
           this.routes = routes;
           this.prices = prices;
           this.additionalElements = additionalElements;
           this.rules = rules;
           this.infoExtra = infoExtra;
           this.optionalFares = optionalFares;
           this.fareType = fareType;
           this.availableSeats = availableSeats;
           this.number = number;
           this.direction = direction;
           this.lowCost = lowCost;
           this.ratePlanCode = ratePlanCode;
           this.status = status;
           this.ICode = ICode;
           this.searchMore = searchMore;
           this.order = order;
           this.source = source;
           this.brandedCode = brandedCode;
    }


    /**
     * Gets the routes value for this JP_Flight.
     * 
     * @return routes
     */
    public es.juniper.www.webservice._2007.JP_Route[] getRoutes() {
        return routes;
    }


    /**
     * Sets the routes value for this JP_Flight.
     * 
     * @param routes
     */
    public void setRoutes(es.juniper.www.webservice._2007.JP_Route[] routes) {
        this.routes = routes;
    }


    /**
     * Gets the prices value for this JP_Flight.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_Flight.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the additionalElements value for this JP_Flight.
     * 
     * @return additionalElements
     */
    public es.juniper.www.webservice._2007.JP_AdditionalElements getAdditionalElements() {
        return additionalElements;
    }


    /**
     * Sets the additionalElements value for this JP_Flight.
     * 
     * @param additionalElements
     */
    public void setAdditionalElements(es.juniper.www.webservice._2007.JP_AdditionalElements additionalElements) {
        this.additionalElements = additionalElements;
    }


    /**
     * Gets the rules value for this JP_Flight.
     * 
     * @return rules
     */
    public es.juniper.www.webservice._2007.JP_FlightRule[] getRules() {
        return rules;
    }


    /**
     * Sets the rules value for this JP_Flight.
     * 
     * @param rules
     */
    public void setRules(es.juniper.www.webservice._2007.JP_FlightRule[] rules) {
        this.rules = rules;
    }


    /**
     * Gets the infoExtra value for this JP_Flight.
     * 
     * @return infoExtra
     */
    public es.juniper.www.webservice._2007.JP_InfoExtra getInfoExtra() {
        return infoExtra;
    }


    /**
     * Sets the infoExtra value for this JP_Flight.
     * 
     * @param infoExtra
     */
    public void setInfoExtra(es.juniper.www.webservice._2007.JP_InfoExtra infoExtra) {
        this.infoExtra = infoExtra;
    }


    /**
     * Gets the optionalFares value for this JP_Flight.
     * 
     * @return optionalFares
     */
    public es.juniper.www.webservice._2007.JP_OptionalFares getOptionalFares() {
        return optionalFares;
    }


    /**
     * Sets the optionalFares value for this JP_Flight.
     * 
     * @param optionalFares
     */
    public void setOptionalFares(es.juniper.www.webservice._2007.JP_OptionalFares optionalFares) {
        this.optionalFares = optionalFares;
    }


    /**
     * Gets the fareType value for this JP_Flight.
     * 
     * @return fareType
     */
    public java.lang.String getFareType() {
        return fareType;
    }


    /**
     * Sets the fareType value for this JP_Flight.
     * 
     * @param fareType
     */
    public void setFareType(java.lang.String fareType) {
        this.fareType = fareType;
    }


    /**
     * Gets the availableSeats value for this JP_Flight.
     * 
     * @return availableSeats
     */
    public int getAvailableSeats() {
        return availableSeats;
    }


    /**
     * Sets the availableSeats value for this JP_Flight.
     * 
     * @param availableSeats
     */
    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }


    /**
     * Gets the number value for this JP_Flight.
     * 
     * @return number
     */
    public java.lang.String getNumber() {
        return number;
    }


    /**
     * Sets the number value for this JP_Flight.
     * 
     * @param number
     */
    public void setNumber(java.lang.String number) {
        this.number = number;
    }


    /**
     * Gets the direction value for this JP_Flight.
     * 
     * @return direction
     */
    public java.lang.String getDirection() {
        return direction;
    }


    /**
     * Sets the direction value for this JP_Flight.
     * 
     * @param direction
     */
    public void setDirection(java.lang.String direction) {
        this.direction = direction;
    }


    /**
     * Gets the lowCost value for this JP_Flight.
     * 
     * @return lowCost
     */
    public boolean isLowCost() {
        return lowCost;
    }


    /**
     * Sets the lowCost value for this JP_Flight.
     * 
     * @param lowCost
     */
    public void setLowCost(boolean lowCost) {
        this.lowCost = lowCost;
    }


    /**
     * Gets the ratePlanCode value for this JP_Flight.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_Flight.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the status value for this JP_Flight.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_Flight.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the ICode value for this JP_Flight.
     * 
     * @return ICode
     */
    public java.lang.String getICode() {
        return ICode;
    }


    /**
     * Sets the ICode value for this JP_Flight.
     * 
     * @param ICode
     */
    public void setICode(java.lang.String ICode) {
        this.ICode = ICode;
    }


    /**
     * Gets the searchMore value for this JP_Flight.
     * 
     * @return searchMore
     */
    public boolean isSearchMore() {
        return searchMore;
    }


    /**
     * Sets the searchMore value for this JP_Flight.
     * 
     * @param searchMore
     */
    public void setSearchMore(boolean searchMore) {
        this.searchMore = searchMore;
    }


    /**
     * Gets the order value for this JP_Flight.
     * 
     * @return order
     */
    public int getOrder() {
        return order;
    }


    /**
     * Sets the order value for this JP_Flight.
     * 
     * @param order
     */
    public void setOrder(int order) {
        this.order = order;
    }


    /**
     * Gets the source value for this JP_Flight.
     * 
     * @return source
     */
    public java.lang.String getSource() {
        return source;
    }


    /**
     * Sets the source value for this JP_Flight.
     * 
     * @param source
     */
    public void setSource(java.lang.String source) {
        this.source = source;
    }


    /**
     * Gets the brandedCode value for this JP_Flight.
     * 
     * @return brandedCode
     */
    public java.lang.String getBrandedCode() {
        return brandedCode;
    }


    /**
     * Sets the brandedCode value for this JP_Flight.
     * 
     * @param brandedCode
     */
    public void setBrandedCode(java.lang.String brandedCode) {
        this.brandedCode = brandedCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Flight)) return false;
        JP_Flight other = (JP_Flight) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.routes==null && other.getRoutes()==null) || 
             (this.routes!=null &&
              java.util.Arrays.equals(this.routes, other.getRoutes()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.additionalElements==null && other.getAdditionalElements()==null) || 
             (this.additionalElements!=null &&
              this.additionalElements.equals(other.getAdditionalElements()))) &&
            ((this.rules==null && other.getRules()==null) || 
             (this.rules!=null &&
              java.util.Arrays.equals(this.rules, other.getRules()))) &&
            ((this.infoExtra==null && other.getInfoExtra()==null) || 
             (this.infoExtra!=null &&
              this.infoExtra.equals(other.getInfoExtra()))) &&
            ((this.optionalFares==null && other.getOptionalFares()==null) || 
             (this.optionalFares!=null &&
              this.optionalFares.equals(other.getOptionalFares()))) &&
            ((this.fareType==null && other.getFareType()==null) || 
             (this.fareType!=null &&
              this.fareType.equals(other.getFareType()))) &&
            this.availableSeats == other.getAvailableSeats() &&
            ((this.number==null && other.getNumber()==null) || 
             (this.number!=null &&
              this.number.equals(other.getNumber()))) &&
            ((this.direction==null && other.getDirection()==null) || 
             (this.direction!=null &&
              this.direction.equals(other.getDirection()))) &&
            this.lowCost == other.isLowCost() &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.ICode==null && other.getICode()==null) || 
             (this.ICode!=null &&
              this.ICode.equals(other.getICode()))) &&
            this.searchMore == other.isSearchMore() &&
            this.order == other.getOrder() &&
            ((this.source==null && other.getSource()==null) || 
             (this.source!=null &&
              this.source.equals(other.getSource()))) &&
            ((this.brandedCode==null && other.getBrandedCode()==null) || 
             (this.brandedCode!=null &&
              this.brandedCode.equals(other.getBrandedCode())));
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
        if (getAdditionalElements() != null) {
            _hashCode += getAdditionalElements().hashCode();
        }
        if (getRules() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRules());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRules(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getInfoExtra() != null) {
            _hashCode += getInfoExtra().hashCode();
        }
        if (getOptionalFares() != null) {
            _hashCode += getOptionalFares().hashCode();
        }
        if (getFareType() != null) {
            _hashCode += getFareType().hashCode();
        }
        _hashCode += getAvailableSeats();
        if (getNumber() != null) {
            _hashCode += getNumber().hashCode();
        }
        if (getDirection() != null) {
            _hashCode += getDirection().hashCode();
        }
        _hashCode += (isLowCost() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getICode() != null) {
            _hashCode += getICode().hashCode();
        }
        _hashCode += (isSearchMore() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += getOrder();
        if (getSource() != null) {
            _hashCode += getSource().hashCode();
        }
        if (getBrandedCode() != null) {
            _hashCode += getBrandedCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_Flight.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Flight"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("fareType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "FareType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("availableSeats");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AvailableSeats"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("number");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Number"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("direction");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Direction"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("lowCost");
        attrField.setXmlName(new javax.xml.namespace.QName("", "LowCost"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ICode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ICode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("searchMore");
        attrField.setXmlName(new javax.xml.namespace.QName("", "SearchMore"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("order");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Order"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("source");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Source"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("brandedCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BrandedCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("routes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Routes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Route"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Route"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("additionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdditionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AdditionalElements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rules");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rules"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightRule"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Rule"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("infoExtra");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InfoExtra"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InfoExtra"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalFares");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalFares"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalFares"));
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
