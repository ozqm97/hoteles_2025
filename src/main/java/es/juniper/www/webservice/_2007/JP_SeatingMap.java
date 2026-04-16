/**
 * JP_SeatingMap.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_SeatingMap  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_SeatEquipment[] seatEquipments;

    private es.juniper.www.webservice._2007.JP_SeatGroup[] seatGroups;

    public JP_SeatingMap() {
    }

    public JP_SeatingMap(
           es.juniper.www.webservice._2007.JP_SeatEquipment[] seatEquipments,
           es.juniper.www.webservice._2007.JP_SeatGroup[] seatGroups) {
           this.seatEquipments = seatEquipments;
           this.seatGroups = seatGroups;
    }


    /**
     * Gets the seatEquipments value for this JP_SeatingMap.
     * 
     * @return seatEquipments
     */
    public es.juniper.www.webservice._2007.JP_SeatEquipment[] getSeatEquipments() {
        return seatEquipments;
    }


    /**
     * Sets the seatEquipments value for this JP_SeatingMap.
     * 
     * @param seatEquipments
     */
    public void setSeatEquipments(es.juniper.www.webservice._2007.JP_SeatEquipment[] seatEquipments) {
        this.seatEquipments = seatEquipments;
    }


    /**
     * Gets the seatGroups value for this JP_SeatingMap.
     * 
     * @return seatGroups
     */
    public es.juniper.www.webservice._2007.JP_SeatGroup[] getSeatGroups() {
        return seatGroups;
    }


    /**
     * Sets the seatGroups value for this JP_SeatingMap.
     * 
     * @param seatGroups
     */
    public void setSeatGroups(es.juniper.www.webservice._2007.JP_SeatGroup[] seatGroups) {
        this.seatGroups = seatGroups;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_SeatingMap)) return false;
        JP_SeatingMap other = (JP_SeatingMap) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.seatEquipments==null && other.getSeatEquipments()==null) || 
             (this.seatEquipments!=null &&
              java.util.Arrays.equals(this.seatEquipments, other.getSeatEquipments()))) &&
            ((this.seatGroups==null && other.getSeatGroups()==null) || 
             (this.seatGroups!=null &&
              java.util.Arrays.equals(this.seatGroups, other.getSeatGroups())));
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
        if (getSeatEquipments() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSeatEquipments());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSeatEquipments(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getSeatGroups() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getSeatGroups());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getSeatGroups(), i);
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
        new org.apache.axis.description.TypeDesc(JP_SeatingMap.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatingMap"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("seatEquipments");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SeatEquipments"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatEquipment"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SeatEquipment"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("seatGroups");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SeatGroups"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_SeatGroup"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "SeatGroup"));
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
