/**
 * JP_Inventory.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_Inventory  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract[][] hotelAllotment;

    private es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract[][] hotelRates;

    private es.juniper.www.webservice._2007.JPSOAP_HotelInventoryHotel[] hotelSpecifications;

    private es.juniper.www.webservice._2007.JP_HotelInventorySimpleInfo[] hotelListInventory;

    public JP_Inventory() {
    }

    public JP_Inventory(
           es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract[][] hotelAllotment,
           es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract[][] hotelRates,
           es.juniper.www.webservice._2007.JPSOAP_HotelInventoryHotel[] hotelSpecifications,
           es.juniper.www.webservice._2007.JP_HotelInventorySimpleInfo[] hotelListInventory) {
           this.hotelAllotment = hotelAllotment;
           this.hotelRates = hotelRates;
           this.hotelSpecifications = hotelSpecifications;
           this.hotelListInventory = hotelListInventory;
    }


    /**
     * Gets the hotelAllotment value for this JP_Inventory.
     * 
     * @return hotelAllotment
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract[][] getHotelAllotment() {
        return hotelAllotment;
    }


    /**
     * Sets the hotelAllotment value for this JP_Inventory.
     * 
     * @param hotelAllotment
     */
    public void setHotelAllotment(es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract[][] hotelAllotment) {
        this.hotelAllotment = hotelAllotment;
    }

    public es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract[] getHotelAllotment(int i) {
        return this.hotelAllotment[i];
    }

    public void setHotelAllotment(int i, es.juniper.www.webservice._2007.JPSOAP_HotelAvailContract[] _value) {
        this.hotelAllotment[i] = _value;
    }


    /**
     * Gets the hotelRates value for this JP_Inventory.
     * 
     * @return hotelRates
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract[][] getHotelRates() {
        return hotelRates;
    }


    /**
     * Sets the hotelRates value for this JP_Inventory.
     * 
     * @param hotelRates
     */
    public void setHotelRates(es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract[][] hotelRates) {
        this.hotelRates = hotelRates;
    }

    public es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract[] getHotelRates(int i) {
        return this.hotelRates[i];
    }

    public void setHotelRates(int i, es.juniper.www.webservice._2007.JPSOAP_HotelRatePlanContract[] _value) {
        this.hotelRates[i] = _value;
    }


    /**
     * Gets the hotelSpecifications value for this JP_Inventory.
     * 
     * @return hotelSpecifications
     */
    public es.juniper.www.webservice._2007.JPSOAP_HotelInventoryHotel[] getHotelSpecifications() {
        return hotelSpecifications;
    }


    /**
     * Sets the hotelSpecifications value for this JP_Inventory.
     * 
     * @param hotelSpecifications
     */
    public void setHotelSpecifications(es.juniper.www.webservice._2007.JPSOAP_HotelInventoryHotel[] hotelSpecifications) {
        this.hotelSpecifications = hotelSpecifications;
    }

    public es.juniper.www.webservice._2007.JPSOAP_HotelInventoryHotel getHotelSpecifications(int i) {
        return this.hotelSpecifications[i];
    }

    public void setHotelSpecifications(int i, es.juniper.www.webservice._2007.JPSOAP_HotelInventoryHotel _value) {
        this.hotelSpecifications[i] = _value;
    }


    /**
     * Gets the hotelListInventory value for this JP_Inventory.
     * 
     * @return hotelListInventory
     */
    public es.juniper.www.webservice._2007.JP_HotelInventorySimpleInfo[] getHotelListInventory() {
        return hotelListInventory;
    }


    /**
     * Sets the hotelListInventory value for this JP_Inventory.
     * 
     * @param hotelListInventory
     */
    public void setHotelListInventory(es.juniper.www.webservice._2007.JP_HotelInventorySimpleInfo[] hotelListInventory) {
        this.hotelListInventory = hotelListInventory;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_Inventory)) return false;
        JP_Inventory other = (JP_Inventory) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.hotelAllotment==null && other.getHotelAllotment()==null) || 
             (this.hotelAllotment!=null &&
              java.util.Arrays.equals(this.hotelAllotment, other.getHotelAllotment()))) &&
            ((this.hotelRates==null && other.getHotelRates()==null) || 
             (this.hotelRates!=null &&
              java.util.Arrays.equals(this.hotelRates, other.getHotelRates()))) &&
            ((this.hotelSpecifications==null && other.getHotelSpecifications()==null) || 
             (this.hotelSpecifications!=null &&
              java.util.Arrays.equals(this.hotelSpecifications, other.getHotelSpecifications()))) &&
            ((this.hotelListInventory==null && other.getHotelListInventory()==null) || 
             (this.hotelListInventory!=null &&
              java.util.Arrays.equals(this.hotelListInventory, other.getHotelListInventory())));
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
        if (getHotelAllotment() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelAllotment());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelAllotment(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelRates() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelRates());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelRates(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelSpecifications() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelSpecifications());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelSpecifications(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getHotelListInventory() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getHotelListInventory());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getHotelListInventory(), i);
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
        new org.apache.axis.description.TypeDesc(JP_Inventory.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Inventory"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelAllotment");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelAllotment"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelAllotmentRS"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelRates");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelRates"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelRatesRS"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelSpecifications");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelSpecifications"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JPSOAP_HotelInventoryHotel"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("hotelListInventory");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "HotelListInventory"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_HotelInventorySimpleInfo"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Hotel"));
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
