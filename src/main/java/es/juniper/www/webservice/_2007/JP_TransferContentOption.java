/**
 * JP_TransferContentOption.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_TransferContentOption  extends es.juniper.www.webservice._2007.JP_TransferOption  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_Description[] descriptions;

    private es.juniper.www.webservice._2007.JP_Origin[] origins;

    private es.juniper.www.webservice._2007.JP_Destination[] destinations;

    private es.juniper.www.webservice._2007.JP_MeetingPointsZone meetingPointList;

    public JP_TransferContentOption() {
    }

    public JP_TransferContentOption(
           java.lang.String code,
           java.util.Calendar start,
           java.util.Calendar end,
           int origin,
           java.lang.String originType,
           int destination,
           java.lang.String destinationType,
           org.apache.axis.types.Duration duration,
           es.juniper.www.webservice._2007.JP_RouteType route,
           java.lang.String startTime,
           java.lang.String name,
           es.juniper.www.webservice._2007.JP_Ocuppancy occupancyAllowed,
           java.lang.String description,
           java.lang.String[] images,
           java.lang.String originName,
           java.lang.String destinationName,
           es.juniper.www.webservice._2007.JP_ServiceDate[] dates,
           es.juniper.www.webservice._2007.JP_Language[] languages,
           es.juniper.www.webservice._2007.JP_TransferBookingInfo transferBookingInfo,
           es.juniper.www.webservice._2007.JP_Origin[] _origins,
           es.juniper.www.webservice._2007.JP_Destination[] _destinations,
           es.juniper.www.webservice._2007.JP_Description[] descriptions,
           es.juniper.www.webservice._2007.JP_Origin[] origins,
           es.juniper.www.webservice._2007.JP_Destination[] destinations,
           es.juniper.www.webservice._2007.JP_MeetingPointsZone meetingPointList) {
        super(
            code,
            start,
            end,
            origin,
            originType,
            destination,
            destinationType,
            duration,
            route,
            startTime,
            name,
            occupancyAllowed,
            description,
            images,
            originName,
            destinationName,
            dates,
            languages,
            transferBookingInfo,
            _origins,
            _destinations);
        this.descriptions = descriptions;
        this.origins = origins;
        this.destinations = destinations;
        this.meetingPointList = meetingPointList;
    }


    /**
     * Gets the descriptions value for this JP_TransferContentOption.
     * 
     * @return descriptions
     */
    public es.juniper.www.webservice._2007.JP_Description[] getDescriptions() {
        return descriptions;
    }


    /**
     * Sets the descriptions value for this JP_TransferContentOption.
     * 
     * @param descriptions
     */
    public void setDescriptions(es.juniper.www.webservice._2007.JP_Description[] descriptions) {
        this.descriptions = descriptions;
    }


    /**
     * Gets the origins value for this JP_TransferContentOption.
     * 
     * @return origins
     */
    public es.juniper.www.webservice._2007.JP_Origin[] getOrigins() {
        return origins;
    }


    /**
     * Sets the origins value for this JP_TransferContentOption.
     * 
     * @param origins
     */
    public void setOrigins(es.juniper.www.webservice._2007.JP_Origin[] origins) {
        this.origins = origins;
    }


    /**
     * Gets the destinations value for this JP_TransferContentOption.
     * 
     * @return destinations
     */
    public es.juniper.www.webservice._2007.JP_Destination[] getDestinations() {
        return destinations;
    }


    /**
     * Sets the destinations value for this JP_TransferContentOption.
     * 
     * @param destinations
     */
    public void setDestinations(es.juniper.www.webservice._2007.JP_Destination[] destinations) {
        this.destinations = destinations;
    }


    /**
     * Gets the meetingPointList value for this JP_TransferContentOption.
     * 
     * @return meetingPointList
     */
    public es.juniper.www.webservice._2007.JP_MeetingPointsZone getMeetingPointList() {
        return meetingPointList;
    }


    /**
     * Sets the meetingPointList value for this JP_TransferContentOption.
     * 
     * @param meetingPointList
     */
    public void setMeetingPointList(es.juniper.www.webservice._2007.JP_MeetingPointsZone meetingPointList) {
        this.meetingPointList = meetingPointList;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_TransferContentOption)) return false;
        JP_TransferContentOption other = (JP_TransferContentOption) obj;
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
            ((this.origins==null && other.getOrigins()==null) || 
             (this.origins!=null &&
              java.util.Arrays.equals(this.origins, other.getOrigins()))) &&
            ((this.destinations==null && other.getDestinations()==null) || 
             (this.destinations!=null &&
              java.util.Arrays.equals(this.destinations, other.getDestinations()))) &&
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
        if (getOrigins() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getOrigins());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getOrigins(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getDestinations() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getDestinations());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getDestinations(), i);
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
        new org.apache.axis.description.TypeDesc(JP_TransferContentOption.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_TransferContentOption"));
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("descriptions");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Descriptions"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Description"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Description"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("origins");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origins"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Origin"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Origin"));
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("destinations");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destinations"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_Destination"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setItemQName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "Destination"));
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
