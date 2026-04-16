/**
 * HotelCatalogueData.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class HotelCatalogueData  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ hotelCatalogueDataRQ;

    public HotelCatalogueData() {
    }

    public HotelCatalogueData(
           es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ hotelCatalogueDataRQ) {
           this.hotelCatalogueDataRQ = hotelCatalogueDataRQ;
    }


    /**
     * Gets the hotelCatalogueDataRQ value for this HotelCatalogueData.
     * 
     * @return hotelCatalogueDataRQ
     */
    public es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ getHotelCatalogueDataRQ() {
        return hotelCatalogueDataRQ;
    }


    /**
     * Sets the hotelCatalogueDataRQ value for this HotelCatalogueData.
     * 
     * @param hotelCatalogueDataRQ
     */
    public void setHotelCatalogueDataRQ(es.juniper.www.webservice._2007.JP_HotelCatalogueDataRQ hotelCatalogueDataRQ) {
        this.hotelCatalogueDataRQ = hotelCatalogueDataRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelCatalogueData)) return false;
        HotelCatalogueData other = (HotelCatalogueData) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelCatalogueDataRQ==null && other.getHotelCatalogueDataRQ()==null) || 
             (this.hotelCatalogueDataRQ!=null &&
              this.hotelCatalogueDataRQ.equals(other.getHotelCatalogueDataRQ())));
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
        if (getHotelCatalogueDataRQ() != null) {
            _hashCode += getHotelCatalogueDataRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelCatalogueData.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelCatalogueData"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCatalogueDataRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCatalogueDataRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelCatalogueDataRQ"));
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
