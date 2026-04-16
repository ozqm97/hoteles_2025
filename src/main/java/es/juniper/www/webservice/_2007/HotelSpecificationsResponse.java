/**
 * HotelSpecificationsResponse.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class HotelSpecificationsResponse  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_InventoryRS inventoryRS;

    public HotelSpecificationsResponse() {
    }

    public HotelSpecificationsResponse(
           es.juniper.www.webservice._2007.JP_InventoryRS inventoryRS) {
           this.inventoryRS = inventoryRS;
    }


    /**
     * Gets the inventoryRS value for this HotelSpecificationsResponse.
     * 
     * @return inventoryRS
     */
    public es.juniper.www.webservice._2007.JP_InventoryRS getInventoryRS() {
        return inventoryRS;
    }


    /**
     * Sets the inventoryRS value for this HotelSpecificationsResponse.
     * 
     * @param inventoryRS
     */
    public void setInventoryRS(es.juniper.www.webservice._2007.JP_InventoryRS inventoryRS) {
        this.inventoryRS = inventoryRS;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof HotelSpecificationsResponse)) return false;
        HotelSpecificationsResponse other = (HotelSpecificationsResponse) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.inventoryRS==null && other.getInventoryRS()==null) || 
             (this.inventoryRS!=null &&
              this.inventoryRS.equals(other.getInventoryRS())));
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
        if (getInventoryRS() != null) {
            _hashCode += getInventoryRS().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(HotelSpecificationsResponse.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", ">HotelSpecificationsResponse"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("inventoryRS");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "InventoryRS"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_InventoryRS"));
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
