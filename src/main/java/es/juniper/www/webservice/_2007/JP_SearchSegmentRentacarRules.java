/**
 * JP_SearchSegmentRentacarRules.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentRentacarRules  extends es.juniper.www.webservice._2007.JP_SearchSegmentBase  implements java.io.Serializable {
    private java.lang.String countryOfResidence;

    private int ageDriver;

    private org.apache.axis.types.Time hour;  // attribute

    private org.apache.axis.types.Time hourEnd;  // attribute

    private java.lang.String pickUpCode;  // attribute

    private java.lang.String dropOffCode;  // attribute

    private java.lang.String acrissCode;  // attribute

    private java.lang.String productID;  // attribute

    public JP_SearchSegmentRentacarRules() {
    }

    public JP_SearchSegmentRentacarRules(
           java.util.Date start,
           java.util.Date end,
           int originZone,
           java.lang.String JPDCode,
           int destinationZone,
           org.apache.axis.types.Time hour,
           org.apache.axis.types.Time hourEnd,
           java.lang.String pickUpCode,
           java.lang.String dropOffCode,
           java.lang.String acrissCode,
           java.lang.String productID,
           java.lang.String countryOfResidence,
           int ageDriver) {
        super(
            start,
            end,
            originZone,
            JPDCode,
            destinationZone);
        this.hour = hour;
        this.hourEnd = hourEnd;
        this.pickUpCode = pickUpCode;
        this.dropOffCode = dropOffCode;
        this.acrissCode = acrissCode;
        this.productID = productID;
        this.countryOfResidence = countryOfResidence;
        this.ageDriver = ageDriver;
    }


    /**
     * Gets the countryOfResidence value for this JP_SearchSegmentRentacarRules.
     * 
     * @return countryOfResidence
     */
    public java.lang.String getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JP_SearchSegmentRentacarRules.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(java.lang.String countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the ageDriver value for this JP_SearchSegmentRentacarRules.
     * 
     * @return ageDriver
     */
    public int getAgeDriver() {
        return ageDriver;
    }


    /**
     * Sets the ageDriver value for this JP_SearchSegmentRentacarRules.
     * 
     * @param ageDriver
     */
    public void setAgeDriver(int ageDriver) {
        this.ageDriver = ageDriver;
    }


    /**
     * Gets the hour value for this JP_SearchSegmentRentacarRules.
     * 
     * @return hour
     */
    public org.apache.axis.types.Time getHour() {
        return hour;
    }


    /**
     * Sets the hour value for this JP_SearchSegmentRentacarRules.
     * 
     * @param hour
     */
    public void setHour(org.apache.axis.types.Time hour) {
        this.hour = hour;
    }


    /**
     * Gets the hourEnd value for this JP_SearchSegmentRentacarRules.
     * 
     * @return hourEnd
     */
    public org.apache.axis.types.Time getHourEnd() {
        return hourEnd;
    }


    /**
     * Sets the hourEnd value for this JP_SearchSegmentRentacarRules.
     * 
     * @param hourEnd
     */
    public void setHourEnd(org.apache.axis.types.Time hourEnd) {
        this.hourEnd = hourEnd;
    }


    /**
     * Gets the pickUpCode value for this JP_SearchSegmentRentacarRules.
     * 
     * @return pickUpCode
     */
    public java.lang.String getPickUpCode() {
        return pickUpCode;
    }


    /**
     * Sets the pickUpCode value for this JP_SearchSegmentRentacarRules.
     * 
     * @param pickUpCode
     */
    public void setPickUpCode(java.lang.String pickUpCode) {
        this.pickUpCode = pickUpCode;
    }


    /**
     * Gets the dropOffCode value for this JP_SearchSegmentRentacarRules.
     * 
     * @return dropOffCode
     */
    public java.lang.String getDropOffCode() {
        return dropOffCode;
    }


    /**
     * Sets the dropOffCode value for this JP_SearchSegmentRentacarRules.
     * 
     * @param dropOffCode
     */
    public void setDropOffCode(java.lang.String dropOffCode) {
        this.dropOffCode = dropOffCode;
    }


    /**
     * Gets the acrissCode value for this JP_SearchSegmentRentacarRules.
     * 
     * @return acrissCode
     */
    public java.lang.String getAcrissCode() {
        return acrissCode;
    }


    /**
     * Sets the acrissCode value for this JP_SearchSegmentRentacarRules.
     * 
     * @param acrissCode
     */
    public void setAcrissCode(java.lang.String acrissCode) {
        this.acrissCode = acrissCode;
    }


    /**
     * Gets the productID value for this JP_SearchSegmentRentacarRules.
     * 
     * @return productID
     */
    public java.lang.String getProductID() {
        return productID;
    }


    /**
     * Sets the productID value for this JP_SearchSegmentRentacarRules.
     * 
     * @param productID
     */
    public void setProductID(java.lang.String productID) {
        this.productID = productID;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentRentacarRules)) return false;
        JP_SearchSegmentRentacarRules other = (JP_SearchSegmentRentacarRules) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.countryOfResidence==null && other.getCountryOfResidence()==null) || 
             (this.countryOfResidence!=null &&
              this.countryOfResidence.equals(other.getCountryOfResidence()))) &&
            this.ageDriver == other.getAgeDriver() &&
            ((this.hour==null && other.getHour()==null) || 
             (this.hour!=null &&
              this.hour.equals(other.getHour()))) &&
            ((this.hourEnd==null && other.getHourEnd()==null) || 
             (this.hourEnd!=null &&
              this.hourEnd.equals(other.getHourEnd()))) &&
            ((this.pickUpCode==null && other.getPickUpCode()==null) || 
             (this.pickUpCode!=null &&
              this.pickUpCode.equals(other.getPickUpCode()))) &&
            ((this.dropOffCode==null && other.getDropOffCode()==null) || 
             (this.dropOffCode!=null &&
              this.dropOffCode.equals(other.getDropOffCode()))) &&
            ((this.acrissCode==null && other.getAcrissCode()==null) || 
             (this.acrissCode!=null &&
              this.acrissCode.equals(other.getAcrissCode()))) &&
            ((this.productID==null && other.getProductID()==null) || 
             (this.productID!=null &&
              this.productID.equals(other.getProductID())));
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
        if (getCountryOfResidence() != null) {
            _hashCode += getCountryOfResidence().hashCode();
        }
        _hashCode += getAgeDriver();
        if (getHour() != null) {
            _hashCode += getHour().hashCode();
        }
        if (getHourEnd() != null) {
            _hashCode += getHourEnd().hashCode();
        }
        if (getPickUpCode() != null) {
            _hashCode += getPickUpCode().hashCode();
        }
        if (getDropOffCode() != null) {
            _hashCode += getDropOffCode().hashCode();
        }
        if (getAcrissCode() != null) {
            _hashCode += getAcrissCode().hashCode();
        }
        if (getProductID() != null) {
            _hashCode += getProductID().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentRentacarRules.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentRentacarRules"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hour");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Hour"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("hourEnd");
        attrField.setXmlName(new javax.xml.namespace.QName("", "HourEnd"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "time"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("pickUpCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "PickUpCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("dropOffCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DropOffCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("acrissCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "AcrissCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("productID");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProductID"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ageDriver");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AgeDriver"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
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
