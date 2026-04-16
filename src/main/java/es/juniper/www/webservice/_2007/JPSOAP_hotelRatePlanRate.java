/**
 * JPSOAP_hotelRatePlanRate.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JPSOAP_hotelRatePlanRate  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] stayDates;

    private es.juniper.www.webservice._2007.JPSOAP_RateDiscounts rateDiscounts;

    private es.juniper.www.webservice._2007.JPSOAP_RatePrice[] ratePrices;

    private es.juniper.www.webservice._2007.JPSOAP_Ages ages;

    private java.lang.String code;  // attribute

    public JPSOAP_hotelRatePlanRate() {
    }

    public JPSOAP_hotelRatePlanRate(
           es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] stayDates,
           es.juniper.www.webservice._2007.JPSOAP_RateDiscounts rateDiscounts,
           es.juniper.www.webservice._2007.JPSOAP_RatePrice[] ratePrices,
           es.juniper.www.webservice._2007.JPSOAP_Ages ages,
           java.lang.String code) {
           this.stayDates = stayDates;
           this.rateDiscounts = rateDiscounts;
           this.ratePrices = ratePrices;
           this.ages = ages;
           this.code = code;
    }


    /**
     * Gets the stayDates value for this JPSOAP_hotelRatePlanRate.
     * 
     * @return stayDates
     */
    public es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] getStayDates() {
        return stayDates;
    }


    /**
     * Sets the stayDates value for this JPSOAP_hotelRatePlanRate.
     * 
     * @param stayDates
     */
    public void setStayDates(es.juniper.www.webservice._2007.JPSOAP_DateIntervals[] stayDates) {
        this.stayDates = stayDates;
    }


    /**
     * Gets the rateDiscounts value for this JPSOAP_hotelRatePlanRate.
     * 
     * @return rateDiscounts
     */
    public es.juniper.www.webservice._2007.JPSOAP_RateDiscounts getRateDiscounts() {
        return rateDiscounts;
    }


    /**
     * Sets the rateDiscounts value for this JPSOAP_hotelRatePlanRate.
     * 
     * @param rateDiscounts
     */
    public void setRateDiscounts(es.juniper.www.webservice._2007.JPSOAP_RateDiscounts rateDiscounts) {
        this.rateDiscounts = rateDiscounts;
    }


    /**
     * Gets the ratePrices value for this JPSOAP_hotelRatePlanRate.
     * 
     * @return ratePrices
     */
    public es.juniper.www.webservice._2007.JPSOAP_RatePrice[] getRatePrices() {
        return ratePrices;
    }


    /**
     * Sets the ratePrices value for this JPSOAP_hotelRatePlanRate.
     * 
     * @param ratePrices
     */
    public void setRatePrices(es.juniper.www.webservice._2007.JPSOAP_RatePrice[] ratePrices) {
        this.ratePrices = ratePrices;
    }


    /**
     * Gets the ages value for this JPSOAP_hotelRatePlanRate.
     * 
     * @return ages
     */
    public es.juniper.www.webservice._2007.JPSOAP_Ages getAges() {
        return ages;
    }


    /**
     * Sets the ages value for this JPSOAP_hotelRatePlanRate.
     * 
     * @param ages
     */
    public void setAges(es.juniper.www.webservice._2007.JPSOAP_Ages ages) {
        this.ages = ages;
    }


    /**
     * Gets the code value for this JPSOAP_hotelRatePlanRate.
     * 
     * @return code
     */
    public java.lang.String getCode() {
        return code;
    }


    /**
     * Sets the code value for this JPSOAP_hotelRatePlanRate.
     * 
     * @param code
     */
    public void setCode(java.lang.String code) {
        this.code = code;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JPSOAP_hotelRatePlanRate)) return false;
        JPSOAP_hotelRatePlanRate other = (JPSOAP_hotelRatePlanRate) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.stayDates==null && other.getStayDates()==null) || 
             (this.stayDates!=null &&
              java.util.Arrays.equals(this.stayDates, other.getStayDates()))) &&
            ((this.rateDiscounts==null && other.getRateDiscounts()==null) || 
             (this.rateDiscounts!=null &&
              this.rateDiscounts.equals(other.getRateDiscounts()))) &&
            ((this.ratePrices==null && other.getRatePrices()==null) || 
             (this.ratePrices!=null &&
              java.util.Arrays.equals(this.ratePrices, other.getRatePrices()))) &&
            ((this.ages==null && other.getAges()==null) || 
             (this.ages!=null &&
              this.ages.equals(other.getAges()))) &&
            ((this.code==null && other.getCode()==null) || 
             (this.code!=null &&
              this.code.equals(other.getCode())));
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
        if (getStayDates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getStayDates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getStayDates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getRateDiscounts() != null) {
            _hashCode += getRateDiscounts().hashCode();
        }
        if (getRatePrices() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getRatePrices());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getRatePrices(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getAges() != null) {
            _hashCode += getAges().hashCode();
        }
        if (getCode() != null) {
            _hashCode += getCode().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JPSOAP_hotelRatePlanRate.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_hotelRatePlanRate"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("code");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Code"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("stayDates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "StayDates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_DateIntervals"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Date"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("rateDiscounts");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RateDiscounts"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RateDiscounts"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ratePrices");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RatePrices"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_RatePrice"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "RatePrice"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("ages");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Ages"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_Ages"));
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
