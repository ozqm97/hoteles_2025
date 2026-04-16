/**
 * JP_HotelSpecificationsRequest.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_HotelSpecificationsRequest  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelInventoryCode[] hotelCodes;

    public JP_HotelSpecificationsRequest() {
    }

    public JP_HotelSpecificationsRequest(
           es.juniper.www.webservice._2007.JP_HotelInventoryCode[] hotelCodes) {
           this.hotelCodes = hotelCodes;
    }


    /**
     * Gets the hotelCodes value for this JP_HotelSpecificationsRequest.
     * 
     * @return hotelCodes
     */
    public es.juniper.www.webservice._2007.JP_HotelInventoryCode[] getHotelCodes() {
        return hotelCodes;
    }


    /**
     * Sets the hotelCodes value for this JP_HotelSpecificationsRequest.
     * 
     * @param hotelCodes
     */
    public void setHotelCodes(es.juniper.www.webservice._2007.JP_HotelInventoryCode[] hotelCodes) {
        this.hotelCodes = hotelCodes;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_HotelSpecificationsRequest)) return false;
        JP_HotelSpecificationsRequest other = (JP_HotelSpecificationsRequest) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelCodes==null && other.getHotelCodes()==null) || 
             (this.hotelCodes!=null &&
              java.util.Arrays.equals(this.hotelCodes, other.getHotelCodes())));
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
        if (getHotelCodes() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelCodes());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelCodes(), i);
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
        new org.apache.axis.description.TypeDesc(JP_HotelSpecificationsRequest.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelSpecificationsRequest"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelCodes");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCodes"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventoryCode"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelCode"));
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
