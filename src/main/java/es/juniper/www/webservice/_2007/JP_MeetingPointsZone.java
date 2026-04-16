/**
 * JP_MeetingPointsZone.java
 *
 * This file was auto-generated from WSDL
 * by the Apache Axis 1.4 Apr 22, 2006 (06:55:48 PDT) WSDL2Java emitter.
 */

package es.juniper.www.webservice._2007;

public class JP_MeetingPointsZone  implements java.io.Serializable {
    private es.juniper.www.webservice._2007.JP_MeetingPoint[] meetingPoint;

    private es.juniper.www.webservice._2007.JP_MeetingHotelPoint[] meetingHotelPoint;

    private java.lang.String name;  // attribute

    public JP_MeetingPointsZone() {
    }

    public JP_MeetingPointsZone(
           es.juniper.www.webservice._2007.JP_MeetingPoint[] meetingPoint,
           es.juniper.www.webservice._2007.JP_MeetingHotelPoint[] meetingHotelPoint,
           java.lang.String name) {
           this.meetingPoint = meetingPoint;
           this.meetingHotelPoint = meetingHotelPoint;
           this.name = name;
    }


    /**
     * Gets the meetingPoint value for this JP_MeetingPointsZone.
     * 
     * @return meetingPoint
     */
    public es.juniper.www.webservice._2007.JP_MeetingPoint[] getMeetingPoint() {
        return meetingPoint;
    }


    /**
     * Sets the meetingPoint value for this JP_MeetingPointsZone.
     * 
     * @param meetingPoint
     */
    public void setMeetingPoint(es.juniper.www.webservice._2007.JP_MeetingPoint[] meetingPoint) {
        this.meetingPoint = meetingPoint;
    }

    public es.juniper.www.webservice._2007.JP_MeetingPoint getMeetingPoint(int i) {
        return this.meetingPoint[i];
    }

    public void setMeetingPoint(int i, es.juniper.www.webservice._2007.JP_MeetingPoint _value) {
        this.meetingPoint[i] = _value;
    }


    /**
     * Gets the meetingHotelPoint value for this JP_MeetingPointsZone.
     * 
     * @return meetingHotelPoint
     */
    public es.juniper.www.webservice._2007.JP_MeetingHotelPoint[] getMeetingHotelPoint() {
        return meetingHotelPoint;
    }


    /**
     * Sets the meetingHotelPoint value for this JP_MeetingPointsZone.
     * 
     * @param meetingHotelPoint
     */
    public void setMeetingHotelPoint(es.juniper.www.webservice._2007.JP_MeetingHotelPoint[] meetingHotelPoint) {
        this.meetingHotelPoint = meetingHotelPoint;
    }

    public es.juniper.www.webservice._2007.JP_MeetingHotelPoint getMeetingHotelPoint(int i) {
        return this.meetingHotelPoint[i];
    }

    public void setMeetingHotelPoint(int i, es.juniper.www.webservice._2007.JP_MeetingHotelPoint _value) {
        this.meetingHotelPoint[i] = _value;
    }


    /**
     * Gets the name value for this JP_MeetingPointsZone.
     * 
     * @return name
     */
    public java.lang.String getName() {
        return name;
    }


    /**
     * Sets the name value for this JP_MeetingPointsZone.
     * 
     * @param name
     */
    public void setName(java.lang.String name) {
        this.name = name;
    }

    private java.lang.Object __equalsCalc = null;
    public synchronized boolean equals(java.lang.Object obj) {
        if (!(obj instanceof JP_MeetingPointsZone)) return false;
        JP_MeetingPointsZone other = (JP_MeetingPointsZone) obj;
        if (obj == null) return false;
        if (this == obj) return true;
        if (__equalsCalc != null) {
            return (__equalsCalc == obj);
        }
        __equalsCalc = obj;
        boolean _equals;
        _equals = true && 
            ((this.meetingPoint==null && other.getMeetingPoint()==null) || 
             (this.meetingPoint!=null &&
              java.util.Arrays.equals(this.meetingPoint, other.getMeetingPoint()))) &&
            ((this.meetingHotelPoint==null && other.getMeetingHotelPoint()==null) || 
             (this.meetingHotelPoint!=null &&
              java.util.Arrays.equals(this.meetingHotelPoint, other.getMeetingHotelPoint()))) &&
            ((this.name==null && other.getName()==null) || 
             (this.name!=null &&
              this.name.equals(other.getName())));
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
        if (getMeetingPoint() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMeetingPoint());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMeetingPoint(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getMeetingHotelPoint() != null) {
            for (int i=0;
                 i<java.lang.reflect.Array.getLength(getMeetingHotelPoint());
                 i++) {
                java.lang.Object obj = java.lang.reflect.Array.get(getMeetingHotelPoint(), i);
                if (obj != null &&
                    !obj.getClass().isArray()) {
                    _hashCode += obj.hashCode();
                }
            }
        }
        if (getName() != null) {
            _hashCode += getName().hashCode();
        }
        __hashCodeCalc = false;
        return _hashCode;
    }

    // Type metadata
    private static org.apache.axis.description.TypeDesc typeDesc =
        new org.apache.axis.description.TypeDesc(JP_MeetingPointsZone.class, true);

    static {
        typeDesc.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPointsZone"));
        org.apache.axis.description.AttributeDesc attrField = new org.apache.axis.description.AttributeDesc();
        attrField.setFieldName("name");
        attrField.setXmlName(new javax.xml.namespace.QName("", "Name"));
        attrField.setXmlType(new javax.xml.namespace.QName("http://www.w3.org/2001/XMLSchema", "string"));
        typeDesc.addFieldDesc(attrField);
        org.apache.axis.description.ElementDesc elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingPoint");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingPoint"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingPoint"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
        typeDesc.addFieldDesc(elemField);
        elemField = new org.apache.axis.description.ElementDesc();
        elemField.setFieldName("meetingHotelPoint");
        elemField.setXmlName(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "MeetingHotelPoint"));
        elemField.setXmlType(new javax.xml.namespace.QName("http://www.juniper.es/webservice/2007/", "JP_MeetingHotelPoint"));
        elemField.setMinOccurs(0);
        elemField.setNillable(false);
        elemField.setMaxOccursUnbounded(true);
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
