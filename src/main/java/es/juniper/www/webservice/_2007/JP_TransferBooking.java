/**
 * JP_TransferBooking.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferBooking  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Login login;

    private es.juniper.www.webservice._2007.JP_Pax[] paxes;

    private es.juniper.www.webservice._2007.JP_Holder holder;

    private java.lang.String reservationLocator;

    private java.lang.String externalBookingReference;

    private java.lang.String fileNumber;

    private es.juniper.www.webservice._2007.JP_Agent agent;

    private es.juniper.www.webservice._2007.JP_Comment[] comments;

    private es.juniper.www.webservice._2007.JP_TransferElement[] elements;

    private es.juniper.www.webservice._2007.JP_ServicesBookingAdvancedOptions advancedOptions;

    private es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions;

    private java.lang.String version;  // attribute

    private java.lang.String language;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    public JP_TransferBooking() {
    }

    public JP_TransferBooking(
           es.juniper.www.webservice._2007.JP_Login login,
           es.juniper.www.webservice._2007.JP_Pax[] paxes,
           es.juniper.www.webservice._2007.JP_Holder holder,
           java.lang.String reservationLocator,
           java.lang.String externalBookingReference,
           java.lang.String fileNumber,
           es.juniper.www.webservice._2007.JP_Agent agent,
           es.juniper.www.webservice._2007.JP_Comment[] comments,
           es.juniper.www.webservice._2007.JP_TransferElement[] elements,
           es.juniper.www.webservice._2007.JP_ServicesBookingAdvancedOptions advancedOptions,
           es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions,
           java.lang.String version,
           java.lang.String language,
           java.util.Calendar timeStamp) {
           this.login = login;
           this.paxes = paxes;
           this.holder = holder;
           this.reservationLocator = reservationLocator;
           this.externalBookingReference = externalBookingReference;
           this.fileNumber = fileNumber;
           this.agent = agent;
           this.comments = comments;
           this.elements = elements;
           this.advancedOptions = advancedOptions;
           this.restrictedOptions = restrictedOptions;
           this.version = version;
           this.language = language;
           this.timeStamp = timeStamp;
    }


    /**
     * Gets the login value for this JP_TransferBooking.
     * 
     * @return login
     */
    public es.juniper.www.webservice._2007.JP_Login getLogin() {
        return login;
    }


    /**
     * Sets the login value for this JP_TransferBooking.
     * 
     * @param login
     */
    public void setLogin(es.juniper.www.webservice._2007.JP_Login login) {
        this.login = login;
    }


    /**
     * Gets the paxes value for this JP_TransferBooking.
     * 
     * @return paxes
     */
    public es.juniper.www.webservice._2007.JP_Pax[] getPaxes() {
        return paxes;
    }


    /**
     * Sets the paxes value for this JP_TransferBooking.
     * 
     * @param paxes
     */
    public void setPaxes(es.juniper.www.webservice._2007.JP_Pax[] paxes) {
        this.paxes = paxes;
    }


    /**
     * Gets the holder value for this JP_TransferBooking.
     * 
     * @return holder
     */
    public es.juniper.www.webservice._2007.JP_Holder getHolder() {
        return holder;
    }


    /**
     * Sets the holder value for this JP_TransferBooking.
     * 
     * @param holder
     */
    public void setHolder(es.juniper.www.webservice._2007.JP_Holder holder) {
        this.holder = holder;
    }


    /**
     * Gets the reservationLocator value for this JP_TransferBooking.
     * 
     * @return reservationLocator
     */
    public java.lang.String getReservationLocator() {
        return reservationLocator;
    }


    /**
     * Sets the reservationLocator value for this JP_TransferBooking.
     * 
     * @param reservationLocator
     */
    public void setReservationLocator(java.lang.String reservationLocator) {
        this.reservationLocator = reservationLocator;
    }


    /**
     * Gets the externalBookingReference value for this JP_TransferBooking.
     * 
     * @return externalBookingReference
     */
    public java.lang.String getExternalBookingReference() {
        return externalBookingReference;
    }


    /**
     * Sets the externalBookingReference value for this JP_TransferBooking.
     * 
     * @param externalBookingReference
     */
    public void setExternalBookingReference(java.lang.String externalBookingReference) {
        this.externalBookingReference = externalBookingReference;
    }


    /**
     * Gets the fileNumber value for this JP_TransferBooking.
     * 
     * @return fileNumber
     */
    public java.lang.String getFileNumber() {
        return fileNumber;
    }


    /**
     * Sets the fileNumber value for this JP_TransferBooking.
     * 
     * @param fileNumber
     */
    public void setFileNumber(java.lang.String fileNumber) {
        this.fileNumber = fileNumber;
    }


    /**
     * Gets the agent value for this JP_TransferBooking.
     * 
     * @return agent
     */
    public es.juniper.www.webservice._2007.JP_Agent getAgent() {
        return agent;
    }


    /**
     * Sets the agent value for this JP_TransferBooking.
     * 
     * @param agent
     */
    public void setAgent(es.juniper.www.webservice._2007.JP_Agent agent) {
        this.agent = agent;
    }


    /**
     * Gets the comments value for this JP_TransferBooking.
     * 
     * @return comments
     */
    public es.juniper.www.webservice._2007.JP_Comment[] getComments() {
        return comments;
    }


    /**
     * Sets the comments value for this JP_TransferBooking.
     * 
     * @param comments
     */
    public void setComments(es.juniper.www.webservice._2007.JP_Comment[] comments) {
        this.comments = comments;
    }


    /**
     * Gets the elements value for this JP_TransferBooking.
     * 
     * @return elements
     */
    public es.juniper.www.webservice._2007.JP_TransferElement[] getElements() {
        return elements;
    }


    /**
     * Sets the elements value for this JP_TransferBooking.
     * 
     * @param elements
     */
    public void setElements(es.juniper.www.webservice._2007.JP_TransferElement[] elements) {
        this.elements = elements;
    }


    /**
     * Gets the advancedOptions value for this JP_TransferBooking.
     * 
     * @return advancedOptions
     */
    public es.juniper.www.webservice._2007.JP_ServicesBookingAdvancedOptions getAdvancedOptions() {
        return advancedOptions;
    }


    /**
     * Sets the advancedOptions value for this JP_TransferBooking.
     * 
     * @param advancedOptions
     */
    public void setAdvancedOptions(es.juniper.www.webservice._2007.JP_ServicesBookingAdvancedOptions advancedOptions) {
        this.advancedOptions = advancedOptions;
    }


    /**
     * Gets the restrictedOptions value for this JP_TransferBooking.
     * 
     * @return restrictedOptions
     */
    public es.juniper.www.webservice._2007.JP_RestrictedOption[] getRestrictedOptions() {
        return restrictedOptions;
    }


    /**
     * Sets the restrictedOptions value for this JP_TransferBooking.
     * 
     * @param restrictedOptions
     */
    public void setRestrictedOptions(es.juniper.www.webservice._2007.JP_RestrictedOption[] restrictedOptions) {
        this.restrictedOptions = restrictedOptions;
    }


    /**
     * Gets the version value for this JP_TransferBooking.
     * 
     * @return version
     */
    public java.lang.String getVersion() {
        return version;
    }


    /**
     * Sets the version value for this JP_TransferBooking.
     * 
     * @param version
     */
    public void setVersion(java.lang.String version) {
        this.version = version;
    }


    /**
     * Gets the language value for this JP_TransferBooking.
     * 
     * @return language
     */
    public java.lang.String getLanguage() {
        return language;
    }


    /**
     * Sets the language value for this JP_TransferBooking.
     * 
     * @param language
     */
    public void setLanguage(java.lang.String language) {
        this.language = language;
    }


    /**
     * Gets the timeStamp value for this JP_TransferBooking.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_TransferBooking.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferBooking)) return false;
        JP_TransferBooking other = (JP_TransferBooking) obj;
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
            ((this.holder==null && other.getHolder()==null) || 
             (this.holder!=null &&
              this.holder.equals(other.getHolder()))) &&
            ((this.reservationLocator==null && other.getReservationLocator()==null) || 
             (this.reservationLocator!=null &&
              this.reservationLocator.equals(other.getReservationLocator()))) &&
            ((this.externalBookingReference==null && other.getExternalBookingReference()==null) || 
             (this.externalBookingReference!=null &&
              this.externalBookingReference.equals(other.getExternalBookingReference()))) &&
            ((this.fileNumber==null && other.getFileNumber()==null) || 
             (this.fileNumber!=null &&
              this.fileNumber.equals(other.getFileNumber()))) &&
            ((this.agent==null && other.getAgent()==null) || 
             (this.agent!=null &&
              this.agent.equals(other.getAgent()))) &&
            ((this.comments==null && other.getComments()==null) || 
             (this.comments!=null &&
              java.util.Arrays.equals(this.comments, other.getComments()))) &&
            ((this.elements==null && other.getElements()==null) || 
             (this.elements!=null &&
              java.util.Arrays.equals(this.elements, other.getElements()))) &&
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
        if (getHolder() != null) {
            _hashCode += getHolder().hashCode();
        }
        if (getReservationLocator() != null) {
            _hashCode += getReservationLocator().hashCode();
        }
        if (getExternalBookingReference() != null) {
            _hashCode += getExternalBookingReference().hashCode();
        }
        if (getFileNumber() != null) {
            _hashCode += getFileNumber().hashCode();
        }
        if (getAgent() != null) {
            _hashCode += getAgent().hashCode();
        }
        if (getComments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getComments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getComments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getElements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getElements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getElements(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        new org.apache.axis.description.TypeDesc(JP_TransferBooking.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferBooking"));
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
        elemField.setFieldName("holder");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Holder"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Holder"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("reservationLocator");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ReservationLocator"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("externalBookingReference");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExternalBookingReference"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("fileNumber");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FileNumber"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("agent");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Agent"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Agent"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("comments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Comments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Comment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Comment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("elements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Elements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "TransferElement"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("advancedOptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "AdvancedOptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServicesBookingAdvancedOptions"));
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
