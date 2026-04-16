/**
 * HotelListInventory.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class HotelListInventory  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_HotelListInventoryRQ hotelListInventoryRQ;

    public HotelListInventory() {
    }

    public HotelListInventory(
           es.juniper.www.webservice._2007.JP_HotelListInventoryRQ hotelListInventoryRQ) {
           this.hotelListInventoryRQ = hotelListInventoryRQ;
    }


    /**
     * Gets the hotelListInventoryRQ value for this HotelListInventory.
     * 
     * @return hotelListInventoryRQ
     */
    public es.juniper.www.webservice._2007.JP_HotelListInventoryRQ getHotelListInventoryRQ() {
        return hotelListInventoryRQ;
    }


    /**
     * Sets the hotelListInventoryRQ value for this HotelListInventory.
     * 
     * @param hotelListInventoryRQ
     */
    public void setHotelListInventoryRQ(es.juniper.www.webservice._2007.JP_HotelListInventoryRQ hotelListInventoryRQ) {
        this.hotelListInventoryRQ = hotelListInventoryRQ;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelListInventory)) return false;
        HotelListInventory other = (HotelListInventory) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelListInventoryRQ==null && other.getHotelListInventoryRQ()==null) || 
             (this.hotelListInventoryRQ!=null &&
              this.hotelListInventoryRQ.equals(other.getHotelListInventoryRQ())));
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
        if (getHotelListInventoryRQ() != null) {
            _hashCode += getHotelListInventoryRQ().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelListInventory.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelListInventory"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelListInventoryRQ");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelListInventoryRQ"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelListInventoryRQ"));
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
