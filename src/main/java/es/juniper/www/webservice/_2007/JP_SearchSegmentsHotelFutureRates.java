/**
 * JP_SearchSegmentsHotelFutureRates.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SearchSegmentsHotelFutureRates  extends es.juniper.www.webservice._2007.JP_SearchSegmentsHotels  implements java.io.Serializable {
    private java.lang.String[] destinationZones;

    public JP_SearchSegmentsHotelFutureRates() {
    }

    public JP_SearchSegmentsHotelFutureRates(
           es.juniper.www.webservice._2007.JP_SearchSegmentHotels searchSegmentHotels,
           java.lang.Integer nights,
           java.lang.String[] suppliers,
           java.lang.String[] hotelCodes,
           java.lang.String hotelName,
           java.lang.String countryOfResidence,
           es.juniper.www.webservice._2007.JP_HotelCategory[] hotelCategories,
           es.juniper.www.webservice._2007.JP_HotelType[] hotelTypes,
           es.juniper.www.webservice._2007.JP_PropertyType[] propertyTypes,
           es.juniper.www.webservice._2007.JP_Board[] boards,
           es.juniper.www.webservice._2007.JP_SupplementHotelType[] supplementTypes,
           java.lang.String infoSource,
           java.lang.String productClass,
           java.lang.String[] promoCodes,
           es.juniper.www.webservice._2007.JP_SearchSegmentsHotelsPaymentType paymentType,
           es.juniper.www.webservice._2007.JP_PackageContracts packageContracts,
           es.juniper.www.webservice._2007.JP_DailyHotelContract[] dailyContracts,
           java.lang.String[] destinationZones) {
        super(
            searchSegmentHotels,
            nights,
            suppliers,
            hotelCodes,
            hotelName,
            countryOfResidence,
            hotelCategories,
            hotelTypes,
            propertyTypes,
            boards,
            supplementTypes,
            infoSource,
            productClass,
            promoCodes,
            paymentType,
            packageContracts,
            dailyContracts);
        this.destinationZones = destinationZones;
    }


    /**
     * Gets the destinationZones value for this JP_SearchSegmentsHotelFutureRates.
     * 
     * @return destinationZones
     */
    public java.lang.String[] getDestinationZones() {
        return destinationZones;
    }


    /**
     * Sets the destinationZones value for this JP_SearchSegmentsHotelFutureRates.
     * 
     * @param destinationZones
     */
    public void setDestinationZones(java.lang.String[] destinationZones) {
        this.destinationZones = destinationZones;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SearchSegmentsHotelFutureRates)) return false;
        JP_SearchSegmentsHotelFutureRates other = (JP_SearchSegmentsHotelFutureRates) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.destinationZones==null && other.getDestinationZones()==null) || 
             (this.destinationZones!=null &&
              java.util.Arrays.equals(this.destinationZones, other.getDestinationZones())));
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
        if (getDestinationZones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinationZones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinationZones(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_SearchSegmentsHotelFutureRates.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SearchSegmentsHotelFutureRates"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinationZones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DestinationZones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "DestinationZone"));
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
