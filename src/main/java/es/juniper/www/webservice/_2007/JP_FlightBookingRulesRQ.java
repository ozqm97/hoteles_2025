/**
 * JP_FlightBookingRulesRQ.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightBookingRulesRQ  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Login login;

    private es.juniper.www.webservice._2007.JP_Pax[] paxes;

    private es.juniper.www.webservice._2007.JP_FlightBookingRulesRequest flightBookingRulesRequest;

    private es.juniper.www.webservice._2007.JP_FlightBookingRulesAdvancedOptions advancedOptions;

    private es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions;

    private es.juniper.www.webservice._2007.JP_FlightAssignSeats assignSeats;

    private java.lang.String version;  // attribute

    private java.lang.String language;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    public JP_FlightBookingRulesRQ() {
    }

    public JP_FlightBookingRulesRQ(
           es.juniper.www.webservice._2007.JP_Login login,
           es.juniper.www.webservice._2007.JP_Pax[] paxes,
           es.juniper.www.webservice._2007.JP_FlightBookingRulesRequest flightBookingRulesRequest,
           es.juniper.www.webservice._2007.JP_FlightBookingRulesAdvancedOptions advancedOptions,
           es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions,
           es.juniper.www.webservice._2007.JP_FlightAssignSeats assignSeats,
           java.lang.String version,
           java.lang.String language,
           java.util.Calendar timeStamp) {
           this.login = login;
           this.paxes = paxes;
           this.flightBookingRulesRequest = flightBookingRulesRequest;
           this.advancedOptions = advancedOptions;
           this.restrictedOptions = restrictedOptions;
           this.assignSeats = assignSeats;
           this.version = version;
           this.language = language;
           this.timeStamp = timeStamp;
    }


    /**
     * Gets the login value for this JP_FlightBookingRulesRQ.
     * 
     * @return login
     */
    public es.juniper.www.webservice._2007.JP_Login getLogin() {
        return login;
    }


    /**
     * Sets the login value for this JP_FlightBookingRulesRQ.
     * 
     * @param login
     */
    public void setLogin(es.juniper.www.webservice._2007.JP_Login login) {
        this.login = login;
    }


    /**
     * Gets the paxes value for this JP_FlightBookingRulesRQ.
     * 
     * @return paxes
     */
    public es.juniper.www.webservice._2007.JP_Pax[] getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this JP_FlightBookingRulesRQ.
     * 
     * @param paxes
     */
    public void setPaxes(es.juniper.www.webservice._2007.JP_Pax[] paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the flightBookingRulesRequest value for this JP_FlightBookingRulesRQ.
     * 
     * @return flightBookingRulesRequest
     */
    public es.juniper.www.webservice._2007.JP_FlightBookingRulesRequest getFlightBookingRulesRequest() {
        return flightBookingRulesRequest;
    }


    /**
     * Sets the flightBookingRulesRequest value for this JP_FlightBookingRulesRQ.
     * 
     * @param flightBookingRulesRequest
     */
    public void setFlightBookingRulesRequest(es.juniper.www.webservice._2007.JP_FlightBookingRulesRequest flightBookingRulesRequest) {
        this.flightBookingRulesRequest = flightBookingRulesRequest;
    }


    /**
     * Gets the advancedOptions value for this JP_FlightBookingRulesRQ.
     * 
     * @return advancedOptions
     */
    public es.juniper.www.webservice._2007.JP_FlightBookingRulesAdvancedOptions getAdvancedOptions() {
        return advancedOptions;
    }


    /**
     * Sets the advancedOptions value for this JP_FlightBookingRulesRQ.
     * 
     * @param advancedOptions
     */
    public void setAdvancedOptions(es.juniper.www.webservice._2007.JP_FlightBookingRulesAdvancedOptions advancedOptions) {
        this.advancedOptions = advancedOptions;
    }


    /**
     * Gets the restrictedOptions value for this JP_FlightBookingRulesRQ.
     * 
     * @return restrictedOptions
     */
    public es.juniper.www.webservice._2007.JP_RestrictedOption[] getRestrictedOptions() {
        return restrictedOptions;
    }


    /**
     * Sets the restrictedOptions value for this JP_FlightBookingRulesRQ.
     * 
     * @param restrictedOptions
     */
    public void setRestrictedOptions(es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions) {
        this.restrictedOptions = restrictedOptions;
    }


    /**
     * Gets the assignSeats value for this JP_FlightBookingRulesRQ.
     * 
     * @return assignSeats
     */
    public es.juniper.www.webservice._2007.JP_FlightAssignSeats getAssignSeats() {
        return assignSeats;
    }


    /**
     * Sets the assignSeats value for this JP_FlightBookingRulesRQ.
     * 
     * @param assignSeats
     */
    public void setAssignSeats(es.juniper.www.webservice._2007.JP_FlightAssignSeats assignSeats) {
        this.assignSeats = assignSeats;
    }


    /**
     * Gets the version value for this JP_FlightBookingRulesRQ.
     * 
     * @return version
     */
    public java.lang.String getVersion() {
        return version;
    }


    /**
     * Sets the version value for this JP_FlightBookingRulesRQ.
     * 
     * @param version
     */
    public void setVersion(java.lang.String version) {
        this.version = version;
    }


    /**
     * Gets the language value for this JP_FlightBookingRulesRQ.
     * 
     * @return language
     */
    public java.lang.String getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_FlightBookingRulesRQ.
     * 
     * @param language
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }


    /**
     * Gets the timeStamp value for this JP_FlightBookingRulesRQ.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_FlightBookingRulesRQ.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightBookingRulesRQ)) return false;
        JP_FlightBookingRulesRQ other = (JP_FlightBookingRulesRQ) obj;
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
            ((this.paxes==null && other.getPaxes()==null) || 
             (this.paxes!=null &&
              java.util.Arrays.equals(this.paxes, other.getPaxes()))) &&
            ((this.flightBookingRulesRequest==null && other.getFlightBookingRulesRequest()==null) || 
             (this.flightBookingRulesRequest!=null &&
              this.flightBookingRulesRequest.equals(other.getFlightBookingRulesRequest()))) &&
            ((this.advancedOptions==null && other.getAdvancedOptions()==null) || 
             (this.advancedOptions!=null &&
              this.advancedOptions.equals(other.getAdvancedOptions()))) &&
            ((this.restrictedOptions==null && other.getRestrictedOptions()==null) || 
             (this.restrictedOptions!=null &&
              java.util.Arrays.equals(this.restrictedOptions, other.getRestrictedOptions()))) &&
            ((this.assignSeats==null && other.getAssignSeats()==null) || 
             (this.assignSeats!=null &&
              this.assignSeats.equals(other.getAssignSeats()))) &&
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
        if (getPaxes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPaxes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPaxes(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getFlightBookingRulesRequest() != null) {
            _hashCode += getFlightBookingRulesRequest().hashCode();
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
        if (getAssignSeats() != null) {
            _hashCode += getAssignSeats().hashCode();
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
        new org.apache.axis.description.TypeDesc(JP_FlightBookingRulesRQ.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesRQ"));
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
        elemField.setFieldName("paxes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Paxes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Pax"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Pax"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("flightBookingRulesRequest");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FlightBookingRulesRequest"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesRequest"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("advancedOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdvancedOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightBookingRulesAdvancedOptions"));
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
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("assignSeats");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AssignSeats"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightAssignSeats"));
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
