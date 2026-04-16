/**
 * JPSOAP_ContractRestrictions.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_ContractRestrictions  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_RequiredOptionalSupplements requiredOptionalSupplements;

    private es.juniper.www.webservice._2007.JP_Country[] countryOfResidence;

    private int minNights;  // attribute

    private int maxNights;  // attribute

    private int minAdults;  // attribute

    private java.util.Date bookingFrom;  // attribute

    private java.util.Date bookingTo;  // attribute

    private es.juniper.www.webservice._2007.JPSOAP_ContractRestrictionApplication application;  // attribute

    public JPSOAP_ContractRestrictions() {
    }

    public JPSOAP_ContractRestrictions(
           es.juniper.www.webservice._2007.JPSOAP_RequiredOptionalSupplements requiredOptionalSupplements,
           es.juniper.www.webservice._2007.JP_Country[] countryOfResidence,
           int minNights,
           int maxNights,
           int minAdults,
           java.util.Date bookingFrom,
           java.util.Date bookingTo,
           es.juniper.www.webservice._2007.JPSOAP_ContractRestrictionApplication application) {
           this.requiredOptionalSupplements = requiredOptionalSupplements;
           this.countryOfResidence = countryOfResidence;
           this.minNights = minNights;
           this.maxNights = maxNights;
           this.minAdults = minAdults;
           this.bookingFrom = bookingFrom;
           this.bookingTo = bookingTo;
           this.application = application;
    }


    /**
     * Gets the requiredOptionalSupplements value for this JPSOAP_ContractRestrictions.
     * 
     * @return requiredOptionalSupplements
     */
    public es.juniper.www.webservice._2007.JPSOAP_RequiredOptionalSupplements getRequiredOptionalSupplements() {
        return requiredOptionalSupplements;
    }


    /**
     * Sets the requiredOptionalSupplements value for this JPSOAP_ContractRestrictions.
     * 
     * @param requiredOptionalSupplements
     */
    public void setRequiredOptionalSupplements(es.juniper.www.webservice._2007.JPSOAP_RequiredOptionalSupplements requiredOptionalSupplements) {
        this.requiredOptionalSupplements = requiredOptionalSupplements;
    }


    /**
     * Gets the countryOfResidence value for this JPSOAP_ContractRestrictions.
     * 
     * @return countryOfResidence
     */
    public es.juniper.www.webservice._2007.JP_Country[] getCountryOfResidence() {
        return countryOfResidence;
    }


    /**
     * Sets the countryOfResidence value for this JPSOAP_ContractRestrictions.
     * 
     * @param countryOfResidence
     */
    public void setCountryOfResidence(es.juniper.www.webservice._2007.JP_Country[] countryOfResidence) {
        this.countryOfResidence = countryOfResidence;
    }


    /**
     * Gets the minNights value for this JPSOAP_ContractRestrictions.
     * 
     * @return minNights
     */
    public int getMinNights() {
        return minNights;
    }


    /**
     * Sets the minNights value for this JPSOAP_ContractRestrictions.
     * 
     * @param minNights
     */
    public void setMinNights(int minNights) {
        this.minNights = minNights;
    }


    /**
     * Gets the maxNights value for this JPSOAP_ContractRestrictions.
     * 
     * @return maxNights
     */
    public int getMaxNights() {
        return maxNights;
    }


    /**
     * Sets the maxNights value for this JPSOAP_ContractRestrictions.
     * 
     * @param maxNights
     */
    public void setMaxNights(int maxNights) {
        this.maxNights = maxNights;
    }


    /**
     * Gets the minAdults value for this JPSOAP_ContractRestrictions.
     * 
     * @return minAdults
     */
    public int getMinAdults() {
        return minAdults;
    }


    /**
     * Sets the minAdults value for this JPSOAP_ContractRestrictions.
     * 
     * @param minAdults
     */
    public void setMinAdults(int minAdults) {
        this.minAdults = minAdults;
    }


    /**
     * Gets the bookingFrom value for this JPSOAP_ContractRestrictions.
     * 
     * @return bookingFrom
     */
    public java.util.Date getBookingFrom() {
        return bookingFrom;
    }


    /**
     * Sets the bookingFrom value for this JPSOAP_ContractRestrictions.
     * 
     * @param bookingFrom
     */
    public void setBookingFrom(java.util.Date bookingFrom) {
        this.bookingFrom = bookingFrom;
    }


    /**
     * Gets the bookingTo value for this JPSOAP_ContractRestrictions.
     * 
     * @return bookingTo
     */
    public java.util.Date getBookingTo() {
        return bookingTo;
    }


    /**
     * Sets the bookingTo value for this JPSOAP_ContractRestrictions.
     * 
     * @param bookingTo
     */
    public void setBookingTo(java.util.Date bookingTo) {
        this.bookingTo = bookingTo;
    }


    /**
     * Gets the application value for this JPSOAP_ContractRestrictions.
     * 
     * @return application
     */
    public es.juniper.www.webservice._2007.JPSOAP_ContractRestrictionApplication getApplication() {
        return application;
    }


    /**
     * Sets the application value for this JPSOAP_ContractRestrictions.
     * 
     * @param application
     */
    public void setApplication(es.juniper.www.webservice._2007.JPSOAP_ContractRestrictionApplication application) {
        this.application = application;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_ContractRestrictions)) return false;
        JPSOAP_ContractRestrictions other = (JPSOAP_ContractRestrictions) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.requiredOptionalSupplements==null && other.getRequiredOptionalSupplements()==null) || 
             (this.requiredOptionalSupplements!=null &&
              this.requiredOptionalSupplements.equals(other.getRequiredOptionalSupplements()))) &&
            ((this.countryOfResidence==null && other.getCountryOfResidence()==null) || 
             (this.countryOfResidence!=null &&
              java.util.Arrays.equals(this.countryOfResidence, other.getCountryOfResidence()))) &&
            this.minNights == other.getMinNights() &&
            this.maxNights == other.getMaxNights() &&
            this.minAdults == other.getMinAdults() &&
            ((this.bookingFrom==null && other.getBookingFrom()==null) || 
             (this.bookingFrom!=null &&
              this.bookingFrom.equals(other.getBookingFrom()))) &&
            ((this.bookingTo==null && other.getBookingTo()==null) || 
             (this.bookingTo!=null &&
              this.bookingTo.equals(other.getBookingTo()))) &&
            ((this.application==null && other.getApplication()==null) || 
             (this.application!=null &&
              this.application.equals(other.getApplication())));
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
        if (getRequiredOptionalSupplements() != null) {
            _hashCode += getRequiredOptionalSupplements().hashCode();
        }
        if (getCountryOfResidence() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getCountryOfResidence());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getCountryOfResidence(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        _hashCode += getMinNights();
        _hashCode += getMaxNights();
        _hashCode += getMinAdults();
        if (getBookingFrom() != null) {
            _hashCode += getBookingFrom().hashCode();
        }
        if (getBookingTo() != null) {
            _hashCode += getBookingTo().hashCode();
        }
        if (getApplication() != null) {
            _hashCode += getApplication().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_ContractRestrictions.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractRestrictions"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minNights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinNights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("maxNights");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MaxNights"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("minAdults");
        attrField.setXmlName(new javax.xml.namespace.QName("", "MinAdults"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "int"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bookingFrom");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BookingFrom"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("bookingTo");
        attrField.setXmlName(new javax.xml.namespace.QName("", "BookingTo"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "date"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("application");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Application"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_ContractRestrictionApplication"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("requiredOptionalSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RequiredOptionalSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RequiredOptionalSupplements"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("countryOfResidence");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "CountryOfResidence"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Country"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Country"));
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
