/**
 * JP_HotelInfoPortfolio.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelInfoPortfolio  extends es.juniper.www.webservice._2007.JP_ExtendedHotelInfo  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_City city;

    public JP_HotelInfoPortfolio() {
    }

    public JP_HotelInfoPortfolio(
           java.lang.String code,
           java.lang.String JPCode,
           java.lang.String supplierCode,
           java.lang.String giataCode,
           boolean hasSynonyms,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Zone zone,
           java.lang.String address,
           java.lang.String areaID,
           java.lang.String cityName,
           java.lang.String countryName,
           java.lang.String zipCode,
           java.lang.String latitude,
           java.lang.String longitude,
           es.juniper.www.webservice._2007.JP_HotelCategory hotelCategory,
           es.juniper.www.webservice._2007.JP_JPCodeSynonym[] JPCodeSynonyms,
           es.juniper.www.webservice._2007.JP_City city) {
        super(
            code,
            JPCode,
            supplierCode,
            giataCode,
            hasSynonyms,
            name,
            zone,
            address,
            areaID,
            cityName,
            countryName,
            zipCode,
            latitude,
            longitude,
            hotelCategory,
            JPCodeSynonyms);
        this.city = city;
    }


    /**
     * Gets the city value for this JP_HotelInfoPortfolio.
     * 
     * @return city
     */
    public es.juniper.www.webservice._2007.JP_City getCity() {
        return city;
    }


    /**
     * Sets the city value for this JP_HotelInfoPortfolio.
     * 
     * @param city
     */
    public void setCity(es.juniper.www.webservice._2007.JP_City city) {
        this.city = city;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelInfoPortfolio)) return false;
        JP_HotelInfoPortfolio other = (JP_HotelInfoPortfolio) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.city==null && other.getCity()==null) || 
             (this.city!=null &&
              this.city.equals(other.getCity())));
        __equalsCalc = null;
        return _equals;
    }

    private boolean __hashCodeCalc = false;
    public synchronized int hashCode() {
        if (__hashCodeCalc) {
            return 0;
        }
        __hashCodeCalc = true;
        int _hashCode = super.hashCode();
        if (getCity() != null) {
            _hashCode += getCity().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_HotelInfoPortfolio.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInfoPortfolio"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("city");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "City"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_City"));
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
