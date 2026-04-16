/**
 * JP_SearchSegmentCruise.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentCruise  implements java.io.Serializable {
    private java.lang.String countryOfResidence;

    private java.lang.String shipCode;  // attribute

    private int zone;  // attribute

    private java.util.Date start;  // attribute

    private java.util.Date end;  // attribute

    private es.juniper.www.webservice._2007.JP_CruiseDuration duration;  // attribute

    private java.lang.String cruiseCode;  // attribute

    private boolean married;  // attribute

    private boolean includeFlight;  // attribute

    public JP_SearchSegmentCruise() {
    }

    public JP_SearchSegmentCruise(
           java.lang.String countryOfResidence,
           java.lang.String shipCode,
           int zone,
           java.util.Date start,
           java.util.Date end,
           es.juniper.www.webservice._2007.JP_CruiseDuration duration,
           java.lang.String cruiseCode,
           boolean married,
           boolean includeFlight) {
           this.countryOfResidence = countryOfResidence;
           this.shipCode = shipCode;
           this.zone = zone;
           this.start = start;
           this.end = end;
           this.duration = duration;
           this.cruiseCode = cruiseCode;
           this.married = married;
           this.includeFlight = includeFlight;
    }


    /**
     * Gets the countryOfResidence value for this JP_SearchSegmentCruise.
     * 
     * @return countryOfResidence
     */
    public java.lang.String getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JP_SearchSegmentCruise.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(java.lang.String countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the shipCode value for this JP_SearchSegmentCruise.
     * 
     * @return shipCode
     */
    public java.lang.String getShipCode() {
        return shipCode;
    }


    /**
     * Sets the shipCode value for this JP_SearchSegmentCruise.
     * 
     * @param shipCode
     */
    public void setShipCode(java.lang.String shipCode) {
        this.shipCode = shipCode;
    }


    /**
     * Gets the zone value for this JP_SearchSegmentCruise.
     * 
     * @return zone
     */
    public int getZone() {
        return zone;
    }


    /**
     * Sets the zone value for this JP_SearchSegmentCruise.
     * 
     * @param zone
     */
    public void setZone(int zone) {
        this.zone = zone;
    }


    /**
     * Gets the start value for this JP_SearchSegmentCruise.
     * 
     * @return start
     */
    public java.util.Date getStart() {
        return start;
    }


    /**
     * Sets the start value for this JP_SearchSegmentCruise.
     * 
     * @param start
     */
    public void setStart(java.util.Date start) {
        this.start = start;
    }


    /**
     * Gets the end value for this JP_SearchSegmentCruise.
     * 
     * @return end
     */
    public java.util.Date getEnd() {
        return end;
    }


    /**
     * Sets the end value for this JP_SearchSegmentCruise.
     * 
     * @param end
     */
    public void setEnd(java.util.Date end) {
        this.end = end;
    }


    /**
     * Gets the duration value for this JP_SearchSegmentCruise.
     * 
     * @return duration
     */
    public es.juniper.www.webservice._2007.JP_CruiseDuration getDuration() {
        return duration;
    }


    /**
     * Sets the duration value for this JP_SearchSegmentCruise.
     * 
     * @param duration
     */
    public void setDuration(es.juniper.www.webservice._2007.JP_CruiseDuration duration) {
        this.duration = duration;
    }


    /**
     * Gets the cruiseCode value for this JP_SearchSegmentCruise.
     * 
     * @return cruiseCode
     */
    public java.lang.String getCruiseCode() {
        return cruiseCode;
    }


    /**
     * Sets the cruiseCode value for this JP_SearchSegmentCruise.
     * 
     * @param cruiseCode
     */
    public void setCruiseCode(java.lang.String cruiseCode) {
        this.cruiseCode = cruiseCode;
    }


    /**
     * Gets the married value for this JP_SearchSegmentCruise.
     * 
     * @return married
     */
    public boolean isMarried() {
        return married;
    }


    /**
     * Sets the married value for this JP_SearchSegmentCruise.
     * 
     * @param married
     */
    public void setMarried(boolean married) {
        this.married = married;
    }


    /**
     * Gets the includeFlight value for this JP_SearchSegmentCruise.
     * 
     * @return includeFlight
     */
    public boolean isIncludeFlight() {
        return includeFlight;
    }


    /**
     * Sets the includeFlight value for this JP_SearchSegmentCruise.
     * 
     * @param includeFlight
     */
    public void setIncludeFlight(boolean includeFlight) {
        this.includeFlight = includeFlight;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentCruise)) return false;
        JP_SearchSegmentCruise other = (JP_SearchSegmentCruise) obj;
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
            ((this.shipCode==null && other.getShipCode()==null) || 
             (this.shipCode!=null &&
              this.shipCode.equals(other.getShipCode()))) &&
            this.zone == other.getZone() &&
            ((this.start==null && other.getStart()==null) || 
             (this.start!=null &&
              this.start.equals(other.getStart()))) &&
            ((this.end==null && other.getEnd()==null) || 
             (this.end!=null &&
              this.end.equals(other.getEnd()))) &&
            ((this.duration==null && other.getDuration()==null) || 
             (this.duration!=null &&
              this.duration.equals(other.getDuration()))) &&
            ((this.cruiseCode==null && other.getCruiseCode()==null) || 
             (this.cruiseCode!=null &&
              this.cruiseCode.equals(other.getCruiseCode()))) &&
            this.married == other.isMarried() &&
            this.includeFlight == other.isIncludeFlight();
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
        if (getShipCode() != null) {
            _hashCode += getShipCode().hashCode();
        }
        _hashCode += getZone();
        if (getStart() != null) {
            _hashCode += getStart().hashCode();
        }
        if (getEnd() != null) {
            _hashCode += getEnd().hashCode();
        }
        if (getDuration() != null) {
            _hashCode += getDuration().hashCode();
        }
        if (getCruiseCode() != null) {
            _hashCode += getCruiseCode().hashCode();
        }
        _hashCode += (isMarried() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        _hashCode += (isIncludeFlight() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentCruise.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentCruise"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("shipCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ShipCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("zone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Zone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("start");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Start"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("end");
        attrField.setXmlName(new javax.xml.namespace.QName("", "End"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("duration");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Duration"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_CruiseDuration"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("cruiseCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CruiseCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("married");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Married"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("includeFlight");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IncludeFlight"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "boolean"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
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
