/**
 * JP_SearchSegmentRentacar.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentRentacar  extends es.juniper.www.webservice._2007.JP_SearchSegmentBase  implements java.io.Serializable {
    private java.lang.String countryOfResidence;

    private int ageDriver;

    private org.apache.axis.types.Time hour;  // attribute

    private org.apache.axis.types.Time hourEnd;  // attribute

    private java.lang.String carCategory;  // attribute

    private java.lang.String carType;  // attribute

    private java.lang.String carTransmission;  // attribute

    private java.lang.String carDriveAC;  // attribute

    public JP_SearchSegmentRentacar() {
    }

    public JP_SearchSegmentRentacar(
           java.util.Date start,
           java.util.Date end,
           int originZone,
           java.lang.String JPDCode,
           int destinationZone,
           org.apache.axis.types.Time hour,
           org.apache.axis.types.Time hourEnd,
           java.lang.String carCategory,
           java.lang.String carType,
           java.lang.String carTransmission,
           java.lang.String carDriveAC,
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
        this.carCategory = carCategory;
        this.carType = carType;
        this.carTransmission = carTransmission;
        this.carDriveAC = carDriveAC;
        this.countryOfResidence = countryOfResidence;
        this.ageDriver = ageDriver;
    }


    /**
     * Gets the countryOfResidence value for this JP_SearchSegmentRentacar.
     * 
     * @return countryOfResidence
     */
    public java.lang.String getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JP_SearchSegmentRentacar.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(java.lang.String countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the ageDriver value for this JP_SearchSegmentRentacar.
     * 
     * @return ageDriver
     */
    public int getAgeDriver() {
        return ageDriver;
    }


    /**
     * Sets the ageDriver value for this JP_SearchSegmentRentacar.
     * 
     * @param ageDriver
     */
    public void setAgeDriver(int ageDriver) {
        this.ageDriver = ageDriver;
    }


    /**
     * Gets the hour value for this JP_SearchSegmentRentacar.
     * 
     * @return hour
     */
    public org.apache.axis.types.Time getHour() {
        return hour;
    }


    /**
     * Sets the hour value for this JP_SearchSegmentRentacar.
     * 
     * @param hour
     */
    public void setHour(org.apache.axis.types.Time hour) {
        this.hour = hour;
    }


    /**
     * Gets the hourEnd value for this JP_SearchSegmentRentacar.
     * 
     * @return hourEnd
     */
    public org.apache.axis.types.Time getHourEnd() {
        return hourEnd;
    }


    /**
     * Sets the hourEnd value for this JP_SearchSegmentRentacar.
     * 
     * @param hourEnd
     */
    public void setHourEnd(org.apache.axis.types.Time hourEnd) {
        this.hourEnd = hourEnd;
    }


    /**
     * Gets the carCategory value for this JP_SearchSegmentRentacar.
     * 
     * @return carCategory
     */
    public java.lang.String getCarCategory() {
        return carCategory;
    }


    /**
     * Sets the carCategory value for this JP_SearchSegmentRentacar.
     * 
     * @param carCategory
     */
    public void setCarCategory(java.lang.String carCategory) {
        this.carCategory = carCategory;
    }


    /**
     * Gets the carType value for this JP_SearchSegmentRentacar.
     * 
     * @return carType
     */
    public java.lang.String getCarType() {
        return carType;
    }


    /**
     * Sets the carType value for this JP_SearchSegmentRentacar.
     * 
     * @param carType
     */
    public void setCarType(java.lang.String carType) {
        this.carType = carType;
    }


    /**
     * Gets the carTransmission value for this JP_SearchSegmentRentacar.
     * 
     * @return carTransmission
     */
    public java.lang.String getCarTransmission() {
        return carTransmission;
    }


    /**
     * Sets the carTransmission value for this JP_SearchSegmentRentacar.
     * 
     * @param carTransmission
     */
    public void setCarTransmission(java.lang.String carTransmission) {
        this.carTransmission = carTransmission;
    }


    /**
     * Gets the carDriveAC value for this JP_SearchSegmentRentacar.
     * 
     * @return carDriveAC
     */
    public java.lang.String getCarDriveAC() {
        return carDriveAC;
    }


    /**
     * Sets the carDriveAC value for this JP_SearchSegmentRentacar.
     * 
     * @param carDriveAC
     */
    public void setCarDriveAC(java.lang.String carDriveAC) {
        this.carDriveAC = carDriveAC;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentRentacar)) return false;
        JP_SearchSegmentRentacar other = (JP_SearchSegmentRentacar) obj;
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
            ((this.carCategory==null && other.getCarCategory()==null) || 
             (this.carCategory!=null &&
              this.carCategory.equals(other.getCarCategory()))) &&
            ((this.carType==null && other.getCarType()==null) || 
             (this.carType!=null &&
              this.carType.equals(other.getCarType()))) &&
            ((this.carTransmission==null && other.getCarTransmission()==null) || 
             (this.carTransmission!=null &&
              this.carTransmission.equals(other.getCarTransmission()))) &&
            ((this.carDriveAC==null && other.getCarDriveAC()==null) || 
             (this.carDriveAC!=null &&
              this.carDriveAC.equals(other.getCarDriveAC())));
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
        if (getCarCategory() != null) {
            _hashCode += getCarCategory().hashCode();
        }
        if (getCarType() != null) {
            _hashCode += getCarType().hashCode();
        }
        if (getCarTransmission() != null) {
            _hashCode += getCarTransmission().hashCode();
        }
        if (getCarDriveAC() != null) {
            _hashCode += getCarDriveAC().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentRentacar.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentRentacar"));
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
        attrField.setFieldName("carCategory");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CarCategory"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("carType");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CarType"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("carTransmission");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CarTransmission"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("carDriveAC");
        attrField.setXmlName(new javax.xml.namespace.QName("", "CarDriveAC"));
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
