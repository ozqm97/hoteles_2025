/**
 * JP_ServiceContentOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_ServiceContentOption  extends es.juniper.www.webservice._2007.JP_ServiceOption  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Description[] descriptions;

    private es.juniper.www.webservice._2007.JP_Zone[] zones;

    private es.juniper.www.webservice._2007.JP_MeetingPointsZone meetingPointList;

    public JP_ServiceContentOption() {
    }

    public JP_ServiceContentOption(
           java.lang.String code,
           java.util.Calendar start,
           java.util.Calendar end,
           int destination,
           org.apache.axis.types.Duration duration,
           int order,
           int numberOfDays,
           java.lang.String startTime,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed,
           java.lang.String description,
           java.lang.String[] images,
           java.lang.String destinationName,
           es.juniper.www.webservice._2007.JP_ServiceDate[] dates,
           es.juniper.www.webservice._2007.JP_ServiceAdditionalElements additionalElements,
           es.juniper.www.webservice._2007.JP_MeetingPoint[] restrictedMeetingPoints,
           es.juniper.www.webservice._2007.JP_Language[] languages,
           es.juniper.www.webservice._2007.JP_ServiceBookingInfo serviceBookingInfo,
           es.juniper.www.webservice._2007.JP_Description[] descriptions,
           es.juniper.www.webservice._2007.JP_Zone[] zones,
           es.juniper.www.webservice._2007.JP_MeetingPointsZone meetingPointList) {
        super(
            code,
            start,
            end,
            destination,
            duration,
            order,
            numberOfDays,
            startTime,
            name,
            occupancyAllowed,
            description,
            images,
            destinationName,
            dates,
            additionalElements,
            restrictedMeetingPoints,
            languages,
            serviceBookingInfo);
        this.descriptions = descriptions;
        this.zones = zones;
        this.meetingPointList = meetingPointList;
    }


    /**
     * Gets the descriptions value for this JP_ServiceContentOption.
     * 
     * @return descriptions
     */
    public es.juniper.www.webservice._2007.JP_Description[] getDescriptions() {
        return descriptions;
    }


    /**
     * Sets the descriptions value for this JP_ServiceContentOption.
     * 
     * @param descriptions
     */
    public void setDescriptions(es.juniper.www.webservice._2007.JP_Description[] descriptions) {
        this.descriptions = descriptions;
    }


    /**
     * Gets the zones value for this JP_ServiceContentOption.
     * 
     * @return zones
     */
    public es.juniper.www.webservice._2007.JP_Zone[] getZones() {
        return zones;
    }


    /**
     * Sets the zones value for this JP_ServiceContentOption.
     * 
     * @param zones
     */
    public void setZones(es.juniper.www.webservice._2007.JP_Zone[] zones) {
        this.zones = zones;
    }


    /**
     * Gets the meetingPointList value for this JP_ServiceContentOption.
     * 
     * @return meetingPointList
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointsZone getMeetingPointList() {
        return meetingPointList;
    }


    /**
     * Sets the meetingPointList value for this JP_ServiceContentOption.
     * 
     * @param meetingPointList
     */
    public void setMeetingPointList(es.juniper.www.webservice._2007.JP_MeetingPointsZone meetingPointList) {
        this.meetingPointList = meetingPointList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_ServiceContentOption)) return false;
        JP_ServiceContentOption other = (JP_ServiceContentOption) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = super.equals(obj) && 
            ((this.descriptions==null && other.getDescriptions()==null) || 
             (this.descriptions!=null &&
              java.util.Arrays.equals(this.descriptions, other.getDescriptions()))) &&
            ((this.zones==null && other.getZones()==null) || 
             (this.zones!=null &&
              java.util.Arrays.equals(this.zones, other.getZones()))) &&
            ((this.meetingPointList==null && other.getMeetingPointList()==null) || 
             (this.meetingPointList!=null &&
              this.meetingPointList.equals(other.getMeetingPointList())));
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
        if (getDescriptions() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDescriptions());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDescriptions(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getZones() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getZones());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getZones(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getMeetingPointList() != null) {
            _hashCode += getMeetingPointList().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_ServiceContentOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_ServiceContentOption"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("descriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Descriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Description"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("zones");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zones"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Zone"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Zone"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPointList");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPointList"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointsZone"));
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
