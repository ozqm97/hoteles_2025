/**
 * JP_FlightCheckAvailResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_FlightCheckAvailResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FlightPriceInformation priceInformation;

    private es.juniper.www.webservice._2007.JP_OptionalElements optionalElements;

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    private java.lang.String direction;  // attribute

    private boolean lowCost;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    public JP_FlightCheckAvailResult() {
    }

    public JP_FlightCheckAvailResult(
           es.juniper.www.webservice._2007.JP_FlightPriceInformation priceInformation,
           es.juniper.www.webservice._2007.JP_OptionalElements optionalElements,
           es.juniper.www.webservice._2007.JP_AvailStatus status,
           java.lang.String direction,
           boolean lowCost,
           java.lang.String ratePlanCode) {
           this.priceInformation = priceInformation;
           this.optionalElements = optionalElements;
           this.status = status;
           this.direction = direction;
           this.lowCost = lowCost;
           this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the priceInformation value for this JP_FlightCheckAvailResult.
     * 
     * @return priceInformation
     */
    public es.juniper.www.webservice._2007.JP_FlightPriceInformation getPriceInformation() {
        return priceInformation;
    }


    /**
     * Sets the priceInformation value for this JP_FlightCheckAvailResult.
     * 
     * @param priceInformation
     */
    public void setPriceInformation(es.juniper.www.webservice._2007.JP_FlightPriceInformation priceInformation) {
        this.priceInformation = priceInformation;
    }


    /**
     * Gets the optionalElements value for this JP_FlightCheckAvailResult.
     * 
     * @return optionalElements
     */
    public es.juniper.www.webservice._2007.JP_OptionalElements getOptionalElements() {
        return optionalElements;
    }


    /**
     * Sets the optionalElements value for this JP_FlightCheckAvailResult.
     * 
     * @param optionalElements
     */
    public void setOptionalElements(es.juniper.www.webservice._2007.JP_OptionalElements optionalElements) {
        this.optionalElements = optionalElements;
    }


    /**
     * Gets the status value for this JP_FlightCheckAvailResult.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_FlightCheckAvailResult.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }


    /**
     * Gets the direction value for this JP_FlightCheckAvailResult.
     * 
     * @return direction
     */
    public java.lang.String getDirection() {
        return direction;
    }


    /**
     * Sets the direction value for this JP_FlightCheckAvailResult.
     * 
     * @param direction
     */
    public void setDirection(java.lang.String direction) {
        this.direction = direction;
    }


    /**
     * Gets the lowCost value for this JP_FlightCheckAvailResult.
     * 
     * @return lowCost
     */
    public boolean isLowCost() {
        return lowCost;
    }


    /**
     * Sets the lowCost value for this JP_FlightCheckAvailResult.
     * 
     * @param lowCost
     */
    public void setLowCost(boolean lowCost) {
        this.lowCost = lowCost;
    }


    /**
     * Gets the ratePlanCode value for this JP_FlightCheckAvailResult.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_FlightCheckAvailResult.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_FlightCheckAvailResult)) return false;
        JP_FlightCheckAvailResult other = (JP_FlightCheckAvailResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.priceInformation==null && other.getPriceInformation()==null) || 
             (this.priceInformation!=null &&
              this.priceInformation.equals(other.getPriceInformation()))) &&
            ((this.optionalElements==null && other.getOptionalElements()==null) || 
             (this.optionalElements!=null &&
              this.optionalElements.equals(other.getOptionalElements()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus()))) &&
            ((this.direction==null && other.getDirection()==null) || 
             (this.direction!=null &&
              this.direction.equals(other.getDirection()))) &&
            this.lowCost == other.isLowCost() &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode())));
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
        if (getPriceInformation() != null) {
            _hashCode += getPriceInformation().hashCode();
        }
        if (getOptionalElements() != null) {
            _hashCode += getOptionalElements().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        if (getDirection() != null) {
            _hashCode += getDirection().hashCode();
        }
        _hashCode += (isLowCost() ? Boolean.TRUE : Boolean.FALSE).hashCode();
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_FlightCheckAvailResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightCheckAvailResult"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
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
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("priceInformation");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "PriceInformation"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FlightPriceInformation"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("optionalElements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "OptionalElements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_OptionalElements"));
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
