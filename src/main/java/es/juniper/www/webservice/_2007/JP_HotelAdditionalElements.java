/**
 * JP_HotelAdditionalElements.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelAdditionalElements  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelSupplements;

    private es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelOffers;

    public JP_HotelAdditionalElements() {
    }

    public JP_HotelAdditionalElements(
           es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelSupplements,
           es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelOffers) {
           this.hotelSupplements = hotelSupplements;
           this.hotelOffers = hotelOffers;
    }


    /**
     * Gets the hotelSupplements value for this JP_HotelAdditionalElements.
     * 
     * @return hotelSupplements
     */
    public es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] getHotelSupplements() {
        return hotelSupplements;
    }


    /**
     * Sets the hotelSupplements value for this JP_HotelAdditionalElements.
     * 
     * @param hotelSupplements
     */
    public void setHotelSupplements(es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelSupplements) {
        this.hotelSupplements = hotelSupplements;
    }


    /**
     * Gets the hotelOffers value for this JP_HotelAdditionalElements.
     * 
     * @return hotelOffers
     */
    public es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] getHotelOffers() {
        return hotelOffers;
    }


    /**
     * Sets the hotelOffers value for this JP_HotelAdditionalElements.
     * 
     * @param hotelOffers
     */
    public void setHotelOffers(es.juniper.www.webservice._2007.JP_HotelAdditionalElement[] hotelOffers) {
        this.hotelOffers = hotelOffers;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelAdditionalElements)) return false;
        JP_HotelAdditionalElements other = (JP_HotelAdditionalElements) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelSupplements==null && other.getHotelSupplements()==null) || 
             (this.hotelSupplements!=null &&
              java.util.Arrays.equals(this.hotelSupplements, other.getHotelSupplements()))) &&
            ((this.hotelOffers==null && other.getHotelOffers()==null) || 
             (this.hotelOffers!=null &&
              java.util.Arrays.equals(this.hotelOffers, other.getHotelOffers())));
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
        if (getHotelSupplements() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelSupplements());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelSupplements(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelOffers() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelOffers());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelOffers(), i);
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
        new org.apache.axis.description.TypeDesc(JP_HotelAdditionalElements.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElements"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelSupplements");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelSupplements"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelSupplement"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelOffers");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOffers"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAdditionalElement"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelOffer"));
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
