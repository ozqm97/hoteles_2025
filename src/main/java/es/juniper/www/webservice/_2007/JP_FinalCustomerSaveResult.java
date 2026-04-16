/**
 * JP_FinalCustomerSaveResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FinalCustomerSaveResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_ErrorType[] errors;

    private es.juniper.www.webservice._2007.JP_Warnings warnings;

    private es.juniper.www.webservice._2007.JP_FinalCustomerData[] finalCustomer;

    private java.lang.String url;  // attribute

    private java.util.Calendar timeStamp;  // attribute

    private java.lang.String intCode;  // attribute

    public JP_FinalCustomerSaveResult() {
    }

    public JP_FinalCustomerSaveResult(
           es.juniper.www.webservice._2007.JP_ErrorType[] errors,
           es.juniper.www.webservice._2007.JP_Warnings warnings,
           es.juniper.www.webservice._2007.JP_FinalCustomerData[] finalCustomer,
           java.lang.String url,
           java.util.Calendar timeStamp,
           java.lang.String intCode) {
           this.errors = errors;
           this.warnings = warnings;
           this.finalCustomer = finalCustomer;
           this.url = url;
           this.timeStamp = timeStamp;
           this.intCode = intCode;
    }


    /**
     * Gets the errors value for this JP_FinalCustomerSaveResult.
     * 
     * @return errors
     */
    public es.juniper.www.webservice._2007.JP_ErrorType[] getErrors() {
        return errors;
    }


    /**
     * Sets the errors value for this JP_FinalCustomerSaveResult.
     * 
     * @param errors
     */
    public void setErrors(es.juniper.www.webservice._2007.JP_ErrorType[] errors) {
        this.errors = errors;
    }


    /**
     * Gets the warnings value for this JP_FinalCustomerSaveResult.
     * 
     * @return warnings
     */
    public es.juniper.www.webservice._2007.JP_Warnings getWarnings() {
        return warnings;
    }


    /**
     * Sets the warnings value for this JP_FinalCustomerSaveResult.
     * 
     * @param warnings
     */
    public void setWarnings(es.juniper.www.webservice._2007.JP_Warnings warnings) {
        this.warnings = warnings;
    }


    /**
     * Gets the finalCustomer value for this JP_FinalCustomerSaveResult.
     * 
     * @return finalCustomer
     */
    public es.juniper.www.webservice._2007.JP_FinalCustomerData[] getFinalCustomer() {
        return finalCustomer;
    }


    /**
     * Sets the finalCustomer value for this JP_FinalCustomerSaveResult.
     * 
     * @param finalCustomer
     */
    public void setFinalCustomer(es.juniper.www.webservice._2007.JP_FinalCustomerData[] finalCustomer) {
        this.finalCustomer = finalCustomer;
    }

    public es.juniper.www.webservice._2007.JP_FinalCustomerData getFinalCustomer(int i) {
        return this.finalCustomer[i];
    }

    public void setFinalCustomer(int i, es.juniper.www.webservice._2007.JP_FinalCustomerData _value) {
        this.finalCustomer[i] = _value;
    }


    /**
     * Gets the url value for this JP_FinalCustomerSaveResult.
     * 
     * @return url
     */
    public java.lang.String getUrl() {
        return url;
    }


    /**
     * Sets the url value for this JP_FinalCustomerSaveResult.
     * 
     * @param url
     */
    public void setUrl(java.lang.String url) {
        this.url = url;
    }


    /**
     * Gets the timeStamp value for this JP_FinalCustomerSaveResult.
     * 
     * @return timeStamp
     */
    public java.util.Calendar getTimeStamp() {
        return timeStamp;
    }


    /**
     * Sets the timeStamp value for this JP_FinalCustomerSaveResult.
     * 
     * @param timeStamp
     */
    public void setTimeStamp(java.util.Calendar timeStamp) {
        this.timeStamp = timeStamp;
    }


    /**
     * Gets the intCode value for this JP_FinalCustomerSaveResult.
     * 
     * @return intCode
     */
    public java.lang.String getIntCode() {
        return intCode;
    }


    /**
     * Sets the intCode value for this JP_FinalCustomerSaveResult.
     * 
     * @param intCode
     */
    public void setIntCode(java.lang.String intCode) {
        this.intCode = intCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FinalCustomerSaveResult)) return false;
        JP_FinalCustomerSaveResult other = (JP_FinalCustomerSaveResult) obj;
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
            ((this.finalCustomer==null && other.getFinalCustomer()==null) || 
             (this.finalCustomer!=null &&
              java.util.Arrays.equals(this.finalCustomer, other.getFinalCustomer()))) &&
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
        if (getFinalCustomer() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getFinalCustomer());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getFinalCustomer(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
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
        new org.apache.axis.description.TypeDesc(JP_FinalCustomerSaveResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerSaveResult"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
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
        elemField.setFieldName("finalCustomer");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "FinalCustomer"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FinalCustomerData"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
