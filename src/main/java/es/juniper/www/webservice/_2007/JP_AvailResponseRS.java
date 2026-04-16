/**
 * JP_AvailResponseRS.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_AvailResponseRS  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ErrorType[] errors;

    private es.juniper.www.webservice._2007.JP_Warnings warnings;

    private java.lang.String extraInfo;

    private es.juniper.www.webservice._2007.JP_Results results;

    private es.juniper.www.webservice._2007.JP_OptionalDescriptions optionalDescriptions;

    private java.lang.String processingTime;  // attribute

    private java.lang.String url;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    private java.lang.String intCode;  // attribute

    public JP_AvailResponseRS() {
    }

    public JP_AvailResponseRS(
           es.juniper.www.webservice._2007.JP_ErrorType[] errors,
           es.juniper.www.webservice._2007.JP_Warnings warnings,
           java.lang.String extraInfo,
           es.juniper.www.webservice._2007.JP_Results results,
           es.juniper.www.webservice._2007.JP_OptionalDescriptions optionalDescriptions,
           java.lang.String processingTime,
           java.lang.String url,
           java.util.Calendar timeStamp,
           java.lang.String intCode) {
           this.errors = errors;
           this.warnings = warnings;
           this.extraInfo = extraInfo;
           this.results = results;
           this.optionalDescriptions = optionalDescriptions;
           this.processingTime = processingTime;
           this.url = url;
           this.timeStamp = timeStamp;
           this.intCode = intCode;
    }


    /**
     * Gets the errors value for this JP_AvailResponseRS.
     * 
     * @return errors
     */
    public es.juniper.www.webservice._2007.JP_ErrorType[] getErrors() {
        return errors;
    }


    /**
     * Sets the errors value for this JP_AvailResponseRS.
     * 
     * @param errors
     */
    public void setErrors(es.juniper.www.webservice._2007.JP_ErrorType[] errors) {
        this.errors = errors;
    }


    /**
     * Gets the warnings value for this JP_AvailResponseRS.
     * 
     * @return warnings
     */
    public es.juniper.www.webservice._2007.JP_Warnings getWarnings() {
        return warnings;
    }


    /**
     * Sets the warnings value for this JP_AvailResponseRS.
     * 
     * @param warnings
     */
    public void setWarnings(es.juniper.www.webservice._2007.JP_Warnings warnings) {
        this.warnings = warnings;
    }


    /**
     * Gets the extraInfo value for this JP_AvailResponseRS.
     * 
     * @return extraInfo
     */
    public java.lang.String getExtraInfo() {
        return extraInfo;
    }


    /**
     * Sets the extraInfo value for this JP_AvailResponseRS.
     * 
     * @param extraInfo
     */
    public void setExtraInfo(java.lang.String extraInfo) {
        this.extraInfo = extraInfo;
    }


    /**
     * Gets the results value for this JP_AvailResponseRS.
     * 
     * @return results
     */
    public es.juniper.www.webservice._2007.JP_Results getResults() {
        return results;
    }


    /**
     * Sets the results value for this JP_AvailResponseRS.
     * 
     * @param results
     */
    public void setResults(es.juniper.www.webservice._2007.JP_Results results) {
        this.results = results;
    }


    /**
     * Gets the optionalDescriptions value for this JP_AvailResponseRS.
     * 
     * @return optionalDescriptions
     */
    public es.juniper.www.webservice._2007.JP_OptionalDescriptions getOptionalDescriptions() {
        return optionalDescriptions;
    }


    /**
     * Sets the optionalDescriptions value for this JP_AvailResponseRS.
     * 
     * @param optionalDescriptions
     */
    public void setOptionalDescriptions(es.juniper.www.webservice._2007.JP_OptionalDescriptions optionalDescriptions) {
        this.optionalDescriptions = optionalDescriptions;
    }


    /**
     * Gets the processingTime value for this JP_AvailResponseRS.
     * 
     * @return processingTime
     */
    public java.lang.String getProcessingTime() {
        return processingTime;
    }


    /**
     * Sets the processingTime value for this JP_AvailResponseRS.
     * 
     * @param processingTime
     */
    public void setProcessingTime(java.lang.String processingTime) {
        this.processingTime = processingTime;
    }


    /**
     * Gets the url value for this JP_AvailResponseRS.
     * 
     * @return url
     */
    public java.lang.String getUrl() {
        return url;
    }


    /**
     * Sets the url value for this JP_AvailResponseRS.
     * 
     * @param url
     */
    public void setUrl(java.lang.String url) {
        this.url = url;
    }


    /**
     * Gets the timeStamp value for this JP_AvailResponseRS.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_AvailResponseRS.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }


    /**
     * Gets the intCode value for this JP_AvailResponseRS.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_AvailResponseRS.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_AvailResponseRS)) return false;
        JP_AvailResponseRS other = (JP_AvailResponseRS) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.errors==null && other.getErrors()==null) || 
             (this.errors!=null &&
              java.util.Arrays.equals(this.errors, other.getErrors()))) &&
            ((this.warnings==null && other.getWarnings()==null) || 
             (this.warnings!=null &&
              this.warnings.equals(other.getWarnings()))) &&
            ((this.extraInfo==null && other.getExtraInfo()==null) || 
             (this.extraInfo!=null &&
              this.extraInfo.equals(other.getExtraInfo()))) &&
            ((this.results==null && other.getResults()==null) || 
             (this.results!=null &&
              this.results.equals(other.getResults()))) &&
            ((this.optionalDescriptions==null && other.getOptionalDescriptions()==null) || 
             (this.optionalDescriptions!=null &&
              this.optionalDescriptions.equals(other.getOptionalDescriptions()))) &&
            ((this.processingTime==null && other.getProcessingTime()==null) || 
             (this.processingTime!=null &&
              this.processingTime.equals(other.getProcessingTime()))) &&
            ((this.url==null && other.getUrl()==null) || 
             (this.url!=null &&
              this.url.equals(other.getUrl()))) &&
            ((this.timeStamp==null && other.getTimeStamp()==null) || 
             (this.timeStamp!=null &&
              this.timeStamp.equals(other.getTimeStamp()))) &&
            ((this.intCode==null && other.getIntCode()==null) || 
             (this.intCode!=null &&
              this.intCode.equals(other.getIntCode())));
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
        if (getErrors() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getErrors());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getErrors(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getWarnings() != null) {
            _hashCode += getWarnings().hashCode();
        }
        if (getExtraInfo() != null) {
            _hashCode += getExtraInfo().hashCode();
        }
        if (getResults() != null) {
            _hashCode += getResults().hashCode();
        }
        if (getOptionalDescriptions() != null) {
            _hashCode += getOptionalDescriptions().hashCode();
        }
        if (getProcessingTime() != null) {
            _hashCode += getProcessingTime().hashCode();
        }
        if (getUrl() != null) {
            _hashCode += getUrl().hashCode();
        }
        if (getTimeStamp() != null) {
            _hashCode += getTimeStamp().hashCode();
        }
        if (getIntCode() != null) {
            _hashCode += getIntCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_AvailResponseRS.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailResponseRS"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("processingTime");
        attrField.setXmlName(new javax.xml.namespace.QName("", "ProcessingTime"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("url");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Url"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("timeStamp");
        attrField.setXmlName(new javax.xml.namespace.QName("", "TimeStamp"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "dateTime"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("intCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "IntCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("errors");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Errors"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ErrorType"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Error"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warnings");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Warnings"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Warnings"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("extraInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ExtraInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("results");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Results"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Results"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalDescriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalDescriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalDescriptions"));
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
