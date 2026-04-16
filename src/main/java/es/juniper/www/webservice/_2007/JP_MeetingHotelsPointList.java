/**
 * JP_MeetingHotelsPointList.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_MeetingHotelsPointList  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_MeetingPointsZone[] meetingPointZones;

    public JP_MeetingHotelsPointList() {
    }

    public JP_MeetingHotelsPointList(
           es.juniper.www.webservice._2007.JP_MeetingPointsZone[] meetingPointZones) {
           this.meetingPointZones = meetingPointZones;
    }


    /**
     * Gets the meetingPointZones value for this JP_MeetingHotelsPointList.
     * 
     * @return meetingPointZones
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointsZone[] getMeetingPointZones() {
        return meetingPointZones;
    }


    /**
     * Sets the meetingPointZones value for this JP_MeetingHotelsPointList.
     * 
     * @param meetingPointZones
     */
    public void setMeetingPointZones(es.juniper.www.webservice._2007.JP_MeetingPointsZone[] meetingPointZones) {
        this.meetingPointZones = meetingPointZones;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_MeetingHotelsPointList)) return false;
        JP_MeetingHotelsPointList other = (JP_MeetingHotelsPointList) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.meetingPointZones==null && other.getMeetingPointZones()==null) || 
             (this.meetingPointZones!=null &&
              java.util.Arrays.equals(this.meetingPointZones, other.getMeetingPointZones())));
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
        if (getMeetingPointZones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMeetingPointZones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMeetingPointZones(), i);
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
        new org.apache.axis.description.TypeDesc(JP_MeetingHotelsPointList.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingHotelsPointList"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPointZones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointZones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointsZone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointZone"));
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
