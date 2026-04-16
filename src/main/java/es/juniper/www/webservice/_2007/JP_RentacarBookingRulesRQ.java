/**
 * JP_RentacarBookingRulesRQ.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_RentacarBookingRulesRQ  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Login login;

    private es.juniper.www.webservice._2007.JP_RentacarBookingRulesRequest rentacarRequest;

    private es.juniper.www.webservice._2007.JP_RentacarBookingRulesAdvancedOptions advancedOptions;

    private es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions;

    private java.lang.String version;  // attribute

    private java.lang.String language;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    public JP_RentacarBookingRulesRQ() {
    }

    public JP_RentacarBookingRulesRQ(
           es.juniper.www.webservice._2007.JP_Login login,
           es.juniper.www.webservice._2007.JP_RentacarBookingRulesRequest rentacarRequest,
           es.juniper.www.webservice._2007.JP_RentacarBookingRulesAdvancedOptions advancedOptions,
           es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions,
           java.lang.String version,
           java.lang.String language,
           java.util.Calendar timeStamp) {
           this.login = login;
           this.rentacarRequest = rentacarRequest;
           this.advancedOptions = advancedOptions;
           this.restrictedOptions = restrictedOptions;
           this.version = version;
           this.language = language;
           this.timeStamp = timeStamp;
    }


    /**
     * Gets the login value for this JP_RentacarBookingRulesRQ.
     * 
     * @return login
     */
    public es.juniper.www.webservice._2007.JP_Login getLogin() {
        return login;
    }


    /**
     * Sets the login value for this JP_RentacarBookingRulesRQ.
     * 
     * @param login
     */
    public void setLogin(es.juniper.www.webservice._2007.JP_Login login) {
        this.login = login;
    }


    /**
     * Gets the rentacarRequest value for this JP_RentacarBookingRulesRQ.
     * 
     * @return rentacarRequest
     */
    public es.juniper.www.webservice._2007.JP_RentacarBookingRulesRequest getRentacarRequest() {
        return rentacarRequest;
    }


    /**
     * Sets the rentacarRequest value for this JP_RentacarBookingRulesRQ.
     * 
     * @param rentacarRequest
     */
    public void setRentacarRequest(es.juniper.www.webservice._2007.JP_RentacarBookingRulesRequest rentacarRequest) {
        this.rentacarRequest = rentacarRequest;
    }


    /**
     * Gets the advancedOptions value for this JP_RentacarBookingRulesRQ.
     * 
     * @return advancedOptions
     */
    public es.juniper.www.webservice._2007.JP_RentacarBookingRulesAdvancedOptions getAdvancedOptions() {
        return advancedOptions;
    }


    /**
     * Sets the advancedOptions value for this JP_RentacarBookingRulesRQ.
     * 
     * @param advancedOptions
     */
    public void setAdvancedOptions(es.juniper.www.webservice._2007.JP_RentacarBookingRulesAdvancedOptions advancedOptions) {
        this.advancedOptions = advancedOptions;
    }


    /**
     * Gets the restrictedOptions value for this JP_RentacarBookingRulesRQ.
     * 
     * @return restrictedOptions
     */
    public es.juniper.www.webservice._2007.JP_RestrictedOption[] getRestrictedOptions() {
        return restrictedOptions;
    }


    /**
     * Sets the restrictedOptions value for this JP_RentacarBookingRulesRQ.
     * 
     * @param restrictedOptions
     */
    public void setRestrictedOptions(es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions) {
        this.restrictedOptions = restrictedOptions;
    }


    /**
     * Gets the version value for this JP_RentacarBookingRulesRQ.
     * 
     * @return version
     */
    public java.lang.String getVersion() {
        return version;
    }


    /**
     * Sets the version value for this JP_RentacarBookingRulesRQ.
     * 
     * @param version
     */
    public void setVersion(java.lang.String version) {
        this.version = version;
    }


    /**
     * Gets the language value for this JP_RentacarBookingRulesRQ.
     * 
     * @return language
     */
    public java.lang.String getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_RentacarBookingRulesRQ.
     * 
     * @param language
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }


    /**
     * Gets the timeStamp value for this JP_RentacarBookingRulesRQ.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_RentacarBookingRulesRQ.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_RentacarBookingRulesRQ)) return false;
        JP_RentacarBookingRulesRQ other = (JP_RentacarBookingRulesRQ) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.login==null && other.getLogin()==null) || 
             (this.login!=null &&
              this.login.equals(other.getLogin()))) &&
            ((this.rentacarRequest==null && other.getRentacarRequest()==null) || 
             (this.rentacarRequest!=null &&
              this.rentacarRequest.equals(other.getRentacarRequest()))) &&
            ((this.advancedOptions==null && other.getAdvancedOptions()==null) || 
             (this.advancedOptions!=null &&
              this.advancedOptions.equals(other.getAdvancedOptions()))) &&
            ((this.restrictedOptions==null && other.getRestrictedOptions()==null) || 
             (this.restrictedOptions!=null &&
              java.util.Arrays.equals(this.restrictedOptions, other.getRestrictedOptions()))) &&
            ((this.version==null && other.getVersion()==null) || 
             (this.version!=null &&
              this.version.equals(other.getVersion()))) &&
            ((this.language==null && other.getLanguage()==null) || 
             (this.language!=null &&
              this.language.equals(other.getLanguage()))) &&
            ((this.timeStamp==null && other.getTimeStamp()==null) || 
             (this.timeStamp!=null &&
              this.timeStamp.equals(other.getTimeStamp())));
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
        if (getLogin() != null) {
            _hashCode += getLogin().hashCode();
        }
        if (getRentacarRequest() != null) {
            _hashCode += getRentacarRequest().hashCode();
        }
        if (getAdvancedOptions() != null) {
            _hashCode += getAdvancedOptions().hashCode();
        }
        if (getRestrictedOptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRestrictedOptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRestrictedOptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getVersion() != null) {
            _hashCode += getVersion().hashCode();
        }
        if (getLanguage() != null) {
            _hashCode += getLanguage().hashCode();
        }
        if (getTimeStamp() != null) {
            _hashCode += getTimeStamp().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_RentacarBookingRulesRQ.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesRQ"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("version");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Version"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("language");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Language"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("timeStamp");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TimeStamp"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("login");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Login"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Login"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rentacarRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RentacarRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("advancedOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdvancedOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RentacarBookingRulesAdvancedOptions"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("restrictedOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RestrictedOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_RestrictedOption"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RestrictedOption"));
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
