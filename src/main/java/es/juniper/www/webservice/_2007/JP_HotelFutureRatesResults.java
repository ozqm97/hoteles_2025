/**
 * JP_HotelFutureRatesResults.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelFutureRatesResults  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelFutureRatesResult[] hotelFutureRatesResult;

    private es.juniper.www.webservice._2007.JP_WarningDetails warningDetails;

    public JP_HotelFutureRatesResults() {
    }

    public JP_HotelFutureRatesResults(
           es.juniper.www.webservice._2007.JP_HotelFutureRatesResult[] hotelFutureRatesResult,
           es.juniper.www.webservice._2007.JP_WarningDetails warningDetails) {
           this.hotelFutureRatesResult = hotelFutureRatesResult;
           this.warningDetails = warningDetails;
    }


    /**
     * Gets the hotelFutureRatesResult value for this JP_HotelFutureRatesResults.
     * 
     * @return hotelFutureRatesResult
     */
    public es.juniper.www.webservice._2007.JP_HotelFutureRatesResult[] getHotelFutureRatesResult() {
        return hotelFutureRatesResult;
    }


    /**
     * Sets the hotelFutureRatesResult value for this JP_HotelFutureRatesResults.
     * 
     * @param hotelFutureRatesResult
     */
    public void setHotelFutureRatesResult(es.juniper.www.webservice._2007.JP_HotelFutureRatesResult[] hotelFutureRatesResult) {
        this.hotelFutureRatesResult = hotelFutureRatesResult;
    }

    public es.juniper.www.webservice._2007.JP_HotelFutureRatesResult getHotelFutureRatesResult(int i) {
        return this.hotelFutureRatesResult[i];
    }

    public void setHotelFutureRatesResult(int i, es.juniper.www.webservice._2007.JP_HotelFutureRatesResult _value) {
        this.hotelFutureRatesResult[i] = _value;
    }


    /**
     * Gets the warningDetails value for this JP_HotelFutureRatesResults.
     * 
     * @return warningDetails
     */
    public es.juniper.www.webservice._2007.JP_WarningDetails getWarningDetails() {
        return warningDetails;
    }


    /**
     * Sets the warningDetails value for this JP_HotelFutureRatesResults.
     * 
     * @param warningDetails
     */
    public void setWarningDetails(es.juniper.www.webservice._2007.JP_WarningDetails warningDetails) {
        this.warningDetails = warningDetails;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelFutureRatesResults)) return false;
        JP_HotelFutureRatesResults other = (JP_HotelFutureRatesResults) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelFutureRatesResult==null && other.getHotelFutureRatesResult()==null) || 
             (this.hotelFutureRatesResult!=null &&
              java.util.Arrays.equals(this.hotelFutureRatesResult, other.getHotelFutureRatesResult()))) &&
            ((this.warningDetails==null && other.getWarningDetails()==null) || 
             (this.warningDetails!=null &&
              this.warningDetails.equals(other.getWarningDetails())));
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
        if (getHotelFutureRatesResult() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelFutureRatesResult());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelFutureRatesResult(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getWarningDetails() != null) {
            _hashCode += getWarningDetails().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelFutureRatesResults.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelFutureRatesResults"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelFutureRatesResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelFutureRatesResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelFutureRatesResult"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("warningDetails");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "WarningDetails"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_WarningDetails"));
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
