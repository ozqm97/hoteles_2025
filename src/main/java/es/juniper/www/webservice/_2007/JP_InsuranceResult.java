/**
 * JP_InsuranceResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_InsuranceResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InsuranceInfo insuranceInfo;

    private es.juniper.www.webservice._2007.JP_Price[] prices;

    private java.lang.String code;  // attribute

    private java.lang.String destinationZone;  // attribute

    private java.lang.String originZone;  // attribute

    private java.lang.String ratePlanCode;  // attribute

    private es.juniper.www.webservice._2007.JP_AvailStatus status;  // attribute

    public JP_InsuranceResult() {
    }

    public JP_InsuranceResult(
           es.juniper.www.webservice._2007.JP_InsuranceInfo insuranceInfo,
           es.juniper.www.webservice._2007.JP_Price[] prices,
           java.lang.String code,
           java.lang.String destinationZone,
           java.lang.String originZone,
           java.lang.String ratePlanCode,
           es.juniper.www.webservice._2007.JP_AvailStatus status) {
           this.insuranceInfo = insuranceInfo;
           this.prices = prices;
           this.code = code;
           this.destinationZone = destinationZone;
           this.originZone = originZone;
           this.ratePlanCode = ratePlanCode;
           this.status = status;
    }


    /**
     * Gets the insuranceInfo value for this JP_InsuranceResult.
     * 
     * @return insuranceInfo
     */
    public es.juniper.www.webservice._2007.JP_InsuranceInfo getInsuranceInfo() {
        return insuranceInfo;
    }


    /**
     * Sets the insuranceInfo value for this JP_InsuranceResult.
     * 
     * @param insuranceInfo
     */
    public void setInsuranceInfo(es.juniper.www.webservice._2007.JP_InsuranceInfo insuranceInfo) {
        this.insuranceInfo = insuranceInfo;
    }


    /**
     * Gets the prices value for this JP_InsuranceResult.
     * 
     * @return prices
     */
    public es.juniper.www.webservice._2007.JP_Price[] getPrices() {
        return prices;
    }


    /**
     * Sets the prices value for this JP_InsuranceResult.
     * 
     * @param prices
     */
    public void setPrices(es.juniper.www.webservice._2007.JP_Price[] prices) {
        this.prices = prices;
    }


    /**
     * Gets the code value for this JP_InsuranceResult.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JP_InsuranceResult.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }


    /**
     * Gets the destinationZone value for this JP_InsuranceResult.
     * 
     * @return destinationZone
     */
    public java.lang.String getDestinationZone() {
        return destinationZone;
    }


    /**
     * Sets the destinationZone value for this JP_InsuranceResult.
     * 
     * @param destinationZone
     */
    public void setDestinationZone(java.lang.String destinationZone) {
        this.destinationZone = destinationZone;
    }


    /**
     * Gets the originZone value for this JP_InsuranceResult.
     * 
     * @return originZone
     */
    public java.lang.String getOriginZone() {
        return originZone;
    }


    /**
     * Sets the originZone value for this JP_InsuranceResult.
     * 
     * @param originZone
     */
    public void setOriginZone(java.lang.String originZone) {
        this.originZone = originZone;
    }


    /**
     * Gets the ratePlanCode value for this JP_InsuranceResult.
     * 
     * @return ratePlanCode
     */
    public java.lang.String getRatePlanCode() {
        return ratePlanCode;
    }


    /**
     * Sets the ratePlanCode value for this JP_InsuranceResult.
     * 
     * @param ratePlanCode
     */
    public void setRatePlanCode(java.lang.String ratePlanCode) {
        this.ratePlanCode = ratePlanCode;
    }


    /**
     * Gets the status value for this JP_InsuranceResult.
     * 
     * @return status
     */
    public es.juniper.www.webservice._2007.JP_AvailStatus getStatus() {
        return status;
    }


    /**
     * Sets the status value for this JP_InsuranceResult.
     * 
     * @param status
     */
    public void setStatus(es.juniper.www.webservice._2007.JP_AvailStatus status) {
        this.status = status;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_InsuranceResult)) return false;
        JP_InsuranceResult other = (JP_InsuranceResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.insuranceInfo==null && other.getInsuranceInfo()==null) || 
             (this.insuranceInfo!=null &&
              this.insuranceInfo.equals(other.getInsuranceInfo()))) &&
            ((this.prices==null && other.getPrices()==null) || 
             (this.prices!=null &&
              java.util.Arrays.equals(this.prices, other.getPrices()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode()))) &&
            ((this.destinationZone==null && other.getDestinationZone()==null) || 
             (this.destinationZone!=null &&
              this.destinationZone.equals(other.getDestinationZone()))) &&
            ((this.originZone==null && other.getOriginZone()==null) || 
             (this.originZone!=null &&
              this.originZone.equals(other.getOriginZone()))) &&
            ((this.ratePlanCode==null && other.getRatePlanCode()==null) || 
             (this.ratePlanCode!=null &&
              this.ratePlanCode.equals(other.getRatePlanCode()))) &&
            ((this.status==null && other.getStatus()==null) || 
             (this.status!=null &&
              this.status.equals(other.getStatus())));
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
        if (getInsuranceInfo() != null) {
            _hashCode += getInsuranceInfo().hashCode();
        }
        if (getPrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getPrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getPrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        if (getDestinationZone() != null) {
            _hashCode += getDestinationZone().hashCode();
        }
        if (getOriginZone() != null) {
            _hashCode += getOriginZone().hashCode();
        }
        if (getRatePlanCode() != null) {
            _hashCode += getRatePlanCode().hashCode();
        }
        if (getStatus() != null) {
            _hashCode += getStatus().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_InsuranceResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceResult"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("destinationZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "DestinationZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("originZone");
        attrField.setXmlName(new javax.xml.namespace.QName("", "OriginZone"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("ratePlanCode");
        attrField.setXmlName(new javax.xml.namespace.QName("", "RatePlanCode"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("status");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Status"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_AvailStatus"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("insuranceInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InsuranceInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InsuranceInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("prices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Prices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Price"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Price"));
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
