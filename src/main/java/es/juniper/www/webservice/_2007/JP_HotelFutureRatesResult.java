/**
 * JP_HotelFutureRatesResult.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelFutureRatesResult  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_FutureRatesResultInfo resultInfo;

    private es.juniper.www.webservice._2007.JP_HotelResult hotelResult;

    public JP_HotelFutureRatesResult() {
    }

    public JP_HotelFutureRatesResult(
           es.juniper.www.webservice._2007.JP_FutureRatesResultInfo resultInfo,
           es.juniper.www.webservice._2007.JP_HotelResult hotelResult) {
           this.resultInfo = resultInfo;
           this.hotelResult = hotelResult;
    }


    /**
     * Gets the resultInfo value for this JP_HotelFutureRatesResult.
     * 
     * @return resultInfo
     */
    public es.juniper.www.webservice._2007.JP_FutureRatesResultInfo getResultInfo() {
        return resultInfo;
    }


    /**
     * Sets the resultInfo value for this JP_HotelFutureRatesResult.
     * 
     * @param resultInfo
     */
    public void setResultInfo(es.juniper.www.webservice._2007.JP_FutureRatesResultInfo resultInfo) {
        this.resultInfo = resultInfo;
    }


    /**
     * Gets the hotelResult value for this JP_HotelFutureRatesResult.
     * 
     * @return hotelResult
     */
    public es.juniper.www.webservice._2007.JP_HotelResult getHotelResult() {
        return hotelResult;
    }


    /**
     * Sets the hotelResult value for this JP_HotelFutureRatesResult.
     * 
     * @param hotelResult
     */
    public void setHotelResult(es.juniper.www.webservice._2007.JP_HotelResult hotelResult) {
        this.hotelResult = hotelResult;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelFutureRatesResult)) return false;
        JP_HotelFutureRatesResult other = (JP_HotelFutureRatesResult) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.resultInfo==null && other.getResultInfo()==null) || 
             (this.resultInfo!=null &&
              this.resultInfo.equals(other.getResultInfo()))) &&
            ((this.hotelResult==null && other.getHotelResult()==null) || 
             (this.hotelResult!=null &&
              this.hotelResult.equals(other.getHotelResult())));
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
        if (getResultInfo() != null) {
            _hashCode += getResultInfo().hashCode();
        }
        if (getHotelResult() != null) {
            _hashCode += getHotelResult().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelFutureRatesResult.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelFutureRatesResult"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("resultInfo");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "ResultInfo"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_FutureRatesResultInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelResult");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelResult"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelResult"));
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
